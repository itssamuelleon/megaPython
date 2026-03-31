package main;

// Nombre del archivo: EnsambladorX86.java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EnsambladorX86 {

    public static class VariableInfo {
        String nombre;
        String tipo; 
        String valor; 

        public VariableInfo(String nombre, String tipo, String valor) {
            this.nombre = nombre;
            this.tipo = tipo;
            this.valor = valor;
        }

        @Override
        public String toString() {
            return String.format("Nombre: %-12s | Tipo: %-10s | Valor/Estado: %s", nombre, tipo, valor);
        }
    }

    private final StringBuilder codigoData = new StringBuilder();
    private final StringBuilder codigoCode = new StringBuilder();
    private final Set<String> variablesDeclaradasParaEnsamblador = new HashSet<>();
    private final Map<String, String> cadenasLiterales = new LinkedHashMap<>(); 
    private int contadorCadenasLiterales = 0;
    private Map<String, VariableInfo> tablaDeSimbolos = new LinkedHashMap<>(); 

    private static final String NL = "\r\n";
    private static final String TAB = "\t";

    private static final Pattern PAT_ASIG_CONST = Pattern.compile(
        "^([a-zA-Z_][a-zA-Z0-9_]*)\\s*=\\s*(\"(?:\\\\\"|[^\"])*\"|-?\\d+(?:\\.\\d{1,4})?|verdadero|falso);?$"
    );
    private static final Pattern PAT_ASIG_VAR = Pattern.compile("^([a-zA-Z_][a-zA-Z0-9_]*)\\s*=\\s*([a-zA-Z_][a-zA-Z0-9_]*);?$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PAT_OP_BINARIA = Pattern.compile("^([a-zA-Z_][a-zA-Z0-9_]*)\\s*=\\s*([a-zA-Z_][a-zA-Z0-9_]*|-?\\d+(?:\\.\\d{1,4})?)\\s*([+\\-*/])\\s*([a-zA-Z_][a-zA-Z0-9_]*|-?\\d+(?:\\.\\d{1,4})?);?$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PAT_OP_UNARIA = Pattern.compile("^([a-zA-Z_][a-zA-Z0-9_]*)\\s*=\\s*([a-zA-Z_][a-zA-Z0-9_]*)\\s*\\*\\s*(-1);?$", Pattern.CASE_INSENSITIVE); 
    private static final Pattern PAT_SALTO_COND = Pattern.compile("^IF\\s+(.+?)\\s+(==|!=|<|>|<=|>=)\\s+(.+?)\\s+goto\\s+([a-zA-Z_][a-zA-Z0-9_]*);?$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PAT_SALTO_INCOND = Pattern.compile("^goto\\s+([a-zA-Z_][a-zA-Z0-9_]*);?$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PAT_ETIQUETA = Pattern.compile("^([a-zA-Z_][a-zA-Z0-9_]*):$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PAT_ESCRIBIR_STR = Pattern.compile("^escribir(?:Linea)?\\s+\"([^\"]*)\";?$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PAT_ESCRIBIR_VAR = Pattern.compile("^escribir(?:Linea)?\\s+([a-zA-Z_][a-zA-Z0-9_]*);?$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PAT_LEER = Pattern.compile("^leer\\s+([a-zA-Z_][a-zA-Z0-9_]*);?$", Pattern.CASE_INSENSITIVE);
    
    // ACTUALIZADO: Patrón para declaración de tipo: tipo variable;
    // Grupo 1: tipo (num|flot|texto|logico)
    // Grupo 2: nombreVariable
    private static final Pattern PAT_DECLARE_VAR = Pattern.compile("^(num|flot|texto|logico)\\s+([a-zA-Z_][a-zA-Z0-9_]*);?$", Pattern.CASE_INSENSITIVE);


    private static final int FLOAT_SCALE = 100;
    private static final int MAX_STRING_LEN = 80; 

    public void generarCodigo(String rutaArchivoFuenteMP) throws IOException {
        this.codigoData.setLength(0);
        this.codigoCode.setLength(0);
        this.variablesDeclaradasParaEnsamblador.clear();
        this.cadenasLiterales.clear();
        this.tablaDeSimbolos.clear();
        this.contadorCadenasLiterales = 0;

        System.out.println("Generador Ensamblador emu8086 con soporte texto y flotante (punto fijo)");
        Path rutaMP = Paths.get(rutaArchivoFuenteMP);
        Path directorioPadre = rutaMP.getParent();
        if (directorioPadre == null) directorioPadre = Paths.get(".");
        String nombreArchivoMP = rutaMP.getFileName().toString();
        String nombreBase = nombreArchivoMP.lastIndexOf('.') > 0 ? nombreArchivoMP.substring(0, nombreArchivoMP.lastIndexOf('.')) : nombreArchivoMP;
        Path rutaEntrada3D = directorioPadre.resolve(nombreBase + ".3D");
        Path rutaSalidaASM = directorioPadre.resolve(nombreBase + ".asm");
        System.out.println("-> Leyendo Código Intermedio (.3D): " + rutaEntrada3D.toAbsolutePath());
        System.out.println("-> Generando Código Ensamblador (.asm): " + rutaSalidaASM.toAbsolutePath());

        if (!Files.exists(rutaEntrada3D)) {
             throw new IOException("El archivo de código intermedio no existe: " + rutaEntrada3D.toAbsolutePath());
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(rutaEntrada3D.toFile()))) {
            String lineaTAC;
            while ((lineaTAC = reader.readLine()) != null) {
                preProcesarLineaParaTipos(lineaTAC.trim());
            }
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(rutaEntrada3D.toFile()))) {
            String lineaTAC;
            while ((lineaTAC = reader.readLine()) != null) {
                procesarLineaTAC(lineaTAC.trim());
            }
        }

        String archivoSalidaCompleto = rutaSalidaASM.toString();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoSalidaCompleto))) {
            writer.write("; Archivo ASM generado para emu8086" + NL);
            writer.write("INCLUDE emu8086.inc" + NL);
            writer.write(".MODEL SMALL" + NL);
            writer.write(".STACK 100h" + NL);
            writer.write(".DATA" + NL);

            // Iterar sobre la tablaDeSimbolos para declarar variables
            // Asegurarse de que todas las variables que aparecen en el TAC se declaren
            // aunque no tengan una línea DECLARE explícita (se les asignará un tipo default 'num')
            Set<String> todosLosNombresDeVariables = new HashSet<>(tablaDeSimbolos.keySet());
            todosLosNombresDeVariables.addAll(variablesDeclaradasParaEnsamblador); // Incluye las que se registraron sin tipo explícito

            for (String varNameUpper : todosLosNombresDeVariables) {
                VariableInfo info = tablaDeSimbolos.get(varNameUpper);
                String varTipo = (info != null) ? info.tipo : "num"; // Default a num si no tiene tipo explícito

                if ("texto".equals(varTipo)) {
                    writer.write(TAB + varNameUpper + TAB + "DB " + MAX_STRING_LEN + ", ?, " + MAX_STRING_LEN + " DUP(?)" + TAB + "; Buffer para variable texto" + NL);
                } else { // num, flot, logico (tratado como DW)
                    writer.write(TAB + varNameUpper + TAB + "DW 0" + TAB + "; Variable num/flot/logico" + NL);
                }
            }

            writer.write(TAB + "; Cadenas literales (terminadas en '$')" + NL);
            for (Map.Entry<String, String> entry : cadenasLiterales.entrySet()) {
                writer.write(TAB + entry.getValue().toUpperCase() + TAB + "DB \"" + entry.getKey() + "\", '$'" + NL);
            }
            writer.write(TAB + "NEWLINE_STR" + TAB + "DB 13, 10, '$'" + NL);
            writer.write(TAB + "DECIMAL_POINT_CHAR DB '.', '$'" + NL);

            writer.write(".CODE" + NL);
            writer.write(TAB + "DEFINE_SCAN_NUM" + NL);
            writer.write(TAB + "DEFINE_PRINT_NUM" + NL);
            writer.write(TAB + "DEFINE_PRINT_NUM_UNS" + NL);
            writer.write(generarRutinaPrintFixedPoint()); 
            writer.write(generarRutinaPrintBufferedString());

            writer.write("main PROC" + NL);
            writer.write(TAB + "MOV AX, @DATA" + NL);
            writer.write(TAB + "MOV DS, AX" + NL + NL);
            writer.write(TAB + "; --- Inicio del código generado desde TAC ---" + NL);
            writer.write(codigoCode.toString());
            writer.write(TAB + "; --- Fin del código generado ---" + NL + NL);
            
            imprimirNuevaLineaManual(writer); 
            
            writer.write(TAB + "MOV AH, 4Ch" + NL);
            writer.write(TAB + "XOR AL, AL" + NL);
            writer.write(TAB + "INT 21h" + NL);
            writer.write("main ENDP" + NL);
            
            writer.write(NL + "; Procedimientos de emu8086.inc y definidos localmente:" + NL);
            writer.write("; SCAN_NUM, PRINT_NUM, PRINT_FIXED_POINT, PRINT_BUFFERED_STRING" + NL);
            writer.write("END main" + NL);
        }
        System.out.println("Generación completada.");
    }

    private void preProcesarLineaParaTipos(String lineaTAC) {
        Matcher matcher;
        // PAT_DECLARE_VAR: tipo variable;
        matcher = PAT_DECLARE_VAR.matcher(lineaTAC);
        if (matcher.matches()) {
            String tipo = matcher.group(1).toLowerCase(); // tipo (num, flot, texto, logico)
            String varName = matcher.group(2);        // nombreVariable
            registrarOActualizarVariable(varName, tipo, "declarado como " + tipo);
            return; // La declaración no genera código ejecutable en esta pasada
        }
        
        // Inferir tipo "texto" de asignaciones de literales de cadena
        matcher = PAT_ASIG_CONST.matcher(lineaTAC);
        if (matcher.matches()){
            String var = matcher.group(1);
            String valStr = matcher.group(2);
            if (valStr.startsWith("\"") && valStr.endsWith("\"")) {
                 registrarOActualizarVariable(var, "texto", valStr + " (literal)");
            } else if (valStr.equalsIgnoreCase("verdadero") || valStr.equalsIgnoreCase("falso")){
                 registrarOActualizarVariable(var, "logico", valStr);
            }
            // No inferir num/flot aquí, se hará en la segunda pasada con más contexto
        }
    }

    private void imprimirNuevaLineaManual(BufferedWriter writer) throws IOException {
        writer.write(TAB + "LEA DX, NEWLINE_STR" + NL);
        writer.write(TAB + "MOV AH, 09h" + NL);
        writer.write(TAB + "INT 21h" + NL);
    }
    
    private VariableInfo registrarOActualizarVariable(String nombreVar, String tipoSugerido, String valorStr) {
        String nombreVarUpper = nombreVar.toUpperCase();
        variablesDeclaradasParaEnsamblador.add(nombreVarUpper);

        VariableInfo info = tablaDeSimbolos.get(nombreVarUpper);
        if (info == null) {
            info = new VariableInfo(nombreVarUpper, tipoSugerido, valorStr);
            tablaDeSimbolos.put(nombreVarUpper, info);
        } else {
            // Solo actualizar el tipo si el nuevo es más específico o diferente y compatible
            // Por ejemplo, si era "num" y ahora es "flot" o "texto".
            // O si era "indefinido" y ahora tiene un tipo.
            boolean actualizarTipo = false;
            if ("indefinido".equals(info.tipo) && !"indefinido".equals(tipoSugerido)) {
                actualizarTipo = true;
            } else if ("num".equals(info.tipo) && ("flot".equals(tipoSugerido) || "texto".equals(tipoSugerido) || "logico".equals(tipoSugerido))) {
                actualizarTipo = true;
            } else if ("logico".equals(info.tipo) && ("flot".equals(tipoSugerido) || "texto".equals(tipoSugerido))) { // logico puede promoverse
                 actualizarTipo = true;
            }
            // No permitir bajar de flot/texto a num/logico a menos que sea una re-declaración explícita (manejado por la pre-pasada)
            
            if (actualizarTipo) {
                 info.tipo = tipoSugerido;
            }
            info.valor = valorStr; 
        }
        return info;
    }

    private String getTipoVariable(String nombreVar) {
        if (nombreVar.startsWith("\"") && nombreVar.endsWith("\"")) return "texto";
        if (nombreVar.equalsIgnoreCase("verdadero") || nombreVar.equalsIgnoreCase("falso")) return "logico";
        // Un literal es flotante si contiene '.' Y coincide con el formato de número decimal
        if (nombreVar.contains(".") && nombreVar.matches("-?\\d*\\.\\d+")) return "flot";
        if (nombreVar.matches("-?\\d+")) return "num"; 

        VariableInfo info = tablaDeSimbolos.get(nombreVar.toUpperCase());
        if (info != null) return info.tipo;
        
        return "num"; 
    }
    
    private void procesarLineaTAC(String lineaTAC) {
        if (lineaTAC == null || lineaTAC.isEmpty() || lineaTAC.startsWith(";")) return;
        
        if (PAT_DECLARE_VAR.matcher(lineaTAC).matches()) return; // Ya procesado en pre-pasada

        codigoCode.append(NL).append(TAB).append("; TAC: ").append(lineaTAC).append(NL);
        Matcher matcher;

        matcher = PAT_ASIG_CONST.matcher(lineaTAC);
        if (matcher.matches()) {
            String var = matcher.group(1);
            String valStr = matcher.group(2); 
            
            String tipoDestino = getTipoVariable(var); // Obtener tipo de la tabla (debería estar por pre-pasada o inferencia)

            if (valStr.startsWith("\"") && valStr.endsWith("\"")) {
                String cadenaLiteral = valStr.substring(1, valStr.length() - 1).replace("\\\"", "\"");
                // Forzar tipo a texto si se asigna un literal de cadena
                registrarOActualizarVariable(var, "texto", "\"" + cadenaLiteral + "\" (literal)");
                traducirAsignacionCadenaLiteral(var, cadenaLiteral);
            } else if (valStr.equalsIgnoreCase("verdadero") || valStr.equalsIgnoreCase("falso")) {
                registrarOActualizarVariable(var, "logico", valStr);
                traducirAsignacionConstante(var, valStr.equalsIgnoreCase("verdadero") ? "1" : "0");
            } else if (valStr.contains(".") && valStr.matches("-?\\d*\\.\\d+")) { 
                try {
                    double dVal = Double.parseDouble(valStr);
                    int valorEscalado = (int) Math.round(dVal * FLOAT_SCALE);
                    // Forzar tipo a flot si se asigna un literal flotante
                    registrarOActualizarVariable(var, "flot", valStr + " (escalado a " + valorEscalado + ")");
                    traducirAsignacionConstante(var, String.valueOf(valorEscalado));
                } catch (NumberFormatException e) { /*...*/ }
            } else { // Entero literal
                int valorEntero = Integer.parseInt(valStr);
                if ("flot".equals(tipoDestino)) {
                    int valorEscalado = valorEntero * FLOAT_SCALE;
                    registrarOActualizarVariable(var, "flot", valStr + " (escalado a " + valorEscalado + ")");
                    traducirAsignacionConstante(var, String.valueOf(valorEscalado));
                } else { // num o logico
                    registrarOActualizarVariable(var, "num", valStr); // O logico si es el caso
                    traducirAsignacionConstante(var, String.valueOf(valorEntero));
                }
            }
            return;
        }

        matcher = PAT_ASIG_VAR.matcher(lineaTAC);
        if (matcher.matches()) {
            String dest = matcher.group(1);
            String src = matcher.group(2);
            String tipoSrc = getTipoVariable(src);
            if (!tablaDeSimbolos.containsKey(src.toUpperCase())) {
                registrarOActualizarVariable(src, "num", "indefinido (usado antes de asignar)");
                tipoSrc = "num"; // Asegurar que tipoSrc no sea nulo
            }
            registrarOActualizarVariable(dest, tipoSrc, "valor de " + src.toUpperCase());
            traducirAsignacionVariable(dest, src); 
            return;
        }

        matcher = PAT_OP_UNARIA.matcher(lineaTAC);
        if (matcher.matches()) {
            String res = matcher.group(1); String op = matcher.group(2);
            String tipoOp = getTipoVariable(op);
            if (!tablaDeSimbolos.containsKey(op.toUpperCase())) registrarOActualizarVariable(op, "num", "indefinido");
            registrarOActualizarVariable(res, tipoOp, "calculado (unario de " + op.toUpperCase() + ")");
            traducirOperacionUnaria(res, op); return;
        }
        
        matcher = PAT_OP_BINARIA.matcher(lineaTAC);
        if (matcher.matches()) {
            String res = matcher.group(1); String op1Str = matcher.group(2); String operador = matcher.group(3); String op2Str = matcher.group(4);
            String tipoOp1 = getTipoVariable(op1Str); String tipoOp2 = getTipoVariable(op2Str);
            String tipoRes = ("flot".equals(tipoOp1) || "flot".equals(tipoOp2)) ? "flot" : "num";
            VariableInfo resInfo = tablaDeSimbolos.get(res.toUpperCase());
            if (resInfo != null && "flot".equals(resInfo.tipo)) tipoRes = "flot";
            
            if (!isNumeric(op1Str) && !op1Str.contains(".") && !op1Str.startsWith("\"")) if(!tablaDeSimbolos.containsKey(op1Str.toUpperCase())) registrarOActualizarVariable(op1Str, "num", "indefinido");
            if (!isNumeric(op2Str) && !op2Str.contains(".") && !op2Str.startsWith("\"")) if(!tablaDeSimbolos.containsKey(op2Str.toUpperCase())) registrarOActualizarVariable(op2Str, "num", "indefinido");
            
            registrarOActualizarVariable(res, tipoRes, "calculado (" + op1Str + operador + op2Str + ")");
            traducirOperacionBinaria(res, op1Str, operador, op2Str, tipoRes.equals("flot")); return;
        }
        
        matcher = PAT_LEER.matcher(lineaTAC);
        if (matcher.matches()) {
            String var = matcher.group(1);
            String tipoVar = getTipoVariable(var); 
            
            if ("texto".equals(tipoVar)) {
                // registrarOActualizarVariable(var, "texto", "entrada de texto"); // Ya debería estar como texto
                traducirLecturaTexto(var);
            } else { 
                // registrarOActualizarVariable(var, "num", "entrada numérica"); // Ya debería ser num o flot
                traducirLecturaNumero(var);
            }
            return;
        }
        
        matcher = PAT_SALTO_COND.matcher(lineaTAC);
        if (matcher.matches()) {
            String op1Cond = matcher.group(1); String op2Cond = matcher.group(3);
            if(!isNumeric(op1Cond) && !op1Cond.contains(".") && !isBooleanLiteral(op1Cond)) if(!tablaDeSimbolos.containsKey(op1Cond.toUpperCase())) registrarOActualizarVariable(op1Cond, "num", "indefinido");
            if(!isNumeric(op2Cond) && !op2Cond.contains(".") && !isBooleanLiteral(op2Cond)) if(!tablaDeSimbolos.containsKey(op2Cond.toUpperCase())) registrarOActualizarVariable(op2Cond, "num", "indefinido");
            traducirSaltoCondicional(op1Cond, matcher.group(2), op2Cond, matcher.group(4)); return;
        }
        matcher = PAT_SALTO_INCOND.matcher(lineaTAC);
        if (matcher.matches()) { traducirSaltoIncondicional(matcher.group(1)); return; }
        matcher = PAT_ETIQUETA.matcher(lineaTAC);
        if (matcher.matches()) { traducirEtiqueta(matcher.group(1)); return; }

        matcher = PAT_ESCRIBIR_STR.matcher(lineaTAC);
        if (matcher.matches()) {
            boolean conSalto = lineaTAC.toLowerCase().startsWith("escribirlinea");
            traducirEscrituraCadenaLiteral(matcher.group(1), conSalto); return;
        }
        matcher = PAT_ESCRIBIR_VAR.matcher(lineaTAC);
        if (matcher.matches()) {
             boolean conSalto = lineaTAC.toLowerCase().startsWith("escribirlinea");
             String var = matcher.group(1);
             if (!tablaDeSimbolos.containsKey(var.toUpperCase())) {
                registrarOActualizarVariable(var, "num", "indefinido (escrito antes de asignar)");
             }
             traducirEscrituraVariable(var, conSalto); return;
         }

        codigoCode.append(TAB).append("; ADVERTENCIA: Instrucción TAC no reconocida: ").append(lineaTAC).append(NL);
        System.err.println("Advertencia: Instrucción TAC no reconocida: " + lineaTAC);
    }

    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) return false;
        return str.matches("-?\\d+");
    }
    private boolean isBooleanLiteral(String str) {
        return "verdadero".equalsIgnoreCase(str) || "falso".equalsIgnoreCase(str);
    }

    private void moverOperandoARegistro(String operandoStr, String registro, boolean esContextoFlotante) {
        String regUpper = registro.toUpperCase();
        if (operandoStr.contains(".") && operandoStr.matches("-?\\d*\\.\\d+")) { 
            double dVal = Double.parseDouble(operandoStr);
            int scaledVal = (int) Math.round(dVal * FLOAT_SCALE);
            codigoCode.append(TAB).append("MOV ").append(regUpper).append(", ").append(scaledVal).append(NL);
        } else if (isNumeric(operandoStr)) {
            int val = Integer.parseInt(operandoStr);
            if (esContextoFlotante) { 
                codigoCode.append(TAB).append("MOV ").append(regUpper).append(", ").append(val * FLOAT_SCALE).append(NL);
            } else {
                codigoCode.append(TAB).append("MOV ").append(regUpper).append(", ").append(val).append(NL);
            }
        } else if (isBooleanLiteral(operandoStr)) {
            codigoCode.append(TAB).append("MOV ").append(regUpper).append(", ").append(operandoStr.equalsIgnoreCase("verdadero") ? 1 : 0).append(NL);
        } else { // Variable
            codigoCode.append(TAB).append("MOV ").append(regUpper).append(", ").append(operandoStr.toUpperCase()).append(NL);
        }
    }

    private void traducirAsignacionConstante(String variable, String valorEnsamblador) { 
        codigoCode.append(TAB).append("MOV WORD PTR ").append(variable.toUpperCase()).append(", ").append(valorEnsamblador).append(NL);
    }
    
    private void traducirAsignacionCadenaLiteral(String varTexto, String literal) {
        String etiquetaLiteral = cadenasLiterales.get(literal);
        if (etiquetaLiteral == null) {
            etiquetaLiteral = "LIT_STR" + contadorCadenasLiterales++;
            cadenasLiterales.put(literal, etiquetaLiteral); 
        }
        codigoCode.append(TAB).append("LEA SI, ").append(etiquetaLiteral.toUpperCase()).append(NL);
        codigoCode.append(TAB).append("LEA DI, ").append(varTexto.toUpperCase()).append(NL);
        codigoCode.append(TAB).append("ADD DI, 2").append(NL);
        String loopLabel = "CPYSTR_" + varTexto.toUpperCase().replaceAll("[^A-Za-z0-9]", ""); 
        String endLoopLabel = "ENDCPY_" + varTexto.toUpperCase().replaceAll("[^A-Za-z0-9]", "");
        String countReg = "CX"; 
        codigoCode.append(TAB).append("XOR ").append(countReg).append(", ").append(countReg).append(NL);
        codigoCode.append(loopLabel).append(":").append(NL);
        codigoCode.append(TAB).append("MOV AL, [SI]").append(NL);
        codigoCode.append(TAB).append("CMP AL, '$'").append(NL);
        codigoCode.append(TAB).append("JE ").append(endLoopLabel).append(NL);
        codigoCode.append(TAB).append("MOV [DI], AL").append(NL);
        codigoCode.append(TAB).append("INC SI").append(NL);
        codigoCode.append(TAB).append("INC DI").append(NL);
        codigoCode.append(TAB).append("INC ").append(countReg).append(NL);
        codigoCode.append(TAB).append("CMP ").append(countReg).append(", ").append(MAX_STRING_LEN).append(NL);
        codigoCode.append(TAB).append("JL ").append(loopLabel).append(NL); 
        codigoCode.append(endLoopLabel).append(":").append(NL);
        // Mover CL (byte bajo de CX, que contiene la cuenta) directamente al byte de longitud del buffer.
        // No es necesario pasar por AL a menos que haya una razón específica.
        codigoCode.append(TAB).append("MOV BYTE PTR [").append(varTexto.toUpperCase()).append("+1], CL").append(TAB).append("; Guardar longitud (de CL) en el 2do byte del buffer").append(NL);
    }

    private void traducirAsignacionVariable(String varDestino, String varFuente) { 
        String tipoDest = getTipoVariable(varDestino);
        String tipoSrc = getTipoVariable(varFuente);

        if ("texto".equals(tipoDest) && "texto".equals(tipoSrc)) {
            codigoCode.append(TAB).append("LEA SI, ").append(varFuente.toUpperCase()).append(NL);
            codigoCode.append(TAB).append("LEA DI, ").append(varDestino.toUpperCase()).append(NL);
            codigoCode.append(TAB).append("MOV CX, ").append(MAX_STRING_LEN + 2).append(NL); 
            codigoCode.append(TAB).append("REP MOVSB").append(NL);
        } else if (!"texto".equals(tipoDest) && !"texto".equals(tipoSrc)){ 
            codigoCode.append(TAB).append("MOV AX, ").append(varFuente.toUpperCase()).append(NL);
            codigoCode.append(TAB).append("MOV ").append(varDestino.toUpperCase()).append(", AX").append(NL);
        } else {
            codigoCode.append(TAB).append("; ADVERTENCIA: Asignación de tipos mixtos no soportada directamente (texto y num/flot): ").append(varDestino).append(" = ").append(varFuente).append(NL);
        }
    }

     private void traducirOperacionUnaria(String resultado, String operando) {
        // Asumir que el operando no es texto
        codigoCode.append(TAB).append("MOV AX, ").append(operando.toUpperCase()).append(NL);
        codigoCode.append(TAB).append("NEG AX").append(NL);
        codigoCode.append(TAB).append("MOV ").append(resultado.toUpperCase()).append(", AX").append(NL);
    }

    private void traducirOperacionBinaria(String resultado, String op1Str, String operador, String op2Str, boolean resultadoEsFlot) {
        // Asumir que los operandos no son texto
        moverOperandoARegistro(op1Str, "AX", resultadoEsFlot); 
        
        if (op2Str.contains(".") && op2Str.matches("-?\\d*\\.\\d+")) { 
            double dVal = Double.parseDouble(op2Str);
            int scaledVal = (int) Math.round(dVal * FLOAT_SCALE);
            codigoCode.append(TAB).append("MOV BX, ").append(scaledVal).append(NL);
        } else if (isNumeric(op2Str)) { 
            int val = Integer.parseInt(op2Str);
            if (resultadoEsFlot) codigoCode.append(TAB).append("MOV BX, ").append(val * FLOAT_SCALE).append(NL);
            else codigoCode.append(TAB).append("MOV BX, ").append(val).append(NL);
        } else { 
            codigoCode.append(TAB).append("MOV BX, ").append(op2Str.toUpperCase()).append(NL);
        }

        switch (operador) {
            case "+": codigoCode.append(TAB).append("ADD AX, BX").append(NL); break;
            case "-": codigoCode.append(TAB).append("SUB AX, BX").append(NL); break;
            case "*":
                codigoCode.append(TAB).append("IMUL BX").append(NL);
                if (resultadoEsFlot) {
                    codigoCode.append(TAB).append("MOV CX, ").append(FLOAT_SCALE).append(NL);
                    codigoCode.append(TAB).append("CWD").append(NL);
                    codigoCode.append(TAB).append("IDIV CX").append(NL);
                }
                break;
            case "/":
                if (resultadoEsFlot) {
                    codigoCode.append(TAB).append("MOV CX, ").append(FLOAT_SCALE).append(NL);
                    codigoCode.append(TAB).append("IMUL CX").append(NL);
                }
                codigoCode.append(TAB).append("CWD").append(NL);
                codigoCode.append(TAB).append("IDIV BX").append(NL);
                break;
            default: codigoCode.append(TAB).append("; ERROR OpBinario '").append(operador).append("'").append(NL); return;
        }
        codigoCode.append(TAB).append("MOV ").append(resultado.toUpperCase()).append(", AX").append(NL);
    }
    
    private void traducirSaltoCondicional(String op1Str, String comparador, String op2Str, String etiquetaDestino) {
        // Asumir que los operandos no son texto
        boolean op1IsLitOrVarFlot = getTipoVariable(op1Str).equals("flot") || (op1Str.contains(".") && op1Str.matches("-?\\d*\\.\\d+"));
        boolean op2IsLitOrVarFlot = getTipoVariable(op2Str).equals("flot") || (op2Str.contains(".") && op2Str.matches("-?\\d*\\.\\d+"));
        boolean contextoFlot = op1IsLitOrVarFlot || op2IsLitOrVarFlot;

        moverOperandoARegistro(op1Str, "AX", contextoFlot);
        String tempReg = "BX"; // Solo para el caso de op2 siendo un flotante literal

        if (op2Str.contains(".") && op2Str.matches("-?\\d*\\.\\d+")) {
            double dVal = Double.parseDouble(op2Str);
            int scaledVal = (int) Math.round(dVal * FLOAT_SCALE);
            codigoCode.append(TAB).append("MOV ").append(tempReg).append(", ").append(scaledVal).append(NL);
            codigoCode.append(TAB).append("CMP AX, ").append(tempReg).append(NL);
        } else if (isNumeric(op2Str)) {
            int val = Integer.parseInt(op2Str);
            if (contextoFlot) codigoCode.append(TAB).append("CMP AX, ").append(val * FLOAT_SCALE).append(NL);
            else codigoCode.append(TAB).append("CMP AX, ").append(val).append(NL);
        } else if (isBooleanLiteral(op2Str)) {
             codigoCode.append(TAB).append("CMP AX, ").append(op2Str.equalsIgnoreCase("verdadero") ? 1 : 0).append(NL);
        } else { 
            codigoCode.append(TAB).append("CMP AX, ").append(op2Str.toUpperCase()).append(NL);
        }
        
        String instr;
        switch (comparador) { 
            case "==": instr = "JE"; break; case "!=": instr = "JNE"; break;
            case "<":  instr = "JL"; break; case ">":  instr = "JG"; break;
            case "<=": instr = "JLE"; break; case ">=": instr = "JGE"; break;
            default: codigoCode.append(TAB).append("; ERROR Comp '").append(comparador).append("'").append(NL); return;
        }
        codigoCode.append(TAB).append(instr).append(" ").append(etiquetaDestino.toUpperCase()).append(NL);
    }
    private void traducirSaltoIncondicional(String etiquetaDestino) {
        codigoCode.append(TAB).append("JMP ").append(etiquetaDestino.toUpperCase()).append(NL);
    }
    private void traducirEtiqueta(String nombreEtiqueta) {
        codigoCode.append(nombreEtiqueta.toUpperCase()).append(":").append(NL);
    }

    private void traducirEscrituraCadenaLiteral(String cadena, boolean conSaltoLinea) {
        String etiqueta = cadenasLiterales.get(cadena);
        if (etiqueta == null) {
            etiqueta = "STR_LIT" + contadorCadenasLiterales++; 
            cadenasLiterales.put(cadena, etiqueta);
        }
        codigoCode.append(TAB).append("LEA DX, ").append(etiqueta.toUpperCase()).append(NL);
        codigoCode.append(TAB).append("MOV AH, 09h").append(NL);
        codigoCode.append(TAB).append("INT 21h").append(NL);
        if (conSaltoLinea) imprimirNuevaLineaManualASM();
    }

    private void traducirEscrituraVariable(String variable, boolean conSaltoLinea) {
        String tipoVar = getTipoVariable(variable);
        
        if ("texto".equals(tipoVar)) {
            codigoCode.append(TAB).append("LEA DX, ").append(variable.toUpperCase()).append(NL);
            codigoCode.append(TAB).append("CALL PRINT_BUFFERED_STRING").append(NL);
        } else if ("flot".equals(tipoVar)) {
            codigoCode.append(TAB).append("MOV AX, ").append(variable.toUpperCase()).append(NL);
            codigoCode.append(TAB).append("CALL PRINT_FIXED_POINT").append(NL);
        } else { 
            codigoCode.append(TAB).append("MOV AX, ").append(variable.toUpperCase()).append(NL);
            codigoCode.append(TAB).append("CALL PRINT_NUM").append(NL);
        }
        if (conSaltoLinea) imprimirNuevaLineaManualASM();
    }

    private void imprimirNuevaLineaManualASM() {
        codigoCode.append(TAB).append("LEA DX, NEWLINE_STR").append(NL);
        codigoCode.append(TAB).append("MOV AH, 09h").append(NL);
        codigoCode.append(TAB).append("INT 21h").append(NL);
    }

    private void traducirLecturaNumero(String variable) { 
         codigoCode.append(TAB).append("CALL SCAN_NUM").append(NL);
         String tipoDestino = getTipoVariable(variable);
         if ("flot".equals(tipoDestino)) {
            codigoCode.append(TAB).append("MOV AX, CX").append(NL); 
            codigoCode.append(TAB).append("MOV BX, ").append(FLOAT_SCALE).append(NL);
            codigoCode.append(TAB).append("IMUL BX").append(NL); 
            codigoCode.append(TAB).append("MOV ").append(variable.toUpperCase()).append(", AX").append(NL);
         } else { 
            codigoCode.append(TAB).append("MOV ").append(variable.toUpperCase()).append(", CX").append(NL);
         }
    }

    private void traducirLecturaTexto(String variable) {
        codigoCode.append(TAB).append("LEA DX, ").append(variable.toUpperCase()).append(NL);
        codigoCode.append(TAB).append("MOV AH, 0AH").append(NL);
        codigoCode.append(TAB).append("INT 21H").append(NL);
    }
    
    private String generarRutinaPrintFixedPoint() { 
        StringBuilder sb = new StringBuilder();
        sb.append(NL).append("; PRINT_FIXED_POINT ... (detalles omitidos por brevedad)").append(NL);
        sb.append("PRINT_FIXED_POINT PROC NEAR").append(NL);
        sb.append(TAB).append("PUSH AX").append(NL).append(TAB).append("PUSH BX").append(NL).append(TAB).append("PUSH CX").append(NL).append(TAB).append("PUSH DX").append(NL);
        sb.append(TAB).append("CMP AX, 0").append(NL).append(TAB).append("JGE PFP_POSITIVE").append(NL);
        sb.append(TAB).append("PUSH AX").append(NL).append(TAB).append("MOV DL, '-'").append(NL).append(TAB).append("MOV AH, 02H").append(NL).append(TAB).append("INT 21H").append(NL).append(TAB).append("POP AX").append(NL).append(TAB).append("NEG AX").append(NL);
        sb.append("PFP_POSITIVE:").append(NL);
        sb.append(TAB).append("MOV BX, ").append(FLOAT_SCALE).append(NL).append(TAB).append("XOR DX, DX").append(NL).append(TAB).append("DIV BX").append(NL);
        sb.append(TAB).append("PUSH DX").append(NL).append(TAB).append("CALL PRINT_NUM").append(NL);
        sb.append(TAB).append("LEA DX, DECIMAL_POINT_CHAR").append(NL).append(TAB).append("MOV AH, 09H").append(NL).append(TAB).append("INT 21H").append(NL);
        sb.append(TAB).append("POP AX").append(NL);
        sb.append(TAB).append("MOV CX, AX").append(NL).append(TAB).append("CMP CX, 10").append(NL).append(TAB).append("JGE PFP_FRAC_GE10").append(NL);
        sb.append(TAB).append("MOV DL, '0'").append(NL).append(TAB).append("MOV AH, 02H").append(NL).append(TAB).append("INT 21H").append(NL);
        sb.append("PFP_FRAC_GE10:").append(NL);
        sb.append(TAB).append("MOV AX, CX").append(NL).append(TAB).append("CALL PRINT_NUM").append(NL);
        sb.append(TAB).append("POP DX").append(NL).append(TAB).append("POP CX").append(NL).append(TAB).append("POP BX").append(NL).append(TAB).append("POP AX").append(NL).append(TAB).append("RET").append(NL);
        sb.append("PRINT_FIXED_POINT ENDP").append(NL);
        return sb.toString();
    }

    private String generarRutinaPrintBufferedString() { 
        StringBuilder sb = new StringBuilder();
        sb.append(NL).append("; PRINT_BUFFERED_STRING ... (detalles omitidos por brevedad)").append(NL);
        sb.append("PRINT_BUFFERED_STRING PROC NEAR").append(NL);
        sb.append(TAB).append("PUSH AX").append(NL).append(TAB).append("PUSH CX").append(NL).append(TAB).append("PUSH DX").append(NL).append(TAB).append("PUSH SI").append(NL);
        sb.append(TAB).append("MOV SI, DX").append(NL).append(TAB).append("MOV CL, [SI+1]").append(NL).append(TAB).append("XOR CH, CH").append(NL).append(TAB).append("ADD SI, 2").append(NL);
        sb.append(TAB).append("JCXZ PBS_END").append(NL);
        sb.append("PBS_LOOP:").append(NL);
        sb.append(TAB).append("MOV DL, [SI]").append(NL).append(TAB).append("MOV AH, 02H").append(NL).append(TAB).append("INT 21H").append(NL);
        sb.append(TAB).append("INC SI").append(NL).append(TAB).append("LOOP PBS_LOOP").append(NL);
        sb.append("PBS_END:").append(NL);
        sb.append(TAB).append("POP SI").append(NL).append(TAB).append("POP DX").append(NL).append(TAB).append("POP CX").append(NL).append(TAB).append("POP AX").append(NL).append(TAB).append("RET").append(NL);
        sb.append("PRINT_BUFFERED_STRING ENDP").append(NL);
        return sb.toString();
    }
    
    public ArrayList<VariableInfo> getTablaDeVariablesUtilizadas() {
        ArrayList<VariableInfo> listaCompleta = new ArrayList<>(this.tablaDeSimbolos.values());
        for (Map.Entry<String, String> entry : this.cadenasLiterales.entrySet()) {
            listaCompleta.add(new VariableInfo(entry.getValue().toUpperCase(), "texto_literal", "\"" + entry.getKey() + "\""));
        }
        return listaCompleta;
    }

    public static void main(String[] args) {
        String baseName = "demostracion_final"; 
        String inputMpPath = baseName + ".mp";

        Path mpPath = Paths.get(inputMpPath);
        Path parentDir = mpPath.getParent() != null ? mpPath.getParent() : Paths.get(".");
        Path tacPath = parentDir.resolve(baseName + ".3D");
        
        // Usar el TAC proporcionado en la pregunta
        crearArchivoTACDesdePregunta(tacPath.toString());

        EnsambladorX86 generador = new EnsambladorX86();
        try {
            generador.generarCodigo(inputMpPath); // inputMpPath se usa para derivar .3D y .asm
            System.out.println("\n--- Tabla de Variables Utilizadas ---");
            ArrayList<VariableInfo> tablaVars = generador.getTablaDeVariablesUtilizadas();
            for (VariableInfo vi : tablaVars) {
                System.out.println(vi.toString());
            }
            System.out.println("-----------------------------------");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

     private static void crearArchivoTACDesdePregunta(String nombreArchivo3D) {
        Path ruta = Paths.get(nombreArchivo3D);
        // if (!Files.exists(ruta)) { // Sobrescribir siempre para esta prueba
             System.out.println("Creando archivo TAC desde la pregunta: " + ruta.toAbsolutePath());
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta.toFile()))) {
                 writer.write("t1=2+2;\n");
                 writer.write("z=t1;\n"); // z será flot porque t1 será flot si la asignación a z la hace flot
                                          // Para que z sea flot desde el inicio de t1=2+2, la declaración de z debe procesarse antes.
                                          // O, el compilador del lenguaje fuente debe generar t1=2.0+2.0; si sabe que z es flot.
                                          // Con la pre-pasada, si hay "flot z;" antes, z será flot.
                 writer.write("flot z;\n"); // DECLARACIÓN DE TIPO (adaptada a la nueva sintaxis)
                 writer.write("num a;\n");
                 writer.write("texto nombre;\n");
                 writer.write("num i;\n"); // Para el bucle
                 writer.write("num t2;\n"); // Para el bucle
                 writer.write("flot t3;\n"); // Para 1.0/3.0

                 writer.write("escribirLinea \"Holaaa\";\n");
                 writer.write("escribir \"2 mas 2 es \";\n"); // Se espera 4.00 si z es flot
                 writer.write("z;\n");
                 
                 writer.write("i=1;\n");
                 writer.write("L2:\n");
                 writer.write("IF i < 4 goto L4;\n");
                 writer.write("goto L5;\n");
                 writer.write("L3:\n");
                 writer.write("t2=i+1;\n");
                 writer.write("i=t2;\n");
                 writer.write("goto L2;\n");
                 writer.write("L4:\n");
                 writer.write("escribir \"numero \";\n");
                 writer.write("i;\n");
                 writer.write("goto L3;\n");
                 writer.write("L5:\n");
                 
                 writer.write("t3=1.0/3.0;\n");
                 writer.write("z=t3;\n");
                 writer.write("escribirLinea z;\n"); 
                 
                 writer.write("escribirLinea \"Escribe un número (1-2): \";\n");
                 writer.write("leer a;\n"); 
                 
                 writer.write("goto L8;\n"); 
                 writer.write("L10:\n");
                 writer.write("escribirLinea \"Uno\";\n");
                 writer.write("goto L9;\n");
                 writer.write("L11:\n");
                 writer.write("escribirLinea \"Dos\";\n");
                 writer.write("goto L9;\n");
                 writer.write("L12:\n");
                 writer.write("escribirLinea \"Otro número\";\n");
                 writer.write("goto L9;\n");
                 writer.write("L8:\n");
                 writer.write("IF a == 1 goto L10;\n");
                 writer.write("IF a == 2 goto L11;\n");
                 writer.write("goto L12;\n");
                 writer.write("L9:\n"); 
                 
                 writer.write("escribirLinea \"Escribe tu nombre: \";\n"); 
                 writer.write("leer nombre;\n"); 
                 writer.write("escribir \"Tu nombre es \";\n"); 
                 writer.write("nombre;\n");
                 
            } catch (IOException e) { System.err.println("No se pudo crear el archivo TAC de prueba: " + e.getMessage()); }
        // } else {
        //      System.out.println("Usando archivo TAC existente: " + ruta.toAbsolutePath());
        // }
     }
}