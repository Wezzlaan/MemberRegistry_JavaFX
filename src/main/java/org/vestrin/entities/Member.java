package org.vestrin.entities;

import java.io.Serializable;

public class Member implements Serializable {

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;

    public Member(){}

    public Member(String firstName, String lastName, String phoneNumber, String address){
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String address){
        this.address = address;
    }

    @Override
    public String toString(){
        return "Namn: " + firstName + " " + lastName + "\nTelefonnummer: " + phoneNumber + "\nAdress: " + address + "\n";
    }
}
