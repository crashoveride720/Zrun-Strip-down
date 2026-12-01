package ec;

import android.util.Pair;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import p456ld.C15703m0;
import p754yb.C20605x;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: ec.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C13327c implements InterfaceC13331g {

    /* JADX INFO: renamed from: a */
    public final long[] f75104a;

    /* JADX INFO: renamed from: b */
    public final long[] f75105b;

    /* JADX INFO: renamed from: c */
    public final long f75106c;

    public C13327c(long[] jArr, long[] jArr2, long j10) {
        this.f75104a = jArr;
        this.f75105b = jArr2;
        this.f75106c = j10 == -9223372036854775807L ? C15703m0.m80659v0(jArr2[jArr2.length - 1]) : j10;
    }

    /* JADX INFO: renamed from: a */
    public static C13327c m71726a(long j10, MlltFrame mlltFrame, long j11) {
        int length = mlltFrame.bytesDeviations.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (mlltFrame.bytesBetweenReference + mlltFrame.bytesDeviations[i12]);
            j12 += (long) (mlltFrame.millisecondsBetweenReference + mlltFrame.millisecondsDeviations[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new C13327c(jArr, jArr2, j11);
    }

    /* JADX INFO: renamed from: g */
    public static Pair<Long, Long> m71727g(long j10, long[] jArr, long[] jArr2) {
        int iM80632i = C15703m0.m80632i(jArr, j10, true, true);
        long j11 = jArr[iM80632i];
        long j12 = jArr2[iM80632i];
        int i10 = iM80632i + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        Pair<Long, Long> pairM71727g = m71727g(C15703m0.m80602N0(C15703m0.m80648q(j10, 0L, this.f75106c)), this.f75105b, this.f75104a);
        return new InterfaceC20604w.a(new C20605x(C15703m0.m80659v0(((Long) pairM71727g.first).longValue()), ((Long) pairM71727g.second).longValue()));
    }

    @Override // ec.InterfaceC13331g
    /* JADX INFO: renamed from: c */
    public long mo71721c() {
        return -1L;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return true;
    }

    @Override // ec.InterfaceC13331g
    /* JADX INFO: renamed from: e */
    public long mo71722e(long j10) {
        return C15703m0.m80659v0(((Long) m71727g(j10, this.f75104a, this.f75105b).second).longValue());
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f75106c;
    }
}
