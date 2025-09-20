package vista;

import modelo.Usuario;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UsuarioView extends JFrame {
    // componentes
    private final JTable table;
    private final DefaultTableModel tableModel;
    private final JTextField txtId = new JTextField(5);
    private final JTextField txtName = new JTextField(20);
    private final JTextField txtEmail = new JTextField(20);
    private final JTextField txtRole = new JTextField(15);
    private final JTextField txtSearch = new JTextField(15);

    private final JButton btnCreate = new JButton("Crear");
    private final JButton btnUpdate = new JButton("Actualizar");
    private final JButton btnDelete = new JButton("Eliminar");
    private final JButton btnClear = new JButton("Limpiar");
    private final JButton btnSearch = new JButton("Buscar");

    public UsuarioView() {
        super("Gestión de Usuarios - MVC (Java puro, Swing)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        // Tabla
        tableModel = new DefaultTableModel(new Object[]{"ID","Nombre","Email","Rol"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // no editable directo
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);

        // formulario
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4,4,4,4);
        c.anchor = GridBagConstraints.WEST;

        txtId.setEditable(false);

        c.gridx = 0; c.gridy = 1; form.add(new JLabel("Nombre:"), c);
        c.gridx = 1; form.add(txtName, c);

        c.gridx = 0; c.gridy = 2; form.add(new JLabel("Email:"), c);
        c.gridx = 1; form.add(txtEmail, c);

        c.gridx = 0; c.gridy = 3; form.add(new JLabel("Telefono:"), c);
        c.gridx = 1; form.add(txtRole, c);

        JPanel buttons = new JPanel();
        buttons.add(btnCreate); buttons.add(btnUpdate); buttons.add(btnDelete); buttons.add(btnClear);

        // panel superior con búsqueda
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Buscar:"));
        top.add(txtSearch);
        top.add(btnSearch);

        // layout principal
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        split.setTopComponent(new JScrollPane(table));
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(form, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);
        split.setBottomComponent(bottom);
        split.setDividerLocation(260);

        getContentPane().add(top, BorderLayout.NORTH);
        getContentPane().add(split, BorderLayout.CENTER);
    }

    // getters para el controlador
    public JButton getBtnCreate() { return btnCreate; }
    public JButton getBtnUpdate() { return btnUpdate; }
    public JButton getBtnDelete() { return btnDelete; }
    public JButton getBtnClear() { return btnClear; }
    public JButton getBtnSearch() { return btnSearch; }
    public JTable getTable() { return table; }
    public String getSearchText() { return txtSearch.getText().trim(); }

    // leer formulario
    public Usuario readForm() {
        Usuario u = new Usuario();
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            u.setId(id);
        } catch (NumberFormatException ignored) { u.setId(0); }
        u.setNombre(txtName.getText().trim());
        u.setEmail(txtEmail.getText().trim());
        return u;
    }

    // vaciar formulario
    public void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtRole.setText("");
        getTable().clearSelection();
    }

    // establecer datos del formulario desde un usuario
    public void setFormFromUser(Usuario u) {
        txtId.setText(String.valueOf(u.getId()));
        txtName.setText(u.getNombre());
        txtEmail.setText(u.getEmail());
    }

    public int getSelectedUserId() {
        int row = table.getSelectedRow();
        if (row == -1) return 0;
        int modelRow = table.convertRowIndexToModel(row);
        Object idObj = tableModel.getValueAt(modelRow, 0);
        return (idObj instanceof Number) ? ((Number) idObj).intValue() : Integer.parseInt(idObj.toString());
    }

    // cargar datos en la tabla
    public void setTableData(List<Usuario> users) {
        tableModel.setRowCount(0);
        for (Usuario u : users) {
            tableModel.addRow(new Object[]{u.getId(), u.getNombre(), u.getEmail()});
        }
    }
}
