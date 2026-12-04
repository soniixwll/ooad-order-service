package ua.edu.ucu.apps.orders.mail;

/** Creates a gift letter. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        return new Mail(client.getEmail(), "A gift for you",
                MailTemplate.greeting(client) + "\nWe have a gift for you: " + gift + ".");
    }
}
