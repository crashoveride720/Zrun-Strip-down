package p572q7;

import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.C15260p;
import p432k7.InterfaceC15247c;
import p554p7.C17401b;
import p554p7.C17413n;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.m */
/* JADX INFO: loaded from: classes.dex */
public class C17628m implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90111a;

    /* JADX INFO: renamed from: b */
    public final C17401b f90112b;

    /* JADX INFO: renamed from: c */
    public final C17401b f90113c;

    /* JADX INFO: renamed from: d */
    public final C17413n f90114d;

    /* JADX INFO: renamed from: e */
    public final boolean f90115e;

    public C17628m(String str, C17401b c17401b, C17401b c17401b2, C17413n c17413n, boolean z10) {
        this.f90111a = str;
        this.f90112b = c17401b;
        this.f90113c = c17401b2;
        this.f90114d = c17413n;
        this.f90115e = z10;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15260p(c2546i0, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public C17401b m86091b() {
        return this.f90112b;
    }

    /* JADX INFO: renamed from: c */
    public String m86092c() {
        return this.f90111a;
    }

    /* JADX INFO: renamed from: d */
    public C17401b m86093d() {
        return this.f90113c;
    }

    /* JADX INFO: renamed from: e */
    public C17413n m86094e() {
        return this.f90114d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m86095f() {
        return this.f90115e;
    }
}
