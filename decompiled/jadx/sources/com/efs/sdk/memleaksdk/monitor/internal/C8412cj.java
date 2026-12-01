package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import kotlin.jvm.internal.C15508i0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p614rp.C18208a1;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20801p0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj */
/* JADX INFO: loaded from: classes3.dex */
public final class C8412cj {

    /* JADX INFO: renamed from: e */
    public static final b f40931e = new b(0);

    /* JADX INFO: renamed from: a */
    public final C8421cs f40932a;

    /* JADX INFO: renamed from: b */
    public final C8421cs f40933b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC8363ap> f40934c;

    /* JADX INFO: renamed from: d */
    public final C8408cf f40935d;

    /* JADX INFO: renamed from: f */
    private final int f40936f;

    /* JADX INFO: renamed from: g */
    private final C8432dc<String> f40937g;

    /* JADX INFO: renamed from: h */
    private final C8430da f40938h;

    /* JADX INFO: renamed from: i */
    private final C8421cs f40939i;

    /* JADX INFO: renamed from: j */
    private final C8421cs f40940j;

    /* JADX INFO: renamed from: k */
    private final C8394bs f40941k;

    /* JADX INFO: renamed from: l */
    private final int f40942l;

    /* JADX INFO: renamed from: m */
    private final int f40943m;

    /* JADX INFO: renamed from: n */
    private final int f40944n;

    /* JADX INFO: renamed from: o */
    private final int f40945o;

    /* JADX INFO: renamed from: p */
    private final boolean f40946p;

