package com.google.android.gms.internal.ads;

import java.util.HashSet;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qa */
/* JADX INFO: loaded from: classes4.dex */
public final class C9371qa {

    /* JADX INFO: renamed from: a */
    public static final HashSet f54885a = new HashSet();

    /* JADX INFO: renamed from: b */
    public static String f54886b = "media3.common";

    /* JADX INFO: renamed from: a */
    public static synchronized String m54640a() {
        return f54886b;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m54641b(String str) {
        if (f54885a.add(str)) {
            String str2 = f54886b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 2 + str.length());
            sb2.append(str2);
            sb2.append(", ");
            sb2.append(str);
            f54886b = sb2.toString();
        }
    }
}
