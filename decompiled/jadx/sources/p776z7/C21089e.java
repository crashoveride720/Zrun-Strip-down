package p776z7;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: z7.e */
/* JADX INFO: loaded from: classes.dex */
public class C21089e {
    /* JADX INFO: renamed from: a */
    public static String m98509a(String str) throws Exception {
        Charset charset = StandardCharsets.UTF_8;
        SecretKeySpec secretKeySpec = new SecretKeySpec("mltcloud@1234566".getBytes(charset), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec);
        return new String(cipher.doFinal(Base64.decode(str, 2)), charset);
    }
}
