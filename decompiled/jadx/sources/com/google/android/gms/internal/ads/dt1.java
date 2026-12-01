package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class dt1 implements g70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fu1 f46167a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f46168b;

    public dt1(fu1 fu1Var, ViewGroup viewGroup) {
        this.f46167a = fu1Var;
        this.f46168b = viewGroup;
    }

    @Override // com.google.android.gms.internal.ads.g70
    /* JADX INFO: renamed from: a */
    public final void mo48352a(MotionEvent motionEvent) {
        this.f46167a.onTouch(null, motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.g70
    /* JADX INFO: renamed from: j */
    public final JSONObject mo48353j() {
        return this.f46167a.mo47349P0();
    }

    @Override // com.google.android.gms.internal.ads.g70
    /* JADX INFO: renamed from: k */
    public final void mo48354k() {
        m94 m94Var = bt1.f44703o;
        fu1 fu1Var = this.f46167a;
        Map mapMo47342L0 = fu1Var.mo47342L0();
        if (mapMo47342L0 == null) {
            return;
        }
        int size = m94Var.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = mapMo47342L0.get((String) m94Var.get(i10));
            i10++;
            if (obj != null) {
                fu1Var.onClick(this.f46168b);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.g70
    public final JSONObject zzc() {
        return this.f46167a.mo47348O0();
    }
}
