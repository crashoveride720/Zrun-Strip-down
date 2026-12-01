package to;

import p765yn.AbstractC20787i0;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: to.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C18909e extends AbstractC20787i0 {

    /* JADX INFO: renamed from: a */
    public final int f96125a;

    /* JADX INFO: renamed from: b */
    public final int f96126b;

    /* JADX INFO: renamed from: c */
    public boolean f96127c;

    /* JADX INFO: renamed from: d */
    public int f96128d;

    public C18909e(int i10, int i11, int i12) {
        this.f96125a = i12;
        this.f96126b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f96127c = z10;
        this.f96128d = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f96127c;
    }

    @Override // p765yn.AbstractC20787i0
    public int nextInt() {
        int i10 = this.f96128d;
        if (i10 != this.f96126b) {
            this.f96128d = this.f96125a + i10;
            return i10;
        }
        if (this.f96127c) {
            this.f96127c = false;
            return i10;
        }
        C18109a0.m88300a();
        return 0;
    }
}
