package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C15511k;
import kotlin.jvm.internal.C15513l;
import p490n6.C16412h0;
import p687vo.C19605c;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ci */
/* JADX INFO: loaded from: classes3.dex */
public final class C8411ci {

    /* JADX INFO: renamed from: a */
    public static final a f40919a = new a(0);

    /* JADX INFO: renamed from: e */
    private static final int f40920e = EnumC8393br.BOOLEAN.f40855i;

    /* JADX INFO: renamed from: f */
    private static final int f40921f = EnumC8393br.CHAR.f40855i;

    /* JADX INFO: renamed from: g */
    private static final int f40922g = EnumC8393br.FLOAT.f40855i;

    /* JADX INFO: renamed from: h */
    private static final int f40923h = EnumC8393br.DOUBLE.f40855i;

    /* JADX INFO: renamed from: i */
    private static final int f40924i = EnumC8393br.BYTE.f40855i;

    /* JADX INFO: renamed from: j */
    private static final int f40925j = EnumC8393br.SHORT.f40855i;

    /* JADX INFO: renamed from: k */
    private static final int f40926k = EnumC8393br.INT.f40855i;

    /* JADX INFO: renamed from: l */
    private static final int f40927l = EnumC8393br.LONG.f40855i;

    /* JADX INFO: renamed from: b */
    private int f40928b;

    /* JADX INFO: renamed from: c */
    private final AbstractC8376ba.a.AbstractC21549a.b f40929c;

    /* JADX INFO: renamed from: d */
    private final int f40930d;

    public C8411ci(AbstractC8376ba.a.AbstractC21549a.b bVar, int i10) {
        bVar.getClass();
        this.f40929c = bVar;
        this.f40930d = i10;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m44464b() {
        byte[] bArr = this.f40929c.f40667a;
        int i10 = this.f40928b;
        byte b10 = bArr[i10];
        this.f40928b = i10 + 1;
        return b10 != ((byte) 0);
    }

    /* JADX INFO: renamed from: c */
    private final byte m44465c() {
        byte[] bArr = this.f40929c.f40667a;
        int i10 = this.f40928b;
        byte b10 = bArr[i10];
        this.f40928b = i10 + 1;
        return b10;
    }

    /* JADX INFO: renamed from: d */
    private final int m44466d() {
        int iM44439b = C8407ce.m44439b(this.f40929c.f40667a, this.f40928b);
        this.f40928b += 4;
        return iM44439b;
    }

    /* JADX INFO: renamed from: e */
    private final short m44467e() {
        short sM44438a = C8407ce.m44438a(this.f40929c.f40667a, this.f40928b);
        this.f40928b += 2;
        return sM44438a;
    }

    /* JADX INFO: renamed from: f */
    private final long m44468f() {
        long jM44440c = C8407ce.m44440c(this.f40929c.f40667a, this.f40928b);
        this.f40928b += 8;
        return jM44440c;
    }

    /* JADX INFO: renamed from: g */
    private final float m44469g() {
        C15513l c15513l = C15513l.f83339a;
        return Float.intBitsToFloat(m44466d());
    }

    /* JADX INFO: renamed from: h */
    private final double m44470h() {
        C15511k c15511k = C15511k.f83336a;
        return Double.longBitsToDouble(m44468f());
    }

    /* JADX INFO: renamed from: i */
    private final char m44471i() {
        String str = new String(this.f40929c.f40667a, this.f40928b, 2, C19605c.f98124d);
        this.f40928b += 2;
        return str.charAt(0);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC8404cb m44472a(AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a c21551a) {
        c21551a.getClass();
        int i10 = c21551a.f40663b;
        if (i10 == 2) {
            return new AbstractC8404cb.i(m44463a());
        }
        if (i10 == f40920e) {
            return new AbstractC8404cb.a(m44464b());
        }
        if (i10 == f40921f) {
            return new AbstractC8404cb.c(m44471i());
        }
        if (i10 == f40922g) {
            return new AbstractC8404cb.f(m44469g());
        }
        if (i10 == f40923h) {
            return new AbstractC8404cb.e(m44470h());
        }
        if (i10 == f40924i) {
            return new AbstractC8404cb.b(m44465c());
        }
        if (i10 == f40925j) {
            return new AbstractC8404cb.j(m44467e());
        }
        if (i10 == f40926k) {
            return new AbstractC8404cb.g(m44466d());
        }
        if (i10 == f40927l) {
            return new AbstractC8404cb.h(m44468f());
        }
        C8375b0.m44340a("Unknown type ", c21551a.f40663b);
        return null;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ci$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    private final long m44463a() {
        int i10 = this.f40930d;
        if (i10 == 1) {
            return m44465c();
        }
        if (i10 == 2) {
            return m44467e();
        }
        if (i10 == 4) {
            return m44466d();
        }
        if (i10 == 8) {
            return m44468f();
        }
        C16412h0.m82600a("ID Length must be 1, 2, 4, or 8");
        return 0L;
    }
}
