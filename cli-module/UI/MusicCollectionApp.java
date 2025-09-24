package org.example.app.UI;

import org.example.app.DAO.AlbumDAO;
import org.example.app.DAO.SongDAO;
import org.example.app.model.Song;
import org.example.app.model.Album;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MusicCollectionApp extends JFrame {
    private SongDAO songDAO;
    private AlbumDAO albumDAO;
    private SongTableModel songTableModel;
    private AlbumTableModel albumTableModel;
    private JTable songTable;
    private JTable albumTable;

    private JTextField artistFilterField;
    private JTextField minYearField;
    private JTextField maxYearField;

    public MusicCollectionApp() {
        songDAO = new SongDAO();
        albumDAO = new AlbumDAO();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Музыкальная коллекция v2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLayout(new BorderLayout());

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Песни", createSongPanel());
        tabbedPane.addTab("Альбомы", createAlbumPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createSongPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        filterPanel.add(new JLabel("Исполнитель:"));
        artistFilterField = new JTextField(20);
        filterPanel.add(artistFilterField);

        JButton filterButton = new JButton("Найти песни");
        filterButton.addActionListener(e -> applySongFilter());
        filterPanel.add(filterButton);

        JButton resetButton = new JButton("Сбросить фильтр");
        resetButton.addActionListener(e -> resetSongFilter());
        filterPanel.add(resetButton);

        panel.add(filterPanel, BorderLayout.NORTH);

        // Table
        try {
            List<Song> songs = songDAO.getAllSongs();
            songTableModel = new SongTableModel(songs);
            songTable = new JTable(songTableModel);
            songTable.setAutoCreateRowSorter(true);
            panel.add(new JScrollPane(songTable), BorderLayout.CENTER);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки песен: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }

        return panel;
    }

    private JPanel createAlbumPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        filterPanel.add(new JLabel("Год выпуска от:"));
        minYearField = new JTextField(5);
        filterPanel.add(minYearField);
        filterPanel.add(new JLabel("до:"));
        maxYearField = new JTextField(5);
        filterPanel.add(maxYearField);

        JButton filterButton = new JButton("Найти альбомы");
        filterButton.addActionListener(e -> applyAlbumFilter());
        filterPanel.add(filterButton);

        JButton resetButton = new JButton("Сбросить фильтр");
        resetButton.addActionListener(e -> resetAlbumFilter());
        filterPanel.add(resetButton);

        panel.add(filterPanel, BorderLayout.NORTH);

        // Table
        try {
            List<Album> albums = albumDAO.getAllAlbums();
            albumTableModel = new AlbumTableModel(albums);
            albumTable = new JTable(albumTableModel);
            albumTable.setAutoCreateRowSorter(true);
            panel.add(new JScrollPane(albumTable), BorderLayout.CENTER);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки альбомов: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }

        return panel;
    }

    private void applySongFilter() {
        try {
            String artistName = artistFilterField.getText().trim();
            List<Song> songs = songDAO.findByArtist(artistName);
            songTableModel.setSongs(songs);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка фильтрации песен: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetSongFilter() {
        artistFilterField.setText("");
        try {
            songTableModel.setSongs(songDAO.getAllSongs());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка сброса фильтра: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void applyAlbumFilter() {
        try {
            String minYearText = minYearField.getText().trim();
            String maxYearText = maxYearField.getText().trim();

            if (minYearText.isEmpty() || maxYearText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Оба поля года должны быть заполнены", "Ошибка", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int minYear = Integer.parseInt(minYearText);
                int maxYear = Integer.parseInt(maxYearText);
                List<Album> albums = albumDAO.findByYearRange(minYear, maxYear);
                albumTableModel.setAlbums(albums);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Год должен быть числом", "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка фильтрации альбомов: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetAlbumFilter() {
        minYearField.setText("");
        maxYearField.setText("");
        try {
            albumTableModel.setAlbums(albumDAO.getAllAlbums());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка сброса фильтра: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}