package org.example.models;
import org.example.enums.AddonType;
import org.example.enums.BillingCycle;
import org.example.enums.PackageType;
import org.example.enums.Region;

import java.util.List;

public class TenantData {

    // Tenant Info
        public String tenantName;
        public String domain;
        public String businessEmail;
        public String phone;

       public String region;
       //public Region region;


    public String organizationType;
       // public String industry;

        // Address
        public String address;
        public String city;
        public String state;
    public String country;
    public String postalCode;



    // Contact
        public String firstName;
        public String lastName;
        public String contactEmail;
        public String contactPhone;
   //  public List<AddonType> addons;


    // Subscription
        public PackageType packageType;
    public BillingCycle billingCycle;


    // Addons
        public boolean apiAccess;
        public boolean prioritySupport;

    }


