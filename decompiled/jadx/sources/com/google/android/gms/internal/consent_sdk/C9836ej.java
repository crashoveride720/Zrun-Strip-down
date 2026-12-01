package com.google.android.gms.internal.consent_sdk;

import java.util.HashSet;
import p394ig.InterfaceC14620c;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ej */
/* JADX INFO: loaded from: classes4.dex */
public final class C9836ej {

    /* JADX INFO: renamed from: a */
    public final C9857fj f61746a;

    /* JADX INFO: renamed from: b */
    public final C9959l1 f61747b;

    /* JADX INFO: renamed from: c */
    public final C10039p1 f61748c;

    /* JADX INFO: renamed from: d */
    public int f61749d = 0;

    /* JADX INFO: renamed from: e */
    public InterfaceC14620c.c f61750e = InterfaceC14620c.c.UNKNOWN;

    public C9836ej(C9857fj c9857fj, C9959l1 c9959l1, C10039p1 c10039p1) {
        this.f61746a = c9857fj;
        this.f61747b = c9959l1;
        this.f61748c = c10039p1;
    }

    /* JADX INFO: renamed from: a */
    public final C9774c m58993a() throws C9759b5 {
        String str;
        C9959l1 c9959l1 = this.f61747b;
        int i10 = c9959l1.f61908g;
        boolean z10 = i10 == 8;
        C9857fj c9857fj = this.f61746a;
        c9857fj.f61778c.m59305f(z10);
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        switch (i11) {
            case 1:
            case 2:
            case 3:
                this.f61749d = 3;
                break;
            case 4:
                this.f61749d = 2;
                break;
            case 5:
                this.f61749d = 1;
                break;
            case 6:
                throw new C9759b5(1, "Invalid response from server: ".concat(String.valueOf(c9959l1.f61904c)));
            case 7:
                throw new C9759b5(3, "Publisher misconfiguration: ".concat(String.valueOf(c9959l1.f61904c)));
            default:
                throw new C9759b5(1, "Invalid response from server.");
        }
        int i12 = c9959l1.f61909h;
        int i13 = i12 - 1;
        if (i12 == 0) {
            throw null;
        }
        if (i13 == 1) {
            this.f61750e = InterfaceC14620c.c.REQUIRED;
        } else {
            if (i13 != 2) {
                throw new C9759b5(1, "Invalid response from server.");
            }
            this.f61750e = InterfaceC14620c.c.NOT_REQUIRED;
        }
        String str2 = c9959l1.f61902a;
        C10038p0 c10038p0 = str2 == null ? null : new C10038p0(c9959l1.f61903b, str2);
        this.f61748c.m59243k(c9959l1.f61907f);
        c9857fj.f61778c.m59307h(new HashSet(c9959l1.f61905d));
        for (C9939k1 c9939k1 : c9959l1.f61906e) {
            int i14 = c9939k1.f61887b;
            int i15 = i14 - 1;
            if (i14 == 0) {
                throw null;
            }
            if (i15 == 0) {
                str = null;
            } else if (i15 == 1) {
                str = "write";
            } else {
                if (i15 != 2) {
                    throw new RuntimeException(null, null);
                }
                str = "clear";
            }
            if (str != null) {
                c9857fj.f61776a.m59491b(str, c9939k1.f61886a, c9857fj.f61777b);
            }
        }
        return new C9774c(this.f61749d, this.f61750e, c10038p0, null);
    }
}
