package hr.algebra.iisusersbackend.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "User", namespace = "http://algebra.hr/iis/users", propOrder = {
        "id",
        "firstName",
        "lastName",
        "email",
        "username",
        "role"
})
public class SoapUser {

    @XmlElement(namespace = "http://algebra.hr/iis/users")
    private Long id;

    @XmlElement(namespace = "http://algebra.hr/iis/users")
    private String firstName;

    @XmlElement(namespace = "http://algebra.hr/iis/users")
    private String lastName;

    @XmlElement(namespace = "http://algebra.hr/iis/users")
    private String email;

    @XmlElement(namespace = "http://algebra.hr/iis/users")
    private String username;

    @XmlElement(namespace = "http://algebra.hr/iis/users")
    private String role;

    public SoapUser() {
    }

    public SoapUser(Long id, String firstName, String lastName, String email, String username, String role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.username = username;
        this.role = role;
    }
}