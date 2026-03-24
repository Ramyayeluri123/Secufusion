package org.example.enums;

    public enum Region {

        NORTH_AMERICA("North America"),
        EUROPE("Europe"),
        ASIA("Asia");

        private final String value;

        Region(String value){
            this.value = value;
        }

        public String getValue(){
            return value;
        }
    }


