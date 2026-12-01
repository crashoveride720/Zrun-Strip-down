package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.sec.privacy.p230e.C7967a;
import com.baidu.xclient.gdid.p238j.C8173d;
import java.security.SecureRandom;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.jni.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8178c {

    /* JADX INFO: renamed from: a */
    public static volatile C8178c f39599a;

    /* JADX INFO: renamed from: b */
    public Native f39600b = new Native();

    /* JADX INFO: renamed from: c */
    public Context f39601c;

    /* JADX INFO: renamed from: d */
    public String f39602d;

    /* JADX INFO: renamed from: e */
    public String f39603e;

    /* JADX INFO: renamed from: f */
    public String f39604f;

    /* JADX INFO: renamed from: g */
    public String f39605g;

    /* JADX INFO: renamed from: h */
    public String f39606h;

    /* JADX INFO: renamed from: i */
    public String f39607i;

    public C8178c(Context context) {
        this.f39601c = context;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m43299a(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    byte[] bArr2 = new byte[8];
                    new SecureRandom().nextBytes(bArr2);
                    byte[] bArr3 = new byte[bArr.length + 8];
                    System.arraycopy(bArr2, 0, bArr3, 0, 8);
                    System.arraycopy(bArr, 0, bArr3, 8, bArr.length);
                    return (byte[]) this.f39600b.jnictl(12, bArr3, null, null);
                }
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public String m43301b(String str) {
        String str2 = null;
        try {
            byte[] bArr = (byte[]) this.f39600b.jnictl(9, str, null, null);
            if (bArr != null) {
                str2 = new String(bArr);
            }
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: c */
    public int m43302c() {
        String str = null;
        try {
            str = (String) this.f39600b.jnictl(7, null, null, null);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        if (str == null) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    /* JADX INFO: renamed from: d */
    public String m43304d() {
        String str = null;
        try {
            str = (String) this.f39600b.jnictl(14, null, null, null);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* JADX INFO: renamed from: e */
    public String m43307e(String str) {
        String str2;
        try {
            str2 = (String) this.f39600b.jnictl(13, str, null, null);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            str2 = "";
        }
        return TextUtils.isEmpty(str2) ? "|" : str2;
    }

    /* JADX INFO: renamed from: f */
    public String m43308f() {
        if (!C7967a.m42712a(this.f39601c).mo42679a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f39602d)) {
            this.f39602d = m43303c("ro.product.manufacturer");
        }
        if (TextUtils.isEmpty(this.f39602d)) {
            this.f39602d = Build.MANUFACTURER;
        }
        return this.f39602d;
    }

    /* JADX INFO: renamed from: g */
    public String m43309g() {
        if (!C7967a.m42712a(this.f39601c).mo42679a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f39603e)) {
            this.f39603e = m43303c("ro.product.name");
        }
        if (TextUtils.isEmpty(this.f39603e)) {
            this.f39603e = Build.PRODUCT;
        }
        return this.f39603e;
    }

    /* JADX INFO: renamed from: h */
    public String m43310h() {
        if (!C7967a.m42712a(this.f39601c).mo42679a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f39604f)) {
            this.f39604f = m43303c("ro.hardware");
        }
        if (TextUtils.isEmpty(this.f39604f)) {
            this.f39604f = Build.HARDWARE;
        }
        return this.f39604f;
    }

    /* JADX INFO: renamed from: i */
    public String m43311i() {
        if (!C7967a.m42712a(this.f39601c).mo42679a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f39605g)) {
            this.f39605g = m43303c("ro.product.device");
        }
        if (TextUtils.isEmpty(this.f39605g)) {
            this.f39605g = Build.DEVICE;
        }
        return this.f39605g;
    }

    /* JADX INFO: renamed from: j */
    public String m43312j() {
        if (!C7967a.m42712a(this.f39601c).mo42679a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f39606h)) {
            this.f39606h = m43303c("ro.product.board");
        }
        if (TextUtils.isEmpty(this.f39606h)) {
            this.f39606h = Build.BOARD;
        }
        return this.f39606h;
    }

    /* JADX INFO: renamed from: k */
    public String m43313k() {
        if (!C7967a.m42712a(this.f39601c).mo42679a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f39607i)) {
            this.f39607i = m43303c("ro.product.brand");
        }
        if (TextUtils.isEmpty(this.f39607i)) {
            this.f39607i = Build.BRAND;
        }
        return this.f39607i;
    }

    /* JADX INFO: renamed from: c */
    public String m43303c(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f39600b.jnictl(10, str, null, null);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: d */
    public String m43305d(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f39600b.jnictl(11, str, null, null);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: e */
    public String m43306e() {
        try {
            return (String) this.f39600b.jnictl(17, null, null, null);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public String m43300b() {
        String str = null;
        try {
            str = (String) this.f39600b.jnictl(6, null, null, null);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public Object m43296a(int i10, Object obj, Object obj2, Object obj3) {
        try {
            return this.f39600b.jnictl(i10, obj, obj2, obj3);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m43297a() {
        return this.f39600b.m43276a();
    }

    /* JADX INFO: renamed from: a */
    public String m43298a(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f39600b.jnictl(8, str, null, null);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: a */
    public static C8178c m43295a(Context context) {
        if (f39599a == null) {
            synchronized (C8178c.class) {
                try {
                    if (f39599a == null) {
                        f39599a = new C8178c(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39599a;
    }
}
