package hr.algebra.iisusersbackend.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "SearchUsersRequest", namespace = "http://algebra.hr/iis/users")
@XmlType(name = "", propOrder = {"term"})
public class SearchUsersRequest {

    @XmlElement(namespace = "http://algebra.hr/iis/users", required = true)
    private String term;

    public SearchUsersRequest() {
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }
}