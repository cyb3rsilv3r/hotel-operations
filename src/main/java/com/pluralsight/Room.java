package com.pluralsight;

public class Room {

//    The Room class is responsible for knowing everything related to a hotel room.


    //    Create the class with the following getters:
//    getNumberOfBeds()
    private int numberOfBeds;
    //    getPrice()
    private int price;
    //    isOccupied()
    private boolean isOccupied;
    //    isDirty()
    private boolean isDirty;
    //    isAvailable()
//        A room is only available if it is clean and not currently occupied.


    public Room(boolean isAvailable, boolean isDirty, boolean isOccupied, int price, int numberOfBeds) {

        this.isDirty = isDirty;
        this.isOccupied = isOccupied;
        this.price = price;
        this.numberOfBeds = numberOfBeds;
    }

        public int getNumberOfBeds () {
            return numberOfBeds;
        }

        public int getPrice () {
            return price;
        }

        public boolean isOccupied () {
            return isOccupied;
        }

        public boolean isDirty () {
            return isDirty;
        }

        public boolean isAvailable () {
            return !isDirty && !isOccupied;
        }



}//END OF PUBLIC ROOM CLASS


//    HINT: getters that start with 'is' are Boolean getters. isOccupied() is a getter for the
//    attribute occupied
//END OF ROOM  CLASS
