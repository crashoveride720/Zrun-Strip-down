package p311el;

import no.InterfaceC16556a;
import p336fl.C13736b;
import p336fl.C13738d;
import p336fl.C13739e;
import p336fl.C13741g;
import p336fl.C13745k;
import p336fl.C13746l;
import p508o6.C16666h;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: el.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13402g {

    /* JADX INFO: renamed from: a */
    public static final C13402g f75299a = new C13402g();

    /* JADX INFO: renamed from: b */
    public static EnumC13403h f75300b = EnumC13403h.CT_HELPER;

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20227i f75301c = C20228j.m95603a(new InterfaceC16556a() { // from class: el.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13402g.m71924d();
        }
    });

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20227i f75302d = C20228j.m95603a(new InterfaceC16556a() { // from class: el.b
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13402g.m71922b();
        }
    });

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i f75303e = C20228j.m95603a(new InterfaceC16556a() { // from class: el.c
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13402g.m71925e();
        }
    });

    /* JADX INFO: renamed from: f */
    public static final InterfaceC20227i f75304f = C20228j.m95603a(new InterfaceC16556a() { // from class: el.d
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13402g.m71926f();
        }
    });

    /* JADX INFO: renamed from: g */
    public static final InterfaceC20227i f75305g = C20228j.m95603a(new InterfaceC16556a() { // from class: el.e
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13402g.m71923c();
        }
    });

    /* JADX INFO: renamed from: h */
    public static final InterfaceC20227i f75306h = C20228j.m95603a(new InterfaceC16556a() { // from class: el.f
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13402g.m71921a();
        }
    });

    /* JADX INFO: renamed from: el.g$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f75307a;

        static {
            int[] iArr = new int[EnumC13403h.values().length];
            try {
                iArr[EnumC13403h.CT_HELPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13403h.SPARK_CHAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f75307a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C13745k m71921a() {
        return new C13745k();
    }

    /* JADX INFO: renamed from: b */
    public static C13741g m71922b() {
        return new C13741g();
    }

    /* JADX INFO: renamed from: c */
    public static C13746l m71923c() {
        return new C13746l();
    }

    /* JADX INFO: renamed from: d */
    public static C13736b m71924d() {
        return new C13736b();
    }

    /* JADX INFO: renamed from: e */
    public static C13739e m71925e() {
        return new C13739e();
    }

    /* JADX INFO: renamed from: f */
    public static C13738d m71926f() {
        return new C13738d();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC13407l m71927h(C13402g c13402g, EnumC13403h enumC13403h, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC13403h = f75300b;
        }
        return c13402g.m71930g(enumC13403h);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ InterfaceC13406k m71928o(C13402g c13402g, EnumC13403h enumC13403h, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC13403h = f75300b;
        }
        return c13402g.m71936n(enumC13403h);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ InterfaceC13408m m71929s(C13402g c13402g, EnumC13403h enumC13403h, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC13403h = f75300b;
        }
        return c13402g.m71939r(enumC13403h);
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC13407l m71930g(EnumC13403h enumC13403h) {
        enumC13403h.getClass();
        int i10 = a.f75307a[enumC13403h.ordinal()];
        if (i10 != 1 && i10 != 2) {
            C16666h.m83504a();
            return null;
        }
        return m71932j();
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC13405j m71931i(EnumC13403h enumC13403h) {
        enumC13403h.getClass();
        int i10 = a.f75307a[enumC13403h.ordinal()];
        if (i10 != 1 && i10 != 2) {
            C16666h.m83504a();
            return null;
        }
        return m71933k();
    }

    /* JADX INFO: renamed from: j */
    public final C13738d m71932j() {
        return (C13738d) f75304f.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final C13736b m71933k() {
        return (C13736b) f75301c.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final C13739e m71934l() {
        return (C13739e) f75303e.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final C13741g m71935m() {
        return (C13741g) f75302d.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC13406k m71936n(EnumC13403h enumC13403h) {
        enumC13403h.getClass();
        int i10 = a.f75307a[enumC13403h.ordinal()];
        if (i10 == 1) {
            return m71934l();
        }
        if (i10 == 2) {
            return m71937p();
        }
        C16666h.m83504a();
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final C13745k m71937p() {
        return (C13745k) f75306h.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final C13746l m71938q() {
        return (C13746l) f75305g.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC13408m m71939r(EnumC13403h enumC13403h) {
        enumC13403h.getClass();
        int i10 = a.f75307a[enumC13403h.ordinal()];
        if (i10 == 1) {
            return m71935m();
        }
        if (i10 == 2) {
            return m71938q();
        }
        C16666h.m83504a();
        return null;
    }
}
