package com.google.android.gms.internal.ads;

import java.io.IOException;
import p614rp.C18227h;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public class i65 {
    @Deprecated
    public i65() {
    }

    /* JADX INFO: renamed from: e */
    public String mo50185e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: g */
    public final k65 m50623g() {
        if (this instanceof k65) {
            return (k65) this;
        }
        C18248r0.m88772a("Not a JSON Object: ".concat(toString()));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final h65 m50624h() {
        if (this instanceof h65) {
            return (h65) this;
        }
        C18248r0.m88772a("Not a JSON Array: ".concat(toString()));
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final m65 m50625i() {
        if (this instanceof m65) {
            return (m65) this;
        }
        C18248r0.m88772a("Not a JSON Primitive: ".concat(toString()));
        return null;
    }

    public final String toString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            h75 h75Var = new h75(b75.m46862a(sb2));
            h75Var.m50200c(n65.LENIENT);
            c75.f45176a.m47671a(h75Var, this);
            return sb2.toString();
        } catch (IOException e10) {
            C18227h.m88594a(e10);
            return null;
        }
    }
}
