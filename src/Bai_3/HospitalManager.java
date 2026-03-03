package Bai_3;

import java.util.List;
import java.util.*;

public class HospitalManager {
    // generic static method
    public static <T>List<T> findCommonPatients(List<T> listA, List<T> listB){
        Set<T> setA = new HashSet<>(listA); // de tim nhanh
        List<T> result = new ArrayList<>();

        for (T item : listB){
            if (setA.contains(item) && !result.contains(item)){
                result.add(item);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // TH1: integer
        List<Integer> khoaNoi = Arrays.asList(101,102,103);
        List<Integer> khoaNgoai = Arrays.asList(102,105,108);

        List<Integer> commonIDs = findCommonPatients(khoaNoi,khoaNgoai);

        System.out.println("Benh nhan kham ca 2 khoa (ID): " + commonIDs);

        //TH2 : string
        List<String> bhytNoi = Arrays.asList("DN01","DN02","DN03");
        List<String> bhytNgoai = Arrays.asList("DN02","DN04");

        List<String> commonBHYT = findCommonPatients(bhytNoi,bhytNgoai);

        System.out.println("Benh nhan kham ca 2 khoa (BHYT): " + commonBHYT);



    }

}
