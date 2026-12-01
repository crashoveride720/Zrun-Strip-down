package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import java.util.Objects;
import p518og.InterfaceFutureC16850n;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class sk2 implements ef2 {

    /* JADX INFO: renamed from: a */
    public final Context f56489a;

    /* JADX INFO: renamed from: b */
    public final b81 f56490b;

    /* JADX INFO: renamed from: c */
    public final x40 f56491c;

    /* JADX INFO: renamed from: d */
    public final tf4 f56492d;

    /* JADX INFO: renamed from: e */
    public final ia3 f56493e;

    public sk2(Context context, b81 b81Var, ia3 ia3Var, tf4 tf4Var, x40 x40Var) {
        this.f56489a = context;
        this.f56490b = b81Var;
        this.f56493e = ia3Var;
        this.f56492d = tf4Var;
        this.f56491c = x40Var;
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(l53 l53Var, z43 z43Var) {
        ok2 ok2Var = new ok2(this, new View(this.f56489a), null, new d91() { // from class: com.google.android.gms.internal.ads.qk2
            @Override // com.google.android.gms.internal.ads.d91
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC19475y2 mo48119k() {
                return null;
            }
        }, (a53) z43Var.f60781u.get(0));
        w61 w61VarMo46870e = this.f56490b.mo46870e(new w91(l53Var, z43Var, null), ok2Var);
        rk2 rk2VarMo50133k = w61VarMo46870e.mo50133k();
        e53 e53Var = z43Var.f60777s;
        final s40 s40Var = new s40(rk2VarMo50133k, e53Var.f46768b, e53Var.f46767a);
        ca3 ca3Var = ca3.CUSTOM_RENDER_SYN;
        ia3 ia3Var = this.f56493e;
        Objects.requireNonNull(ia3Var);
        return t93.m56054d(new o93() { // from class: com.google.android.gms.internal.ads.pk2
            @Override // com.google.android.gms.internal.ads.o93
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ void mo51853k() throws RemoteException {
                this.f54544a.m55734c(s40Var);
            }
        }, this.f56492d, ca3Var, ia3Var).m58574j(ca3.CUSTOM_RENDER_ACK).m58569e(jf4.m51318a(w61VarMo46870e.mo50130h())).m58573i();
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: b */
    public final boolean mo46987b(l53 l53Var, z43 z43Var) {
        e53 e53Var;
        return (this.f56491c == null || (e53Var = z43Var.f60777s) == null || e53Var.f46767a == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m55734c(s40 s40Var) throws RemoteException {
        this.f56491c.mo56840B3(s40Var);
    }
}
