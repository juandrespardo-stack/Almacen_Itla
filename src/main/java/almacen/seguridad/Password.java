package almacen.seguridad;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Cifrado de contraseñas con PBKDF2 y sal aleatoria.
 * Formato guardado: pbkdf2$iteraciones$sal$hash (menos de 140 caracteres).
 */
public final class Password {

    private static final String PREFIJO = "pbkdf2$";
    private static final int ITERACIONES = 120_000;

    private Password() { }

    public static String cifrar(String clave) {
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        Base64.Encoder b64 = Base64.getEncoder();
        return PREFIJO + ITERACIONES + "$" + b64.encodeToString(sal) + "$"
                + b64.encodeToString(derivar(clave, sal, ITERACIONES));
    }

    public static boolean estaCifrada(String guardada) {
        return guardada.startsWith(PREFIJO);
    }

    /** Compara la clave escrita con la guardada (acepta cuentas antiguas sin cifrar). */
    public static boolean verificar(String clave, String guardada) {
        if (!estaCifrada(guardada)) {
            return !guardada.isEmpty() && guardada.equals(clave);
        }
        String[] partes = guardada.split("\\$");
        byte[] sal = Base64.getDecoder().decode(partes[2]);
        byte[] esperado = Base64.getDecoder().decode(partes[3]);
        return MessageDigest.isEqual(esperado, derivar(clave, sal, Integer.parseInt(partes[1])));
    }

    private static byte[] derivar(String clave, byte[] sal, int iteraciones) {
        try {
            PBEKeySpec spec = new PBEKeySpec(clave.toCharArray(), sal, iteraciones, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo cifrar la contraseña", e);
        }
    }
}
