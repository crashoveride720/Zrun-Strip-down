package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class gq3 implements mt3 {

    /* JADX INFO: renamed from: a */
    public final vp3 f48471a;

    /* JADX INFO: renamed from: b */
    public final bq3 f48472b;

    /* JADX INFO: renamed from: c */
    public Context f48473c;

    /* JADX INFO: renamed from: d */
    public View f48474d;

    /* JADX INFO: renamed from: e */
    public Activity f48475e;

    /* JADX INFO: renamed from: f */
    public String f48476f;

    /* JADX INFO: renamed from: g */
    public Map f48477g;

    /* JADX INFO: renamed from: h */
    public C9497to f48478h;

    /* JADX INFO: renamed from: i */
    public oq3 f48479i;

    public /* synthetic */ gq3(vp3 vp3Var, bq3 bq3Var, byte[] bArr) {
        this.f48471a = vp3Var;
        this.f48472b = bq3Var;
    }

    @Override // com.google.android.gms.internal.ads.mt3
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ mt3 mo49837a(Map map) {
        this.f48477g = map;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.mt3
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ mt3 mo49838b(Context context) {
        context.getClass();
        this.f48473c = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.mt3
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ mt3 mo49839c(oq3 oq3Var) {
        this.f48479i = oq3Var;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.mt3
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ mt3 mo49840d(C9497to c9497to) {
        c9497to.getClass();
        this.f48478h = c9497to;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.mt3
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ mt3 mo49841e(Activity activity) {
        this.f48475e = activity;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.mt3
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ mt3 mo49842f(View view) {
        this.f48474d = view;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.mt3
    /* JADX INFO: renamed from: k */
    public final nt3 mo49843k() {
        ai5.m46274c(this.f48473c, Context.class);
        ai5.m46274c(this.f48477g, Map.class);
        ai5.m46274c(this.f48478h, C9497to.class);
        ai5.m46274c(this.f48479i, oq3.class);
        return new hq3(this.f48471a, this.f48472b, this.f48473c, this.f48474d, this.f48475e, this.f48476f, this.f48477g, this.f48478h, this.f48479i);
    }

    @Override // com.google.android.gms.internal.ads.mt3
    /* JADX INFO: renamed from: s */
    public final /* synthetic */ mt3 mo49844s(String str) {
        this.f48476f = str;
        return this;
    }
}
