package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.net.Uri;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11869f;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class du0 extends xt0 implements ni5 {

    /* JADX INFO: renamed from: o */
    public static final AtomicInteger f46177o = new AtomicInteger(0);

    /* JADX INFO: renamed from: d */
    public String f46178d;

    /* JADX INFO: renamed from: e */
    public final hs0 f46179e;

    /* JADX INFO: renamed from: f */
    public boolean f46180f;

    /* JADX INFO: renamed from: g */
    public final cu0 f46181g;

    /* JADX INFO: renamed from: h */
    public final ft0 f46182h;

    /* JADX INFO: renamed from: i */
    public ByteBuffer f46183i;

    /* JADX INFO: renamed from: j */
    public boolean f46184j;

    /* JADX INFO: renamed from: k */
    public final Object f46185k;

    /* JADX INFO: renamed from: l */
    public final String f46186l;

    /* JADX INFO: renamed from: m */
    public final int f46187m;

    /* JADX INFO: renamed from: n */
    public boolean f46188n;

    public du0(is0 is0Var, hs0 hs0Var) {
        super(is0Var);
        this.f46179e = hs0Var;
        this.f46181g = new cu0();
        this.f46182h = new ft0();
        this.f46185k = new Object();
        this.f46186l = (String) e64.m48572d(is0Var != null ? is0Var.mo50855O0() : null).mo48573a("");
        this.f46187m = is0Var != null ? is0Var.mo50861g() : 0;
        f46177o.incrementAndGet();
    }

    /* JADX INFO: renamed from: B */
    public static final String m48357B(String str) {
        return "cache:".concat(String.valueOf(C0186f.m861r(str)));
    }

    /* JADX INFO: renamed from: v */
    public static int m48358v() {
        return f46177o.get();
    }

    /* JADX INFO: renamed from: A */
    public final ByteBuffer m48359A() {
        synchronized (this.f46185k) {
            try {
                ByteBuffer byteBuffer = this.f46183i;
                if (byteBuffer != null && !this.f46184j) {
                    byteBuffer.flip();
                    this.f46184j = true;
                }
                this.f46180f = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f46183i;
    }

    /* JADX INFO: renamed from: C */
    public final void m48360C() {
        int iM47941a = (int) this.f46181g.m47941a();
        int iM49446a = (int) this.f46182h.m49446a(this.f46183i);
        int iPosition = this.f46183i.position();
        int iRound = Math.round(iM49446a * (iPosition / iM47941a));
        int iM58781G = zr0.m58781G();
        int iM58782H = zr0.m58782H();
        String str = this.f46178d;
        m57968q(str, m48357B(str), iPosition, iM47941a, iRound, iM49446a, iRound > 0, iM58781G, iM58782H);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: d */
    public final boolean mo46577d(String str) {
        String str2;
        String str3;
        InterfaceC18466e interfaceC18466e;
        this.f46178d = str;
        String str4 = C11869f.f67394U;
        String strM48357B = m48357B(str);
        try {
            c55 c55Var = new c55();
            c55Var.m47636a(this.f59880b);
            hs0 hs0Var = this.f46179e;
            c55Var.m47637b(hs0Var.f49447d);
            c55Var.m47638c(hs0Var.f49448e);
            c55Var.m47639d(true);
            c55Var.m47640e(this);
            ux4 ux4VarMo46011k = c55Var.mo46011k();
            if (hs0Var.f49452i) {
                ux4VarMo46011k = new dt0(this.f59879a, ux4VarMo46011k, this.f46186l, this.f46187m, null, null);
            }
            ux4VarMo46011k.mo46823b(new z15(Uri.parse(str), 0L, -1L, null));
            is0 is0Var = (is0) this.f59881c.get();
            if (is0Var != null) {
                is0Var.mo50859d0(strM48357B, this);
            }
            InterfaceC18466e interfaceC18466eM92449o = C19070s.m92449o();
            long jMo89628b = interfaceC18466eM92449o.mo89628b();
            long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f44116s0)).longValue();
            long jLongValue2 = ((Long) C19327a0.m93451c().m58502d(b40.f44098r0)).longValue();
            this.f46183i = ByteBuffer.allocate(hs0Var.f49446c);
            byte[] bArr = new byte[8192];
            long j10 = jMo89628b;
            while (true) {
                str2 = str4;
                try {
                    int iMo46821U0 = ux4VarMo46011k.mo46821U0(bArr, 0, Math.min(this.f46183i.remaining(), 8192));
                    if (iMo46821U0 == -1) {
                        this.f46188n = true;
                        m57970s(str, strM48357B, (int) this.f46182h.m49446a(this.f46183i));
                        break;
                    }
                    synchronized (this.f46185k) {
                        interfaceC18466e = interfaceC18466eM92449o;
                        try {
                            if (!this.f46180f) {
                                this.f46183i.put(bArr, 0, iMo46821U0);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (this.f46183i.remaining() <= 0) {
                        m48360C();
                        break;
                    }
                    str3 = this.f46180f;
                    try {
                        if (str3 != 0) {
                            int iLimit = this.f46183i.limit();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iLimit).length() + 24);
                            sb2.append("Precache abort at ");
                            sb2.append(iLimit);
                            sb2.append(" bytes");
                            throw new IOException(sb2.toString());
                        }
                        long jMo89628b2 = interfaceC18466e.mo89628b();
                        if (jMo89628b2 - j10 >= jLongValue) {
                            m48360C();
                            j10 = jMo89628b2;
                        }
                        if (jMo89628b2 - jMo89628b > 1000 * jLongValue2) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(jLongValue2).length() + 29);
                            sb3.append("Timeout exceeded. Limit: ");
                            sb3.append(jLongValue2);
                            sb3.append(" sec");
                            throw new IOException(sb3.toString());
                        }
                        str4 = str2;
                        interfaceC18466eM92449o = interfaceC18466e;
                        jMo89628b = jMo89628b;
                    } catch (Exception e10) {
                        e = e10;
                        String canonicalName = e.getClass().getCanonicalName();
                        String message = e.getMessage();
                        StringBuilder sb4 = new StringBuilder(String.valueOf(canonicalName).length() + 1 + String.valueOf(message).length());
                        sb4.append(canonicalName);
                        sb4.append(SystemInfoUtil.COLON);
                        sb4.append(message);
                        String string = sb4.toString();
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 34 + string.length());
                        sb5.append("Failed to preload url ");
                        sb5.append(str);
                        sb5.append(" Exception: ");
                        sb5.append(string);
                        String string2 = sb5.toString();
                        int i10 = C21183m1.f102850b;
                        C0195o.m907f(string2);
                        m57971t(str, strM48357B, str3, string);
                        return false;
                    }
                } catch (Exception e11) {
                    e = e11;
                    str3 = str2;
                    String canonicalName2 = e.getClass().getCanonicalName();
                    String message2 = e.getMessage();
                    StringBuilder sb6 = new StringBuilder(String.valueOf(canonicalName2).length() + 1 + String.valueOf(message2).length());
                    sb6.append(canonicalName2);
                    sb6.append(SystemInfoUtil.COLON);
                    sb6.append(message2);
                    String string3 = sb6.toString();
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 34 + string3.length());
                    sb7.append("Failed to preload url ");
                    sb7.append(str);
                    sb7.append(" Exception: ");
                    sb7.append(string3);
                    String string4 = sb7.toString();
                    int i11 = C21183m1.f102850b;
                    C0195o.m907f(string4);
                    m57971t(str, strM48357B, str3, string3);
                    return false;
                }
            }
            return true;
        } catch (Exception e12) {
            e = e12;
            str2 = str4;
        }
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: h */
    public final void mo46621h(ux4 ux4Var, z15 z15Var, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: l */
    public final void mo46578l() {
        this.f46180f = true;
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: m */
    public final void mo46624m(ux4 ux4Var, z15 z15Var, boolean z10, int i10) {
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: o */
    public final void mo46626o(ux4 ux4Var, z15 z15Var, boolean z10) {
        if (ux4Var instanceof i95) {
            this.f46181g.m47942b((i95) ux4Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.ni5
    /* JADX INFO: renamed from: p */
    public final void mo46627p(ux4 ux4Var, z15 z15Var, boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.xt0, com.google.android.gms.common.api.InterfaceC8630h
    public final void release() {
        f46177o.decrementAndGet();
    }

    /* JADX INFO: renamed from: w */
    public final String m48361w() {
        return this.f46178d;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m48362z() {
        return this.f46188n;
    }
}
