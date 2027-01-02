package bg.tu_varna.sit.oop2project.db;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void initDatabase() {
        String sql = """
        CREATE TABLE IF NOT EXISTS cities (
            id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
            name VARCHAR(120) NOT NULL UNIQUE
        );

        CREATE TABLE IF NOT EXISTS addresses (
            id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
            street VARCHAR(180) NOT NULL,
            number VARCHAR(30) NOT NULL
        );

        CREATE TABLE IF NOT EXISTS companies (
            id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
            name VARCHAR(180) NOT NULL
        );

        CREATE TABLE IF NOT EXISTS offices (
            id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
            company_id INT NOT NULL,
            city_id INT NOT NULL,
            address_id INT NOT NULL,
            CONSTRAINT fk_offices_company FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
            CONSTRAINT fk_offices_city FOREIGN KEY (city_id) REFERENCES cities(id),
            CONSTRAINT fk_offices_address FOREIGN KEY (address_id) REFERENCES addresses(id)
        );

        CREATE TABLE IF NOT EXISTS roles (
            id INT PRIMARY KEY,
            name VARCHAR(60) NOT NULL UNIQUE
        );

        CREATE TABLE IF NOT EXISTS users (
            id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
            first_name VARCHAR(100) NOT NULL,
            last_name VARCHAR(100) NOT NULL,
            phone VARCHAR(30) NOT NULL,
            role_id INT NOT NULL,

            username VARCHAR(80) UNIQUE,
            password_hash VARCHAR(255) NOT NULL,
            office_id INT,
            CONSTRAINT fk_users_role FOREIGN KEY (role_id) REFERENCES roles(id),
            CONSTRAINT fk_users_office FOREIGN KEY (office_id) REFERENCES offices(id) ON DELETE SET NULL
        );

        CREATE TABLE IF NOT EXISTS statuses (
            id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
            name VARCHAR(60) NOT NULL UNIQUE
        );

        CREATE TABLE IF NOT EXISTS categories (
             id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
             name VARCHAR(100) NOT NULL UNIQUE
        );

        CREATE TABLE IF NOT EXISTS shipments (
            id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
            tracking_number VARCHAR(64) NOT NULL UNIQUE,
            category_id INT,
            status_id INT NOT NULL,
            sender_id INT NOT NULL,
            recipient_id INT NOT NULL,
            arrival_office_id INT,
            delivery_address_id INT,
            sent_at TIMESTAMP WITH TIME ZONE,
            delivered_at TIMESTAMP WITH TIME ZONE,
            CONSTRAINT fk_shipments_category FOREIGN KEY (category_id) REFERENCES categories(id),
            CONSTRAINT fk_shipments_status FOREIGN KEY (status_id) REFERENCES statuses(id),
            CONSTRAINT fk_shipments_sender FOREIGN KEY (sender_id) REFERENCES users(id),
            CONSTRAINT fk_shipments_recipient FOREIGN KEY (recipient_id) REFERENCES users(id),
            CONSTRAINT fk_shipments_arrival_office FOREIGN KEY (arrival_office_id) REFERENCES offices(id),
            CONSTRAINT fk_shipments_delivery_address FOREIGN KEY (delivery_address_id) REFERENCES addresses(id),
            CONSTRAINT chk_shipment_destination
                CHECK (arrival_office_id IS NOT NULL OR delivery_address_id IS NOT NULL),
            CONSTRAINT chk_shipment_dates
                CHECK (delivered_at IS NULL OR sent_at IS NULL OR delivered_at >= sent_at)
        );
        
        MERGE INTO ROLES  (id, name) VALUES (1, 'user');
        MERGE INTO ROLES (id, name) VALUES (2, 'employee');
        MERGE INTO ROLES (id, name) VALUES (3, 'admin');
        
        """;

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}