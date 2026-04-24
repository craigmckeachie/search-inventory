package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class App {

    public static void main(String[] args)  {
        ArrayList<Item> items = getItems();
        printItems(items);
    }

    public static ArrayList<Item> getItems() {
        ArrayList<Item> items = new ArrayList<Item>();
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
                items.add(currentItem);
            }
            bufferedReader.close();
        } catch (IOException e) {
            System.out.println("Error reading the inventory from the file.");
            e.printStackTrace();
        }
        return items;
    }

    public static void printItems(ArrayList<Item> items){
        for(Item item: items) {
            System.out.println("{ Item name: " + item.getName() + ", ID: " + item.getItemId() + ", Price: $" +
                    item.getPrice() + " }");
        }
    }
}