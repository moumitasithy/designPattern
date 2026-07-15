interface Notification {
    void notifyUser();
}

class SMSNotification implements Notification {
    public void notifyUser() {
    
    }
}

class Email implements Notification {
    @Override
    public void notifyUser() {
     
    }
}


class push implements Notification {
    @Override
    public void notifyUser() {
    
    }
}


class NotificationFactory {
    public static Notification createNotification(String channel) {
        if (channel == null) {
            return null;
        }

        if (channel.equalsIgnoreCase("SMS")) {
            return new SMSNotification();
        }

        if (channel.equalsIgnoreCase("Email")) {
            return new Email();
        }


        if (channel.equalsIgnoreCase("PUSH")) {
            return new push();
        }

    }
}


public class Simple_Factory {

    public static void main(String[] args) {
        Notification sms = NotificationFactory.createNotification("SMS");
        sms.notifyUser();
        Notification Email = NotificationFactory.createNotification("Email");
        Email.notifyUser();

    }
}
