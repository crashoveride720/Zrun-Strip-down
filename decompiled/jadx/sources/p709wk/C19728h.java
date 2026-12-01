package p709wk;

import no.InterfaceC16567l;
import p009a8.C0150d;
import p009a8.C0151e;
import p009a8.C0154h;
import p009a8.C0159m;
import p009a8.C0162p;
import p009a8.InterfaceC0152f;
import p009a8.InterfaceC0155i;
import p009a8.InterfaceC0163q;
import p739xn.C20221e0;

/* JADX INFO: renamed from: wk.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C19728h implements InterfaceC19723c {

    /* JADX INFO: renamed from: a */
    public static final C19728h f98430a = new C19728h();

    /* JADX INFO: renamed from: b */
    public static void m94235b(InterfaceC19721a interfaceC19721a, C0154h c0154h) {
        c0154h.getClass();
        interfaceC19721a.onLog(c0154h);
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m94236c(long j10) {
        C0150d.m752a(j10);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static void m94237d(InterfaceC19721a interfaceC19721a, C0162p c0162p) {
        c0162p.getClass();
        interfaceC19721a.onStatistics(c0162p);
    }

    /* JADX INFO: renamed from: e */
    public static void m94238e(InterfaceC19721a interfaceC19721a, C0151e c0151e) {
        C0159m c0159mM747l = c0151e.m747l();
        if (C0159m.m782c(c0159mM747l)) {
            interfaceC19721a.onFinish(c0151e.getSessionId(), c0159mM747l != null ? c0159mM747l.m783a() : C0159m.f649b, c0151e.m746k());
        } else if (C0159m.m781b(c0159mM747l)) {
            interfaceC19721a.onCancel(c0151e.getSessionId(), c0159mM747l != null ? c0159mM747l.m783a() : C0159m.f650c, c0151e.m746k());
        } else {
            InterfaceC19721a.m94231a(interfaceC19721a, c0151e.getSessionId(), c0159mM747l != null ? Integer.valueOf(c0159mM747l.m783a()) : null, c0151e.m746k(), null, 8, null);
        }
    }

    @Override // p709wk.InterfaceC19723c
    /* JADX INFO: renamed from: a */
    public C19729i mo94234a(String[] strArr, final InterfaceC19721a interfaceC19721a) {
        strArr.getClass();
        interfaceC19721a.getClass();
        return new C19729i(C0150d.m753b(strArr, new InterfaceC0152f() { // from class: wk.d
            @Override // p009a8.InterfaceC0152f
            /* JADX INFO: renamed from: a */
            public final void mo759a(C0151e c0151e) {
                C19728h.m94238e(interfaceC19721a, c0151e);
            }
        }, new InterfaceC0155i() { // from class: wk.e
            @Override // p009a8.InterfaceC0155i
            /* JADX INFO: renamed from: a */
            public final void mo764a(C0154h c0154h) {
                C19728h.m94235b(interfaceC19721a, c0154h);
            }
        }, new InterfaceC0163q() { // from class: wk.f
            @Override // p009a8.InterfaceC0163q
            /* JADX INFO: renamed from: a */
            public final void mo786a(C0162p c0162p) {
                C19728h.m94237d(interfaceC19721a, c0162p);
            }
        }).getSessionId(), new InterfaceC16567l() { // from class: wk.g
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19728h.m94236c(((Long) obj).longValue());
            }
        });
    }
}
