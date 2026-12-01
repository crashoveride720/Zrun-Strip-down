package com.baidu.p055ar;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.if */
/* JADX INFO: loaded from: classes.dex */
public final class C3208if {

    /* JADX INFO: renamed from: yq */
    private Map<String, String> f15204yq;

    /* JADX INFO: renamed from: yr */
    private int f15205yr;

    /* JADX INFO: renamed from: a */
    public static void m14120a(Context context, C3208if c3208if) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("ar_res_info", 0).edit();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : c3208if.f15204yq.entrySet()) {
            sb2.append(entry.getKey() + " " + entry.getValue() + "\n");
        }
        editorEdit.putString("res_version", sb2.toString());
        editorEdit.putInt("ar_sdk_version", c3208if.f15205yr);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: fP */
    public static C3208if m14121fP() {
        C3208if c3208if = new C3208if();
        c3208if.f15204yq = new HashMap();
        c3208if.f15205yr = C3265kg.getVersionCode();
        return c3208if;
    }

    /* JADX INFO: renamed from: i */
    public static C3208if m14122i(Context context) {
        C3208if c3208if = new C3208if();
        SharedPreferences sharedPreferences = context.getSharedPreferences("ar_res_info", 0);
        String string = sharedPreferences.getString("res_version", "");
        c3208if.f15204yq = new HashMap();
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                String strTrim = str.trim();
                int iIndexOf = strTrim.indexOf(" ");
                if (iIndexOf > 0) {
                    c3208if.f15204yq.put(strTrim.substring(0, iIndexOf).trim(), strTrim.substring(iIndexOf + 1).trim());
                }
            }
        }
        c3208if.f15205yr = sharedPreferences.getInt("ar_sdk_version", 0);
        return c3208if;
    }

    /* JADX INFO: renamed from: by */
    public String m14123by(String str) {
        return this.f15204yq.get(str);
    }

    /* JADX INFO: renamed from: fQ */
    public int m14124fQ() {
        return this.f15205yr;
    }

    /* JADX INFO: renamed from: s */
    public void m14125s(String str, String str2) {
        this.f15204yq.put(str, str2);
    }
}
