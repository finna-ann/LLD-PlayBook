package Creational.Builder.Examples;

class Mail {
    public String from;
    public String to;
    public String cc ;
    public String bcc;
    public String subject;
    public String body;

    Mail(MailBuilder mailBuilder) {
        this.from = mailBuilder.from;
        this.to = mailBuilder.to;
        this.cc = mailBuilder.cc;
        this.bcc = mailBuilder.bcc;
        this.subject = mailBuilder.subject;
        this.body = mailBuilder.body;
    }

    public String toString() {
        return """
                ===================================
                  From       : %s
                  To         : %s
                  cc         : %s
                  bcc        : %s
                  subject    : %s
                  body       : %s
                ===================================""".formatted(
                from,
                to,
                cc != null ? cc : "None",
                bcc != null ? bcc : "None",
                subject.isEmpty() ? "None" : subject,
                body
        );
    }

}

class MailBuilder{
    String from;
    String to;
    String cc;
    String bcc;
    String subject;
    String body;

    public MailBuilder(String from, String to, String body) {
        this.from = from;
        this.to = to;
        this.body = body;
    }
    public MailBuilder addSubject(String subject) {
        this.subject = subject;
        return this;
    }
    public MailBuilder addCc(String cc) {
        this.cc = cc;
        return this;
    }
    public MailBuilder addBcc(String bcc) {
        this.bcc = bcc;
        return this;
    }

    public Mail createMail(){
        return new Mail(this);
    }
}

public class MailSystem {
    public static void main(String[] args) {
        MailBuilder mail = new MailBuilder("abc@example.com","pqr@example.com","Hello there").addSubject("Greetings").addCc("mnw@example.com");
        System.out.println(mail.createMail());
    }
}
