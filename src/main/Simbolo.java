package main;

import java.util.Arrays;

public class Simbolo {
    
    private String[] tiposNumericos = {"num", "flot"};
    private String tipo;
    private String ident;
    private String valor;
    private String varconst;

    public Simbolo(String tipo, String ident, String valor, String varconst) {
        this.tipo = tipo;
        this.ident = ident;
        this.valor = valor;
        this.varconst = varconst;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getIdent() {
        return ident;
    }

    public void setIdent(String ident) {
        this.ident = ident;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getVarconst() {
        return varconst;
    }

    public void setVarconst(String varconst) {
        this.varconst = varconst;
    }
    
    public boolean isTipoNumeric() {
        return Arrays.asList(tiposNumericos).contains(tipo.toLowerCase());
    }
    
}
