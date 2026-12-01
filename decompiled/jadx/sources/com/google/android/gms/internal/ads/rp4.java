package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class rp4 {

    /* JADX INFO: renamed from: a */
    public final Map f55742a;

    /* JADX INFO: renamed from: b */
    public final Map f55743b;

    public /* synthetic */ rp4(Map map, Map map2, byte[] bArr) {
        this.f55742a = map;
        this.f55743b = map2;
    }

    /* JADX INFO: renamed from: a */
    public static qp4 m55220a() {
        return new qp4(null);
    }

    /* JADX INFO: renamed from: b */
    public final Enum m55221b(Object obj) throws GeneralSecurityException {
        Enum r10 = (Enum) this.f55743b.get(obj);
        if (r10 != null) {
            return r10;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: c */
    public final Object m55222c(Enum r10) throws GeneralSecurityException {
        Object obj = this.f55742a.get(r10);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(r10.toString()));
    }
}
