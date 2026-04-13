package app;

public class NotificationService {
    private EmailService emailService;
    private RedSocial redSocial;
    private SMS sms;

    public NotificationService(){
        this.emailService = new EmailService();
        this.redSocial = new RedSocial();
        this.sms = new SMS();
    }

    public void notificarUsuario(String usuario, String mensaje){
        emailService.enviarCorreo(usuario, mensaje);
        redSocial.enviarnoti(usuario, mensaje);
        sms.enviarsms(usuario, mensaje);
    }

    public void notiRed(String usuario, String mensaje){
        redSocial.enviarnoti(usuario, mensaje);
    }
    public void notiSMS(String usuario, String mensaje){
        sms.enviarsms(usuario, mensaje);
    }


}