package com.baidu.p055ar;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.cf */
/* JADX INFO: loaded from: classes.dex */
final class C3027cf {

    /* JADX INFO: renamed from: mi */
    private static final List<C3027cf> f14489mi = new ArrayList();

    /* JADX INFO: renamed from: mj */
    Object f14490mj;

    /* JADX INFO: renamed from: mk */
    C3031cj f14491mk;

    /* JADX INFO: renamed from: ml */
    C3027cf f14492ml;

    /* JADX INFO: renamed from: b */
    public static void m13328b(C3027cf c3027cf) {
        c3027cf.f14490mj = null;
        c3027cf.f14491mk = null;
        c3027cf.f14492ml = null;
        List<C3027cf> list = f14489mi;
        synchronized (list) {
            try {
                if (list.size() < 20) {
                    list.add(c3027cf);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
