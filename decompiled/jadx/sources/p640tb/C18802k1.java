package p640tb;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.baidu.p057b.p065d.C3573d;
import com.google.android.exoplayer2.drm.InterfaceC8538d;
import com.google.android.exoplayer2.metadata.C8549a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.zijun.voicelib.common.VoiceErrorCode;
import id.AbstractC14586a0;
import id.C14588b0;
import id.InterfaceC14603q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kg.AbstractC15407z;
import kg.C15361f1;
import p416jg.InterfaceC14897t;
import p438kd.C15318o;
import p438kd.InterfaceC15300e;
import p456ld.C15678a;
import p456ld.C15699k0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.InterfaceC15684d;
import p456ld.InterfaceC15706o;
import p603rc.C18081q0;
import p603rc.InterfaceC18065i0;
import p603rc.InterfaceC18069k0;
import p603rc.InterfaceC18078p;
import p603rc.InterfaceC18082r;
import p614rp.C18248r0;
import p655ub.C19027o1;
import p655ub.InterfaceC18983a;
import p755yc.C20620m;

/* JADX INFO: renamed from: tb.k1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18802k1 implements Handler.Callback, InterfaceC18078p.a, AbstractC14586a0.a, C18793i2.d, C18810m.a, C18852u2.a {

    /* JADX INFO: renamed from: A */
    public boolean f95448A;

    /* JADX INFO: renamed from: B */
    public boolean f95449B;

    /* JADX INFO: renamed from: C */
    public boolean f95450C;

    /* JADX INFO: renamed from: D */
    public boolean f95451D;

    /* JADX INFO: renamed from: E */
    public int f95452E;

    /* JADX INFO: renamed from: F */
    public boolean f95453F;

    /* JADX INFO: renamed from: G */
    public boolean f95454G;

    /* JADX INFO: renamed from: H */
    public boolean f95455H;

    /* JADX INFO: renamed from: I */
    public boolean f95456I;

    /* JADX INFO: renamed from: J */
    public int f95457J;

    /* JADX INFO: renamed from: K */
    public h f95458K;

    /* JADX INFO: renamed from: L */
    public long f95459L;

    /* JADX INFO: renamed from: M */
    public int f95460M;

    /* JADX INFO: renamed from: N */
    public boolean f95461N;

    /* JADX INFO: renamed from: O */
    public C18835r f95462O;

    /* JADX INFO: renamed from: P */
    public long f95463P;

    /* JADX INFO: renamed from: Q */
    public long f95464Q = -9223372036854775807L;

    /* JADX INFO: renamed from: a */
    public final InterfaceC18872z2[] f95465a;

    /* JADX INFO: renamed from: b */
    public final Set<InterfaceC18872z2> f95466b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18754a3[] f95467c;

    /* JADX INFO: renamed from: d */
    public final AbstractC14586a0 f95468d;

    /* JADX INFO: renamed from: e */
    public final C14588b0 f95469e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18855v1 f95470f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC15300e f95471g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC15706o f95472h;

    /* JADX INFO: renamed from: i */
    public final HandlerThread f95473i;

    /* JADX INFO: renamed from: j */
    public final Looper f95474j;

    /* JADX INFO: renamed from: k */
    public final AbstractC18809l3.d f95475k;

    /* JADX INFO: renamed from: l */
    public final AbstractC18809l3.b f95476l;

    /* JADX INFO: renamed from: m */
    public final long f95477m;

    /* JADX INFO: renamed from: n */
    public final boolean f95478n;

    /* JADX INFO: renamed from: o */
    public final C18810m f95479o;

    /* JADX INFO: renamed from: p */
    public final ArrayList<d> f95480p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC15684d f95481q;

    /* JADX INFO: renamed from: r */
    public final f f95482r;

    /* JADX INFO: renamed from: s */
    public final C18778f2 f95483s;

    /* JADX INFO: renamed from: t */
    public final C18793i2 f95484t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC18851u1 f95485u;

    /* JADX INFO: renamed from: v */
    public final long f95486v;

    /* JADX INFO: renamed from: w */
    public C18769d3 f95487w;

    /* JADX INFO: renamed from: x */
    public C18823o2 f95488x;

    /* JADX INFO: renamed from: y */
    public e f95489y;

    /* JADX INFO: renamed from: z */
    public boolean f95490z;

    /* JADX INFO: renamed from: tb.k1$a */
    public class a implements InterfaceC18872z2.a {
        public a() {
        }

        @Override // p640tb.InterfaceC18872z2.a
        /* JADX INFO: renamed from: a */
        public void mo91313a() {
            C18802k1.this.f95472h.mo80518h(2);
        }

        @Override // p640tb.InterfaceC18872z2.a
        /* JADX INFO: renamed from: b */
        public void mo91314b(long j10) {
            if (j10 >= 2000) {
                C18802k1.this.f95455H = true;
            }
        }
    }

    /* JADX INFO: renamed from: tb.k1$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f95496a;

        /* JADX INFO: renamed from: b */
        public final int f95497b;

        /* JADX INFO: renamed from: c */
        public final int f95498c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18069k0 f95499d;
    }

    /* JADX INFO: renamed from: tb.k1$d */
    public static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a */
        public final C18852u2 f95500a;

        /* JADX INFO: renamed from: b */
        public int f95501b;

        /* JADX INFO: renamed from: c */
        public long f95502c;

        /* JADX INFO: renamed from: d */
        public Object f95503d;

        public d(C18852u2 c18852u2) {
            this.f95500a = c18852u2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f95503d;
            if ((obj == null) != (dVar.f95503d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f95501b - dVar.f95501b;
            return i10 != 0 ? i10 : C15703m0.m80642n(this.f95502c, dVar.f95502c);
        }

        /* JADX INFO: renamed from: b */
        public void m91320b(int i10, long j10, Object obj) {
            this.f95501b = i10;
            this.f95502c = j10;
            this.f95503d = obj;
        }
    }

    /* JADX INFO: renamed from: tb.k1$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public boolean f95504a;

        /* JADX INFO: renamed from: b */
        public C18823o2 f95505b;

        /* JADX INFO: renamed from: c */
        public int f95506c;

        /* JADX INFO: renamed from: d */
        public boolean f95507d;

        /* JADX INFO: renamed from: e */
        public int f95508e;

        /* JADX INFO: renamed from: f */
        public boolean f95509f;

        /* JADX INFO: renamed from: g */
        public int f95510g;

        public e(C18823o2 c18823o2) {
            this.f95505b = c18823o2;
        }

        /* JADX INFO: renamed from: b */
        public void m91322b(int i10) {
            this.f95504a |= i10 > 0;
            this.f95506c += i10;
        }

        /* JADX INFO: renamed from: c */
        public void m91323c(int i10) {
            this.f95504a = true;
            this.f95509f = true;
            this.f95510g = i10;
        }

        /* JADX INFO: renamed from: d */
        public void m91324d(C18823o2 c18823o2) {
            this.f95504a |= this.f95505b != c18823o2;
            this.f95505b = c18823o2;
        }

        /* JADX INFO: renamed from: e */
        public void m91325e(int i10) {
            if (this.f95507d && this.f95508e != 5) {
                C15678a.m80389a(i10 == 5);
                return;
            }
            this.f95504a = true;
            this.f95507d = true;
            this.f95508e = i10;
        }
    }

    /* JADX INFO: renamed from: tb.k1$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo91183a(e eVar);
    }

    /* JADX INFO: renamed from: tb.k1$g */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18082r.b f95511a;

        /* JADX INFO: renamed from: b */
        public final long f95512b;

        /* JADX INFO: renamed from: c */
        public final long f95513c;

        /* JADX INFO: renamed from: d */
        public final boolean f95514d;

        /* JADX INFO: renamed from: e */
        public final boolean f95515e;

        /* JADX INFO: renamed from: f */
        public final boolean f95516f;

        public g(InterfaceC18082r.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f95511a = bVar;
            this.f95512b = j10;
            this.f95513c = j11;
            this.f95514d = z10;
            this.f95515e = z11;
            this.f95516f = z12;
        }
    }

    /* JADX INFO: renamed from: tb.k1$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final AbstractC18809l3 f95517a;

        /* JADX INFO: renamed from: b */
        public final int f95518b;

        /* JADX INFO: renamed from: c */
        public final long f95519c;

        public h(AbstractC18809l3 abstractC18809l3, int i10, long j10) {
            this.f95517a = abstractC18809l3;
            this.f95518b = i10;
            this.f95519c = j10;
        }
    }

    public C18802k1(InterfaceC18872z2[] interfaceC18872z2Arr, AbstractC14586a0 abstractC14586a0, C14588b0 c14588b0, InterfaceC18855v1 interfaceC18855v1, InterfaceC15300e interfaceC15300e, int i10, boolean z10, InterfaceC18983a interfaceC18983a, C18769d3 c18769d3, InterfaceC18851u1 interfaceC18851u1, long j10, boolean z11, Looper looper, InterfaceC15684d interfaceC15684d, f fVar, C19027o1 c19027o1) {
        this.f95482r = fVar;
        this.f95465a = interfaceC18872z2Arr;
        this.f95468d = abstractC14586a0;
        this.f95469e = c14588b0;
        this.f95470f = interfaceC18855v1;
        this.f95471g = interfaceC15300e;
        this.f95452E = i10;
        this.f95453F = z10;
        this.f95487w = c18769d3;
        this.f95485u = interfaceC18851u1;
        this.f95486v = j10;
        this.f95463P = j10;
        this.f95448A = z11;
        this.f95481q = interfaceC15684d;
        this.f95477m = interfaceC18855v1.mo91329b();
        this.f95478n = interfaceC18855v1.mo91328a();
        C18823o2 c18823o2M91480k = C18823o2.m91480k(c14588b0);
        this.f95488x = c18823o2M91480k;
        this.f95489y = new e(c18823o2M91480k);
        this.f95467c = new InterfaceC18754a3[interfaceC18872z2Arr.length];
        for (int i11 = 0; i11 < interfaceC18872z2Arr.length; i11++) {
            interfaceC18872z2Arr[i11].mo91076B(i11, c19027o1);
            this.f95467c[i11] = interfaceC18872z2Arr[i11].mo91095t();
        }
        this.f95479o = new C18810m(this, interfaceC15684d);
        this.f95480p = new ArrayList<>();
        this.f95466b = C15361f1.m79470h();
        this.f95475k = new AbstractC18809l3.d();
        this.f95476l = new AbstractC18809l3.b();
        abstractC14586a0.m75932c(this, interfaceC15300e);
        this.f95461N = true;
        Handler handler = new Handler(looper);
        this.f95483s = new C18778f2(interfaceC18983a, handler);
        this.f95484t = new C18793i2(this, interfaceC18983a, handler, c19027o1);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f95473i = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f95474j = looper2;
        this.f95472h = interfaceC15684d.mo80482d(looper2, this);
    }

    /* JADX INFO: renamed from: N */
    public static boolean m91200N(boolean z10, InterfaceC18082r.b bVar, long j10, InterfaceC18082r.b bVar2, AbstractC18809l3.b bVar3, long j11) {
        if (!z10 && j10 == j11 && bVar.f92961a.equals(bVar2.f92961a)) {
            if (bVar.m88221b() && bVar3.m91376t(bVar.f92962b)) {
                return (bVar3.m91367k(bVar.f92962b, bVar.f92963c) == 4 || bVar3.m91367k(bVar.f92962b, bVar.f92963c) == 2) ? false : true;
            }
            if (bVar2.m88221b() && bVar3.m91376t(bVar2.f92962b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m91201P(InterfaceC18872z2 interfaceC18872z2) {
        return interfaceC18872z2.getState() != 0;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m91202R(C18823o2 c18823o2, AbstractC18809l3.b bVar) {
        InterfaceC18082r.b bVar2 = c18823o2.f95661b;
        AbstractC18809l3 abstractC18809l3 = c18823o2.f95660a;
        return abstractC18809l3.m91354u() || abstractC18809l3.mo90918l(bVar2.f92961a, bVar).f95544f;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m91204e(C18802k1 c18802k1, C18852u2 c18852u2) {
        c18802k1.getClass();
        try {
            c18802k1.m91290m(c18852u2);
        } catch (C18835r e10) {
            C15710s.m80712d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            C3573d.m15456a(e10);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public static void m91207r0(AbstractC18809l3 abstractC18809l3, d dVar, AbstractC18809l3.d dVar2, AbstractC18809l3.b bVar) {
        int i10 = abstractC18809l3.m91353r(abstractC18809l3.mo90918l(dVar.f95503d, bVar).f95541c, dVar2).f95569p;
        Object obj = abstractC18809l3.mo88086k(i10, bVar, true).f95540b;
        long j10 = bVar.f95542d;
        dVar.m91320b(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m91208s0(d dVar, AbstractC18809l3 abstractC18809l3, AbstractC18809l3 abstractC18809l4, int i10, boolean z10, AbstractC18809l3.d dVar2, AbstractC18809l3.b bVar) {
        Object obj = dVar.f95503d;
        if (obj == null) {
            Pair<Object, Long> pairM91210v0 = m91210v0(abstractC18809l3, new h(dVar.f95500a.m91597h(), dVar.f95500a.m91593d(), dVar.f95500a.m91595f() == Long.MIN_VALUE ? -9223372036854775807L : C15703m0.m80659v0(dVar.f95500a.m91595f())), false, i10, z10, dVar2, bVar);
            if (pairM91210v0 == null) {
                return false;
            }
            dVar.m91320b(abstractC18809l3.mo88169f(pairM91210v0.first), ((Long) pairM91210v0.second).longValue(), pairM91210v0.first);
            if (dVar.f95500a.m91595f() == Long.MIN_VALUE) {
                m91207r0(abstractC18809l3, dVar, dVar2, bVar);
            }
            return true;
        }
        int iMo88169f = abstractC18809l3.mo88169f(obj);
        if (iMo88169f == -1) {
            return false;
        }
        if (dVar.f95500a.m91595f() == Long.MIN_VALUE) {
            m91207r0(abstractC18809l3, dVar, dVar2, bVar);
            return true;
        }
        dVar.f95501b = iMo88169f;
        abstractC18809l4.mo90918l(dVar.f95503d, bVar);
        if (bVar.f95544f && abstractC18809l4.m91353r(bVar.f95541c, dVar2).f95568o == abstractC18809l4.mo88169f(dVar.f95503d)) {
            Pair<Object, Long> pairM91351n = abstractC18809l3.m91351n(dVar2, bVar, abstractC18809l3.mo90918l(dVar.f95503d, bVar).f95541c, dVar.f95502c + bVar.m91373q());
            dVar.m91320b(abstractC18809l3.mo88169f(pairM91351n.first), ((Long) pairM91351n.second).longValue(), pairM91351n.first);
        }
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    public static g m91209u0(AbstractC18809l3 abstractC18809l3, C18823o2 c18823o2, h hVar, C18778f2 c18778f2, int i10, boolean z10, AbstractC18809l3.d dVar, AbstractC18809l3.b bVar) {
        int iMo88168e;
        boolean z11;
        boolean z12;
        boolean z13;
        int iMo88168e2;
        boolean z14;
        AbstractC18809l3 abstractC18809l4;
        AbstractC18809l3.b bVar2;
        long j10;
        int i11;
        boolean z15;
        boolean z16;
        boolean z17;
        if (abstractC18809l3.m91354u()) {
            return new g(C18823o2.m91481l(), 0L, -9223372036854775807L, false, true, false);
        }
        InterfaceC18082r.b bVar3 = c18823o2.f95661b;
        Object obj = bVar3.f92961a;
        boolean zM91202R = m91202R(c18823o2, bVar);
        long jLongValue = (c18823o2.f95661b.m88221b() || zM91202R) ? c18823o2.f95662c : c18823o2.f95678s;
        long j11 = -9223372036854775807L;
        boolean z18 = false;
        if (hVar != null) {
            Pair<Object, Long> pairM91210v0 = m91210v0(abstractC18809l3, hVar, true, i10, z10, dVar, bVar);
            if (pairM91210v0 == null) {
                iMo88168e = abstractC18809l3.mo88168e(z10);
                jLongValue = jLongValue;
                z15 = false;
                z16 = false;
                z17 = true;
            } else {
                long j12 = hVar.f95519c;
                Object obj2 = pairM91210v0.first;
                if (j12 == -9223372036854775807L) {
                    iMo88168e = abstractC18809l3.mo90918l(obj2, bVar).f95541c;
                    jLongValue = jLongValue;
                    z15 = false;
                } else {
                    jLongValue = ((Long) pairM91210v0.second).longValue();
                    obj = obj2;
                    iMo88168e = -1;
                    z15 = true;
                }
                z16 = c18823o2.f95664e == 4;
                z17 = false;
            }
            z13 = z15;
            z11 = z16;
            z12 = z17;
        } else {
            j11 = -9223372036854775807L;
            if (c18823o2.f95660a.m91354u()) {
                iMo88168e = abstractC18809l3.mo88168e(z10);
            } else if (abstractC18809l3.mo88169f(obj) == -1) {
                Object objM91212w0 = m91212w0(dVar, bVar, i10, z10, obj, c18823o2.f95660a, abstractC18809l3);
                if (objM91212w0 == null) {
                    iMo88168e2 = abstractC18809l3.mo88168e(z10);
                    z14 = true;
                } else {
                    iMo88168e2 = abstractC18809l3.mo90918l(objM91212w0, bVar).f95541c;
                    z14 = false;
                }
                iMo88168e = iMo88168e2;
                obj = obj;
                jLongValue = jLongValue;
                z12 = z14;
                z11 = false;
                z13 = false;
            } else if (jLongValue == -9223372036854775807L) {
                iMo88168e = abstractC18809l3.mo90918l(obj, bVar).f95541c;
                obj = obj;
            } else if (zM91202R) {
                c18823o2.f95660a.mo90918l(bVar3.f92961a, bVar);
                if (c18823o2.f95660a.m91353r(bVar.f95541c, dVar).f95568o == c18823o2.f95660a.mo88169f(bVar3.f92961a)) {
                    Pair<Object, Long> pairM91351n = abstractC18809l3.m91351n(dVar, bVar, abstractC18809l3.mo90918l(obj, bVar).f95541c, bVar.m91373q() + jLongValue);
                    obj = pairM91351n.first;
                    jLongValue = ((Long) pairM91351n.second).longValue();
                } else {
                    obj = obj;
                    jLongValue = jLongValue;
                }
                iMo88168e = -1;
                z11 = false;
                z12 = false;
                z13 = true;
            } else {
                obj = obj;
                iMo88168e = -1;
                z11 = false;
                z12 = false;
                z13 = false;
            }
            z11 = false;
            z12 = false;
            z13 = false;
        }
        if (iMo88168e != -1) {
            abstractC18809l4 = abstractC18809l3;
            Pair<Object, Long> pairM91351n2 = abstractC18809l4.m91351n(dVar, bVar, iMo88168e, -9223372036854775807L);
            bVar2 = bVar;
            obj = pairM91351n2.first;
            jLongValue = ((Long) pairM91351n2.second).longValue();
            j10 = j11;
        } else {
            abstractC18809l4 = abstractC18809l3;
            bVar2 = bVar;
            j10 = jLongValue;
        }
        InterfaceC18082r.b bVarM91101A = c18778f2.m91101A(abstractC18809l4, obj, jLongValue);
        int i12 = bVarM91101A.f92965e;
        boolean z19 = i12 == -1 || ((i11 = bVar3.f92965e) != -1 && i12 >= i11);
        if (bVar3.f92961a.equals(obj) && !bVar3.m88221b() && !bVarM91101A.m88221b() && z19) {
            z18 = true;
        }
        InterfaceC18082r.b bVar4 = bVarM91101A;
        boolean zM91200N = m91200N(zM91202R, bVar3, jLongValue, bVar4, abstractC18809l4.mo90918l(obj, bVar2), j10);
        if (z18 || zM91200N) {
            bVar4 = bVar3;
        }
        if (bVar4.m88221b()) {
            if (bVar4.equals(bVar3)) {
                jLongValue = c18823o2.f95678s;
            } else {
                abstractC18809l4.mo90918l(bVar4.f92961a, bVar2);
                jLongValue = bVar4.f92963c == bVar2.m91370n(bVar4.f92962b) ? bVar2.m91366j() : 0L;
            }
        }
        return new g(bVar4, jLongValue, j10, z11, z12, z13);
    }

    /* JADX INFO: renamed from: v0 */
    public static Pair<Object, Long> m91210v0(AbstractC18809l3 abstractC18809l3, h hVar, boolean z10, int i10, boolean z11, AbstractC18809l3.d dVar, AbstractC18809l3.b bVar) {
        Object objM91212w0;
        AbstractC18809l3 abstractC18809l4 = hVar.f95517a;
        if (abstractC18809l3.m91354u()) {
            return null;
        }
        boolean zM91354u = abstractC18809l4.m91354u();
        AbstractC18809l3 abstractC18809l5 = abstractC18809l4;
        if (zM91354u) {
            abstractC18809l5 = abstractC18809l3;
        }
        try {
            Pair<Object, Long> pairM91351n = abstractC18809l5.m91351n(dVar, bVar, hVar.f95518b, hVar.f95519c);
            AbstractC18809l3 abstractC18809l6 = abstractC18809l5;
            if (abstractC18809l3.equals(abstractC18809l6)) {
                return pairM91351n;
            }
            if (abstractC18809l3.mo88169f(pairM91351n.first) != -1) {
                return (abstractC18809l6.mo90918l(pairM91351n.first, bVar).f95544f && abstractC18809l6.m91353r(bVar.f95541c, dVar).f95568o == abstractC18809l6.mo88169f(pairM91351n.first)) ? abstractC18809l3.m91351n(dVar, bVar, abstractC18809l3.mo90918l(pairM91351n.first, bVar).f95541c, hVar.f95519c) : pairM91351n;
            }
            if (z10 && (objM91212w0 = m91212w0(dVar, bVar, i10, z11, pairM91351n.first, abstractC18809l6, abstractC18809l3)) != null) {
                return abstractC18809l3.m91351n(dVar, bVar, abstractC18809l3.mo90918l(objM91212w0, bVar).f95541c, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    public static C18822o1[] m91211w(InterfaceC14603q interfaceC14603q) {
        int length = interfaceC14603q != null ? interfaceC14603q.length() : 0;
        C18822o1[] c18822o1Arr = new C18822o1[length];
        for (int i10 = 0; i10 < length; i10++) {
            c18822o1Arr[i10] = interfaceC14603q.mo75943a(i10);
        }
        return c18822o1Arr;
    }

    /* JADX INFO: renamed from: w0 */
    public static Object m91212w0(AbstractC18809l3.d dVar, AbstractC18809l3.b bVar, int i10, boolean z10, Object obj, AbstractC18809l3 abstractC18809l3, AbstractC18809l3 abstractC18809l4) {
        int iMo88169f = abstractC18809l3.mo88169f(obj);
        int iMo88172m = abstractC18809l3.mo88172m();
        int i11 = 0;
        int iM91349h = iMo88169f;
        int iMo88169f2 = -1;
        while (i11 < iMo88172m && iMo88169f2 == -1) {
            AbstractC18809l3.d dVar2 = dVar;
            AbstractC18809l3.b bVar2 = bVar;
            int i12 = i10;
            boolean z11 = z10;
            AbstractC18809l3 abstractC18809l5 = abstractC18809l3;
            iM91349h = abstractC18809l5.m91349h(iM91349h, bVar2, dVar2, i12, z11);
            if (iM91349h == -1) {
                break;
            }
            iMo88169f2 = abstractC18809l4.mo88169f(abstractC18809l5.mo88174q(iM91349h));
            i11++;
            abstractC18809l3 = abstractC18809l5;
            bVar = bVar2;
            dVar = dVar2;
            i10 = i12;
            z10 = z11;
        }
        if (iMo88169f2 == -1) {
            return null;
        }
        return abstractC18809l4.mo88174q(iMo88169f2);
    }

    /* JADX INFO: renamed from: A */
    public Looper m91213A() {
        return this.f95474j;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[Catch: all -> 0x00a4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00a4, blocks: (B:24:0x00a1, B:31:0x00af, B:33:0x00b3, B:34:0x00b6, B:41:0x00ce, B:45:0x00d6), top: B:96:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af A[Catch: all -> 0x00a4, TRY_ENTER, TryCatch #2 {all -> 0x00a4, blocks: (B:24:0x00a1, B:31:0x00af, B:33:0x00b3, B:34:0x00b6, B:41:0x00ce, B:45:0x00d6), top: B:96:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3 A[Catch: all -> 0x00a4, TryCatch #2 {all -> 0x00a4, blocks: (B:24:0x00a1, B:31:0x00af, B:33:0x00b3, B:34:0x00b6, B:41:0x00ce, B:45:0x00d6), top: B:96:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x010a, TRY_ENTER, TryCatch #5 {all -> 0x010a, blocks: (B:22:0x0097, B:37:0x00be, B:39:0x00c6, B:48:0x00e0, B:50:0x00f0, B:56:0x00fd), top: B:101:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[Catch: all -> 0x010a, TRY_LEAVE, TryCatch #5 {all -> 0x010a, blocks: (B:22:0x0097, B:37:0x00be, B:39:0x00c6, B:48:0x00e0, B:50:0x00f0, B:56:0x00fd), top: B:101:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00df  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0116  */
    /* JADX WARN: Code duplicated, block: B:67:0x0118  */
    /* JADX WARN: Code duplicated, block: B:72:0x0122  */
    /* JADX INFO: renamed from: A0 */
    public final void m91214A0(h hVar) throws Throwable {
        long jLongValue;
        InterfaceC18082r.b bVarM91101A;
        long j10;
        boolean z10;
        long j11;
        long j12;
        C18823o2 c18823o2;
        long jMo88025t;
        boolean z11;
        long jM91216B0;
        InterfaceC18082r.b bVar;
        long j13;
        InterfaceC18082r.b bVar2;
        long j14;
        C18763c2 c18763c2M91122p;
        C18823o2 c18823o3;
        int i10;
        int i11;
        boolean z12;
        long j15;
        C18802k1 c18802k1 = this;
        c18802k1.f95489y.m91322b(1);
        Pair<Object, Long> pairM91210v0 = m91210v0(c18802k1.f95488x.f95660a, hVar, true, c18802k1.f95452E, c18802k1.f95453F, c18802k1.f95475k, c18802k1.f95476l);
        try {
            try {
                if (pairM91210v0 != null) {
                    Object obj = pairM91210v0.first;
                    jLongValue = ((Long) pairM91210v0.second).longValue();
                    long j16 = hVar.f95519c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                    bVarM91101A = c18802k1.f95483s.m91101A(c18802k1.f95488x.f95660a, obj, jLongValue);
                    if (bVarM91101A.m88221b()) {
                        c18802k1.f95488x.f95660a.mo90918l(bVarM91101A.f92961a, c18802k1.f95476l);
                        jLongValue = c18802k1.f95476l.m91370n(bVarM91101A.f92962b) == bVarM91101A.f92963c ? c18802k1.f95476l.m91366j() : 0L;
                        z10 = true;
                        j11 = j16;
                    } else {
                        j10 = 0;
                        z10 = hVar.f95519c == -9223372036854775807L;
                        j11 = j16;
                    }
                    if (c18802k1.f95488x.f95660a.m91354u()) {
                        c18823o2 = c18802k1.f95488x;
                        if (pairM91210v0 == null) {
                            if (c18823o2.f95664e != 1) {
                                c18802k1.m91255W0(4);
                            }
                            c18802k1.m91296o0(false, true, false, true);
                        } else {
                            if (bVarM91101A.equals(c18823o2.f95661b)) {
                                c18763c2M91122p = c18802k1.f95483s.m91122p();
                                if (c18763c2M91122p == null && c18763c2M91122p.f95288d && jLongValue != j10) {
                                    jMo88025t = c18763c2M91122p.f95285a.mo88025t(jLongValue, c18802k1.f95487w);
                                } else {
                                    jMo88025t = jLongValue;
                                }
                                if (C15703m0.m80602N0(jMo88025t) != C15703m0.m80602N0(c18802k1.f95488x.f95678s) && ((i10 = (c18823o3 = c18802k1.f95488x).f95664e) == 2 || i10 == 3)) {
                                    j14 = c18823o3.f95678s;
                                    bVar2 = bVarM91101A;
                                    i11 = 2;
                                    z12 = z10;
                                    j15 = j14;
                                }
                            } else {
                                jMo88025t = jLongValue;
                            }
                            try {
                                if (c18802k1.f95488x.f95664e == 4) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                jM91216B0 = c18802k1.m91216B0(bVarM91101A, jMo88025t, z11);
                                z10 |= jLongValue != jM91216B0;
                                try {
                                    C18823o2 c18823o4 = c18802k1.f95488x;
                                    bVar = bVarM91101A;
                                    try {
                                        AbstractC18809l3 abstractC18809l3 = c18823o4.f95660a;
                                        j13 = j11;
                                        try {
                                            c18802k1.m91286k1(abstractC18809l3, bVar, abstractC18809l3, c18823o4.f95661b, j13);
                                            bVar2 = bVar;
                                            j11 = j13;
                                            j14 = jM91216B0;
                                            z12 = z10;
                                            i11 = 2;
                                            j15 = j14;
                                            c18802k1 = this;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bVarM91101A = bVar;
                                            j11 = j13;
                                            z10 = z10;
                                            j12 = jM91216B0;
                                            c18802k1.f95488x = c18802k1.m91233K(bVarM91101A, j12, j11, j12, z10, 2);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bVarM91101A = bVar;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j12 = jLongValue;
                                c18802k1.f95488x = c18802k1.m91233K(bVarM91101A, j12, j11, j12, z10, 2);
                                throw th;
                            }
                        }
                        c18802k1.f95488x = c18802k1.m91233K(bVar2, j14, j11, j15, z12, i11);
                        return;
                    }
                    c18802k1.f95458K = hVar;
                    bVar2 = bVarM91101A;
                    j14 = jLongValue;
                    z12 = z10;
                    i11 = 2;
                    j15 = j14;
                    c18802k1 = this;
                    c18802k1.f95488x = c18802k1.m91233K(bVar2, j14, j11, j15, z12, i11);
                    return;
                }
                Pair<InterfaceC18082r.b, Long> pairM91311z = c18802k1.m91311z(c18802k1.f95488x.f95660a);
                bVarM91101A = (InterfaceC18082r.b) pairM91311z.first;
                jLongValue = ((Long) pairM91311z.second).longValue();
                z10 = !c18802k1.f95488x.f95660a.m91354u();
                j11 = -9223372036854775807L;
                if (c18802k1.f95488x.f95660a.m91354u()) {
                    c18823o2 = c18802k1.f95488x;
                    if (pairM91210v0 == null) {
                        if (c18823o2.f95664e != 1) {
                            c18802k1.m91255W0(4);
                        }
                        c18802k1.m91296o0(false, true, false, true);
                    } else {
                        if (bVarM91101A.equals(c18823o2.f95661b)) {
                            c18763c2M91122p = c18802k1.f95483s.m91122p();
                            if (c18763c2M91122p == null) {
                                jMo88025t = jLongValue;
                            } else {
                                jMo88025t = jLongValue;
                            }
                            if (C15703m0.m80602N0(jMo88025t) != C15703m0.m80602N0(c18802k1.f95488x.f95678s)) {
                            }
                        } else {
                            jMo88025t = jLongValue;
                        }
                        if (c18802k1.f95488x.f95664e == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        jM91216B0 = c18802k1.m91216B0(bVarM91101A, jMo88025t, z11);
                        z10 |= jLongValue != jM91216B0;
                        C18823o2 c18823o5 = c18802k1.f95488x;
                        bVar = bVarM91101A;
                        AbstractC18809l3 abstractC18809l4 = c18823o5.f95660a;
                        j13 = j11;
                        c18802k1.m91286k1(abstractC18809l4, bVar, abstractC18809l4, c18823o5.f95661b, j13);
                        bVar2 = bVar;
                        j11 = j13;
                        j14 = jM91216B0;
                        z12 = z10;
                        i11 = 2;
                        j15 = j14;
                        c18802k1 = this;
                    }
                    c18802k1.f95488x = c18802k1.m91233K(bVar2, j14, j11, j15, z12, i11);
                    return;
                }
                c18802k1.f95458K = hVar;
                bVar2 = bVarM91101A;
                j14 = jLongValue;
                z12 = z10;
                i11 = 2;
                j15 = j14;
                c18802k1 = this;
                c18802k1.f95488x = c18802k1.m91233K(bVar2, j14, j11, j15, z12, i11);
                return;
            } catch (Throwable th6) {
                th = th6;
                bVarM91101A = bVarM91101A;
                j12 = jLongValue;
                c18802k1.f95488x = c18802k1.m91233K(bVarM91101A, j12, j11, j12, z10, 2);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            bVarM91101A = bVarM91101A;
        }
        j10 = 0;
    }

    /* JADX INFO: renamed from: B */
    public final long m91215B() {
        return m91217C(this.f95488x.f95676q);
    }

    /* JADX INFO: renamed from: B0 */
    public final long m91216B0(InterfaceC18082r.b bVar, long j10, boolean z10) throws C18835r {
        return m91218C0(bVar, j10, this.f95483s.m91122p() != this.f95483s.m91123q(), z10);
    }

    /* JADX INFO: renamed from: C */
    public final long m91217C(long j10) {
        C18763c2 c18763c2M91116j = this.f95483s.m91116j();
        if (c18763c2M91116j == null) {
            return 0L;
        }
        return Math.max(0L, j10 - c18763c2M91116j.m91031y(this.f95459L));
    }

    /* JADX INFO: renamed from: C0 */
    public final long m91218C0(InterfaceC18082r.b bVar, long j10, boolean z10, boolean z11) throws C18835r {
        C18778f2 c18778f2;
        m91274f1();
        this.f95450C = false;
        if (z11 || this.f95488x.f95664e == 3) {
            m91255W0(2);
        }
        C18763c2 c18763c2M91122p = this.f95483s.m91122p();
        C18763c2 c18763c2M91017j = c18763c2M91122p;
        while (c18763c2M91017j != null && !bVar.equals(c18763c2M91017j.f95290f.f95315a)) {
            c18763c2M91017j = c18763c2M91017j.m91017j();
        }
        if (z10 || c18763c2M91122p != c18763c2M91017j || (c18763c2M91017j != null && c18763c2M91017j.m91032z(j10) < 0)) {
            for (InterfaceC18872z2 interfaceC18872z2 : this.f95465a) {
                m91293n(interfaceC18872z2);
            }
            if (c18763c2M91017j != null) {
                while (true) {
                    C18763c2 c18763c2M91122p2 = this.f95483s.m91122p();
                    c18778f2 = this.f95483s;
                    if (c18763c2M91122p2 == c18763c2M91017j) {
                        break;
                    }
                    c18778f2.m91108b();
                }
                c18778f2.m91131y(c18763c2M91017j);
                c18763c2M91017j.m91030x(1000000000000L);
                m91299q();
            }
        }
        C18778f2 c18778f3 = this.f95483s;
        if (c18763c2M91017j != null) {
            c18778f3.m91131y(c18763c2M91017j);
            if (!c18763c2M91017j.f95288d) {
                c18763c2M91017j.f95290f = c18763c2M91017j.f95290f.m91055b(j10);
            } else if (c18763c2M91017j.f95289e) {
                j10 = c18763c2M91017j.f95285a.mo88011e(j10);
                c18763c2M91017j.f95285a.mo88019m(j10 - this.f95477m, this.f95478n);
            }
            m91300q0(j10);
            m91246S();
        } else {
            c18778f3.m91112f();
            m91300q0(j10);
        }
        m91223F(false);
        this.f95472h.mo80518h(2);
        return j10;
    }

    /* JADX INFO: renamed from: D */
    public final void m91219D(InterfaceC18078p interfaceC18078p) {
        if (this.f95483s.m91128v(interfaceC18078p)) {
            this.f95483s.m91130x(this.f95459L);
            m91246S();
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m91220D0(C18852u2 c18852u2) throws C18835r {
        if (c18852u2.m91595f() == -9223372036854775807L) {
            m91222E0(c18852u2);
            return;
        }
        if (this.f95488x.f95660a.m91354u()) {
            this.f95480p.add(new d(c18852u2));
            return;
        }
        d dVar = new d(c18852u2);
        AbstractC18809l3 abstractC18809l3 = this.f95488x.f95660a;
        if (!m91208s0(dVar, abstractC18809l3, abstractC18809l3, this.f95452E, this.f95453F, this.f95475k, this.f95476l)) {
            c18852u2.m91600k(false);
        } else {
            this.f95480p.add(dVar);
            Collections.sort(this.f95480p);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m91221E(IOException iOException, int i10) {
        C18835r c18835rM91514h = C18835r.m91514h(iOException, i10);
        C18763c2 c18763c2M91122p = this.f95483s.m91122p();
        if (c18763c2M91122p != null) {
            c18835rM91514h = c18835rM91514h.m91518f(c18763c2M91122p.f95290f.f95315a);
        }
        C15710s.m80712d("ExoPlayerImplInternal", "Playback error", c18835rM91514h);
        m91272e1(false, false);
        this.f95488x = this.f95488x.m91487f(c18835rM91514h);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m91222E0(C18852u2 c18852u2) throws C18835r {
        if (c18852u2.m91592c() != this.f95474j) {
            this.f95472h.mo80514d(15, c18852u2).mo80522a();
            return;
        }
        m91290m(c18852u2);
        int i10 = this.f95488x.f95664e;
        if (i10 == 3 || i10 == 2) {
            this.f95472h.mo80518h(2);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m91223F(boolean z10) {
        C18763c2 c18763c2M91116j = this.f95483s.m91116j();
        InterfaceC18082r.b bVar = c18763c2M91116j == null ? this.f95488x.f95661b : c18763c2M91116j.f95290f.f95315a;
        boolean zEquals = this.f95488x.f95670k.equals(bVar);
        if (!zEquals) {
            this.f95488x = this.f95488x.m91483b(bVar);
        }
        C18823o2 c18823o2 = this.f95488x;
        c18823o2.f95676q = c18763c2M91116j == null ? c18823o2.f95678s : c18763c2M91116j.m91016i();
        this.f95488x.f95677r = m91215B();
        if ((!zEquals || z10) && c18763c2M91116j != null && c18763c2M91116j.f95288d) {
            m91278h1(c18763c2M91116j.m91021n(), c18763c2M91116j.m91022o());
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m91224F0(final C18852u2 c18852u2) {
        Looper looperM91592c = c18852u2.m91592c();
        if (looperM91592c.getThread().isAlive()) {
            this.f95481q.mo80482d(looperM91592c, null).mo80517g(new Runnable() { // from class: tb.j1
                @Override // java.lang.Runnable
                public final void run() {
                    C18802k1.m91204e(this.f95415a, c18852u2);
                }
            });
        } else {
            C15710s.m80717i("TAG", "Trying to send message on a dead thread.");
            c18852u2.m91600k(false);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m91225G(AbstractC18809l3 abstractC18809l3, boolean z10) throws Throwable {
        int i10;
        AbstractC18809l3 abstractC18809l4;
        AbstractC18809l3 abstractC18809l5;
        g gVarM91209u0 = m91209u0(abstractC18809l3, this.f95488x, this.f95458K, this.f95483s, this.f95452E, this.f95453F, this.f95475k, this.f95476l);
        InterfaceC18082r.b bVar = gVarM91209u0.f95511a;
        long j10 = gVarM91209u0.f95513c;
        boolean z11 = gVarM91209u0.f95514d;
        long jM91216B0 = gVarM91209u0.f95512b;
        int i11 = 1;
        boolean z12 = (this.f95488x.f95661b.equals(bVar) && jM91216B0 == this.f95488x.f95678s) ? false : true;
        AbstractC18809l3 abstractC18809l6 = null;
        try {
            if (gVarM91209u0.f95515e) {
                if (this.f95488x.f95664e != 1) {
                    m91255W0(4);
                }
                m91296o0(false, false, false, true);
            }
            try {
                if (z12) {
                    abstractC18809l5 = abstractC18809l3;
                    i11 = -1;
                    i10 = 4;
                    if (!abstractC18809l5.m91354u()) {
                        for (C18763c2 c18763c2M91122p = this.f95483s.m91122p(); c18763c2M91122p != null; c18763c2M91122p = c18763c2M91122p.m91017j()) {
                            if (c18763c2M91122p.f95290f.f95315a.equals(bVar)) {
                                c18763c2M91122p.f95290f = this.f95483s.m91124r(abstractC18809l5, c18763c2M91122p.f95290f);
                                c18763c2M91122p.m91008A();
                            }
                        }
                        jM91216B0 = m91216B0(bVar, jM91216B0, z11);
                    }
                } else {
                    try {
                        try {
                            i10 = 4;
                            try {
                                i11 = -1;
                                try {
                                    abstractC18809l5 = abstractC18809l3;
                                    if (!this.f95483s.m91105E(abstractC18809l3, this.f95459L, m91309y())) {
                                        m91312z0(false);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    abstractC18809l6 = abstractC18809l3;
                                    abstractC18809l4 = abstractC18809l6;
                                    C18823o2 c18823o2 = this.f95488x;
                                    AbstractC18809l3 abstractC18809l7 = c18823o2.f95660a;
                                    InterfaceC18082r.b bVar2 = c18823o2.f95661b;
                                    AbstractC18809l3 abstractC18809l8 = abstractC18809l4;
                                    m91286k1(abstractC18809l8, bVar, abstractC18809l7, bVar2, gVarM91209u0.f95516f ? jM91216B0 : -9223372036854775807L);
                                    if (z12 || j10 != this.f95488x.f95662c) {
                                        C18823o2 c18823o3 = this.f95488x;
                                        Object obj = c18823o3.f95661b.f92961a;
                                        AbstractC18809l3 abstractC18809l9 = c18823o3.f95660a;
                                        this.f95488x = m91233K(bVar, jM91216B0, j10, this.f95488x.f95663d, z12 && z10 && !abstractC18809l9.m91354u() && !abstractC18809l9.mo90918l(obj, this.f95476l).f95544f, abstractC18809l8.mo88169f(obj) == i11 ? i10 : 3);
                                    }
                                    m91298p0();
                                    m91304t0(abstractC18809l8, this.f95488x.f95660a);
                                    this.f95488x = this.f95488x.m91491j(abstractC18809l8);
                                    if (!abstractC18809l8.m91354u()) {
                                        this.f95458K = null;
                                    }
                                    m91223F(false);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                abstractC18809l6 = abstractC18809l3;
                                i11 = -1;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            abstractC18809l6 = abstractC18809l3;
                            i11 = -1;
                            i10 = 4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        abstractC18809l6 = abstractC18809l3;
                        i11 = -1;
                        i10 = 4;
                    }
                }
                C18823o2 c18823o4 = this.f95488x;
                m91286k1(abstractC18809l5, bVar, c18823o4.f95660a, c18823o4.f95661b, gVarM91209u0.f95516f ? jM91216B0 : -9223372036854775807L);
                if (z12 || j10 != this.f95488x.f95662c) {
                    C18823o2 c18823o5 = this.f95488x;
                    Object obj2 = c18823o5.f95661b.f92961a;
                    AbstractC18809l3 abstractC18809l10 = c18823o5.f95660a;
                    this.f95488x = m91233K(bVar, jM91216B0, j10, this.f95488x.f95663d, z12 && z10 && !abstractC18809l10.m91354u() && !abstractC18809l10.mo90918l(obj2, this.f95476l).f95544f, abstractC18809l5.mo88169f(obj2) == i11 ? i10 : 3);
                }
                m91298p0();
                m91304t0(abstractC18809l5, this.f95488x.f95660a);
                this.f95488x = this.f95488x.m91491j(abstractC18809l5);
                if (!abstractC18809l5.m91354u()) {
                    this.f95458K = null;
                }
                m91223F(false);
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            i11 = -1;
            i10 = 4;
            abstractC18809l4 = abstractC18809l3;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m91226G0(long j10) {
        for (InterfaceC18872z2 interfaceC18872z2 : this.f95465a) {
            if (interfaceC18872z2.getStream() != null) {
                m91228H0(interfaceC18872z2, j10);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m91227H(InterfaceC18078p interfaceC18078p) throws C18835r {
        if (this.f95483s.m91128v(interfaceC18078p)) {
            C18763c2 c18763c2M91116j = this.f95483s.m91116j();
            c18763c2M91116j.m91023p(this.f95479o.mo80500e().f95690a, this.f95488x.f95660a);
            m91278h1(c18763c2M91116j.m91021n(), c18763c2M91116j.m91022o());
            if (c18763c2M91116j == this.f95483s.m91122p()) {
                m91300q0(c18763c2M91116j.f95290f.f95316b);
                m91299q();
                C18823o2 c18823o2 = this.f95488x;
                InterfaceC18082r.b bVar = c18823o2.f95661b;
                long j10 = c18763c2M91116j.f95290f.f95316b;
                this.f95488x = m91233K(bVar, j10, c18823o2.f95662c, j10, false, 5);
            }
            m91246S();
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m91228H0(InterfaceC18872z2 interfaceC18872z2, long j10) {
        interfaceC18872z2.mo91092k();
        if (interfaceC18872z2 instanceof C20620m) {
            ((C20620m) interfaceC18872z2).m97202f0(j10);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m91229I(C18833q2 c18833q2, float f10, boolean z10, boolean z11) throws C18835r {
        if (z10) {
            if (z11) {
                this.f95489y.m91322b(1);
            }
            this.f95488x = this.f95488x.m91488g(c18833q2);
        }
        m91289l1(c18833q2.f95690a);
        for (InterfaceC18872z2 interfaceC18872z2 : this.f95465a) {
            if (interfaceC18872z2 != null) {
                interfaceC18872z2.mo77031v(f10, c18833q2.f95690a);
            }
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m91230I0(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.f95454G != z10) {
            this.f95454G = z10;
            if (!z10) {
                for (InterfaceC18872z2 interfaceC18872z2 : this.f95465a) {
                    if (!m91201P(interfaceC18872z2) && this.f95466b.remove(interfaceC18872z2)) {
                        interfaceC18872z2.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m91231J(C18833q2 c18833q2, boolean z10) throws C18835r {
        m91229I(c18833q2, c18833q2.f95690a, true, z10);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m91232J0(b bVar) throws Throwable {
        this.f95489y.m91322b(1);
        if (bVar.f95494c != -1) {
            this.f95458K = new h(new C18856v2(bVar.f95492a, bVar.f95493b), bVar.f95494c, bVar.f95495d);
        }
        m91225G(this.f95484t.m91162B(bVar.f95492a, bVar.f95493b), false);
    }

    /* JADX INFO: renamed from: K */
    public final C18823o2 m91233K(InterfaceC18082r.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        List<Metadata> list;
        C18081q0 c18081q0;
        C14588b0 c14588b0;
        this.f95461N = (!this.f95461N && j10 == this.f95488x.f95678s && bVar.equals(this.f95488x.f95661b)) ? false : true;
        m91298p0();
        C18823o2 c18823o2 = this.f95488x;
        C18081q0 c18081q1 = c18823o2.f95667h;
        C14588b0 c14588b1 = c18823o2.f95668i;
        List<Metadata> listM79719C = c18823o2.f95669j;
        if (this.f95484t.m91172s()) {
            C18763c2 c18763c2M91122p = this.f95483s.m91122p();
            C18081q0 c18081q0M91021n = c18763c2M91122p == null ? C18081q0.f92966d : c18763c2M91122p.m91021n();
            C14588b0 c14588b0M91022o = c18763c2M91122p == null ? this.f95469e : c18763c2M91122p.m91022o();
            AbstractC15407z<Metadata> abstractC15407zM91305u = m91305u(c14588b0M91022o.f79858c);
            if (c18763c2M91122p != null) {
                C18768d2 c18768d2 = c18763c2M91122p.f95290f;
                if (c18768d2.f95317c != j11) {
                    c18763c2M91122p.f95290f = c18768d2.m91054a(j11);
                }
            }
            c18081q0 = c18081q0M91021n;
            c14588b0 = c14588b0M91022o;
            list = abstractC15407zM91305u;
        } else {
            if (!bVar.equals(this.f95488x.f95661b)) {
                c18081q1 = C18081q0.f92966d;
                c14588b1 = this.f95469e;
                listM79719C = AbstractC15407z.m79719C();
            }
            list = listM79719C;
            c18081q0 = c18081q1;
            c14588b0 = c14588b1;
        }
        if (z10) {
            this.f95489y.m91325e(i10);
        }
        return this.f95488x.m91484c(bVar, j10, j11, j12, m91215B(), c18081q0, c14588b0, list);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m91234K0(boolean z10) {
        if (z10 == this.f95456I) {
            return;
        }
        this.f95456I = z10;
        C18823o2 c18823o2 = this.f95488x;
        int i10 = c18823o2.f95664e;
        if (z10 || i10 == 4 || i10 == 1) {
            this.f95488x = c18823o2.m91485d(z10);
        } else {
            this.f95472h.mo80518h(2);
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m91235L(InterfaceC18872z2 interfaceC18872z2, C18763c2 c18763c2) {
        C18763c2 c18763c2M91017j = c18763c2.m91017j();
        if (c18763c2.f95290f.f95320f && c18763c2M91017j.f95288d) {
            return (interfaceC18872z2 instanceof C20620m) || (interfaceC18872z2 instanceof C8549a) || interfaceC18872z2.mo91096x() >= c18763c2M91017j.m91020m();
        }
        return false;
    }

    /* JADX INFO: renamed from: L0 */
    public final void m91236L0(boolean z10) throws C18835r {
        this.f95448A = z10;
        m91298p0();
        if (!this.f95449B || this.f95483s.m91123q() == this.f95483s.m91122p()) {
            return;
        }
        m91312z0(true);
        m91223F(false);
    }

    /* JADX INFO: renamed from: M */
    public final boolean m91237M() {
        C18763c2 c18763c2M91123q = this.f95483s.m91123q();
        if (!c18763c2M91123q.f95288d) {
            return false;
        }
        int i10 = 0;
        while (true) {
            InterfaceC18872z2[] interfaceC18872z2Arr = this.f95465a;
            if (i10 >= interfaceC18872z2Arr.length) {
                return true;
            }
            InterfaceC18872z2 interfaceC18872z2 = interfaceC18872z2Arr[i10];
            InterfaceC18065i0 interfaceC18065i0 = c18763c2M91123q.f95287c[i10];
            if (interfaceC18872z2.getStream() != interfaceC18065i0 || (interfaceC18065i0 != null && !interfaceC18872z2.mo91091i() && !m91235L(interfaceC18872z2, c18763c2M91123q))) {
                return false;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: M0 */
    public void m91238M0(boolean z10, int i10) {
        this.f95472h.mo80516f(1, z10 ? 1 : 0, i10).mo80522a();
    }

    /* JADX INFO: renamed from: N0 */
    public final void m91239N0(boolean z10, int i10, boolean z11, int i11) throws C18835r {
        this.f95489y.m91322b(z11 ? 1 : 0);
        this.f95489y.m91323c(i11);
        this.f95488x = this.f95488x.m91486e(z10, i10);
        this.f95450C = false;
        m91269d0(z10);
        if (!m91261Z0()) {
            m91274f1();
            m91283j1();
            return;
        }
        int i12 = this.f95488x.f95664e;
        if (i12 == 3) {
            m91268c1();
            this.f95472h.mo80518h(2);
        } else if (i12 == 2) {
            this.f95472h.mo80518h(2);
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m91240O() {
        C18763c2 c18763c2M91116j = this.f95483s.m91116j();
        return (c18763c2M91116j == null || c18763c2M91116j.m91018k() == Long.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: O0 */
    public void m91241O0(C18833q2 c18833q2) {
        this.f95472h.mo80514d(4, c18833q2).mo80522a();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m91242P0(C18833q2 c18833q2) throws C18835r {
        this.f95479o.mo80501g(c18833q2);
        m91231J(this.f95479o.mo80500e(), true);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m91243Q() {
        C18763c2 c18763c2M91122p = this.f95483s.m91122p();
        long j10 = c18763c2M91122p.f95290f.f95319e;
        if (c18763c2M91122p.f95288d) {
            return j10 == -9223372036854775807L || this.f95488x.f95678s < j10 || !m91261Z0();
        }
        return false;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m91244Q0(int i10) {
        this.f95472h.mo80516f(11, i10, 0).mo80522a();
    }

    /* JADX INFO: renamed from: R0 */
    public final void m91245R0(int i10) throws C18835r {
        this.f95452E = i10;
        if (!this.f95483s.m91106F(this.f95488x.f95660a, i10)) {
            m91312z0(true);
        }
        m91223F(false);
    }

    /* JADX INFO: renamed from: S */
    public final void m91246S() {
        boolean zM91259Y0 = m91259Y0();
        this.f95451D = zM91259Y0;
        if (zM91259Y0) {
            this.f95483s.m91116j().m91012d(this.f95459L);
        }
        m91276g1();
    }

    /* JADX INFO: renamed from: S0 */
    public final void m91247S0(C18769d3 c18769d3) {
        this.f95487w = c18769d3;
    }

    /* JADX INFO: renamed from: T */
    public final void m91248T() {
        this.f95489y.m91324d(this.f95488x);
        if (this.f95489y.f95504a) {
            this.f95482r.mo91183a(this.f95489y);
            this.f95489y = new e(this.f95488x);
        }
    }

    /* JADX INFO: renamed from: T0 */
    public void m91249T0(boolean z10) {
        this.f95472h.mo80516f(12, z10 ? 1 : 0, 0).mo80522a();
    }

    /* JADX INFO: renamed from: U */
    public final boolean m91250U(long j10, long j11) {
        if (this.f95456I && this.f95455H) {
            return false;
        }
        m91308x0(j10, j11);
        return true;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m91251U0(boolean z10) throws C18835r {
        this.f95453F = z10;
        if (!this.f95483s.m91107G(this.f95488x.f95660a, z10)) {
            m91312z0(true);
        }
        m91223F(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* JADX INFO: renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m91252V(long j10, long j11) throws C18835r {
        if (this.f95480p.isEmpty() || this.f95488x.f95661b.m88221b()) {
            return;
        }
        if (this.f95461N) {
            j10--;
            this.f95461N = false;
        }
        C18823o2 c18823o2 = this.f95488x;
        int iMo88169f = c18823o2.f95660a.mo88169f(c18823o2.f95661b.f92961a);
        int iMin = Math.min(this.f95460M, this.f95480p.size());
        d dVar = iMin > 0 ? this.f95480p.get(iMin - 1) : null;
        while (dVar != null) {
            int i10 = dVar.f95501b;
            if (i10 <= iMo88169f && (i10 != iMo88169f || dVar.f95502c <= j10)) {
                break;
            }
            int i11 = iMin - 1;
            dVar = i11 > 0 ? this.f95480p.get(iMin - 2) : null;
            iMin = i11;
        }
        if (iMin < this.f95480p.size()) {
            d dVar2 = this.f95480p.get(iMin);
            while (dVar2 != null && dVar2.f95503d != null) {
                int i12 = dVar2.f95501b;
                if (i12 >= iMo88169f && (i12 != iMo88169f || dVar2.f95502c > j10)) {
                    break;
                }
                iMin++;
                dVar2 = iMin < this.f95480p.size() ? this.f95480p.get(iMin) : null;
            }
            while (dVar2 != null && dVar2.f95503d != null && dVar2.f95501b == iMo88169f) {
                long j12 = dVar2.f95502c;
                if (j12 <= j10 || j12 > j11) {
                    break;
                }
                try {
                    m91222E0(dVar2.f95500a);
                    if (dVar2.f95500a.m91591b() || dVar2.f95500a.m91599j()) {
                        this.f95480p.remove(iMin);
                    } else {
                        iMin++;
                    }
                    dVar2 = iMin < this.f95480p.size() ? this.f95480p.get(iMin) : null;
                } catch (Throwable th2) {
                    if (dVar2.f95500a.m91591b() || dVar2.f95500a.m91599j()) {
                        this.f95480p.remove(iMin);
                    }
                    throw th2;
                }
            }
            this.f95460M = iMin;
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final void m91253V0(InterfaceC18069k0 interfaceC18069k0) throws Throwable {
        this.f95489y.m91322b(1);
        m91225G(this.f95484t.m91163C(interfaceC18069k0), false);
    }

    /* JADX INFO: renamed from: W */
    public final void m91254W() throws C18835r {
        C18768d2 c18768d2M91121o;
        this.f95483s.m91130x(this.f95459L);
        if (this.f95483s.m91103C() && (c18768d2M91121o = this.f95483s.m91121o(this.f95459L, this.f95488x)) != null) {
            C18763c2 c18763c2M91113g = this.f95483s.m91113g(this.f95467c, this.f95468d, this.f95470f.mo91332e(), this.f95484t, c18768d2M91121o, this.f95469e);
            c18763c2M91113g.f95285a.mo88022p(this, c18768d2M91121o.f95316b);
            if (this.f95483s.m91122p() == c18763c2M91113g) {
                m91300q0(c18768d2M91121o.f95316b);
            }
            m91223F(false);
        }
        if (!this.f95451D) {
            m91246S();
        } else {
            this.f95451D = m91240O();
            m91276g1();
        }
    }

    /* JADX INFO: renamed from: W0 */
    public final void m91255W0(int i10) {
        C18823o2 c18823o2 = this.f95488x;
        if (c18823o2.f95664e != i10) {
            if (i10 != 2) {
                this.f95464Q = -9223372036854775807L;
            }
            this.f95488x = c18823o2.m91489h(i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX INFO: renamed from: X */
    public final void m91256X() throws C18835r {
        boolean z10;
        boolean z11 = false;
        while (m91257X0()) {
            if (z11) {
                m91248T();
            }
            C18763c2 c18763c2 = (C18763c2) C15678a.m80393e(this.f95483s.m91108b());
            if (this.f95488x.f95661b.f92961a.equals(c18763c2.f95290f.f95315a.f92961a)) {
                InterfaceC18082r.b bVar = this.f95488x.f95661b;
                if (bVar.f92962b == -1) {
                    InterfaceC18082r.b bVar2 = c18763c2.f95290f.f95315a;
                    if (bVar2.f92962b != -1 || bVar.f92965e == bVar2.f92965e) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            C18768d2 c18768d2 = c18763c2.f95290f;
            InterfaceC18082r.b bVar3 = c18768d2.f95315a;
            long j10 = c18768d2.f95316b;
            this.f95488x = m91233K(bVar3, j10, c18768d2.f95317c, j10, !z10, 0);
            m91298p0();
            m91283j1();
            z11 = true;
        }
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m91257X0() {
        C18763c2 c18763c2M91122p;
        C18763c2 c18763c2M91017j;
        return m91261Z0() && !this.f95449B && (c18763c2M91122p = this.f95483s.m91122p()) != null && (c18763c2M91017j = c18763c2M91122p.m91017j()) != null && this.f95459L >= c18763c2M91017j.m91020m() && c18763c2M91017j.f95291g;
    }

    /* JADX INFO: renamed from: Y */
    public final void m91258Y() {
        C18763c2 c18763c2M91123q = this.f95483s.m91123q();
        if (c18763c2M91123q != null) {
            int i10 = 0;
            if (c18763c2M91123q.m91017j() == null || this.f95449B) {
                if (!c18763c2M91123q.f95290f.f95323i && !this.f95449B) {
                    return;
                }
                while (true) {
                    InterfaceC18872z2[] interfaceC18872z2Arr = this.f95465a;
                    if (i10 >= interfaceC18872z2Arr.length) {
                        return;
                    }
                    InterfaceC18872z2 interfaceC18872z2 = interfaceC18872z2Arr[i10];
                    InterfaceC18065i0 interfaceC18065i0 = c18763c2M91123q.f95287c[i10];
                    if (interfaceC18065i0 != null && interfaceC18872z2.getStream() == interfaceC18065i0 && interfaceC18872z2.mo91091i()) {
                        long j10 = c18763c2M91123q.f95290f.f95319e;
                        m91228H0(interfaceC18872z2, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : c18763c2M91123q.m91019l() + c18763c2M91123q.f95290f.f95319e);
                    }
                    i10++;
                }
            } else if (m91237M() && (c18763c2M91123q.m91017j().f95288d || this.f95459L >= c18763c2M91123q.m91017j().m91020m())) {
                C14588b0 c14588b0M91022o = c18763c2M91123q.m91022o();
                C18763c2 c18763c2M91109c = this.f95483s.m91109c();
                C14588b0 c14588b0M91022o2 = c18763c2M91109c.m91022o();
                AbstractC18809l3 abstractC18809l3 = this.f95488x.f95660a;
                m91286k1(abstractC18809l3, c18763c2M91109c.f95290f.f95315a, abstractC18809l3, c18763c2M91123q.f95290f.f95315a, -9223372036854775807L);
                if (c18763c2M91109c.f95288d && c18763c2M91109c.f95285a.mo88013g() != -9223372036854775807L) {
                    m91226G0(c18763c2M91109c.m91020m());
                    return;
                }
                for (int i11 = 0; i11 < this.f95465a.length; i11++) {
                    boolean zM75941c = c14588b0M91022o.m75941c(i11);
                    boolean zM75941c2 = c14588b0M91022o2.m75941c(i11);
                    if (zM75941c && !this.f95465a[i11].mo91094r()) {
                        boolean z10 = this.f95467c[i11].mo90930f() == -2;
                        C18759b3 c18759b3 = c14588b0M91022o.f79857b[i11];
                        C18759b3 c18759b4 = c14588b0M91022o2.f79857b[i11];
                        if (!zM75941c2 || !c18759b4.equals(c18759b3) || z10) {
                            m91228H0(this.f95465a[i11], c18763c2M91109c.m91020m());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m91259Y0() {
        if (!m91240O()) {
            return false;
        }
        C18763c2 c18763c2M91116j = this.f95483s.m91116j();
        long jM91217C = m91217C(c18763c2M91116j.m91018k());
        C18763c2 c18763c2M91122p = this.f95483s.m91122p();
        long j10 = this.f95459L;
        return this.f95470f.mo91335h(c18763c2M91116j == c18763c2M91122p ? c18763c2M91116j.m91031y(j10) : c18763c2M91116j.m91031y(j10) - c18763c2M91116j.f95290f.f95316b, jM91217C, this.f95479o.mo80500e().f95690a);
    }

    /* JADX INFO: renamed from: Z */
    public final void m91260Z() throws C18835r {
        C18763c2 c18763c2M91123q = this.f95483s.m91123q();
        if (c18763c2M91123q == null || this.f95483s.m91122p() == c18763c2M91123q || c18763c2M91123q.f95291g || !m91291m0()) {
            return;
        }
        m91299q();
    }

    /* JADX INFO: renamed from: Z0 */
    public final boolean m91261Z0() {
        C18823o2 c18823o2 = this.f95488x;
        return c18823o2.f95671l && c18823o2.f95672m == 0;
    }

    @Override // id.AbstractC14586a0.a
    /* JADX INFO: renamed from: a */
    public void mo75938a() {
        this.f95472h.mo80518h(10);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m91262a0() throws Throwable {
        m91225G(this.f95484t.m91167i(), true);
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m91263a1(boolean z10) {
        if (this.f95457J == 0) {
            return m91243Q();
        }
        if (!z10) {
            return false;
        }
        C18823o2 c18823o2 = this.f95488x;
        if (!c18823o2.f95666g) {
            return true;
        }
        long jMo91192b = m91265b1(c18823o2.f95660a, this.f95483s.m91122p().f95290f.f95315a) ? this.f95485u.mo91192b() : -9223372036854775807L;
        C18763c2 c18763c2M91116j = this.f95483s.m91116j();
        return (c18763c2M91116j.m91024q() && c18763c2M91116j.f95290f.f95323i) || (c18763c2M91116j.f95290f.f95315a.m88221b() && !c18763c2M91116j.f95288d) || this.f95470f.mo91331d(m91215B(), this.f95479o.mo80500e().f95690a, this.f95450C, jMo91192b);
    }

    @Override // p640tb.C18793i2.d
    /* JADX INFO: renamed from: b */
    public void mo91182b() {
        this.f95472h.mo80518h(22);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m91264b0(c cVar) throws Throwable {
        this.f95489y.m91322b(1);
        m91225G(this.f95484t.m91174u(cVar.f95496a, cVar.f95497b, cVar.f95498c, cVar.f95499d), false);
    }

    /* JADX INFO: renamed from: b1 */
    public final boolean m91265b1(AbstractC18809l3 abstractC18809l3, InterfaceC18082r.b bVar) {
        if (!bVar.m88221b() && !abstractC18809l3.m91354u()) {
            abstractC18809l3.m91353r(abstractC18809l3.mo90918l(bVar.f92961a, this.f95476l).f95541c, this.f95475k);
            if (this.f95475k.m91386g()) {
                AbstractC18809l3.d dVar = this.f95475k;
                if (dVar.f95562i && dVar.f95559f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p640tb.C18852u2.a
    /* JADX INFO: renamed from: c */
    public synchronized void mo91266c(C18852u2 c18852u2) {
        if (!this.f95490z && this.f95473i.isAlive()) {
            this.f95472h.mo80514d(14, c18852u2).mo80522a();
            return;
        }
        C15710s.m80717i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        c18852u2.m91600k(false);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m91267c0() {
        for (C18763c2 c18763c2M91122p = this.f95483s.m91122p(); c18763c2M91122p != null; c18763c2M91122p = c18763c2M91122p.m91017j()) {
            for (InterfaceC14603q interfaceC14603q : c18763c2M91122p.m91022o().f79858c) {
                if (interfaceC14603q != null) {
                    interfaceC14603q.m76067g();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c1 */
    public final void m91268c1() throws C18835r {
        this.f95450C = false;
        this.f95479o.m91392f();
        for (InterfaceC18872z2 interfaceC18872z2 : this.f95465a) {
            if (m91201P(interfaceC18872z2)) {
                interfaceC18872z2.start();
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m91269d0(boolean z10) {
        for (C18763c2 c18763c2M91122p = this.f95483s.m91122p(); c18763c2M91122p != null; c18763c2M91122p = c18763c2M91122p.m91017j()) {
            for (InterfaceC14603q interfaceC14603q : c18763c2M91122p.m91022o().f79858c) {
                if (interfaceC14603q != null) {
                    interfaceC14603q.m76068i(z10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d1 */
    public void m91270d1() {
        this.f95472h.mo80511a(6).mo80522a();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m91271e0() {
        for (C18763c2 c18763c2M91122p = this.f95483s.m91122p(); c18763c2M91122p != null; c18763c2M91122p = c18763c2M91122p.m91017j()) {
            for (InterfaceC14603q interfaceC14603q : c18763c2M91122p.m91022o().f79858c) {
                if (interfaceC14603q != null) {
                    interfaceC14603q.m76069l();
                }
            }
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m91272e1(boolean z10, boolean z11) {
        m91296o0(z10 || !this.f95454G, false, true, false);
        this.f95489y.m91322b(z11 ? 1 : 0);
        this.f95470f.mo91333f();
        m91255W0(1);
    }

    @Override // p603rc.InterfaceC18067j0.a
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void mo88012f(InterfaceC18078p interfaceC18078p) {
        this.f95472h.mo80514d(9, interfaceC18078p).mo80522a();
    }

    /* JADX INFO: renamed from: f1 */
    public final void m91274f1() throws C18835r {
        this.f95479o.m91393h();
        for (InterfaceC18872z2 interfaceC18872z2 : this.f95465a) {
            if (m91201P(interfaceC18872z2)) {
                m91302s(interfaceC18872z2);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m91275g0() {
        this.f95472h.mo80511a(0).mo80522a();
    }

    /* JADX INFO: renamed from: g1 */
    public final void m91276g1() {
        C18763c2 c18763c2M91116j = this.f95483s.m91116j();
        boolean z10 = this.f95451D || (c18763c2M91116j != null && c18763c2M91116j.f95285a.mo88008b());
        C18823o2 c18823o2 = this.f95488x;
        if (z10 != c18823o2.f95666g) {
            this.f95488x = c18823o2.m91482a(z10);
        }
    }

    @Override // p603rc.InterfaceC18078p.a
    /* JADX INFO: renamed from: h */
    public void mo88014h(InterfaceC18078p interfaceC18078p) {
        this.f95472h.mo80514d(8, interfaceC18078p).mo80522a();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m91277h0() {
        this.f95489y.m91322b(1);
        m91296o0(false, false, false, true);
        this.f95470f.mo91330c();
        m91255W0(this.f95488x.f95660a.m91354u() ? 4 : 2);
        this.f95484t.m91175v(this.f95471g.mo79157a());
        this.f95472h.mo80518h(2);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m91278h1(C18081q0 c18081q0, C14588b0 c14588b0) {
        this.f95470f.mo91336i(this.f95465a, c18081q0, c14588b0.f79858c);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        C18763c2 c18763c2M91123q;
        int i10;
        int i11 = 1000;
        try {
            switch (message.what) {
                case 0:
                    m91277h0();
                    break;
                case 1:
                    m91239N0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m91295o();
                    break;
                case 3:
                    m91214A0((h) message.obj);
                    break;
                case 4:
                    m91242P0((C18833q2) message.obj);
                    break;
                case 5:
                    m91247S0((C18769d3) message.obj);
                    break;
                case 6:
                    m91272e1(false, true);
                    break;
                case 7:
                    m91282j0();
                    return true;
                case 8:
                    m91227H((InterfaceC18078p) message.obj);
                    break;
                case 9:
                    m91219D((InterfaceC18078p) message.obj);
                    break;
                case 10:
                    m91294n0();
                    break;
                case 11:
                    m91245R0(message.arg1);
                    break;
                case 12:
                    m91251U0(message.arg1 != 0);
                    break;
                case 13:
                    m91230I0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m91220D0((C18852u2) message.obj);
                    break;
                case 15:
                    m91224F0((C18852u2) message.obj);
                    break;
                case 16:
                    m91231J((C18833q2) message.obj, false);
                    break;
                case 17:
                    m91232J0((b) message.obj);
                    break;
                case 18:
                    m91281j((b) message.obj, message.arg1);
                    break;
                case 19:
                    m91264b0((c) message.obj);
                    break;
                case 20:
                    m91285k0(message.arg1, message.arg2, (InterfaceC18069k0) message.obj);
                    break;
                case 21:
                    m91253V0((InterfaceC18069k0) message.obj);
                    break;
                case 22:
                    m91262a0();
                    break;
                case 23:
                    m91236L0(message.arg1 != 0);
                    break;
                case 24:
                    m91234K0(message.arg1 == 1);
                    break;
                case 25:
                    m91287l();
                    break;
                default:
                    return false;
            }
        } catch (InterfaceC8538d.a e10) {
            m91221E(e10, e10.f41842a);
        } catch (C15318o e11) {
            m91221E(e11, e11.f82788a);
        } catch (C18798j2 e12) {
            int i12 = e12.f95418b;
            if (i12 == 1) {
                i10 = e12.f95417a ? 3001 : 3003;
            } else {
                if (i12 == 4) {
                    i10 = e12.f95417a ? 3002 : VoiceErrorCode.LLM_RATE_LIMITED;
                }
                m91221E(e12, i11);
            }
            i11 = i10;
            m91221E(e12, i11);
        } catch (IOException e13) {
            m91221E(e13, 2000);
        } catch (RuntimeException e14) {
            C18835r c18835rM91516j = C18835r.m91516j(e14, ((e14 instanceof IllegalStateException) || (e14 instanceof IllegalArgumentException)) ? 1004 : 1000);
            C15710s.m80712d("ExoPlayerImplInternal", "Playback error", c18835rM91516j);
            m91272e1(true, false);
            this.f95488x = this.f95488x.m91487f(c18835rM91516j);
        } catch (C18835r e15) {
            e = e15;
            if (e.f95702d == 1 && (c18763c2M91123q = this.f95483s.m91123q()) != null) {
                e = e.m91518f(c18763c2M91123q.f95290f.f95315a);
            }
            if (e.f95708j && this.f95462O == null) {
                C15710s.m80718j("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f95462O = e;
                InterfaceC15706o interfaceC15706o = this.f95472h;
                interfaceC15706o.mo80521k(interfaceC15706o.mo80514d(25, e));
            } else {
                C18835r c18835r = this.f95462O;
                if (c18835r != null) {
                    c18835r.addSuppressed(e);
                    e = this.f95462O;
                }
                C15710s.m80712d("ExoPlayerImplInternal", "Playback error", e);
                m91272e1(true, false);
                this.f95488x = this.f95488x.m91487f(e);
            }
        }
        m91248T();
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public synchronized boolean m91279i0() {
        if (!this.f95490z && this.f95473i.isAlive()) {
            this.f95472h.mo80518h(7);
            m91292m1(new InterfaceC14897t() { // from class: tb.i1
                @Override // p416jg.InterfaceC14897t
                public final Object get() {
                    return Boolean.valueOf(this.f95384a.f95490z);
                }
            }, this.f95486v);
            return this.f95490z;
        }
        return true;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m91280i1() throws C18835r, IOException {
        if (this.f95488x.f95660a.m91354u() || !this.f95484t.m91172s()) {
            return;
        }
        m91254W();
        m91258Y();
        m91260Z();
        m91256X();
    }

    /* JADX INFO: renamed from: j */
    public final void m91281j(b bVar, int i10) throws Throwable {
        this.f95489y.m91322b(1);
        C18793i2 c18793i2 = this.f95484t;
        if (i10 == -1) {
            i10 = c18793i2.m91171q();
        }
        m91225G(c18793i2.m91164f(i10, bVar.f95492a, bVar.f95493b), false);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m91282j0() {
        m91296o0(true, false, true, false);
        this.f95470f.mo91334g();
        m91255W0(1);
        this.f95473i.quit();
        synchronized (this) {
            this.f95490z = true;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final void m91283j1() throws C18835r {
        C18763c2 c18763c2M91122p = this.f95483s.m91122p();
        if (c18763c2M91122p == null) {
            return;
        }
        long jMo88013g = c18763c2M91122p.f95288d ? c18763c2M91122p.f95285a.mo88013g() : -9223372036854775807L;
        if (jMo88013g != -9223372036854775807L) {
            m91300q0(jMo88013g);
            if (jMo88013g != this.f95488x.f95678s) {
                C18823o2 c18823o2 = this.f95488x;
                long j10 = jMo88013g;
                this.f95488x = m91233K(c18823o2.f95661b, j10, c18823o2.f95662c, j10, true, 5);
            }
        } else {
            long jM91394i = this.f95479o.m91394i(c18763c2M91122p != this.f95483s.m91123q());
            this.f95459L = jM91394i;
            long jM91031y = c18763c2M91122p.m91031y(jM91394i);
            m91252V(this.f95488x.f95678s, jM91031y);
            this.f95488x.f95678s = jM91031y;
        }
        this.f95488x.f95676q = this.f95483s.m91116j().m91016i();
        this.f95488x.f95677r = m91215B();
        C18823o2 c18823o3 = this.f95488x;
        if (c18823o3.f95671l && c18823o3.f95664e == 3 && m91265b1(c18823o3.f95660a, c18823o3.f95661b) && this.f95488x.f95673n.f95690a == 1.0f) {
            float fMo91191a = this.f95485u.mo91191a(m91306v(), m91215B());
            if (this.f95479o.mo80500e().f95690a != fMo91191a) {
                this.f95479o.mo80501g(this.f95488x.f95673n.m91499d(fMo91191a));
                m91229I(this.f95488x.f95673n, this.f95479o.mo80500e().f95690a, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m91284k(int i10, List<C18793i2.c> list, InterfaceC18069k0 interfaceC18069k0) {
        this.f95472h.mo80513c(18, i10, 0, new b(list, interfaceC18069k0, -1, -9223372036854775807L, null)).mo80522a();
    }

    /* JADX INFO: renamed from: k0 */
    public final void m91285k0(int i10, int i11, InterfaceC18069k0 interfaceC18069k0) throws Throwable {
        this.f95489y.m91322b(1);
        m91225G(this.f95484t.m91179z(i10, i11, interfaceC18069k0), false);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m91286k1(AbstractC18809l3 abstractC18809l3, InterfaceC18082r.b bVar, AbstractC18809l3 abstractC18809l4, InterfaceC18082r.b bVar2, long j10) {
        if (!m91265b1(abstractC18809l3, bVar)) {
            C18833q2 c18833q2 = bVar.m88221b() ? C18833q2.f95688d : this.f95488x.f95673n;
            if (this.f95479o.mo80500e().equals(c18833q2)) {
                return;
            }
            this.f95479o.mo80501g(c18833q2);
            return;
        }
        abstractC18809l3.m91353r(abstractC18809l3.mo90918l(bVar.f92961a, this.f95476l).f95541c, this.f95475k);
        this.f95485u.mo91195e((C18863x1.g) C15703m0.m80634j(this.f95475k.f95564k));
        if (j10 != -9223372036854775807L) {
            this.f95485u.mo91194d(m91307x(abstractC18809l3, bVar.f92961a, j10));
            return;
        }
        if (C15703m0.m80620c(!abstractC18809l4.m91354u() ? abstractC18809l4.m91353r(abstractC18809l4.mo90918l(bVar2.f92961a, this.f95476l).f95541c, this.f95475k).f95554a : null, this.f95475k.f95554a)) {
            return;
        }
        this.f95485u.mo91194d(-9223372036854775807L);
    }

    /* JADX INFO: renamed from: l */
    public final void m91287l() throws C18835r {
        m91312z0(true);
    }

    /* JADX INFO: renamed from: l0 */
    public void m91288l0(int i10, int i11, InterfaceC18069k0 interfaceC18069k0) {
        this.f95472h.mo80513c(20, i10, i11, interfaceC18069k0).mo80522a();
    }

    /* JADX INFO: renamed from: l1 */
    public final void m91289l1(float f10) {
        for (C18763c2 c18763c2M91122p = this.f95483s.m91122p(); c18763c2M91122p != null; c18763c2M91122p = c18763c2M91122p.m91017j()) {
            for (InterfaceC14603q interfaceC14603q : c18763c2M91122p.m91022o().f79858c) {
                if (interfaceC14603q != null) {
                    interfaceC14603q.mo75926f(f10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m91290m(C18852u2 c18852u2) throws C18835r {
        if (c18852u2.m91599j()) {
            return;
        }
        try {
            c18852u2.m91596g().mo81523p(c18852u2.m91598i(), c18852u2.m91594e());
        } finally {
            c18852u2.m91600k(true);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m91291m0() throws C18835r {
        C18763c2 c18763c2M91123q = this.f95483s.m91123q();
        C14588b0 c14588b0M91022o = c18763c2M91123q.m91022o();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            InterfaceC18872z2[] interfaceC18872z2Arr = this.f95465a;
            if (i10 >= interfaceC18872z2Arr.length) {
                return !z10;
            }
            InterfaceC18872z2 interfaceC18872z2 = interfaceC18872z2Arr[i10];
            if (m91201P(interfaceC18872z2)) {
                boolean z11 = interfaceC18872z2.getStream() != c18763c2M91123q.f95287c[i10];
                if (!c14588b0M91022o.m75941c(i10) || z11) {
                    if (!interfaceC18872z2.mo91094r()) {
                        interfaceC18872z2.mo91078D(m91211w(c14588b0M91022o.f79858c[i10]), c18763c2M91123q.f95287c[i10], c18763c2M91123q.m91020m(), c18763c2M91123q.m91019l());
                    } else if (interfaceC18872z2.mo45233a()) {
                        m91293n(interfaceC18872z2);
                    } else {
                        z10 = true;
                    }
                }
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final synchronized void m91292m1(InterfaceC14897t<Boolean> interfaceC14897t, long j10) {
        long jMo80480a = this.f95481q.mo80480a() + j10;
        boolean z10 = false;
        while (!interfaceC14897t.get().booleanValue() && j10 > 0) {
            try {
                this.f95481q.mo80483e();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jMo80480a - this.f95481q.mo80480a();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m91293n(InterfaceC18872z2 interfaceC18872z2) throws C18835r {
        if (m91201P(interfaceC18872z2)) {
            this.f95479o.m91388a(interfaceC18872z2);
            m91302s(interfaceC18872z2);
            interfaceC18872z2.mo91090d();
            this.f95457J--;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m91294n0() throws C18835r {
        int i10;
        float f10 = this.f95479o.mo80500e().f95690a;
        C18763c2 c18763c2M91123q = this.f95483s.m91123q();
        boolean z10 = true;
        for (C18763c2 c18763c2M91122p = this.f95483s.m91122p(); c18763c2M91122p != null && c18763c2M91122p.f95288d; c18763c2M91122p = c18763c2M91122p.m91017j()) {
            C14588b0 c14588b0M91028v = c18763c2M91122p.m91028v(f10, this.f95488x.f95660a);
            if (!c14588b0M91028v.m75939a(c18763c2M91122p.m91022o())) {
                C18778f2 c18778f2 = this.f95483s;
                if (z10) {
                    C18763c2 c18763c2M91122p2 = c18778f2.m91122p();
                    boolean zM91131y = this.f95483s.m91131y(c18763c2M91122p2);
                    boolean[] zArr = new boolean[this.f95465a.length];
                    long jM91010b = c18763c2M91122p2.m91010b(c14588b0M91028v, this.f95488x.f95678s, zM91131y, zArr);
                    C18823o2 c18823o2 = this.f95488x;
                    boolean z11 = (c18823o2.f95664e == 4 || jM91010b == c18823o2.f95678s) ? false : true;
                    C18823o2 c18823o3 = this.f95488x;
                    i10 = 4;
                    this.f95488x = m91233K(c18823o3.f95661b, jM91010b, c18823o3.f95662c, c18823o3.f95663d, z11, 5);
                    if (z11) {
                        m91300q0(jM91010b);
                    }
                    boolean[] zArr2 = new boolean[this.f95465a.length];
                    int i11 = 0;
                    while (true) {
                        InterfaceC18872z2[] interfaceC18872z2Arr = this.f95465a;
                        if (i11 >= interfaceC18872z2Arr.length) {
                            break;
                        }
                        InterfaceC18872z2 interfaceC18872z2 = interfaceC18872z2Arr[i11];
                        boolean zM91201P = m91201P(interfaceC18872z2);
                        zArr2[i11] = zM91201P;
                        InterfaceC18065i0 interfaceC18065i0 = c18763c2M91122p2.f95287c[i11];
                        if (zM91201P) {
                            if (interfaceC18065i0 != interfaceC18872z2.getStream()) {
                                m91293n(interfaceC18872z2);
                            } else if (zArr[i11]) {
                                interfaceC18872z2.mo91097y(this.f95459L);
                            }
                        }
                        i11++;
                    }
                    m91301r(zArr2);
                } else {
                    i10 = 4;
                    c18778f2.m91131y(c18763c2M91122p);
                    if (c18763c2M91122p.f95288d) {
                        c18763c2M91122p.m91009a(c14588b0M91028v, Math.max(c18763c2M91122p.f95290f.f95316b, c18763c2M91122p.m91031y(this.f95459L)), false);
                    }
                }
                m91223F(true);
                if (this.f95488x.f95664e != i10) {
                    m91246S();
                    m91283j1();
                    this.f95472h.mo80518h(2);
                    return;
                }
                return;
            }
            if (c18763c2M91122p == c18763c2M91123q) {
                z10 = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019c  */
    /* JADX INFO: renamed from: o */
    public final void m91295o() throws C18835r, IOException {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        boolean zM91250U;
        boolean z13;
        long jMo80481c = this.f95481q.mo80481c();
        m91280i1();
        int i11 = this.f95488x.f95664e;
        boolean z14 = true;
        if (i11 == 1 || i11 == 4) {
            this.f95472h.mo80520j(2);
            return;
        }
        C18763c2 c18763c2M91122p = this.f95483s.m91122p();
        if (c18763c2M91122p == null) {
            m91308x0(jMo80481c, 10L);
            return;
        }
        C15699k0.m80559a("doSomeWork");
        m91283j1();
        if (c18763c2M91122p.f95288d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            c18763c2M91122p.f95285a.mo88019m(this.f95488x.f95678s - this.f95477m, this.f95478n);
            z11 = true;
            z12 = true;
            int i12 = 0;
            while (true) {
                InterfaceC18872z2[] interfaceC18872z2Arr = this.f95465a;
                if (i12 >= interfaceC18872z2Arr.length) {
                    break;
                }
                InterfaceC18872z2 interfaceC18872z2 = interfaceC18872z2Arr[i12];
                if (m91201P(interfaceC18872z2)) {
                    z13 = z14;
                    interfaceC18872z2.mo45238h(this.f95459L, jElapsedRealtime);
                    z11 = (z11 && interfaceC18872z2.mo45233a()) ? z13 : false;
                    boolean z15 = c18763c2M91122p.f95287c[i12] != interfaceC18872z2.getStream() ? z13 : false;
                    boolean z16 = (z15 || ((z15 || !interfaceC18872z2.mo91091i()) ? false : z13) || interfaceC18872z2.mo45237c() || interfaceC18872z2.mo45233a()) ? z13 : false;
                    z12 = (z12 && z16) ? z13 : false;
                    if (!z16) {
                        interfaceC18872z2.mo91093q();
                    }
                } else {
                    z13 = z14;
                }
                i12++;
                z14 = z13;
            }
            z10 = z14;
        } else {
            z10 = true;
            c18763c2M91122p.f95285a.mo88015i();
            z11 = true;
            z12 = true;
        }
        long j10 = c18763c2M91122p.f95290f.f95319e;
        boolean z17 = (z11 && c18763c2M91122p.f95288d && (j10 == -9223372036854775807L || j10 <= this.f95488x.f95678s)) ? z10 : false;
        if (z17 && this.f95449B) {
            this.f95449B = false;
            m91239N0(false, this.f95488x.f95672m, false, 5);
        }
        if (z17 && c18763c2M91122p.f95290f.f95323i) {
            m91255W0(4);
            m91274f1();
        } else if (this.f95488x.f95664e == 2 && m91263a1(z12)) {
            m91255W0(3);
            this.f95462O = null;
            if (m91261Z0()) {
                m91268c1();
            }
        } else if (this.f95488x.f95664e == 3 && (this.f95457J != 0 ? !z12 : !m91243Q())) {
            this.f95450C = m91261Z0();
            m91255W0(2);
            if (this.f95450C) {
                m91271e0();
                this.f95485u.mo91193c();
            }
            m91274f1();
        }
        if (this.f95488x.f95664e == 2) {
            int i13 = 0;
            while (true) {
                InterfaceC18872z2[] interfaceC18872z2Arr2 = this.f95465a;
                if (i13 >= interfaceC18872z2Arr2.length) {
                    break;
                }
                if (m91201P(interfaceC18872z2Arr2[i13]) && this.f95465a[i13].getStream() == c18763c2M91122p.f95287c[i13]) {
                    this.f95465a[i13].mo91093q();
                }
                i13++;
            }
            C18823o2 c18823o2 = this.f95488x;
            if (c18823o2.f95666g || c18823o2.f95677r >= 500000 || !m91240O()) {
                this.f95464Q = -9223372036854775807L;
            } else {
                long j11 = this.f95464Q;
                InterfaceC15684d interfaceC15684d = this.f95481q;
                if (j11 == -9223372036854775807L) {
                    this.f95464Q = interfaceC15684d.mo80480a();
                } else if (interfaceC15684d.mo80480a() - this.f95464Q >= 4000) {
                    C18248r0.m88772a("Playback stuck buffering and not loading");
                    return;
                }
            }
        } else {
            this.f95464Q = -9223372036854775807L;
        }
        boolean z18 = this.f95456I;
        C18823o2 c18823o3 = this.f95488x;
        if (z18 != c18823o3.f95674o) {
            this.f95488x = c18823o3.m91485d(z18);
        }
        if ((m91261Z0() && this.f95488x.f95664e == 3) || (i10 = this.f95488x.f95664e) == 2) {
            zM91250U = m91250U(jMo80481c, 10L) ^ z10;
        } else {
            if (this.f95457J == 0 || i10 == 4) {
                this.f95472h.mo80520j(2);
            } else {
                m91308x0(jMo80481c, 1000L);
            }
            zM91250U = false;
        }
        C18823o2 c18823o4 = this.f95488x;
        if (c18823o4.f95675p != zM91250U) {
            this.f95488x = c18823o4.m91490i(zM91250U);
        }
        this.f95455H = false;
        C15699k0.m80561c();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[PHI: r4 r5 r7
      0x00a3: PHI (r4v3 rc.r$b) = (r4v2 rc.r$b), (r4v8 rc.r$b) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r5v2 long) = (r5v1 long), (r5v5 long) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: o0 */
    public final void m91296o0(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        this.f95472h.mo80520j(2);
        this.f95462O = null;
        this.f95450C = false;
        this.f95479o.m91393h();
        this.f95459L = 1000000000000L;
        for (InterfaceC18872z2 interfaceC18872z2 : this.f95465a) {
            try {
                m91293n(interfaceC18872z2);
            } catch (RuntimeException | C18835r e10) {
                C15710s.m80712d("ExoPlayerImplInternal", "Disable failed.", e10);
            }
        }
        if (z10) {
            for (InterfaceC18872z2 interfaceC18872z3 : this.f95465a) {
                if (this.f95466b.remove(interfaceC18872z3)) {
                    try {
                        interfaceC18872z3.reset();
                    } catch (RuntimeException e11) {
                        C15710s.m80712d("ExoPlayerImplInternal", "Reset failed.", e11);
                    }
                }
            }
        }
        this.f95457J = 0;
        C18823o2 c18823o2 = this.f95488x;
        InterfaceC18082r.b bVar = c18823o2.f95661b;
        long jLongValue = c18823o2.f95678s;
        long j10 = (this.f95488x.f95661b.m88221b() || m91202R(this.f95488x, this.f95476l)) ? this.f95488x.f95662c : this.f95488x.f95678s;
        if (z11) {
            this.f95458K = null;
            Pair<InterfaceC18082r.b, Long> pairM91311z = m91311z(this.f95488x.f95660a);
            bVar = (InterfaceC18082r.b) pairM91311z.first;
            jLongValue = ((Long) pairM91311z.second).longValue();
            j10 = -9223372036854775807L;
            if (bVar.equals(this.f95488x.f95661b)) {
                z14 = false;
            } else {
                z14 = true;
            }
        } else {
            z14 = false;
        }
        long j11 = jLongValue;
        InterfaceC18082r.b bVar2 = bVar;
        this.f95483s.m91112f();
        this.f95451D = false;
        C18823o2 c18823o3 = this.f95488x;
        AbstractC18809l3 abstractC18809l3 = c18823o3.f95660a;
        int i10 = c18823o3.f95664e;
        C18835r c18835r = z13 ? null : c18823o3.f95665f;
        C18081q0 c18081q0 = z14 ? C18081q0.f92966d : c18823o3.f95667h;
        C14588b0 c14588b0 = z14 ? this.f95469e : c18823o3.f95668i;
        List listM79719C = z14 ? AbstractC15407z.m79719C() : c18823o3.f95669j;
        C18823o2 c18823o4 = this.f95488x;
        this.f95488x = new C18823o2(abstractC18809l3, bVar2, j10, j11, i10, c18835r, false, c18081q0, c14588b0, listM79719C, bVar2, c18823o4.f95671l, c18823o4.f95672m, c18823o4.f95673n, j11, 0L, j11, this.f95456I, false);
        if (z12) {
            this.f95484t.m91177x();
        }
    }

    @Override // p640tb.C18810m.a
    public void onPlaybackParametersChanged(C18833q2 c18833q2) {
        this.f95472h.mo80514d(16, c18833q2).mo80522a();
    }

    /* JADX INFO: renamed from: p */
    public final void m91297p(int i10, boolean z10) throws C18835r {
        InterfaceC18872z2 interfaceC18872z2 = this.f95465a[i10];
        if (m91201P(interfaceC18872z2)) {
            return;
        }
        C18763c2 c18763c2M91123q = this.f95483s.m91123q();
        boolean z11 = c18763c2M91123q == this.f95483s.m91122p();
        C14588b0 c14588b0M91022o = c18763c2M91123q.m91022o();
        C18759b3 c18759b3 = c14588b0M91022o.f79857b[i10];
        C18822o1[] c18822o1ArrM91211w = m91211w(c14588b0M91022o.f79858c[i10]);
        boolean z12 = m91261Z0() && this.f95488x.f95664e == 3;
        boolean z13 = !z10 && z12;
        this.f95457J++;
        this.f95466b.add(interfaceC18872z2);
        interfaceC18872z2.mo91077C(c18759b3, c18822o1ArrM91211w, c18763c2M91123q.f95287c[i10], this.f95459L, z13, z11, c18763c2M91123q.m91020m(), c18763c2M91123q.m91019l());
        interfaceC18872z2.mo81523p(11, new a());
        this.f95479o.m91389b(interfaceC18872z2);
        if (z12) {
            interfaceC18872z2.start();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m91298p0() {
        C18763c2 c18763c2M91122p = this.f95483s.m91122p();
        this.f95449B = c18763c2M91122p != null && c18763c2M91122p.f95290f.f95322h && this.f95448A;
    }

    /* JADX INFO: renamed from: q */
    public final void m91299q() throws C18835r {
        m91301r(new boolean[this.f95465a.length]);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m91300q0(long j10) throws C18835r {
        C18763c2 c18763c2M91122p = this.f95483s.m91122p();
        long jM91032z = c18763c2M91122p == null ? j10 + 1000000000000L : c18763c2M91122p.m91032z(j10);
        this.f95459L = jM91032z;
        this.f95479o.m91390c(jM91032z);
        for (InterfaceC18872z2 interfaceC18872z2 : this.f95465a) {
            if (m91201P(interfaceC18872z2)) {
                interfaceC18872z2.mo91097y(this.f95459L);
            }
        }
        m91267c0();
    }

    /* JADX INFO: renamed from: r */
    public final void m91301r(boolean[] zArr) throws C18835r {
        C18763c2 c18763c2M91123q = this.f95483s.m91123q();
        C14588b0 c14588b0M91022o = c18763c2M91123q.m91022o();
        for (int i10 = 0; i10 < this.f95465a.length; i10++) {
            if (!c14588b0M91022o.m75941c(i10) && this.f95466b.remove(this.f95465a[i10])) {
                this.f95465a[i10].reset();
            }
        }
        for (int i11 = 0; i11 < this.f95465a.length; i11++) {
            if (c14588b0M91022o.m75941c(i11)) {
                m91297p(i11, zArr[i11]);
            }
        }
        c18763c2M91123q.f95291g = true;
    }

    /* JADX INFO: renamed from: s */
    public final void m91302s(InterfaceC18872z2 interfaceC18872z2) throws C18835r {
        if (interfaceC18872z2.getState() == 2) {
            interfaceC18872z2.stop();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m91303t(long j10) {
        this.f95463P = j10;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m91304t0(AbstractC18809l3 abstractC18809l3, AbstractC18809l3 abstractC18809l4) {
        if (abstractC18809l3.m91354u() && abstractC18809l4.m91354u()) {
            return;
        }
        int size = this.f95480p.size() - 1;
        while (true) {
            ArrayList<d> arrayList = this.f95480p;
            if (size < 0) {
                Collections.sort(arrayList);
                return;
            }
            AbstractC18809l3 abstractC18809l5 = abstractC18809l3;
            AbstractC18809l3 abstractC18809l6 = abstractC18809l4;
            if (!m91208s0(arrayList.get(size), abstractC18809l5, abstractC18809l6, this.f95452E, this.f95453F, this.f95475k, this.f95476l)) {
                this.f95480p.get(size).f95500a.m91600k(false);
                this.f95480p.remove(size);
            }
            size--;
            abstractC18809l3 = abstractC18809l5;
            abstractC18809l4 = abstractC18809l6;
        }
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC15407z<Metadata> m91305u(InterfaceC14603q[] interfaceC14603qArr) {
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        boolean z10 = false;
        for (InterfaceC14603q interfaceC14603q : interfaceC14603qArr) {
            if (interfaceC14603q != null) {
                Metadata metadata = interfaceC14603q.mo75943a(0).f95612j;
                if (metadata == null) {
                    aVar.mo79454a(new Metadata(new Metadata.Entry[0]));
                } else {
                    aVar.mo79454a(metadata);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.m79747m() : AbstractC15407z.m79719C();
    }

    /* JADX INFO: renamed from: v */
    public final long m91306v() {
        C18823o2 c18823o2 = this.f95488x;
        return m91307x(c18823o2.f95660a, c18823o2.f95661b.f92961a, c18823o2.f95678s);
    }

    /* JADX INFO: renamed from: x */
    public final long m91307x(AbstractC18809l3 abstractC18809l3, Object obj, long j10) {
        abstractC18809l3.m91353r(abstractC18809l3.mo90918l(obj, this.f95476l).f95541c, this.f95475k);
        AbstractC18809l3.d dVar = this.f95475k;
        if (dVar.f95559f != -9223372036854775807L && dVar.m91386g()) {
            AbstractC18809l3.d dVar2 = this.f95475k;
            if (dVar2.f95562i) {
                return C15703m0.m80659v0(dVar2.m91382c() - this.f95475k.f95559f) - (j10 + this.f95476l.m91373q());
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m91308x0(long j10, long j11) {
        this.f95472h.mo80520j(2);
        this.f95472h.mo80519i(2, j10 + j11);
    }

    /* JADX INFO: renamed from: y */
    public final long m91309y() {
        C18763c2 c18763c2M91123q = this.f95483s.m91123q();
        if (c18763c2M91123q == null) {
            return 0L;
        }
        long jM91019l = c18763c2M91123q.m91019l();
        if (!c18763c2M91123q.f95288d) {
            return jM91019l;
        }
        int i10 = 0;
        while (true) {
            InterfaceC18872z2[] interfaceC18872z2Arr = this.f95465a;
            if (i10 >= interfaceC18872z2Arr.length) {
                return jM91019l;
            }
            if (m91201P(interfaceC18872z2Arr[i10]) && this.f95465a[i10].getStream() == c18763c2M91123q.f95287c[i10]) {
                long jMo91096x = this.f95465a[i10].mo91096x();
                if (jMo91096x == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM91019l = Math.max(jMo91096x, jM91019l);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m91310y0(AbstractC18809l3 abstractC18809l3, int i10, long j10) {
        this.f95472h.mo80514d(3, new h(abstractC18809l3, i10, j10)).mo80522a();
    }

    /* JADX INFO: renamed from: z */
    public final Pair<InterfaceC18082r.b, Long> m91311z(AbstractC18809l3 abstractC18809l3) {
        if (abstractC18809l3.m91354u()) {
            return Pair.create(C18823o2.m91481l(), 0L);
        }
        Pair<Object, Long> pairM91351n = abstractC18809l3.m91351n(this.f95475k, this.f95476l, abstractC18809l3.mo88168e(this.f95453F), -9223372036854775807L);
        InterfaceC18082r.b bVarM91101A = this.f95483s.m91101A(abstractC18809l3, pairM91351n.first, 0L);
        long jLongValue = ((Long) pairM91351n.second).longValue();
        if (bVarM91101A.m88221b()) {
            abstractC18809l3.mo90918l(bVarM91101A.f92961a, this.f95476l);
            jLongValue = bVarM91101A.f92963c == this.f95476l.m91370n(bVarM91101A.f92962b) ? this.f95476l.m91366j() : 0L;
        }
        return Pair.create(bVarM91101A, Long.valueOf(jLongValue));
    }

    /* JADX INFO: renamed from: z0 */
    public final void m91312z0(boolean z10) throws C18835r {
        InterfaceC18082r.b bVar = this.f95483s.m91122p().f95290f.f95315a;
        long jM91218C0 = m91218C0(bVar, this.f95488x.f95678s, true, false);
        if (jM91218C0 != this.f95488x.f95678s) {
            C18823o2 c18823o2 = this.f95488x;
            this.f95488x = m91233K(bVar, jM91218C0, c18823o2.f95662c, c18823o2.f95663d, z10, 5);
        }
    }

    /* JADX INFO: renamed from: tb.k1$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<C18793i2.c> f95492a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18069k0 f95493b;

        /* JADX INFO: renamed from: c */
        public final int f95494c;

        /* JADX INFO: renamed from: d */
        public final long f95495d;

        public b(List<C18793i2.c> list, InterfaceC18069k0 interfaceC18069k0, int i10, long j10) {
            this.f95492a = list;
            this.f95493b = interfaceC18069k0;
            this.f95494c = i10;
            this.f95495d = j10;
        }

        public /* synthetic */ b(List list, InterfaceC18069k0 interfaceC18069k0, int i10, long j10, a aVar) {
            this(list, interfaceC18069k0, i10, j10);
        }
    }
}
