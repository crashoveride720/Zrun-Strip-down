package com.efs.sdk.memleaksdk.monitor.internal;

import com.google.gson.C10590a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.C15511k;
import kotlin.jvm.internal.C15513l;
import p490n6.C16412h0;
import p687vo.C19605c;
import p739xn.C20238t;
import p765yn.C20795m0;
import p765yn.C20810y;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bb */
/* JADX INFO: loaded from: classes3.dex */
public final class C8377bb {

    /* JADX INFO: renamed from: c */
    public static final a f40699c = new a(0);

    /* JADX INFO: renamed from: f */
    private static final int f40700f;

    /* JADX INFO: renamed from: g */
    private static final int f40701g;

    /* JADX INFO: renamed from: h */
    private static final int f40702h;

    /* JADX INFO: renamed from: i */
    private static final int f40703i;

    /* JADX INFO: renamed from: j */
    private static final int f40704j;

    /* JADX INFO: renamed from: k */
    private static final int f40705k;

    /* JADX INFO: renamed from: l */
    private static final int f40706l;

    /* JADX INFO: renamed from: m */
    private static final int f40707m;

    /* JADX INFO: renamed from: n */
    private static final int f40708n;

    /* JADX INFO: renamed from: o */
    private static final int f40709o;

    /* JADX INFO: renamed from: p */
    private static final int f40710p;

    /* JADX INFO: renamed from: q */
    private static final int f40711q;

    /* JADX INFO: renamed from: r */
    private static final int f40712r;

    /* JADX INFO: renamed from: s */
    private static final int f40713s;

    /* JADX INFO: renamed from: a */
    public long f40714a;

    /* JADX INFO: renamed from: b */
    final int[] f40715b;

    /* JADX INFO: renamed from: d */
    private final int f40716d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC8445n f40717e;

    static {
        EnumC8393br enumC8393br = EnumC8393br.BOOLEAN;
        f40700f = enumC8393br.f40856j;
        EnumC8393br enumC8393br2 = EnumC8393br.CHAR;
        f40701g = enumC8393br2.f40856j;
        EnumC8393br enumC8393br3 = EnumC8393br.BYTE;
        f40702h = enumC8393br3.f40856j;
        EnumC8393br enumC8393br4 = EnumC8393br.SHORT;
        f40703i = enumC8393br4.f40856j;
        EnumC8393br enumC8393br5 = EnumC8393br.INT;
        f40704j = enumC8393br5.f40856j;
        EnumC8393br enumC8393br6 = EnumC8393br.LONG;
        f40705k = enumC8393br6.f40856j;
        f40706l = enumC8393br.f40855i;
        f40707m = enumC8393br2.f40855i;
        f40708n = EnumC8393br.FLOAT.f40855i;
        f40709o = EnumC8393br.DOUBLE.f40855i;
        f40710p = enumC8393br3.f40855i;
        f40711q = enumC8393br4.f40855i;
        f40712r = enumC8393br5.f40855i;
        f40713s = enumC8393br6.f40855i;
    }

    public C8377bb(C8371ax c8371ax, InterfaceC8445n interfaceC8445n) {
        c8371ax.getClass();
        interfaceC8445n.getClass();
        this.f40717e = interfaceC8445n;
        int i10 = c8371ax.f40627c;
        this.f40716d = i10;
        Map mapM97650p = C20795m0.m97650p(EnumC8393br.f40853m, C20238t.m95628a(2, Integer.valueOf(i10)));
        Object objM97752M = C20810y.m97752M(mapM97650p.keySet());
        objM97752M.getClass();
        int iIntValue = ((Number) objM97752M).intValue() + 1;
        int[] iArr = new int[iIntValue];
        for (int i11 = 0; i11 < iIntValue; i11++) {
            Integer num = (Integer) mapM97650p.get(Integer.valueOf(i11));
            iArr[i11] = num != null ? num.intValue() : 0;
        }
        this.f40715b = iArr;
    }

    /* JADX INFO: renamed from: A */
    public final void m44341A() throws IOException {
        m44358a(this.f40716d + f40704j);
        int iM44347G = m44347G();
        int i10 = this.f40716d;
        m44358a(i10 + (iM44347G * i10));
    }

    /* JADX INFO: renamed from: B */
    public final void m44342B() throws IOException {
        m44358a(this.f40716d + f40704j);
        m44358a(m44347G() * this.f40715b[m44345E()]);
    }

    /* JADX INFO: renamed from: C */
    public final void m44343C() throws IOException {
        int i10 = this.f40716d;
        m44358a(i10 + i10);
    }

