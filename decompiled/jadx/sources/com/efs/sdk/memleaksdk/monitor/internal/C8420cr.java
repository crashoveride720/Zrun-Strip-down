package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C15526s;
import p508o6.C16666h;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cr */
/* JADX INFO: loaded from: classes3.dex */
public final class C8420cr {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8368au f41047a;

    public C8420cr(InterfaceC8368au interfaceC8368au) {
        interfaceC8368au.getClass();
        this.f41047a = interfaceC8368au;
    }

    /* JADX INFO: renamed from: a */
    public final int m44526a(long j10) {
        C8370aw c8370aw;
        AbstractC8369av abstractC8369avMo44248a = this.f41047a.mo44248a(j10);
        Long lValueOf = null;
        if (abstractC8369avMo44248a instanceof AbstractC8369av.c) {
            AbstractC8369av.c cVar = (AbstractC8369av.c) abstractC8369avMo44248a;
            if (!C15526s.m79938b(cVar.m44286h(), "java.lang.String")) {
                return cVar.m44287i().m44265g();
            }
            C8367at c8367atM44282b = cVar.m44282b("java.lang.String", "value");
            if (c8367atM44282b != null && (c8370aw = c8367atM44282b.f40591c) != null) {
                lValueOf = c8370aw.m44304d();
            }
            return cVar.m44287i().m44265g() + (lValueOf != null ? m44526a(lValueOf.longValue()) : 0);
        }
        if (!(abstractC8369avMo44248a instanceof AbstractC8369av.d)) {
            if (abstractC8369avMo44248a instanceof AbstractC8369av.e) {
                return ((AbstractC8369av.e) abstractC8369avMo44248a).m44298f();
            }
            if (abstractC8369avMo44248a instanceof AbstractC8369av.b) {
                return abstractC8369avMo44248a.mo44257c();
            }
            C16666h.m83504a();
            return 0;
        }
        AbstractC8369av.d dVar = (AbstractC8369av.d) abstractC8369avMo44248a;
        if (!C8418cp.m44518a(dVar)) {
            return dVar.m44296g();
        }
        long[] jArr = dVar.mo44256b().f40671a;
        int length = jArr.length * this.f41047a.mo44246a();
        for (long j11 : jArr) {
            if (j11 != 0) {
                lValueOf = Long.valueOf(j11);
                break;
            }
        }
        if (lValueOf == null) {
            return length;
        }
        int iM44526a = m44526a(lValueOf.longValue());
        int i10 = 0;
        for (long j12 : jArr) {
            if (j12 != 0) {
                i10++;
            }
        }
        return length + (iM44526a * i10);
    }
}
