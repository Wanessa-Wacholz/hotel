package segInf;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

public class Hash {
    public static String criarHash (String senha) throws NoSuchAlgorithmException, NoSuchProviderException {
        String passwordToHash = senha;
        String securePassword = getPasswordDigest(passwordToHash, "12345");
        return securePassword;
    }

    private static String toHextString(byte[] bytes){
        StringBuilder sb = new StringBuilder();
        for(byte i : bytes){
            sb.append(String.format("%02x", i));
        }
        return sb.toString();
    }

    private static String getPasswordDigest(String passwordHash, String salt){
        try{
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt.getBytes());
            byte[] bytes = md.digest(passwordHash.getBytes());
            return toHextString(bytes);
        }catch(NoSuchAlgorithmException e){
            System.out.println("Should not get here");
            return "";
        }
    }

    /*private static String getSalt() throws NoSuchAlgorithmException, NoSuchProviderException{
        try {
            SecureRandom sr = SecureRandom.getInstance("SHA1PRNG", "SUN");
            byte[] salt = new byte[16];
            sr.nextBytes(salt);
            return toHextString(salt);
        } catch (java.security.NoSuchProviderException ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, null, ex);
            return "Erro: " + ex;
        }
    }*/
}
