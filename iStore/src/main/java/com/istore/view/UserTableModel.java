package com.istore.view;
import javax.swing.table.AbstractTableModel;
import com.istore.model.User;
import java.util.List;

public class UserTableModel extends AbstractTableModel {
    private final String[] columnNames = {"ID", "Email", "Pseudo", "Rôle"};
    private List<User> users;

    public UserTableModel(List<User> users){
        this.users = users;
    }

    @Override
    public int getRowCount() {
        return users.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        User user = users.get(rowIndex);
        switch (columnIndex) {
            case 0: return user.getId();
            case 1: return user.getEmail();
            case 2: return user.getPseudo();
            case 3: return user.getRole();
            default: return null;
        }
    }

    public void removeUserById(int id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId()==id) {
                users.remove(i);
                fireTableRowsDeleted(i, i);
                return;
            }
        }
    }

    public void updateUser(String newEmail, String newPseudo, int userId) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId()==userId) {
                users.get(i).setEmail(newEmail);
                users.get(i).setPseudo(newPseudo);
                fireTableRowsUpdated(i, i);
                return;
            }
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    public Integer getUserAt(int row) {
        return users.get(row).getId();
    }
}