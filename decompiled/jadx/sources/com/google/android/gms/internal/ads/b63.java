package com.google.android.gms.internal.ads;

import ae.C0202v;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class b63 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ sv0 f44320a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r41 f44321b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ nd3 f44322c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ qd2 f44323d;

    public b63(sv0 sv0Var, r41 r41Var, nd3 nd3Var, qd2 qd2Var) {
        this.f44320a = sv0Var;
        this.f44321b = r41Var;
        this.f44322c = nd3Var;
        this.f44323d = qd2Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        r41 r41Var;
        String str = (String) obj;
        sv0 sv0Var = this.f44320a;
        z43 z43VarMo51491A = sv0Var.mo51491A();
        if (z43VarMo51491A != null && !z43VarMo51491A.f60758i0) {
            C0202v c0202v = z43VarMo51491A.f60788x0;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43617Pb)).booleanValue() && (r41Var = this.f44321b) != null && r41.m54950c(str)) {
                r41Var.m54951a(str, this.f44322c, C19466x.m93629h(), c0202v);
                return;
            } else {
                this.f44322c.m53395b(str, c0202v, null, null);
                return;
            }
        }
        c53 c53VarMo47972f0 = sv0Var.mo47972f0();
        if (c53VarMo47972f0 == null) {
            C19070s.m92446l().m57511l(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingClickGmsgHandler");
            return;
        }
        long jMo89628b = C19070s.m92449o().mo89628b();
        boolean zM57523x = C19070s.m92446l().m57523x(sv0Var.getContext());
        boolean z10 = false;
        boolean z11 = ((Boolean) C19327a0.m93451c().m58502d(b40.f44195w7)).booleanValue() && z43VarMo51491A != null && z43VarMo51491A.f60733S;
        if (z43VarMo51491A != null && z43VarMo51491A.f60748d0 != null) {
            z10 = true;
        }
        this.f44323d.m54671j(new sd2(jMo89628b, c53VarMo47972f0.f45117b, str, (zM57523x || z11 || z10) ? 2 : 1));
    }
}
