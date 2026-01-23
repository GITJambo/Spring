package spring.curso.demo.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "person")
public class Person implements Serializable {
    private static long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long   id;

    @Column(nullable = false, length = 80)
    private String name;
    @Column(name="surName", nullable = false, length = 80)
    private String surName;
    @Column(nullable = false, length = 100)
    private String address;
    @Column(nullable = true, length = 20)
    private String gender;
    @Column(nullable = true, length = 20)
    private Date birthday;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public static void setSerialVersionUID(long serialVersionUID) {
        Person.serialVersionUID = serialVersionUID;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getSurName() {
        return surName;
    }
    public void setSurName(String surName) {
        this.surName = surName;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getBirthday() { return birthday;}
    public void setBirthday(Date birthday) { this.birthday = birthday;}


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person that = (Person) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(surName, that.surName) && Objects.equals(address, that.address) && Objects.equals(gender, that.gender) && Objects.equals(birthday, that.birthday);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, surName, address, gender, birthday);
    }

//    @Override
//    public boolean equals(Object o) {
//        if (o == null || getClass() != o.getClass()) return false;
//        Person person = (Person) o;
//        return Objects.equals(id, person.id) && Objects.equals(name, person.name) && Objects.equals(surName, person.surName) && Objects.equals(address, person.address) && Objects.equals(gender, person.gender);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, name, surName, address, gender);
//    }
}
