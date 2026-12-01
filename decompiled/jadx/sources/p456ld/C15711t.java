package p456ld;

import com.google.android.gms.internal.ads.u92;
import java.util.Arrays;

/* JADX INFO: renamed from: ld.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C15711t {

    /* JADX INFO: renamed from: a */
    public int f83871a;

    /* JADX INFO: renamed from: b */
    public long[] f83872b;

    public C15711t(int i10) {
        this.f83872b = new long[i10];
    }

    /* JADX INFO: renamed from: a */
    public void m80719a(long j10) {
        int i10 = this.f83871a;
        long[] jArr = this.f83872b;
        if (i10 == jArr.length) {
            this.f83872b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f83872b;
        int i11 = this.f83871a;
        this.f83871a = i11 + 1;
        jArr2[i11] = j10;
    }

    /* JADX INFO: renamed from: b */
    public long m80720b(int i10) {
        if (i10 >= 0 && i10 < this.f83871a) {
            return this.f83872b[i10];
        }
        u92.m56442a(46, "Invalid index ", i10, ", size is ", this.f83871a);
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public int m80721c() {
        return this.f83871a;
    }

    /* JADX INFO: renamed from: d */
    public long[] m80722d() {
        return Arrays.copyOf(this.f83872b, this.f83871a);
    }

    public C15711t() {
        this(32);
    }
}
