package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class ci4 {

    /* JADX INFO: renamed from: a */
    public final String f45358a;

    /* JADX INFO: renamed from: b */
    public final c85 f45359b;

    /* JADX INFO: renamed from: c */
    public final ai4 f45360c;

    /* JADX INFO: renamed from: d */
    public final bi4 f45361d;

    /* JADX INFO: renamed from: e */
    public final Integer f45362e;

    public ci4(String str, c85 c85Var, ai4 ai4Var, bi4 bi4Var, Integer num) {
        this.f45358a = str;
        this.f45359b = c85Var;
        this.f45360c = ai4Var;
        this.f45361d = bi4Var;
        this.f45362e = num;
    }

    /* JADX INFO: renamed from: a */
    public static ci4 m47804a(String str, c85 c85Var, ai4 ai4Var, bi4 bi4Var, Integer num) throws GeneralSecurityException {
        if (num != null && bi4Var.equals(bi4.f44493e)) {
            C3558d.m15416a("Cannot set idRequirement for OutputPrefixType RAW");
            return null;
        }
        if (num == null && !bi4Var.equals(bi4.f44493e)) {
            C3558d.m15416a("Cannot have null idRequirement unless OutputPrefixType is RAW");
            return null;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < '!' || cCharAt > '~') {
                StringBuilder sb2 = new StringBuilder(str.length() + 50 + String.valueOf(i10).length());
                sb2.append("typeURL ");
                sb2.append(str);
                sb2.append(" contains non-ascii character at position ");
                sb2.append(i10);
                throw new GeneralSecurityException(sb2.toString());
            }
        }
        return new ci4(str, c85Var, ai4Var, bi4Var, num);
    }

    /* JADX INFO: renamed from: b */
    public final String m47805b() {
        return this.f45358a;
    }

    /* JADX INFO: renamed from: c */
    public final c85 m47806c() {
        return this.f45359b;
    }

    /* JADX INFO: renamed from: d */
    public final ai4 m47807d() {
        return this.f45360c;
    }

    /* JADX INFO: renamed from: e */
    public final bi4 m47808e() {
        return this.f45361d;
    }

    /* JADX INFO: renamed from: f */
    public final Integer m47809f() {
        return this.f45362e;
    }
}
