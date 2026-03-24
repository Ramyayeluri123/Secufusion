package org.example.enums;

public enum AddonType {
        ADVANCED_REPORTING("Advanced Reporting"),
        API_ACCESS("API Access"),
        CUSTOM_BRANDING("Custom Branding"),
        PRIORITY_SUPPORT("Priority Support");

        private final String value;

        AddonType(String value){
            this.value = value;
        }

        public String getValue(){
            return value;
        }
    }


