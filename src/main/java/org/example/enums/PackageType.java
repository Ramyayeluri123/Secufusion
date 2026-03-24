package org.example.enums;

public enum PackageType {

    TRIAL("Trial"),
    FREEMIUM("Freemium"),
    BASIC("Basic"),
    STANDARD("Standard"),
    PREMIUM("Premium");

    private  String value;

    PackageType(String value){
        this.value = value;
    }

    public String getValue(){
        return value;
    }
}
