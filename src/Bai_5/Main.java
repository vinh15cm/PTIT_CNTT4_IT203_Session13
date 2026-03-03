package Bai_5;

import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Patient> patientList = new ArrayList<>();

    public static void main(String[] args) {
        while (true){
            showMenu();
            System.out.print("Chon chuc nang: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice){
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDianosis();
                    break;
                case 3:
                    dischargePatient();
                    break;
                case 4:sortPatient();
                    break;
                case 5:displayPatients();
                    break;
                case 6:
                    System.out.println("Thoat chuong trinh");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");

            }

        }
    }
    // ====== MENU ======
    static void showMenu() {
        System.out.println("\n============ MENU ==========");
        System.out.println("1. Tiep nhan benh nhan");
        System.out.println("2. Cap nhat chan doan");
        System.out.println("3. Xuat vien");
        System.out.println("4. Sap xep danh sach benh nhan");
        System.out.println("5. Hien thi danh sach benh nhan");
        System.out.println("6. Thoat");
        System.out.println("============================");
    }
    // them benh nhan
    static void addPatient(){
        System.out.print("Nhap ID: ");
        String id = sc.nextLine();

        // kiem tra trung id
        for ( Patient p : patientList) {
            if (p.getId().equalsIgnoreCase(id)) {
                System.out.println("ID da ton tai! Khong the them");
                return;
            }
        }
        System.out.print("Nhap ten: ");
        String name = sc.nextLine();

        System.out.print("Nhap tuoi: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap chan doan: ");
        String diagnosis = sc.nextLine();

        patientList.add(new Patient(id,name,age,diagnosis));
        System.out.println("Them benh nhan thanh cong");
    }
    // cap nhat chan doan
    static void updateDianosis(){
        System.out.print("Nhap Id benh nhan: ");
        String id = sc.nextLine();

        for (Patient p : patientList){
            if(p.getId().equalsIgnoreCase(id)){
                System.out.print("Nhap chan doan moi: ");
                String newDianosis = sc.nextLine();
                p.setDiagnosis(newDianosis);
                return;
            }
        }
        System.out.println("Khong tim thay benh nhan");
    }
    // 3.xuat vien
    static void dischargePatient(){
        System.out.println("Nhap ID benh nhan: ");
        String id = sc.nextLine();

        Iterator<Patient> iterator = patientList.iterator();

        while (iterator.hasNext()){
            Patient p = iterator.next();
            if (p.getId().equalsIgnoreCase(id)){
                iterator.remove();
                System.out.println("Da xuat vien benh nhan");
                return;
            }
        }
        System.out.println("Khong tim thay benh nhan ");
    }
    //4, sap xep
    static void sortPatient(){
        Collections.sort(patientList, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                // tuoi giam dan
                if(p2.getAge() != p1.getAge()){
                    return p2.getAge() - p1.getAge();
                }
                // neu tuoi bang nhau -> ten A->Z
                return p1.getFullName().compareToIgnoreCase(p2.getFullName());
            }
        });
        System.out.println("Da sap xep danh sach.");

    }
    // 5, hien thi
    static void displayPatients(){
        if(patientList.isEmpty()){
            System.out.println("Danh sach trong.");
            return;
        }
        for (Patient p : patientList){
        System.out.println(p);
    }
    }
}
