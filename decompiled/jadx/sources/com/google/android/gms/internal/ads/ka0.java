package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Map;
import p756yd.BinderC20655x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ka0 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        if (sv0Var.mo54438n0() != null) {
            sv0Var.mo54438n0().mo47546r();
        }
        BinderC20655x binderC20655xMo54404P = sv0Var.mo54404P();
        if (binderC20655xMo54404P != null) {
            binderC20655xMo54404P.m97248k();
            return;
        }
        BinderC20655x binderC20655xMo54423d1 = sv0Var.mo54423d1();
        if (binderC20655xMo54423d1 != null) {
            binderC20655xMo54423d1.m97248k();
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("A GMSG tried to close something that wasn't an overlay.");
        }
    }
}
