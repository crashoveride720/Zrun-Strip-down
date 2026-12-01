package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import kotlin.jvm.internal.C15518n0;
import no.InterfaceC16556a;
import p278d8.C13026c;
import p614rp.C18224g;
import p666uo.C19134r;
import p666uo.InterfaceC19125i;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.da */
/* JADX INFO: loaded from: classes3.dex */
public final class C8430da {

    /* JADX INFO: renamed from: a */
    long[] f41090a;

    /* JADX INFO: renamed from: b */
    public long[] f41091b;

    /* JADX INFO: renamed from: c */
    boolean f41092c;

    /* JADX INFO: renamed from: d */
    private int f41093d;

    /* JADX INFO: renamed from: e */
    private int f41094e;

    /* JADX INFO: renamed from: f */
    private int f41095f;

    /* JADX INFO: renamed from: g */
    private double f41096g;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.da$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo44457a(long j10, long j11);
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.da$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C8428cz> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C15506h0 f41098b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f41099c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C15506h0 c15506h0, int i10) {
            super(0);
            this.f41098b = c15506h0;
            this.f41099c = i10;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C8428cz invoke() {
            C15506h0 c15506h0 = this.f41098b;
            int i10 = c15506h0.f83332a;
            if (i10 < this.f41099c) {
                c15506h0.f83332a = i10 + 1;
                while (true) {
                    C15506h0 c15506h1 = this.f41098b;
                    int i11 = c15506h1.f83332a;
                    if (i11 >= this.f41099c) {
                        break;
                    }
                    C8430da c8430da = C8430da.this;
                    long j10 = c8430da.f41090a[i11];
                    if (j10 != 0) {
                        return C8434de.m44612a(j10, c8430da.f41091b[i11]);
                    }
                    c15506h1.f83332a = i11 + 1;
                }
            }
            C15506h0 c15506h2 = this.f41098b;
            int i12 = c15506h2.f83332a;
            int i13 = this.f41099c;
            if (i12 != i13) {
                return null;
            }
            C8430da c8430da2 = C8430da.this;
            if (!c8430da2.f41092c) {
                return null;
            }
            c15506h2.f83332a = i12 + 1;
            return C8434de.m44612a(0L, c8430da2.f41091b[i13]);
        }
    }

    public C8430da(int i10) {
        this.f41090a = new long[0];
        this.f41091b = new long[0];
        this.f41096g = 0.75d;
        m44584a(i10);
    }

    /* JADX INFO: renamed from: b */
    private final void m44581b(int i10) {
        long[] jArr = this.f41090a;
        long[] jArr2 = this.f41091b;
        int i11 = i10 + 1;
        try {
            this.f41090a = new long[i11];
            this.f41091b = new long[i11];
            this.f41095f = C8426cx.f41081a.m44574b(i10, this.f41096g);
            this.f41094e = i10 - 1;
        } catch (OutOfMemoryError e10) {
            this.f41090a = jArr;
            this.f41091b = jArr2;
            C15518n0 c15518n0 = C15518n0.f83341a;
            C13026c.m70180a(String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f41094e + 1), Integer.valueOf(i10)}, 2)), e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m44583a(long j10, long j11) {
        int i10 = this.f41094e;
        if (j10 == 0) {
            this.f41092c = true;
            long[] jArr = this.f41091b;
            int i11 = i10 + 1;
            long j12 = jArr[i11];
            jArr[i11] = j11;
            return j12;
        }
        long[] jArr2 = this.f41090a;
        int iM44573a = C8426cx.f41081a.m44573a(j10) & i10;
        long j13 = jArr2[iM44573a];
        while (j13 != 0) {
            if (j13 == j10) {
                long[] jArr3 = this.f41091b;
                long j14 = jArr3[iM44573a];
                jArr3[iM44573a] = j11;
                return j14;
            }
            iM44573a = (iM44573a + 1) & i10;
            j13 = jArr2[iM44573a];
        }
        if (this.f41093d == this.f41095f) {
            m44579a(iM44573a, j10, j11);
        } else {
            int i12 = iM44573a;
            jArr2[i12] = j10;
            this.f41091b[i12] = j11;
        }
        this.f41093d++;
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public final void m44589c() {
        this.f41093d = 0;
        this.f41092c = false;
        m44581b(C8426cx.f41081a.m44571a(4, this.f41096g));
    }

    /* JADX INFO: renamed from: d */
    public final int m44590d() {
        return this.f41093d + (this.f41092c ? 1 : 0);
    }

    public C8430da() {
        this(0, 1);
    }

    public /* synthetic */ C8430da(int i10, int i11) {
        this((i11 & 1) != 0 ? 4 : i10);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC19125i<C8428cz> m44588b() {
        int i10 = this.f41094e + 1;
        C15506h0 c15506h0 = new C15506h0();
        c15506h0.f83332a = -1;
        return C19134r.m92589o(new b(c15506h0, i10));
    }

    /* JADX INFO: renamed from: b */
    public final long m44587b(long j10) {
        int iM44582a = m44582a(j10);
        if (iM44582a != -1) {
            return this.f41091b[iM44582a];
        }
        C18224g.m88587a("Unknown key ", j10);
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44586a() {
        return m44590d() == 0;
    }

    /* JADX INFO: renamed from: a */
    public final int m44582a(long j10) {
        if (j10 == 0) {
            if (this.f41092c) {
                return this.f41094e + 1;
            }
            return -1;
        }
        long[] jArr = this.f41090a;
        int i10 = this.f41094e;
        int iM44573a = C8426cx.f41081a.m44573a(j10) & i10;
        long j11 = jArr[iM44573a];
        while (j11 != 0) {
            if (j11 == j10) {
                return iM44573a;
            }
            iM44573a = (iM44573a + 1) & i10;
            j11 = jArr[iM44573a];
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m44585a(a aVar) {
        aVar.getClass();
        int i10 = this.f41094e + 1;
        int i11 = -1;
        while (true) {
            if (i11 < i10) {
                while (true) {
                    i11++;
                    if (i11 < i10) {
                        long j10 = this.f41090a[i11];
                        if (j10 != 0) {
                            aVar.mo44457a(j10, this.f41091b[i11]);
                        }
                    }
                }
            }
            if (i11 != i10 || !this.f41092c) {
                return;
            }
            i11++;
            aVar.mo44457a(0L, this.f41091b[i10]);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m44584a(int i10) {
        if (i10 > this.f41095f) {
            long[] jArr = this.f41090a;
            long[] jArr2 = this.f41091b;
            m44581b(C8426cx.f41081a.m44571a(i10, this.f41096g));
            if (m44586a()) {
                return;
            }
            m44580a(jArr, jArr2);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m44580a(long[] jArr, long[] jArr2) {
        int i10;
        long[] jArr3 = this.f41090a;
        long[] jArr4 = this.f41091b;
        int i11 = this.f41094e;
        int length = jArr.length - 1;
        jArr3[jArr3.length - 1] = jArr[length];
        jArr4[jArr4.length - 1] = jArr2[length];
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
                    if (jArr3[i10] == 0) {
                        break;
                    } else {
                        iM44573a = i10 + 1;
                    }
                }
                jArr3[i10] = j10;
                jArr4[i10] = jArr2[length];
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m44579a(int i10, long j10, long j11) {
        long[] jArr = this.f41090a;
        long[] jArr2 = this.f41091b;
        m44581b(C8426cx.f41081a.m44572a(this.f41094e + 1, m44590d(), this.f41096g));
        jArr[i10] = j10;
        jArr2[i10] = j11;
        m44580a(jArr, jArr2);
    }
}
