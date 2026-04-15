package app;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {

    @Mock
    private EmailService emailServiceMock;

    @Mock
    private RedSocial redSocialMock;

    @Mock
    private SMS smsMock;

    @InjectMocks
    private NotificationService notificationService;

    private final String usuarioTest = "JuanChotaCorta@gmail.com";
    private final String mensajeTest = "Hola Mundo de Pruebas";

    @Test
    void testNotificarUsuarioLlamaATodosLosServicios() {
        notificationService.notificarUsuario(usuarioTest, mensajeTest);

        Mockito.verify(emailServiceMock, Mockito.times(1)).enviarCorreo(usuarioTest, mensajeTest);
        Mockito.verify(redSocialMock, Mockito.times(1)).enviarnoti(usuarioTest, mensajeTest);
        Mockito.verify(smsMock, Mockito.times(1)).enviarsms(usuarioTest, mensajeTest);
    }

    @Test
    void testNotiRedLlamaSoloARedSocial() {
        notificationService.notiRed(usuarioTest, mensajeTest);

        Mockito.verify(redSocialMock, Mockito.times(1)).enviarnoti(usuarioTest, mensajeTest);
        Mockito.verify(emailServiceMock, Mockito.never()).enviarCorreo(Mockito.anyString(), Mockito.anyString());
        Mockito.verify(smsMock, Mockito.never()).enviarsms(Mockito.anyString(), Mockito.anyString());
    }

    @Test
    void testNotiSMSLlamaSoloASMS() {
        notificationService.notiSMS(usuarioTest, mensajeTest);

        Mockito.verify(smsMock, Mockito.times(1)).enviarsms(usuarioTest, mensajeTest);
        Mockito.verify(emailServiceMock, Mockito.never()).enviarCorreo(Mockito.anyString(), Mockito.anyString());
        Mockito.verify(redSocialMock, Mockito.never()).enviarnoti(Mockito.anyString(), Mockito.anyString());
    }
}