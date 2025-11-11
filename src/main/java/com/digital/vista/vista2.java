/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.digital.vista;

import com.digital.modelo.FuncionarioTableModel;
import com.digital.controlador.FuncionarioControlador; 
import com.digital.dao.DAOException; 
import com.digital.modelo.Funcionario; 
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import java.util.ArrayList; 
import java.util.List;
import com.digital.modelo.FuncionarioItem;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author user
 */
public class vista2 extends javax.swing.JFrame {

    // Declaraciones de objetos de control y formato de fecha
    private final FuncionarioControlador controlador ;
    private final SimpleDateFormat sdf ;
    private final FuncionarioTableModel funcionarioTableModel;
    /**
     * Creates new form vista2
     */
public vista2() {
        
        // Inicialización en el constructor
        this.controlador = new FuncionarioControlador();
        this.sdf = new SimpleDateFormat("dd/MM/yyyy");
        // Opcional: inicializar ComboBoxes con datos (Estado Civil y Género)
        this.funcionarioTableModel = new FuncionarioTableModel(new ArrayList<>()); 
        
        initComponents();
        
        // Asignar el modelo a la JTable después de initComponents()
        jtblmostrarFuncionarios.setModel(funcionarioTableModel);
        inicializarComboBoxes();
        cargarFuncionariosCombo();
        limpiarCamposActualizar();
        actualizarTabla();
    }
/**
     * Inicializa los ComboBoxes con datos estáticos (opcional)
     */
    private void inicializarComboBoxes() {
        // Inicializar ComboBox de Estado Civil
        cbxestadoCivil.addItem("Soltero/a");
        cbxestadoCivil.addItem("Casado/a");
        cbxestadoCivil.addItem("Divorciado/a");
        cbxestadoCivil.addItem("Viudo/a");
        cbxestadoCivil.addItem("Unión Libre");
        //
        cbxestadoCivilActualizar.addItem("Soltero/a");
        cbxestadoCivilActualizar.addItem("Casado/a");
        cbxestadoCivilActualizar.addItem("Divorciado/a");
        cbxestadoCivilActualizar.addItem("Viudo/a");
        cbxestadoCivilActualizar.addItem("Unión Libre");        
        // Inicializar ComboBox de Género/Sexo
        cbxgenero.addItem("M");
        cbxgenero.addItem("F");
        cbxgenero.addItem("Otro");
        //Actualizar
        cbxgeneroActualizar.addItem("M");
        cbxgeneroActualizar.addItem("F");
        cbxgeneroActualizar.addItem("Otro");
        // Inicializar ComboBox de Tipo ID
        cbxtipoID.addItem ("CC");
        cbxtipoID.addItem ("CE");
        cbxtipoID.addItem ("PA");
        cbxtipoID.addItem ("TI");
          
    }
/**
     * Limpia todos los campos de texto en el panel de Crear.
     */
    private void limpiarCamposCrear() {
        
        jtnumId.setText("");
        jtnombres.setText("");
        jtapellidos.setText("");
        jtdireccion.setText("");
        jttelefono.setText("");
        jtfechaNacimiento.setText("");
        
        // Re-seleccionar el primer elemento en los ComboBox
        cbxestadoCivil.setSelectedIndex(0);
        cbxgenero.setSelectedIndex(0);
        cbxtipoID.setSelectedIndex (0);
    }
    private void actualizarTabla() {
        try {
            // Llama al controlador para obtener la lista de funcionarios
            List<Funcionario> funcionarios = controlador.obtenerTodos();
            
            // Pasa la lista de datos al modelo de la tabla para que se muestre
            funcionarioTableModel.setData(funcionarios);
            
        } catch (DAOException e) {
            // Manejo de errores de acceso a datos
            JOptionPane.showMessageDialog(this, 
                    "❌ Error al cargar datos de la base de datos: " + e.getMessage(), 
                    "Error de Carga", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    private void cargarFuncionariosCombo() {
        // Limpiar el ComboBox antes de recargar
        cbxactualizarFuncionarios.removeAllItems();
        cbxactualizarFuncionarios.addItem("--- Seleccione un Funcionario ---");
        
        try {
            List<Funcionario> funcionarios = controlador.obtenerTodos();
            
            for (Funcionario f : funcionarios) {
                // Añade un FuncionarioItem al ComboBox
                cbxactualizarFuncionarios.addItem(new FuncionarioItem(f));
            }
        } catch (DAOException e) {
            JOptionPane.showMessageDialog(this, 
                    "❌ Error al cargar funcionarios en ComboBox: " + e.getMessage(), 
                    "Error de Carga", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Limpia los campos de texto del panel 'Actualizar'.
     */
    private void limpiarCamposActualizar() {
        jtTipoIdActualizar.setText("");
        jtnumIdActualizar.setText("");
        jtnombresActualizar.setText("");
        jtapellidosActualizar.setText("");
        jtfechaNacimientoActualizar.setText("");
        jttelefonoActualizar.setText("");
        jtdireccionActualizar.setText("");
        
        cbxestadoCivilActualizar.setSelectedIndex(-1); // Limpiar selección
        cbxgeneroActualizar.setSelectedIndex(-1);     // Limpiar selección
        
        // Deshabilitar la edición de ID y los botones hasta que se seleccione algo válido
        jtTipoIdActualizar.setEnabled(false);
        jtnumIdActualizar.setEnabled(false);
        jbactualizar.setEnabled(false);
        jbeliminar.setEnabled(false);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        Jpcrear = new javax.swing.JPanel();
        jltipoIdCrear = new javax.swing.JLabel();
        lbnumId = new javax.swing.JLabel();
        jlnombres = new javax.swing.JLabel();
        jlapellidos = new javax.swing.JLabel();
        jlestadoCivil = new javax.swing.JLabel();
        jlsexo = new javax.swing.JLabel();
        jldireccion = new javax.swing.JLabel();
        jltelefono = new javax.swing.JLabel();
        jlfechaNacimiento = new javax.swing.JLabel();
        jtnumId = new javax.swing.JTextField();
        jtnombres = new javax.swing.JTextField();
        jtapellidos = new javax.swing.JTextField();
        jtdireccion = new javax.swing.JTextField();
        cbxestadoCivil = new javax.swing.JComboBox<>();
        cbxgenero = new javax.swing.JComboBox<>();
        jttelefono = new javax.swing.JTextField();
        jtfechaNacimiento = new javax.swing.JTextField();
        btguardar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtblmostrarFuncionarios = new javax.swing.JTable();
        cbxtipoID = new javax.swing.JComboBox<>();
        jpactualizar = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        cbxactualizarFuncionarios = new javax.swing.JComboBox<>();
        jltipoIdActualizar = new javax.swing.JLabel();
        jlnumIdActualizar = new javax.swing.JLabel();
        jtTipoIdActualizar = new javax.swing.JTextField();
        jtnumIdActualizar = new javax.swing.JTextField();
        jlnombresActualizar = new javax.swing.JLabel();
        jtnombresActualizar = new javax.swing.JTextField();
        jlapellidosActualizar = new javax.swing.JLabel();
        jtapellidosActualizar = new javax.swing.JTextField();
        jlfechaNacimientoActualizar = new javax.swing.JLabel();
        jtfechaNacimientoActualizar = new javax.swing.JTextField();
        jltelefonoActualizar = new javax.swing.JLabel();
        cbxestadoCivilActualizar = new javax.swing.JComboBox<>();
        jlastadoCivilActualizar = new javax.swing.JLabel();
        cbxgeneroActualizar = new javax.swing.JComboBox<>();
        jlgeneroActualizar = new javax.swing.JLabel();
        jtdireccionActualizar = new javax.swing.JTextField();
        jldireccionActualizar = new javax.swing.JLabel();
        jttelefonoActualizar = new javax.swing.JTextField();
        jbactualizar = new javax.swing.JButton();
        jbeliminar = new javax.swing.JButton();
        jtestadoCivilEstatico = new javax.swing.JTextField();
        jtgeneroEstatico = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Funcionarios CRUD");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 10, -1, -1));

        Jpcrear.setLayout(null);

        jltipoIdCrear.setText("Tipo de ID (CC/CE/PA/TI)");
        jltipoIdCrear.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(jltipoIdCrear);
        jltipoIdCrear.setBounds(6, 25, 147, 20);

        lbnumId.setText("Numero de identificacion");
        lbnumId.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(lbnumId);
        lbnumId.setBounds(6, 58, 147, 20);

        jlnombres.setText("Nombres");
        jlnombres.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(jlnombres);
        jlnombres.setBounds(6, 98, 66, 20);

        jlapellidos.setText("Apellidos");
        jlapellidos.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(jlapellidos);
        jlapellidos.setBounds(6, 138, 66, 20);

        jlestadoCivil.setText("Estado Civil");
        jlestadoCivil.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(jlestadoCivil);
        jlestadoCivil.setBounds(306, 22, 74, 20);

        jlsexo.setText("Genero");
        jlsexo.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(jlsexo);
        jlsexo.setBounds(306, 58, 52, 20);

        jldireccion.setText("Direcion ");
        jldireccion.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(jldireccion);
        jldireccion.setBounds(306, 98, 52, 20);

        jltelefono.setText("Telefono");
        jltelefono.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(jltelefono);
        jltelefono.setBounds(306, 138, 52, 20);

        jlfechaNacimiento.setText("Fecha de Nacimiento");
        jlfechaNacimiento.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Jpcrear.add(jlfechaNacimiento);
        jlfechaNacimiento.setBounds(6, 178, 139, 20);

        jtnumId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtnumIdActionPerformed(evt);
            }
        });
        Jpcrear.add(jtnumId);
        jtnumId.setBounds(165, 57, 89, 22);

        jtnombres.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtnombresActionPerformed(evt);
            }
        });
        Jpcrear.add(jtnombres);
        jtnombres.setBounds(90, 97, 75, 22);

        jtapellidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtapellidosActionPerformed(evt);
            }
        });
        Jpcrear.add(jtapellidos);
        jtapellidos.setBounds(90, 137, 75, 22);

        jtdireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtdireccionActionPerformed(evt);
            }
        });
        Jpcrear.add(jtdireccion);
        jtdireccion.setBounds(383, 97, 101, 22);

        cbxestadoCivil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxestadoCivilActionPerformed(evt);
            }
        });
        Jpcrear.add(cbxestadoCivil);
        cbxestadoCivil.setBounds(392, 21, 92, 22);

        cbxgenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxgeneroActionPerformed(evt);
            }
        });
        Jpcrear.add(cbxgenero);
        cbxgenero.setBounds(383, 57, 101, 22);

        jttelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jttelefonoActionPerformed(evt);
            }
        });
        Jpcrear.add(jttelefono);
        jttelefono.setBounds(383, 137, 101, 22);

        jtfechaNacimiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfechaNacimientoActionPerformed(evt);
            }
        });
        Jpcrear.add(jtfechaNacimiento);
        jtfechaNacimiento.setBounds(151, 177, 103, 22);

        btguardar.setText("GUARDAR");
        btguardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btguardarActionPerformed(evt);
            }
        });
        Jpcrear.add(btguardar);
        btguardar.setBounds(390, 180, 95, 23);

        jtblmostrarFuncionarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(jtblmostrarFuncionarios);

        Jpcrear.add(jScrollPane2);
        jScrollPane2.setBounds(6, 218, 576, 238);

        Jpcrear.add(cbxtipoID);
        cbxtipoID.setBounds(170, 20, 80, 22);

        jTabbedPane1.addTab("Crear/Ver", Jpcrear);

        jpactualizar.setLayout(null);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Actualizar funcionarios"));
        jPanel1.setLayout(null);

        jLabel2.setText("Funcionarios");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(100, 50, 80, 20);

        cbxactualizarFuncionarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxactualizarFuncionariosActionPerformed(evt);
            }
        });
        jPanel1.add(cbxactualizarFuncionarios);
        cbxactualizarFuncionarios.setBounds(10, 80, 300, 22);

        jltipoIdActualizar.setText("Tipo de ID (CC/CE/PA/TI)");
        jltipoIdActualizar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(jltipoIdActualizar);
        jltipoIdActualizar.setBounds(20, 150, 150, 20);

        jlnumIdActualizar.setText("Numero de identificacion ");
        jlnumIdActualizar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(jlnumIdActualizar);
        jlnumIdActualizar.setBounds(20, 190, 150, 20);

        jtTipoIdActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtTipoIdActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(jtTipoIdActualizar);
        jtTipoIdActualizar.setBounds(190, 150, 110, 20);

        jtnumIdActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtnumIdActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(jtnumIdActualizar);
        jtnumIdActualizar.setBounds(190, 190, 150, 22);

        jlnombresActualizar.setText("Nombres");
        jlnombresActualizar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(jlnombresActualizar);
        jlnombresActualizar.setBounds(20, 230, 80, 20);

        jtnombresActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtnombresActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(jtnombresActualizar);
        jtnombresActualizar.setBounds(190, 230, 110, 22);

        jlapellidosActualizar.setText("Apellidos");
        jlapellidosActualizar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(jlapellidosActualizar);
        jlapellidosActualizar.setBounds(20, 260, 70, 20);

        jtapellidosActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtapellidosActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(jtapellidosActualizar);
        jtapellidosActualizar.setBounds(190, 260, 110, 22);

        jlfechaNacimientoActualizar.setText("Fecha de nacimiento ");
        jlfechaNacimientoActualizar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(jlfechaNacimientoActualizar);
        jlfechaNacimientoActualizar.setBounds(20, 300, 117, 20);

        jtfechaNacimientoActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfechaNacimientoActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(jtfechaNacimientoActualizar);
        jtfechaNacimientoActualizar.setBounds(190, 300, 120, 22);

        jltelefonoActualizar.setText("Telefono ");
        jPanel1.add(jltelefonoActualizar);
        jltelefonoActualizar.setBounds(20, 420, 60, 16);

        cbxestadoCivilActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxestadoCivilActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(cbxestadoCivilActualizar);
        cbxestadoCivilActualizar.setBounds(280, 330, 72, 22);

        jlastadoCivilActualizar.setText("Estado civil");
        jPanel1.add(jlastadoCivilActualizar);
        jlastadoCivilActualizar.setBounds(20, 330, 100, 16);

        cbxgeneroActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxgeneroActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(cbxgeneroActualizar);
        cbxgeneroActualizar.setBounds(280, 360, 72, 22);

        jlgeneroActualizar.setText("Genero");
        jPanel1.add(jlgeneroActualizar);
        jlgeneroActualizar.setBounds(20, 360, 60, 16);

        jtdireccionActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtdireccionActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(jtdireccionActualizar);
        jtdireccionActualizar.setBounds(190, 390, 120, 22);

        jldireccionActualizar.setText("Direccion");
        jPanel1.add(jldireccionActualizar);
        jldireccionActualizar.setBounds(20, 390, 70, 16);

        jttelefonoActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jttelefonoActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(jttelefonoActualizar);
        jttelefonoActualizar.setBounds(190, 420, 120, 22);

        jbactualizar.setText("ACTUALIZAR");
        jbactualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbactualizarActionPerformed(evt);
            }
        });
        jPanel1.add(jbactualizar);
        jbactualizar.setBounds(380, 250, 100, 23);

        jbeliminar.setText("ELIMINAR");
        jbeliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbeliminarActionPerformed(evt);
            }
        });
        jPanel1.add(jbeliminar);
        jbeliminar.setBounds(380, 330, 100, 23);

        jtestadoCivilEstatico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtestadoCivilEstaticoActionPerformed(evt);
            }
        });
        jPanel1.add(jtestadoCivilEstatico);
        jtestadoCivilEstatico.setBounds(190, 330, 71, 22);
        jPanel1.add(jtgeneroEstatico);
        jtgeneroEstatico.setBounds(190, 360, 71, 22);

        jpactualizar.add(jPanel1);
        jPanel1.setBounds(0, 0, 580, 460);

        jTabbedPane1.addTab("Actualizar/Eliminar", jpactualizar);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 580, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jtnumIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtnumIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtnumIdActionPerformed

    private void jtnombresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtnombresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtnombresActionPerformed

    private void jtapellidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtapellidosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtapellidosActionPerformed

    private void jtdireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtdireccionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtdireccionActionPerformed

    private void cbxestadoCivilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxestadoCivilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxestadoCivilActionPerformed

    private void jttelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jttelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jttelefonoActionPerformed

    private void jtfechaNacimientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfechaNacimientoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfechaNacimientoActionPerformed

    private void btguardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btguardarActionPerformed
        // TODO add your handling code here:
        // 1. Obtener los datos de los campos de texto/comboboxes
        String tipoId = (String) cbxtipoID.getSelectedItem();
        String numId = jtnumId.getText().trim();
        String nombres = jtnombres.getText().trim();
        String apellidos = jtapellidos.getText().trim();
        String estadoCivil = (String) cbxestadoCivil.getSelectedItem();
        String sexo = (String) cbxgenero.getSelectedItem();
        String direccion = jtdireccion.getText().trim();
        String telefono = jttelefono.getText().trim();
        String fechaNacimientoStr = jtfechaNacimiento.getText().trim();
        
        // Objeto Funcionario para la creación
        Funcionario nuevoFuncionario = new Funcionario();
        Date fechaNacimiento = null;
        
        
        try {
            // 2. Parsear la fecha de nacimiento (uso el formato "dd/MM/yyyy")
            if (fechaNacimientoStr.isEmpty()) {
                throw new IllegalArgumentException("La Fecha de Nacimiento es obligatoria.");
            }
            sdf.setLenient(false);
            fechaNacimiento = sdf.parse(fechaNacimientoStr);
            
            // 3. Establecer los valores al objeto Funcionario
            nuevoFuncionario.setTipoIdentificacion(tipoId);
            nuevoFuncionario.setNumeroIdentificacion(numId);
            nuevoFuncionario.setNombres(nombres);
            nuevoFuncionario.setApellidos(apellidos);
            nuevoFuncionario.setEstadoCivil(estadoCivil);
            nuevoFuncionario.setSexo(sexo);
            nuevoFuncionario.setDireccion(direccion);
            nuevoFuncionario.setTelefono(telefono);
            nuevoFuncionario.setFechaNacimiento(fechaNacimiento);
            
            // 4. Llamar al controlador para CREAR
            controlador.crear(nuevoFuncionario);
            
            // 5. Mostrar éxito y limpiar campos
            JOptionPane.showMessageDialog(this, 
                    "✅ ÉXITO: Funcionario creado correctamente.", 
                    "Creación Exitosa", 
                    JOptionPane.INFORMATION_MESSAGE);
            
            limpiarCamposCrear();
            actualizarTabla(); 
            cargarFuncionariosCombo();
            
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, 
                    "❌ ERROR: Formato de fecha inválido. Use dd/MM/yyyy.", 
                    "Error de Entrada", 
                    JOptionPane.ERROR_MESSAGE);
            
        } catch (IllegalArgumentException e) {
            // Errores de validación de negocio (ej. campos vacíos, fecha futura, ID duplicada)
            JOptionPane.showMessageDialog(this, 
                    "❌ ERROR DE VALIDACIÓN: " + e.getMessage(), 
                    "Error de Datos", 
                    JOptionPane.WARNING_MESSAGE);
            
        } catch (DAOException e) {
            // Errores de la capa de datos (ej. conexión, SQL)
            JOptionPane.showMessageDialog(this, 
                    "❌ ERROR DE BASE DE DATOS: " + e.getMessage(), 
                    "Error de Persistencia", 
                    JOptionPane.ERROR_MESSAGE);
        }
       
    }//GEN-LAST:event_btguardarActionPerformed

    private void jtTipoIdActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtTipoIdActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtTipoIdActualizarActionPerformed

    private void jtnumIdActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtnumIdActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtnumIdActualizarActionPerformed

    private void cbxgeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxgeneroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxgeneroActionPerformed

    private void jtnombresActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtnombresActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtnombresActualizarActionPerformed

    private void jttelefonoActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jttelefonoActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jttelefonoActualizarActionPerformed

    private void jbactualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbactualizarActionPerformed
        // TODO add your handling code here:
        String tipoId = jtTipoIdActualizar.getText().trim().toUpperCase();
        String numId = jtnumIdActualizar.getText().trim();
        
        // Datos a actualizar
        String nombres = jtnombresActualizar.getText().trim();
        String apellidos = jtapellidosActualizar.getText().trim();
        String estadoCivil = (String) cbxestadoCivilActualizar.getSelectedItem();
        String sexo = (String) cbxgeneroActualizar.getSelectedItem();
        String direccion = jtdireccionActualizar.getText().trim();
        String telefono = jttelefonoActualizar.getText().trim();
        String fechaNacimientoStr = jtfechaNacimientoActualizar.getText().trim();
        
        Funcionario funcionarioActualizado = new Funcionario();
        Date fechaNacimiento = null;

        try {
            // Validar y Parsear fecha
            if (fechaNacimientoStr.isEmpty()) {
                throw new IllegalArgumentException("La Fecha de Nacimiento es obligatoria.");
            }
            sdf.setLenient(false);
            fechaNacimiento = sdf.parse(fechaNacimientoStr);
            
            // 2. Crear objeto con todos los datos (incluyendo los IDs originales)
            funcionarioActualizado.setTipoIdentificacion(tipoId);
            funcionarioActualizado.setNumeroIdentificacion(numId);
            funcionarioActualizado.setNombres(nombres);
            funcionarioActualizado.setApellidos(apellidos);
            funcionarioActualizado.setEstadoCivil(estadoCivil);
            funcionarioActualizado.setSexo(sexo);
            funcionarioActualizado.setDireccion(direccion);
            funcionarioActualizado.setTelefono(telefono);
            funcionarioActualizado.setFechaNacimiento(fechaNacimiento);

            // 3. Llamar al controlador para ACTUALIZAR
            controlador.actualizar(funcionarioActualizado);

            // 4. Mostrar éxito y refrescar la aplicación
            JOptionPane.showMessageDialog(this,
                    "✅ ÉXITO: Funcionario actualizado correctamente.",
                    "Actualización Exitosa",
                    JOptionPane.INFORMATION_MESSAGE);

            // Refrescar ambas vistas (tabla y combobox)
            actualizarTabla();
            cargarFuncionariosCombo();
            limpiarCamposActualizar();

        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this,
                    "❌ ERROR: Formato de fecha inválido. Use dd/MM/yyyy.",
                    "Error de Entrada",
                    JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    "❌ ERROR DE VALIDACIÓN: " + e.getMessage(),
                    "Error de Datos",
                    JOptionPane.WARNING_MESSAGE);

        } catch (DAOException e) {
            JOptionPane.showMessageDialog(this,
                    "❌ ERROR DE BASE DE DATOS al actualizar: " + e.getMessage(),
                    "Error de Persistencia",
                    JOptionPane.ERROR_MESSAGE);
        }
    
    }//GEN-LAST:event_jbactualizarActionPerformed

    private void cbxactualizarFuncionariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxactualizarFuncionariosActionPerformed
        // TODO add your handling code here:
        Object selectedItem = cbxactualizarFuncionarios.getSelectedItem();

        // 1. Verificar si hay un elemento válido seleccionado
        if (selectedItem == null || !(selectedItem instanceof FuncionarioItem)) {
            // Si selecciona el ítem de inicio o está vacío
            limpiarCamposActualizar();
            return; 
        }

        FuncionarioItem item = (FuncionarioItem) selectedItem;

        try {
            // 2. Buscar el funcionario completo por ID
            Funcionario f = controlador.obtenerPorId(item.getTipoId(), item.getNumId());

            if (f != null) {
                // 3. Rellenar los campos de texto
                jtTipoIdActualizar.setText(f.getTipoIdentificacion());
                jtnumIdActualizar.setText(f.getNumeroIdentificacion());
                jtnombresActualizar.setText(f.getNombres());
                jtapellidosActualizar.setText(f.getApellidos());
                jtdireccionActualizar.setText(f.getDireccion());
                jttelefonoActualizar.setText(f.getTelefono());
                jtestadoCivilEstatico.setText(f.getEstadoCivil());
                jtgeneroEstatico.setText(f.getSexo());
                
                // Formatear y mostrar la fecha
                if (f.getFechaNacimiento() != null) {
                    jtfechaNacimientoActualizar.setText(sdf.format(f.getFechaNacimiento()));
                } else {
                    jtfechaNacimientoActualizar.setText("");
                }

                // 4. Seleccionar los valores en los ComboBoxes
                cbxestadoCivilActualizar.setSelectedItem(f.getEstadoCivil());
                cbxgeneroActualizar.setSelectedItem(f.getSexo());
              
                
                // Habilitar botones de acción y campos para edición
                jbactualizar.setEnabled(true);
                jbeliminar.setEnabled(true);

            } else {
                 JOptionPane.showMessageDialog(this, 
                    "❌ Funcionario no encontrado en la BD.", 
                    "Error de Búsqueda", 
                    JOptionPane.ERROR_MESSAGE);
                limpiarCamposActualizar();
            }

        } catch (DAOException e) {
            JOptionPane.showMessageDialog(this, 
                    "❌ Error de BD al cargar datos: " + e.getMessage(), 
                    "Error de Carga", 
                    JOptionPane.ERROR_MESSAGE);
            limpiarCamposActualizar();
        }
    
    }//GEN-LAST:event_cbxactualizarFuncionariosActionPerformed

    private void jtapellidosActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtapellidosActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtapellidosActualizarActionPerformed

    private void jtfechaNacimientoActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfechaNacimientoActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfechaNacimientoActualizarActionPerformed

    private void cbxestadoCivilActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxestadoCivilActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxestadoCivilActualizarActionPerformed

    private void cbxgeneroActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxgeneroActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxgeneroActualizarActionPerformed

    private void jtdireccionActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtdireccionActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtdireccionActualizarActionPerformed

    private void jbeliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbeliminarActionPerformed
        // TODO add your handling code here:
      
        String tipoId = jtTipoIdActualizar.getText().trim().toUpperCase();
        String numId = jtnumIdActualizar.getText().trim();

        if (tipoId.isEmpty() || numId.isEmpty()) {
             JOptionPane.showMessageDialog(this, 
                    "⚠️ No hay un funcionario seleccionado para eliminar.", 
                    "Advertencia", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 1. Confirmación de usuario
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea eliminar al funcionario con ID " + tipoId + "-" + numId + "?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (opcion == JOptionPane.YES_OPTION) {
            try {
                // 2. Llamar al controlador para ELIMINAR
                controlador.eliminar(tipoId, numId);

                // 3. Mostrar éxito y refrescar la aplicación
                JOptionPane.showMessageDialog(this,
                        "✅ ÉXITO: Funcionario eliminado correctamente.",
                        "Eliminación Exitosa",
                        JOptionPane.INFORMATION_MESSAGE);

                // Refrescar ambas vistas (tabla y combobox)
                actualizarTabla();
                cargarFuncionariosCombo();
                limpiarCamposActualizar();

            } catch (DAOException e) {
                JOptionPane.showMessageDialog(this,
                        "❌ ERROR DE BASE DE DATOS al eliminar: " + e.getMessage(),
                        "Error de Persistencia",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
             JOptionPane.showMessageDialog(this,
                        "❌ Operación de eliminación cancelada.",
                        "Cancelado",
                        JOptionPane.INFORMATION_MESSAGE);
        }
    
    }//GEN-LAST:event_jbeliminarActionPerformed

    private void jtestadoCivilEstaticoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtestadoCivilEstaticoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtestadoCivilEstaticoActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(vista2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(vista2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(vista2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(vista2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new vista2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Jpcrear;
    private javax.swing.JButton btguardar;
    private javax.swing.JComboBox<Object> cbxactualizarFuncionarios;
    private javax.swing.JComboBox<String> cbxestadoCivil;
    private javax.swing.JComboBox<String> cbxestadoCivilActualizar;
    private javax.swing.JComboBox<String> cbxgenero;
    private javax.swing.JComboBox<String> cbxgeneroActualizar;
    private javax.swing.JComboBox<String> cbxtipoID;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JButton jbactualizar;
    private javax.swing.JButton jbeliminar;
    private javax.swing.JLabel jlapellidos;
    private javax.swing.JLabel jlapellidosActualizar;
    private javax.swing.JLabel jlastadoCivilActualizar;
    private javax.swing.JLabel jldireccion;
    private javax.swing.JLabel jldireccionActualizar;
    private javax.swing.JLabel jlestadoCivil;
    private javax.swing.JLabel jlfechaNacimiento;
    private javax.swing.JLabel jlfechaNacimientoActualizar;
    private javax.swing.JLabel jlgeneroActualizar;
    private javax.swing.JLabel jlnombres;
    private javax.swing.JLabel jlnombresActualizar;
    private javax.swing.JLabel jlnumIdActualizar;
    private javax.swing.JLabel jlsexo;
    private javax.swing.JLabel jltelefono;
    private javax.swing.JLabel jltelefonoActualizar;
    private javax.swing.JLabel jltipoIdActualizar;
    private javax.swing.JLabel jltipoIdCrear;
    private javax.swing.JPanel jpactualizar;
    private javax.swing.JTextField jtTipoIdActualizar;
    private javax.swing.JTextField jtapellidos;
    private javax.swing.JTextField jtapellidosActualizar;
    private javax.swing.JTable jtblmostrarFuncionarios;
    private javax.swing.JTextField jtdireccion;
    private javax.swing.JTextField jtdireccionActualizar;
    private javax.swing.JTextField jtestadoCivilEstatico;
    private javax.swing.JTextField jtfechaNacimiento;
    private javax.swing.JTextField jtfechaNacimientoActualizar;
    private javax.swing.JTextField jtgeneroEstatico;
    private javax.swing.JTextField jtnombres;
    private javax.swing.JTextField jtnombresActualizar;
    private javax.swing.JTextField jtnumId;
    private javax.swing.JTextField jtnumIdActualizar;
    private javax.swing.JTextField jttelefono;
    private javax.swing.JTextField jttelefonoActualizar;
    private javax.swing.JLabel lbnumId;
    // End of variables declaration//GEN-END:variables
}