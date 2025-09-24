package org.example.app.DAO;

import org.example.app.model.Album;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlbumDAO {
    private Album extractAlbumFromResultSet(ResultSet rs) throws SQLException {
        return new Album(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getInt("artist_id"),
                rs.getString("artist_name"),
                rs.getInt("release_year")
        );
    }

    public List<Album> findByYearRange(int minYear, int maxYear) throws SQLException {
        List<Album> albums = new ArrayList<>();
        String sql = "SELECT a.*, ar.name AS artist_name " +
                "FROM Album a " +
                "JOIN Artist ar ON a.artist_id = ar.id " +
                "WHERE a.release_year >= ? AND a.release_year <= ? " +
                "ORDER BY a.release_year, a.title";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, minYear);
            stmt.setInt(2, maxYear);
            rs = stmt.executeQuery();
            while (rs.next()) {
                albums.add(extractAlbumFromResultSet(rs));
            }
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { } }
            if (stmt != null) { try { stmt.close(); } catch (SQLException e) { } }
        }
        return albums;
    }

    public List<Album> getAllAlbums() throws SQLException {
        List<Album> albums = new ArrayList<>();
        String sql = "SELECT a.*, ar.name AS artist_name FROM Album a JOIN Artist ar ON a.artist_id = ar.id ORDER BY a.title";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                albums.add(extractAlbumFromResultSet(rs));
            }
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { } }
            if (stmt != null) { try { stmt.close(); } catch (SQLException e) { } }
        }
        return albums;
    }
}