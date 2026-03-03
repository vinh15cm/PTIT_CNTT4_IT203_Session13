package Bai_2;

import java.util.*;

public class MedicineManager {
    public static List<String> getUniqueSortedMedicines(List<String> medicines){

        // buoc 1 : loai bo trung bang set
        Set<String> uniqueSet = new HashSet<>(medicines);

        // buoc 2 : chuyen lai thanh list
        List<String> uniqueList = new ArrayList<>(uniqueSet);

        // buoc 3 : sap xep A - Z
        Collections.sort(uniqueList);
        return uniqueList;
    }
    public static void main(String[] args) {
        List<String> input = Arrays.asList(
                "Paracetamol",
                "Ibuprofen",
                "Panadol",
                "Aspirin",
                "Ibuprofen"
        );
        System.out.println("Input: " + input);

        List<String> result = getUniqueSortedMedicines(input);

        System.out.println("Output: " + result);
    }
}
