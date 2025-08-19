package com.book;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVDatasetReader extends DatasetReader {
  
  private String filePath;
  
  public CSVDatasetReader(String filePath) {
    super();  // Call parent constructor
    this.filePath = filePath;
  }
  
  @Override
  protected List<Book> loadBooksFromSource() {
    List<Book> books = new ArrayList<>();
    String line = "";
    
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
      // Skip the header line
      br.readLine();
      
      while ((line = br.readLine()) != null) {
        String[] data = parseCSVLine(line);
        
        if (data.length == 7) {
          String title = data[0].trim();
          String author = data[1].trim();
          double userRating = Double.parseDouble(data[2].trim());
          int reviews = Integer.parseInt(data[3].trim());
          double price = Double.parseDouble(data[4].trim());
          int year = Integer.parseInt(data[5].trim());
          String genre = data[6].trim();
          
          Book book = new Book(title, author, userRating, reviews, price, year, genre);
          books.add(book);
        }
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
    
    return books;
  }
  
  private String[] parseCSVLine(String line) {
    String[] result = new String[7];
    boolean inQuotes = false;
    StringBuilder sb = new StringBuilder();
    int fieldIndex = 0;
    
    for (int i = 0; i < line.length(); i++) {
      char c = line.charAt(i);
      
      if (c == '"') {
        inQuotes = !inQuotes;
      } else if (c == ',' && !inQuotes) {
        result[fieldIndex++] = sb.toString();
        sb = new StringBuilder();
      } else {
        sb.append(c);
      }
    }
    
    // Add the last field
    if (fieldIndex < 7) {
      result[fieldIndex] = sb.toString();
    }
    
    return result;
  }
}
