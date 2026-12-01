package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import no.InterfaceC16567l;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20795m0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cg */
/* JADX INFO: loaded from: classes3.dex */
public final class C8409cg {

    /* JADX INFO: renamed from: a */
    final C8430da f40912a;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cg$a */
    public static final class a implements C8430da.a {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f40914b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC16567l f40915c;

        public a(Map map, InterfaceC16567l interfaceC16567l) {
            this.f40914b = map;
            this.f40915c = interfaceC16567l;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C8430da.a
        /* JADX INFO: renamed from: a */
        public void mo44457a(long j10, long j11) {
            int iIntValue;
            C20232n c20232n = (C20232n) this.f40914b.get(Long.valueOf(j10));
            if (c20232n != null) {
                int iIntValue2 = ((Number) c20232n.m95606a()).intValue();
                int iIntValue3 = ((Number) c20232n.m95607b()).intValue();
                iIntValue = ((Number) this.f40915c.invoke(Long.valueOf(j10))).intValue();
                this.f40914b.put(Long.valueOf(j10), C20238t.m95628a(Integer.valueOf(iIntValue2 + iIntValue), Integer.valueOf(iIntValue3 + 1)));
            } else {
                iIntValue = -1;
            }
            if (j11 != 0) {
                List listM97730q = C20803r.m97730q(Long.valueOf(j10));
                while (j11 != 0) {
                    if (this.f40914b.containsKey(Long.valueOf(j11))) {
                        Iterator it = listM97730q.iterator();
                        while (it.hasNext()) {
                            C8409cg.this.f40912a.m44583a(((Number) it.next()).longValue(), j11);
                        }
                        if (iIntValue == -1) {
                            iIntValue = ((Number) this.f40915c.invoke(Long.valueOf(j10))).intValue();
                        }
                        C20232n c20232n2 = (C20232n) C20795m0.m97643i(this.f40914b, Long.valueOf(j11));
                        this.f40914b.put(Long.valueOf(j11), C20238t.m95628a(Integer.valueOf(((Number) c20232n2.m95606a()).intValue() + iIntValue), Integer.valueOf(((Number) c20232n2.m95607b()).intValue() + 1)));
                        listM97730q.clear();
                    } else {
                        listM97730q.add(Long.valueOf(j11));
                    }
                    j11 = C8409cg.this.f40912a.m44587b(j11);
                }
                Iterator it2 = listM97730q.iterator();
                while (it2.hasNext()) {
                    C8409cg.this.f40912a.m44583a(((Number) it2.next()).longValue(), 0L);
                }
            }
        }
    }

    public C8409cg(int i10) {
        this.f40912a = new C8430da(i10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44456a(long j10, long j11) {
        int iM44582a = this.f40912a.m44582a(j10);
        boolean z10 = iM44582a != -1;
        if (z10) {
            long j12 = 0;
            if (j11 != 0) {
                long j13 = this.f40912a.f41091b[iM44582a];
                if (j13 != 0) {
                    C8433dd c8433dd = new C8433dd(0, 1);
                    long j14 = j13;
                    while (true) {
                        long j15 = j12;
                        if (j14 != j12) {
                            c8433dd.m44608a(j14);
                            int iM44582a2 = this.f40912a.m44582a(j14);
                            if (iM44582a2 == -1) {
                                throw new IllegalStateException("Did not find dominator for " + j14 + " when going through the dominator chain for " + j13 + ": " + c8433dd);
                            }
                            j14 = this.f40912a.f41091b[iM44582a2];
                            j12 = j15;
                        } else {
                            long j16 = j11;
                            while (j16 != j15 && !c8433dd.m44609b(j16)) {
                                int iM44582a3 = this.f40912a.m44582a(j16);
                                if (iM44582a3 == -1) {
                                    throw new IllegalStateException("Did not find dominator for " + j16 + " when going through the dominator chain for " + j11);
                                }
                                j16 = this.f40912a.f41091b[iM44582a3];
                            }
                            this.f40912a.m44583a(j10, j16);
                        }
                    }
                }
                return z10;
            }
        }
        this.f40912a.m44583a(j10, j11);
        return z10;
    }

    public C8409cg() {
        this(0, 1);
    }

    public /* synthetic */ C8409cg(int i10, int i11) {
        this((i11 & 1) != 0 ? 4 : i10);
    }

    /* JADX INFO: renamed from: a */
    public final Map<Long, C20232n<Integer, Integer>> m44455a(Set<Long> set, InterfaceC16567l<? super Long, Integer> interfaceC16567l) {
        set.getClass();
        interfaceC16567l.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Long.valueOf(((Number) it.next()).longValue()), C20238t.m95628a(0, 0));
        }
        this.f40912a.m44585a(new a(linkedHashMap, interfaceC16567l));
        this.f40912a.m44589c();
        return linkedHashMap;
    }
}
