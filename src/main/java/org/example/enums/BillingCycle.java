package org.example.enums;
public enum BillingCycle {

        TRIAL("Trial"),
        MONTHLY("Monthly"),
        QUARTERLY("Quarterly"),
        SEMI_ANNUAL("Semi-Annual"),
        ANNUAL("Annual"),
        BIENNIAL("Biennial");

        private final String value;

        BillingCycle(String value){
            this.value = value;
        }

        public String getValue(){
            return value;
        }
    }


