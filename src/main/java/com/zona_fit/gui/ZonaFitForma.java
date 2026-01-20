package com.zona_fit.gui;
import com.zona_fit.model.Cliente;
import com.zona_fit.service.ClienteServiceImpl;
import com.zona_fit.service.IClienteService;
import org.springframework.stereotype.Component;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

@Component
public class ZonaFitForma extends JFrame{

    private JPanel panelPrincipal;
    private JTable clientesTabla;
    private JTextField campoNombre;
    private JTextField campoApellido;
    private JTextField campoMembresia;
    private JButton limpiarCamposButton;
    private JButton guardarClienteButton;
    private JButton eliminarClienteButton;
    IClienteService clienteService;
    private DefaultTableModel tablaDeModeloClientes;
    private Integer idCliente;

    public ZonaFitForma(ClienteServiceImpl clienteService) {
        this.clienteService=clienteService;
        createUIComponents();
        inicializarForma();

        guardarClienteButton.addActionListener(e -> guardarCliente());
        limpiarCamposButton.addActionListener(e-> limpiarCampos());
        eliminarClienteButton.addActionListener(e-> eliminarCliente());
        
        // Listener para detectar cuando se selecciona una fila en la tabla
        clientesTabla.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    cargarClienteSeleccionado();
                }
            }
        });
    }

    private void cargarClienteSeleccionado(){
        int renglon =clientesTabla.getSelectedRow();
        if (renglon != -1){
            String id = clientesTabla.getModel().getValueAt(renglon,0).toString();
            idCliente = Integer.parseInt(id);
            String nombre = clientesTabla.getModel().getValueAt(renglon,1).toString();
            this.campoNombre.setText(nombre);
            String apellido = clientesTabla.getModel().getValueAt(renglon,2).toString();
            this.campoApellido.setText(apellido);
            String membresia = clientesTabla.getModel().getValueAt(renglon,3).toString();
            this.campoMembresia.setText(membresia);
        }
    }

    private void eliminarCliente() {
        int renglon = this.clientesTabla.getSelectedRow();
        if(renglon!= -1){
            idCliente = Integer.parseInt(this.clientesTabla.getModel().getValueAt(renglon,0).toString());
            String nombre = this.clientesTabla.getModel().getValueAt(renglon,1).toString();
            String apellido = this.clientesTabla.getModel().getValueAt(renglon,2).toString();
            int membresia = Integer.parseInt(this.clientesTabla.getModel().getValueAt(renglon,3).toString());
            Cliente cliente = new Cliente(idCliente,nombre,apellido,membresia);
            clienteService.eliminarCliente(cliente);
            limpiarCampos();
            listarClientes();
            mostrarMensaje("Cliente Eliminado");
        }else{
            mostrarMensaje("Debe seleccionar un Cliente");
        }

    }

    private void limpiarCampos() {
        this.campoNombre.setText("");
        this.campoApellido.setText("");
        this.campoMembresia.setText("");
        this.idCliente = null;
        this.clientesTabla.getSelectionModel().clearSelection();
    }

    private void guardarCliente() {
        int membresia = 0;
        if(campoNombre.getText().isBlank()){
            mostrarMensaje("Debe ingresar un nombre. Campo Obligatorio");
            campoNombre.requestFocus();
            return;
        }
        if(campoApellido.getText().isBlank()){
            mostrarMensaje("Debe ingresar un Apellido. Campo Obligatorio");
            campoNombre.requestFocus();
            return;
        }
        if(campoMembresia.getText().isBlank()){
            mostrarMensaje("Debe ingresar una Membresia. Campo Obligatorio");
            campoNombre.requestFocus();
            return;
        }
        String membresiaString = campoMembresia.getText().trim();
        membresia = chequearMembresiamembresiaString(membresiaString,membresia);
        if (membresia>0){
            try{
                Cliente cliente = new Cliente(idCliente,campoNombre.getText().trim(), campoApellido.getText().trim(),membresia);
                clienteService.guardarCliente(cliente);
                listarClientes();
                if (idCliente==null){
                    mostrarMensaje("Se ha creado un nuevo cliente!");
                }else{
                    mostrarMensaje("Se ha modificado el cliente con el id: "+idCliente);
                }
                limpiarCampos();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al guardar cliente, la membresía debe ser única.",
                        "Error al Guardar cliente",JOptionPane.ERROR_MESSAGE);
                campoMembresia.setText("");
                campoMembresia.requestFocusInWindow();
            }
        }


    }

    private int chequearMembresiamembresiaString(String membresiaString,int membresia) {
        if (membresiaString.equals("0")){
            mostrarMensaje("La membresia no puede ser 0");
            campoMembresia.setText("");
            campoMembresia.requestFocusInWindow();
            return 0;
        }
        try{
            membresia = Integer.parseInt(campoMembresia.getText().trim());
        } catch (Exception e){
            JOptionPane.showMessageDialog(this, "Error al guardar cliente, la membresía debe ser un dato númerico.",
                    "Error al Guardar cliente",JOptionPane.ERROR_MESSAGE);
            campoMembresia.setText("");
            campoMembresia.requestFocusInWindow();
            return 0;
        }
        return membresia;
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this,mensaje);
    }

    private void inicializarForma(){
        setSize(700,600);
        setResizable(false);
        setLocationRelativeTo(null);
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    private void createUIComponents() {
        // Panel principal
        panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Titulo
        JLabel titulo = new JLabel("Zona Fit (GYM)", SwingConstants.CENTER);
        titulo.setFont(new Font("Courier New", Font.BOLD, 36));
        titulo.setForeground(new Color(51, 153, 102));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Panel central con formulario y tabla
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));

        // Panel de formulario (izquierda)
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(new JLabel("Nombre"), gbc);

        gbc.gridy = 1;
        campoNombre = new JTextField(15);
        panelFormulario.add(campoNombre, gbc);

        gbc.gridy = 2;
        panelFormulario.add(new JLabel("Apellido"), gbc);

        gbc.gridy = 3;
        campoApellido = new JTextField(15);
        panelFormulario.add(campoApellido, gbc);

        gbc.gridy = 4;
        panelFormulario.add(new JLabel("Membresía"), gbc);

        gbc.gridy = 5;
        campoMembresia = new JTextField(15);
        panelFormulario.add(campoMembresia, gbc);

        gbc.gridy = 6;
        guardarClienteButton = new JButton("Guardar Cliente");
        guardarClienteButton.setBackground(new Color(60, 130, 90));
        guardarClienteButton.setForeground(Color.WHITE);
        guardarClienteButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelFormulario.add(guardarClienteButton, gbc);

        gbc.gridy = 7;
        limpiarCamposButton = new JButton("Limpiar Campos");
        limpiarCamposButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelFormulario.add(limpiarCamposButton, gbc);

        panelCentral.add(panelFormulario, BorderLayout.WEST);

        // Tabla de clientes (derecha)
        this.tablaDeModeloClientes = new DefaultTableModel(0, 4) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        String[] titulosColumnas = {"ID", "Nombre", "Apellido", "Membresía"};
        this.tablaDeModeloClientes.setColumnIdentifiers(titulosColumnas);
        this.clientesTabla = new JTable(tablaDeModeloClientes);
        this.clientesTabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(clientesTabla);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        // Panel inferior con boton eliminar
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        eliminarClienteButton = new JButton("Eliminar Cliente");
        eliminarClienteButton.setBackground(new Color(200, 50, 50));
        eliminarClienteButton.setForeground(Color.WHITE);
        eliminarClienteButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelInferior.add(eliminarClienteButton);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        listarClientes();
    }

    private void listarClientes() {
        this.tablaDeModeloClientes.setRowCount(0);
        List<Cliente> clientesLista = clienteService.listarClientes();
        clientesLista.forEach(cliente ->{
            Object[] renglon = {
                    cliente.getId(),
                    cliente.getNombre(),
                    cliente.getApellido(),
                    cliente.getMembresia(),
            };
            tablaDeModeloClientes.addRow(renglon);
        });
    }
}
