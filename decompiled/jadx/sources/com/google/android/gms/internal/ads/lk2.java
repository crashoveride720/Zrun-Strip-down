package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Iterator;
import java.util.Objects;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class lk2 implements ef2 {

    /* JADX INFO: renamed from: a */
    public final gf2 f52050a;

    /* JADX INFO: renamed from: b */
    public final kf2 f52051b;

    /* JADX INFO: renamed from: c */
    public final ia3 f52052c;

    /* JADX INFO: renamed from: d */
    public final tf4 f52053d;

    public lk2(ia3 ia3Var, tf4 tf4Var, gf2 gf2Var, kf2 kf2Var) {
        this.f52052c = ia3Var;
        this.f52053d = tf4Var;
        this.f52051b = kf2Var;
        this.f52050a = gf2Var;
    }

    /* JADX INFO: renamed from: e */
    public static final String m52335e(String str, int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(i10).length());
        sb2.append("Error from: ");
        sb2.append(str);
        sb2.append(", code: ");
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(final l53 l53Var, final z43 z43Var) {
        final hf2 hf2VarMo48257a;
        Iterator it = z43Var.f60779t.iterator();
        while (true) {
            if (!it.hasNext()) {
                hf2VarMo48257a = null;
                break;
            }
            try {
                hf2VarMo48257a = this.f52050a.mo48257a((String) it.next(), z43Var.f60783v);
                break;
            } catch (a63 unused) {
            }
        }
        if (hf2VarMo48257a == null) {
            return jf4.m51320c(new zh2("Unable to instantiate mediation adapter class."));
        }
        qq0 qq0Var = new qq0();
        hf2VarMo48257a.f49244c.mo47777w5(new ik2(this, hf2VarMo48257a, qq0Var));
        if (z43Var.f60727M) {
            Bundle bundle = l53Var.f51865a.f49108a.f56827d.zzm;
            Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
            }
            bundle2.putBoolean("render_test_ad_label", true);
        }
        ia3 ia3Var = this.f52052c;
        ca3 ca3Var = ca3.ADAPTER_LOAD_AD_SYN;
        Objects.requireNonNull(ia3Var);
        return t93.m56054d(new o93() { // from class: com.google.android.gms.internal.ads.kk2
            @Override // com.google.android.gms.internal.ads.o93
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ void mo51853k() throws a63 {
                this.f51463a.m52336c(l53Var, z43Var, hf2VarMo48257a);
            }
        }, this.f52053d, ca3Var, ia3Var).m58574j(ca3.ADAPTER_LOAD_AD_ACK).m58569e(qq0Var).m58574j(ca3.ADAPTER_WRAP_ADAPTER).m58566b(new h93() { // from class: com.google.android.gms.internal.ads.jk2
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) {
                return this.f50868a.m52337d(l53Var, z43Var, hf2VarMo48257a, (Void) obj);
            }
        }).m58573i();
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: b */
    public final boolean mo46987b(l53 l53Var, z43 z43Var) {
        return !z43Var.f60779t.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m52336c(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        this.f52051b.mo47032b(l53Var, z43Var, hf2Var);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object m52337d(l53 l53Var, z43 z43Var, hf2 hf2Var, Void r10) {
        return this.f52051b.mo47031a(l53Var, z43Var, hf2Var);
    }
}
