package spring.curso.demo.dto.v1;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.springframework.hateoas.RepresentationModel;
import spring.curso.demo.serializer.GenderSerializer;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

@JsonPropertyOrder({"id", "name", "teste", "address", "gender", "birthday"})
public class PersonDTO extends RepresentationModel<PersonDTO> implements Serializable {
    public PersonDTO() {}
    private static long serialVersionUID = 1L;

    private Long   id;
    private String name;
    @JsonProperty("teste")
    private String surName;
    private String address;
//    @JsonIgnore
//    @JsonProperty("genero")
//    @JsonSerialize (using = GenderSerializer.class)
    @JsonSerialize(using = GenderSerializer.class) //TODO: DOESN'T WORK WHEN RETURNING JSON, ONLY XML/YAML
    private String gender;
    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date birthday;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public static void setSerialVersionUID(long serialVersionUID) {PersonDTO.serialVersionUID = serialVersionUID;}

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

    @JsonSerialize(using = GenderSerializer.class)
    public String getGender() { return gender; }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getBirthday() { return birthday;}
    public void setBirthday(Date birthday) { this.birthday = birthday;    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PersonDTO that = (PersonDTO) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(surName, that.surName) && Objects.equals(address, that.address) && Objects.equals(gender, that.gender) && Objects.equals(birthday, that.birthday);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, surName, address, gender, birthday);
    }
}
