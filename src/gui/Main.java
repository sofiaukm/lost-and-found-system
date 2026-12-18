package gui;

import manager.ItemManager;
import manager.UserManager;

public class Main {
    public static void main(String[] args) {
        UserManager.loadSampleUsers();
        ItemManager.loadSampleData();
        new LoginFrame();
    }
}