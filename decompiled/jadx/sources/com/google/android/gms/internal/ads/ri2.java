package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ri2 {

    /* JADX INFO: renamed from: a */
    public final String f55632a;

    /* JADX INFO: renamed from: b */
    public final String f55633b;

    /* JADX INFO: renamed from: c */
    public int f55634c;

    /* JADX INFO: renamed from: d */
    public long f55635d;

    /* JADX INFO: renamed from: e */
    public final Integer f55636e;

    public ri2(String str, String str2, int i10, long j10, Integer num) {
        this.f55632a = str;
        this.f55633b = str2;
        this.f55634c = i10;
        this.f55635d = j10;
        this.f55636e = num;
    }

    public final String toString() {
        Integer num;
        String str = this.f55632a;
        int i10 = this.f55634c;
        long j10 = this.f55635d;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(i10).length() + 1 + String.valueOf(j10).length());
        sb2.append(str);
        sb2.append(".");
        sb2.append(i10);
        sb2.append(".");
        sb2.append(j10);
        String string = sb2.toString();
        String str2 = this.f55633b;
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb3 = new StringBuilder(string.length() + 1 + String.valueOf(str2).length());
            sb3.append(string);
            sb3.append(".");
            sb3.append(str2);
            string = sb3.toString();
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44172v2)).booleanValue() || (num = this.f55636e) == null || TextUtils.isEmpty(str2)) {
            return string;
        }
        StringBuilder sb4 = new StringBuilder(string.length() + 1 + num.toString().length());
        sb4.append(string);
        sb4.append(".");
        sb4.append(num);
        return sb4.toString();
    }
}
