package com.seuportfolio;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import java.io.FileReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public class Main { // Chave de abertura da classe Main
    public static void main(String[] args) { // Chave de abertura do método main
        String filePath = "restaurant_orders.csv";
        double totalSales = 0.0;
        
        Map<String, Long> itemQuantities = new HashMap<>();
        Map<String, Double> categorySales = new HashMap<>();

        System.out.println("Iniciando a análise do arquivo: " + filePath);

        try (Reader reader = new FileReader(filePath);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT
                     .withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim())) {
            
            for (CSVRecord record : csvParser) {
                int quantity = Integer.parseInt(record.get("Quantity"));
                double price = Double.parseDouble(record.get("Price"));
                String foodItem = record.get("Food Item");
                String category = record.get("Category");

                totalSales += quantity * price;
                itemQuantities.put(foodItem, itemQuantities.getOrDefault(foodItem, 0L) + quantity);
                categorySales.put(category, categorySales.getOrDefault(category, 0.0) + (quantity * price));
            }

            Map.Entry<String, Long> mostSoldItem = null;
            for (Map.Entry<String, Long> entry : itemQuantities.entrySet()) {
                if (mostSoldItem == null || entry.getValue() > mostSoldItem.getValue()) {
                    mostSoldItem = entry;
                }
            }

            System.out.println("====================================");
            System.out.println("   ANÁLISE DE VENDAS DO RESTAURANTE   ");
            System.out.println("====================================");
            System.out.printf("Faturamento Total: R$ %.2f%n%n", totalSales);
            
            if (mostSoldItem != null) {
                System.out.printf("Item Mais Vendido: %s (%d unidades)%n%n", mostSoldItem.getKey(), mostSoldItem.getValue());
            }

            System.out.println("Faturamento por Categoria:");
            categorySales.forEach((category, total) -> 
                System.out.printf("  - %-10s: R$ %.2f%n", category, total)
            );
            System.out.println("====================================");

        } catch (Exception e) {
            System.err.println("Ocorreu um erro crítico. Verifique o caminho do arquivo e o conteúdo do CSV.");
            e.printStackTrace();
        }
    } // Chave de fechamento do método main
} // <--  (Fechamento da classe Main)