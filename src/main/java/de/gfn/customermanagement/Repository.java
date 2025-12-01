package de.gfn.customermanagement;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// Generisches Interface
// Der generische Typ MUSS Entity implementieren
public interface Repository<T extends Entity> {

    // CRUD - Create Read Update Delete

    public List<T> find() throws SQLException;

    public Optional<T> find(int id) throws SQLException;

    public default boolean save(T obj) throws SQLException {
        if(obj.getId() > 0) {
            return update(obj);
        }
        else {
            return insert(obj);
        }
    }

    public boolean insert(T obj) throws SQLException;

    public boolean update(T obj) throws SQLException;

    public boolean delete(T obj) throws SQLException;

    public boolean delete(int id) throws SQLException;

    // Aus einer Zeile der Datenbank wird ein Objekt gebaut
    public T populate(ResultSet row) throws SQLException;
}
