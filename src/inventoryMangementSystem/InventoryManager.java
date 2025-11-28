package inventoryMangementSystem;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

public class InventoryManager {
	private ArrayList<Product> products;
	private ObjectMapper mapper;
//	A constructor runs automatically when we create an object of that class.
	public InventoryManager() {
		products= new ArrayList<Product>();
		mapper = new ObjectMapper();
	}
	
	public void addProduct(Product p) {
		products.add(p);
		System.out.println("Product added.");
		
	}
	
	public void editProduct(int id, String newName, double newPrince, int newQuantity ) {
		for(Product p:products) {
			if(p.getId()==id) {
				p.setName(newName);
				p.setPrice(newPrince);
				p.setQuantity(newQuantity);
				System.out.println("Product updated.");
				return;
			}
			System.out.printf("Product with this id %d is not found.",id);
		}
	}
	
	public void deleteProduct(int id) {
		for(Product p: products) {
			if(p.getId()==id) {
				products.remove(p);
				System.out.println("Product removed");
				return;
			}
			System.out.println("Product not found");
			
		}
	}
	
	
	public void searchProduct(String name) {
		boolean found = false;
		for(Product p: products) {
			if(p.getName().equalsIgnoreCase(name)) {
				p.showProduct();
				found=true;
			}
			if(!found) {
				System.out.printf("Product with this id %d is not found.",p.getId());
			}
		}
		
	}
	
	public void sortByName() {
		Collections.sort(products, new Comparator<Product>() {
			public int compare(Product a, Product b) {
				return a.getName().compareToIgnoreCase(b.getName());
				
			}
			
		});
		System.out.println("sorted by name");
	}

	
	
	public void sortByQuantity() {
		Collections.sort(products, new Comparator<Product>(){
			public int compare(Product a, Product b) {
				return a.getQuantity()-b.getQuantity();
			}
			
			
		});
		System.out.println("sorted by Quantity");
	}
	
	
	public void sortByPrice() {
		Collections.sort(products, new Comparator<Product>() {
			public int compare(Product a, Product b) {
				if(a.getPrice()>b.getPrice()) return 1;
				if(a.getPrice()<b.getPrice()) return -1;
				return 0;
			}
		});
	}
	
	
	public void showAll() {
		for(Product p:products) {
			p.showProduct();
		}
	}
	
	
//	Creating and saving json file 
	
	public void saveToFile() {
		Path p = Paths.get("Inventory.json");
		try {
			mapper.writeValue(p.toFile(), products);
			System.out.printf("Saved in %s",p.toAbsolutePath());
			
			
		}catch(Exception e){
			e.printStackTrace();
			
		}
	}
	
	
	public void loadFromFile() {
		Path q = Paths.get("Inventory.json");
		try {
			if(Files.exists(q)) {
				products=mapper.readValue(Files.readString(q), new TypeReference<ArrayList<Product>>() {});
				System.out.println("Inventory loaded.");
				
			}else {
				mapper.writeValue(q.toFile(), products);
				System.out.println("New file is created and loaded");
				
				
			}
			
			
		}
		catch(Exception e){ e.printStackTrace();
		}
	}
	
	
	
	

}
