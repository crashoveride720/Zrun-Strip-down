package p022b0;

import android.util.Range;
import android.util.Size;
import p742y.C20286d0;

/* JADX INFO: renamed from: b0.s2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1418s2 {

    /* JADX INFO: renamed from: a */
    public static final Range<Integer> f6537a = new Range<>(0, 0);

    /* JADX INFO: renamed from: b0.s2$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC1418s2 mo7361a();

        /* JADX INFO: renamed from: b */
        public abstract a mo7362b(C20286d0 c20286d0);

        /* JADX INFO: renamed from: c */
        public abstract a mo7363c(Range<Integer> range);

        /* JADX INFO: renamed from: d */
        public abstract a mo7364d(InterfaceC1420t0 interfaceC1420t0);

        /* JADX INFO: renamed from: e */
        public abstract a mo7365e(Size size);

        /* JADX INFO: renamed from: f */
        public abstract a mo7366f(boolean z10);
    }

    /* JADX INFO: renamed from: a */
    public static a m7576a(Size size) {
        return new C1379j.b().mo7365e(size).mo7363c(f6537a).mo7362b(C20286d0.f100103d).mo7366f(false);
    }

    /* JADX INFO: renamed from: b */
    public abstract C20286d0 mo7355b();

    /* JADX INFO: renamed from: c */
    public abstract Range<Integer> mo7356c();

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC1420t0 mo7357d();

    /* JADX INFO: renamed from: e */
    public abstract Size mo7358e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo7359f();

    /* JADX INFO: renamed from: g */
    public abstract a mo7360g();
}
