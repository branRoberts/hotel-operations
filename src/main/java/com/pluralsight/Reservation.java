package com.pluralsight;

public class Reservation {
    private String roomType;
    private double price;
    private int numberOfNights;
    private boolean weekend;
    private double reservationTotal;

    public Reservation(String roomType, double price, int numberOfNights, boolean weekend, double reservationTotal) {
        this.roomType = roomType;
        this.price = price;
        this.numberOfNights = numberOfNights;
        this.weekend = weekend;
        this.reservationTotal = reservationTotal;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    public double getPrice() {
        return price;
    }
    public int getNumberOfNights() {
        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }
    public boolean isWeekend() {
        return weekend;
    }
    public void setIsWeekend(boolean weekend) {
        this.weekend = weekend;
    }
    public double getReservationTotal() {
        return reservationTotal;
    }
    public double roomTypePrice(){
        if(this.weekend){
            if(this.roomType.equalsIgnoreCase("king")){
                this.price = 139.00 + (139.00 *.10);
            }else if(this.roomType.equalsIgnoreCase("double")){
                this.price += 124.00 + (124.00 *.10);
            }
        }else if(!this.weekend){
            if(this.roomType.equalsIgnoreCase("king")){
                this.price += 139.00;
            }
            if(this.roomType.equalsIgnoreCase("double")){
                this.price += 124.00;
            }
            else {
                System.out.println("Invalid room type");
            }

        }
        return this.price;
    }
}
