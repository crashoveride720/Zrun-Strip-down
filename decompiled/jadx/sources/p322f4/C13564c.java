package p322f4;

import android.util.Pair;
import p005a4.C0135l;
import p472m3.C15880k0;
import p472m3.InterfaceC15878j0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: f4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13564c implements InterfaceC13568g {

    /* JADX INFO: renamed from: a */
    public final long[] f75998a;

    /* JADX INFO: renamed from: b */
    public final long[] f75999b;

    /* JADX INFO: renamed from: c */
    public final long f76000c;

    public C13564c(long[] jArr, long[] jArr2, long j10) {
        this.f75998a = jArr;
        this.f75999b = jArr2;
        this.f76000c = j10 == -9223372036854775807L ? C18643w0.m90371K0(jArr2[jArr2.length - 1]) : j10;
    }

    /* JADX INFO: renamed from: a */
    public static C13564c m72632a(long j10, C0135l c0135l, long j11) {
        int length = c0135l.f545e.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (c0135l.f543c + c0135l.f545e[i12]);
            j12 += (long) (c0135l.f544d + c0135l.f546f[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new C13564c(jArr, jArr2, j11);
    }

    /* JADX INFO: renamed from: g */
    public static Pair<Long, Long> m72633g(long j10, long[] jArr, long[] jArr2) {
        int iM90420g = C18643w0.m90420g(jArr, j10, true, true);
        long j11 = jArr[iM90420g];
        long j12 = jArr2[iM90420g];
        int i10 = iM90420g + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        Pair<Long, Long> pairM72633g = m72633g(C18643w0.m90425h1(C18643w0.m90438o(j10, 0L, this.f76000c)), this.f75999b, this.f75998a);
        return new InterfaceC15878j0.a(new C15880k0(C18643w0.m90371K0(((Long) pairM72633g.first).longValue()), ((Long) pairM72633g.second).longValue()));
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: c */
    public long mo72622c() {
        return -1L;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return true;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: e */
    public long mo72623e(long j10) {
        return C18643w0.m90371K0(((Long) m72633g(j10, this.f75998a, this.f75999b).second).longValue());
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f76000c;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: h */
    public long mo72624h() {
        return 0L;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: m */
    public int mo72626m() {
        return -2147483647;
    }
}
