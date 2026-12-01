package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9413rf {

    /* JADX INFO: renamed from: a */
    public final String f55579a;

    /* JADX INFO: renamed from: b */
    public final int f55580b;

    /* JADX INFO: renamed from: c */
    public final String f55581c;

    /* JADX INFO: renamed from: d */
    public final Set f55582d;

    public C9413rf(String str, int i10, String str2, Set set) {
        this.f55580b = i10;
        this.f55579a = str;
        this.f55581c = str2;
        this.f55582d = set;
    }

    /* JADX INFO: renamed from: a */
    public static C9413rf m55109a(String str, int i10) {
        String str2;
        String strTrim = str.trim();
        g64.m49630a(!strTrim.isEmpty());
        int iIndexOf = strTrim.indexOf(" ");
        if (iIndexOf == -1) {
            str2 = "";
        } else {
            String strTrim2 = strTrim.substring(iIndexOf).trim();
            strTrim = strTrim.substring(0, iIndexOf);
            str2 = strTrim2;
        }
        String str3 = m93.f52494a;
        String[] strArrSplit = strTrim.split("\\.", -1);
        String str4 = strArrSplit[0];
        HashSet hashSet = new HashSet();
        for (int i11 = 1; i11 < strArrSplit.length; i11++) {
            hashSet.add(strArrSplit[i11]);
        }
        return new C9413rf(str4, i10, str2, hashSet);
    }

    /* JADX INFO: renamed from: b */
    public static C9413rf m55110b() {
        return new C9413rf("", 0, "", Collections.EMPTY_SET);
    }
}
