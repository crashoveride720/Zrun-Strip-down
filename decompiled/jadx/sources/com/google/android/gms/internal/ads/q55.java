package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class q55 implements xh4 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f54826e = {0};

    /* JADX INFO: renamed from: a */
    public final nu4 f54827a;

    /* JADX INFO: renamed from: b */
    public final int f54828b;

    /* JADX INFO: renamed from: c */
    public final byte[] f54829c;

    /* JADX INFO: renamed from: d */
    public final byte[] f54830d;

    public q55(ts4 ts4Var) throws GeneralSecurityException {
        String strValueOf = String.valueOf(ts4Var.m56331f().m47940g());
        this.f54827a = new p55("HMAC".concat(strValueOf), new SecretKeySpec(ts4Var.m56330e().m47660c(eh4.m48731a()), "HMAC"));
        this.f54828b = ts4Var.m56331f().m47937d();
        this.f54829c = ts4Var.mo48856c().m46049c();
        if (ts4Var.m56331f().m47939f().equals(bt4.f44724d)) {
            this.f54830d = Arrays.copyOf(f54826e, 1);
        } else {
            this.f54830d = new byte[0];
        }
    }

    /* JADX INFO: renamed from: a */
    public static xh4 m54595a(hs4 hs4Var) throws GeneralSecurityException {
        return new q55(hs4Var);
    }

    /* JADX INFO: renamed from: b */
    public static xh4 m54596b(ts4 ts4Var) throws GeneralSecurityException {
        return new q55(ts4Var);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m54597c(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = this.f54830d;
        int length = bArr2.length;
        byte[] bArr3 = this.f54829c;
        return length > 0 ? l45.m52143a(bArr3, this.f54827a.mo52654a(l45.m52143a(bArr, bArr2), this.f54828b)) : l45.m52143a(bArr3, this.f54827a.mo52654a(bArr, this.f54828b));
    }

    public q55(hs4 hs4Var) throws GeneralSecurityException {
        this.f54827a = n55.m53287b(lu4.m52471c(mu4.m53147b(hs4Var.m50434f().m53991c()), hs4Var.m50433e()));
        this.f54828b = hs4Var.m50434f().m53992d();
        this.f54829c = hs4Var.mo48856c().m46049c();
        if (hs4Var.m50434f().m53994f().equals(ns4.f53497d)) {
            this.f54830d = Arrays.copyOf(f54826e, 1);
        } else {
            this.f54830d = new byte[0];
        }
    }

    public q55(nu4 nu4Var, int i10) throws GeneralSecurityException {
        this.f54827a = nu4Var;
        this.f54828b = i10;
        this.f54829c = new byte[0];
        this.f54830d = new byte[0];
        nu4Var.mo52654a(new byte[0], i10);
    }
}
