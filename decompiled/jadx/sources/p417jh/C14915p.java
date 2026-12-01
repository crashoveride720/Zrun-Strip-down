package p417jh;

import p580qg.C17673h;

/* JADX INFO: renamed from: jh.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C14915p extends AbstractC14916q {

    /* JADX INFO: renamed from: b */
    public final int f81102b;

    /* JADX INFO: renamed from: c */
    public final int f81103c;

    public C14915p(int i10, int i11, int i12) throws C17673h {
        super(i10);
        if (i11 < 0 || i11 > 10 || i12 < 0 || i12 > 10) {
            throw C17673h.m86239a();
        }
        this.f81102b = i11;
        this.f81103c = i12;
    }

    /* JADX INFO: renamed from: b */
    public int m77350b() {
        return this.f81102b;
    }

    /* JADX INFO: renamed from: c */
    public int m77351c() {
        return this.f81103c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m77352d() {
        return this.f81102b == 10;
    }

    /* JADX INFO: renamed from: e */
    public boolean m77353e() {
        return this.f81103c == 10;
    }
}
