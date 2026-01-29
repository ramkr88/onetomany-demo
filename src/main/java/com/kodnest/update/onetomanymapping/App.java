package com.kodnest.update.onetomanymapping;

import java.util.ArrayList;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 */
public class App {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter player name, email, phone and height:");
        Player player = new Player(
                scan.next(),
                scan.next(),
                scan.next(),
                scan.nextFloat()
        );

        ArrayList<Game> gameList = new ArrayList<Game>();

        System.out.println("Enter number of games:");
        int n = scan.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter game name and location for game " + i);
            gameList.add(new Game(scan.next(), scan.next()));
        }

        for (int i = 0; i < gameList.size(); i++) {
            gameList.get(i).setPlayer(player);
        }

        player.setGames(gameList);

        // Hibernate steps
        SessionFactory factory =
                new Configuration()
                        .configure("hibernate.cfg.xml")
                        .buildSessionFactory();

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(player);

        transaction.commit();
        session.close();
        factory.close();
        scan.close();
    }
}

