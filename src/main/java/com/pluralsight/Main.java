package com.pluralsight;

import com.pluralsight.db.DataManager;
import com.pluralsight.model.Actor;
import com.pluralsight.model.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Application needs two arguments to run: " +
                    "java com.pluralsight.Main <username> <password>");
            System.exit(1);
        }

        String username = args[0];
        String password = args[1];

        // Create a BasicDataSource
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        DataManager dataManager = new DataManager(dataSource);

        Scanner scanner = new Scanner(System.in);
        // Ask the user for a last name of an actor
        System.out.print("Enter the last name of an actor: ");
        String lastName = scanner.nextLine();

        List<Actor> actorList = dataManager.getActorByLastName(lastName);
        actorList.forEach(System.out::println);


        // Ask the user for a last name of an actor
        // Ask the user for a first name and last name of an actor
        System.out.print("\nEnter the first name of an actor: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter the last name of an actor: ");
        lastName = scanner.nextLine();

        List<Film> filmList = dataManager.getFilmsByActor(firstName,lastName);
        filmList.forEach(System.out::println);



    }
}
