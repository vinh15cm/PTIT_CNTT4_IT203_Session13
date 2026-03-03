package Bai_1;

import java.util.ArrayList;
import java.util.Iterator;

public class TemparatureManager {
    public static void main(String[] args) {
        // tao danh sach ban dau

        ArrayList<Double> temparatures = new ArrayList<>();
        temparatures.add(36.5);
        temparatures.add(40.2);
        temparatures.add(37.0);
        temparatures.add(12.5);
        temparatures.add(39.9);
        temparatures.add(36.63);
        System.out.println("Danh sach ban dau: " + temparatures);

        //Iterator de loc
        Iterator<Double> iterator = temparatures.iterator();

        while (iterator.hasNext()){
            double temp = iterator.next();

            if (temp < 34 || temp > 42) {
                iterator.remove(); // an toan
            }
        }
        System.out.println("Danh sach sau khi loc: " + temparatures);

        // tinh trung binh
        double sum =0;
        for (double temp : temparatures) {
            sum += temp;
        }
        double average = sum / temparatures.size();
        System.out.printf("Nhiet do trung binh: %.2f\n", average);
    }
}
