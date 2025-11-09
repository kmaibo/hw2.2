package org.skypro.skyshop;

import java.util.ArrayList;
import java.util.List;

public class SearchEngine {
    private  List<Product> catalog; // массив
    private int currentSize = 0;  // переменная счетчик

    public SearchEngine(int capacity) {
        this.catalog = new ArrayList<>();
    }

    public void add(Product product) {
        catalog.add(product);
    }

    public List<Product> search(String query) {
        List<Product>results = new ArrayList<>();

        for (Product prod : catalog) {
            if (prod.getName().toLowerCase().contains(query.toLowerCase())) {
                results.add(prod);
            }
        }
        return results;
    }

//    public Searchable findBestMatch(String search) throws BestResultNotFound {
//        if (search == null || search.trim().isEmpty()) {
//            throw new BestResultNotFound("Поисковый запрос не может быть пустым");
//        }
//
//        Searchable bestMatch = null;
//        int maxCount = 0;
//
//        for (Searchable item : searchableItems) {
//            if (item == null) continue;
//
//            String term = item.getSearchTerm().toLowerCase();
//            String query = search.toLowerCase();
//
//            int count = countOccurrences(term, query);
//            if (count > maxCount) {
//                maxCount = count;
//                bestMatch = item;
//            }
//        }
//
//        if (bestMatch == null) {
//            throw new BestResultNotFound("Не найдено подходящего результата для запроса: '" + search + "'");
//        }
//
//        return bestMatch;
//    }

    // Вспомогательный метод для подсчёта вхождений подстроки
    private int countOccurrences(String text, String sub) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(sub, index)) != -1) {
            count++;
            index += sub.length();
        }
        return count;
    }

}
