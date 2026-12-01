package com.artillery.wechat.utils;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import p443ko.C15489c;
import p687vo.C19606c0;

/* JADX INFO: renamed from: com.artillery.wechat.utils.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2864a {
    /* JADX INFO: renamed from: a */
    public static final String m12558a(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        str.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = "mltcloud@1234566".getBytes(charset);
        bytes.getClass();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec);
        byte[] bArrDoFinal = cipher.doFinal(C15489c.m79854g(C15489c.f83299f, str, 0, 0, 6, null));
        bArrDoFinal.getClass();
        return C19606c0.m93809B(bArrDoFinal);
    }
}
