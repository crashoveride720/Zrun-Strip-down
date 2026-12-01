package com.baidu.xclient.gdid.p238j;

import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.j.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8172c {
    /* JADX INFO: renamed from: a */
    public static void m43259a(StringBuilder sb2, String str, String str2) {
        if (sb2.length() != 0) {
            sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        }
        sb2.append(str);
        sb2.append("*");
        sb2.append(str2);
    }

    /* JADX INFO: renamed from: a */
    public static String m43258a(String str, String str2, StringBuilder sb2) {
        if (!m43260a(str2) && !TextUtils.isEmpty(str2)) {
            return str2;
        }
        m43259a(sb2, str, str2);
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43260a(String str) {
        return "-1000".equals(str) || "-1001".equals(str);
    }
}
