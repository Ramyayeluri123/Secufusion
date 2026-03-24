package org.example.utils;

import com.github.javafaker.Faker;
import org.example.enums.AddonType;
import org.example.enums.BillingCycle;
import org.example.enums.PackageType;
import org.example.enums.Region;
import org.example.models.TenantData;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class TenantDataFactory {

    private static final Faker faker = new Faker();

    public static TenantData createTenant() {

        TenantData t = new TenantData();

        // Generate strong unique ID
        String unique = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12)
                .toLowerCase();

        // Always start with letter (safe for domain rules)
        String tenantId = "t" + unique;

        // Use SAME ID everywhere
        t.tenantName = tenantId;
        t.domain = tenantId;
        t.businessEmail = tenantId + "@mailinator.com";
        t.contactEmail = "contact" + unique + "@mailinator.com";

        t.phone = faker.number().digits(10);
        t.organizationType = "Enterprise";

        t.address = faker.address().streetAddress();
        t.city = faker.address().city();
        t.state = faker.address().state();
        t.postalCode = "500081";
        t.country = "United States";

        t.firstName = faker.name().firstName();
        t.lastName = faker.name().lastName();
        t.contactPhone = faker.number().digits(10);

        t.packageType = PackageType.BASIC;
        t.billingCycle = BillingCycle.MONTHLY;

       // t.addons = List.of(
               // AddonType.API_ACCESS,
             //   AddonType.PRIORITY_SUPPORT,
               // AddonType.CUSTOM_BRANDING,
               // AddonType.ADVANCED_REPORTING
       // );

        // Debug (optional)
        System.out.println("TenantName: " + t.tenantName);
        System.out.println("Domain: " + t.domain);
        System.out.println("Email: " + t.businessEmail);

        return t;
    }
}
