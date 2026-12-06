package com.joao.libraryfx;

import com.joao.libraryfx.products.Book;
import com.joao.libraryfx.products.FisicBook;
import com.joao.libraryfx.products.Product;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

public class Exporter {

    public void toCSV(List<Product> products) throws IOException {
        PrintStream ps = new PrintStream("products.csv");
        ps.println("Name, Description, Price, ISBN");

        for (Product product : products) {
            ps.println(String.format("%s, %s, %s, %s",
                    product.getName(),
                    product.getDescription(),
                    product.getPrice(),
                    product.getIsbn()));
        }
        ps.close();
    }

}
