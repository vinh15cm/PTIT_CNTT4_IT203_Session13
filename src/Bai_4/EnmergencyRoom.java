package Bai_4;

import java.util.LinkedList;

public class EnmergencyRoom {
    private LinkedList<String> waitingList = new LinkedList<>();

    // benh nhan thuong -> cuoi hang
    public void patientCheckIn(String name){
        waitingList.addLast(name);
        System.out.println(name + " da vao hang cho");
    }
    // nguy kich - dau hang
    public void enmergencyCheckIn (String name){
        waitingList.addFirst(name);
        System.out.println("Ca khan cap: " + name + " duoc uu tien!");
    }
    public void treatePatient(){
        if(waitingList.isEmpty()){
            System.out.println("Khong con benh nhan.");
            return;
        }
        String patient = waitingList.removeFirst();
    }
}
