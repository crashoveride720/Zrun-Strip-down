package p745y2;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.C1072a;
import com.baidu.p057b.p065d.C3573d;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15407z;
import mg.C15985a;
import p025b3.InterfaceC1496m;
import p321f3.C13527j1;
import p321f3.InterfaceC13502b0;
import p321f3.InterfaceC13503b1;
import p321f3.InterfaceC13505c0;
import p359h3.AbstractC14121e0;
import p359h3.C14123f0;
import p359h3.InterfaceC14142y;
import p384i3.InterfaceC14466d;
import p428k3.InterfaceC15225v;
import p567q2.AbstractC17569k0;
import p567q2.C17549a0;
import p567q2.C17550b;
import p567q2.C17555d0;
import p567q2.C17559f0;
import p567q2.C17590w;
import p567q2.C17593z;
import p614rp.C18248r0;
import p631t2.C18598a;
import p631t2.C18620l;
import p631t2.C18633r0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18634s;
import p671v2.C19186j;
import p771z2.C20942a4;
import p771z2.InterfaceC20937a;

/* JADX INFO: renamed from: y2.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20497t2 implements Handler.Callback, InterfaceC13502b0.a, AbstractC14121e0.b, C20486r3.d, C20458n.a, C20503u3.a, C20422h.a, InterfaceC15225v {

    /* JADX INFO: renamed from: j0 */
    public static final long f100976j0 = C18643w0.m90425h1(10000);

    /* JADX INFO: renamed from: A */
    public final boolean f100977A;

    /* JADX INFO: renamed from: B */
    public final C20422h f100978B;

    /* JADX INFO: renamed from: C */
    public C20397c4 f100979C;

    /* JADX INFO: renamed from: E */
    public C20397c4 f100981E;

    /* JADX INFO: renamed from: F */
    public boolean f100982F;

    /* JADX INFO: renamed from: G */
    public boolean f100983G;

    /* JADX INFO: renamed from: H */
    public h f100984H;

    /* JADX INFO: renamed from: I */
    public C20492s3 f100985I;

    /* JADX INFO: renamed from: J */
    public e f100986J;

    /* JADX INFO: renamed from: K */
    public boolean f100987K;

    /* JADX INFO: renamed from: L */
    public boolean f100988L;

    /* JADX INFO: renamed from: M */
    public boolean f100989M;

    /* JADX INFO: renamed from: N */
    public boolean f100990N;

    /* JADX INFO: renamed from: P */
    public boolean f100992P;

    /* JADX INFO: renamed from: Q */
    public int f100993Q;

    /* JADX INFO: renamed from: R */
    public boolean f100994R;

    /* JADX INFO: renamed from: S */
    public boolean f100995S;

    /* JADX INFO: renamed from: T */
    public boolean f100996T;

    /* JADX INFO: renamed from: U */
    public boolean f100997U;

    /* JADX INFO: renamed from: V */
    public int f100998V;

    /* JADX INFO: renamed from: W */
    public h f100999W;

    /* JADX INFO: renamed from: X */
    public long f101000X;

    /* JADX INFO: renamed from: Y */
    public long f101001Y;

    /* JADX INFO: renamed from: Z */
    public int f101002Z;

    /* JADX INFO: renamed from: a */
    public final C20528z3[] f101003a;

    /* JADX INFO: renamed from: a0 */
    public boolean f101004a0;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20518x3[] f101005b;

    /* JADX INFO: renamed from: b0 */
    public C20471p0 f101006b0;

    /* JADX INFO: renamed from: c */
    public final boolean[] f101007c;

    /* JADX INFO: renamed from: c0 */
    public long f101008c0;

    /* JADX INFO: renamed from: d */
    public final AbstractC14121e0 f101009d;

    /* JADX INFO: renamed from: e */
    public final C14123f0 f101011e;

    /* JADX INFO: renamed from: e0 */
    public InterfaceC20477q0.c f101012e0;

    /* JADX INFO: renamed from: f */
    public final InterfaceC20517x2 f101013f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC14466d f101015g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC18634s f101017h;

    /* JADX INFO: renamed from: h0 */
    public boolean f101018h0;

    /* JADX INFO: renamed from: i */
    public final C20498t3 f101019i;

    /* JADX INFO: renamed from: j */
    public final Looper f101021j;

    /* JADX INFO: renamed from: k */
    public final AbstractC17569k0.c f101022k;

    /* JADX INFO: renamed from: l */
    public final AbstractC17569k0.b f101023l;

    /* JADX INFO: renamed from: m */
    public final long f101024m;

    /* JADX INFO: renamed from: n */
    public final boolean f101025n;

    /* JADX INFO: renamed from: o */
    public final C20458n f101026o;

    /* JADX INFO: renamed from: p */
    public final ArrayList<d> f101027p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC18614i f101028q;

    /* JADX INFO: renamed from: r */
    public final f f101029r;

    /* JADX INFO: renamed from: s */
    public final C20402d3 f101030s;

    /* JADX INFO: renamed from: t */
    public final C20486r3 f101031t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC20512w2 f101032u;

    /* JADX INFO: renamed from: v */
    public final long f101033v;

    /* JADX INFO: renamed from: w */
    public final C20942a4 f101034w;

    /* JADX INFO: renamed from: x */
    public final boolean f101035x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC20937a f101036y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC18634s f101037z;

    /* JADX INFO: renamed from: g0 */
    public long f101016g0 = -9223372036854775807L;

    /* JADX INFO: renamed from: i0 */
    public float f101020i0 = 1.0f;

    /* JADX INFO: renamed from: D */
    public C20391b4 f100980D = C20391b4.f100485i;

    /* JADX INFO: renamed from: d0 */
    public long f101010d0 = -9223372036854775807L;

    /* JADX INFO: renamed from: O */
    public long f100991O = -9223372036854775807L;

    /* JADX INFO: renamed from: f0 */
    public AbstractC17569k0 f101014f0 = AbstractC17569k0.f89505a;

    /* JADX INFO: renamed from: y2.t2$a */
    public class a implements InterfaceC20513w3.a {
        public a() {
        }

        @Override // p745y2.InterfaceC20513w3.a
        /* JADX INFO: renamed from: a */
        public void mo96783a() {
            if (C20497t2.this.m96733e0() || C20497t2.this.f100997U) {
                C20497t2.this.f101017h.mo90198h(2);
            }
        }

        @Override // p745y2.InterfaceC20513w3.a
        /* JADX INFO: renamed from: b */
        public void mo96784b() {
            C20497t2.this.f100996T = true;
        }
    }

    /* JADX INFO: renamed from: y2.t2$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f101043a;

        /* JADX INFO: renamed from: b */
        public final int f101044b;

        /* JADX INFO: renamed from: c */
        public final int f101045c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC13503b1 f101046d;
    }

    /* JADX INFO: renamed from: y2.t2$d */
    public static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a */
        public final C20503u3 f101047a;

        /* JADX INFO: renamed from: b */
        public int f101048b;

        /* JADX INFO: renamed from: c */
        public long f101049c;

        /* JADX INFO: renamed from: d */
        public Object f101050d;

        public d(C20503u3 c20503u3) {
            this.f101047a = c20503u3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f101050d;
            if ((obj == null) != (dVar.f101050d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f101048b - dVar.f101048b;
            return i10 != 0 ? i10 : Long.compare(this.f101049c, dVar.f101049c);
        }

        /* JADX INFO: renamed from: b */
        public void m96790b(int i10, long j10, Object obj) {
            this.f101048b = i10;
            this.f101049c = j10;
            this.f101050d = obj;
        }
    }

    /* JADX INFO: renamed from: y2.t2$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public boolean f101051a;

        /* JADX INFO: renamed from: b */
        public C20492s3 f101052b;

        /* JADX INFO: renamed from: c */
        public int f101053c;

        /* JADX INFO: renamed from: d */
        public boolean f101054d;

        /* JADX INFO: renamed from: e */
        public int f101055e;

        public e(C20492s3 c20492s3) {
            this.f101052b = c20492s3;
        }

        /* JADX INFO: renamed from: b */
        public void m96792b(int i10) {
            this.f101051a |= i10 > 0;
            this.f101053c += i10;
        }

        /* JADX INFO: renamed from: c */
        public void m96793c(C20492s3 c20492s3) {
            this.f101051a |= this.f101052b != c20492s3;
            this.f101052b = c20492s3;
        }

        /* JADX INFO: renamed from: d */
        public void m96794d(int i10) {
            if (this.f101054d && this.f101055e != 5) {
                C18598a.m90012a(i10 == 5);
                return;
            }
            this.f101051a = true;
            this.f101054d = true;
            this.f101055e = i10;
        }
    }

    /* JADX INFO: renamed from: y2.t2$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo96453a(e eVar);
    }

    /* JADX INFO: renamed from: y2.t2$g */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13505c0.b f101056a;

        /* JADX INFO: renamed from: b */
        public final long f101057b;

        /* JADX INFO: renamed from: c */
        public final long f101058c;

        /* JADX INFO: renamed from: d */
        public final boolean f101059d;

        /* JADX INFO: renamed from: e */
        public final boolean f101060e;

        /* JADX INFO: renamed from: f */
        public final boolean f101061f;

        public g(InterfaceC13505c0.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f101056a = bVar;
            this.f101057b = j10;
            this.f101058c = j11;
            this.f101059d = z10;
            this.f101060e = z11;
            this.f101061f = z12;
        }
    }

    /* JADX INFO: renamed from: y2.t2$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final AbstractC17569k0 f101062a;

        /* JADX INFO: renamed from: b */
        public final int f101063b;

        /* JADX INFO: renamed from: c */
        public final long f101064c;

        public h(AbstractC17569k0 abstractC17569k0, int i10, long j10) {
            this.f101062a = abstractC17569k0;
            this.f101063b = i10;
            this.f101064c = j10;
        }
    }

    public C20497t2(Context context, InterfaceC20513w3[] interfaceC20513w3Arr, InterfaceC20513w3[] interfaceC20513w3Arr2, AbstractC14121e0 abstractC14121e0, C14123f0 c14123f0, InterfaceC20517x2 interfaceC20517x2, InterfaceC14466d interfaceC14466d, int i10, boolean z10, InterfaceC20937a interfaceC20937a, C20397c4 c20397c4, InterfaceC20512w2 interfaceC20512w2, long j10, boolean z11, boolean z12, Looper looper, InterfaceC18614i interfaceC18614i, f fVar, C20942a4 c20942a4, C20498t3 c20498t3, InterfaceC20477q0.c cVar, final InterfaceC15225v interfaceC15225v) {
        this.f101029r = fVar;
        this.f101009d = abstractC14121e0;
        this.f101011e = c14123f0;
        this.f101013f = interfaceC20517x2;
        this.f101015g = interfaceC14466d;
        this.f100993Q = i10;
        this.f100994R = z10;
        this.f100979C = c20397c4;
        this.f101032u = interfaceC20512w2;
        this.f101033v = j10;
        this.f101008c0 = j10;
        this.f100988L = z11;
        this.f101035x = z12;
        this.f101028q = interfaceC18614i;
        this.f101034w = c20942a4;
        this.f101012e0 = cVar;
        this.f101036y = interfaceC20937a;
        this.f101024m = interfaceC20517x2.mo96491p(c20942a4);
        this.f101025n = interfaceC20517x2.mo96490n(c20942a4);
        C20492s3 c20492s3M96613k = C20492s3.m96613k(c14123f0);
        this.f100985I = c20492s3M96613k;
        this.f100986J = new e(c20492s3M96613k);
        this.f101005b = new InterfaceC20518x3[interfaceC20513w3Arr.length];
        this.f101007c = new boolean[interfaceC20513w3Arr.length];
        InterfaceC20518x3.a aVarMo74368b = abstractC14121e0.mo74368b();
        this.f101003a = new C20528z3[interfaceC20513w3Arr.length];
        boolean z13 = false;
        for (int i11 = 0; i11 < interfaceC20513w3Arr.length; i11++) {
            interfaceC20513w3Arr[i11].mo96416C(i11, c20942a4, interfaceC18614i);
            this.f101005b[i11] = interfaceC20513w3Arr[i11].mo96445t();
            if (aVarMo74368b != null) {
                this.f101005b[i11].mo96417H(aVarMo74368b);
            }
            InterfaceC20513w3 interfaceC20513w3 = interfaceC20513w3Arr2[i11];
            if (interfaceC20513w3 != null) {
                interfaceC20513w3.mo96416C(i11, c20942a4, interfaceC18614i);
                z13 = true;
            }
            this.f101003a[i11] = new C20528z3(interfaceC20513w3Arr[i11], interfaceC20513w3Arr2[i11], i11);
        }
        this.f100977A = z13;
        this.f101026o = new C20458n(this, interfaceC18614i);
        this.f101027p = new ArrayList<>();
        this.f101022k = new AbstractC17569k0.c();
        this.f101023l = new AbstractC17569k0.b();
        abstractC14121e0.m74369d(this, interfaceC14466d);
        this.f101004a0 = true;
        InterfaceC18634s interfaceC18634sMo90080d = interfaceC18614i.mo90080d(looper, null);
        this.f101037z = interfaceC18634sMo90080d;
        this.f101030s = new C20402d3(interfaceC20937a, interfaceC18634sMo90080d, new C20384a3.a() { // from class: y2.r2
            @Override // p745y2.C20384a3.a
            /* JADX INFO: renamed from: a */
            public final C20384a3 mo96200a(C20390b3 c20390b3, long j11) {
                return this.f100916a.m96774x(c20390b3, j11);
            }
        }, cVar);
        this.f101031t = new C20486r3(this, interfaceC20937a, interfaceC18634sMo90080d, c20942a4);
        C20498t3 c20498t4 = c20498t3 == null ? new C20498t3() : c20498t3;
        this.f101019i = c20498t4;
        Looper looperM96795a = c20498t4.m96795a();
        this.f101021j = looperM96795a;
        InterfaceC18634s interfaceC18634sMo90080d2 = interfaceC18614i.mo90080d(looperM96795a, this);
        this.f101017h = interfaceC18634sMo90080d2;
        this.f100978B = new C20422h(context, looperM96795a, this);
        interfaceC18634sMo90080d2.mo90194d(35, new InterfaceC15225v() { // from class: y2.s2
            @Override // p428k3.InterfaceC15225v
            /* JADX INFO: renamed from: g */
            public final void mo78463g(long j11, long j12, C1072a c1072a, MediaFormat mediaFormat) {
                C20497t2.m96644i(this.f100945a, interfaceC15225v, j11, j12, c1072a, mediaFormat);
            }
        }).mo90204a();
    }

    /* JADX INFO: renamed from: R0 */
    public static void m96634R0(AbstractC17569k0 abstractC17569k0, d dVar, AbstractC17569k0.c cVar, AbstractC17569k0.b bVar) {
        int i10 = abstractC17569k0.m85735n(abstractC17569k0.mo72528h(dVar.f101050d, bVar).f89516c, cVar).f89551o;
        Object obj = abstractC17569k0.mo72298g(i10, bVar, true).f89515b;
        long j10 = bVar.f89517d;
        dVar.m96790b(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    /* JADX INFO: renamed from: S0 */
    public static boolean m96635S0(d dVar, AbstractC17569k0 abstractC17569k0, AbstractC17569k0 abstractC17569k1, int i10, boolean z10, AbstractC17569k0.c cVar, AbstractC17569k0.b bVar) {
        Object obj = dVar.f101050d;
        if (obj == null) {
            Pair<Object, Long> pairM96638V0 = m96638V0(abstractC17569k0, new h(dVar.f101047a.m96805g(), dVar.f101047a.m96801c(), dVar.f101047a.m96803e() == Long.MIN_VALUE ? -9223372036854775807L : C18643w0.m90371K0(dVar.f101047a.m96803e())), false, i10, z10, cVar, bVar);
            if (pairM96638V0 == null) {
                return false;
            }
            dVar.m96790b(abstractC17569k0.mo72297b(pairM96638V0.first), ((Long) pairM96638V0.second).longValue(), pairM96638V0.first);
            if (dVar.f101047a.m96803e() == Long.MIN_VALUE) {
                m96634R0(abstractC17569k0, dVar, cVar, bVar);
            }
            return true;
        }
        int iMo72297b = abstractC17569k0.mo72297b(obj);
        if (iMo72297b == -1) {
            return false;
        }
        if (dVar.f101047a.m96803e() == Long.MIN_VALUE) {
            m96634R0(abstractC17569k0, dVar, cVar, bVar);
            return true;
        }
        dVar.f101048b = iMo72297b;
        abstractC17569k1.mo72528h(dVar.f101050d, bVar);
        if (bVar.f89519f && abstractC17569k1.m85735n(bVar.f89516c, cVar).f89550n == abstractC17569k1.mo72297b(dVar.f101050d)) {
            Pair<Object, Long> pairM85733j = abstractC17569k0.m85733j(cVar, bVar, abstractC17569k0.mo72528h(dVar.f101050d, bVar).f89516c, dVar.f101049c + bVar.m85751n());
            dVar.m96790b(abstractC17569k0.mo72297b(pairM85733j.first), ((Long) pairM85733j.second).longValue(), pairM85733j.first);
        }
        return true;
    }

    /* JADX INFO: renamed from: S1 */
    public static int m96636S1(int i10, int i11) {
        if (i10 == -1) {
            return 2;
        }
        if (i11 == 2) {
            return 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: U0 */
    public static g m96637U0(AbstractC17569k0 abstractC17569k0, C20492s3 c20492s3, h hVar, C20402d3 c20402d3, int i10, boolean z10, AbstractC17569k0.c cVar, AbstractC17569k0.b bVar) {
        AbstractC17569k0 abstractC17569k1;
        AbstractC17569k0.b bVar2;
        int iMo72525a;
        long jM90438o;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        long jM85744g;
        long j10;
        int i11;
        long jLongValue;
        boolean z15;
        boolean z16;
        boolean z17;
        if (abstractC17569k0.m85736q()) {
            return new g(C20492s3.m96614l(), 0L, -9223372036854775807L, false, true, false);
        }
        InterfaceC13505c0.b bVar3 = c20492s3.f100949b;
        Object obj = bVar3.f75577a;
        boolean zM96645j0 = m96645j0(c20492s3, bVar);
        long j11 = (c20492s3.f100949b.m72295b() || zM96645j0) ? c20492s3.f100950c : c20492s3.f100966s;
        boolean z18 = false;
        int i12 = -1;
        if (hVar != null) {
            abstractC17569k1 = abstractC17569k0;
            Pair<Object, Long> pairM96638V0 = m96638V0(abstractC17569k1, hVar, true, i10, z10, cVar, bVar);
            if (pairM96638V0 == null) {
                iMo72525a = abstractC17569k1.mo72525a(z10);
                jLongValue = j11;
                z15 = false;
                z16 = false;
                z17 = true;
            } else {
                long j12 = hVar.f101064c;
                Object obj2 = pairM96638V0.first;
                if (j12 == -9223372036854775807L) {
                    iMo72525a = abstractC17569k1.mo72528h(obj2, bVar).f89516c;
                    jLongValue = j11;
                    z15 = false;
                } else {
                    jLongValue = ((Long) pairM96638V0.second).longValue();
                    obj = obj2;
                    iMo72525a = -1;
                    z15 = true;
                }
                z16 = c20492s3.f100952e == 4;
                z17 = false;
            }
            z13 = z15;
            z11 = z16;
            z12 = z17;
            bVar2 = bVar;
            i12 = -1;
            jM90438o = jLongValue;
        } else {
            abstractC17569k1 = abstractC17569k0;
            if (c20492s3.f100948a.m85736q()) {
                iMo72525a = abstractC17569k1.mo72525a(z10);
            } else if (abstractC17569k1.mo72297b(obj) == -1) {
                int iM96639W0 = m96639W0(cVar, bVar, i10, z10, obj, c20492s3.f100948a, abstractC17569k1);
                abstractC17569k1 = abstractC17569k1;
                if (iM96639W0 == -1) {
                    iM96639W0 = abstractC17569k1.mo72525a(z10);
                    z14 = true;
                } else {
                    z14 = false;
                }
                iMo72525a = iM96639W0;
                obj = obj;
                bVar2 = bVar;
                z12 = z14;
                z11 = false;
                z13 = false;
                jM90438o = j11;
            } else if (j11 == -9223372036854775807L) {
                iMo72525a = abstractC17569k1.mo72528h(obj, bVar).f89516c;
                obj = obj;
            } else if (zM96645j0) {
                c20492s3.f100948a.mo72528h(bVar3.f75577a, bVar);
                if (c20492s3.f100948a.m85735n(bVar.f89516c, cVar).f89550n == c20492s3.f100948a.mo72297b(bVar3.f75577a)) {
                    bVar2 = bVar;
                    Pair<Object, Long> pairM85733j = abstractC17569k1.m85733j(cVar, bVar2, abstractC17569k1.mo72528h(obj, bVar).f89516c, bVar.m85751n() + j11);
                    obj = pairM85733j.first;
                    i12 = -1;
                    jM90438o = ((Long) pairM85733j.second).longValue();
                } else {
                    bVar2 = bVar;
                    if (abstractC17569k1.mo72528h(obj, bVar2).f89517d != -9223372036854775807L) {
                        i12 = -1;
                        jM90438o = C18643w0.m90438o(j11, 0L, bVar2.f89517d - 1);
                        obj = obj;
                    } else {
                        i12 = -1;
                        obj = obj;
                        jM90438o = j11;
                    }
                }
                iMo72525a = i12;
                z11 = false;
                z12 = false;
                z13 = true;
            } else {
                bVar2 = bVar;
                i12 = -1;
                obj = obj;
                iMo72525a = -1;
                jM90438o = j11;
                z11 = false;
                z12 = false;
                z13 = false;
            }
            bVar2 = bVar;
            z11 = false;
            z12 = false;
            z13 = false;
            jM90438o = j11;
        }
        if (iMo72525a != i12) {
            Pair<Object, Long> pairM85733j2 = abstractC17569k1.m85733j(cVar, bVar2, iMo72525a, -9223372036854775807L);
            obj = pairM85733j2.first;
            jM85744g = ((Long) pairM85733j2.second).longValue();
            j10 = -9223372036854775807L;
        } else {
            jM85744g = jM90438o;
            j10 = jM85744g;
        }
        InterfaceC13505c0.b bVarM96353Q = c20402d3.m96353Q(abstractC17569k1, obj, jM85744g);
        int i13 = bVarM96353Q.f75581e;
        boolean z19 = i13 == i12 || ((i11 = bVar3.f75581e) != i12 && i13 >= i11);
        if (bVar3.f75577a.equals(obj) && !bVar3.m72295b() && !bVarM96353Q.m72295b() && z19) {
            z18 = true;
        }
        InterfaceC13505c0.b bVar4 = bVarM96353Q;
        boolean zM96643f0 = m96643f0(zM96645j0, bVar3, j11, bVar4, abstractC17569k1.mo72528h(obj, bVar2), j10);
        if (z18 || zM96643f0) {
            bVar4 = bVar3;
        }
        if (bVar4.m72295b()) {
            if (bVar4.equals(bVar3)) {
                jM85744g = c20492s3.f100966s;
            } else {
                abstractC17569k1.mo72528h(bVar4.f75577a, bVar2);
                jM85744g = bVar4.f75579c == bVar2.m85748k(bVar4.f75578b) ? bVar2.m85744g() : 0L;
            }
        }
        return new g(bVar4, jM85744g, j10, z11, z12, z13);
    }

    /* JADX INFO: renamed from: V0 */
    public static Pair<Object, Long> m96638V0(AbstractC17569k0 abstractC17569k0, h hVar, boolean z10, int i10, boolean z11, AbstractC17569k0.c cVar, AbstractC17569k0.b bVar) {
        int iM96639W0;
        AbstractC17569k0 abstractC17569k1 = hVar.f101062a;
        if (abstractC17569k0.m85736q()) {
            return null;
        }
        boolean zM85736q = abstractC17569k1.m85736q();
        AbstractC17569k0 abstractC17569k2 = abstractC17569k1;
        if (zM85736q) {
            abstractC17569k2 = abstractC17569k0;
        }
        try {
            Pair<Object, Long> pairM85733j = abstractC17569k2.m85733j(cVar, bVar, hVar.f101063b, hVar.f101064c);
            AbstractC17569k0 abstractC17569k3 = abstractC17569k2;
            if (abstractC17569k0.equals(abstractC17569k3)) {
                return pairM85733j;
            }
            if (abstractC17569k0.mo72297b(pairM85733j.first) != -1) {
                return (abstractC17569k3.mo72528h(pairM85733j.first, bVar).f89519f && abstractC17569k3.m85735n(bVar.f89516c, cVar).f89550n == abstractC17569k3.mo72297b(pairM85733j.first)) ? abstractC17569k0.m85733j(cVar, bVar, abstractC17569k0.mo72528h(pairM85733j.first, bVar).f89516c, hVar.f101064c) : pairM85733j;
            }
            if (z10 && (iM96639W0 = m96639W0(cVar, bVar, i10, z11, pairM85733j.first, abstractC17569k3, abstractC17569k0)) != -1) {
                return abstractC17569k0.m85733j(cVar, bVar, iM96639W0, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX INFO: renamed from: W0 */
    public static int m96639W0(AbstractC17569k0.c cVar, AbstractC17569k0.b bVar, int i10, boolean z10, Object obj, AbstractC17569k0 abstractC17569k0, AbstractC17569k0 abstractC17569k1) {
        AbstractC17569k0.b bVar2;
        Object obj2 = abstractC17569k0.m85735n(abstractC17569k0.mo72528h(obj, bVar).f89516c, cVar).f89537a;
        int i11 = 0;
        for (int i12 = 0; i12 < abstractC17569k1.mo72302p(); i12++) {
            if (abstractC17569k1.m85735n(i12, cVar).f89537a.equals(obj2)) {
                return i12;
            }
        }
        int iMo72297b = abstractC17569k0.mo72297b(obj);
        int iMo72299i = abstractC17569k0.mo72299i();
        int iM85731d = iMo72297b;
        int iMo72297b2 = -1;
        while (i11 < iMo72299i && iMo72297b2 == -1) {
            AbstractC17569k0.c cVar2 = cVar;
            bVar2 = bVar;
            int i13 = i10;
            boolean z11 = z10;
            AbstractC17569k0 abstractC17569k2 = abstractC17569k0;
            iM85731d = abstractC17569k2.m85731d(iM85731d, bVar2, cVar2, i13, z11);
            if (iM85731d == -1) {
                if (iMo72297b2 == -1) {
                    return -1;
                }
                return abstractC17569k1.m85732f(iMo72297b2, bVar2).f89516c;
            }
            iMo72297b2 = abstractC17569k1.mo72297b(abstractC17569k2.mo72300m(iM85731d));
            i11++;
            abstractC17569k0 = abstractC17569k2;
            bVar = bVar2;
            cVar = cVar2;
            i10 = i13;
            z10 = z11;
        }
        bVar2 = bVar;
        if (iMo72297b2 == -1) {
            return -1;
        }
        return abstractC17569k1.m85732f(iMo72297b2, bVar2).f89516c;
    }

    /* JADX INFO: renamed from: Y1 */
    public static int m96640Y1(int i10, int i11) {
        if (i10 == 0) {
            return 1;
        }
        if (i11 == 1) {
            return 0;
        }
        return i11;
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m96643f0(boolean z10, InterfaceC13505c0.b bVar, long j10, InterfaceC13505c0.b bVar2, AbstractC17569k0.b bVar3, long j11) {
        if (!z10 && j10 == j11 && bVar.f75577a.equals(bVar2.f75577a)) {
            if (bVar.m72295b() && bVar3.m85755r(bVar.f75578b)) {
                return (bVar3.m85745h(bVar.f75578b, bVar.f75579c) == 4 || bVar3.m85745h(bVar.f75578b, bVar.f75579c) == 2) ? false : true;
            }
            if (bVar2.m72295b() && bVar3.m85755r(bVar2.f75578b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m96644i(C20497t2 c20497t2, InterfaceC15225v interfaceC15225v, long j10, long j11, C1072a c1072a, MediaFormat mediaFormat) {
        c20497t2.getClass();
        interfaceC15225v.mo78463g(j10, j11, c1072a, mediaFormat);
        c20497t2.mo78463g(j10, j11, c1072a, mediaFormat);
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m96645j0(C20492s3 c20492s3, AbstractC17569k0.b bVar) {
        InterfaceC13505c0.b bVar2 = c20492s3.f100949b;
        AbstractC17569k0 abstractC17569k0 = c20492s3.f100948a;
        return abstractC17569k0.m85736q() || abstractC17569k0.mo72528h(bVar2.f75577a, bVar).f89519f;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m96646k(C20497t2 c20497t2, C20503u3 c20503u3) {
        c20497t2.getClass();
        try {
            c20497t2.m96777y(c20503u3);
        } catch (C20471p0 e10) {
            C18642w.m90340e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            C3573d.m15456a(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m96651A(int i10) throws C20471p0 {
        int iM96884h = this.f101003a[i10].m96884h();
        this.f101003a[i10].m96878b(this.f101026o);
        m96756q0(i10, false);
        this.f100998V -= iM96884h;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m96652A0(c cVar) throws Throwable {
        this.f100986J.m96792b(1);
        m96717Y(this.f101031t.m96594v(cVar.f101043a, cVar.f101044b, cVar.f101045c, cVar.f101046d), false);
    }

    /* JADX INFO: renamed from: A1 */
    public final void m96653A1(InterfaceC15225v interfaceC15225v) throws C20471p0 {
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96870T(interfaceC15225v);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m96654B() throws C20471p0 {
        for (int i10 = 0; i10 < this.f101003a.length; i10++) {
            m96651A(i10);
        }
        this.f101016g0 = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m96655B0() {
        for (C20384a3 c20384a3M96380u = this.f101030s.m96380u(); c20384a3M96380u != null; c20384a3M96380u = c20384a3M96380u.m96185k()) {
            for (InterfaceC14142y interfaceC14142y : c20384a3M96380u.m96190p().f77971c) {
                if (interfaceC14142y != null) {
                    interfaceC14142y.mo74343g();
                }
            }
        }
    }

    /* JADX INFO: renamed from: B1 */
    public boolean m96656B1(Object obj, long j10) {
        if (!this.f100987K && this.f101021j.getThread().isAlive()) {
            C18620l c18620l = new C18620l(this.f101028q);
            this.f101017h.mo90194d(30, new Pair(obj, c18620l)).mo90204a();
            if (j10 != -9223372036854775807L) {
                return c18620l.m90181c(j10);
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0183  */
    /* JADX WARN: Code duplicated, block: B:103:0x018c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:109:0x0199  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:134:0x013f A[EDGE_INSN: B:134:0x013f->B:84:0x013f BREAK  A[LOOP:1: B:78:0x012c->B:83:0x013c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:0x012b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0131  */
    /* JADX WARN: Code duplicated, block: B:82:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x0145  */
    /* JADX INFO: renamed from: C */
    public final void m96657C() throws C20471p0, IOException {
        boolean z10;
        boolean z11;
        long j10;
        boolean z12;
        boolean z13;
        boolean z14;
        C20492s3 c20492s3;
        int i10;
        int i11;
        C20528z3[] c20528z3Arr;
        C20492s3 c20492s4;
        long jMo90079c = this.f101028q.mo90079c();
        this.f101017h.mo90200j(2);
        m96703R1();
        int i12 = this.f100985I.f100952e;
        if (i12 == 1 || i12 == 4) {
            return;
        }
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        if (c20384a3M96380u == null) {
            m96715X0(jMo90079c);
            return;
        }
        C18633r0.m90317a("doSomeWork");
        m96713W1();
        if (c20384a3M96380u.f100460f) {
            this.f101001Y = C18643w0.m90371K0(this.f101028q.mo90077a());
            c20384a3M96380u.f100455a.mo72261m(this.f100985I.f100966s - this.f101024m, this.f101025n);
            z10 = true;
            z11 = true;
            int i13 = 0;
            while (true) {
                C20528z3[] c20528z3Arr2 = this.f101003a;
                if (i13 >= c20528z3Arr2.length) {
                    break;
                }
                C20528z3 c20528z3 = c20528z3Arr2[i13];
                if (c20528z3.m96884h() == 0) {
                    m96756q0(i13, false);
                } else {
                    c20528z3.m96859I(this.f101000X, this.f101001Y);
                    z10 = z10 && c20528z3.m96895t();
                    boolean zM96877a = c20528z3.m96877a(c20384a3M96380u);
                    m96756q0(i13, zM96877a);
                    z11 = z11 && zM96877a;
                    if (!zM96877a) {
                        m96754p0(i13);
                    }
                }
                i13++;
            }
        } else {
            c20384a3M96380u.f100455a.mo72259i();
            z10 = true;
            z11 = true;
        }
        long j11 = c20384a3M96380u.f100462h.f100479e;
        if (z10 && c20384a3M96380u.f100460f) {
            if (j11 != -9223372036854775807L) {
                j10 = -9223372036854775807L;
                if (j11 <= this.f100985I.f100966s) {
                }
                if (z12 && this.f100989M) {
                    this.f100989M = false;
                    m96755p1(false, this.f100985I.f100961n, false, 5);
                }
                if (!z12 && c20384a3M96380u.f100462h.f100484j) {
                    m96782z1(4);
                    m96692N1();
                } else if (this.f100985I.f100952e != 2 && m96677I1(z11)) {
                    m96782z1(3);
                    this.f101006b0 = null;
                    if (m96674H1()) {
                        m96721Z1(false, false);
                        this.f101026o.m96509f();
                        m96683K1();
                    }
                } else if (this.f100985I.f100952e == 3 && (this.f100998V != 0 ? !z11 : !m96740i0())) {
                    m96721Z1(m96674H1(), false);
                    m96782z1(2);
                    if (this.f100990N) {
                        m96661D0();
                        this.f101032u.mo96474c();
                    }
                    m96692N1();
                }
                if (this.f100985I.f100952e == 2) {
                    i11 = 0;
                    while (true) {
                        c20528z3Arr = this.f101003a;
                        if (i11 >= c20528z3Arr.length) {
                            break;
                        }
                        if (c20528z3Arr[i11].m96899x(c20384a3M96380u)) {
                            m96754p0(i11);
                        }
                        i11++;
                    }
                    c20492s4 = this.f100985I;
                    if (c20492s4.f100954g && c20492s4.f100965r < 500000 && m96736g0(this.f101030s.m96373n()) && m96674H1()) {
                        long j12 = this.f101010d0;
                        InterfaceC18614i interfaceC18614i = this.f101028q;
                        if (j12 == j10) {
                            this.f101010d0 = interfaceC18614i.mo90077a();
                        } else if (interfaceC18614i.mo90077a() - this.f101010d0 >= 4000) {
                            C18248r0.m88772a("Playback stuck buffering and not loading");
                            return;
                        }
                    } else {
                        this.f101010d0 = j10;
                    }
                } else {
                    this.f101010d0 = j10;
                }
                if (m96674H1() || this.f100985I.f100952e != 3) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                z14 = !this.f100997U && this.f100996T && z13;
                c20492s3 = this.f100985I;
                if (c20492s3.f100963p != z14) {
                    this.f100985I = c20492s3.m96623i(z14);
                }
                this.f100996T = false;
                if (!z14 && (i10 = this.f100985I.f100952e) != 4 && (z13 || i10 == 2 || (i10 == 3 && this.f100998V != 0))) {
                    m96715X0(jMo90079c);
                }
                C18633r0.m90318b();
            }
            j10 = -9223372036854775807L;
            z12 = true;
            if (z12) {
                this.f100989M = false;
                m96755p1(false, this.f100985I.f100961n, false, 5);
            }
            if (!z12) {
                if (this.f100985I.f100952e != 2) {
                    if (this.f100985I.f100952e == 3) {
                        m96721Z1(m96674H1(), false);
                        m96782z1(2);
                        if (this.f100990N) {
                            m96661D0();
                            this.f101032u.mo96474c();
                        }
                        m96692N1();
                    }
                } else if (this.f100985I.f100952e == 3) {
                    m96721Z1(m96674H1(), false);
                    m96782z1(2);
                    if (this.f100990N) {
                        m96661D0();
                        this.f101032u.mo96474c();
                    }
                    m96692N1();
                }
            } else if (this.f100985I.f100952e != 2) {
                if (this.f100985I.f100952e == 3) {
                    m96721Z1(m96674H1(), false);
                    m96782z1(2);
                    if (this.f100990N) {
                        m96661D0();
                        this.f101032u.mo96474c();
                    }
                    m96692N1();
                }
            } else if (this.f100985I.f100952e == 3) {
                m96721Z1(m96674H1(), false);
                m96782z1(2);
                if (this.f100990N) {
                    m96661D0();
                    this.f101032u.mo96474c();
                }
                m96692N1();
            }
            if (this.f100985I.f100952e == 2) {
                i11 = 0;
                while (true) {
                    c20528z3Arr = this.f101003a;
                    if (i11 >= c20528z3Arr.length) {
                        break;
                        break;
                    } else {
                        if (c20528z3Arr[i11].m96899x(c20384a3M96380u)) {
                            m96754p0(i11);
                        }
                        i11++;
                    }
                }
                c20492s4 = this.f100985I;
                if (c20492s4.f100954g) {
                    this.f101010d0 = j10;
                } else {
                    this.f101010d0 = j10;
                }
            } else {
                this.f101010d0 = j10;
            }
            if (m96674H1()) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (this.f100997U) {
            }
            c20492s3 = this.f100985I;
            if (c20492s3.f100963p != z14) {
                this.f100985I = c20492s3.m96623i(z14);
            }
            this.f100996T = false;
            if (!z14) {
                m96715X0(jMo90079c);
            }
            C18633r0.m90318b();
        }
        j10 = -9223372036854775807L;
        z12 = false;
        if (z12) {
            this.f100989M = false;
            m96755p1(false, this.f100985I.f100961n, false, 5);
        }
        if (!z12) {
            if (this.f100985I.f100952e != 2) {
                if (this.f100985I.f100952e == 3) {
                    m96721Z1(m96674H1(), false);
                    m96782z1(2);
                    if (this.f100990N) {
                        m96661D0();
                        this.f101032u.mo96474c();
                    }
                    m96692N1();
                }
            } else if (this.f100985I.f100952e == 3) {
                m96721Z1(m96674H1(), false);
                m96782z1(2);
                if (this.f100990N) {
                    m96661D0();
                    this.f101032u.mo96474c();
                }
                m96692N1();
            }
        } else if (this.f100985I.f100952e != 2) {
            if (this.f100985I.f100952e == 3) {
                m96721Z1(m96674H1(), false);
                m96782z1(2);
                if (this.f100990N) {
                    m96661D0();
                    this.f101032u.mo96474c();
                }
                m96692N1();
            }
        } else if (this.f100985I.f100952e == 3) {
            m96721Z1(m96674H1(), false);
            m96782z1(2);
            if (this.f100990N) {
                m96661D0();
                this.f101032u.mo96474c();
            }
            m96692N1();
        }
        if (this.f100985I.f100952e == 2) {
            i11 = 0;
            while (true) {
                c20528z3Arr = this.f101003a;
                if (i11 >= c20528z3Arr.length) {
                    break;
                    break;
                } else {
                    if (c20528z3Arr[i11].m96899x(c20384a3M96380u)) {
                        m96754p0(i11);
                    }
                    i11++;
                }
            }
            c20492s4 = this.f100985I;
            if (c20492s4.f100954g) {
                this.f101010d0 = j10;
            } else {
                this.f101010d0 = j10;
            }
        } else {
            this.f101010d0 = j10;
        }
        if (m96674H1()) {
            z13 = false;
        } else {
            z13 = false;
        }
        if (this.f100997U) {
        }
        c20492s3 = this.f100985I;
        if (c20492s3.f100963p != z14) {
            this.f100985I = c20492s3.m96623i(z14);
        }
        this.f100996T = false;
        if (!z14) {
            m96715X0(jMo90079c);
        }
        C18633r0.m90318b();
    }

    /* JADX INFO: renamed from: C0 */
    public final void m96658C0(boolean z10) {
        for (C20384a3 c20384a3M96380u = this.f101030s.m96380u(); c20384a3M96380u != null; c20384a3M96380u = c20384a3M96380u.m96185k()) {
            for (InterfaceC14142y interfaceC14142y : c20384a3M96380u.m96190p().f77971c) {
                if (interfaceC14142y != null) {
                    interfaceC14142y.mo74344i(z10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    public final void m96659C1(Object obj, C18620l c18620l) throws C20471p0 {
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96871U(obj);
        }
        int i10 = this.f100985I.f100952e;
        if (i10 == 3 || i10 == 2) {
            this.f101017h.mo90198h(2);
        }
        if (c18620l != null) {
            c18620l.m90184f();
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m96660D(C20384a3 c20384a3, int i10, boolean z10, long j10) throws C20471p0 {
        C20528z3 c20528z3 = this.f101003a[i10];
        if (c20528z3.m96900y()) {
            return;
        }
        boolean z11 = c20384a3 == this.f101030s.m96380u();
        C14123f0 c14123f0M96190p = c20384a3.m96190p();
        C20523y3 c20523y3 = c14123f0M96190p.f77970b[i10];
        InterfaceC14142y interfaceC14142y = c14123f0M96190p.f77971c[i10];
        boolean z12 = m96674H1() && this.f100985I.f100952e == 3;
        boolean z13 = !z10 && z12;
        this.f100998V++;
        c20528z3.m96881e(c20523y3, interfaceC14142y, c20384a3.f100457c[i10], this.f101000X, z13, z11, j10, c20384a3.m96187m(), c20384a3.f100462h.f100475a, this.f101026o);
        c20528z3.m96889n(11, new a(), c20384a3);
        if (z12 && z11) {
            c20528z3.m96873W();
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m96661D0() {
        for (C20384a3 c20384a3M96380u = this.f101030s.m96380u(); c20384a3M96380u != null; c20384a3M96380u = c20384a3M96380u.m96185k()) {
            for (InterfaceC14142y interfaceC14142y : c20384a3M96380u.m96190p().f77971c) {
                if (interfaceC14142y != null) {
                    interfaceC14142y.mo74345l();
                }
            }
        }
    }

    /* JADX INFO: renamed from: D1 */
    public void m96662D1(float f10) {
        this.f101017h.mo90194d(32, Float.valueOf(f10)).mo90204a();
    }

    /* JADX INFO: renamed from: E */
    public final void m96663E() throws C20471p0 {
        m96666F(new boolean[this.f101003a.length], this.f101030s.m96384y().m96188n());
    }

    @Override // p321f3.InterfaceC13500a1.a
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public void mo72256j(InterfaceC13502b0 interfaceC13502b0) {
        this.f101017h.mo90194d(9, interfaceC13502b0).mo90204a();
    }

    /* JADX INFO: renamed from: E1 */
    public final void m96665E1(float f10) throws C20471p0 {
        this.f101020i0 = f10;
        float fM96403f = f10 * this.f100978B.m96403f();
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96872V(fM96403f);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m96666F(boolean[] zArr, long j10) throws C20471p0 {
        long j11;
        C20384a3 c20384a3M96384y = this.f101030s.m96384y();
        C14123f0 c14123f0M96190p = c20384a3M96384y.m96190p();
        for (int i10 = 0; i10 < this.f101003a.length; i10++) {
            if (!c14123f0M96190p.m74380c(i10)) {
                this.f101003a[i10].m96862L();
            }
        }
        int i11 = 0;
        while (i11 < this.f101003a.length) {
            if (!c14123f0M96190p.m74380c(i11) || this.f101003a[i11].m96899x(c20384a3M96384y)) {
                j11 = j10;
            } else {
                j11 = j10;
                m96660D(c20384a3M96384y, i11, zArr[i11], j11);
            }
            i11++;
            j10 = j11;
        }
    }

    /* JADX INFO: renamed from: F0 */
    public void m96667F0() {
        this.f101017h.mo90191a(29).mo90204a();
    }

    /* JADX INFO: renamed from: F1 */
    public final boolean m96668F1() {
        C20384a3 c20384a3M96380u;
        C20384a3 c20384a3M96185k;
        return m96674H1() && !this.f100989M && (c20384a3M96380u = this.f101030s.m96380u()) != null && (c20384a3M96185k = c20384a3M96380u.m96185k()) != null && this.f101000X >= c20384a3M96185k.m96188n() && c20384a3M96185k.f100463i;
    }

    /* JADX INFO: renamed from: G */
    public void m96669G(long j10) {
        this.f101008c0 = j10;
    }

    /* JADX INFO: renamed from: G0 */
    public final void m96670G0() throws C20471p0 {
        this.f100986J.m96792b(1);
        m96694O0(false, false, false, true);
        this.f101013f.mo96493r(this.f101034w);
        m96782z1(this.f100985I.f100948a.m85736q() ? 4 : 2);
        m96707T1();
        this.f101031t.m96595w(this.f101015g.mo75704a());
        this.f101017h.mo90198h(2);
    }

    /* JADX INFO: renamed from: G1 */
    public final boolean m96671G1() {
        if (!m96736g0(this.f101030s.m96373n())) {
            return false;
        }
        C20384a3 c20384a3M96373n = this.f101030s.m96373n();
        long jM96702R = m96702R(c20384a3M96373n.m96186l());
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        long j10 = this.f101000X;
        InterfaceC20517x2.a aVar = new InterfaceC20517x2.a(this.f101034w, this.f100985I.f100948a, c20384a3M96373n.f100462h.f100475a, c20384a3M96373n == c20384a3M96380u ? c20384a3M96373n.m96173C(j10) : c20384a3M96373n.m96173C(j10) - c20384a3M96373n.f100462h.f100476b, jM96702R, this.f101026o.mo634e().f89444a, this.f100985I.f100959l, this.f100990N, m96680J1(this.f100985I.f100948a, c20384a3M96373n.f100462h.f100475a) ? this.f101032u.mo96473b() : -9223372036854775807L, this.f100991O);
        boolean zMo96487k = this.f101013f.mo96487k(aVar);
        C20384a3 c20384a3M96380u2 = this.f101030s.m96380u();
        if (zMo96487k || !c20384a3M96380u2.f100460f || jM96702R >= 500000) {
            return zMo96487k;
        }
        if (this.f101024m <= 0 && !this.f101025n) {
            return zMo96487k;
        }
        c20384a3M96380u2.f100455a.mo72261m(this.f100985I.f100966s, false);
        return this.f101013f.mo96487k(aVar);
    }

    /* JADX INFO: renamed from: H */
    public final AbstractC15407z<C17593z> m96672H(InterfaceC14142y[] interfaceC14142yArr) {
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        boolean z10 = false;
        for (InterfaceC14142y interfaceC14142y : interfaceC14142yArr) {
            if (interfaceC14142y != null) {
                C17593z c17593z = interfaceC14142y.mo72414a(0).f4701l;
                if (c17593z == null) {
                    aVar.mo79454a(new C17593z(new C17593z.a[0]));
                } else {
                    aVar.mo79454a(c17593z);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.m79747m() : AbstractC15407z.m79719C();
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m96673H0() {
        if (this.f100987K || !this.f101021j.getThread().isAlive()) {
            return true;
        }
        this.f100987K = true;
        C18620l c18620l = new C18620l(this.f101028q);
        this.f101017h.mo90194d(7, c18620l).mo90204a();
        return c18620l.m90181c(this.f101033v);
    }

    /* JADX INFO: renamed from: H1 */
    public final boolean m96674H1() {
        C20492s3 c20492s3 = this.f100985I;
        return c20492s3.f100959l && c20492s3.f100961n == 0;
    }

    /* JADX INFO: renamed from: I */
    public final long m96675I() {
        C20492s3 c20492s3 = this.f100985I;
        return m96681K(c20492s3.f100948a, c20492s3.f100949b.f75577a, c20492s3.f100966s);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m96676I0(C18620l c18620l) {
        try {
            m96694O0(true, false, true, false);
            m96679J0();
            this.f101013f.mo96486j(this.f101034w);
            this.f100978B.m96405h();
            this.f101009d.mo74373i();
            m96782z1(1);
        } finally {
            this.f101017h.mo90195e(null);
            this.f101019i.m96796b();
            c18620l.m90184f();
        }
    }

    /* JADX INFO: renamed from: I1 */
    public final boolean m96677I1(boolean z10) {
        if (this.f100998V == 0) {
            return m96740i0();
        }
        boolean z11 = false;
        if (!z10) {
            return false;
        }
        if (!this.f100985I.f100954g) {
            return true;
        }
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        long jMo96473b = m96680J1(this.f100985I.f100948a, c20384a3M96380u.f100462h.f100475a) ? this.f101032u.mo96473b() : -9223372036854775807L;
        C20384a3 c20384a3M96373n = this.f101030s.m96373n();
        boolean z12 = c20384a3M96373n.m96193s() && c20384a3M96373n.f100462h.f100484j;
        if (c20384a3M96373n.f100462h.f100475a.m72295b() && !c20384a3M96373n.f100460f) {
            z11 = true;
        }
        if (z12 || z11) {
            return true;
        }
        return this.f101013f.mo96492q(new InterfaceC20517x2.a(this.f101034w, this.f100985I.f100948a, c20384a3M96380u.f100462h.f100475a, c20384a3M96380u.m96173C(this.f101000X), m96702R(c20384a3M96373n.m96184j()), this.f101026o.mo634e().f89444a, this.f100985I.f100959l, this.f100990N, jMo96473b, this.f100991O));
    }

    /* JADX INFO: renamed from: J */
    public final long m96678J() {
        long jMin = this.f100985I.f100952e == 3 ? 1000L : f100976j0;
        for (C20528z3 c20528z3 : this.f101003a) {
            jMin = Math.min(jMin, C18643w0.m90425h1(c20528z3.m96885j(this.f101000X, this.f101001Y)));
        }
        if (!this.f100985I.m96626n()) {
            return jMin;
        }
        C20384a3 c20384a3M96185k = this.f101030s.m96380u() != null ? this.f101030s.m96380u().m96185k() : null;
        return (c20384a3M96185k == null || ((float) this.f101000X) + (((float) C18643w0.m90371K0(jMin)) * this.f100985I.f100962o.f89444a) < ((float) c20384a3M96185k.m96188n())) ? jMin : Math.min(jMin, f100976j0);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m96679J0() {
        for (int i10 = 0; i10 < this.f101003a.length; i10++) {
            this.f101005b[i10].mo96435g();
            this.f101003a[i10].m96858H();
        }
    }

    /* JADX INFO: renamed from: J1 */
    public final boolean m96680J1(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar) {
        if (!bVar.m72295b() && !abstractC17569k0.m85736q()) {
            abstractC17569k0.m85735n(abstractC17569k0.mo72528h(bVar.f75577a, this.f101023l).f89516c, this.f101022k);
            if (this.f101022k.m85763f()) {
                AbstractC17569k0.c cVar = this.f101022k;
                if (cVar.f89545i && cVar.f89542f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final long m96681K(AbstractC17569k0 abstractC17569k0, Object obj, long j10) {
        abstractC17569k0.m85735n(abstractC17569k0.mo72528h(obj, this.f101023l).f89516c, this.f101022k);
        AbstractC17569k0.c cVar = this.f101022k;
        if (cVar.f89542f != -9223372036854775807L && cVar.m85763f()) {
            AbstractC17569k0.c cVar2 = this.f101022k;
            if (cVar2.f89545i) {
                return C18643w0.m90371K0(cVar2.m85758a() - this.f101022k.f89542f) - (j10 + this.f101023l.m85751n());
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m96682K0(int i10, int i11, InterfaceC13503b1 interfaceC13503b1) throws Throwable {
        this.f100986J.m96792b(1);
        m96717Y(this.f101031t.m96578A(i10, i11, interfaceC13503b1), false);
    }

    /* JADX INFO: renamed from: K1 */
    public final void m96683K1() throws C20471p0 {
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        if (c20384a3M96380u == null) {
            return;
        }
        C14123f0 c14123f0M96190p = c20384a3M96380u.m96190p();
        for (int i10 = 0; i10 < this.f101003a.length; i10++) {
            if (c14123f0M96190p.m74380c(i10)) {
                this.f101003a[i10].m96873W();
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final long m96684L(C20384a3 c20384a3) {
        if (c20384a3 == null) {
            return 0L;
        }
        long jM96187m = c20384a3.m96187m();
        if (!c20384a3.f100460f) {
            return jM96187m;
        }
        int i10 = 0;
        while (true) {
            C20528z3[] c20528z3Arr = this.f101003a;
            if (i10 >= c20528z3Arr.length) {
                return jM96187m;
            }
            if (c20528z3Arr[i10].m96899x(c20384a3)) {
                long jM96886k = this.f101003a[i10].m96886k(c20384a3);
                if (jM96886k == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM96187m = Math.max(jM96886k, jM96187m);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m96685L0(int i10, int i11, InterfaceC13503b1 interfaceC13503b1) {
        this.f101017h.mo90193c(20, i10, i11, interfaceC13503b1).mo90204a();
    }

    /* JADX INFO: renamed from: L1 */
    public void m96686L1() {
        this.f101017h.mo90191a(6).mo90204a();
    }

    /* JADX INFO: renamed from: M */
    public final Pair<InterfaceC13505c0.b, Long> m96687M(AbstractC17569k0 abstractC17569k0) {
        if (abstractC17569k0.m85736q()) {
            return Pair.create(C20492s3.m96614l(), 0L);
        }
        Pair<Object, Long> pairM85733j = abstractC17569k0.m85733j(this.f101022k, this.f101023l, abstractC17569k0.mo72525a(this.f100994R), -9223372036854775807L);
        InterfaceC13505c0.b bVarM96353Q = this.f101030s.m96353Q(abstractC17569k0, pairM85733j.first, 0L);
        long jLongValue = ((Long) pairM85733j.second).longValue();
        if (bVarM96353Q.m72295b()) {
            abstractC17569k0.mo72528h(bVarM96353Q.f75577a, this.f101023l);
            jLongValue = bVarM96353Q.f75579c == this.f101023l.m85748k(bVarM96353Q.f75578b) ? this.f101023l.m85744g() : 0L;
        }
        return Pair.create(bVarM96353Q, Long.valueOf(jLongValue));
    }

    /* JADX INFO: renamed from: M0 */
    public final void m96688M0() throws C20471p0 {
        float f10 = this.f101026o.mo634e().f89444a;
        C20384a3 c20384a3M96384y = this.f101030s.m96384y();
        C14123f0 c14123f0 = null;
        boolean z10 = true;
        for (C20384a3 c20384a3M96380u = this.f101030s.m96380u(); c20384a3M96380u != null && c20384a3M96380u.f100460f; c20384a3M96380u = c20384a3M96380u.m96185k()) {
            C20492s3 c20492s3 = this.f100985I;
            C14123f0 c14123f0M96199z = c20384a3M96380u.m96199z(f10, c20492s3.f100948a, c20492s3.f100959l);
            if (c20384a3M96380u == this.f101030s.m96380u()) {
                c14123f0 = c14123f0M96199z;
            }
            if (!c14123f0M96199z.m74378a(c20384a3M96380u.m96190p())) {
                C20402d3 c20402d3 = this.f101030s;
                if (z10) {
                    C20384a3 c20384a3M96380u2 = c20402d3.m96380u();
                    boolean z11 = (this.f101030s.m96351N(c20384a3M96380u2) & 1) != 0;
                    boolean[] zArr = new boolean[this.f101003a.length];
                    long jM96177b = c20384a3M96380u2.m96177b((C14123f0) C18598a.m90016e(c14123f0), this.f100985I.f100966s, z11, zArr);
                    C20492s3 c20492s4 = this.f100985I;
                    boolean z12 = (c20492s4.f100952e == 4 || jM96177b == c20492s4.f100966s) ? false : true;
                    C20492s3 c20492s5 = this.f100985I;
                    this.f100985I = m96728c0(c20492s5.f100949b, jM96177b, c20492s5.f100950c, c20492s5.f100951d, z12, 5);
                    if (z12) {
                        m96700Q0(jM96177b);
                    }
                    m96780z();
                    boolean[] zArr2 = new boolean[this.f101003a.length];
                    int i10 = 0;
                    while (true) {
                        C20528z3[] c20528z3Arr = this.f101003a;
                        if (i10 >= c20528z3Arr.length) {
                            break;
                        }
                        int iM96884h = c20528z3Arr[i10].m96884h();
                        zArr2[i10] = this.f101003a[i10].m96900y();
                        this.f101003a[i10].m96852B(c20384a3M96380u2.f100457c[i10], this.f101026o, this.f101000X, zArr[i10]);
                        if (iM96884h - this.f101003a[i10].m96884h() > 0) {
                            m96756q0(i10, false);
                        }
                        this.f100998V -= iM96884h - this.f101003a[i10].m96884h();
                        i10++;
                    }
                    m96666F(zArr2, this.f101000X);
                    c20384a3M96380u2.f100463i = true;
                } else {
                    c20402d3.m96351N(c20384a3M96380u);
                    if (c20384a3M96380u.f100460f) {
                        long jMax = Math.max(c20384a3M96380u.f100462h.f100476b, c20384a3M96380u.m96173C(this.f101000X));
                        if (this.f100977A && m96768v() && this.f101030s.m96383x() == c20384a3M96380u) {
                            m96780z();
                        }
                        c20384a3M96380u.m96176a(c14123f0M96199z, jMax, false);
                    }
                }
                m96712W(true);
                if (this.f100985I.f100952e != 4) {
                    m96743k0();
                    m96713W1();
                    this.f101017h.mo90198h(2);
                    return;
                }
                return;
            }
            if (c20384a3M96380u == c20384a3M96384y) {
                z10 = false;
            }
        }
    }

    /* JADX INFO: renamed from: M1 */
    public final void m96689M1(boolean z10, boolean z11) {
        m96694O0(z10 || !this.f100995S, false, true, false);
        this.f100986J.m96792b(z11 ? 1 : 0);
        this.f101013f.mo96485i(this.f101034w);
        this.f100978B.m96411n(this.f100985I.f100959l, 1);
        m96782z1(1);
    }

    /* JADX INFO: renamed from: N */
    public Looper m96690N() {
        return this.f101021j;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m96691N0() throws C20471p0 {
        m96688M0();
        m96718Y0(true);
    }

    /* JADX INFO: renamed from: N1 */
    public final void m96692N1() throws C20471p0 {
        this.f101026o.m96510g();
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96875Y();
        }
    }

    /* JADX INFO: renamed from: O */
    public final C20397c4 m96693O(long j10) {
        C20391b4 c20391b4;
        Double d10;
        if (!this.f100982F || j10 == -9223372036854775807L || (d10 = (c20391b4 = this.f100980D).f100487b) == null || c20391b4.f100488c == null) {
            return this.f100979C;
        }
        double d11 = j10;
        double dDoubleValue = d10.doubleValue() * d11;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jM81610f = C15985a.m81610f(dDoubleValue, roundingMode);
        long jM81610f2 = C15985a.m81610f(this.f100980D.f100488c.doubleValue() * d11, roundingMode);
        C20397c4 c20397c4 = this.f100981E;
        if (c20397c4 == null || c20397c4.f100597a != jM81610f || c20397c4.f100598b != jM81610f2) {
            this.f100981E = new C20397c4(jM81610f, jM81610f2);
        }
        return this.f100981E;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0095 A[PHI: r2 r6 r8
      0x0095: PHI (r2v2 f3.c0$b) = (r2v1 f3.c0$b), (r2v12 f3.c0$b) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r6v3 long) = (r6v2 long), (r6v10 long) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r8v2 long) = (r8v1 long), (r8v7 long) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc A[PHI: r0
      0x00dc: PHI (r0v11 q2.k0) = (r0v10 q2.k0), (r0v10 q2.k0), (r0v21 q2.k0), (r0v21 q2.k0) binds: [B:31:0x00a2, B:33:0x00a6, B:35:0x00b7, B:37:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: O0 */
    public final void m96694O0(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        AbstractC17569k0 abstractC17569k0;
        InterfaceC13505c0.b bVar;
        this.f101017h.mo90200j(2);
        this.f100983G = false;
        this.f100984H = null;
        this.f101006b0 = null;
        m96721Z1(false, true);
        this.f101026o.m96510g();
        this.f101000X = 1000000000000L;
        try {
            m96654B();
        } catch (RuntimeException | C20471p0 e10) {
            C18642w.m90340e("ExoPlayerImplInternal", "Disable failed.", e10);
        }
        if (z10) {
            for (C20528z3 c20528z3 : this.f101003a) {
                try {
                    c20528z3.m96862L();
                } catch (RuntimeException e11) {
                    C18642w.m90340e("ExoPlayerImplInternal", "Reset failed.", e11);
                }
            }
        }
        this.f100998V = 0;
        C20492s3 c20492s3 = this.f100985I;
        InterfaceC13505c0.b bVar2 = c20492s3.f100949b;
        long jLongValue = c20492s3.f100966s;
        long j10 = (this.f100985I.f100949b.m72295b() || m96645j0(this.f100985I, this.f101023l)) ? this.f100985I.f100950c : this.f100985I.f100966s;
        if (z11) {
            this.f100999W = null;
            Pair<InterfaceC13505c0.b, Long> pairM96687M = m96687M(this.f100985I.f100948a);
            bVar2 = (InterfaceC13505c0.b) pairM96687M.first;
            jLongValue = ((Long) pairM96687M.second).longValue();
            j10 = -9223372036854775807L;
            z14 = bVar2.equals(this.f100985I.f100949b) ? false : true;
        }
        long j11 = jLongValue;
        long j12 = j10;
        this.f101030s.m96366g();
        this.f100992P = false;
        AbstractC17569k0 abstractC17569k0M96816E = this.f100985I.f100948a;
        if (z12 && (abstractC17569k0M96816E instanceof C20508v3)) {
            abstractC17569k0M96816E = ((C20508v3) abstractC17569k0M96816E).m96816E(this.f101031t.m96590q());
            if (bVar2.f75578b != -1) {
                abstractC17569k0M96816E.mo72528h(bVar2.f75577a, this.f101023l);
                if (abstractC17569k0M96816E.m85735n(this.f101023l.f89516c, this.f101022k).m85763f()) {
                    abstractC17569k0 = abstractC17569k0M96816E;
                    bVar = new InterfaceC13505c0.b(bVar2.f75577a, bVar2.f75580d);
                } else {
                    abstractC17569k0 = abstractC17569k0M96816E;
                    bVar = bVar2;
                }
            } else {
                abstractC17569k0 = abstractC17569k0M96816E;
                bVar = bVar2;
            }
        } else {
            abstractC17569k0 = abstractC17569k0M96816E;
            bVar = bVar2;
        }
        C20492s3 c20492s4 = this.f100985I;
        int i10 = c20492s4.f100952e;
        C20471p0 c20471p0 = z13 ? null : c20492s4.f100953f;
        C13527j1 c13527j1 = z14 ? C13527j1.f75718d : c20492s4.f100955h;
        C14123f0 c14123f0 = z14 ? this.f101011e : c20492s4.f100956i;
        List listM79719C = z14 ? AbstractC15407z.m79719C() : c20492s4.f100957j;
        C20492s3 c20492s5 = this.f100985I;
        this.f100985I = new C20492s3(abstractC17569k0, bVar, j12, j11, i10, c20471p0, false, c13527j1, c14123f0, listM79719C, bVar, c20492s5.f100959l, c20492s5.f100960m, c20492s5.f100961n, c20492s5.f100962o, j11, 0L, j11, 0L, false);
        if (z12) {
            this.f101030s.m96350M();
            this.f101031t.m96597y();
        }
    }

    /* JADX INFO: renamed from: O1 */
    public final void m96695O1() {
        C20384a3 c20384a3M96373n = this.f101030s.m96373n();
        boolean z10 = this.f100992P || (c20384a3M96373n != null && c20384a3M96373n.f100455a.mo72252b());
        C20492s3 c20492s3 = this.f100985I;
        if (z10 != c20492s3.f100954g) {
            this.f100985I = c20492s3.m96616b(z10);
        }
    }

    /* JADX INFO: renamed from: P */
    public final long m96696P() {
        if (this.f100985I.f100952e != 3 || m96674H1()) {
            return f100976j0;
        }
        return 1000L;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m96697P0() {
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        this.f100989M = c20384a3M96380u != null && c20384a3M96380u.f100462h.f100483i && this.f100988L;
    }

    /* JADX INFO: renamed from: P1 */
    public final void m96698P1(InterfaceC13505c0.b bVar, C13527j1 c13527j1, C14123f0 c14123f0) {
        C20384a3 c20384a3 = (C20384a3) C18598a.m90016e(this.f101030s.m96373n());
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        long j10 = this.f101000X;
        this.f101013f.mo96489m(new InterfaceC20517x2.a(this.f101034w, this.f100985I.f100948a, bVar, c20384a3 == c20384a3M96380u ? c20384a3.m96173C(j10) : c20384a3.m96173C(j10) - c20384a3.f100462h.f100476b, m96702R(c20384a3.m96184j()), this.f101026o.mo634e().f89444a, this.f100985I.f100959l, this.f100990N, m96680J1(this.f100985I.f100948a, c20384a3.f100462h.f100475a) ? this.f101032u.mo96473b() : -9223372036854775807L, this.f100991O), c13527j1, c14123f0.f77971c);
    }

    /* JADX INFO: renamed from: Q */
    public final long m96699Q() {
        return m96702R(this.f100985I.f100964q);
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m96700Q0(long j10) throws C20471p0 {
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        long jM96174D = c20384a3M96380u == null ? j10 + 1000000000000L : c20384a3M96380u.m96174D(j10);
        this.f101000X = jM96174D;
        this.f101026o.m96507c(jM96174D);
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96863M(c20384a3M96380u, this.f101000X);
        }
        m96655B0();
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m96701Q1(int i10, int i11, List<C17590w> list) throws Throwable {
        this.f100986J.m96792b(1);
        m96717Y(this.f101031t.m96582E(i10, i11, list), false);
    }

    /* JADX INFO: renamed from: R */
    public final long m96702R(long j10) {
        C20384a3 c20384a3M96373n = this.f101030s.m96373n();
        if (c20384a3M96373n == null) {
            return 0L;
        }
        return Math.max(0L, j10 - c20384a3M96373n.m96173C(this.f101000X));
    }

    /* JADX INFO: renamed from: R1 */
    public final void m96703R1() throws C20471p0 {
        if (this.f100985I.f100948a.m85736q() || !this.f101031t.m96592t()) {
            return;
        }
        boolean zM96760s0 = m96760s0();
        m96772w0();
        m96775x0();
        m96778y0();
        m96766u0();
        m96769v0(zM96760s0);
    }

    /* JADX INFO: renamed from: S */
    public final void m96704S(int i10) throws C20471p0 {
        C20492s3 c20492s3 = this.f100985I;
        m96711V1(c20492s3.f100959l, i10, c20492s3.f100961n, c20492s3.f100960m);
    }

    /* JADX INFO: renamed from: T */
    public final void m96705T() throws C20471p0 {
        m96665E1(this.f101020i0);
    }

    /* JADX INFO: renamed from: T0 */
    public final void m96706T0(AbstractC17569k0 abstractC17569k0, AbstractC17569k0 abstractC17569k1) {
        if (abstractC17569k0.m85736q() && abstractC17569k1.m85736q()) {
            return;
        }
        int size = this.f101027p.size() - 1;
        while (true) {
            ArrayList<d> arrayList = this.f101027p;
            if (size < 0) {
                Collections.sort(arrayList);
                return;
            }
            AbstractC17569k0 abstractC17569k2 = abstractC17569k0;
            AbstractC17569k0 abstractC17569k3 = abstractC17569k1;
            if (!m96635S0(arrayList.get(size), abstractC17569k2, abstractC17569k3, this.f100993Q, this.f100994R, this.f101022k, this.f101023l)) {
                this.f101027p.get(size).f101047a.m96808j(false);
                this.f101027p.remove(size);
            }
            size--;
            abstractC17569k0 = abstractC17569k2;
            abstractC17569k1 = abstractC17569k3;
        }
    }

    /* JADX INFO: renamed from: T1 */
    public final void m96707T1() throws C20471p0 {
        C20492s3 c20492s3 = this.f100985I;
        m96709U1(c20492s3.f100959l, c20492s3.f100961n, c20492s3.f100960m);
    }

    /* JADX INFO: renamed from: U */
    public final void m96708U(InterfaceC13502b0 interfaceC13502b0) {
        boolean zM96344F = this.f101030s.m96344F(interfaceC13502b0);
        C20402d3 c20402d3 = this.f101030s;
        if (zM96344F) {
            c20402d3.m96348K(this.f101000X);
            m96743k0();
        } else if (c20402d3.m96345G(interfaceC13502b0)) {
            m96745l0();
        }
    }

    /* JADX INFO: renamed from: U1 */
    public final void m96709U1(boolean z10, int i10, int i11) throws C20471p0 {
        m96711V1(z10, this.f100978B.m96411n(z10, this.f100985I.f100952e), i10, i11);
    }

    /* JADX INFO: renamed from: V */
    public final void m96710V(IOException iOException, int i10) {
        C20471p0 c20471p0M96541e = C20471p0.m96541e(iOException, i10);
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        if (c20384a3M96380u != null) {
            c20471p0M96541e = c20471p0M96541e.m96544c(c20384a3M96380u.f100462h.f100475a);
        }
        C18642w.m90340e("ExoPlayerImplInternal", "Playback error", c20471p0M96541e);
        m96689M1(false, false);
        this.f100985I = this.f100985I.m96620f(c20471p0M96541e);
    }

    /* JADX INFO: renamed from: V1 */
    public final void m96711V1(boolean z10, int i10, int i11, int i12) throws C20471p0 {
        boolean z11 = z10 && i10 != -1;
        int iM96636S1 = m96636S1(i10, i12);
        int iM96640Y1 = m96640Y1(i10, i11);
        C20492s3 c20492s3 = this.f100985I;
        if (c20492s3.f100959l == z11 && c20492s3.f100961n == iM96640Y1 && c20492s3.f100960m == iM96636S1) {
            return;
        }
        this.f100985I = c20492s3.m96619e(z11, iM96636S1, iM96640Y1);
        m96721Z1(false, false);
        m96658C0(z11);
        if (!m96674H1()) {
            m96692N1();
            m96713W1();
            C20492s3 c20492s4 = this.f100985I;
            if (c20492s4.f100963p) {
                this.f100985I = c20492s4.m96623i(false);
            }
            this.f101030s.m96348K(this.f101000X);
            return;
        }
        int i13 = this.f100985I.f100952e;
        if (i13 == 3) {
            this.f101026o.m96509f();
            m96683K1();
            this.f101017h.mo90198h(2);
        } else if (i13 == 2) {
            this.f101017h.mo90198h(2);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m96712W(boolean z10) {
        C20384a3 c20384a3M96373n = this.f101030s.m96373n();
        InterfaceC13505c0.b bVar = c20384a3M96373n == null ? this.f100985I.f100949b : c20384a3M96373n.f100462h.f100475a;
        boolean zEquals = this.f100985I.f100958k.equals(bVar);
        if (!zEquals) {
            this.f100985I = this.f100985I.m96617c(bVar);
        }
        C20492s3 c20492s3 = this.f100985I;
        c20492s3.f100964q = c20384a3M96373n == null ? c20492s3.f100966s : c20384a3M96373n.m96184j();
        this.f100985I.f100965r = m96699Q();
        if ((!zEquals || z10) && c20384a3M96373n != null && c20384a3M96373n.f100460f) {
            m96698P1(c20384a3M96373n.f100462h.f100475a, c20384a3M96373n.m96189o(), c20384a3M96373n.m96190p());
        }
    }

    /* JADX INFO: renamed from: W1 */
    public final void m96713W1() throws C20471p0 {
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        if (c20384a3M96380u == null) {
            return;
        }
        long jMo72258g = c20384a3M96380u.f100460f ? c20384a3M96380u.f100455a.mo72258g() : -9223372036854775807L;
        if (jMo72258g != -9223372036854775807L) {
            if (!c20384a3M96380u.m96193s()) {
                this.f101030s.m96351N(c20384a3M96380u);
                m96712W(false);
                m96743k0();
            }
            m96700Q0(jMo72258g);
            if (jMo72258g != this.f100985I.f100966s) {
                C20492s3 c20492s3 = this.f100985I;
                long j10 = jMo72258g;
                this.f100985I = m96728c0(c20492s3.f100949b, j10, c20492s3.f100950c, j10, true, 5);
            }
        } else {
            long jM96511h = this.f101026o.m96511h(c20384a3M96380u != this.f101030s.m96384y());
            this.f101000X = jM96511h;
            long jM96173C = c20384a3M96380u.m96173C(jM96511h);
            m96758r0(this.f100985I.f100966s, jM96173C);
            if (this.f101026o.mo622G()) {
                boolean z10 = !this.f100986J.f101054d;
                C20492s3 c20492s4 = this.f100985I;
                this.f100985I = m96728c0(c20492s4.f100949b, jM96173C, c20492s4.f100950c, jM96173C, z10, 6);
            } else {
                this.f100985I.m96627o(jM96173C);
            }
        }
        this.f100985I.f100964q = this.f101030s.m96373n().m96184j();
        this.f100985I.f100965r = m96699Q();
        C20492s3 c20492s5 = this.f100985I;
        if (c20492s5.f100959l && c20492s5.f100952e == 3 && m96680J1(c20492s5.f100948a, c20492s5.f100949b) && this.f100985I.f100962o.f89444a == 1.0f) {
            float fMo96472a = this.f101032u.mo96472a(m96675I(), this.f100985I.f100965r);
            if (this.f101026o.mo634e().f89444a != fMo96472a) {
                m96742j1(this.f100985I.f100962o.m85651b(fMo96472a));
                m96722a0(this.f100985I.f100962o, this.f101026o.mo634e().f89444a, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m96714X(C20384a3 c20384a3) throws C20471p0 {
        if (!c20384a3.f100460f) {
            float f10 = this.f101026o.mo634e().f89444a;
            C20492s3 c20492s3 = this.f100985I;
            c20384a3.m96191q(f10, c20492s3.f100948a, c20492s3.f100959l);
        }
        m96698P1(c20384a3.f100462h.f100475a, c20384a3.m96189o(), c20384a3.m96190p());
        if (c20384a3 == this.f101030s.m96380u()) {
            m96700Q0(c20384a3.f100462h.f100476b);
            m96663E();
            c20384a3.f100463i = true;
            C20492s3 c20492s4 = this.f100985I;
            InterfaceC13505c0.b bVar = c20492s4.f100949b;
            long j10 = c20384a3.f100462h.f100476b;
            this.f100985I = m96728c0(bVar, j10, c20492s4.f100950c, j10, false, 5);
        }
        m96743k0();
    }

    /* JADX INFO: renamed from: X0 */
    public final void m96715X0(long j10) {
        this.f101017h.mo90199i(2, j10 + (m96733e0() ? m96678J() : m96696P()));
    }

    /* JADX INFO: renamed from: X1 */
    public final void m96716X1(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar, AbstractC17569k0 abstractC17569k1, InterfaceC13505c0.b bVar2, long j10, boolean z10) throws C20471p0 {
        if (!m96680J1(abstractC17569k0, bVar)) {
            C17559f0 c17559f0 = bVar.m72295b() ? C17559f0.f89441d : this.f100985I.f100962o;
            if (this.f101026o.mo634e().equals(c17559f0)) {
                return;
            }
            m96742j1(c17559f0);
            m96722a0(this.f100985I.f100962o, c17559f0.f89444a, false, false);
            return;
        }
        abstractC17569k0.m85735n(abstractC17569k0.mo72528h(bVar.f75577a, this.f101023l).f89516c, this.f101022k);
        this.f101032u.mo96476e((C17590w.g) C18643w0.m90423h(this.f101022k.f89546j));
        if (j10 != -9223372036854775807L) {
            this.f101032u.mo96475d(m96681K(abstractC17569k0, bVar.f75577a, j10));
            return;
        }
        if (!Objects.equals(!abstractC17569k1.m85736q() ? abstractC17569k1.m85735n(abstractC17569k1.mo72528h(bVar2.f75577a, this.f101023l).f89516c, this.f101022k).f89537a : null, this.f101022k.f89537a) || z10) {
            this.f101032u.mo96475d(-9223372036854775807L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01db  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:116:0x0205  */
    /* JADX WARN: Code duplicated, block: B:118:0x020b  */
    /* JADX WARN: Code duplicated, block: B:122:0x022c  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [long] */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r21v1, types: [long] */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6, types: [long] */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [y2.t2] */
    /* JADX WARN: Type inference failed for: r5v3, types: [long] */
    /* JADX WARN: Type inference failed for: r5v7, types: [long] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX INFO: renamed from: Y */
    public final void m96717Y(AbstractC17569k0 abstractC17569k0, boolean z10) throws Throwable {
        InterfaceC13505c0.b bVar;
        boolean z11;
        boolean z12;
        ?? r21;
        int i10;
        ?? r12;
        long j10;
        InterfaceC13505c0.b bVar2;
        Object obj;
        ?? r10;
        int i11;
        ?? r22;
        int i12;
        ?? r23;
        boolean z13;
        AbstractC17569k0 abstractC17569k1 = abstractC17569k0;
        g gVarM96637U0 = m96637U0(abstractC17569k1, this.f100985I, this.f100999W, this.f101030s, this.f100993Q, this.f100994R, this.f101022k, this.f101023l);
        InterfaceC13505c0.b bVar3 = gVarM96637U0.f101056a;
        ?? r13 = gVarM96637U0.f101058c;
        boolean z14 = gVarM96637U0.f101059d;
        long jM96723a1 = gVarM96637U0.f101057b;
        boolean z15 = (this.f100985I.f100949b.equals(bVar3) && jM96723a1 == this.f100985I.f100966s) ? false : true;
        int i13 = 4;
        try {
            if (gVarM96637U0.f101060e) {
                if (this.f100985I.f100952e != 1) {
                    m96782z1(4);
                }
                m96694O0(false, false, false, true);
            }
            for (C20528z3 c20528z3 : this.f101003a) {
                try {
                    c20528z3.m96869S(abstractC17569k1);
                } catch (Throwable th2) {
                    th = th2;
                    bVar = bVar3;
                    z12 = false;
                    z11 = true;
                    i10 = -1;
                    r12 = z12;
                    r21 = r13;
                    C20492s3 c20492s3 = this.f100985I;
                    AbstractC17569k0 abstractC17569k2 = c20492s3.f100948a;
                    InterfaceC13505c0.b bVar4 = c20492s3.f100949b;
                    if (gVarM96637U0.f101061f) {
                        j10 = jM96723a1;
                    } else {
                        j10 = -9223372036854775807L;
                    }
                    bVar2 = bVar;
                    m96716X1(abstractC17569k1, bVar2, abstractC17569k2, bVar4, j10, false);
                    if (z15 || r21 != this.f100985I.f100950c) {
                        C20492s3 c20492s4 = this.f100985I;
                        obj = c20492s4.f100949b.f75577a;
                        AbstractC17569k0 abstractC17569k3 = c20492s4.f100948a;
                        if (z15 || !z10 || abstractC17569k3.m85736q() || abstractC17569k3.mo72528h(obj, this.f101023l).f89519f) {
                            r10 = r12;
                        } else {
                            r10 = z11;
                        }
                        long j11 = this.f100985I.f100951d;
                        if (abstractC17569k1.mo72297b(obj) == i10) {
                            i11 = i13;
                        } else {
                            i11 = 3;
                        }
                        this.f100985I = m96728c0(bVar2, jM96723a1, r21, j11, r10, i11);
                    }
                    m96697P0();
                    m96706T0(abstractC17569k1, this.f100985I.f100948a);
                    this.f100985I = this.f100985I.m96624j(abstractC17569k1);
                    if (!abstractC17569k1.m85736q()) {
                        this.f100999W = null;
                    }
                    m96712W(r12);
                    this.f101017h.mo90198h(2);
                    throw th;
                }
            }
            try {
                if (z15) {
                    i12 = 2;
                    i13 = 4;
                    ?? r24 = r13;
                    z13 = false;
                    z13 = false;
                    z11 = true;
                    i10 = -1;
                    r23 = r24;
                    if (!abstractC17569k1.m85736q()) {
                        for (C20384a3 c20384a3M96380u = this.f101030s.m96380u(); c20384a3M96380u != null; c20384a3M96380u = c20384a3M96380u.m96185k()) {
                            if (c20384a3M96380u.f100462h.f100475a.equals(bVar3)) {
                                c20384a3M96380u.f100462h = this.f101030s.m96385z(abstractC17569k1, c20384a3M96380u.f100462h);
                                c20384a3M96380u.m96175E();
                            }
                        }
                        jM96723a1 = m96723a1(bVar3, jM96723a1, z14);
                        r23 = r24;
                    }
                } else {
                    try {
                        long jM96684L = 0;
                        long jM96684L2 = this.f101030s.m96384y() == null ? 0L : m96684L(this.f101030s.m96384y());
                        if (m96768v() && this.f101030s.m96383x() != null) {
                            jM96684L = m96684L(this.f101030s.m96383x());
                        }
                        try {
                            try {
                                i12 = 2;
                                z11 = true;
                                i13 = 4;
                                ?? r25 = r13;
                                r13 = 0;
                                z13 = false;
                                z13 = false;
                                z13 = false;
                                i10 = -1;
                                try {
                                    int iM96359W = this.f101030s.m96359W(abstractC17569k0, this.f101000X, jM96684L2, jM96684L);
                                    abstractC17569k1 = abstractC17569k0;
                                    if ((iM96359W & 1) != 0) {
                                        m96718Y0(false);
                                        r23 = r25;
                                    } else {
                                        r23 = r25;
                                        if ((iM96359W & 2) != 0) {
                                            m96780z();
                                            r23 = r25;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    abstractC17569k1 = abstractC17569k0;
                                    r22 = r25;
                                    abstractC17569k1 = abstractC17569k1;
                                    bVar = bVar3;
                                    r12 = r13;
                                    r21 = r22;
                                    C20492s3 c20492s5 = this.f100985I;
                                    AbstractC17569k0 abstractC17569k4 = c20492s5.f100948a;
                                    InterfaceC13505c0.b bVar5 = c20492s5.f100949b;
                                    if (gVarM96637U0.f101061f) {
                                        j10 = jM96723a1;
                                    } else {
                                        j10 = -9223372036854775807L;
                                    }
                                    bVar2 = bVar;
                                    m96716X1(abstractC17569k1, bVar2, abstractC17569k4, bVar5, j10, false);
                                    if (z15) {
                                        C20492s3 c20492s6 = this.f100985I;
                                        obj = c20492s6.f100949b.f75577a;
                                        AbstractC17569k0 abstractC17569k5 = c20492s6.f100948a;
                                        if (z15) {
                                            r10 = r12;
                                        } else {
                                            r10 = r12;
                                        }
                                        long j12 = this.f100985I.f100951d;
                                        if (abstractC17569k1.mo72297b(obj) == i10) {
                                            i11 = i13;
                                        } else {
                                            i11 = 3;
                                        }
                                        this.f100985I = m96728c0(bVar2, jM96723a1, r21, j12, r10, i11);
                                    } else {
                                        C20492s3 c20492s7 = this.f100985I;
                                        obj = c20492s7.f100949b.f75577a;
                                        AbstractC17569k0 abstractC17569k6 = c20492s7.f100948a;
                                        if (z15) {
                                            r10 = r12;
                                        } else {
                                            r10 = r12;
                                        }
                                        long j13 = this.f100985I.f100951d;
                                        if (abstractC17569k1.mo72297b(obj) == i10) {
                                            i11 = i13;
                                        } else {
                                            i11 = 3;
                                        }
                                        this.f100985I = m96728c0(bVar2, jM96723a1, r21, j13, r10, i11);
                                    }
                                    m96697P0();
                                    m96706T0(abstractC17569k1, this.f100985I.f100948a);
                                    this.f100985I = this.f100985I.m96624j(abstractC17569k1);
                                    if (!abstractC17569k1.m85736q()) {
                                        this.f100999W = null;
                                    }
                                    m96712W(r12);
                                    this.f101017h.mo90198h(2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                abstractC17569k1 = abstractC17569k0;
                                i13 = 4;
                                r22 = r13;
                                r13 = 0;
                                z11 = true;
                                i10 = -1;
                                abstractC17569k1 = abstractC17569k1;
                                bVar = bVar3;
                                r12 = r13;
                                r21 = r22;
                                C20492s3 c20492s8 = this.f100985I;
                                AbstractC17569k0 abstractC17569k7 = c20492s8.f100948a;
                                InterfaceC13505c0.b bVar6 = c20492s8.f100949b;
                                if (gVarM96637U0.f101061f) {
                                    j10 = jM96723a1;
                                } else {
                                    j10 = -9223372036854775807L;
                                }
                                bVar2 = bVar;
                                m96716X1(abstractC17569k1, bVar2, abstractC17569k7, bVar6, j10, false);
                                if (z15) {
                                    C20492s3 c20492s9 = this.f100985I;
                                    obj = c20492s9.f100949b.f75577a;
                                    AbstractC17569k0 abstractC17569k8 = c20492s9.f100948a;
                                    if (z15) {
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                    }
                                    long j14 = this.f100985I.f100951d;
                                    if (abstractC17569k1.mo72297b(obj) == i10) {
                                        i11 = i13;
                                    } else {
                                        i11 = 3;
                                    }
                                    this.f100985I = m96728c0(bVar2, jM96723a1, r21, j14, r10, i11);
                                } else {
                                    C20492s3 c20492s10 = this.f100985I;
                                    obj = c20492s10.f100949b.f75577a;
                                    AbstractC17569k0 abstractC17569k9 = c20492s10.f100948a;
                                    if (z15) {
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                    }
                                    long j15 = this.f100985I.f100951d;
                                    if (abstractC17569k1.mo72297b(obj) == i10) {
                                        i11 = i13;
                                    } else {
                                        i11 = 3;
                                    }
                                    this.f100985I = m96728c0(bVar2, jM96723a1, r21, j15, r10, i11);
                                }
                                m96697P0();
                                m96706T0(abstractC17569k1, this.f100985I.f100948a);
                                this.f100985I = this.f100985I.m96624j(abstractC17569k1);
                                if (!abstractC17569k1.m85736q()) {
                                    this.f100999W = null;
                                }
                                m96712W(r12);
                                this.f101017h.mo90198h(2);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            abstractC17569k1 = abstractC17569k0;
                            i13 = 4;
                            r22 = r13;
                            r13 = 0;
                            z11 = true;
                            i10 = -1;
                            abstractC17569k1 = abstractC17569k1;
                            bVar = bVar3;
                            r12 = r13;
                            r21 = r22;
                            C20492s3 c20492s11 = this.f100985I;
                            AbstractC17569k0 abstractC17569k10 = c20492s11.f100948a;
                            InterfaceC13505c0.b bVar7 = c20492s11.f100949b;
                            if (gVarM96637U0.f101061f) {
                                j10 = jM96723a1;
                            } else {
                                j10 = -9223372036854775807L;
                            }
                            bVar2 = bVar;
                            m96716X1(abstractC17569k1, bVar2, abstractC17569k10, bVar7, j10, false);
                            if (z15) {
                                C20492s3 c20492s12 = this.f100985I;
                                obj = c20492s12.f100949b.f75577a;
                                AbstractC17569k0 abstractC17569k11 = c20492s12.f100948a;
                                if (z15) {
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                }
                                long j16 = this.f100985I.f100951d;
                                if (abstractC17569k1.mo72297b(obj) == i10) {
                                    i11 = i13;
                                } else {
                                    i11 = 3;
                                }
                                this.f100985I = m96728c0(bVar2, jM96723a1, r21, j16, r10, i11);
                            } else {
                                C20492s3 c20492s13 = this.f100985I;
                                obj = c20492s13.f100949b.f75577a;
                                AbstractC17569k0 abstractC17569k12 = c20492s13.f100948a;
                                if (z15) {
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                }
                                long j17 = this.f100985I.f100951d;
                                if (abstractC17569k1.mo72297b(obj) == i10) {
                                    i11 = i13;
                                } else {
                                    i11 = 3;
                                }
                                this.f100985I = m96728c0(bVar2, jM96723a1, r21, j17, r10, i11);
                            }
                            m96697P0();
                            m96706T0(abstractC17569k1, this.f100985I.f100948a);
                            this.f100985I = this.f100985I.m96624j(abstractC17569k1);
                            if (!abstractC17569k1.m85736q()) {
                                this.f100999W = null;
                            }
                            m96712W(r12);
                            this.f101017h.mo90198h(2);
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                C20492s3 c20492s14 = this.f100985I;
                m96716X1(abstractC17569k1, bVar3, c20492s14.f100948a, c20492s14.f100949b, gVarM96637U0.f101061f ? jM96723a1 : -9223372036854775807L, false);
                AbstractC17569k0 abstractC17569k13 = abstractC17569k1;
                if (z15 || r23 != this.f100985I.f100950c) {
                    C20492s3 c20492s15 = this.f100985I;
                    Object obj2 = c20492s15.f100949b.f75577a;
                    AbstractC17569k0 abstractC17569k14 = c20492s15.f100948a;
                    this.f100985I = m96728c0(bVar3, jM96723a1, r23, this.f100985I.f100951d, (!z15 || !z10 || abstractC17569k14.m85736q() || abstractC17569k14.mo72528h(obj2, this.f101023l).f89519f) ? z13 : z11, abstractC17569k13.mo72297b(obj2) == i10 ? i13 : 3);
                }
                m96697P0();
                m96706T0(abstractC17569k13, this.f100985I.f100948a);
                this.f100985I = this.f100985I.m96624j(abstractC17569k13);
                if (!abstractC17569k13.m85736q()) {
                    this.f100999W = null;
                }
                m96712W(z13);
                this.f101017h.mo90198h(i12);
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            bVar = bVar3;
            z11 = true;
            z12 = false;
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m96718Y0(boolean z10) throws C20471p0 {
        InterfaceC13505c0.b bVar = this.f101030s.m96380u().f100462h.f100475a;
        long jM96726b1 = m96726b1(bVar, this.f100985I.f100966s, true, false);
        if (jM96726b1 != this.f100985I.f100966s) {
            C20492s3 c20492s3 = this.f100985I;
            this.f100985I = m96728c0(bVar, jM96726b1, c20492s3.f100950c, c20492s3.f100951d, z10, 5);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m96719Z(InterfaceC13502b0 interfaceC13502b0) throws C20471p0 {
        boolean zM96344F = this.f101030s.m96344F(interfaceC13502b0);
        C20402d3 c20402d3 = this.f101030s;
        if (zM96344F) {
            m96714X((C20384a3) C18598a.m90016e(c20402d3.m96373n()));
            return;
        }
        C20384a3 c20384a3M96381v = c20402d3.m96381v(interfaceC13502b0);
        if (c20384a3M96381v != null) {
            C18598a.m90018g(!c20384a3M96381v.f100460f);
            float f10 = this.f101026o.mo634e().f89444a;
            C20492s3 c20492s3 = this.f100985I;
            c20384a3M96381v.m96191q(f10, c20492s3.f100948a, c20492s3.f100959l);
            if (this.f101030s.m96345G(interfaceC13502b0)) {
                m96745l0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00aa A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #3 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:35:0x00b7, B:37:0x00bb, B:38:0x00be, B:40:0x00c5, B:42:0x00cd, B:44:0x00d5, B:48:0x00dd, B:50:0x00ed, B:52:0x00fd, B:58:0x010a), top: B:97:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7 A[Catch: all -> 0x00ad, TRY_ENTER, TryCatch #3 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:35:0x00b7, B:37:0x00bb, B:38:0x00be, B:40:0x00c5, B:42:0x00cd, B:44:0x00d5, B:48:0x00dd, B:50:0x00ed, B:52:0x00fd, B:58:0x010a), top: B:97:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb A[Catch: all -> 0x00ad, TryCatch #3 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:35:0x00b7, B:37:0x00bb, B:38:0x00be, B:40:0x00c5, B:42:0x00cd, B:44:0x00d5, B:48:0x00dd, B:50:0x00ed, B:52:0x00fd, B:58:0x010a), top: B:97:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[Catch: all -> 0x00ad, TryCatch #3 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:35:0x00b7, B:37:0x00bb, B:38:0x00be, B:40:0x00c5, B:42:0x00cd, B:44:0x00d5, B:48:0x00dd, B:50:0x00ed, B:52:0x00fd, B:58:0x010a), top: B:97:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd A[Catch: all -> 0x00ad, TryCatch #3 {all -> 0x00ad, blocks: (B:26:0x00a0, B:28:0x00aa, B:35:0x00b7, B:37:0x00bb, B:38:0x00be, B:40:0x00c5, B:42:0x00cd, B:44:0x00d5, B:48:0x00dd, B:50:0x00ed, B:52:0x00fd, B:58:0x010a), top: B:97:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
    /* JADX WARN: Code duplicated, block: B:66:0x0124  */
    /* JADX WARN: Code duplicated, block: B:71:0x012e  */
    /* JADX INFO: renamed from: Z0 */
    public final void m96720Z0(h hVar, boolean z10) throws Throwable {
        long jLongValue;
        InterfaceC13505c0.b bVarM96353Q;
        long j10;
        boolean z11;
        long j11;
        long j12;
        C20492s3 c20492s3;
        long jMo72262o;
        boolean z12;
        long jM96723a1;
        InterfaceC13505c0.b bVar;
        long j13;
        InterfaceC13505c0.b bVar2;
        long j14;
        C20384a3 c20384a3M96380u;
        C20492s3 c20492s4;
        int i10;
        int i11;
        long j15;
        C20497t2 c20497t2 = this;
        c20497t2.f100986J.m96792b(z10 ? 1 : 0);
        if (c20497t2.f100983G) {
            c20497t2.f100984H = hVar;
            return;
        }
        Pair<Object, Long> pairM96638V0 = m96638V0(c20497t2.f100985I.f100948a, hVar, true, c20497t2.f100993Q, c20497t2.f100994R, c20497t2.f101022k, c20497t2.f101023l);
        try {
            if (pairM96638V0 != null) {
                Object obj = pairM96638V0.first;
                jLongValue = ((Long) pairM96638V0.second).longValue();
                long j16 = hVar.f101064c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                bVarM96353Q = c20497t2.f101030s.m96353Q(c20497t2.f100985I.f100948a, obj, jLongValue);
                if (bVarM96353Q.m72295b()) {
                    c20497t2.f100985I.f100948a.mo72528h(bVarM96353Q.f75577a, c20497t2.f101023l);
                    jLongValue = c20497t2.f101023l.m85748k(bVarM96353Q.f75578b) == bVarM96353Q.f75579c ? c20497t2.f101023l.m85744g() : 0L;
                    z11 = true;
                    j11 = j16;
                } else {
                    j10 = 0;
                    z11 = hVar.f101064c == -9223372036854775807L;
                    j11 = j16;
                }
                if (c20497t2.f100985I.f100948a.m85736q()) {
                    c20492s3 = c20497t2.f100985I;
                    if (pairM96638V0 == null) {
                        if (c20492s3.f100952e != 1) {
                            c20497t2.m96782z1(4);
                        }
                        c20497t2.m96694O0(false, true, false, true);
                    } else {
                        if (bVarM96353Q.equals(c20492s3.f100949b)) {
                            c20384a3M96380u = c20497t2.f101030s.m96380u();
                            if (c20384a3M96380u == null && c20384a3M96380u.f100460f && jLongValue != j10) {
                                jMo72262o = c20384a3M96380u.f100455a.mo72262o(jLongValue, c20497t2.m96693O(c20497t2.f101022k.f89549m));
                            } else {
                                jMo72262o = jLongValue;
                            }
                            if (C18643w0.m90425h1(jMo72262o) != C18643w0.m90425h1(c20497t2.f100985I.f100966s) && ((i10 = (c20492s4 = c20497t2.f100985I).f100952e) == 2 || i10 == 3)) {
                                j14 = c20492s4.f100966s;
                                bVar2 = bVarM96353Q;
                                i11 = 2;
                                j15 = j14;
                            }
                        } else {
                            jMo72262o = jLongValue;
                        }
                        try {
                            c20497t2.f100983G = c20497t2.f100982F;
                            if (c20497t2.f100985I.f100952e == 4) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            jM96723a1 = c20497t2.m96723a1(bVarM96353Q, jMo72262o, z12);
                            z11 |= jLongValue != jM96723a1;
                            try {
                                C20492s3 c20492s5 = c20497t2.f100985I;
                                bVar = bVarM96353Q;
                                try {
                                    AbstractC17569k0 abstractC17569k0 = c20492s5.f100948a;
                                    j13 = j11;
                                    try {
                                        c20497t2.m96716X1(abstractC17569k0, bVar, abstractC17569k0, c20492s5.f100949b, j13, true);
                                        bVar2 = bVar;
                                        j11 = j13;
                                        j14 = jM96723a1;
                                        i11 = 2;
                                        j15 = j14;
                                        c20497t2 = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bVarM96353Q = bVar;
                                        j11 = j13;
                                        j12 = jM96723a1;
                                        c20497t2.f100985I = c20497t2.m96728c0(bVarM96353Q, j12, j11, j12, z11, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    bVarM96353Q = bVar;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j12 = jLongValue;
                            c20497t2.f100985I = c20497t2.m96728c0(bVarM96353Q, j12, j11, j12, z11, 2);
                            throw th;
                        }
                    }
                    c20497t2.f100985I = c20497t2.m96728c0(bVar2, j14, j11, j15, z11, i11);
                    return;
                }
                c20497t2.f100999W = hVar;
                bVar2 = bVarM96353Q;
                j14 = jLongValue;
                i11 = 2;
                j15 = j14;
                c20497t2 = this;
                c20497t2.f100985I = c20497t2.m96728c0(bVar2, j14, j11, j15, z11, i11);
                return;
            }
            Pair<InterfaceC13505c0.b, Long> pairM96687M = c20497t2.m96687M(c20497t2.f100985I.f100948a);
            bVarM96353Q = (InterfaceC13505c0.b) pairM96687M.first;
            jLongValue = ((Long) pairM96687M.second).longValue();
            z11 = !c20497t2.f100985I.f100948a.m85736q();
            j11 = -9223372036854775807L;
            if (c20497t2.f100985I.f100948a.m85736q()) {
                c20492s3 = c20497t2.f100985I;
                if (pairM96638V0 == null) {
                    if (c20492s3.f100952e != 1) {
                        c20497t2.m96782z1(4);
                    }
                    c20497t2.m96694O0(false, true, false, true);
                } else {
                    if (bVarM96353Q.equals(c20492s3.f100949b)) {
                        c20384a3M96380u = c20497t2.f101030s.m96380u();
                        if (c20384a3M96380u == null) {
                            jMo72262o = jLongValue;
                        } else {
                            jMo72262o = jLongValue;
                        }
                        if (C18643w0.m90425h1(jMo72262o) != C18643w0.m90425h1(c20497t2.f100985I.f100966s)) {
                        }
                    } else {
                        jMo72262o = jLongValue;
                    }
                    c20497t2.f100983G = c20497t2.f100982F;
                    if (c20497t2.f100985I.f100952e == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    jM96723a1 = c20497t2.m96723a1(bVarM96353Q, jMo72262o, z12);
                    z11 |= jLongValue != jM96723a1;
                    C20492s3 c20492s6 = c20497t2.f100985I;
                    bVar = bVarM96353Q;
                    AbstractC17569k0 abstractC17569k1 = c20492s6.f100948a;
                    j13 = j11;
                    c20497t2.m96716X1(abstractC17569k1, bVar, abstractC17569k1, c20492s6.f100949b, j13, true);
                    bVar2 = bVar;
                    j11 = j13;
                    j14 = jM96723a1;
                    i11 = 2;
                    j15 = j14;
                    c20497t2 = this;
                }
                c20497t2.f100985I = c20497t2.m96728c0(bVar2, j14, j11, j15, z11, i11);
                return;
            }
            c20497t2.f100999W = hVar;
            bVar2 = bVarM96353Q;
            j14 = jLongValue;
            i11 = 2;
            j15 = j14;
            c20497t2 = this;
            c20497t2.f100985I = c20497t2.m96728c0(bVar2, j14, j11, j15, z11, i11);
            return;
        } catch (Throwable th6) {
            th = th6;
            bVarM96353Q = bVarM96353Q;
        }
        j10 = 0;
    }

    /* JADX INFO: renamed from: Z1 */
    public final void m96721Z1(boolean z10, boolean z11) {
        this.f100990N = z10;
        this.f100991O = (!z10 || z11) ? -9223372036854775807L : this.f101028q.mo90077a();
    }

    @Override // p359h3.AbstractC14121e0.b
    /* JADX INFO: renamed from: a */
    public void mo74376a() {
        this.f101017h.mo90198h(10);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m96722a0(C17559f0 c17559f0, float f10, boolean z10, boolean z11) throws C20471p0 {
        if (z10) {
            if (z11) {
                this.f100986J.m96792b(1);
            }
            this.f100985I = this.f100985I.m96621g(c17559f0);
        }
        m96727b2(c17559f0.f89444a);
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96867Q(f10, c17559f0.f89444a);
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final long m96723a1(InterfaceC13505c0.b bVar, long j10, boolean z10) throws C20471p0 {
        return m96726b1(bVar, j10, this.f101030s.m96380u() != this.f101030s.m96384y(), z10);
    }

    /* JADX INFO: renamed from: a2 */
    public final boolean m96724a2() throws C20471p0 {
        C20384a3 c20384a3M96384y = this.f101030s.m96384y();
        C14123f0 c14123f0M96190p = c20384a3M96384y.m96190p();
        boolean z10 = true;
        int i10 = 0;
        while (true) {
            C20528z3[] c20528z3Arr = this.f101003a;
            if (i10 >= c20528z3Arr.length) {
                break;
            }
            int iM96884h = c20528z3Arr[i10].m96884h();
            int iM96860J = this.f101003a[i10].m96860J(c20384a3M96384y, c14123f0M96190p, this.f101026o);
            if ((iM96860J & 2) != 0 && this.f100997U) {
                m96748m1(false);
            }
            this.f100998V -= iM96884h - this.f101003a[i10].m96884h();
            z10 &= (iM96860J & 1) != 0;
            i10++;
        }
        if (z10) {
            for (int i11 = 0; i11 < this.f101003a.length; i11++) {
                if (c14123f0M96190p.m74380c(i11) && !this.f101003a[i11].m96899x(c20384a3M96384y)) {
                    m96660D(c20384a3M96384y, i11, false, c20384a3M96384y.m96188n());
                }
            }
        }
        return z10;
    }

    @Override // p745y2.C20486r3.d
    /* JADX INFO: renamed from: b */
    public void mo96612b() {
        this.f101017h.mo90200j(2);
        this.f101017h.mo90198h(22);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m96725b0(C17559f0 c17559f0, boolean z10) throws C20471p0 {
        m96722a0(c17559f0, c17559f0.f89444a, true, z10);
    }

    /* JADX INFO: renamed from: b1 */
    public final long m96726b1(InterfaceC13505c0.b bVar, long j10, boolean z10, boolean z11) throws C20471p0 {
        C20402d3 c20402d3;
        m96692N1();
        m96721Z1(false, true);
        if (z11 || this.f100985I.f100952e == 3) {
            m96782z1(2);
        }
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        C20384a3 c20384a3M96185k = c20384a3M96380u;
        while (c20384a3M96185k != null && !bVar.equals(c20384a3M96185k.f100462h.f100475a)) {
            c20384a3M96185k = c20384a3M96185k.m96185k();
        }
        if (z10 || c20384a3M96380u != c20384a3M96185k || (c20384a3M96185k != null && c20384a3M96185k.m96174D(j10) < 0)) {
            m96654B();
            if (c20384a3M96185k != null) {
                while (true) {
                    C20384a3 c20384a3M96380u2 = this.f101030s.m96380u();
                    c20402d3 = this.f101030s;
                    if (c20384a3M96380u2 == c20384a3M96185k) {
                        break;
                    }
                    c20402d3.m96362b();
                }
                c20402d3.m96351N(c20384a3M96185k);
                c20384a3M96185k.m96172B(1000000000000L);
                m96663E();
                c20384a3M96185k.f100463i = true;
            }
        }
        m96780z();
        C20402d3 c20402d4 = this.f101030s;
        if (c20384a3M96185k != null) {
            c20402d4.m96351N(c20384a3M96185k);
            if (!c20384a3M96185k.f100460f) {
                c20384a3M96185k.f100462h = c20384a3M96185k.f100462h.m96204b(j10);
            } else if (c20384a3M96185k.f100461g) {
                j10 = c20384a3M96185k.f100455a.mo72257e(j10);
                c20384a3M96185k.f100455a.mo72261m(j10 - this.f101024m, this.f101025n);
            }
            m96700Q0(j10);
            m96743k0();
        } else {
            c20402d4.m96366g();
            m96700Q0(j10);
        }
        m96712W(false);
        this.f101017h.mo90198h(2);
        return j10;
    }

    /* JADX INFO: renamed from: b2 */
    public final void m96727b2(float f10) {
        for (C20384a3 c20384a3M96380u = this.f101030s.m96380u(); c20384a3M96380u != null; c20384a3M96380u = c20384a3M96380u.m96185k()) {
            for (InterfaceC14142y interfaceC14142y : c20384a3M96380u.m96190p().f77971c) {
                if (interfaceC14142y != null) {
                    interfaceC14142y.mo74337f(f10);
                }
            }
        }
    }

    @Override // p359h3.AbstractC14121e0.b
    /* JADX INFO: renamed from: c */
    public void mo74377c(InterfaceC20513w3 interfaceC20513w3) {
        this.f101017h.mo90198h(26);
    }

    /* JADX INFO: renamed from: c0 */
    public final C20492s3 m96728c0(InterfaceC13505c0.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        List<C17593z> list;
        C13527j1 c13527j1;
        C14123f0 c14123f0;
        this.f101004a0 = (!this.f101004a0 && j10 == this.f100985I.f100966s && bVar.equals(this.f100985I.f100949b)) ? false : true;
        m96697P0();
        C20492s3 c20492s3 = this.f100985I;
        C13527j1 c13527j2 = c20492s3.f100955h;
        C14123f0 c14123f1 = c20492s3.f100956i;
        List<C17593z> listM79719C = c20492s3.f100957j;
        if (this.f101031t.m96592t()) {
            C20384a3 c20384a3M96380u = this.f101030s.m96380u();
            C13527j1 c13527j1M96189o = c20384a3M96380u == null ? C13527j1.f75718d : c20384a3M96380u.m96189o();
            C14123f0 c14123f0M96190p = c20384a3M96380u == null ? this.f101011e : c20384a3M96380u.m96190p();
            AbstractC15407z<C17593z> abstractC15407zM96672H = m96672H(c14123f0M96190p.f77971c);
            if (c20384a3M96380u != null) {
                C20390b3 c20390b3 = c20384a3M96380u.f100462h;
                if (c20390b3.f100477c != j11) {
                    c20384a3M96380u.f100462h = c20390b3.m96203a(j11);
                }
            }
            m96763t0();
            c13527j1 = c13527j1M96189o;
            c14123f0 = c14123f0M96190p;
            list = abstractC15407zM96672H;
        } else {
            if (!bVar.equals(this.f100985I.f100949b)) {
                c13527j2 = C13527j1.f75718d;
                c14123f1 = this.f101011e;
                listM79719C = AbstractC15407z.m79719C();
            }
            list = listM79719C;
            c13527j1 = c13527j2;
            c14123f0 = c14123f1;
        }
        if (z10) {
            this.f100986J.m96794d(i10);
        }
        return this.f100985I.m96618d(bVar, j10, j11, j12, m96699Q(), c13527j1, c14123f0, list);
    }

    /* JADX INFO: renamed from: c1 */
    public final void m96729c1(C20503u3 c20503u3) throws C20471p0 {
        if (c20503u3.m96803e() == -9223372036854775807L) {
            m96732d1(c20503u3);
            return;
        }
        if (this.f100985I.f100948a.m85736q()) {
            this.f101027p.add(new d(c20503u3));
            return;
        }
        d dVar = new d(c20503u3);
        AbstractC17569k0 abstractC17569k0 = this.f100985I.f100948a;
        if (!m96635S0(dVar, abstractC17569k0, abstractC17569k0, this.f100993Q, this.f100994R, this.f101022k, this.f101023l)) {
            c20503u3.m96808j(false);
        } else {
            this.f101027p.add(dVar);
            Collections.sort(this.f101027p);
        }
    }

    @Override // p745y2.C20503u3.a
    /* JADX INFO: renamed from: d */
    public void mo96730d(C20503u3 c20503u3) {
        if (!this.f100987K && this.f101021j.getThread().isAlive()) {
            this.f101017h.mo90194d(14, c20503u3).mo90204a();
        } else {
            C18642w.m90344i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            c20503u3.m96808j(false);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m96731d0() {
        C20384a3 c20384a3M96384y = this.f101030s.m96384y();
        if (!c20384a3M96384y.f100460f) {
            return false;
        }
        int i10 = 0;
        while (true) {
            C20528z3[] c20528z3Arr = this.f101003a;
            if (i10 >= c20528z3Arr.length) {
                return true;
            }
            if (!c20528z3Arr[i10].m96890o(c20384a3M96384y)) {
                return false;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m96732d1(C20503u3 c20503u3) throws C20471p0 {
        if (c20503u3.m96800b() != this.f101021j) {
            this.f101017h.mo90194d(15, c20503u3).mo90204a();
            return;
        }
        m96777y(c20503u3);
        int i10 = this.f100985I.f100952e;
        if (i10 == 3 || i10 == 2) {
            this.f101017h.mo90198h(2);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m96733e0() {
        if (this.f101035x) {
            return true;
        }
        return this.f100982F && this.f100980D.f100492g;
    }

    /* JADX INFO: renamed from: e1 */
    public final void m96734e1(final C20503u3 c20503u3) {
        Looper looperM96800b = c20503u3.m96800b();
        if (looperM96800b.getThread().isAlive()) {
            this.f101028q.mo90080d(looperM96800b, null).mo90197g(new Runnable() { // from class: y2.q2
                @Override // java.lang.Runnable
                public final void run() {
                    C20497t2.m96646k(this.f100906a, c20503u3);
                }
            });
        } else {
            C18642w.m90344i("TAG", "Trying to send message on a dead thread.");
            c20503u3.m96808j(false);
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m96735f1(long j10) {
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96864N(j10);
        }
    }

    @Override // p428k3.InterfaceC15225v
    /* JADX INFO: renamed from: g */
    public void mo78463g(long j10, long j11, C1072a c1072a, MediaFormat mediaFormat) {
        if (this.f100983G) {
            this.f101017h.mo90191a(37).mo90204a();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m96736g0(C20384a3 c20384a3) {
        return (c20384a3 == null || c20384a3.m96192r() || c20384a3.m96186l() == Long.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: g1 */
    public void m96737g1(C17550b c17550b, boolean z10) {
        this.f101017h.mo90193c(31, z10 ? 1 : 0, 0, c17550b).mo90204a();
    }

    @Override // p321f3.InterfaceC13502b0.a
    /* JADX INFO: renamed from: h */
    public void mo72265h(InterfaceC13502b0 interfaceC13502b0) {
        this.f101017h.mo90194d(8, interfaceC13502b0).mo90204a();
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m96738h0(int i10, InterfaceC13505c0.b bVar) {
        if (this.f101030s.m96383x() == null || !this.f101030s.m96383x().f100462h.f100475a.equals(bVar)) {
            return false;
        }
        return this.f101003a[i10].m96897v(this.f101030s.m96383x());
    }

    /* JADX INFO: renamed from: h1 */
    public final void m96739h1(C17550b c17550b, boolean z10) throws C20471p0 {
        this.f101009d.mo74374k(c17550b);
        C20422h c20422h = this.f100978B;
        if (!z10) {
            c17550b = null;
        }
        c20422h.m96408k(c17550b);
        m96707T1();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i10;
        C20402d3 c20402d3;
        InterfaceC13505c0.b bVar;
        C20384a3 c20384a3M96384y;
        int i11 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z10 = message.arg1 != 0;
                    int i12 = message.arg2;
                    m96755p1(z10, i12 >> 4, true, i12 & 15);
                    break;
                case 2:
                    m96657C();
                    break;
                case 3:
                    m96720Z0((h) message.obj, true);
                    break;
                case 4:
                    m96757q1((C17559f0) message.obj);
                    break;
                case 5:
                    m96773w1((C20397c4) message.obj);
                    break;
                case 6:
                    m96689M1(false, true);
                    break;
                case 7:
                    m96676I0((C18620l) message.obj);
                    return true;
                case 8:
                    m96719Z((InterfaceC13502b0) message.obj);
                    break;
                case 9:
                    m96708U((InterfaceC13502b0) message.obj);
                    break;
                case 10:
                    m96688M0();
                    break;
                case 11:
                    m96761s1(message.arg1);
                    break;
                case 12:
                    m96776x1(message.arg1 != 0);
                    break;
                case 13:
                    m96741i1(message.arg1 != 0, (C18620l) message.obj);
                    break;
                case 14:
                    m96729c1((C20503u3) message.obj);
                    break;
                case 15:
                    m96734e1((C20503u3) message.obj);
                    break;
                case 16:
                    m96725b0((C17559f0) message.obj, false);
                    break;
                case 17:
                    m96744k1((b) message.obj);
                    break;
                case 18:
                    m96753p((b) message.obj, message.arg1);
                    break;
                case 19:
                    m96652A0((c) message.obj);
                    break;
                case 20:
                    m96682K0(message.arg1, message.arg2, (InterfaceC13503b1) message.obj);
                    break;
                case 21:
                    m96779y1((InterfaceC13503b1) message.obj);
                    break;
                case 22:
                    m96781z0();
                    break;
                case 23:
                    m96750n1(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    m96771w();
                    break;
                case 26:
                    m96691N0();
                    break;
                case 27:
                    m96701Q1(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    m96759r1((InterfaceC20477q0.c) message.obj);
                    break;
                case 29:
                    m96670G0();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    m96659C1(pair.first, (C18620l) pair.second);
                    break;
                case 31:
                    m96739h1((C17550b) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    m96665E1(((Float) message.obj).floatValue());
                    break;
                case 33:
                    m96704S(message.arg1);
                    break;
                case 34:
                    m96705T();
                    break;
                case 35:
                    m96653A1((InterfaceC15225v) message.obj);
                    break;
                case 36:
                    m96764t1(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.f100983G = false;
                    h hVar = this.f100984H;
                    if (hVar != null) {
                        m96720Z0(hVar, false);
                        this.f100984H = null;
                    }
                    break;
                case 38:
                    m96770v1((C20391b4) message.obj);
                    break;
            }
        } catch (InterfaceC1496m.a e10) {
            m96710V(e10, e10.f6957a);
        } catch (RuntimeException e11) {
            C20471p0 c20471p0M96542f = C20471p0.m96542f(e11, ((e11 instanceof IllegalStateException) || (e11 instanceof IllegalArgumentException)) ? 1004 : 1000);
            C18642w.m90340e("ExoPlayerImplInternal", "Playback error", c20471p0M96542f);
            m96689M1(true, false);
            this.f100985I = this.f100985I.m96620f(c20471p0M96542f);
        } catch (C17555d0 e12) {
            int i13 = e12.f89429b;
            if (i13 == 1) {
                i11 = e12.f89428a ? 3001 : 3003;
            } else if (i13 == 4) {
                i11 = e12.f89428a ? 3002 : VoiceErrorCode.LLM_RATE_LIMITED;
            }
            m96710V(e12, i11);
        } catch (C19186j e13) {
            m96710V(e13, e13.f97015a);
        } catch (IOException e14) {
            m96710V(e14, 2000);
        } catch (C20471p0 e15) {
            e = e15;
            if (e.f100844j == 1 && (c20384a3M96384y = this.f101030s.m96384y()) != null && e.f100849o == null) {
                e = e.m96544c(c20384a3M96384y.f100462h.f100475a);
            }
            if (e.f100844j == 1 && (bVar = e.f100849o) != null && m96738h0(e.f100846l, bVar)) {
                this.f101018h0 = true;
                m96780z();
                C20384a3 c20384a3M96383x = this.f101030s.m96383x();
                C20384a3 c20384a3M96380u = this.f101030s.m96380u();
                if (this.f101030s.m96380u() != c20384a3M96383x) {
                    while (c20384a3M96380u != null && c20384a3M96380u.m96185k() != c20384a3M96383x) {
                        c20384a3M96380u = c20384a3M96380u.m96185k();
                    }
                }
                this.f101030s.m96351N(c20384a3M96380u);
                if (this.f100985I.f100952e != 4) {
                    m96743k0();
                    this.f101017h.mo90198h(2);
                }
            } else {
                C20471p0 c20471p0 = this.f101006b0;
                if (c20471p0 != null) {
                    c20471p0.addSuppressed(e);
                    e = this.f101006b0;
                }
                if (e.f100844j == 1 && this.f101030s.m96380u() != this.f101030s.m96384y()) {
                    while (true) {
                        C20384a3 c20384a3M96380u2 = this.f101030s.m96380u();
                        C20384a3 c20384a3M96384y2 = this.f101030s.m96384y();
                        c20402d3 = this.f101030s;
                        if (c20384a3M96380u2 == c20384a3M96384y2) {
                            break;
                        }
                        c20402d3.m96362b();
                    }
                    C20384a3 c20384a3 = (C20384a3) C18598a.m90016e(c20402d3.m96380u());
                    m96749n0();
                    C20390b3 c20390b3 = c20384a3.f100462h;
                    InterfaceC13505c0.b bVar2 = c20390b3.f100475a;
                    long j10 = c20390b3.f100476b;
                    this.f100985I = m96728c0(bVar2, j10, c20390b3.f100477c, j10, true, 0);
                }
                if (e.f100850p && (this.f101006b0 == null || (i10 = e.f89436a) == 5004 || i10 == 5003)) {
                    C18642w.m90345j("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.f101006b0 == null) {
                        this.f101006b0 = e;
                    }
                    InterfaceC18634s interfaceC18634s = this.f101017h;
                    interfaceC18634s.mo90201k(interfaceC18634s.mo90194d(25, e));
                } else {
                    C18642w.m90340e("ExoPlayerImplInternal", "Playback error", e);
                    m96689M1(true, false);
                    this.f100985I = this.f100985I.m96620f(e);
                }
            }
        }
        m96749n0();
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m96740i0() {
        C20384a3 c20384a3M96380u = this.f101030s.m96380u();
        long j10 = c20384a3M96380u.f100462h.f100479e;
        if (c20384a3M96380u.f100460f) {
            return j10 == -9223372036854775807L || this.f100985I.f100966s < j10 || !m96674H1();
        }
        return false;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m96741i1(boolean z10, C18620l c18620l) {
        if (this.f100995S != z10) {
            this.f100995S = z10;
            if (!z10) {
                for (C20528z3 c20528z3 : this.f101003a) {
                    c20528z3.m96862L();
                }
            }
        }
        if (c18620l != null) {
            c18620l.m90184f();
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final void m96742j1(C17559f0 c17559f0) {
        this.f101017h.mo90200j(16);
        this.f101026o.mo620B(c17559f0);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m96743k0() {
        boolean zM96671G1 = m96671G1();
        this.f100992P = zM96671G1;
        if (zM96671G1) {
            C20384a3 c20384a3 = (C20384a3) C18598a.m90016e(this.f101030s.m96373n());
            c20384a3.m96180e(new C20522y2.b().m96846f(c20384a3.m96173C(this.f101000X)).m96847g(this.f101026o.mo634e().f89444a).m96845e(this.f100991O).m96844d());
        }
        m96695O1();
    }

    /* JADX INFO: renamed from: k1 */
    public final void m96744k1(b bVar) throws Throwable {
        this.f100986J.m96792b(1);
        if (bVar.f101041c != -1) {
            this.f100999W = new h(new C20508v3(bVar.f101039a, bVar.f101040b), bVar.f101041c, bVar.f101042d);
        }
        m96717Y(this.f101031t.m96580C(bVar.f101039a, bVar.f101040b), false);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m96745l0() {
        this.f101030s.m96346I();
        C20384a3 c20384a3M96382w = this.f101030s.m96382w();
        if (c20384a3M96382w != null) {
            if ((!c20384a3M96382w.f100459e || c20384a3M96382w.f100460f) && !c20384a3M96382w.f100455a.mo72252b()) {
                if (this.f101013f.mo96488l(this.f100985I.f100948a, c20384a3M96382w.f100462h.f100475a, c20384a3M96382w.f100460f ? c20384a3M96382w.f100455a.mo72253c() : 0L)) {
                    if (c20384a3M96382w.f100459e) {
                        c20384a3M96382w.m96180e(new C20522y2.b().m96846f(c20384a3M96382w.m96173C(this.f101000X)).m96847g(this.f101026o.mo634e().f89444a).m96845e(this.f100991O).m96844d());
                    } else {
                        c20384a3M96382w.m96196v(this, c20384a3M96382w.f100462h.f100476b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l1 */
    public void m96746l1(List<C20486r3.c> list, int i10, long j10, InterfaceC13503b1 interfaceC13503b1) {
        this.f101017h.mo90194d(17, new b(list, interfaceC13503b1, i10, j10, null)).mo90204a();
    }

    /* JADX INFO: renamed from: m0 */
    public final void m96747m0() throws C20471p0 {
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96854D();
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final void m96748m1(boolean z10) {
        if (z10 == this.f100997U) {
            return;
        }
        this.f100997U = z10;
        if (z10 || !this.f100985I.f100963p) {
            return;
        }
        this.f101017h.mo90198h(2);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m96749n0() {
        this.f100986J.m96793c(this.f100985I);
        if (this.f100986J.f101051a) {
            this.f101029r.mo96453a(this.f100986J);
            this.f100986J = new e(this.f100985I);
        }
    }

    /* JADX INFO: renamed from: n1 */
    public final void m96750n1(boolean z10) throws C20471p0 {
        this.f100988L = z10;
        m96697P0();
        if (!this.f100989M || this.f101030s.m96384y() == this.f101030s.m96380u()) {
            return;
        }
        m96718Y0(true);
        m96712W(false);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m96751o0() throws C20471p0 {
        C20384a3 c20384a3M96383x = this.f101030s.m96383x();
        if (c20384a3M96383x == null) {
            return;
        }
        C14123f0 c14123f0M96190p = c20384a3M96383x.m96190p();
        for (int i10 = 0; i10 < this.f101003a.length; i10++) {
            if (c14123f0M96190p.m74380c(i10) && this.f101003a[i10].m96894s() && !this.f101003a[i10].m96896u()) {
                this.f101003a[i10].m96874X();
                m96660D(c20384a3M96383x, i10, false, c20384a3M96383x.m96188n());
            }
        }
        if (m96768v()) {
            this.f101016g0 = c20384a3M96383x.f100455a.mo72258g();
            if (c20384a3M96383x.m96193s()) {
                return;
            }
            this.f101030s.m96351N(c20384a3M96383x);
            m96712W(false);
            m96743k0();
        }
    }

    /* JADX INFO: renamed from: o1 */
    public void m96752o1(boolean z10, int i10, int i11) {
        this.f101017h.mo90196f(1, z10 ? 1 : 0, i10 | (i11 << 4)).mo90204a();
    }

    /* JADX INFO: renamed from: p */
    public final void m96753p(b bVar, int i10) throws Throwable {
        this.f100986J.m96792b(1);
        C20486r3 c20486r3 = this.f101031t;
        if (i10 == -1) {
            i10 = c20486r3.m96591r();
        }
        m96717Y(c20486r3.m96583f(i10, bVar.f101039a, bVar.f101040b), false);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m96754p0(int i10) throws C20471p0, IOException {
        C20528z3 c20528z3 = this.f101003a[i10];
        try {
            c20528z3.m96857G((C20384a3) C18598a.m90016e(this.f101030s.m96380u()));
        } catch (IOException | RuntimeException e10) {
            int iM96888m = c20528z3.m96888m();
            if (iM96888m != 3 && iM96888m != 5) {
                throw e10;
            }
            C14123f0 c14123f0M96190p = this.f101030s.m96380u().m96190p();
            C18642w.m90340e("ExoPlayerImplInternal", "Disabling track due to error: " + C1072a.m5404h(c14123f0M96190p.f77971c[i10].mo72416k()), e10);
            C14123f0 c14123f0 = new C14123f0((C20523y3[]) c14123f0M96190p.f77970b.clone(), (InterfaceC14142y[]) c14123f0M96190p.f77971c.clone(), c14123f0M96190p.f77972d, c14123f0M96190p.f77973e);
            c14123f0.f77970b[i10] = null;
            c14123f0.f77971c[i10] = null;
            m96651A(i10);
            this.f101030s.m96380u().m96176a(c14123f0, this.f100985I.f100966s, false);
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final void m96755p1(boolean z10, int i10, boolean z11, int i11) throws C20471p0 {
        this.f100986J.m96792b(z11 ? 1 : 0);
        m96709U1(z10, i10, i11);
    }

    @Override // p745y2.C20422h.a
    /* JADX INFO: renamed from: q */
    public void mo96413q(float f10) {
        this.f101017h.mo90198h(34);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m96756q0(final int i10, final boolean z10) {
        boolean[] zArr = this.f101007c;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.f101037z.mo90197g(new Runnable() { // from class: y2.p2
                @Override // java.lang.Runnable
                public final void run() {
                    C20497t2 c20497t2 = this.f100853a;
                    int i11 = i10;
                    c20497t2.f101036y.mo98120P(i11, c20497t2.f101003a[i11].m96888m(), z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final void m96757q1(C17559f0 c17559f0) throws C20471p0 {
        m96742j1(c17559f0);
        m96725b0(this.f101026o.mo634e(), true);
    }

    @Override // p745y2.C20422h.a
    /* JADX INFO: renamed from: r */
    public void mo96414r(int i10) {
        this.f101017h.mo90196f(33, i10, 0).mo90204a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* JADX INFO: renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m96758r0(long j10, long j11) throws C20471p0 {
        if (this.f101027p.isEmpty() || this.f100985I.f100949b.m72295b()) {
            return;
        }
        if (this.f101004a0) {
            j10--;
            this.f101004a0 = false;
        }
        C20492s3 c20492s3 = this.f100985I;
        int iMo72297b = c20492s3.f100948a.mo72297b(c20492s3.f100949b.f75577a);
        int iMin = Math.min(this.f101002Z, this.f101027p.size());
        d dVar = iMin > 0 ? this.f101027p.get(iMin - 1) : null;
        while (dVar != null) {
            int i10 = dVar.f101048b;
            if (i10 <= iMo72297b && (i10 != iMo72297b || dVar.f101049c <= j10)) {
                break;
            }
            int i11 = iMin - 1;
            dVar = i11 > 0 ? this.f101027p.get(iMin - 2) : null;
            iMin = i11;
        }
        if (iMin < this.f101027p.size()) {
            d dVar2 = this.f101027p.get(iMin);
            while (dVar2 != null && dVar2.f101050d != null) {
                int i12 = dVar2.f101048b;
                if (i12 >= iMo72297b && (i12 != iMo72297b || dVar2.f101049c > j10)) {
                    break;
                }
                iMin++;
                dVar2 = iMin < this.f101027p.size() ? this.f101027p.get(iMin) : null;
            }
            while (dVar2 != null && dVar2.f101050d != null && dVar2.f101048b == iMo72297b) {
                long j12 = dVar2.f101049c;
                if (j12 <= j10 || j12 > j11) {
                    break;
                }
                try {
                    m96732d1(dVar2.f101047a);
                    if (dVar2.f101047a.m96799a() || dVar2.f101047a.m96807i()) {
                        this.f101027p.remove(iMin);
                    } else {
                        iMin++;
                    }
                    dVar2 = iMin < this.f101027p.size() ? this.f101027p.get(iMin) : null;
                } catch (Throwable th2) {
                    if (dVar2.f101047a.m96799a() || dVar2.f101047a.m96807i()) {
                        this.f101027p.remove(iMin);
                    }
                    throw th2;
                }
            }
            this.f101002Z = iMin;
        }
    }

    /* JADX INFO: renamed from: r1 */
    public final void m96759r1(InterfaceC20477q0.c cVar) {
        this.f101012e0 = cVar;
        this.f101030s.m96358V(this.f100985I.f100948a, cVar);
    }

    @Override // p745y2.C20458n.a
    /* JADX INFO: renamed from: s */
    public void mo96513s(C17559f0 c17559f0) {
        this.f101017h.mo90194d(16, c17559f0).mo90204a();
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m96760s0() throws C20471p0 {
        C20390b3 c20390b3M96379t;
        this.f101030s.m96348K(this.f101000X);
        boolean z10 = false;
        if (this.f101030s.m96356T() && (c20390b3M96379t = this.f101030s.m96379t(this.f101000X, this.f100985I)) != null) {
            C20384a3 c20384a3M96367h = this.f101030s.m96367h(c20390b3M96379t);
            if (!c20384a3M96367h.f100459e) {
                c20384a3M96367h.m96196v(this, c20390b3M96379t.f100476b);
            } else if (c20384a3M96367h.f100460f) {
                this.f101017h.mo90194d(8, c20384a3M96367h.f100455a).mo90204a();
            }
            if (this.f101030s.m96380u() == c20384a3M96367h) {
                m96700Q0(c20390b3M96379t.f100476b);
            }
            m96712W(false);
            z10 = true;
        }
        if (!this.f100992P) {
            m96743k0();
            return z10;
        }
        this.f100992P = m96736g0(this.f101030s.m96373n());
        m96695O1();
        return z10;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m96761s1(int i10) throws C20471p0 {
        this.f100993Q = i10;
        int iM96360X = this.f101030s.m96360X(this.f100985I.f100948a, i10);
        if ((iM96360X & 1) != 0) {
            m96718Y0(true);
        } else if ((iM96360X & 2) != 0) {
            m96780z();
        }
        m96712W(false);
    }

    /* JADX INFO: renamed from: t */
    public final void m96762t() {
        C14123f0 c14123f0M96190p = this.f101030s.m96380u().m96190p();
        for (int i10 = 0; i10 < this.f101003a.length; i10++) {
            if (c14123f0M96190p.m74380c(i10)) {
                this.f101003a[i10].m96882f();
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m96763t0() {
        C20384a3 c20384a3M96380u;
        boolean z10;
        if (this.f101030s.m96380u() == this.f101030s.m96384y() && (c20384a3M96380u = this.f101030s.m96380u()) != null) {
            C14123f0 c14123f0M96190p = c20384a3M96380u.m96190p();
            boolean z11 = false;
            int i10 = 0;
            boolean z12 = false;
            while (true) {
                if (i10 >= this.f101003a.length) {
                    z10 = true;
                    break;
                }
                if (c14123f0M96190p.m74380c(i10)) {
                    if (this.f101003a[i10].m96888m() != 1) {
                        z10 = false;
                        break;
                    } else if (c14123f0M96190p.f77970b[i10].f101125a != 0) {
                        z12 = true;
                    }
                }
                i10++;
            }
            if (z12 && z10) {
                z11 = true;
            }
            m96748m1(z11);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final void m96764t1(boolean z10) throws Throwable {
        if (!z10) {
            this.f100983G = false;
            this.f101017h.mo90200j(37);
            h hVar = this.f100984H;
            if (hVar != null) {
                m96720Z0(hVar, false);
                this.f100984H = null;
            }
        }
        this.f100982F = z10;
        m96765u();
    }

    /* JADX INFO: renamed from: u */
    public final void m96765u() throws C20471p0 {
        for (C20528z3 c20528z3 : this.f101003a) {
            c20528z3.m96868R(this.f100982F ? this.f100980D : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX INFO: renamed from: u0 */
    public final void m96766u0() throws C20471p0 {
        boolean z10;
        boolean z11 = false;
        while (m96668F1()) {
            if (z11) {
                m96749n0();
            }
            this.f101018h0 = false;
            C20384a3 c20384a3 = (C20384a3) C18598a.m90016e(this.f101030s.m96362b());
            if (this.f100985I.f100949b.f75577a.equals(c20384a3.f100462h.f100475a.f75577a)) {
                InterfaceC13505c0.b bVar = this.f100985I.f100949b;
                if (bVar.f75578b == -1) {
                    InterfaceC13505c0.b bVar2 = c20384a3.f100462h.f100475a;
                    if (bVar2.f75578b != -1 || bVar.f75581e == bVar2.f75581e) {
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
            C20390b3 c20390b3 = c20384a3.f100462h;
            InterfaceC13505c0.b bVar3 = c20390b3.f100475a;
            long j10 = c20390b3.f100476b;
            this.f100985I = m96728c0(bVar3, j10, c20390b3.f100477c, j10, !z10, 0);
            m96697P0();
            m96713W1();
            if (m96768v() && c20384a3 == this.f101030s.m96383x()) {
                m96747m0();
            }
            if (this.f100985I.f100952e == 3) {
                m96683K1();
            }
            m96762t();
            z11 = true;
        }
    }

    /* JADX INFO: renamed from: u1 */
    public void m96767u1(C20391b4 c20391b4) {
        this.f101017h.mo90194d(38, c20391b4).mo90204a();
    }

    /* JADX INFO: renamed from: v */
    public final boolean m96768v() {
        if (!this.f100977A) {
            return false;
        }
        for (C20528z3 c20528z3 : this.f101003a) {
            if (c20528z3.m96896u()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m96769v0(boolean z10) {
        if (this.f101012e0.f100903a == -9223372036854775807L) {
            return;
        }
        if (z10 || !this.f100985I.f100948a.equals(this.f101014f0)) {
            AbstractC17569k0 abstractC17569k0 = this.f100985I.f100948a;
            this.f101014f0 = abstractC17569k0;
            this.f101030s.m96340B(abstractC17569k0);
        }
        m96745l0();
    }

    /* JADX INFO: renamed from: v1 */
    public final void m96770v1(C20391b4 c20391b4) throws C20471p0 {
        this.f100980D = c20391b4;
        m96765u();
    }

    /* JADX INFO: renamed from: w */
    public final void m96771w() throws C20471p0 {
        m96691N0();
    }

    /* JADX INFO: renamed from: w0 */
    public final void m96772w0() throws C20471p0 {
        C20384a3 c20384a3M96383x;
        if (this.f100989M || !this.f100977A || this.f101018h0 || m96768v() || (c20384a3M96383x = this.f101030s.m96383x()) == null || c20384a3M96383x != this.f101030s.m96384y() || c20384a3M96383x.m96185k() == null || !c20384a3M96383x.m96185k().f100460f) {
            return;
        }
        this.f101030s.m96363c();
        m96751o0();
    }

    /* JADX INFO: renamed from: w1 */
    public final void m96773w1(C20397c4 c20397c4) {
        this.f100979C = c20397c4;
    }

    /* JADX INFO: renamed from: x */
    public final C20384a3 m96774x(C20390b3 c20390b3, long j10) {
        return new C20384a3(this.f101005b, j10, this.f101009d, this.f101013f.mo96484e(), this.f101031t, c20390b3, this.f101011e, this.f101012e0.f100903a);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m96775x0() throws C20471p0 {
        C20384a3 c20384a3M96384y = this.f101030s.m96384y();
        if (c20384a3M96384y == null) {
            return;
        }
        int i10 = 0;
        if (c20384a3M96384y.m96185k() == null || this.f100989M) {
            if (c20384a3M96384y.f100462h.f100484j || this.f100989M) {
                C20528z3[] c20528z3Arr = this.f101003a;
                int length = c20528z3Arr.length;
                while (i10 < length) {
                    C20528z3 c20528z3 = c20528z3Arr[i10];
                    if (c20528z3.m96899x(c20384a3M96384y) && c20528z3.m96893r(c20384a3M96384y)) {
                        long j10 = c20384a3M96384y.f100462h.f100479e;
                        c20528z3.m96865O(c20384a3M96384y, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : c20384a3M96384y.m96187m() + c20384a3M96384y.f100462h.f100479e);
                    }
                    i10++;
                }
                return;
            }
            return;
        }
        if (m96731d0()) {
            if (m96768v() && this.f101030s.m96383x() == this.f101030s.m96384y()) {
                return;
            }
            if (c20384a3M96384y.m96185k().f100460f || this.f101000X >= c20384a3M96384y.m96185k().m96188n()) {
                C14123f0 c14123f0M96190p = c20384a3M96384y.m96190p();
                C20384a3 c20384a3M96364d = this.f101030s.m96364d();
                C14123f0 c14123f0M96190p2 = c20384a3M96364d.m96190p();
                AbstractC17569k0 abstractC17569k0 = this.f100985I.f100948a;
                m96716X1(abstractC17569k0, c20384a3M96364d.f100462h.f100475a, abstractC17569k0, c20384a3M96384y.f100462h.f100475a, -9223372036854775807L, false);
                if (c20384a3M96364d.f100460f && ((this.f100977A && this.f101016g0 != -9223372036854775807L) || c20384a3M96364d.f100455a.mo72258g() != -9223372036854775807L)) {
                    this.f101016g0 = -9223372036854775807L;
                    boolean z10 = this.f100977A && !this.f101018h0;
                    if (z10) {
                        for (int i11 = 0; i11 < this.f101003a.length; i11++) {
                            if (c14123f0M96190p2.m74380c(i11) && this.f101003a[i11].m96888m() != -2 && !C17549a0.m85612a(c14123f0M96190p2.f77971c[i11].mo72416k().f4704o, c14123f0M96190p2.f77971c[i11].mo72416k().f4700k) && !this.f101003a[i11].m96896u()) {
                                z10 = false;
                                break;
                            }
                        }
                    }
                    if (!z10) {
                        m96735f1(c20384a3M96364d.m96188n());
                        if (c20384a3M96364d.m96193s()) {
                            return;
                        }
                        this.f101030s.m96351N(c20384a3M96364d);
                        m96712W(false);
                        m96743k0();
                        return;
                    }
                }
                C20528z3[] c20528z3Arr2 = this.f101003a;
                int length2 = c20528z3Arr2.length;
                while (i10 < length2) {
                    c20528z3Arr2[i10].m96856F(c14123f0M96190p, c14123f0M96190p2, c20384a3M96364d.m96188n());
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final void m96776x1(boolean z10) throws C20471p0 {
        this.f100994R = z10;
        int iM96361Y = this.f101030s.m96361Y(this.f100985I.f100948a, z10);
        if ((iM96361Y & 1) != 0) {
            m96718Y0(true);
        } else if ((iM96361Y & 2) != 0) {
            m96780z();
        }
        m96712W(false);
    }

    /* JADX INFO: renamed from: y */
    public final void m96777y(C20503u3 c20503u3) throws C20471p0 {
        if (c20503u3.m96807i()) {
            return;
        }
        try {
            c20503u3.m96804f().mo641p(c20503u3.m96806h(), c20503u3.m96802d());
        } finally {
            c20503u3.m96808j(true);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m96778y0() throws C20471p0 {
        C20384a3 c20384a3M96384y = this.f101030s.m96384y();
        if (c20384a3M96384y == null || this.f101030s.m96380u() == c20384a3M96384y || c20384a3M96384y.f100463i || !m96724a2()) {
            return;
        }
        this.f101030s.m96384y().f100463i = true;
    }

    /* JADX INFO: renamed from: y1 */
    public final void m96779y1(InterfaceC13503b1 interfaceC13503b1) throws Throwable {
        this.f100986J.m96792b(1);
        m96717Y(this.f101031t.m96581D(interfaceC13503b1), false);
    }

    /* JADX INFO: renamed from: z */
    public final void m96780z() {
        if (this.f100977A && m96768v()) {
            for (C20528z3 c20528z3 : this.f101003a) {
                int iM96884h = c20528z3.m96884h();
                c20528z3.m96879c(this.f101026o);
                this.f100998V -= iM96884h - c20528z3.m96884h();
            }
            this.f101016g0 = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m96781z0() throws Throwable {
        m96717Y(this.f101031t.m96586i(), true);
    }

    /* JADX INFO: renamed from: z1 */
    public final void m96782z1(int i10) {
        C20492s3 c20492s3 = this.f100985I;
        if (c20492s3.f100952e != i10) {
            if (i10 != 2) {
                this.f101010d0 = -9223372036854775807L;
            }
            if (i10 != 3 && c20492s3.f100963p) {
                this.f100985I = c20492s3.m96623i(false);
            }
            this.f100985I = this.f100985I.m96622h(i10);
        }
    }

    /* JADX INFO: renamed from: y2.t2$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<C20486r3.c> f101039a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13503b1 f101040b;

        /* JADX INFO: renamed from: c */
        public final int f101041c;

        /* JADX INFO: renamed from: d */
        public final long f101042d;

        public b(List<C20486r3.c> list, InterfaceC13503b1 interfaceC13503b1, int i10, long j10) {
            this.f101039a = list;
            this.f101040b = interfaceC13503b1;
            this.f101041c = i10;
            this.f101042d = j10;
        }

        public /* synthetic */ b(List list, InterfaceC13503b1 interfaceC13503b1, int i10, long j10, a aVar) {
            this(list, interfaceC13503b1, i10, j10);
        }
    }
}
