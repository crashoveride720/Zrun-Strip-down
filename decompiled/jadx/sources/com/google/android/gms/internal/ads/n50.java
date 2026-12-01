package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public class n50 {

    /* JADX INFO: renamed from: a */
    public final String f53126a;

    /* JADX INFO: renamed from: b */
    public final Object f53127b;

    /* JADX INFO: renamed from: c */
    public final int f53128c;

    public n50(String str, Object obj, int i10) {
        this.f53126a = str;
        this.f53127b = obj;
        this.f53128c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static n50 m53276a(String str, boolean z10) {
        return new n50(str, Boolean.valueOf(z10), 1);
    }

    /* JADX INFO: renamed from: b */
    public static n50 m53277b(String str, long j10) {
        return new n50(str, Long.valueOf(j10), 2);
    }

    /* JADX INFO: renamed from: c */
    public static n50 m53278c(String str, double d10) {
        return new n50(str, Double.valueOf(d10), 3);
    }

    /* JADX INFO: renamed from: d */
    public static n50 m53279d(String str, String str2) {
        return new n50("gad:dynamite_module:experiment_id", "", 4);
    }

    /* JADX INFO: renamed from: e */
    public final Object m53280e() {
        v60 v60VarM57729a = x60.m57729a();
        if (v60VarM57729a == null) {
            if (x60.m57730b() != null) {
                x60.m57730b().m57257k();
            }
            return this.f53127b;
        }
        int i10 = this.f53128c - 1;
        if (i10 == 0) {
            return v60VarM57729a.mo56834d(this.f53126a, ((Boolean) this.f53127b).booleanValue());
        }
        if (i10 == 1) {
            return v60VarM57729a.mo56832b(this.f53126a, ((Long) this.f53127b).longValue());
        }
        String str = this.f53126a;
        return i10 != 2 ? v60VarM57729a.mo56831a(str, (String) this.f53127b) : v60VarM57729a.mo56833c(str, ((Double) this.f53127b).doubleValue());
    }
}
