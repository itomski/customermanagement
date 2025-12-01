package de.gfn.customermanagement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerRepository implements Repository<Customer> {

    private final String TABLE = "customers";

    @Override
    public List<Customer> find() throws SQLException {

        try(Connection dbh = DatabaseUtils.getConnection(); Statement stmt = dbh.createStatement()) {

            ResultSet rows = stmt.executeQuery("SELECT * FROM " + TABLE);
            List<Customer> customers = new ArrayList<>();
            while(rows.next()) {
                customers.add(populate(rows));
            }
            return customers;
        }
    }

    @Override
    public Optional<Customer> find(int id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public boolean insert(Customer obj) throws SQLException {

        final String SQL = "INSERT INTO " + TABLE + " (id, firstname, lastname, birthdate) VALUES (null,?,?,?) ";

        try(Connection dbh = DatabaseUtils.getConnection();
            PreparedStatement stmt = dbh.prepareStatement(SQL)) {
            stmt.setString(1, obj.getFirstname());
            stmt.setString(2, obj.getLastname());
            stmt.setDate(3, Date.valueOf(obj.getBirthDate()));
            return stmt.executeUpdate() > 0; // Ist die Anzahl gespeicherter Datensätze größer 0?
        }
    }

    @Override
    public boolean update(Customer obj) throws SQLException {

        final String SQL = "UPDATE " + TABLE + " SET firstname = ?, lastname = ?, birthdate =? WHERE id = ? LIMIT 1";

        try(Connection dbh = DatabaseUtils.getConnection();
            PreparedStatement stmt = dbh.prepareStatement(SQL)) {
            stmt.setString(1, obj.getFirstname());
            stmt.setString(2, obj.getLastname());
            stmt.setDate(3, Date.valueOf(obj.getBirthDate()));
            stmt.setInt(4, obj.getId());
            return stmt.executeUpdate() > 0; // Ist die Anzahl gespeicherter Datensätze größer 0?
        }
    }

    @Override
    public boolean delete(Customer obj) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(int id) throws SQLException {
        final String SQL = "DELETE FROM " + TABLE + " WHERE id = " + id;

        try(Connection dbh = DatabaseUtils.getConnection();
            Statement stmt = dbh.createStatement()) {
            return stmt.executeUpdate(SQL) > 0; // Ist die Anzahl gespeicherter Datensätze größer 0?
        }
    }

    @Override
    public Customer populate(ResultSet row) throws SQLException {
        Customer customer = new Customer();
        customer.setId(row.getInt("id"));
        customer.setFirstname(row.getString("firstname"));
        customer.setLastname(row.getString("lastname"));
        // toLocalDate baut aus einem java.sql.Date ein java.time.LocalDate
        customer.setBirthDate(row.getDate("birthdate").toLocalDate());
        return customer;
    }
}
