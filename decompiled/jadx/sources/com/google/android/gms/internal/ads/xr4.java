package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class xr4 {
    /* JADX INFO: renamed from: a */
    public static a65 m57959a(bi4 bi4Var, Integer num) throws GeneralSecurityException {
        if (bi4Var == bi4.f44493e) {
            if (num == null) {
                return cr4.f45469a;
            }
            C3558d.m15416a("RAW output prefix type cannot have an id requirement");
            return null;
        }
        if (num != null) {
            if (bi4Var == bi4.f44491c) {
                return cr4.m47904b(num.intValue());
            }
            if (bi4Var == bi4.f44492d || bi4Var == bi4.f44494f) {
                return cr4.m47903a(num.intValue());
            }
            throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(bi4Var.toString()));
        }
        String string = bi4Var.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 40);
        sb2.append("idRequirement must be non-null for ");
        sb2.append(string);
        sb2.append(" type");
        throw new GeneralSecurityException(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    public static int m57960b(ai4 ai4Var) throws GeneralSecurityException {
        if (ai4Var.equals(ai4.f42778b)) {
            return 2;
        }
        if (ai4Var.equals(ai4.f42779c)) {
            return 3;
        }
        if (ai4Var.equals(ai4.f42780d)) {
            return 4;
        }
        if (ai4Var.equals(ai4.f42781e)) {
            return 5;
        }
        if (ai4Var.equals(ai4.f42782f)) {
            return 6;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(ai4Var.toString()));
    }

    /* JADX INFO: renamed from: c */
    public static ai4 m57961c(int i10) throws GeneralSecurityException {
        int i11 = i10 - 2;
        if (i11 == 0) {
            return ai4.f42778b;
        }
        if (i11 == 1) {
            return ai4.f42779c;
        }
        if (i11 == 2) {
            return ai4.f42780d;
        }
        if (i11 == 3) {
            return ai4.f42781e;
        }
        if (i11 == 4) {
            return ai4.f42782f;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(Integer.toString(i11)));
    }

    /* JADX INFO: renamed from: d */
    public static bi4 m57962d(int i10) throws GeneralSecurityException {
        int i11 = i10 - 2;
        if (i11 == 0) {
            return bi4.f44490b;
        }
        if (i11 == 1) {
            return bi4.f44491c;
        }
        if (i11 == 2) {
            return bi4.f44492d;
        }
        if (i11 == 3) {
            return bi4.f44493e;
        }
        if (i11 == 4) {
            return bi4.f44494f;
        }
        if (i11 == 5) {
            return bi4.f44495g;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(Integer.toString(i11)));
    }

    /* JADX INFO: renamed from: e */
    public static int m57963e(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var.equals(bi4.f44490b)) {
            return 2;
        }
        if (bi4Var.equals(bi4.f44491c)) {
            return 3;
        }
        if (bi4Var.equals(bi4.f44492d)) {
            return 4;
        }
        if (bi4Var.equals(bi4.f44493e)) {
            return 5;
        }
        if (bi4Var.equals(bi4.f44494f)) {
            return 6;
        }
        if (bi4Var.equals(bi4.f44495g)) {
            return 7;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(bi4Var.toString()));
    }
}
