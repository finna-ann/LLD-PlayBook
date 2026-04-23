package Creational.Builder.Assignment.que9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

interface FromStep{
    ToStep addFrom(String from);
}

interface ToStep{
    OtherStep addTo(String... to);
}
interface OtherStep{
    OtherStep addCc(String... cc);
    OtherStep addSubject(String subject);
    OtherStep addBody(String body);
    OtherStep addAttach(String... attach);
    EmailMain send();
}

class EmailMain{
    private final String from;
    private final List<String> to;
    private final List<String> cc;
    private final String subject;
    private final String body;
    private final List<String> attach;

    EmailMain(EmailBuilderMain builder){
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
                 From        : %s
                 To          : %s
                 CC          : %s
                 Subject     : %s
                 Body        : %s
                 Attachments : %s
               ===================================""".formatted(
                from, to,
                cc.isEmpty()          ? "None" : cc,
                subject,
                body,
                attach.isEmpty() ? "None" : attach
        );
    }
}

class EmailBuilderMain implements FromStep, ToStep, OtherStep{
    String from;
    List<String> to = new ArrayList<>();
    List<String> cc = new ArrayList<>();
    String subject;
    String body;
    List<String> attach = new ArrayList<>();

    private EmailBuilderMain(){}

    public static FromStep builder(){
        return new EmailBuilderMain();
    }

    public ToStep addFrom(String from) {this.from = from; return this;}
    public OtherStep addTo(String... to) {Collections.addAll(this.to, to); return this;}
    public OtherStep addCc(String... cc) {Collections.addAll(this.cc, cc); return this;}
    public OtherStep addSubject(String subject) {
        if(this.subject != null){throw new IllegalArgumentException("Subject already set");}
        this.subject = subject;
        return this;
    }
    public OtherStep addBody(String body) {
        if(this.body != null){throw new IllegalArgumentException("Body already set");}
        this.body = body;
        return this;
    }
    public OtherStep addAttach(String... attach) {Collections.addAll(this.attach, attach); return this;}

    private EmailMain build(){
        return new EmailMain(this);
    }

    @Override
    public EmailMain send() {
        EmailMain email = build();
        System.out.println("Sending mail....");
        return email;
    }
}

public class EmailBuilderActual {
    public static void main(String[] args) {
        EmailMain e1 = EmailBuilderMain.builder().
                addFrom("silver@example.com").
                addTo("ann@example.com").
                addCc("finna@example.com").
                addSubject("Step-Builder").
                addBody("Step-Builder Class").
                addAttach("img.png").
                send();

        System.out.println(e1);
    }
}
