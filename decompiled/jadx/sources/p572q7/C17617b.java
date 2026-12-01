package p572q7;

import android.graphics.PointF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.C15250f;
import p432k7.InterfaceC15247c;
import p554p7.C17405f;
import p554p7.InterfaceC17414o;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.b */
/* JADX INFO: loaded from: classes.dex */
public class C17617b implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90021a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17414o<PointF, PointF> f90022b;

    /* JADX INFO: renamed from: c */
    public final C17405f f90023c;

    /* JADX INFO: renamed from: d */
    public final boolean f90024d;

    /* JADX INFO: renamed from: e */
    public final boolean f90025e;

    public C17617b(String str, InterfaceC17414o<PointF, PointF> interfaceC17414o, C17405f c17405f, boolean z10, boolean z11) {
        this.f90021a = str;
        this.f90022b = interfaceC17414o;
        this.f90023c = c17405f;
        this.f90024d = z10;
        this.f90025e = z11;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15250f(c2546i0, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public String m86027b() {
        return this.f90021a;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC17414o<PointF, PointF> m86028c() {
        return this.f90022b;
    }

    /* JADX INFO: renamed from: d */
    public C17405f m86029d() {
        return this.f90023c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m86030e() {
        return this.f90025e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m86031f() {
        return this.f90024d;
    }
}
