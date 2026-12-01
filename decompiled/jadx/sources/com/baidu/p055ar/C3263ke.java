package com.baidu.p055ar;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.ar.ke */
/* JADX INFO: loaded from: classes.dex */
public final class C3263ke {
    public static String mPackageName;

    /* JADX INFO: renamed from: ch */
    public static String m14453ch(String str) {
        return str + "/ar/dumix_res.json";
    }

    /* JADX INFO: renamed from: f */
    public static String m14454f(Context context, String str) {
        String strM14455g = m14455g(context, str);
        if (strM14455g == null) {
            return null;
        }
        return strM14455g + File.separator + "temp";
    }

    /* JADX INFO: renamed from: g */
    public static String m14455g(Context context, String str) {
        String strM14494o = C3271km.m14494o(context);
        if (strM14494o == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM14494o);
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("sticker");
        sb2.append(str2);
        sb2.append("bar_");
        sb2.append(str);
        return sb2.toString();
    }

    public static String getPackageName() {
        return mPackageName;
    }

    /* JADX INFO: renamed from: h */
    public static String m14456h(Context context, String str) {
        String strM14455g = m14455g(context, str);
        if (strM14455g == null) {
            return null;
        }
        return strM14455g + File.separator + "ar";
    }

    public static void setPackageName(String str) {
        if (mPackageName == null) {
            mPackageName = str;
        }
    }
}
