package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes4.dex */
public final class g84 {
    /* JADX INFO: renamed from: a */
    public static void m49657a(Object obj, Object obj2) {
        if (obj == null) {
            C3582i.m15514a("null key in entry: null=".concat(String.valueOf(obj2)));
            return;
        }
        if (obj2 != null) {
            return;
        }
        String string = obj.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 26);
        sb2.append("null value in entry: ");
        sb2.append(string);
        sb2.append("=null");
        throw new NullPointerException(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    public static int m49658b(int i10, String str) {
        if (i10 >= 0) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 29 + String.valueOf(i10).length());
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }
}
