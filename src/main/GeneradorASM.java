package main;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;

public class GeneradorASM {

    public int contadorTemp = 0;
    public int contadorEtiq = 0;
    private ArrayList codigoASM_TMP, declaracionesASM_TMP;
    private PrintStream codigoASM = System.out;
   
    public void crearArchivoCodigoASM(String rutaArchivo) {
        String intermedio = rutaArchivo;
        intermedio = intermedio.replace(".mp", ".asm");
        try {
            this.codigoASM = new PrintStream(new FileOutputStream(intermedio));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String nuevaTemp() {
        contadorTemp++;
        return "t" + contadorTemp;
    }

    public String nuevaEtiq() {
        contadorEtiq++;
        return "L" + contadorEtiq;
    }

    public void cerrarArchivoCodigoASM() {
        codigoASM.close();
    }
    
    public void reiniciarContadores() {
        contadorEtiq = 0;
        contadorTemp = 0;
    }

    void convertirDeclaracionesASM(HashMap<String, Simbolo> identificadores) {
        declaracionesASM_TMP.add("");
        for(Simbolo simb:identificadores.values()) {
            switch(simb.getTipo().toLowerCase()) {
                case "texto":
                    if(simb.getValor().equals("10,13")) {
                        simb.setValor("10,13, '$'");
                        declaracionesASM_TMP.add(simb.getIdent() + " db " + simb.getValor());
                    } else if(simb.getValor().equals("")) {
                        declaracionesASM_TMP.add(simb.getIdent() + " db " + simb.getValor());
                    } else {
                        simb.setValor(simb.getValor().replace("\"", ""));
                        simb.setValor("'" + simb.getValor() + "$'");
                        declaracionesASM_TMP.add(simb.getIdent() + " db " + simb.getValor());
                    }
                    break;
                case "num":
                case "flot":
                    declaracionesASM_TMP.add(simb.getIdent() + " db " + simb.getValor());
                    break;
            }
        }
        declaracionesASM_TMP.add("");
        declaracionesASM_TMP.add(".code");
        declaracionesASM_TMP.add("mov ax,@data");
    }

    void CuerpoTemporalASM(String operacion, String operando1, String operando2, String resultado) {
        String etiqTemp1, etiqTemp2;
        codigoASM_TMP.add("");
        switch (operacion.toUpperCase()) {
            case "ASIGNACION_VALOR":
                
                break;
            case "ASIGNACION_VARIABLE":
                
                break;
            case "escribir_CADENA":
                imprimirCadena(resultado);
                break;
            case "escribirLinea_CADENA":
                imprimirCadena(resultado);
                saltoLinea();
                break;
            case "escribir_NUMERO":
                imprimirNumero(resultado);
                break;
            case "escribirLinea_NUMERO":
                imprimirNumero(resultado);
                saltoLinea();
                break;
            case "READ":
                imprimirNumero(resultado);
                break;
            default:
                System.err.println("Error en la generación de código ensamblador");
        }
    }
    
    public void imprimirCadena(String texto)
    {
      codigoASM_TMP.add("mov ah,09");
      codigoASM_TMP.add("lea dx,"+texto);
      codigoASM_TMP.add("int 21h");  
    }
    
    private void imprimirNumero(String resultado) {
        
    }

    private void saltoLinea() {
     codigoASM_TMP.add(" -- salto de linea --");    
    }

    void guardarCuerpoASM() {
        codigoASM.print(codigoASM_TMP);
    }

    void guardarDeclaracionesASM() {
        codigoASM.print(declaracionesASM_TMP);
    }
}
