package org.example.app.UI;

import org.example.app.model.Song;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class SongTableModel extends AbstractTableModel {
    private List<Song> songs;
    private final String[] columnNames = {"ID", "Название", "Исполнитель", "Альбом", "Длительность (сек)", "Трек"};

    public SongTableModel(List<Song> songs) {
        this.songs = songs;
    }

    @Override
    public int getRowCount() {
        return songs.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Song song = songs.get(rowIndex);
        switch (columnIndex) {
            case 0: return song.getId();
            case 1: return song.getTitle();
            case 2: return song.getArtistName();
            case 3: return song.getAlbumTitle();
            case 4: return song.getDurationSeconds();
            case 5: return song.getTrackNumber();
            default: return null;
        }
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 0: return Integer.class;
            case 1: return String.class;
            case 2: return String.class;
            case 3: return String.class;
            case 4: return Integer.class;
            case 5: return Integer.class;
            default: return Object.class;
        }
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
        fireTableDataChanged();
    }
}