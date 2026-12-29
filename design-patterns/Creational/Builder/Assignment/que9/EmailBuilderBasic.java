package Creational.Builder.Assignment.que9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Email{
    private final String from;
    private final List<String> to;
    private final List<String> cc;
    private final String subject;
    private final String body;
    private final List<String> attach;

    Email(EmailBuilder builder){
        this.from = builder.from;
        this.to = builder.to;
        this.cc = builder.cc;
        this.subject = builder.subject;
        this.body = builder.body;
        this.attach = builder.attach;
    }

    public String toString() {
        return """
               ===================================
                 To          : %s
                 CC          : %s
                 Subject     : %s
                 Body        : %s
                 Attachments : %s
               ===================================""".formatted(
                to,
                cc.isEmpty()          ? "None" : cc,
                subject,
                body,
                attach.isEmpty() ? "None" : attach
        );
    }
}

class EmailBuilder {
    String from;
    List<String> to = new ArrayList<>();
    List<String> cc = new ArrayList<>();
    String subject;
    String body;
    List<String> attach=new ArrayList<>();

    public EmailBuilder addFrom(String from){ this.from = from; return this; }
    public EmailBuilder addTo(String... to){ Collections.addAll(this.to, to); return this;}
    public EmailBuilder addCc(String... cc){ Collections.addAll(this.cc, cc); return this;}
    public EmailBuilder addSubject(String subject){ this.subject = subject; return this;}
    public EmailBuilder addBody(String body){ this.body = body; return this;}
    public EmailBuilder addAttach(String... attach){ Collections.addAll(this.attach, attach); return this;}

    public Email build(){
        return new Email(this);
    }

    public Email send(){
        Email email = build();
        System.out.println("Sending mail....");
        return email;
    }
}

public class EmailBuilderBasic {
    public static void main(String[] args) {
        Email e1 = new EmailBuilder().
                addFrom("ann@example.com").
                addTo("silver@example.com").
                addCc("finna@example.com").
                addSubject("Subject of Builder Class").
                addBody("Body of Builder Class").
                addAttach("img.png").
                send();

        System.out.println(e1);
    }
}
