package service;

import model.Plane;

public class AirPortService {

    public void Task1(Plane plane){
        System.out.print("Model " +plane.getModel());
        System.out.print("Country " +plane.getCountry());
        System.out.print("Year " +plane.getYear());
        System.out.print("Hours" +plane.getHours());
        System.out.print("Military " +plane.isMilitary());
        System.out.print("Weight" +plane.getWeight());
        System.out.print("Wingspan " +plane.getWingspan());
        System.out.print("TopSpeed" +plane.getTopSpeed());
        System.out.print("Cost" +plane.getCost());
    }
    public void Task2(Plane plane){
        if(plane.isMilitary()){
            System.out.println(plane.getCost());
            System.out.println(plane.getTopSpeed());
        }else{
            System.out.println(plane.getModel());
            System.out.println(plane.getCountry());
        }

    }
    public  Plane  Task3(Plane plane1, Plane plane2){
        if(plane1.getYear()==plane2.getYear()){
            return plane1;
        }
        if(plane1.getYear() >  plane2.getYear()){
            return plane1;
        }else{
            return plane2;
        }
    }
    public  String  Task4(Plane plane1, Plane plane2){
        if(plane1.getWingspan()==plane2.getWingspan()){
            return plane2.getModel();
        }
        if(plane1.getWingspan() >  plane2.getWingspan()){
            return plane1.getModel();
        }else{
            return plane2.getModel();
        }
    }
    public void Task5(Plane plane1, Plane plane2,Plane plane3){
        if(plane1.getSeats()==plane2.getSeats() && plane2.getSeats()==plane3.getSeats()){
            System.out.println(plane1.getModel());
        }
        if(plane1.getSeats() < plane2.getSeats() && plane2.getSeats() < plane3.getSeats()){
            System.out.print(plane1.getModel());
        }else if(plane2.getSeats() < plane3.getSeats() && plane3.getSeats()< plane1.getSeats()){
            System.out.println(plane2.getModel());
        }else{
            System.out.println(plane3.getModel());
        }
    }
    public void Task6(Plane [] planes){
        int count = 0;
        for(Plane plane : planes){
            if(plane != null && plane.isMilitary()==false){
                count++;
            }
        }
        Plane [] newPlanes = new Plane[count];
        for(int i = 0 , j = 0; i < planes.length; i++){
            if(planes[i]!=null && planes[i].isMilitary()==false){
                newPlanes[j]=planes[i];
                j++;
            }
        }
        for (Plane newPlane : newPlanes) {
            System.out.println(newPlane);
        }
    }
    public void Task7(Plane [] planes){
        int count = 0;
        for(Plane plane : planes){
            if(plane != null && plane.isMilitary()){
                count++;
            }
        }
        Plane [] newPlanes = new Plane[count];
        for(int i = 0 , j = 0; i < planes.length; i++){
            if(planes[i]!=null && planes[i].isMilitary()){
                newPlanes[j]=planes[i];
                j++;
            }
        }
        for (Plane newPlane : newPlanes) {
            if(newPlane.getHours() > 100){
            System.out.println(newPlane);
            }
        }

    }
    public Plane Task8(Plane [] planes){
        Plane minPlane = null;
        for(Plane plane : planes){
            if(minPlane == null){
              minPlane=plane;
            }
            if(plane != null && plane.getWeight() < minPlane.getWeight()){
                minPlane = plane;
            }

        }
        return minPlane;
    }
    public Plane Task9(Plane [] planes) {
        int count = 0;
        for (Plane plane : planes) {
            if (plane != null && plane.isMilitary()) {
                count++;
            }
        }
        Plane[] newPlanes = new Plane[count];
        for (int i = 0, j = 0; i < planes.length; i++) {
            if (planes[i] != null && planes[i].isMilitary()) {
                newPlanes[j] = planes[i];
                j++;
            }
        }
        Plane costPlane = newPlanes[0];
        for (int i = 1; i < newPlanes.length; i++) {
            if (newPlanes[i].getCost() < costPlane.getCost()) {
                costPlane=newPlanes[i];
            }
        }
        return costPlane;
    }
    public void Task10(Plane [] planes){

        for(int i = 0 ; i < planes.length; i++){
            Plane tmp;
            if(planes[i].getYear() > planes[i+1].getYear()){
                planes[i+1]=planes[i];
                tmp = planes[i+1];
            }

        }


    }



}
