package com.assignment14;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.math.BigInteger;
interface Encryptable {
    String encrypt(String data) throws Exception;
    String decrypt(String encryptedData) throws Exception;
}
class AES implements Encryptable {
    private SecretKey key;
    AES() throws Exception {
        KeyGenerator generator = KeyGenerator.getInstance("AES");
        generator.init(128);
        key = generator.generateKey();
    }
    public String encrypt(String data) throws Exception {
        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(128, iv));
        byte[] encrypted = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
        byte[] result = new byte[iv.length + encrypted.length];
        System.arraycopy(iv, 0, result, 0, iv.length);
        System.arraycopy(encrypted, 0, result, iv.length, encrypted.length);
        return new BigInteger(1, result).toString(16) + ":" + result.length;
    }
    public String decrypt(String encryptedData) throws Exception {
        String[] parts = encryptedData.split(":");
        byte[] raw = new BigInteger(parts[0], 16).toByteArray();
        byte[] result = new byte[Integer.parseInt(parts[1])];
        int count = Math.min(raw.length, result.length);
        System.arraycopy(raw, raw.length - count, result, result.length - count, count);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(128, Arrays.copyOfRange(result, 0, 12)));
        return new String(cipher.doFinal(Arrays.copyOfRange(result, 12, result.length)), StandardCharsets.UTF_8);
    }
}
class RSA implements Encryptable {
    private KeyPair keys;
    RSA() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        keys = generator.generateKeyPair();
    }
    public String encrypt(String data) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keys.getPublic());
        byte[] result = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
        StringBuilder hex = new StringBuilder();
        for (byte b : result) hex.append(String.format("%02x", b & 255));
        return hex.toString();
    }
    public String decrypt(String encryptedData) throws Exception {
        byte[] bytes = new byte[encryptedData.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) Integer.parseInt(encryptedData.substring(i * 2, i * 2 + 2), 16);
        }
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(Cipher.DECRYPT_MODE, keys.getPrivate());
        return new String(cipher.doFinal(bytes), StandardCharsets.UTF_8);
    }
}
public class EncryptableMain {
    public static void main(String[] args) throws Exception {
        AES aes = new AES();
        RSA rsa = new RSA();
        String a = aes.encrypt("Hello Java");
        String b = rsa.encrypt("Hello Java");
        System.out.println("AES decrypted: " + aes.decrypt(a));
        System.out.println("RSA decrypted: " + rsa.decrypt(b));
    }
}
