package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class rr4 {

    /* JADX INFO: renamed from: a */
    public final Map f55768a;

    /* JADX INFO: renamed from: b */
    public final Map f55769b;

    public /* synthetic */ rr4(ur4 ur4Var, byte[] bArr) {
        this.f55768a = new HashMap(ur4Var.m56679c());
        this.f55769b = new HashMap(ur4Var.m56680d());
    }

    /* JADX INFO: renamed from: a */
    public final rr4 m55287a(qr4 qr4Var) throws GeneralSecurityException {
        if (qr4Var == null) {
            C3582i.m15514a("primitive constructor must be non-null");
            return null;
        }
        sr4 sr4Var = new sr4(qr4Var.m54807b(), qr4Var.m54808c(), null);
        Map map = this.f55768a;
        if (!map.containsKey(sr4Var)) {
            map.put(sr4Var, qr4Var);
            return this;
        }
        qr4 qr4Var2 = (qr4) map.get(sr4Var);
        if (qr4Var2.equals(qr4Var) && qr4Var.equals(qr4Var2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(sr4Var.toString()));
    }

    /* JADX INFO: renamed from: b */
    public final rr4 m55288b(wr4 wr4Var) throws GeneralSecurityException {
        Map map = this.f55769b;
        Class clsMo45904k = wr4Var.mo45904k();
        if (!map.containsKey(clsMo45904k)) {
            map.put(clsMo45904k, wr4Var);
            return this;
        }
        wr4 wr4Var2 = (wr4) map.get(clsMo45904k);
        if (wr4Var2.equals(wr4Var) && wr4Var.equals(wr4Var2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(clsMo45904k.toString()));
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map m55289c() {
        return this.f55768a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map m55290d() {
        return this.f55769b;
    }

    public /* synthetic */ rr4(byte[] bArr) {
        this.f55768a = new HashMap();
        this.f55769b = new HashMap();
    }
}
