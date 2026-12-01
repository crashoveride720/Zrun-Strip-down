package p001a0;

import com.baidu.p057b.C3582i;
import p425k0.C15163u;

/* JADX INFO: renamed from: a0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0016e extends C0041p0.a {

    /* JADX INFO: renamed from: a */
    public final C15163u<C0041p0.b> f23a;

    /* JADX INFO: renamed from: b */
    public final C15163u<C0041p0.b> f24b;

    /* JADX INFO: renamed from: c */
    public final int f25c;

    /* JADX INFO: renamed from: d */
    public final int f26d;

    public C0016e(C15163u<C0041p0.b> c15163u, C15163u<C0041p0.b> c15163u2, int i10, int i11) {
        if (c15163u == null) {
            C3582i.m15514a("Null edge");
            throw null;
        }
        this.f23a = c15163u;
        if (c15163u2 == null) {
            C3582i.m15514a("Null postviewEdge");
            throw null;
        }
        this.f24b = c15163u2;
        this.f25c = i10;
        this.f26d = i11;
    }

    @Override // p001a0.C0041p0.a
    /* JADX INFO: renamed from: a */
    public C15163u<C0041p0.b> mo43a() {
        return this.f23a;
    }

    @Override // p001a0.C0041p0.a
    /* JADX INFO: renamed from: b */
    public int mo44b() {
        return this.f25c;
    }

    @Override // p001a0.C0041p0.a
    /* JADX INFO: renamed from: c */
    public int mo45c() {
        return this.f26d;
    }

    @Override // p001a0.C0041p0.a
    /* JADX INFO: renamed from: d */
    public C15163u<C0041p0.b> mo46d() {
        return this.f24b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0041p0.a) {
            C0041p0.a aVar = (C0041p0.a) obj;
            if (this.f23a.equals(aVar.mo43a()) && this.f24b.equals(aVar.mo46d()) && this.f25c == aVar.mo44b() && this.f26d == aVar.mo45c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f23a.hashCode() ^ 1000003) * 1000003) ^ this.f24b.hashCode()) * 1000003) ^ this.f25c) * 1000003) ^ this.f26d;
    }

    public String toString() {
        return "In{edge=" + this.f23a + ", postviewEdge=" + this.f24b + ", inputFormat=" + this.f25c + ", outputFormat=" + this.f26d + "}";
    }
}
