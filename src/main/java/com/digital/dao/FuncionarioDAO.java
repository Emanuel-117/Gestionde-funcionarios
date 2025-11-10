package com.digital.dao;

import com.digital.conexion.DBManager;
import com.digital.modelo.Funcionario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {
    
    private static final String SQL_INSERT = 
        "INSERT INTO FUNCIONARIOS (tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    
    private static final String SQL_SELECT_ID = 
        "SELECT * FROM FUNCIONARIOS WHERE tipo_identificacion = ? AND numero_identificacion = ?";
    
    private static final String SQL_UPDATE = 
        "UPDATE FUNCIONARIOS SET nombres=?, apellidos=?, estado_civil=?, sexo=?, direccion=?, telefono=?, fecha_nacimiento=? WHERE tipo_identificacion = ? AND numero_identificacion = ?";
    
    private static final String SQL_DELETE = 
        "DELETE FROM FUNCIONARIOS WHERE tipo_identificacion = ? AND numero_identificacion = ?";
    
    private static final String SQL_SELECT_ALL = 
        "SELECT * FROM FUNCIONARIOS ORDER BY apellidos, nombres";

    private Funcionario convertir(ResultSet rs) throws SQLException {
        Funcionario f = new Funcionario();
        f.setTipoIdentificacion(rs.getString("tipo_identificacion"));
        f.setNumeroIdentificacion(rs.getString("numero_identificacion"));
        f.setNombres(rs.getString("nombres"));
        f.setApellidos(rs.getString("apellidos"));
        f.setEstadoCivil(rs.getString("estado_civil"));
        f.setSexo(rs.getString("sexo"));
        f.setDireccion(rs.getString("direccion"));
        f.setTelefono(rs.getString("telefono"));
        f.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
        return f;
    }

    public void crear(Funcionario f) throws DAOException {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBManager.getConnection();
            ps = conn.prepareStatement(SQL_INSERT);
            
            ps.setString(1, f.getTipoIdentificacion());
            ps.setString(2, f.getNumeroIdentificacion());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setString(5, f.getEstadoCivil());
            ps.setString(6, f.getSexo());
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            ps.setDate(9, new java.sql.Date(f.getFechaNacimiento().getTime()));

            if (ps.executeUpdate() == 0) {
                throw new DAOException("No se pudo insertar el funcionario.");
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error SQL al crear: " + e.getMessage(), e);
        } finally {
            cerrarRecursos(null, ps, conn);
        }
    }

    public Funcionario obtenerPorId(String tipoId, String numId) throws DAOException {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Funcionario funcionario = null;
        
        try {
            conn = DBManager.getConnection();
            ps = conn.prepareStatement(SQL_SELECT_ID);
            ps.setString(1, tipoId);
            ps.setString(2, numId);
            rs = ps.executeQuery();

            if (rs.next()) {
                funcionario = convertir(rs);
            }
        } catch (SQLException e) {
            throw new DAOException("Error SQL al buscar: " + e.getMessage(), e);
        } finally {
            cerrarRecursos(rs, ps, conn);
        }
        return funcionario;
    }

    public List<Funcionario> obtenerTodos() throws DAOException {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Funcionario> lista = new ArrayList<>();
        
        try {
            conn = DBManager.getConnection();
            ps = conn.prepareStatement(SQL_SELECT_ALL);
            rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(convertir(rs));
            }
        } catch (SQLException e) {
            throw new DAOException("Error SQL al listar: " + e.getMessage(), e);
        } finally {
            cerrarRecursos(rs, ps, conn);
        }
        return lista;
    }

    public void actualizar(Funcionario f) throws DAOException {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBManager.getConnection();
            ps = conn.prepareStatement(SQL_UPDATE);
            
            ps.setString(1, f.getNombres());
            ps.setString(2, f.getApellidos());
            ps.setString(3, f.getEstadoCivil());
            ps.setString(4, f.getSexo());
            ps.setString(5, f.getDireccion());
            ps.setString(6, f.getTelefono());
            ps.setDate(7, new java.sql.Date(f.getFechaNacimiento().getTime()));
            ps.setString(8, f.getTipoIdentificacion());
            ps.setString(9, f.getNumeroIdentificacion());

            if (ps.executeUpdate() == 0) {
                throw new DAOException("No se pudo actualizar.");
            }
        } catch (SQLException e) {
            throw new DAOException("Error SQL al actualizar: " + e.getMessage(), e);
        } finally {
            cerrarRecursos(null, ps, conn);
        }
    }

    public void eliminar(String tipoId, String numId) throws DAOException {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBManager.getConnection();
            ps = conn.prepareStatement(SQL_DELETE);
            ps.setString(1, tipoId);
            ps.setString(2, numId);

            if (ps.executeUpdate() == 0) {
                throw new DAOException("No se pudo eliminar.");
            }
        } catch (SQLException e) {
            throw new DAOException("Error SQL al eliminar: " + e.getMessage(), e);
        } finally {
            cerrarRecursos(null, ps, conn);
        }
    }

    private void cerrarRecursos(ResultSet rs, PreparedStatement ps, Connection conn) {
        try { if (rs != null) rs.close(); } catch (SQLException e) {}
        try { if (ps != null) ps.close(); } catch (SQLException e) {}
        try { if (conn != null) conn.close(); } catch (SQLException e) {}
    }
}
