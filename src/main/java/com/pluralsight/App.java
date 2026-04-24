package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class App {

    public static void main(String[] args)  {
        HashMap<String, Item> items = getItems();
        String itemName = "Hammer";
        Item foundItem = items.get(itemName);
        System.out.println(foundItem);

        printItems(items);
    }

    public static HashMap<String, Item> getItems() {
        HashMap<String,Item> items = new HashMap<>();

        try {
            FileReader fileReader = new FileReader("inventory.csv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String input;
            while ((input = bufferedReader.readLine()) != null) {
                String[] itemAttributes = input.split("\\|");
                Item currentItem = new Item();
                currentItem.setItemId(Integer.parseInt(itemAttributes[0]));
                currentItem.setName(itemAttributes[1]);
                currentItem.setPrice(Double.parseDouble(itemAttributes[2]));
                items.put(currentItem.getName() ,currentItem);
            }
            bufferedReader.close();
        } catch (IOException e) {
            System.out.println("Error reading the inventory from the file.");
            e.printStackTrace();
        }
        return items;
    }

    public static void printItems(HashMap<String, Item> items){
        for(Item item: items.values()) {
            System.out.println("{ Item name: " + item.getName() + ", ID: " + item.getItemId() + ", Price: $" +
                    item.getPrice() + " }");
        }
    }
}