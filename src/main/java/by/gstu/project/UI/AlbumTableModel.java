package org.example.app.UI;

import org.example.app.model.Album;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class AlbumTableModel extends AbstractTableModel {
    private List<Album> albums;
    private final String[] columnNames = {"ID", "Название", "Исполнитель", "Год выпуска"};

    public AlbumTableModel(List<Album> albums) {
        this.albums = albums;
    }

    @Override
    public int getRowCount() {
        return albums.size();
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
        Album album = albums.get(rowIndex);
        switch (columnIndex) {
            case 0: return album.getId();
            case 1: return album.getTitle();
            case 2: return album.getArtistName();
            case 3: return album.getReleaseYear();
            default: return null;
        }
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 0: return Integer.class;
            case 1: return String.class;
            case 2: return String.class;
            case 3: return Integer.class;
            default: return Object.class;
        }
    }

    public void setAlbums(List<Album> albums) {
        this.albums = albums;
        fireTableDataChanged();
    }
}