package mp;

import kotlin.jvm.internal.C15509j;
import kp.InterfaceC15559f;
import no.InterfaceC16571p;
import p765yn.C20796n;

/* JADX INFO: renamed from: mp.e0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16268e0 {

    /* JADX INFO: renamed from: e */
    public static final a f85439e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final long[] f85440f = new long[0];

    /* JADX INFO: renamed from: a */
    public final InterfaceC15559f f85441a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16571p<InterfaceC15559f, Integer, Boolean> f85442b;

    /* JADX INFO: renamed from: c */
    public long f85443c;

    /* JADX INFO: renamed from: d */
    public final long[] f85444d;

    /* JADX WARN: Multi-variable type inference failed */
    public C16268e0(InterfaceC15559f interfaceC15559f, InterfaceC16571p<? super InterfaceC15559f, ? super Integer, Boolean> interfaceC16571p) {
        interfaceC15559f.getClass();
        interfaceC16571p.getClass();
        this.f85441a = interfaceC15559f;
        this.f85442b = interfaceC16571p;
        int iMo79986e = interfaceC15559f.mo79986e();
        if (iMo79986e <= 64) {
            this.f85443c = iMo79986e != 64 ? (-1) << iMo79986e : 0L;
            this.f85444d = f85440f;
        } else {
            this.f85443c = 0L;
            this.f85444d = m82252e(iMo79986e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m82248a(int i10) {
        if (i10 < 64) {
            this.f85443c |= 1 << i10;
        } else {
            m82249b(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m82249b(int i10) {
        int i11 = (i10 >>> 6) - 1;
        long[] jArr = this.f85444d;
        jArr[i11] = jArr[i11] | (1 << (i10 & 63));
    }

    /* JADX INFO: renamed from: c */
    public final int m82250c() {
        int length = this.f85444d.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            int i12 = i11 * 64;
            long j10 = this.f85444d[i10];
            while (j10 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                j10 |= 1 << iNumberOfTrailingZeros;
                int i13 = iNumberOfTrailingZeros + i12;
                if (this.f85442b.invoke(this.f85441a, Integer.valueOf(i13)).booleanValue()) {
                    this.f85444d[i10] = j10;
                    return i13;
                }
            }
            this.f85444d[i10] = j10;
            i10 = i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public final int m82251d() {
        int iNumberOfTrailingZeros;
        int iMo79986e = this.f85441a.mo79986e();
        do {
            long j10 = this.f85443c;
            if (j10 == -1) {
                if (iMo79986e > 64) {
                    return m82250c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
            this.f85443c |= 1 << iNumberOfTrailingZeros;
        } while (!this.f85442b.invoke(this.f85441a, Integer.valueOf(iNumberOfTrailingZeros)).booleanValue());
        return iNumberOfTrailingZeros;
    }

    /* JADX INFO: renamed from: e */
    public final long[] m82252e(int i10) {
        long[] jArr = new long[(i10 - 1) >>> 6];
        if ((i10 & 63) != 0) {
            jArr[C20796n.m97668J(jArr)] = (-1) << i10;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: mp.e0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
