package p469m0;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;
import p038c0.C2083q;
import p425k0.C15150n0;

/* JADX INFO: renamed from: m0.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15844f {
    /* JADX INFO: renamed from: h */
    public static AbstractC15844f m81041h(int i10, int i11, Rect rect, Size size, int i12, boolean z10) {
        return m81042i(i10, i11, rect, size, i12, z10, false);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC15844f m81042i(int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        return new C15840b(UUID.randomUUID(), i10, i11, rect, size, i12, z10, z11);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC15844f m81043j(C15150n0 c15150n0) {
        return m81041h(c15150n0.m78236t(), c15150n0.m78232p(), c15150n0.m78230n(), C2083q.m8942f(c15150n0.m78230n(), c15150n0.m78233q()), c15150n0.m78233q(), c15150n0.m78239w());
    }

    /* JADX INFO: renamed from: a */
    public abstract Rect mo80993a();

    /* JADX INFO: renamed from: b */
    public abstract int mo80994b();

    /* JADX INFO: renamed from: c */
    public abstract int mo80995c();

    /* JADX INFO: renamed from: d */
    public abstract Size mo80996d();

    /* JADX INFO: renamed from: e */
    public abstract int mo80997e();

    /* JADX INFO: renamed from: f */
    public abstract UUID mo80998f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo80999g();

    /* JADX INFO: renamed from: k */
    public abstract boolean mo81000k();
}
