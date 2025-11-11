/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digital.modelo;

import com.digital.modelo.Funcionario;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;


public class FuncionarioTableModel extends AbstractTableModel {

    private final List<Funcionario> data;
    private final String[] COLUMNAS = {
        "Tipo ID", "Número ID", "Nombres", "Apellidos", 
        "Estado Civil", "Sexo", "Dirección", "Teléfono", "Fecha Nac."
    };
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public FuncionarioTableModel(List<Funcionario> data) {
        this.data = data;
    }

    public void setData(List<Funcionario> newData) {
        // Actualiza la lista y notifica a la tabla para que se redibuje
        this.data.clear();
        this.data.addAll(newData);
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNAS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNAS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Funcionario funcionario = data.get(rowIndex);

        switch (columnIndex) {
            case 0: return funcionario.getTipoIdentificacion();
            case 1: return funcionario.getNumeroIdentificacion();
            case 2: return funcionario.getNombres();
            case 3: return funcionario.getApellidos();
            case 4: return funcionario.getEstadoCivil();
            case 5: return funcionario.getSexo();
            case 6: return funcionario.getDireccion();
            case 7: return funcionario.getTelefono();
            case 8: // Formatear la fecha para mostrarla como String
                Date fecha = funcionario.getFechaNacimiento();
                return fecha != null ? sdf.format(fecha) : "";
            default: return null;
        }
    }
}