    /* JADX INFO: renamed from: D */
    public final long m44344D() {
        return ((long) m44347G()) & 4294967295L;
    }

    /* JADX INFO: renamed from: E */
    public final int m44345E() {
        return m44349I() & 255;
    }

    /* JADX INFO: renamed from: F */
    public final short m44346F() {
        this.f40714a += (long) f40703i;
        return this.f40717e.mo44674d();
    }

    /* JADX INFO: renamed from: G */
    public final int m44347G() {
        this.f40714a += (long) f40704j;
        return this.f40717e.mo44675e();
    }

    /* JADX INFO: renamed from: H */
    public final long m44348H() {
        this.f40714a += (long) f40705k;
        return this.f40717e.mo44676f();
    }

    /* JADX INFO: renamed from: I */
    public final byte m44349I() {
        this.f40714a += (long) f40702h;
        return this.f40717e.mo44672c();
    }

    /* JADX INFO: renamed from: J */
    public final boolean m44350J() {
        this.f40714a += (long) f40700f;
        return this.f40717e.mo44672c() != 0;
    }

    /* JADX INFO: renamed from: K */
    public final char m44351K() {
        return m44357a(f40701g, C19605c.f98124d).charAt(0);
    }

    /* JADX INFO: renamed from: L */
    public final float m44352L() {
        C15513l c15513l = C15513l.f83339a;
        return Float.intBitsToFloat(m44347G());
    }

    /* JADX INFO: renamed from: M */
    public final double m44353M() {
        C15511k c15511k = C15511k.f83336a;
        return Double.longBitsToDouble(m44348H());
    }

    /* JADX INFO: renamed from: N */
    public final long m44354N() {
        int i10 = this.f40716d;
        if (i10 == 1) {
            return m44349I();
        }
        if (i10 == 2) {
            return m44346F();
        }
        if (i10 == 4) {
            return m44347G();
        }
        if (i10 == 8) {
            return m44348H();
        }
        C16412h0.m82600a("ID Length must be 1, 2, 4, or 8");
        return 0L;
    }

    /* JADX INFO: renamed from: O */
    public final int m44355O() {
        return m44346F() & 65535;
    }