    /* JADX INFO: renamed from: q */
    private final int f40947q;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj$c */
    public static final class c extends AbstractC15528u implements InterfaceC16567l<C8431db<? extends C8406cd>, C8431db<? extends AbstractC8415cm.b>> {
        public c() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C8431db<AbstractC8415cm.b> invoke(C8431db<C8406cd> c8431db) {
            c8431db.getClass();
            long j10 = c8431db.f41100a;
            C8406cd c8406cd = c8431db.f41101b;
            return C8434de.m44613a(j10, new AbstractC8415cm.b(c8406cd.m44434a(C8412cj.this.f40936f), c8406cd.m44435b(), c8406cd.m44434a(C8412cj.this.f40943m)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C8412cj(int i10, C8432dc<String> c8432dc, C8430da c8430da, C8421cs c8421cs, C8421cs c8421cs2, C8421cs c8421cs3, C8421cs c8421cs4, List<? extends AbstractC8363ap> list, C8394bs c8394bs, int i11, int i12, int i13, int i14, boolean z10, C8408cf c8408cf, int i15) {
        this.f40936f = i10;
        this.f40937g = c8432dc;
        this.f40938h = c8430da;
        this.f40932a = c8421cs;
        this.f40933b = c8421cs2;
        this.f40939i = c8421cs3;
        this.f40940j = c8421cs4;
        this.f40934c = list;
        this.f40941k = c8394bs;
        this.f40942l = i11;
        this.f40943m = i12;
        this.f40944n = i13;
        this.f40945o = i14;
        this.f40946p = z10;
        this.f40935d = c8408cf;
        this.f40947q = i15;
    }

    /* JADX INFO: renamed from: d */
    private final String m44476d(long j10) {
        String strM44595a = this.f40937g.m44595a(j10);
        if (strM44595a != null) {
            return strM44595a;
        }
        throw new IllegalArgumentException("Hprof string " + j10 + " not in cache");
    }

    /* JADX INFO: renamed from: a */
    public final Long m44477a(String str) {
        C8431db<String> next;
        C8428cz next2;
        str.getClass();
        if (this.f40946p) {
            str = C19606c0.m93823P(str, '.', '/', false, 4, null);
        }
        Iterator<C8431db<String>> it = this.f40937g.m44599b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(next.f41101b, str));
        C8431db<String> c8431db = next;
        Long lValueOf = c8431db != null ? Long.valueOf(c8431db.f41100a) : null;
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            Iterator<C8428cz> it2 = this.f40938h.m44588b().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (next2.f41085b != jLongValue);
            C8428cz c8428cz = next2;
            if (c8428cz != null) {
                return Long.valueOf(c8428cz.f41084a);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C8427cy<AbstractC8415cm> m44481b(long j10) {
        int iM44530b = this.f40932a.m44530b(j10);
        if (iM44530b >= 0) {
            return C8434de.m44611a(iM44530b, m44474a(this.f40932a.m44527a(iM44530b)));
        }
        int iM44530b2 = this.f40933b.m44530b(j10);
        if (iM44530b2 >= 0) {
            C8406cd c8406cdM44527a = this.f40933b.m44527a(iM44530b2);
            return C8434de.m44611a(this.f40932a.f41050c + iM44530b2, new AbstractC8415cm.b(c8406cdM44527a.m44434a(this.f40936f), c8406cdM44527a.m44435b(), c8406cdM44527a.m44434a(this.f40943m)));
        }
        int iM44530b3 = this.f40939i.m44530b(j10);
        if (iM44530b3 >= 0) {
            C8406cd c8406cdM44527a2 = this.f40939i.m44527a(iM44530b3);
            return C8434de.m44611a(this.f40932a.f41050c + this.f40933b.f41050c + iM44530b3, new AbstractC8415cm.c(c8406cdM44527a2.m44434a(this.f40936f), c8406cdM44527a2.m44435b(), c8406cdM44527a2.m44434a(this.f40944n)));
        }
        int iM44530b4 = this.f40940j.m44530b(j10);
        if (iM44530b4 < 0) {
            return null;
        }
        C8406cd c8406cdM44527a3 = this.f40940j.m44527a(iM44530b4);
        return C8434de.m44611a(this.f40932a.f41050c + this.f40933b.f41050c + iM44530b4 + this.f40940j.f41050c, new AbstractC8415cm.d(c8406cdM44527a3.m44434a(this.f40936f), EnumC8393br.values()[c8406cdM44527a3.m44433a()], c8406cdM44527a3.m44434a(this.f40945o)));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m44482c(long j10) {
        return (this.f40932a.m44528a(j10) == null && this.f40933b.m44528a(j10) == null && this.f40939i.m44528a(j10) == null && this.f40940j.m44528a(j10) == null) ? false : true;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj$b */
    public static final class b {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj$b$a */
        public static final class a implements InterfaceC8392bq {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C15506h0 f40965b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C15508i0 f40966c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ C15506h0 f40967d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ C15506h0 f40968e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ C15508i0 f40969f;

            /* JADX INFO: renamed from: g */
            final /* synthetic */ C15506h0 f40970g;

            /* JADX INFO: renamed from: h */
            final /* synthetic */ C15508i0 f40971h;

            /* JADX INFO: renamed from: i */
            final /* synthetic */ C15506h0 f40972i;

            /* JADX INFO: renamed from: j */
            final /* synthetic */ C15508i0 f40973j;

            public a(C15506h0 c15506h0, C15508i0 c15508i0, C15506h0 c15506h1, C15506h0 c15506h2, C15508i0 c15508i1, C15506h0 c15506h3, C15508i0 c15508i2, C15506h0 c15506h4, C15508i0 c15508i3) {
                this.f40965b = c15506h0;
                this.f40966c = c15508i0;
                this.f40967d = c15506h1;
                this.f40968e = c15506h2;
                this.f40969f = c15508i1;
                this.f40970g = c15506h3;
                this.f40971h = c15508i2;
                this.f40972i = c15506h4;
                this.f40973j = c15508i3;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8392bq
            /* JADX INFO: renamed from: a */
            public void mo44418a(EnumC8378bc enumC8378bc, long j10, C8377bb c8377bb) throws IOException {
                enumC8378bc.getClass();
                c8377bb.getClass();
                long j11 = c8377bb.f40714a;
                int i10 = C8414cl.f40976a[enumC8378bc.ordinal()];
                if (i10 == 1) {
                    this.f40965b.f83332a++;
                    c8377bb.m44390u();
                    long j12 = c8377bb.f40714a;
                    c8377bb.m44392w();
                    c8377bb.m44393x();
                    C15508i0 c15508i0 = this.f40966c;
                    c15508i0.f83334a = Math.max(c15508i0.f83334a, c8377bb.f40714a - j11);
                    this.f40967d.f83332a += (int) (c8377bb.f40714a - j12);
                    return;
                }
                if (i10 == 2) {
                    this.f40968e.f83332a++;
                    c8377bb.m44394y();
                    C15508i0 c15508i1 = this.f40969f;
                    c15508i1.f83334a = Math.max(c15508i1.f83334a, c8377bb.f40714a - j11);
                    return;
                }
                if (i10 == 3) {
                    this.f40970g.f83332a++;
                    c8377bb.m44341A();
                    C15508i0 c15508i2 = this.f40971h;
                    c15508i2.f83334a = Math.max(c15508i2.f83334a, c8377bb.f40714a - j11);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                this.f40972i.f83332a++;
                c8377bb.m44342B();
                C15508i0 c15508i3 = this.f40973j;
                c15508i3.f83334a = Math.max(c15508i3.f83334a, c8377bb.f40714a - j11);
            }
        }

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public final C8412cj m44487a(C8401bz c8401bz, C8371ax c8371ax, C8394bs c8394bs, Set<? extends EnumC8378bc> set) throws IllegalAccessException, IOException, InvocationTargetException {
            c8401bz.getClass();
            c8371ax.getClass();
            set.getClass();
            C15508i0 c15508i0 = new C15508i0();
            c15508i0.f83334a = 0L;
            C15508i0 c15508i1 = new C15508i0();
            c15508i1.f83334a = 0L;
            C15508i0 c15508i2 = new C15508i0();
            c15508i2.f83334a = 0L;
            C15508i0 c15508i3 = new C15508i0();
            c15508i3.f83334a = 0L;
            C15506h0 c15506h0 = new C15506h0();
            c15506h0.f83332a = 0;
            C15506h0 c15506h1 = new C15506h0();
            c15506h1.f83332a = 0;
            C15506h0 c15506h2 = new C15506h0();
            c15506h2.f83332a = 0;
            C15506h0 c15506h3 = new C15506h0();
            c15506h3.f83332a = 0;
            C15506h0 c15506h4 = new C15506h0();
            c15506h4.f83332a = 0;
            EnumC8378bc enumC8378bc = EnumC8378bc.CLASS_DUMP;
            EnumC8378bc enumC8378bc2 = EnumC8378bc.INSTANCE_DUMP;
            EnumC8378bc enumC8378bc3 = EnumC8378bc.OBJECT_ARRAY_DUMP;
            EnumC8378bc enumC8378bc4 = EnumC8378bc.PRIMITIVE_ARRAY_DUMP;
            Set<? extends EnumC8378bc> setOf = EnumSet.of(enumC8378bc, enumC8378bc2, enumC8378bc3, enumC8378bc4);
            setOf.getClass();
            InterfaceC8392bq.a aVar = InterfaceC8392bq.f40841a;
            a aVar2 = new a(c8371ax.f40627c == 8, c8401bz.m44425a(setOf, new a(c15506h0, c15508i0, c15506h4, c15506h1, c15508i1, c15506h2, c15508i2, c15506h3, c15508i3)), c15506h0.f83332a, c15506h1.f83332a, c15506h2.f83332a, c15506h3.f83332a, m44486a(c15508i0.f83334a), m44486a(c15508i1.f83334a), m44486a(c15508i2.f83334a), m44486a(c15508i3.f83334a), c15506h4.f83332a);
            EnumSet enumSetOf = EnumSet.of(EnumC8378bc.STRING_IN_UTF8, EnumC8378bc.LOAD_CLASS, enumC8378bc, enumC8378bc2, enumC8378bc3, enumC8378bc4);
            enumSetOf.getClass();
            c8401bz.m44425a(C20801p0.m97713h(enumSetOf, C20771a0.m97538d0(EnumC8378bc.f40730N, set)), aVar2);
            C8400by.a aVar3 = C8400by.f40873a;
            C8400by.a aVar4 = C8400by.f40873a;
            return aVar2.m44485a(c8394bs, c8371ax);
        }

        public /* synthetic */ b(byte b10) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m44486a(long j10) {
            int i10 = 0;
            while (j10 != 0) {
                j10 >>= 8;
                i10++;
            }
            return i10;
        }
    }

    public /* synthetic */ C8412cj(int i10, C8432dc c8432dc, C8430da c8430da, C8421cs c8421cs, C8421cs c8421cs2, C8421cs c8421cs3, C8421cs c8421cs4, List list, C8394bs c8394bs, int i11, int i12, int i13, int i14, boolean z10, C8408cf c8408cf, int i15, byte b10) {
        this(i10, c8432dc, c8430da, c8421cs, c8421cs2, c8421cs3, c8421cs4, list, c8394bs, i11, i12, i13, i14, z10, c8408cf, i15);
    }

    /* JADX INFO: renamed from: a */
    public final String m44479a(long j10, long j11) {
        String strM44476d = m44476d(j11);
        if (this.f40941k != null) {
            String strM44422a = this.f40941k.m44422a(m44476d(this.f40938h.m44587b(j10)), strM44476d);
            if (strM44422a != null) {
                return strM44422a;
            }
        }
        return strM44476d;
    }

    /* JADX INFO: renamed from: a */
    public final String m44478a(long j10) {
        String strM44421a;
        String strM44476d = m44476d(this.f40938h.m44587b(j10));
        C8394bs c8394bs = this.f40941k;
        String str = (c8394bs == null || (strM44421a = c8394bs.m44421a(strM44476d)) == null) ? strM44476d : strM44421a;
        return this.f40946p ? C19606c0.m93823P(str, '/', '.', false, 4, null) : str;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<C8431db<AbstractC8415cm.b>> m44480a() {
        return C19138v.m92599G(this.f40933b.m44529a(), new c());
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC8415cm.a m44474a(C8406cd c8406cd) {
        return new AbstractC8415cm.a(c8406cd.m44434a(this.f40936f), c8406cd.m44435b(), c8406cd.m44436c(), c8406cd.m44434a(this.f40942l), (int) c8406cd.m44434a(this.f40947q));
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cj$a */
    public static final class a implements InterfaceC8392bq {

        /* JADX INFO: renamed from: b */
        private final int f40948b;

        /* JADX INFO: renamed from: c */
        private final int f40949c;

        /* JADX INFO: renamed from: d */
        private final int f40950d;

        /* JADX INFO: renamed from: e */
        private final C8432dc<String> f40951e;

        /* JADX INFO: renamed from: f */
        private final C8430da f40952f;

        /* JADX INFO: renamed from: g */
        private final byte[] f40953g;

        /* JADX INFO: renamed from: h */
        private int f40954h;

        /* JADX INFO: renamed from: i */
        private final C8423cu f40955i;

        /* JADX INFO: renamed from: j */
        private final C8423cu f40956j;

        /* JADX INFO: renamed from: k */
        private final C8423cu f40957k;

        /* JADX INFO: renamed from: l */
        private final C8423cu f40958l;

        /* JADX INFO: renamed from: m */
        private final List<AbstractC8363ap> f40959m;

        /* JADX INFO: renamed from: n */
        private final int f40960n;

        /* JADX INFO: renamed from: o */
        private final int f40961o;

        /* JADX INFO: renamed from: p */
        private final int f40962p;

        /* JADX INFO: renamed from: q */
        private final int f40963q;

        /* JADX INFO: renamed from: r */
        private final int f40964r;

        public a(boolean z10, long j10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f40960n = i14;
            this.f40961o = i15;
            this.f40962p = i16;
            this.f40963q = i17;
            this.f40964r = i18;
            int i19 = z10 ? 8 : 4;
            this.f40948b = i19;
            b bVar = C8412cj.f40931e;
            int iM44486a = bVar.m44486a(j10);
            this.f40949c = iM44486a;
            int iM44486a2 = bVar.m44486a(i18);
            this.f40950d = iM44486a2;
            this.f40951e = new C8432dc<>();
            this.f40952f = new C8430da(i10);
            this.f40953g = new byte[i18];
            this.f40955i = new C8423cu(iM44486a + i19 + 4 + i14 + iM44486a2, z10, i10, 0.0d, 8);
            this.f40956j = new C8423cu(iM44486a + i19 + i15, z10, i11, 0.0d, 8);
            this.f40957k = new C8423cu(i19 + iM44486a + i16, z10, i12, 0.0d, 8);
            this.f40958l = new C8423cu(iM44486a + 1 + i17, z10, i13, 0.0d, 8);
            this.f40959m = new ArrayList();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8392bq
        /* JADX INFO: renamed from: a */
        public void mo44418a(EnumC8378bc enumC8378bc, long j10, C8377bb c8377bb) throws IOException {
            enumC8378bc.getClass();
            c8377bb.getClass();
            switch (C8413ck.f40975a[enumC8378bc.ordinal()]) {
                case 1:
                    this.f40951e.m44596a(c8377bb.m44354N(), c8377bb.m44362b(j10 - ((long) this.f40948b)));
                    return;
                case 2:
                    EnumC8393br enumC8393br = EnumC8393br.INT;
                    c8377bb.m44358a(enumC8393br.f40856j);
                    long jM44354N = c8377bb.m44354N();
                    c8377bb.m44358a(enumC8393br.f40856j);
                    this.f40952f.m44583a(jM44354N, c8377bb.m44354N());
                    return;
                case 3:
                    AbstractC8363ap.n nVarM44356a = c8377bb.m44356a();
                    if (nVarM44356a.mo44225a() != 0) {
                        this.f40959m.add(nVarM44356a);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    return;
                case 4:
                    AbstractC8363ap.e eVarM44360b = c8377bb.m44360b();
                    if (eVarM44360b.mo44225a() != 0) {
                        this.f40959m.add(eVarM44360b);
                    }
                    C20221e0 c20221e1 = C20221e0.f100007a;
                    return;
                case 5:
                    AbstractC8363ap.f fVarM44363c = c8377bb.m44363c();
                    if (fVarM44363c.mo44225a() != 0) {
                        this.f40959m.add(fVarM44363c);
                    }
                    C20221e0 c20221e2 = C20221e0.f100007a;
                    return;
                case 6:
                    AbstractC8363ap.d dVarM44365d = c8377bb.m44365d();
                    if (dVarM44365d.mo44225a() != 0) {
                        this.f40959m.add(dVarM44365d);
                    }
                    C20221e0 c20221e3 = C20221e0.f100007a;
                    return;
                case 7:
                    AbstractC8363ap.i iVarM44367e = c8377bb.m44367e();
                    if (iVarM44367e.mo44225a() != 0) {
                        this.f40959m.add(iVarM44367e);
                    }
                    C20221e0 c20221e4 = C20221e0.f100007a;
                    return;
                case 8:
                    AbstractC8363ap.k kVarM44369f = c8377bb.m44369f();
                    if (kVarM44369f.mo44225a() != 0) {
                        this.f40959m.add(kVarM44369f);
                    }
                    C20221e0 c20221e5 = C20221e0.f100007a;
                    return;
                case 9:
                    AbstractC8363ap.l lVarM44371g = c8377bb.m44371g();
                    if (lVarM44371g.mo44225a() != 0) {
                        this.f40959m.add(lVarM44371g);
                    }
                    C20221e0 c20221e6 = C20221e0.f100007a;
                    return;
                case 10:
                    AbstractC8363ap.h hVarM44373h = c8377bb.m44373h();
                    if (hVarM44373h.mo44225a() != 0) {
                        this.f40959m.add(hVarM44373h);
                    }
                    C20221e0 c20221e7 = C20221e0.f100007a;
                    return;
                case 11:
                    AbstractC8363ap.m mVarM44375i = c8377bb.m44375i();
                    if (mVarM44375i.mo44225a() != 0) {
                        this.f40959m.add(mVarM44375i);
                    }
                    C20221e0 c20221e8 = C20221e0.f100007a;
                    return;
                case 12:
                    AbstractC8363ap.c cVarM44377j = c8377bb.m44377j();
                    if (cVarM44377j.mo44225a() != 0) {
                        this.f40959m.add(cVarM44377j);
                    }
                    C20221e0 c20221e9 = C20221e0.f100007a;
                    return;
                case 13:
                    AbstractC8363ap.b bVarM44379k = c8377bb.m44379k();
                    if (bVarM44379k.mo44225a() != 0) {
                        this.f40959m.add(bVarM44379k);
                    }
                    C20221e0 c20221e10 = C20221e0.f100007a;
                    return;
                case 14:
                    AbstractC8363ap.a aVarM44381l = c8377bb.m44381l();
                    if (aVarM44381l.mo44225a() != 0) {
                        this.f40959m.add(aVarM44381l);
                    }
                    C20221e0 c20221e11 = C20221e0.f100007a;
                    return;
                case 15:
                    AbstractC8363ap.j jVarM44382m = c8377bb.m44382m();
                    if (jVarM44382m.mo44225a() != 0) {
                        this.f40959m.add(jVarM44382m);
                    }
                    C20221e0 c20221e12 = C20221e0.f100007a;
                    return;
                case 16:
                    AbstractC8363ap.p pVarM44383n = c8377bb.m44383n();
                    if (pVarM44383n.mo44225a() != 0) {
                        this.f40959m.add(pVarM44383n);
                    }
                    C20221e0 c20221e13 = C20221e0.f100007a;
                    return;
                case 17:
                    AbstractC8363ap.g gVarM44384o = c8377bb.m44384o();
                    if (gVarM44384o.mo44225a() != 0) {
                        this.f40959m.add(gVarM44384o);
                    }
                    C20221e0 c20221e14 = C20221e0.f100007a;
                    return;
                case 18:
                    AbstractC8363ap.o oVarM44385p = c8377bb.m44385p();
                    if (oVarM44385p.mo44225a() != 0) {
                        this.f40959m.add(oVarM44385p);
                    }
                    C20221e0 c20221e15 = C20221e0.f100007a;
                    return;
                case 19:
                    long j11 = c8377bb.f40714a;
                    long jM44354N2 = c8377bb.m44354N();
                    c8377bb.m44358a(EnumC8393br.INT.f40856j);
                    long jM44354N3 = c8377bb.m44354N();
                    c8377bb.m44358a(this.f40948b * 5);
                    int iM44347G = c8377bb.m44347G();
                    c8377bb.m44391v();
                    int i10 = this.f40954h;
                    long j12 = c8377bb.f40714a;
                    int i11 = 2;
                    m44484a(c8377bb, 2);
                    int iM44483a = m44483a() & 65535;
                    int i12 = 0;
                    while (i12 < iM44483a) {
                        m44484a(c8377bb, this.f40948b);
                        m44484a(c8377bb, 1);
                        int i13 = this.f40953g[this.f40954h - 1] & 255;
                        if (i13 == 2) {
                            m44484a(c8377bb, this.f40948b);
                        } else {
                            m44484a(c8377bb, ((Number) C20795m0.m97643i(EnumC8393br.f40853m, Integer.valueOf(i13))).intValue());
                        }
                        i12++;
                        i11 = 2;
                    }
                    m44484a(c8377bb, i11);
                    int iM44483a2 = m44483a() & 65535;
                    for (int i14 = 0; i14 < iM44483a2; i14++) {
                        m44484a(c8377bb, this.f40948b);
                        m44484a(c8377bb, 1);
                    }
                    long j13 = c8377bb.f40714a;
                    int i15 = (int) (j13 - j12);
                    C8423cu.a aVarM44540a = this.f40955i.m44540a(jM44354N2);
                    aVarM44540a.m44545a(j11, this.f40949c);
                    aVarM44540a.m44544a(jM44354N3);
                    aVarM44540a.m44543a(iM44347G);
                    aVarM44540a.m44545a(j13 - j11, this.f40960n);
                    aVarM44540a.m44545a(i10, this.f40950d);
                    C20221e0 c20221e16 = C20221e0.f100007a;
                    int i16 = i10 + i15;
                    if (i16 == this.f40954h) {
                        return;
                    }
                    throw new IllegalArgumentException(("Expected " + this.f40954h + " to have moved by " + i15 + " and be equal to " + i16).toString());
                case 20:
                    long j14 = c8377bb.f40714a;
                    long jM44354N4 = c8377bb.m44354N();
                    c8377bb.m44358a(EnumC8393br.INT.f40856j);
                    long jM44354N5 = c8377bb.m44354N();
                    c8377bb.m44358a(c8377bb.m44347G());
                    long j15 = c8377bb.f40714a - j14;
                    C8423cu.a aVarM44540a2 = this.f40956j.m44540a(jM44354N4);
                    aVarM44540a2.m44545a(j14, this.f40949c);
                    aVarM44540a2.m44544a(jM44354N5);
                    aVarM44540a2.m44545a(j15, this.f40961o);
                    C20221e0 c20221e17 = C20221e0.f100007a;
                    return;
                case 21:
                    long j16 = c8377bb.f40714a;
                    long jM44354N6 = c8377bb.m44354N();
                    c8377bb.m44358a(EnumC8393br.INT.f40856j);
                    int iM44347G2 = c8377bb.m44347G();
                    long jM44354N7 = c8377bb.m44354N();
                    c8377bb.m44358a(this.f40948b * iM44347G2);
                    long j17 = c8377bb.f40714a - j16;
                    C8423cu.a aVarM44540a3 = this.f40957k.m44540a(jM44354N6);
                    aVarM44540a3.m44545a(j16, this.f40949c);
                    aVarM44540a3.m44544a(jM44354N7);
                    aVarM44540a3.m44545a(j17, this.f40962p);
                    C20221e0 c20221e18 = C20221e0.f100007a;
                    return;
                case 22:
                    long j18 = c8377bb.f40714a;
                    long jM44354N8 = c8377bb.m44354N();
                    c8377bb.m44358a(EnumC8393br.INT.f40856j);
                    int iM44347G3 = c8377bb.m44347G();
                    EnumC8393br enumC8393br2 = (EnumC8393br) C20795m0.m97643i(EnumC8393br.f40854n, Integer.valueOf(c8377bb.m44345E()));
                    c8377bb.m44358a(iM44347G3 * enumC8393br2.f40856j);
                    long j19 = c8377bb.f40714a - j18;
                    C8423cu.a aVarM44540a4 = this.f40958l.m44540a(jM44354N8);
                    aVarM44540a4.m44545a(j18, this.f40949c);
                    aVarM44540a4.m44542a((byte) enumC8393br2.ordinal());
                    aVarM44540a4.m44545a(j19, this.f40963q);
                    C20221e0 c20221e19 = C20221e0.f100007a;
                    return;
                default:
                    return;
            }
        }

        /* JADX INFO: renamed from: a */
        private final short m44483a() {
            byte[] bArr = this.f40953g;
            int i10 = this.f40954h;
            return (short) ((bArr[i10 - 1] & 255) | ((bArr[i10 - 2] & 255) << 8));
        }

        /* JADX INFO: renamed from: a */
        private final void m44484a(C8377bb c8377bb, int i10) {
            int i11 = 1;
            if (1 > i10) {
                return;
            }
            while (true) {
                byte[] bArr = this.f40953g;
                int i12 = this.f40954h;
                this.f40954h = i12 + 1;
                bArr[i12] = c8377bb.m44349I();
                if (i11 == i10) {
                    return;
                } else {
                    i11++;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final C8412cj m44485a(C8394bs c8394bs, C8371ax c8371ax) {
            c8371ax.getClass();
            if (this.f40954h == this.f40953g.length) {
                C8421cs c8421csM44539a = this.f40956j.m44539a();
                C8421cs c8421csM44539a2 = this.f40957k.m44539a();
                C8421cs c8421csM44539a3 = this.f40958l.m44539a();
                return new C8412cj(this.f40949c, this.f40951e, this.f40952f, this.f40955i.m44539a(), c8421csM44539a, c8421csM44539a2, c8421csM44539a3, this.f40959m, c8394bs, this.f40960n, this.f40961o, this.f40962p, this.f40963q, c8371ax.f40626b != EnumC8379bd.ANDROID, new C8408cf(this.f40948b, this.f40953g), this.f40950d, (byte) 0);
            }
            C18208a1.m88517a("Read ", this.f40954h, " into fields bytes instead of expected ", this.f40953g.length);
            return null;
        }
    }
}
