package p720x4;

import android.content.Context;
import androidx.media3.common.C1072a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import p345g4.C13840n;
import p405j4.InterfaceC14753s;
import p472m3.C15876i0;
import p472m3.C15877j;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p567q2.InterfaceC17566j;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;
import p671v2.C19188l;
import p671v2.C19189m;
import p671v2.C19190n;

/* JADX INFO: renamed from: x4.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C19945b2 {

    /* JADX INFO: renamed from: a */
    public final long f98929a;

    /* JADX INFO: renamed from: b */
    public final long f98930b;

    /* JADX INFO: renamed from: c */
    public final long f98931c;

    /* JADX INFO: renamed from: d */
    public final long f98932d;

    /* JADX INFO: renamed from: e */
    public final boolean f98933e;

    /* JADX INFO: renamed from: f */
    public final C1072a f98934f;

    /* JADX INFO: renamed from: g */
    public final C1072a f98935g;

    /* JADX INFO: renamed from: x4.b2$a */
    public static final class a implements InterfaceC15893r {

        /* JADX INFO: renamed from: c */
        public boolean f98938c;

        /* JADX INFO: renamed from: a */
        public int f98936a = -1;

        /* JADX INFO: renamed from: b */
        public int f98937b = -1;

        /* JADX INFO: renamed from: d */
        public final Map<Integer, C21789a> f98939d = new HashMap();

        /* JADX INFO: renamed from: x4.b2$a$a, reason: collision with other inner class name */
        public static final class C21789a implements InterfaceC15888o0 {

            /* JADX INFO: renamed from: a */
            public C1072a f98940a;

            /* JADX INFO: renamed from: b */
            public final byte[] f98941b = new byte[16000];

            @Override // p472m3.InterfaceC15888o0
            /* JADX INFO: renamed from: a */
            public void mo72592a(C1072a c1072a) {
                this.f98940a = c1072a;
            }

            @Override // p472m3.InterfaceC15888o0
            /* JADX INFO: renamed from: b */
            public void mo72593b(long j10, int i10, int i11, int i12, InterfaceC15888o0.a aVar) {
            }

            @Override // p472m3.InterfaceC15888o0
            /* JADX INFO: renamed from: c */
            public int mo72594c(InterfaceC17566j interfaceC17566j, int i10, boolean z10, int i11) throws IOException {
                int i12 = i10;
                while (i12 > 0) {
                    boolean z11 = false;
                    int i13 = interfaceC17566j.read(this.f98941b, 0, Math.min(i12, this.f98941b.length));
                    if (i13 != -1) {
                        z11 = true;
                    }
                    C18598a.m90018g(z11);
                    i12 -= i13;
                }
                return i10;
            }

            @Override // p472m3.InterfaceC15888o0
            /* JADX INFO: renamed from: g */
            public void mo72595g(C18615i0 c18615i0, int i10, int i11) {
                while (i10 > 0) {
                    int iMin = Math.min(i10, this.f98941b.length);
                    c18615i0.m90128q(this.f98941b, 0, iMin);
                    i10 -= iMin;
                }
            }
        }

        @Override // p472m3.InterfaceC15893r
        /* JADX INFO: renamed from: j */
        public void mo72500j() {
        }

        @Override // p472m3.InterfaceC15893r
        /* JADX INFO: renamed from: l */
        public InterfaceC15888o0 mo72503l(int i10, int i11) {
            if (i11 == 2) {
                this.f98936a = i10;
            } else if (i11 == 1) {
                this.f98937b = i10;
            }
            C21789a c21789a = this.f98939d.get(Integer.valueOf(i11));
            if (c21789a != null) {
                return c21789a;
            }
            C21789a c21789a2 = new C21789a();
            this.f98939d.put(Integer.valueOf(i11), c21789a2);
            return c21789a2;
        }

        @Override // p472m3.InterfaceC15893r
        /* JADX INFO: renamed from: u */
        public void mo72505u(InterfaceC15878j0 interfaceC15878j0) {
            this.f98938c = true;
        }
    }

    public C19945b2(long j10, long j11, long j12, long j13, boolean z10, C1072a c1072a, C1072a c1072a2) {
        this.f98929a = j10;
        this.f98930b = j11;
        this.f98931c = j12;
        this.f98932d = j13;
        this.f98933e = z10;
        this.f98934f = c1072a;
        this.f98935g = c1072a2;
    }

    /* JADX INFO: renamed from: a */
    public static C19945b2 m94667a(Context context, String str, long j10) throws IOException {
        long j11;
        long j12;
        long j13;
        long j14;
        C1072a c1072a;
        C13840n c13840n = new C13840n(InterfaceC14753s.a.f80380a, 16);
        a aVar = new a();
        boolean z10 = false;
        C19190n c19190n = new C19190n(context, false);
        try {
            long jMo72531l = c19190n.mo72531l(new C19189m.b().m92699i(str).m92691a());
            C18598a.m90018g(jMo72531l != 0);
            C15877j c15877j = new C15877j(c19190n, 0L, jMo72531l);
            C18598a.m90019h(c13840n.mo71443i(c15877j), "The MP4 file is invalid");
            c13840n.mo71441g(aVar);
            C15876i0 c15876i0 = new C15876i0();
            while (!aVar.f98938c) {
                int iMo71444l = c13840n.mo71444l(c15877j, c15876i0);
                if (iMo71444l == 1) {
                    c19190n.close();
                    long jMo72531l2 = c19190n.mo72531l(new C19189m.b().m92699i(str).m92697g(c15876i0.f84255a).m92691a());
                    if (jMo72531l2 != -1) {
                        jMo72531l2 += c15876i0.f84255a;
                    }
                    c15877j = new C15877j(c19190n, c15876i0.f84255a, jMo72531l2);
                } else if (iMo71444l == -1 && !aVar.f98938c) {
                    throw new IllegalStateException("The MP4 file is invalid");
                }
            }
            long jMo72506f = c13840n.mo72506f();
            if (aVar.f98936a != -1) {
                c1072a = (C1072a) C18598a.m90016e(((a.C21789a) C18598a.m90016e(aVar.f98939d.get(2))).f98940a);
                C18598a.m90018g(jMo72506f != -9223372036854775807L);
                j13 = c13840n.m73509w(jMo72506f, aVar.f98936a).f84263a.f84268a;
                if (j10 != -9223372036854775807L) {
                    InterfaceC15878j0.a aVarM73509w = c13840n.m73509w(j10, aVar.f98936a);
                    j11 = jMo72506f;
                    j12 = aVarM73509w.f84263a.f84268a;
                    if (j10 != j12) {
                        j12 = aVarM73509w.f84264b.f84268a;
                        if (j10 > j12) {
                            j12 = Long.MIN_VALUE;
                        }
                    }
                    long[] jArrM73508v = c13840n.m73508v(aVar.f98936a);
                    j14 = jArrM73508v.length > 0 ? jArrM73508v[0] : -9223372036854775807L;
                    int iM90411d = C18643w0.m90411d(jArrM73508v, j10, true, false);
                    if (iM90411d < jArrM73508v.length && jArrM73508v[iM90411d] == j12) {
                        z10 = true;
                    }
                } else {
                    j11 = jMo72506f;
                    j12 = -9223372036854775807L;
                    j14 = -9223372036854775807L;
                }
            } else {
                j11 = jMo72506f;
                j12 = -9223372036854775807L;
                j13 = -9223372036854775807L;
                j14 = -9223372036854775807L;
                c1072a = null;
            }
            C19945b2 c19945b2 = new C19945b2(j11, j13, j14, j12, z10, c1072a, aVar.f98937b != -1 ? (C1072a) C18598a.m90016e(((a.C21789a) C18598a.m90016e(aVar.f98939d.get(1))).f98940a) : null);
            C19188l.m92685a(c19190n);
            c13840n.release();
            return c19945b2;
        } catch (Throwable th2) {
            C19188l.m92685a(c19190n);
            c13840n.release();
            throw th2;
        }
    }
}
