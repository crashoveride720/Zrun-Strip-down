package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class wq1 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f59236a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f59237b;

    public /* synthetic */ wq1(yq1 yq1Var, View view, byte[] bArr) {
        this.f59236a = new WeakReference(yq1Var);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43773Ye)).booleanValue()) {
            this.f59237b = new WeakReference(view);
        } else {
            this.f59237b = new WeakReference(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        yq1 yq1Var = (yq1) this.f59236a.get();
        if (yq1Var == null) {
            return;
        }
        yq1Var.m58340r().m51305k();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43773Ye)).booleanValue()) {
            yq1Var.m58339n((View) this.f59237b.get());
        }
    }
}
