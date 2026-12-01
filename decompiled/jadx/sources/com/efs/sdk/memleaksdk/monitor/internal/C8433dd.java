package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15518n0;
import p278d8.C13026c;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.dd */
/* JADX INFO: loaded from: classes3.dex */
public final class C8433dd {

    /* JADX INFO: renamed from: a */
    private long[] f41112a;

    /* JADX INFO: renamed from: b */
    private int f41113b;

    /* JADX INFO: renamed from: c */
    private int f41114c;

    /* JADX INFO: renamed from: d */
    private int f41115d;

    /* JADX INFO: renamed from: e */
    private boolean f41116e;

    /* JADX INFO: renamed from: f */
    private final double f41117f;

    public C8433dd(int i10) {
        this.f41112a = new long[0];
        this.f41117f = 0.75d;
        m44607a(i10);
    }

    /* JADX INFO: renamed from: b */
    private final void m44604b(int i10) {
        long[] jArr = this.f41112a;
        int i11 = this.f41114c;
        int i12 = 0;
        while (true) {
            i12++;
            int i13 = (i10 + i12) & i11;
            long j10 = jArr[i13];
            if (j10 == 0) {
                jArr[i10] = 0;
                this.f41113b--;
                return;
            } else if (((i13 - C8426cx.f41081a.m44573a(j10)) & i11) >= i12) {
                jArr[i10] = j10;
                i12 = 0;
                i10 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m44605c(int i10) {
        long[] jArr = this.f41112a;
        try {
            this.f41112a = new long[i10 + 1];
            this.f41115d = C8426cx.f41081a.m44574b(i10, this.f41117f);
            this.f41114c = i10 - 1;
        } catch (OutOfMemoryError e10) {
            this.f41112a = jArr;
            C15518n0 c15518n0 = C15518n0.f83341a;
            C13026c.m70180a(String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(m44606a()), Integer.valueOf(i10)}, 2)), e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44608a(long j10) {
        if (j10 == 0) {
            boolean z10 = !this.f41116e;
            this.f41116e = true;
            return z10;
        }
        long[] jArr = this.f41112a;
        int i10 = this.f41114c;
        int iM44573a = C8426cx.f41081a.m44573a(j10) & i10;
        long j11 = jArr[iM44573a];
        while (j11 != 0) {
            if (j11 == j10) {
                return false;
            }
            iM44573a = (iM44573a + 1) & i10;
            j11 = jArr[iM44573a];
        }
        if (this.f41113b == this.f41115d) {
            m44602a(iM44573a, j10);
        } else {
            jArr[iM44573a] = j10;
        }
        this.f41113b++;
        return true;
    }

    public C8433dd() {
        this(0, 1);
    }

    public /* synthetic */ C8433dd(int i10, int i11) {
        this((i11 & 1) != 0 ? 4 : i10);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m44609b(long j10) {
        if (j10 == 0) {
            return this.f41116e;
        }
        long[] jArr = this.f41112a;
        int i10 = this.f41114c;
        int iM44573a = C8426cx.f41081a.m44573a(j10) & i10;
        long j11 = jArr[iM44573a];
        while (j11 != 0) {
            if (j11 == j10) {
                return true;
            }
            iM44573a = (iM44573a + 1) & i10;
            j11 = jArr[iM44573a];
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m44607a(int i10) {
        if (i10 > this.f41115d) {
            long[] jArr = this.f41112a;
            m44605c(C8426cx.f41081a.m44571a(i10, this.f41117f));
            if (m44606a() != 0) {
                m44603a(jArr);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m44610c(long j10) {
        if (j10 == 0) {
            boolean z10 = this.f41116e;
            this.f41116e = false;
            return z10;
        }
        long[] jArr = this.f41112a;
        int i10 = this.f41114c;
        int iM44573a = C8426cx.f41081a.m44573a(j10) & i10;
        long j11 = jArr[iM44573a];
        while (j11 != 0) {
            if (j11 == j10) {
                m44604b(iM44573a);
                return true;
            }
            iM44573a = (iM44573a + 1) & i10;
            j11 = jArr[iM44573a];
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final int m44606a() {
        return this.f41113b + (this.f41116e ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    private final void m44603a(long[] jArr) {
        int i10;
        long[] jArr2 = this.f41112a;
        int i11 = this.f41114c;
        int length = jArr.length - 1;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            long j10 = jArr[length];
            if (j10 != 0) {
                int iM44573a = C8426cx.f41081a.m44573a(j10);
                while (true) {
                    i10 = iM44573a & i11;
                    if (jArr2[i10] == 0) {
                        break;
                    } else {
                        iM44573a = i10 + 1;
                    }
                }
                jArr2[i10] = j10;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m44602a(int i10, long j10) {
        long[] jArr = this.f41112a;
        m44605c(C8426cx.f41081a.m44572a(this.f41114c + 1, m44606a(), this.f41117f));
        jArr[i10] = j10;
        m44603a(jArr);
    }
}
