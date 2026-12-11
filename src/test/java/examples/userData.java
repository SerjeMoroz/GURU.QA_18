package examples;

import java.io.File;

public class userData {

    private String firstName,
            lastName,
            email,
            gender,
            phone,
            birtDay,
            birtMonth,
            birtYear,
            subject,
            hobby,
            photo,
            currAddress,
            state,
            city;

    public userData withFirstname(String firstname){
        this.firstName = firstname;
        return this;
    }
    public userData withLastName(String lastName){
        this.lastName = lastName;
        return this;
    }
    public userData withEmail(String email){
        this.email = email;
        return this;
    }
    public userData withGenders(String genders){
        this.gender = genders;
        return this;
    }
    public userData withNumberPhone(String numberPhone){
        this.phone = numberPhone;
        return this;
    }
    public userData withBirtDay(String birtDay){
        this.birtDay = birtDay;
        return this;
    }
    public userData withBirtMonth(String birtMonth){
        this.birtMonth = birtMonth;
        return this;
    }
    public userData withBirtYear(String birtYear){
        this.birtYear = birtYear;
        return this;
    }
    public userData withSubject(String subject){
        this.subject = subject;
        return this;
    }
    public userData withHobby(String hobby){
        this.hobby = hobby;
        return this;
    }
    public userData withPhoto(String photo){
        this.photo = photo;
        return this;
    }
    public userData withCurrAddress(String currAddress){
        this.currAddress = currAddress;
        return this;
    }
    public userData withAddressState(String state){
        this.state = state;
        return this;
    }
    public userData withAddressCity(String city){
        this.city = city;
        return this;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getEmail(){
        return email;
    }
    public String getGender(){
        return gender;
    }
    public String getPhone(){
        return phone;
    }
    public String getBirtDay(){
        return birtDay;
    }
    public String getBirtMonth(){
        return birtMonth;
    }
    public String getBirtYear(){
        return birtYear;
    }
    public String getSubject(){
        return subject;
    }
    public String getHobby(){
        return hobby;
    }
    public String getCurrAddress(){
        return currAddress;
    }
    public String getState(){
        return state;
    }
    public String getCity(){
        return city;
    }
    public File getPhoto(){
        return photo != null ? new File(photo) : null;
    }
}
