package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.h8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9034h8 implements InterfaceC9179l5 {

    /* JADX INFO: renamed from: a */
    public final C9292o6 f49141a;

    /* JADX INFO: renamed from: b */
    public final int f49142b;

    /* JADX INFO: renamed from: c */
    public final C9032h6 f49143c = new C9032h6();

    public /* synthetic */ C9034h8(C9292o6 c9292o6, int i10, byte[] bArr) {
        this.f49141a = c9292o6;
        this.f49142b = i10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9179l5
    /* JADX INFO: renamed from: a */
    public final C9141k5 mo50213a(InterfaceC8845c6 interfaceC8845c6, long j10) throws IOException {
        long jMo47644O0 = interfaceC8845c6.mo47644O0();
        long jM50214b = m50214b(interfaceC8845c6);
        long jMo47643M0 = interfaceC8845c6.mo47643M0();
        interfaceC8845c6.mo47646S0(Math.max(6, this.f49141a.f53680c));
        long jM50214b2 = m50214b(interfaceC8845c6);
        long jMo47643M1 = interfaceC8845c6.mo47643M0();
        if (jM50214b > j10 || jM50214b2 <= j10) {
            return jM50214b2 <= j10 ? C9141k5.m51648b(jM50214b2, jMo47643M1) : C9141k5.m51647a(jM50214b, jMo47644O0);
        }
        return C9141k5.m51649c(jMo47643M0);
    }

    /* JADX INFO: renamed from: b */
    public final long m50214b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        while (interfaceC8845c6.mo47643M0() < interfaceC8845c6.mo47645P0() - 6) {
            C9292o6 c9292o6 = this.f49141a;
            int i10 = this.f49142b;
            C9032h6 c9032h6 = this.f49143c;
            long jMo47643M0 = interfaceC8845c6.mo47643M0();
            rq2 rq2Var = new rq2(17);
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 2);
            if (rq2Var.m55245N() != i10) {
                interfaceC8845c6.mo47642K0();
                interfaceC8845c6.mo47646S0((int) (jMo47643M0 - interfaceC8845c6.mo47644O0()));
            } else {
                rq2Var.m55236E(C8957f6.m49063b(interfaceC8845c6, rq2Var.m55239H(), 2, 15) + 2);
                interfaceC8845c6.mo47642K0();
                interfaceC8845c6.mo47646S0((int) (jMo47643M0 - interfaceC8845c6.mo47644O0()));
                if (C9070i6.m50611a(rq2Var, c9292o6, i10, c9032h6)) {
                    break;
                }
            }
            interfaceC8845c6.mo47646S0(1);
        }
        if (interfaceC8845c6.mo47643M0() < interfaceC8845c6.mo47645P0() - 6) {
            return this.f49143c.f49110a;
        }
        interfaceC8845c6.mo47646S0((int) (interfaceC8845c6.mo47645P0() - interfaceC8845c6.mo47643M0()));
        return this.f49141a.f53687j;
    }
}
