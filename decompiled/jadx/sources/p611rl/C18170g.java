package p611rl;

import p009a8.C0150d;
import p009a8.C0151e;
import p009a8.C0154h;
import p009a8.C0159m;
import p009a8.C0162p;
import p009a8.InterfaceC0152f;
import p009a8.InterfaceC0155i;
import p009a8.InterfaceC0163q;

/* JADX INFO: renamed from: rl.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C18170g {

    /* JADX INFO: renamed from: a */
    public static final C18170g f93269a = new C18170g();

    /* JADX INFO: renamed from: a */
    public static void m88484a(InterfaceC18164a interfaceC18164a, C0162p c0162p) {
        c0162p.getClass();
        interfaceC18164a.onStatistics(c0162p);
    }

    /* JADX INFO: renamed from: b */
    public static void m88485b(InterfaceC18164a interfaceC18164a, C0151e c0151e) {
        C0159m c0159mM747l = c0151e.m747l();
        if (C0159m.m782c(c0159mM747l)) {
            interfaceC18164a.onFinish(c0151e.getSessionId(), c0159mM747l != null ? c0159mM747l.m783a() : C0159m.f649b, c0151e.m746k());
        } else if (C0159m.m781b(c0159mM747l)) {
            interfaceC18164a.onCancel(c0151e.getSessionId(), c0159mM747l != null ? c0159mM747l.m783a() : C0159m.f650c, c0151e.m746k());
        } else {
            InterfaceC18164a.m88479a(interfaceC18164a, c0151e.getSessionId(), c0159mM747l != null ? Integer.valueOf(c0159mM747l.m783a()) : null, c0151e.m746k(), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m88486c(InterfaceC18164a interfaceC18164a, C0154h c0154h) {
        c0154h.getClass();
        interfaceC18164a.onLog(c0154h);
    }

    /* JADX INFO: renamed from: d */
    public final C18172i m88487d(C18166c c18166c, InterfaceC18164a interfaceC18164a) {
        c18166c.getClass();
        interfaceC18164a.getClass();
        return m88488e(c18166c.m88482c(), interfaceC18164a);
    }

    /* JADX INFO: renamed from: e */
    public final C18172i m88488e(String[] strArr, final InterfaceC18164a interfaceC18164a) {
        strArr.getClass();
        interfaceC18164a.getClass();
        return new C18172i(C0150d.m753b(strArr, new InterfaceC0152f() { // from class: rl.d
            @Override // p009a8.InterfaceC0152f
            /* JADX INFO: renamed from: a */
            public final void mo759a(C0151e c0151e) {
                C18170g.m88485b(interfaceC18164a, c0151e);
            }
        }, new InterfaceC0155i() { // from class: rl.e
            @Override // p009a8.InterfaceC0155i
            /* JADX INFO: renamed from: a */
            public final void mo764a(C0154h c0154h) {
                C18170g.m88486c(interfaceC18164a, c0154h);
            }
        }, new InterfaceC0163q() { // from class: rl.f
            @Override // p009a8.InterfaceC0163q
            /* JADX INFO: renamed from: a */
            public final void mo786a(C0162p c0162p) {
                C18170g.m88484a(interfaceC18164a, c0162p);
            }
        }).getSessionId(), null, 2, null);
    }
}
