package main;

import database.DBConnection;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            System.out.println("Test berhasil, koneksi aktif!");
        } else {
            System.out.println("Test gagal, cek konfigurasi database.");
        }

        DBConnection.closeConnection();
    }
}
