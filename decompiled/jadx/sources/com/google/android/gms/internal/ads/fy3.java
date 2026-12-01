package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class fy3 {

    /* JADX INFO: renamed from: a */
    public final File f47790a;

    /* JADX INFO: renamed from: b */
    public final oj3 f47791b;

    /* JADX INFO: renamed from: c */
    public final a34 f47792c;

    public fy3(File file, oj3 oj3Var, a34 a34Var) {
        this.f47790a = file;
        this.f47791b = oj3Var;
        this.f47792c = a34Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m49497a(byte[] bArr) {
        boolean zM53907a;
        try {
            File file = this.f47790a;
            rc4.m55093b(file);
            rc4.m55092a(bArr, file);
            zM53907a = this.f47791b.m53907a(file);
        } catch (IOException | GeneralSecurityException e10) {
            this.f47792c.m46008d(2027, e10);
            zM53907a = false;
        }
        try {
            this.f47790a.delete();
        } catch (SecurityException unused) {
        }
        return zM53907a;
    }
}
