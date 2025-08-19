package com.book;

import java.util.*;

public class Task {
  
  private List<Book> dataset;
  
  public Task(List<Book> dataset) {
    this.dataset = dataset;
  }
  
  public int getTotalBooksByAuthor(String authorName) {
    int count = 0;
    for (Book book : dataset) {
      if (book.getAuthor().equalsIgnoreCase(authorName)) {
        count++;
      }
    }
    return count;
  }
  
  public Set<String> getAllAuthors() {
    Set<String> authors = new HashSet<>();
    for (Book book : dataset) {
      authors.add(book.getAuthor());
    }
    return authors;
  }
  
  public List<String> getBooksByAuthor(String authorName) {
    List<String> books = new ArrayList<>();
    for (Book book : dataset) {
      if (book.getAuthor().equalsIgnoreCase(authorName)) {
        books.add(book.getTitle());
      }
    }
    return books;
  }
  
  public List<Book> getBooksByRating(double rating) {
    List<Book> books = new ArrayList<>();
    for (Book book : dataset) {
      if (book.getUserRating() == rating) {
        books.add(book);
      }
    }
    return books;
  }
  
  public Map<String, Double> getBookPricesByAuthor(String authorName) {
    Map<String, Double> bookPrices = new HashMap<>();
    for (Book book : dataset) {
      if (book.getAuthor().equalsIgnoreCase(authorName)) {
        bookPrices.put(book.getTitle(), book.getPrice());
      }
    }
    return bookPrices;
  }
  


  public void printTaskResult() {
    
    String[] sampleAuthors = {"Jeff Kinney", "Suzanne Collins", "American Psychological Association"};
    double[] sampleRatings = {4.9, 4.8, 4.7};

    
    // Task 1
    System.out.println("TASK 1: Total number of books by specific authors");
    System.out.println("--------------------------------");
    for (String author : sampleAuthors) {
      int count = getTotalBooksByAuthor(author);
      System.out.println("Books by " + author + ": " + count);
    }
    System.out.println();
    
    
    // Task 2
    System.out.println("TASK 2: All authors in the dataset");
    System.out.println("--------------------------------");
    Set<String> authors = getAllAuthors();
    System.out.println("Total unique authors: " + authors.size());
    System.out.println("Authors list:");
    for (String author : authors) {
      System.out.println("- " + author);
    }
    System.out.println();
    
    
    // Task 3
    System.out.println("TASK 3: All books by specific authors");
    System.out.println("--------------------------------");
    for (String author : sampleAuthors) {
      List<String> books = getBooksByAuthor(author);
      System.out.println("Books by " + author + ":");
      if (books.isEmpty()) {
        System.out.println("  No books found");
      } else {
        for (String bookTitle : books) {
          System.out.println("  - " + bookTitle);
        }
      }
      System.out.println();
    }
    
    
    // Task 4
    System.out.println("TASK 4: Books classified by user rating");
    System.out.println("--------------------------------");
    for (double rating : sampleRatings) {
      List<Book> booksWithRating = getBooksByRating(rating);
      System.out.println("Books with rating " + rating + " (" + booksWithRating.size() + " books):");
      for (Book book : booksWithRating) {
        System.out.println("  - " + book.getTitle() + " by " + book.getAuthor());
      }
      System.out.println();
    }
    
    
    // Task 5
    System.out.println("TASK 5: Prices of all books by specific authors");
    System.out.println("--------------------------------");
    for (String author : sampleAuthors) {
      Map<String, Double> bookPrices = getBookPricesByAuthor(author);
      System.out.println("Book prices by " + author + ":");
      if (bookPrices.isEmpty()) {
        System.out.println("  No books found");
      } else {
        for (Map.Entry<String, Double> entry : bookPrices.entrySet()) {
          System.out.println("  - " + entry.getKey() + ": $" + entry.getValue());
        }
      }
      System.out.println();
    }
  }
}
