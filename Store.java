/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinestore;

import java.util.ArrayList;
import java.util.Scanner;


public class Store {
     private ArrayList<Product> products;

    // array list will include a list for the product objects 
    public Store() {
        products = new ArrayList<>();
    }
     
    public void addProduct(Product product){
        // to check the id is uniqe and not repeated i need to make for loop 
        for(Product p : products){
            if(p.getId() == product.getId()){
                System.out.println("Id already exists");
                return;
            }
        }
         products.add(product);
            System.out.println("product added !");
    } 
    
    public void displayProducts(){
        // here i need to cheke if the product is available 
        if(products.isEmpty()){
            System.out.println("No Products available");
            return;
        }
        for(Product p : products){
            System.out.println("product : "+ p);
        }
    }
    
    public Product searchProduct(int id){
        for(Product p : products){
            if(p.getId() == id){
                return p;
            }
        }
        return null;
    }
    
    public void updateProduct(int id){
        // first i need to found the product by using id
        Product product = searchProduct(id);
        if (product == null){
            System.out.println("the product isn't found !");
            return;
        }
        Scanner s = new Scanner(System.in);
        
        System.out.println("Enter new name : ");
        product.setName(s.nextLine());
        
        System.out.println("Enter new price :");
        product.setPrice(s.nextDouble());
        
        System.out.println("Enter new quantity :");
        product.setQuantity(s.nextInt());
        
        s.nextLine();
        
        System.out.println("Enter category : ");
        product.setCategory(s.nextLine());
        
        System.out.println("Product updated successfully !");  
    }
    
    
    public void deleteProduct(int id){
        // found the product i wanrt to delete 
       Product product = searchProduct(id);
       if (product == null){
           System.out.println("product not found .");
           return;
       }
       // i used rmove(object) 
       products.remove(product);
        System.out.println("product deleted successfully !");
    }
    
    
    public double calculateInventoryValue(){
        double total = 0;
        for(Product p : products){
            total += p.getPrice() * p.getQuantity();
        }
        return total;
    }

}
