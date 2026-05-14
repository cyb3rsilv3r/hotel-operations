package com.pluralsight;

public class Hotel {
    String name;
    int numberOfSuites;
    int numberOfRooms;
    int bookedSuites = 0;
    int bookedBasicRooms = 0;


    public Hotel(String name, int numberOfSuites, int numberOfRooms, int bookedSuites, int bookedBasicRooms) {
        this.name = name;
        this.numberOfSuites = numberOfSuites;
        this.numberOfRooms = numberOfRooms;
        this.bookedSuites = bookedSuites;
        this.bookedBasicRooms = bookedBasicRooms;
    }

    public Hotel(String name, int numberOfSuites, int numberOfRooms) {
        this.name = name;
        this.numberOfSuites = numberOfSuites;
        this.numberOfRooms = numberOfRooms;
    }

    //The bookRoom method should determine if there are enough rooms available and
//update the booked inventory if they are. The method should return true/false
//based on whether the rooms were able to be booked.
    public boolean bookRoom(int numberOfRooms, boolean isSuite) {
        if (numberOfRooms > 0) {
        }


        return isSuite;
    }
}//END OF HOTEL CLASS