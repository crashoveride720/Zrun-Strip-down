package p754yb;

import java.util.Arrays;
import p456ld.C15703m0;

/* JADX INFO: renamed from: yb.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C20584c implements InterfaceC20604w {

    /* JADX INFO: renamed from: a */
    public final int f101303a;

    /* JADX INFO: renamed from: b */
    public final int[] f101304b;

    /* JADX INFO: renamed from: c */
    public final long[] f101305c;

    /* JADX INFO: renamed from: d */
    public final long[] f101306d;

    /* JADX INFO: renamed from: e */
    public final long[] f101307e;

    /* JADX INFO: renamed from: f */
    public final long f101308f;

    public C20584c(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f101304b = iArr;
        this.f101305c = jArr;
        this.f101306d = jArr2;
        this.f101307e = jArr3;
        int length = iArr.length;
        this.f101303a = length;
        if (length > 0) {
            this.f101308f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f101308f = 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m97084a(long j10) {
        return C15703m0.m80632i(this.f101307e, j10, true, true);
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        int iM97084a = m97084a(j10);
        C20605x c20605x = new C20605x(this.f101307e[iM97084a], this.f101305c[iM97084a]);
        if (c20605x.f101375a >= j10 || iM97084a == this.f101303a - 1) {
            return new InterfaceC20604w.a(c20605x);
        }
        int i10 = iM97084a + 1;
        return new InterfaceC20604w.a(c20605x, new C20605x(this.f101307e[i10], this.f101305c[i10]));
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return true;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f101308f;
    }

    public String toString() {
        int i10 = this.f101303a;
        String string = Arrays.toString(this.f101304b);
        String string2 = Arrays.toString(this.f101305c);
        String string3 = Arrays.toString(this.f101307e);
        String string4 = Arrays.toString(this.f101306d);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 71 + String.valueOf(string2).length() + String.valueOf(string3).length() + String.valueOf(string4).length());
        sb2.append("ChunkIndex(length=");
        sb2.append(i10);
        sb2.append(", sizes=");
        sb2.append(string);
        sb2.append(", offsets=");
        sb2.append(string2);
        sb2.append(", timeUs=");
        sb2.append(string3);
        sb2.append(", durationsUs=");
        sb2.append(string4);
        sb2.append(")");
        return sb2.toString();
    }
}
