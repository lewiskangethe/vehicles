package com.pluralsight;

public class VehiclesApp {
    public static void main(String[] args) {
        Moped moped1 = new Moped();
        moped1.setColor("Blue");
        moped1.setNumberOfPassengers(2);
        moped1.setCargoCapacity(1);
        moped1.getFuelCapacity(5);

        System.out.println();
    }
}
