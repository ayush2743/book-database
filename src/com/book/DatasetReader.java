package com.book;

import java.util.ArrayList;
import java.util.List;

public abstract class DatasetReader {
  
  protected List<Book> dataset;
  
  public DatasetReader() {
    this.dataset = new ArrayList<>();
  }
  
  // Abstract method
  protected abstract List<Book> loadBooksFromSource();
  
  public void createList() {
    this.dataset = loadBooksFromSource(); 
  }
  
  public List<Book> getDataset() {
    return dataset;
  }
}