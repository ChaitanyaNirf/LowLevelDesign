package creationalPatterns.prototype;

import java.util.HashMap;
import java.util.Map;

public class Prototype {

    interface EmailTemplate extends Cloneable {
        EmailTemplate clone();

        void setContent(String content);

        void send(String to);

        void printContent();
    }

    static class WelcomeEmail implements EmailTemplate {

        private String subject;
        private String content;

        WelcomeEmail() {
            this.subject = "Welcome";
            this.content = "Hello, thank you for joining us !";
        }

        @Override
        public void setContent(String content) {
            this.content = content;
        }

        @Override
        public void send(String to) {
            System.out.println("Sending to " + to);
        }

        @Override
        public EmailTemplate clone() {
            try {
                return (WelcomeEmail) super.clone();
            } catch (Exception e) {
                throw new RuntimeException("Clone failed");
            }
        }

        public void printContent() {
            System.out.println(this.subject + " " + this.content);
        }

    }

    public class EmailTemplateRegistry {
        private static final Map<String, EmailTemplate> templateRegistry = new HashMap<>();

        static {
            templateRegistry.put("welcome", new WelcomeEmail());
        }

        public static EmailTemplate getTemplate(String type) {
            return templateRegistry.get(type).clone();
        }
    }

    public static void main(String[] args) {
        EmailTemplate welcomeEmail1 = EmailTemplateRegistry.getTemplate("welcome");
        welcomeEmail1.setContent("this is welcome 1");
        EmailTemplate welcomeEmail2 = EmailTemplateRegistry.getTemplate("welcome");
        welcomeEmail2.setContent("this is welcome email 2");

        welcomeEmail1.printContent();
        welcomeEmail2.printContent();
    }
}


// Pros 
// faster object creation
// reduces subclassing 
// runtime object configuration 
// great for ui/ux cloning 

// cons 
// deep cloning can be hard 
// difficult with circular reference 
// might introduce bugs, so only use prototype pattern when the cloning is easier 