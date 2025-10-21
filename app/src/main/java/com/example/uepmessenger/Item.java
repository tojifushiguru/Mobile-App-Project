package com.example.uepmessenger;

public class Item {
    String contact;
    String message;

    public Item(String contact, String message) {
        this.contact = contact;
        this.message = message;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
