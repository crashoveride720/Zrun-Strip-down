package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class xk2 implements ef2 {

    /* JADX INFO: renamed from: a */
    public final x40 f59781a;

    /* JADX INFO: renamed from: b */
    public final tf4 f59782b;

    /* JADX INFO: renamed from: c */
    public final ia3 f59783c;

    /* JADX INFO: renamed from: d */
    public final hl2 f59784d;

    public xk2(ia3 ia3Var, tf4 tf4Var, x40 x40Var, hl2 hl2Var) {
        this.f59783c = ia3Var;
        this.f59782b = tf4Var;
        this.f59781a = x40Var;
        this.f59784d = hl2Var;
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(l53 l53Var, z43 z43Var) {
        qq0 qq0Var = new qq0();
        cl2 cl2Var = new cl2();
        cl2Var.m47829b(new vk2(this, qq0Var, l53Var, z43Var, cl2Var));
        e53 e53Var = z43Var.f60777s;
        final s40 s40Var = new s40(cl2Var, e53Var.f46768b, e53Var.f46767a);
        ca3 ca3Var = ca3.CUSTOM_RENDER_SYN;
        ia3 ia3Var = this.f59783c;
        Objects.requireNonNull(ia3Var);
        return t93.m56054d(new o93() { // from class: com.google.android.gms.internal.ads.wk2
            @Override // com.google.android.gms.internal.ads.o93
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ void mo51853k() throws RemoteException {
                this.f59160a.m57890c(s40Var);
            }
        }, this.f59782b, ca3Var, ia3Var).m58574j(ca3.CUSTOM_RENDER_ACK).m58569e(qq0Var).m58573i();
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: b */
    public final boolean mo46987b(l53 l53Var, z43 z43Var) {
        e53 e53Var;
        return (this.f59781a == null || (e53Var = z43Var.f60777s) == null || e53Var.f46767a == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m57890c(s40 s40Var) throws RemoteException {
        this.f59781a.mo56840B3(s40Var);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ hl2 m57891d() {
        return this.f59784d;
    }
}
