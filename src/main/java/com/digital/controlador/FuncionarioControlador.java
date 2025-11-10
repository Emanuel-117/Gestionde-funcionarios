/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digital.controlador;

import com.digital.dao.DAOException;
import com.digital.dao.FuncionarioDAO;
import com.digital.modelo.Funcionario;
import java.util.Date;
import java.util.List;

public class FuncionarioControlador {
    
    private final FuncionarioDAO dao;
    
    public FuncionarioControlador() {
        this.dao = new FuncionarioDAO();
    }
    
    public List<Funcionario> obtenerTodos() throws DAOException {
        return dao.obtenerTodos();
    }
    
    public Funcionario obtenerPorId(String tipoId, String numId) throws DAOException {
        return dao.obtenerPorId(tipoId, numId);
    }
    
    public void crear(Funcionario funcionario) throws DAOException {
        validarDatos(funcionario);
        
        Funcionario existe = dao.obtenerPorId(
            funcionario.getTipoIdentificacion(), 
            funcionario.getNumeroIdentificacion()
        );
        
        if (existe != null) {
            throw new IllegalArgumentException("Ya existe un funcionario con esa identificación");
        }
        
        dao.crear(funcionario);
    }
    
    public void actualizar(Funcionario funcionario) throws DAOException {
        validarDatos(funcionario);
        
        Funcionario existe = dao.obtenerPorId(
            funcionario.getTipoIdentificacion(), 
            funcionario.getNumeroIdentificacion()
        );
        
        if (existe == null) {
            throw new IllegalArgumentException("No se encontró el funcionario para actualizar");
        }
        
        dao.actualizar(funcionario);
    }
    
    public void eliminar(String tipoId, String numId) throws DAOException {
        Funcionario existe = dao.obtenerPorId(tipoId, numId);
        
        if (existe == null) {
            throw new IllegalArgumentException("No se encontró el funcionario para eliminar");
        }
        
        dao.eliminar(tipoId, numId);
    }
    
    private void validarDatos(Funcionario f) {
        if (f == null) {
            throw new IllegalArgumentException("Funcionario no puede ser null");
        }
        
        if (f.getTipoIdentificacion() == null || f.getTipoIdentificacion().trim().isEmpty()) {
            throw new IllegalArgumentException("Tipo de identificación es obligatorio");
        }
        
        if (f.getNumeroIdentificacion() == null || f.getNumeroIdentificacion().trim().isEmpty()) {
            throw new IllegalArgumentException("Número de identificación es obligatorio");
        }
        
        if (f.getNombres() == null || f.getNombres().trim().isEmpty()) {
            throw new IllegalArgumentException("Nombres es obligatorio");
        }
        
        if (f.getApellidos() == null || f.getApellidos().trim().isEmpty()) {
            throw new IllegalArgumentException("Apellidos es obligatorio");
        }
        
        if (f.getFechaNacimiento() == null) {
            throw new IllegalArgumentException("Fecha de nacimiento es obligatoria");
        }
        
        if (f.getFechaNacimiento().after(new Date())) {
            throw new IllegalArgumentException("Fecha de nacimiento no puede ser futura");
        }
    }
    
    public boolean existe(String tipoId, String numId) throws DAOException {
        return dao.obtenerPorId(tipoId, numId) != null;
    }
    
    public int contarFuncionarios() throws DAOException {
        return dao.obtenerTodos().size();
    }
}