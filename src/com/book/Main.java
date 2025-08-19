package com.book;

import java.util.*;

public class Main {
  public static void main(String[] args) {
    
   
    DatasetReader datasetReader = new CSVDatasetReader("bestsellers_with_categories.csv");
    datasetReader.createList();
    
    List<Book> dataset = datasetReader.getDataset();
    
   
    Task task = new Task(dataset);
    task.printTaskResult();
  }
}