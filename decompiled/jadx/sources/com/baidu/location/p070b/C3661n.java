package com.baidu.location.p070b;

import android.util.Base64;
import com.baidu.location.Jni;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.baidu.location.b.n */
/* JADX INFO: loaded from: classes2.dex */
public class C3661n {

    /* JADX INFO: renamed from: a */
    private boolean f17219a;

    /* JADX INFO: renamed from: b */
    private String[] f17220b;

    /* JADX INFO: renamed from: com.baidu.location.b.n$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3661n f17221a = new C3661n();
    }

    private C3661n() {
        this.f17219a = false;
        this.f17220b = null;
        try {
            String str = Jni.getldkaiv();
            if (str == null || !str.contains("|")) {
                return;
            }
            String[] strArrSplit = str.split("\\|");
            this.f17220b = strArrSplit;
            if (strArrSplit == null || strArrSplit.length != 2) {
                return;
            }
            this.f17219a = true;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m15949a(String str) {
        if (this.f17219a) {
            try {
                IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f17220b[1].getBytes("UTF-8"));
                SecretKeySpec secretKeySpec = new SecretKeySpec(this.f17220b[0].getBytes("UTF-8"), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m15950b(String str) {
        if (!this.f17219a) {
            return null;
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f17220b[1].getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f17220b[0].getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), "UTF-8");
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3661n m15948a() {
        return a.f17221a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m15951b() {
        return this.f17219a;
    }
}
