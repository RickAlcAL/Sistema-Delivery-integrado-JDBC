package Applications.Main;

import Applications.Menu.MenuUsuario;

import java.sql.SQLException;

public class Main {
    static void main(String[] args) throws SQLException {
        MenuUsuario menu = new MenuUsuario();
        menu.iniciarSistema();
    }
}