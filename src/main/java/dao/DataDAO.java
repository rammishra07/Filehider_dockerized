package dao;

import db.MyConnection;
import model.Data;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataDAO {
    public static List<Data> getAllFiles(String email) throws SQLException {
        Connection connection = MyConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement("SELECT * FROM files WHERE user_email=?");
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();
        List<Data> files = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("id");
            String fileName = rs.getString("file_name");
            String userEmail = rs.getString("user_email");
            files.add(new Data(id, fileName, userEmail));  // use constructor without path
        }
        rs.close();
        ps.close();
        connection.close();
        return files;
    }

    public static int hideFile(Data file) throws SQLException, IOException {
        Connection connection = MyConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO files(user_email, file_name, encrypted_data) VALUES (?, ?, ?)"
        );
        ps.setString(1, file.getEmail());
        ps.setString(2, file.getFileName());
        File f=new File(file.getPath());
        FileReader fr = new FileReader(f);
        ps.setCharacterStream(3,fr,f.length());
        int ans = ps.executeUpdate();
        fr.close();
        f.delete();
        return ans;
//        // Use try-with-resources for safe close
//        try (InputStream fis = new FileInputStream(file.getPath())) {
//            ps.setBinaryStream(3, fis, fis.available());
//            int result = ps.executeUpdate();
//            return result;
//        } finally {
//            ps.close();
//            connection.close();
//        }
    }

    public static void unhide(int id) throws SQLException, IOException {
        Connection connection = MyConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement("SELECT file_name, encrypted_data FROM files WHERE id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String fileName = rs.getString("file_name");  // get file name from DB

            try (InputStream is = rs.getBinaryStream("encrypted_data");
                 OutputStream os = new FileOutputStream(fileName)) { // saves as file_name in current dir
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = is.read(buffer)) != -1) {
                    os.write(buffer, 0, bytesRead);
                }
            }
        }

        rs.close();
        ps.close();

        ps = connection.prepareStatement("DELETE FROM files WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
        connection.close();

        System.out.println("Successfully Unhidden!");
    }

}