    /* JADX INFO: renamed from: a */
    public final String m44357a(int i10, Charset charset) throws IOException {
        charset.getClass();
        long j10 = i10;
        this.f40714a += j10;
        String strMo44665a = this.f40717e.mo44665a(j10, charset);
        strMo44665a.getClass();
        return strMo44665a;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC8404cb m44361b(int i10) {
        if (i10 == 2) {
            return new AbstractC8404cb.i(m44354N());
        }
        if (i10 == f40706l) {
            return new AbstractC8404cb.a(m44350J());
        }
        if (i10 == f40707m) {
            return new AbstractC8404cb.c(m44351K());
        }
        if (i10 == f40708n) {
            return new AbstractC8404cb.f(m44352L());
        }
        if (i10 == f40709o) {
            return new AbstractC8404cb.e(m44353M());
        }
        if (i10 == f40710p) {
            return new AbstractC8404cb.b(m44349I());
        }
        if (i10 == f40711q) {
            return new AbstractC8404cb.j(m44346F());
        }
        if (i10 == f40712r) {
            return new AbstractC8404cb.g(m44347G());
        }
        if (i10 == f40713s) {
            return new AbstractC8404cb.h(m44348H());
        }
        C10590a.m61652a("Unknown type ", i10);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC8363ap.f m44363c() {
        return new AbstractC8363ap.f(m44354N(), m44347G(), m44347G());
    }

    /* JADX INFO: renamed from: d */
    public final boolean[] m44366d(int i10) {
        boolean[] zArr = new boolean[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            zArr[i11] = m44349I() != 0;
        }
        return zArr;
    }

    /* JADX INFO: renamed from: e */
    public final char[] m44368e(int i10) {
        char[] cArr = new char[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            cArr[i11] = m44351K();
        }
        return cArr;
    }

    /* JADX INFO: renamed from: f */
    public final float[] m44370f(int i10) {
        float[] fArr = new float[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fArr[i11] = m44352L();
        }
        return fArr;
    }

    /* JADX INFO: renamed from: g */
    public final double[] m44372g(int i10) {
        double[] dArr = new double[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            dArr[i11] = m44353M();
        }
        return dArr;
    }

    /* JADX INFO: renamed from: h */
    public final short[] m44374h(int i10) {
        short[] sArr = new short[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            sArr[i11] = m44346F();
        }
        return sArr;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC8363ap.m m44375i() {
        return new AbstractC8363ap.m(m44354N(), m44347G(), m44347G());
    }

    /* JADX INFO: renamed from: j */
    public final long[] m44378j(int i10) {
        long[] jArr = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = m44348H();
        }
        return jArr;
    }

    /* JADX INFO: renamed from: k */
    public final byte[] m44380k(int i10) throws IOException {
        long j10 = i10;
        this.f40714a += j10;
        byte[] bArrMo44671b = this.f40717e.mo44671b(j10);
        bArrMo44671b.getClass();
        return bArrMo44671b;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC8363ap.a m44381l() {
        return new AbstractC8363ap.a(m44354N());
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC8363ap.j m44382m() {
        return new AbstractC8363ap.j(m44354N());
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC8363ap.p m44383n() {
        return new AbstractC8363ap.p(m44354N());
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC8363ap.g m44384o() {
        return new AbstractC8363ap.g(m44354N(), m44347G(), m44347G());
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC8363ap.o m44385p() {
        return new AbstractC8363ap.o(m44354N());
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC8376ba.a.AbstractC21549a.b m44386q() {
        return new AbstractC8376ba.a.AbstractC21549a.b(m44354N(), m44347G(), m44354N(), m44380k(m44347G()));
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC8376ba.a.AbstractC21549a.C21550a m44387r() throws IOException {
        C8377bb c8377bb = this;
        long jM44354N = c8377bb.m44354N();
        int iM44347G = c8377bb.m44347G();
        long jM44354N2 = c8377bb.m44354N();
        long jM44354N3 = c8377bb.m44354N();
        long jM44354N4 = c8377bb.m44354N();
        long jM44354N5 = c8377bb.m44354N();
        c8377bb.m44354N();
        c8377bb.m44354N();
        int iM44347G2 = c8377bb.m44347G();
        int iM44355O = c8377bb.m44355O();
        for (int i10 = 0; i10 < iM44355O; i10++) {
            c8377bb.m44358a(f40703i);
            c8377bb.m44358a(c8377bb.f40715b[c8377bb.m44345E()]);
        }
        int iM44355O2 = c8377bb.m44355O();
        ArrayList arrayList = new ArrayList(iM44355O2);
        int i11 = 0;
        while (i11 < iM44355O2) {
            int i12 = iM44355O2;
            long jM44354N6 = c8377bb.m44354N();
            int iM44345E = c8377bb.m44345E();
            arrayList.add(new AbstractC8376ba.a.AbstractC21549a.C21550a.b(jM44354N6, iM44345E, c8377bb.m44361b(iM44345E)));
            i11++;
            c8377bb = this;
            jM44354N = jM44354N;
            iM44355O2 = i12;
            iM44347G = iM44347G;
        }
        long j10 = jM44354N;
        int i13 = iM44347G;
        int iM44355O3 = m44355O();
        ArrayList arrayList2 = new ArrayList(iM44355O3);
        int i14 = 0;
        while (i14 < iM44355O3) {
            arrayList2.add(new AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a(m44354N(), m44345E()));
            i14++;
            iM44355O3 = iM44355O3;
        }
        return new AbstractC8376ba.a.AbstractC21549a.C21550a(j10, i13, jM44354N2, jM44354N3, jM44354N4, jM44354N5, iM44347G2, arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC8376ba.a.AbstractC21549a.d m44388s() {
        long jM44354N = m44354N();
        int iM44347G = m44347G();
        int iM44347G2 = m44347G();
        int iM44345E = m44345E();
        if (iM44345E == f40706l) {
            return new AbstractC8376ba.a.AbstractC21549a.d.C21552a(jM44354N, iM44347G, m44366d(iM44347G2));
        }
        if (iM44345E == f40707m) {
            return new AbstractC8376ba.a.AbstractC21549a.d.c(jM44354N, iM44347G, m44368e(iM44347G2));
        }
        if (iM44345E == f40708n) {
            return new AbstractC8376ba.a.AbstractC21549a.d.e(jM44354N, iM44347G, m44370f(iM44347G2));
        }
        if (iM44345E == f40709o) {
            return new AbstractC8376ba.a.AbstractC21549a.d.C21553d(jM44354N, iM44347G, m44372g(iM44347G2));
        }
        if (iM44345E == f40710p) {
            return new AbstractC8376ba.a.AbstractC21549a.d.b(jM44354N, iM44347G, m44380k(iM44347G2));
        }
        if (iM44345E == f40711q) {
            return new AbstractC8376ba.a.AbstractC21549a.d.h(jM44354N, iM44347G, m44374h(iM44347G2));
        }
        if (iM44345E == f40712r) {
            return new AbstractC8376ba.a.AbstractC21549a.d.f(jM44354N, iM44347G, m44376i(iM44347G2));
        }
        if (iM44345E == f40713s) {
            return new AbstractC8376ba.a.AbstractC21549a.d.g(jM44354N, iM44347G, m44378j(iM44347G2));
        }
        C10590a.m61652a("Unexpected type ", iM44345E);
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC8376ba.a.AbstractC21549a.c m44389t() {
        return new AbstractC8376ba.a.AbstractC21549a.c(m44354N(), m44347G(), m44354N(), m44364c(m44347G()));
    }

    /* JADX INFO: renamed from: u */
    public final void m44390u() throws IOException {
        m44358a((f40704j * 2) + (this.f40716d * 7));
        m44391v();
    }

    /* JADX INFO: renamed from: v */
    public final void m44391v() throws IOException {
        int iM44355O = m44355O();
        for (int i10 = 0; i10 < iM44355O; i10++) {
            m44358a(EnumC8393br.SHORT.f40856j);
            m44358a(this.f40715b[m44345E()]);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m44392w() throws IOException {
        int iM44355O = m44355O();
        for (int i10 = 0; i10 < iM44355O; i10++) {
            m44358a(this.f40716d);
            int iM44345E = m44345E();
            m44358a(iM44345E == 2 ? this.f40716d : ((Number) C20795m0.m97643i(EnumC8393br.f40853m, Integer.valueOf(iM44345E))).intValue());
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m44393x() throws IOException {
        m44358a((this.f40716d + 1) * m44355O());
    }

    /* JADX INFO: renamed from: y */
    public final void m44394y() throws IOException {
        int i10 = this.f40716d;
        m44358a(f40704j + i10 + i10);
        m44358a(m44347G());
    }

    /* JADX INFO: renamed from: z */
    public final void m44395z() throws IOException {
        int i10 = this.f40716d;
        int i11 = f40704j;
        m44358a(i10 + i11 + i10 + i10 + i10 + i10 + i10 + i10 + i11);
        int iM44355O = m44355O();
        for (int i12 = 0; i12 < iM44355O; i12++) {
            m44358a(f40703i);
            m44358a(this.f40715b[m44345E()]);
        }
        int iM44355O2 = m44355O();
        for (int i13 = 0; i13 < iM44355O2; i13++) {
            m44358a(this.f40716d);
            m44358a(this.f40715b[m44345E()]);
        }
        m44358a(m44355O() * (this.f40716d + f40702h));
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bb$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC8363ap.i m44367e() {
        return new AbstractC8363ap.i(m44354N(), m44347G());
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC8363ap.k m44369f() {
        return new AbstractC8363ap.k(m44354N());
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC8363ap.l m44371g() {
        return new AbstractC8363ap.l(m44354N(), m44347G());
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC8363ap.h m44373h() {
        return new AbstractC8363ap.h(m44354N());
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC8363ap.c m44377j() {
        return new AbstractC8363ap.c(m44354N());
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC8363ap.b m44379k() {
        return new AbstractC8363ap.b(m44354N());
    }

    /* JADX INFO: renamed from: c */
    public final long[] m44364c(int i10) {
        long[] jArr = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = m44354N();
        }
        return jArr;
    }

    /* JADX INFO: renamed from: i */
    public final int[] m44376i(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = m44347G();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m44358a(int i10) throws IOException {
        long j10 = i10;
        this.f40714a += j10;
        this.f40717e.mo44673c(j10);
    }

    /* JADX INFO: renamed from: a */
    public final void m44359a(long j10) throws IOException {
        this.f40714a += j10;
        this.f40717e.mo44673c(j10);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC8363ap.d m44365d() {
        return new AbstractC8363ap.d(m44354N(), m44347G(), m44347G());
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC8363ap.n m44356a() {
        return new AbstractC8363ap.n(m44354N());
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC8363ap.e m44360b() {
        return new AbstractC8363ap.e(m44354N(), m44354N());
    }

    /* JADX INFO: renamed from: b */
    public final String m44362b(long j10) throws IOException {
        this.f40714a += j10;
        String strMo44664a = this.f40717e.mo44664a(j10);
        strMo44664a.getClass();
        return strMo44664a;
    }
}
