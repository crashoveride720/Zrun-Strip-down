package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.sec.privacy.p228b.C7963b;
import com.baidu.xclient.gdid.p238j.C8173d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.jni.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8176a {
    /* JADX INFO: renamed from: a */
    public static String[] m43282a(String str) {
        String[] strArrSplit;
        String str2;
        String[] strArr = new String[2];
        try {
            String[] strArrSplit2 = str.split("\n");
            if (strArrSplit2 != null) {
                for (String str3 : strArrSplit2) {
                    if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.trim().split(SystemInfoUtil.COLON)) != null && strArrSplit.length == 2 && (str2 = strArrSplit[0]) != null && strArrSplit[1] != null) {
                        String strTrim = str2.trim();
                        if (strTrim.equals("Hardware") || strTrim.equals("model name")) {
                            strArr[0] = strArrSplit[1].trim();
                        } else if (strTrim.equals("vendor_id") || strTrim.equals("Processor")) {
                            strArr[1] = strArrSplit[1].trim();
                        }
                    }
                }
            }
            return strArr;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return strArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43280a(int i10, int i11) {
        String binaryString = Integer.toBinaryString(i11);
        return i10 <= binaryString.length() && binaryString.charAt(i10 - 1) == '1';
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43281a(Context context, JSONObject jSONObject, String str, int i10, int i11, int i12) {
        if (C7963b.m42681a(context).mo42679a() || m43280a(i11, i12)) {
            return TextUtils.isEmpty(str) || jSONObject.optInt(str, i10) == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static Pair<Integer, Integer> m43279a(int i10, int i11, int i12) {
        if (i11 <= i10 || i10 == 0) {
            i10 = 1;
        }
        return new Pair<>(Integer.valueOf(i10), Integer.valueOf(i12));
    }
}
