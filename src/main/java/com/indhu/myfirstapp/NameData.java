package com.indhu.myfirstapp;

// ============================================================
//  THE DATA SHAPE
//  This small class describes the JSON that travels between the
//  web page and this server:
//
//      { "name": "Indhu" }
//
//  Spring turns that JSON into a NameData object (and back) for us.
// ============================================================
public class NameData {

    private String name;

    // Spring needs an empty constructor to build the object from JSON.
    public NameData() {
    }

    public NameData(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
