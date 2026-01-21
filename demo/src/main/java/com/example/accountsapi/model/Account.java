package com.example.accountsapi.model;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "accounts")
public class Account {

  @Id
  private String id;

  @NotBlank
  private String firstName;

  @NotBlank
  private String lastName;

  @NotBlank
  private String cin;

  @NotBlank
  private String accountNumber;

  @NotBlank
  private String agency;

  @NotNull
  private Long amount;

  public Account() {}

  // getters/setters
  public String getId() { return id; }
  public void setId(String id) { this.id = id; }

  public String getFirstName() { return firstName; }
  public void setFirstName(String firstName) { this.firstName = firstName; }

  public String getLastName() { return lastName; }
  public void setLastName(String lastName) { this.lastName = lastName; }

  public String getCin() { return cin; }
  public void setCin(String cin) { this.cin = cin; }

  public String getAccountNumber() { return accountNumber; }
  public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

  public String getAgency() { return agency; }
  public void setAgency(String agency) { this.agency = agency; }

  public Long getAmount() { return amount; }
  public void setAmount(Long amount) { this.amount = amount; }
}
