package hr.algebra.iisusersbackend.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "SearchUsersResponse", namespace = "http://algebra.hr/iis/users")
@XmlType(name = "", propOrder = {"users"})
public class SearchUsersResponse {

    @XmlElement(name = "user", namespace = "http://algebra.hr/iis/users")
    private List<SoapUser> users = new ArrayList<>();

    public SearchUsersResponse() {
    }

    public List<SoapUser> getUsers() {
        return users;
    }

    public void setUsers(List<SoapUser> users) {
        this.users = users;
    }
}