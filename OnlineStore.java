/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.onlinestore;

import java.util.Scanner;

/**
 *
 * @author Family
 */
public class OnlineStore {

    public static void main(String[] args) {
       Scanner s = new Scanner(System.in);
       Store store = new Store();
       int choice ;
       
       do{
           System.out.println("---Store Managment---");
           System.out.println("1. Add product");
           System.out.println("2. Display product");
           System.out.println("3. Search product");
           System.out.println("4. Update product");
           System.out.println("5.Delete product");
           System.out.println("6. calaulate inventory value");
           System.out.println("7. Exit ");
           
           System.out.println("Enter your choice : ");
           choice = s.nextInt();
           
           switch(choice){
               case 1:
                   System.out.print("Enter ID : ");
                   int id = s.nextInt();
                   s.nextLine();

                   System.out.print("Enter name : ");
                   String name  = s.nextLine();
                  
                   System.out.print("Enter price : ");
                   double price = s.nextDouble();
                   
                   System.out.print("Enter Quantity : ");
                   int quantity = s.nextInt();
                     s.nextLine();
                   System.out.print("Enter Category : ");
                   String category = s.nextLine();
                   
                   Product product = new Product(id, name, price, quantity, category);
                   
                   store.addProduct(product);
                   break;
                   
               case 2: //diapaly product
                   store.displayProducts();
                   break;
                   
               case 3:
                   System.out.println("Enter product id : ");
                   int searchId = s.nextInt();
                   Product found = store.searchProduct(searchId);
                   if(found != null){
                       found.displayInfo();
                   }else{
                       System.out.println("Product not found");
                   }
                   break;
                   
               case 4:
                   System.out.println("Enter product id :");
                   int updateId = s.nextInt();
                   store.updateProduct(updateId);
                   break;
                  
               case 5:
                   System.out.println("Enter product id : ");
                   int deleteId = s.nextInt();
                   store.deleteProduct(deleteId);
                   break;
                   
               case 6:
                  double total = store.calculateInventoryValue();
                   System.out.println("Total invemtory value = "+ total);
                   break;
                   
               case 7:
                   System.out.println("program stopped !");
                   break;
               default:
                   System.out.println("Invalid choice");
               
           }
           
       }while(choice != 7);
       
       System.exit(0);
    }
}
