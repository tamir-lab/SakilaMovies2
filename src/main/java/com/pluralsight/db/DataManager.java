package com.pluralsight.db;

import com.pluralsight.model.Actor;
import com.pluralsight.model.Film;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataManager {
    private DataSource dataSource;

    public DataManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Actor> getActorByLastName(String lastName) {
        List<Actor> products = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
        ){

            // Execute query to retrieve actors with the provided last name
            String actorsQuery = "SELECT actor_id, first_name, last_name FROM actor WHERE last_name = ?";
            try (PreparedStatement actorsStatement = connection.prepareStatement(actorsQuery)) {
                actorsStatement.setString(1, lastName);

                try (ResultSet actorsResult = actorsStatement.executeQuery()) {
                    if (actorsResult.next()) {
                        System.out.println("Your matches are: \n");
                        do {
                            int actorId = actorsResult.getInt("actor_id");
                            String firstName = actorsResult.getString("first_name");
                            lastName = actorsResult.getString("last_name");
                            products.add(new Actor(actorId,firstName,lastName));
                        } while (actorsResult.next());

                    } else {
                        System.out.println("No matches!");
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    public List<Film> getFilmsByActor(String firstName, String lastName) {
        List<Film> films = new ArrayList<>();
        try (Connection connection = dataSource.getConnection();
             ) {

            // Execute query to retrieve films the actor has been in
            String filmsQuery = "SELECT fa.film_id,title,f.description,f.release_year,f.length FROM film f JOIN film_actor fa ON f.film_id = fa.film_id " +
                    "JOIN actor a ON fa.actor_id = a.actor_id " +
                    "WHERE a.first_name = ? AND a.last_name = ?";
            try (PreparedStatement filmsStatement = connection.prepareStatement(filmsQuery)) {
                filmsStatement.setString(1, firstName);
                filmsStatement.setString(2, lastName);

                try (ResultSet filmsResult = filmsStatement.executeQuery()) {
                    if (filmsResult.next()) {
                        System.out.println("\nThe films the actor has been in: \n");
                        do {
                            int filmId = filmsResult.getInt("film_id");
                            String filmTitle = filmsResult.getString("title");
                            String description = filmsResult.getString("description");
                            int releaseYear = filmsResult.getInt("release_year");
                            int length = filmsResult.getInt("length");
                            films.add(new Film(filmId,filmTitle,description,releaseYear,length));

                        } while (filmsResult.next());
                    } else {
                        System.out.println("\nNo films found for the actor!");
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return films;
    }
}