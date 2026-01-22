package com.code;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
/*import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;*/
import java.util.List;

import com.google.gson.Gson;
//import com.google.gson.reflect.TypeToken;

public class Main {
    public static void main(String[] args) {

        Gson gson = new Gson();

        //Array
        List<Taco> tacos =  new ArrayList<>();

        //taco 1
        Protein protein = new Protein("Chicken", "Grilled");
        Salsa salsa = new Salsa("Tomato Salsa", "Medium");

        List<Topping> toppings = new ArrayList<>();
        toppings.add(new Topping("Letuce", "1 cup", Arrays.asList("Iceberg Lettuce")));
        toppings.add(new Topping("Cheese", "1/2 cup", Arrays.asList("Cheddar Cheese", "Monterey Jack Cheese")));
        toppings.add(new Topping("Guacamole", "2 tablespoons",
            Arrays.asList("Avocado", "Lime Juice", "Salt", "Onion", "Cilantro")));
        toppings.add(new Topping("Sour Cream", "2 tablespoons", Arrays.asList("Sour Cream")));

        Ingredients ingredients = new Ingredients(protein, salsa, toppings);
        tacos.add(new Taco("0001", "taco", "Chicken Taco", 2.99, ingredients));

        //taco 2
        Protein protein2 = new Protein("Beef", "Seasoned and Grilled");
        Salsa salsa2 = new Salsa("Salsa Verde", "Hot");

        List<Topping> toppings2 = new ArrayList<>();
        toppings2.add(new Topping("Onions", "1/4 cup", Arrays.asList("White Onion", "Red Onion")));
        toppings2.add(new Topping("Cilantro", "2 tablespoons", Arrays.asList("Fresh Cilantro")));
        toppings2.add(new Topping("Queso Fresco", "1/4 cup", Arrays.asList("Queso Fresco")));

        Ingredients ingredients2 = new Ingredients(protein2, salsa2, toppings2);
        tacos.add(new Taco("0002", "taco", "Beef Taco", 3.49, ingredients2));
        
        //Taco 3
        Protein protein3 = new Protein("Fish", "Battered and Fried");
        Salsa salsa3 = new Salsa("Chipotle Mayo", "Mild");

        List<Topping> toppings3 = new ArrayList<>();
        toppings3.add(new Topping("Cabbage Slaw", "1 cup",
            Arrays.asList("Shredded Cabbage", "Carrot", "Mayonnaise", "Lime Juice", "Salt")));
        toppings3.add(new Topping("Pico de Gallo", "1/2 cup",
            Arrays.asList("Tomato", "Onion", "Cilantro", "Lime Juice", "Salt")));
        toppings3.add(new Topping("Lime Crema", "2 tablespoons",
            Arrays.asList("Sour Cream", "Lime Juice", "Salt")));

        Ingredients ingredients3 = new Ingredients(protein3, salsa3, toppings3);
        tacos.add(new Taco("0003", "taco", "Fish Taco", 4.99, ingredients3));

        //Try-Catch
        try (FileWriter writer = new FileWriter("taco.json")) {
            gson.toJson(tacos, writer);
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo");
        }

        //Person person = new Person(1,"Juan", 19, true);

        /*String json = gson.toJson(person);
        System.out.println(json);*/
        /*PersonFileManager manager = new PersonFileManager();
            List<Person> people = manager.readAll();
            for (Person p : people) {
            System.out.println(p.getName());
            }*/


    /*try (FileWriter writer = new FileWriter("person.json")) {
        gson.toJson(person, writer);
    } catch (IOException e) {
        System.out.println("Error al escribir el archivo");
    }*/

    /*try (FileReader reader = new FileReader("person.json")) {
        Person person2 = gson.fromJson(reader, Person.class);
        System.out.println(person2);
    } catch (IOException e) {
        System.out.println("Error al leer el archivo");
    }*/

    /*try (FileReader reader = new FileReader("person.json")) {
        Type type = new TypeToken<ArrayList<Person>>() {}.getType();
        List<Person> people = gson.fromJson(reader, type);
        for (Person p : people) {
            System.out.println(p.getName());
        }
    } catch (IOException e) {
        System.out.println("Error al leer el archivo");
    }*/
    }
}