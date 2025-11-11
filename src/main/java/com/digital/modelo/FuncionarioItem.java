/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digital.modelo;

import com.digital.modelo.Funcionario;
/**
 *
 * @author user
 */
 

public class FuncionarioItem {
    private final String tipoId;
    private final String numId;
    private final String displayText; // Lo que se verá en el ComboBox

    public FuncionarioItem(Funcionario f) {
        this.tipoId = f.getTipoIdentificacion();
        this.numId = f.getNumeroIdentificacion();
        this.displayText = f.getApellidos() + ", " + f.getNombres() + " (" + f.getNumeroIdentificacion() + ")";
    }

    public String getTipoId() {
        return tipoId;
    }

    public String getNumId() {
        return numId;
    }

    @Override
    public String toString() {
        return displayText;
    }
}
