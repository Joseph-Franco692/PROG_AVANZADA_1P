package app;

public class Main {
    public static void main(String[] args) {
        NotificationService service = new NotificationService(new EmailService(), new RedSocial(), new SMS());

        service.notificarUsuario("JuanChotaCorta@gmail.com","Hola Mundo");
        System.out.println("=============================================");
        service.notiRed("Scarlett Johansson", "Hola como estas");
        service.notiSMS("Tuenti", "Gira tu ruleta y obten megas:D");

    }
}



