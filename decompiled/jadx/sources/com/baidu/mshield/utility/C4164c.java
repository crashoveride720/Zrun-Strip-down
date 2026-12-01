package com.baidu.mshield.utility;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.mshield.core.C4148a;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.sec.privacy.p230e.C7967a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.mshield.utility.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4164c {

    /* JADX INFO: renamed from: a */
    public static String f20751a;

    /* JADX INFO: renamed from: a */
    public static String m18210a(byte[] bArr, String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (z10) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m18212b(Context context) {
        try {
            if (!TextUtils.isEmpty(f20751a)) {
                return f20751a;
            }
            String strM18208a = m18208a(context, false);
            if (!TextUtils.isEmpty(strM18208a)) {
                f20751a = strM18208a;
                return strM18208a;
            }
            C4159a c4159aM18089a = C4159a.m18089a(context);
            String strM18159q = c4159aM18089a.m18159q();
            if (!TextUtils.isEmpty(strM18159q)) {
                try {
                    String strM18209a = m18209a(strM18159q);
                    if (!TextUtils.isEmpty(strM18209a)) {
                        f20751a = strM18209a;
                        return strM18209a;
                    }
                } catch (Throwable th2) {
                    C4134a.m17966a(th2);
                }
            }
            String strM18152n = c4159aM18089a.m18152n();
            if (!TextUtils.isEmpty(strM18152n)) {
                c4159aM18089a.m18139i(new String(Base64.encode(C4142a.m18003b(strM18152n.getBytes("UTF-8"), C4142a.m18001a(16)), 10), "UTF-8"));
                f20751a = strM18152n;
                return strM18152n;
            }
            String strM18213c = m18213c(context);
            String strM18215e = m18215e(context);
            if (TextUtils.isEmpty(strM18215e)) {
                strM18215e = "0";
            }
            String str = strM18213c + "|" + new StringBuffer(strM18215e).reverse().toString();
            String str2 = new String(Base64.encode(C4142a.m18003b(str.getBytes("UTF-8"), C4142a.m18001a(16)), 10), "UTF-8");
            String strM18152n2 = c4159aM18089a.m18152n();
            if (!TextUtils.isEmpty(strM18152n2)) {
                f20751a = strM18152n2;
                return strM18152n2;
            }
            c4159aM18089a.m18136h(str);
            c4159aM18089a.m18139i(str2);
            f20751a = str;
            return str;
        } catch (Throwable th3) {
            C4134a.m17966a(th3);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m18213c(Context context) {
        String strM18215e;
        String strM18207a = "";
        try {
            strM18215e = m18215e(context);
            try {
                strM18207a = m18207a(context);
            } catch (Throwable th2) {
                th = th2;
                C4134a.m17966a(th);
            }
        } catch (Throwable th3) {
            th = th3;
            strM18215e = "";
        }
        return m18211a((strM18215e + strM18207a + UUID.randomUUID().toString()).getBytes(), true);
    }

    /* JADX INFO: renamed from: d */
    public static String m18214d(Context context) {
        try {
            try {
                if (TextUtils.isEmpty(C7967a.m42712a(context).m42728c("bd_setting_i", true))) {
                    m18215e(context);
                }
                TextUtils.isEmpty(m18215e(context));
                return "";
            } catch (Throwable th2) {
                C4134a.m17966a(th2);
                return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: e */
    public static String m18215e(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: f */
    public static String m18216f(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: g */
    public static String m18217g(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
                return displayMetrics.widthPixels + "*" + displayMetrics.heightPixels;
            }
            return displayMetrics.heightPixels + "*" + displayMetrics.widthPixels;
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m18218h(Context context) {
        try {
            String strM18128f = C4159a.m18089a(context).m18128f();
            return !TextUtils.isEmpty(strM18128f) ? strM18128f : "";
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m18219i(Context context) {
        try {
            if (TextUtils.isEmpty(C4139a.m17996d(context, "bd_setting_i"))) {
                m18215e(context);
            }
            TextUtils.isEmpty(m18215e(context));
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: j */
    public static String m18220j(Context context) {
        String strM42728c;
        try {
            String strM18207a = m18207a(context);
            try {
                strM42728c = C7967a.m42712a(context).m42728c("bd_setting_i", true);
                try {
                    if (TextUtils.isEmpty(strM42728c)) {
                        strM42728c = m18215e(context);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C4134a.m17966a(th);
                }
            } catch (Throwable th3) {
                th = th3;
                strM42728c = "";
            }
            String strM42728c2 = C7967a.m42712a(context).m42728c("com.baidu.deviceid", true);
            if (TextUtils.isEmpty(strM42728c2)) {
                strM42728c2 = C7967a.m42712a(context).m42728c(m18211a(("com.baidu" + strM42728c + strM18207a).getBytes(), true), true);
            }
            if (strM42728c2 == null) {
                return "";
            }
            String strM18215e = m18215e(context);
            if (TextUtils.isEmpty(strM18215e)) {
                strM18215e = "0";
            }
            return strM42728c2 + "|" + new StringBuffer(strM18215e).reverse().toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18207a(Context context) {
        return C4148a.m18025a("arid");
    }

    /* JADX INFO: renamed from: a */
    public static String m18211a(byte[] bArr, boolean z10) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return m18210a(messageDigest.digest(), "", z10);
        } catch (NoSuchAlgorithmException e10) {
            C4134a.m17966a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18209a(String str) {
        try {
            String str2 = new String(C4142a.m18002a(Base64.decode(str, 10), C4142a.m18001a(16)), "UTF-8");
            return !TextUtils.isEmpty(str2) ? str2 : "";
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18206a() {
        return Build.DISPLAY;
    }

    /* JADX INFO: renamed from: a */
    public static String m18208a(Context context, boolean z10) {
        try {
            Bundle bundleM18235a = C4168g.m18235a(context, "getRemoteZid", null, z10, null, false);
            if (bundleM18235a == null) {
                return "";
            }
            String string = bundleM18235a.getString("_zid");
            return !TextUtils.isEmpty(string) ? string : "";
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return "";
        }
    }
}
