package p472m3;

import java.util.Arrays;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.g */
/* JADX INFO: loaded from: classes.dex */
public final class C15871g implements InterfaceC15878j0 {

    /* JADX INFO: renamed from: a */
    public final int f84241a;

    /* JADX INFO: renamed from: b */
    public final int[] f84242b;

    /* JADX INFO: renamed from: c */
    public final long[] f84243c;

    /* JADX INFO: renamed from: d */
    public final long[] f84244d;

    /* JADX INFO: renamed from: e */
    public final long[] f84245e;

    /* JADX INFO: renamed from: f */
    public final long f84246f;

    public C15871g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f84242b = iArr;
        this.f84243c = jArr;
        this.f84244d = jArr2;
        this.f84245e = jArr3;
        int length = iArr.length;
        this.f84241a = length;
        if (length > 0) {
            this.f84246f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f84246f = 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m81199a(long j10) {
        return C18643w0.m90420g(this.f84245e, j10, true, true);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        int iM81199a = m81199a(j10);
        C15880k0 c15880k0 = new C15880k0(this.f84245e[iM81199a], this.f84243c[iM81199a]);
        if (c15880k0.f84268a >= j10 || iM81199a == this.f84241a - 1) {
            return new InterfaceC15878j0.a(c15880k0);
        }
        int i10 = iM81199a + 1;
        return new InterfaceC15878j0.a(c15880k0, new C15880k0(this.f84245e[i10], this.f84243c[i10]));
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return true;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f84246f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f84241a + ", sizes=" + Arrays.toString(this.f84242b) + ", offsets=" + Arrays.toString(this.f84243c) + ", timeUs=" + Arrays.toString(this.f84245e) + ", durationsUs=" + Arrays.toString(this.f84244d) + ")";
    }
}
