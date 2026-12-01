package com.efs.sdk.memleaksdk.monitor.internal;

import com.google.gson.C10590a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15511k;
import kotlin.jvm.internal.C15513l;
import p490n6.C16412h0;
import p765yn.C20795m0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cf */
/* JADX INFO: loaded from: classes3.dex */
public final class C8408cf {

    /* JADX INFO: renamed from: a */
    public static final a f40900a = new a(0);

    /* JADX INFO: renamed from: e */
    private static final int f40901e = EnumC8393br.BOOLEAN.f40855i;

    /* JADX INFO: renamed from: f */
    private static final int f40902f = EnumC8393br.CHAR.f40855i;

    /* JADX INFO: renamed from: g */
    private static final int f40903g = EnumC8393br.FLOAT.f40855i;

    /* JADX INFO: renamed from: h */
    private static final int f40904h = EnumC8393br.DOUBLE.f40855i;

    /* JADX INFO: renamed from: i */
    private static final int f40905i = EnumC8393br.BYTE.f40855i;

    /* JADX INFO: renamed from: j */
    private static final int f40906j = EnumC8393br.SHORT.f40855i;

    /* JADX INFO: renamed from: k */
    private static final int f40907k = EnumC8393br.INT.f40855i;

    /* JADX INFO: renamed from: l */
    private static final int f40908l = EnumC8393br.LONG.f40855i;

    /* JADX INFO: renamed from: b */
    private int f40909b;

    /* JADX INFO: renamed from: c */
    private final int f40910c;

    /* JADX INFO: renamed from: d */
    private final byte[] f40911d;

    public C8408cf(int i10, byte[] bArr) {
        bArr.getClass();
        this.f40910c = i10;
        this.f40911d = bArr;
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC8404cb m44441a(int i10) {
        if (i10 == 2) {
            return new AbstractC8404cb.i(m44448g());
        }
        if (i10 == f40901e) {
            return new AbstractC8404cb.a(m44449h());
        }
        if (i10 == f40902f) {
            return new AbstractC8404cb.c((char) m44446e());
        }
        if (i10 == f40903g) {
            return new AbstractC8404cb.f(m44450i());
        }
        if (i10 == f40904h) {
            return new AbstractC8404cb.e(m44451j());
        }
        if (i10 == f40905i) {
            return new AbstractC8404cb.b(m44443b());
        }
        if (i10 == f40906j) {
            return new AbstractC8404cb.j(m44446e());
        }
        if (i10 == f40907k) {
            return new AbstractC8404cb.g(m44444c());
        }
        if (i10 == f40908l) {
            return new AbstractC8404cb.h(m44445d());
        }
        C10590a.m61652a("Unknown type ", i10);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private final int m44444c() {
        byte[] bArr = this.f40911d;
        int i10 = this.f40909b;
        int i11 = i10 + 1;
        this.f40909b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f40909b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f40909b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f40909b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    /* JADX INFO: renamed from: d */
    private final long m44445d() {
        byte[] bArr = this.f40911d;
        int i10 = this.f40909b;
        int i11 = i10 + 1;
        this.f40909b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f40909b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f40909b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f40909b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f40909b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f40909b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f40909b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f40909b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    /* JADX INFO: renamed from: e */
    private final short m44446e() {
        byte[] bArr = this.f40911d;
        int i10 = this.f40909b;
        int i11 = i10 + 1;
        this.f40909b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f40909b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    /* JADX INFO: renamed from: f */
    private final int m44447f() {
        return m44443b() & 255;
    }

    /* JADX INFO: renamed from: g */
    private final long m44448g() {
        int i10 = this.f40910c;
        if (i10 == 1) {
            return m44443b();
        }
        if (i10 == 2) {
            return m44446e();
        }
        if (i10 == 4) {
            return m44444c();
        }
        if (i10 == 8) {
            return m44445d();
        }
        C16412h0.m82600a("ID Length must be 1, 2, 4, or 8");
        return 0L;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m44449h() {
        return m44443b() != 0;
    }

    /* JADX INFO: renamed from: i */
    private final float m44450i() {
        C15513l c15513l = C15513l.f83339a;
        return Float.intBitsToFloat(m44444c());
    }

    /* JADX INFO: renamed from: j */
    private final double m44451j() {
        C15511k c15511k = C15511k.f83336a;
        return Double.longBitsToDouble(m44445d());
    }

    /* JADX INFO: renamed from: b */
    public final List<AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a> m44453b(AbstractC8415cm.a aVar) {
        aVar.getClass();
        this.f40909b = aVar.f40979c;
        m44442a();
        int iM44446e = m44446e() & 65535;
        ArrayList arrayList = new ArrayList(iM44446e);
        for (int i10 = 0; i10 < iM44446e; i10++) {
            arrayList.add(new AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a(m44448g(), m44447f()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cf$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: b */
    private final byte m44443b() {
        byte[] bArr = this.f40911d;
        int i10 = this.f40909b;
        this.f40909b = i10 + 1;
        return bArr[i10];
    }

    /* JADX INFO: renamed from: c */
    public final boolean m44454c(AbstractC8415cm.a aVar) {
        aVar.getClass();
        this.f40909b = aVar.f40979c;
        m44442a();
        int iM44446e = m44446e() & 65535;
        for (int i10 = 0; i10 < iM44446e; i10++) {
            this.f40909b += this.f40910c;
            if (m44447f() == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final List<AbstractC8376ba.a.AbstractC21549a.C21550a.b> m44452a(AbstractC8415cm.a aVar) {
        aVar.getClass();
        this.f40909b = aVar.f40979c;
        int iM44446e = m44446e() & 65535;
        ArrayList arrayList = new ArrayList(iM44446e);
        for (int i10 = 0; i10 < iM44446e; i10++) {
            long jM44448g = m44448g();
            int iM44447f = m44447f();
            arrayList.add(new AbstractC8376ba.a.AbstractC21549a.C21550a.b(jM44448g, iM44447f, m44441a(iM44447f)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private final void m44442a() {
        int iIntValue;
        int iM44446e = m44446e() & 65535;
        for (int i10 = 0; i10 < iM44446e; i10++) {
            this.f40909b += this.f40910c;
            int iM44447f = m44447f();
            int i11 = this.f40909b;
            if (iM44447f == 2) {
                iIntValue = this.f40910c;
            } else {
                iIntValue = ((Number) C20795m0.m97643i(EnumC8393br.f40853m, Integer.valueOf(iM44447f))).intValue();
            }
            this.f40909b = i11 + iIntValue;
        }
    }
}
