package com.trefle.platform.pc27391u202214406.shared.infrastructure.persistence.jpa.namingstrategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

/**
 * @Author: Alejandro
 */
public class SnakeCasePhysicalNamingStrategy implements PhysicalNamingStrategy {

    @Override
    public Identifier toPhysicalCatalogName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return apply(name, false);
    }

    @Override
    public Identifier toPhysicalSchemaName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return apply(name, false);
    }

    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return apply(name, true);
    }

    @Override
    public Identifier toPhysicalSequenceName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return apply(name, false);
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment jdbcEnvironment) {
        return apply(name, false);
    }

    private Identifier apply(Identifier name, boolean pluralize) {
        if (name == null) {
            return null;
        }

        String newName = toSnakeCase(name.getText());

        if (pluralize) {
            newName = pluralizeName(newName);
        }

        return Identifier.toIdentifier(newName);
    }

    private String toSnakeCase(String text) {
        StringBuilder result = new StringBuilder(text.replace('.', '_'));
        for (int i = 1; i < result.length() - 1; i++) {
            if (Character.isLowerCase(result.charAt(i - 1)) &&
                    Character.isUpperCase(result.charAt(i)) &&
                    Character.isLowerCase(result.charAt(i + 1))) {
                result.insert(i++, '_');
            }
        }
        return result.toString().toLowerCase();
    }

    private String pluralizeName(String name) {
        if (name.endsWith("s")) {
            return name;
        }
        if (name.endsWith("y") && !name.endsWith("ay") && !name.endsWith("ey")
                && !name.endsWith("iy") && !name.endsWith("oy") && !name.endsWith("uy")) {
            return name.substring(0, name.length() - 1) + "ies";
        }
        return name + "s";
    }
}
