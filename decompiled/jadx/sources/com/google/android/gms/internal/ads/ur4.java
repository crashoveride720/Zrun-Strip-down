package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ur4 {

    /* JADX INFO: renamed from: a */
    public final Map f58057a;

    /* JADX INFO: renamed from: b */
    public final Map f58058b;

    public /* synthetic */ ur4(rr4 rr4Var, byte[] bArr) {
        this.f58057a = new HashMap(rr4Var.m55289c());
        this.f58058b = new HashMap(rr4Var.m55290d());
    }

    /* JADX INFO: renamed from: a */
    public final Object m56677a(gh4 gh4Var, Class cls) throws GeneralSecurityException {
        return m56682f(gh4Var, cls);
    }

    /* JADX INFO: renamed from: b */
    public final Object m56678b(th4 th4Var, Class cls) throws GeneralSecurityException {
        Map map = this.f58058b;
        if (!map.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.toString()));
        }
        final wr4 wr4Var = (wr4) map.get(cls);
        return wr4Var.mo45903a(th4Var, new vr4() { // from class: com.google.android.gms.internal.ads.tr4
            @Override // com.google.android.gms.internal.ads.vr4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo55722a(ph4 ph4Var) {
                return this.f57347a.m56681e(wr4Var, ph4Var);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map m56679c() {
        return this.f58057a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map m56680d() {
        return this.f58058b;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object m56681e(wr4 wr4Var, ph4 ph4Var) {
        return m56682f(ph4Var.m54271a(), wr4Var.mo45905p());
    }

    /* JADX INFO: renamed from: f */
    public final Object m56682f(gh4 gh4Var, Class cls) throws GeneralSecurityException {
        sr4 sr4Var = new sr4(gh4Var.getClass(), cls, null);
        Map map = this.f58057a;
        if (map.containsKey(sr4Var)) {
            return ((qr4) map.get(sr4Var)).mo53614a(gh4Var);
        }
        String string = sr4Var.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 102);
        sb2.append("No PrimitiveConstructor for ");
        sb2.append(string);
        sb2.append(" available, see https://developers.google.com/tink/faq/registration_errors");
        throw new GeneralSecurityException(sb2.toString());
    }
}
