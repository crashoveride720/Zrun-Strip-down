package p508o6;

import p045c7.C2144i;
import p045c7.C2145j;
import p045c7.EnumC2141f;
import p045c7.InterfaceC2136a;
import p348g7.C13882f0;
import p348g7.C13894q;
import to.C18912h;

/* JADX INFO: renamed from: o6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C16668i {

    /* JADX INFO: renamed from: a */
    public static final C16668i f86606a = new C16668i();

    /* JADX INFO: renamed from: o6.i$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f86607a;

        static {
            int[] iArr = new int[EnumC2141f.values().length];
            try {
                iArr[EnumC2141f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2141f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f86607a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m83506a(int i10, int i11, int i12, int i13, EnumC2141f enumC2141f) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(i10 / i12);
        int iHighestOneBit2 = Integer.highestOneBit(i11 / i13);
        int i14 = a.f86607a[enumC2141f.ordinal()];
        if (i14 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i14 != 2) {
                C16666h.m83504a();
                return 0;
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return C18912h.m91892d(iMin, 1);
    }

    /* JADX INFO: renamed from: b */
    public static final long m83507b(int i10, int i11, C2144i c2144i, EnumC2141f enumC2141f, C2144i c2144i2) {
        if (!C2145j.m9135b(c2144i)) {
            C16668i c16668i = f86606a;
            int iM83510e = c16668i.m83510e(c2144i.m9133d(), enumC2141f);
            i11 = c16668i.m83510e(c2144i.m9132c(), enumC2141f);
            i10 = iM83510e;
        }
        if ((c2144i2.m9133d() instanceof InterfaceC2136a.a) && !C13882f0.m73643l(i10)) {
            i10 = C18912h.m91896h(i10, ((InterfaceC2136a.a) c2144i2.m9133d()).m9123f());
        }
        if ((c2144i2.m9132c() instanceof InterfaceC2136a.a) && !C13882f0.m73643l(i11)) {
            i11 = C18912h.m91896h(i11, ((InterfaceC2136a.a) c2144i2.m9132c()).m9123f());
        }
        return C13894q.m73675a(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static final double m83508c(double d10, double d11, double d12, double d13, EnumC2141f enumC2141f) {
        double d14 = d12 / d10;
        double d15 = d13 / d11;
        int i10 = a.f86607a[enumC2141f.ordinal()];
        if (i10 == 1) {
            return Math.max(d14, d15);
        }
        if (i10 == 2) {
            return Math.min(d14, d15);
        }
        C16666h.m83504a();
        return 0.0d;
    }

    /* JADX INFO: renamed from: d */
    public static final double m83509d(int i10, int i11, int i12, int i13, EnumC2141f enumC2141f) {
        double d10 = ((double) i12) / ((double) i10);
        double d11 = ((double) i13) / ((double) i11);
        int i14 = a.f86607a[enumC2141f.ordinal()];
        if (i14 == 1) {
            return Math.max(d10, d11);
        }
        if (i14 == 2) {
            return Math.min(d10, d11);
        }
        C16666h.m83504a();
        return 0.0d;
    }

    /* JADX INFO: renamed from: e */
    public final int m83510e(InterfaceC2136a interfaceC2136a, EnumC2141f enumC2141f) {
        if (interfaceC2136a instanceof InterfaceC2136a.a) {
            return ((InterfaceC2136a.a) interfaceC2136a).m9123f();
        }
        int i10 = a.f86607a[enumC2141f.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return Integer.MAX_VALUE;
        }
        C16666h.m83504a();
        return 0;
    }
}
