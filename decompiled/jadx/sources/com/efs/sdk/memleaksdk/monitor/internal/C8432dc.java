package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import kotlin.jvm.internal.C15518n0;
import no.InterfaceC16556a;
import p278d8.C13026c;
import p666uo.C19134r;
import p666uo.InterfaceC19125i;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.dc */
/* JADX INFO: loaded from: classes3.dex */
public final class C8432dc<T> {

    /* JADX INFO: renamed from: c */
    boolean f41104c;

    /* JADX INFO: renamed from: d */
    private int f41105d;

    /* JADX INFO: renamed from: e */
    private int f41106e;

    /* JADX INFO: renamed from: f */
    private int f41107f;

    /* JADX INFO: renamed from: a */
    long[] f41102a = new long[0];

    /* JADX INFO: renamed from: b */
    T[] f41103b = (T[]) new Object[0];

    /* JADX INFO: renamed from: g */
    private double f41108g = 0.75d;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.dc$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C8431db<? extends T>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C15506h0 f41110b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f41111c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C15506h0 c15506h0, int i10) {
            super(0);
            this.f41110b = c15506h0;
            this.f41111c = i10;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C8431db<T> invoke() {
            C15506h0 c15506h0 = this.f41110b;
            int i10 = c15506h0.f83332a;
            if (i10 < this.f41111c) {
                c15506h0.f83332a = i10 + 1;
                while (true) {
                    C15506h0 c15506h1 = this.f41110b;
                    int i11 = c15506h1.f83332a;
                    if (i11 >= this.f41111c) {
                        break;
                    }
                    C8432dc c8432dc = C8432dc.this;
                    long j10 = c8432dc.f41102a[i11];
                    if (j10 != 0) {
                        T t10 = c8432dc.f41103b[i11];
                        t10.getClass();
                        return C8434de.m44613a(j10, t10);
                    }
                    c15506h1.f83332a = i11 + 1;
                }
            }
            C15506h0 c15506h2 = this.f41110b;
            int i12 = c15506h2.f83332a;
            int i13 = this.f41111c;
            if (i12 != i13) {
                return null;
            }
            C8432dc c8432dc2 = C8432dc.this;
            if (!c8432dc2.f41104c) {
                return null;
            }
            c15506h2.f83332a = i12 + 1;
            T t11 = c8432dc2.f41103b[i13];
            t11.getClass();
            return C8434de.m44613a(0L, t11);
        }
    }

    public C8432dc() {
        m44597a(4);
    }

    /* JADX INFO: renamed from: b */
    private final void m44594b(int i10) {
        long[] jArr = this.f41102a;
        T[] tArr = this.f41103b;
        int i11 = i10 + 1;
        try {
            this.f41102a = new long[i11];
            this.f41103b = (T[]) new Object[i11];
            this.f41107f = C8426cx.f41081a.m44574b(i10, this.f41108g);
            this.f41106e = i10 - 1;
        } catch (OutOfMemoryError e10) {
            this.f41102a = jArr;
            this.f41103b = tArr;
            C15518n0 c15518n0 = C15518n0.f83341a;
            C13026c.m70180a(String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f41106e + 1), Integer.valueOf(i10)}, 2)), e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final T m44596a(long j10, T t10) {
        int i10 = this.f41106e;
        if (j10 == 0) {
            this.f41104c = true;
            T[] tArr = this.f41103b;
            int i11 = i10 + 1;
            T t11 = tArr[i11];
            tArr[i11] = t10;
            return t11;
        }
        long[] jArr = this.f41102a;
        int iM44573a = C8426cx.f41081a.m44573a(j10) & i10;
        long j11 = jArr[iM44573a];
        while (j11 != 0) {
            if (j11 == j10) {
                T[] tArr2 = this.f41103b;
                T t12 = tArr2[iM44573a];
                tArr2[iM44573a] = t10;
                return t12;
            }
            iM44573a = (iM44573a + 1) & i10;
            j11 = jArr[iM44573a];
        }
        if (this.f41105d == this.f41107f) {
            m44592a(iM44573a, j10, t10);
        } else {
            jArr[iM44573a] = j10;
            this.f41103b[iM44573a] = t10;
        }
        this.f41105d++;
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m44600c() {
        return this.f41105d + (this.f41104c ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC19125i<C8431db<T>> m44599b() {
        int i10 = this.f41106e + 1;
        C15506h0 c15506h0 = new C15506h0();
        c15506h0.f83332a = -1;
        return C19134r.m92589o(new a(c15506h0, i10));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44598a() {
        return m44600c() == 0;
    }

    /* JADX INFO: renamed from: a */
    public final T m44595a(long j10) {
        if (j10 == 0) {
            if (this.f41104c) {
                return this.f41103b[this.f41106e + 1];
            }
            return null;
        }
        long[] jArr = this.f41102a;
        int i10 = this.f41106e;
        int iM44573a = C8426cx.f41081a.m44573a(j10) & i10;
        long j11 = jArr[iM44573a];
        while (j11 != 0) {
            if (j11 == j10) {
                return this.f41103b[iM44573a];
            }
            iM44573a = (iM44573a + 1) & i10;
            j11 = jArr[iM44573a];
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m44597a(int i10) {
        if (i10 > this.f41107f) {
            long[] jArr = this.f41102a;
            T[] tArr = this.f41103b;
            m44594b(C8426cx.f41081a.m44571a(i10, this.f41108g));
            if (m44598a()) {
                return;
            }
            m44593a(jArr, tArr);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m44593a(long[] jArr, T[] tArr) {
        int i10;
        long[] jArr2 = this.f41102a;
        T[] tArr2 = this.f41103b;
        int i11 = this.f41106e;
        int length = jArr.length - 1;
        jArr2[jArr2.length - 1] = jArr[length];
        tArr2[tArr2.length - 1] = tArr[length];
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
                tArr2[i10] = tArr[length];
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m44592a(int i10, long j10, T t10) {
        long[] jArr = this.f41102a;
        T[] tArr = this.f41103b;
        m44594b(C8426cx.f41081a.m44572a(this.f41106e + 1, m44600c(), this.f41108g));
        jArr[i10] = j10;
        tArr[i10] = t10;
        m44593a(jArr, tArr);
    }
}
