package p572q7;

import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.C15262r;
import p432k7.InterfaceC15247c;
import p554p7.C17407h;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.r */
/* JADX INFO: loaded from: classes.dex */
public class C17633r implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90130a;

    /* JADX INFO: renamed from: b */
    public final int f90131b;

    /* JADX INFO: renamed from: c */
    public final C17407h f90132c;

    /* JADX INFO: renamed from: d */
    public final boolean f90133d;

    public C17633r(String str, int i10, C17407h c17407h, boolean z10) {
        this.f90130a = str;
        this.f90131b = i10;
        this.f90132c = c17407h;
        this.f90133d = z10;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15262r(c2546i0, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public String m86112b() {
        return this.f90130a;
    }

    /* JADX INFO: renamed from: c */
    public C17407h m86113c() {
        return this.f90132c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m86114d() {
        return this.f90133d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f90130a + ", index=" + this.f90131b + '}';
    }
}
