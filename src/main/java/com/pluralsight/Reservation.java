package com.pluralsight;

public class Reservation {
    //    The Reservation class is responsible for storing information related to a guest stay
    private String roomType;
    private int numberOfNights;
    private boolean isWeekend;

    //    If the room type is "king" the price per night is $139.00

    public Reservation(String roomType, int numberOfNights, boolean isWeekend) {
        this.roomType = roomType;
        this.numberOfNights = numberOfNights;
        this.isWeekend = isWeekend;
    }
//if the room type is "double" the price per night is $124.00

    public double getPrice() {
        double price = 0;
        if (roomType.equalsIgnoreCase("king")) {
            price = 139.00;
        } else if (roomType.equalsIgnoreCase("double")) {
            price = 124.00;
        }//end of if

        return price;
    }
    public String getRoomType() {
        return roomType;
    }

    public double getReservationTotal(){
double totalPrice = getPrice()* getNumberOfNights();
        if (isWeekend) {
         totalPrice = totalPrice * 1.1;
        }
        return totalPrice;
    }

    //GETTERS AND SETTERS
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }

    public boolean isWeekend() {
        return isWeekend;
    }

    public void setWeekend(boolean weekend) {
        isWeekend = weekend;
    }


//    room type can be either "king" or "double".

//Create the class with the following getters and setters:
//    getRoomType()
//    setRoomType(String roomType)
//    getPrice()
//    getNumberOfNights()
//    setNumberOfNights(int numberOfNights)
//    isWeekend()
//    setIsWeekend(boolean isWeekend)
//    getReservationTotal()

}
