package p572q7;

import android.graphics.PointF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.C15259o;
import p432k7.InterfaceC15247c;
import p554p7.C17401b;
import p554p7.InterfaceC17414o;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.l */
/* JADX INFO: loaded from: classes.dex */
public class C17627l implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90106a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17414o<PointF, PointF> f90107b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17414o<PointF, PointF> f90108c;

    /* JADX INFO: renamed from: d */
    public final C17401b f90109d;

    /* JADX INFO: renamed from: e */
    public final boolean f90110e;

    public C17627l(String str, InterfaceC17414o<PointF, PointF> interfaceC17414o, InterfaceC17414o<PointF, PointF> interfaceC17414o2, C17401b c17401b, boolean z10) {
        this.f90106a = str;
        this.f90107b = interfaceC17414o;
        this.f90108c = interfaceC17414o2;
        this.f90109d = c17401b;
        this.f90110e = z10;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15259o(c2546i0, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public C17401b m86086b() {
        return this.f90109d;
    }

    /* JADX INFO: renamed from: c */
    public String m86087c() {
        return this.f90106a;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC17414o<PointF, PointF> m86088d() {
        return this.f90107b;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC17414o<PointF, PointF> m86089e() {
        return this.f90108c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m86090f() {
        return this.f90110e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f90107b + ", size=" + this.f90108c + '}';
    }
}
