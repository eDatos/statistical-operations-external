package es.gobcan.istac.statistical.operations.external.web.dto;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class ContactDetails {

    private BigInteger total;
    private List<Contact> contacts;

    public ContactDetails() {
        this.contacts = new ArrayList<>();
    }

    public BigInteger getTotal() {
        return total;
    }

    public void setTotal(BigInteger total) {
        this.total = total;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    public void addContact(Contact contact) {
        if (contact != null) {
            this.contacts.add(contact);
        }
    }
}
