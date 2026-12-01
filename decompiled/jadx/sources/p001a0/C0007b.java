package p001a0;

import android.util.Size;
import com.baidu.p057b.C3582i;
import p425k0.C15163u;
import p742y.InterfaceC20283c1;

/* JADX INFO: renamed from: a0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0007b extends C0052v.c {

    /* JADX INFO: renamed from: d */
    public final Size f4d;

    /* JADX INFO: renamed from: e */
    public final int f5e;

    /* JADX INFO: renamed from: f */
    public final int f6f;

    /* JADX INFO: renamed from: g */
    public final boolean f7g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20283c1 f8h;

    /* JADX INFO: renamed from: i */
    public final Size f9i;

    /* JADX INFO: renamed from: j */
    public final int f10j;

    /* JADX INFO: renamed from: k */
    public final C15163u<C0043q0> f11k;

    /* JADX INFO: renamed from: l */
    public final C15163u<C0061z0.b> f12l;

    public C0007b(Size size, int i10, int i11, boolean z10, InterfaceC20283c1 interfaceC20283c1, Size size2, int i12, C15163u<C0043q0> c15163u, C15163u<C0061z0.b> c15163u2) {
        if (size == null) {
            C3582i.m15514a("Null size");
            throw null;
        }
        this.f4d = size;
        this.f5e = i10;
        this.f6f = i11;
        this.f7g = z10;
        this.f8h = interfaceC20283c1;
        this.f9i = size2;
        this.f10j = i12;
        if (c15163u == null) {
            C3582i.m15514a("Null requestEdge");
            throw null;
        }
        this.f11k = c15163u;
        if (c15163u2 != null) {
            this.f12l = c15163u2;
        } else {
            C3582i.m15514a("Null errorEdge");
            throw null;
        }
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: b */
    public C15163u<C0061z0.b> mo12b() {
        return this.f12l;
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: c */
    public InterfaceC20283c1 mo13c() {
        return this.f8h;
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: d */
    public int mo14d() {
        return this.f5e;
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: e */
    public int mo15e() {
        return this.f6f;
    }

    public boolean equals(Object obj) {
        InterfaceC20283c1 interfaceC20283c1;
        Size size;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0052v.c) {
            C0052v.c cVar = (C0052v.c) obj;
            if (this.f4d.equals(cVar.mo19j()) && this.f5e == cVar.mo14d() && this.f6f == cVar.mo15e() && this.f7g == cVar.mo20l() && ((interfaceC20283c1 = this.f8h) != null ? interfaceC20283c1.equals(cVar.mo13c()) : cVar.mo13c() == null) && ((size = this.f9i) != null ? size.equals(cVar.mo17g()) : cVar.mo17g() == null) && this.f10j == cVar.mo16f() && this.f11k.equals(cVar.mo18i()) && this.f12l.equals(cVar.mo12b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: f */
    public int mo16f() {
        return this.f10j;
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: g */
    public Size mo17g() {
        return this.f9i;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f4d.hashCode() ^ 1000003) * 1000003) ^ this.f5e) * 1000003) ^ this.f6f) * 1000003) ^ (this.f7g ? 1231 : 1237)) * 1000003;
        InterfaceC20283c1 interfaceC20283c1 = this.f8h;
        int iHashCode2 = (iHashCode ^ (interfaceC20283c1 == null ? 0 : interfaceC20283c1.hashCode())) * 1000003;
        Size size = this.f9i;
        return ((((((iHashCode2 ^ (size != null ? size.hashCode() : 0)) * 1000003) ^ this.f10j) * 1000003) ^ this.f11k.hashCode()) * 1000003) ^ this.f12l.hashCode();
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: i */
    public C15163u<C0043q0> mo18i() {
        return this.f11k;
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: j */
    public Size mo19j() {
        return this.f4d;
    }

    @Override // p001a0.C0052v.c
    /* JADX INFO: renamed from: l */
    public boolean mo20l() {
        return this.f7g;
    }

    public String toString() {
        return "In{size=" + this.f4d + ", inputFormat=" + this.f5e + ", outputFormat=" + this.f6f + ", virtualCamera=" + this.f7g + ", imageReaderProxyProvider=" + this.f8h + ", postviewSize=" + this.f9i + ", postviewImageFormat=" + this.f10j + ", requestEdge=" + this.f11k + ", errorEdge=" + this.f12l + "}";
    }
}
