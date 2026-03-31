package main;

import java.io.FileOutputStream;
import java.io.PrintStream;

public class Generador3D {

    public int contadorTemp = 0;
    public int contadorEtiq = 0;
    public PrintStream out = System.out;

    public void crearArchivoCodigo3D(String rutaArchivo) {
        String intermedio = rutaArchivo;
        intermedio = intermedio.replace(".mp", ".3D");
        try {
            this.out = new PrintStream(new FileOutputStream(intermedio));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void gc(String operacion, String operando1, String operando2, String resultado) {
        switch (operacion) {
            case "+":
            case "-":
            case "*":
            case "/":
                out.println(resultado + "=" + operando1 + operacion + operando2 + ";");
                //System.out.println(resultado+"="+operando1+operacion+operando2+";");
                break;
            case "mod":
            case "div":
                out.println(resultado + "=" + operando1 + " " + operacion + " " + operando2 + ";");
                //System.out.println(resultado+"="+operando1+" "+operacion+" "+operando2+";");
                break;
            case "=":
            case "ASIGNACION":
                out.println(resultado + "=" + operando1 + ";");
                //System.out.println(resultado+"="+operando1+";");
                break;
            case "GOTO":
                out.println("goto " + resultado + ";");
                break;
            case "LABEL":
                out.println(resultado + ":");
                break;
            case "escribir":
            case "escribirLinea":
                out.println(operacion + " " + resultado + ";");
                break;
            case "IF":
                out.println(operacion + " " + operando1 + " goto " + resultado);
                break;
            case "leer":
                out.println(operacion + " " + resultado + ";");
                break;
            case "++":
                out.println(operando2 + "=" + operando1 + "+1;");
                out.println(operando1 + "=" + operando2 + ";");
                break;
            case "--":
                out.println(operando2 + "=" + operando1 + "-1;");
                out.println(operando1 + "=" + operando2 + ";");
                break;
            case "DECLARACION":
                out.println(resultado + ";");
                break;
            default:
                System.err.println("Error en la generación de código");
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

    public void cerrarArchivoCodigo3D() {
        out.close();
    }
    
    public void reiniciarContadores() {
        contadorEtiq = 0;
        contadorTemp = 0;
    }
}
