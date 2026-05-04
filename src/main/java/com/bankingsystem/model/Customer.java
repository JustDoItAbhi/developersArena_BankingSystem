package com.bankingsystem.model;

import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    private String customerId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private List<String> accountIds;

    private Customer(CustomerBuilder builder) {
        this.customerId = builder.customerId;
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
        this.address = builder.address;
        this.accountIds = new ArrayList<>();
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public List<String> getAccountIds(String accountId) { return accountIds; }

    public void addAccountId(String accountId) {
        this.accountIds.add(accountId);
    }
    public static class CustomerBuilder {
        private String customerId;
        private String name;
        private String email;
        private String phone;
        private String address;

        public CustomerBuilder(String customerId, String name) {
            this.customerId = customerId;
            this.name = name;
        }

        public CustomerBuilder email(String email) {
            this.email = email;
            return this;
        }

        public CustomerBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public CustomerBuilder address(String address) {
            this.address = address;
            return this;
        }

        public Customer build() {
            return new Customer(this);
        }
    }
}
