package p278d8;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import p687vo.C19606c0;

/* JADX INFO: renamed from: d8.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13033j {
    /* JADX INFO: renamed from: a */
    public static final String m70193a(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        str.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = "mltcloud@1234566".getBytes(charset);
        bytes.getClass();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec);
        byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str, 2));
        bArrDoFinal.getClass();
        return C19606c0.m93809B(bArrDoFinal);
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m70194b(InputStream inputStream) throws IOException {
        inputStream.getClass();
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }
}
