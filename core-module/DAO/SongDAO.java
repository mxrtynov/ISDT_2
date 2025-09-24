package org.example.app.DAO;

import org.example.app.model.Song;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SongDAO {
    private Song extractSongFromResultSet(ResultSet rs) throws SQLException {
        return new Song(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getInt("artist_id"),
                rs.getString("artist_name"),
                rs.getObject("album_id", Integer.class),
                rs.getString("album_title"),
                rs.getInt("duration_seconds"),
                rs.getInt("track_number")
        );
    }

    public List<Song> findByArtist(String artistName) throws SQLException {
        List<Song> songs = new ArrayList<>();
        String sql = "SELECT s.*, a.name AS artist_name, alb.title AS album_title " +
                "FROM Song s " +
                "JOIN Artist a ON s.artist_id = a.id " +
                "LEFT JOIN Album alb ON s.album_id = alb.id " +
                "WHERE a.name LIKE ? " +
                "ORDER BY a.name, s.title";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + artistName + "%");
            rs = stmt.executeQuery();
            while (rs.next()) {
                songs.add(extractSongFromResultSet(rs));
            }
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { } }
            if (stmt != null) { try { stmt.close(); } catch (SQLException e) { } }
        }
        return songs;
    }

    public List<Song> getAllSongs() throws SQLException {
        List<Song> songs = new ArrayList<>();
        String sql = "SELECT s.*, a.name AS artist_name, alb.title AS album_title " +
                "FROM Song s " +
                "JOIN Artist a ON s.artist_id = a.id " +
                "LEFT JOIN Album alb ON s.album_id = alb.id " +
                "ORDER BY a.name, s.title";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                songs.add(extractSongFromResultSet(rs));
            }
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { } }
            if (stmt != null) { try { stmt.close(); } catch (SQLException e) { } }
        }
        return songs;
    }
}