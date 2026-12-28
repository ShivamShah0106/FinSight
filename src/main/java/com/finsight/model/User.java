package com.finsight.model;

public class User {
    private long userId;
    private String name;
    private String email;
    private String passwordHash;
    private String phone;
    private UserType userType;

    public User(String name, String email, String passwordHash, String phone, UserType userType) {
        setName(name);
        setEmail(email);
        setPasswordHash(passwordHash);
        setPhone(phone);
        setUserType(userType);
    }

    public long getUserId(){
        return userId;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPasswordHash(){
        return passwordHash;
    }
    public String getPhone(){
        return phone;
    }
    public UserType getUserType(){
        return userType;
    }

    public void assignGeneratedId(long userId){
        if(this.userId!=0){
            throw new IllegalStateException("User ID has already been assigned.");
        }
        if(userId<=0){
            throw new IllegalArgumentException("User ID must be positive.");
        }
        this.userId=userId;
    }
    public void setName(String name){
        if(name==null||name.isBlank()){
            System.out.println("Name cannot be empty!!");
            return;
        }
        this.name=name;
    }
    public void setEmail(String email){
        if (email == null || email.isBlank()) {
            System.out.println("Email cannot be empty!");
            return;
        }
        if (!email.contains("@")) {
            System.out.println("Invalid email address!");
            return;
        }
        this.email = email;
    }
    public void setPasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            System.out.println("Password hash cannot be empty!");
            return;
        }
        this.passwordHash = passwordHash;
    }
    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            this.phone = null;
            return;
        }
        if (!phone.matches("\\d{10}")) {
            System.out.println("Phone number must contain exactly 10 digits!");
            return;
        }

        this.phone = phone;
    }
    public void setUserType(UserType userType) {
        if (userType == null) {
            System.out.println("User type cannot be null!");
            return;
        }

        this.userType = userType;
    }
}
