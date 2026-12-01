package com.google.android.gms.internal.ads;

import android.app.Activity;
import com.baidu.p057b.C3582i;
import p614rp.C18248r0;
import p756yd.BinderC20655x;

/* JADX INFO: loaded from: classes4.dex */
public final class gd2 extends de2 {

    /* JADX INFO: renamed from: a */
    public Activity f48278a;

    /* JADX INFO: renamed from: b */
    public BinderC20655x f48279b;

    /* JADX INFO: renamed from: c */
    public String f48280c;

    /* JADX INFO: renamed from: d */
    public String f48281d;

    @Override // com.google.android.gms.internal.ads.de2
    /* JADX INFO: renamed from: a */
    public final de2 mo48191a(Activity activity) {
        if (activity != null) {
            this.f48278a = activity;
            return this;
        }
        C3582i.m15514a("Null activity");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.de2
    /* JADX INFO: renamed from: b */
    public final de2 mo48192b(BinderC20655x binderC20655x) {
        this.f48279b = binderC20655x;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.de2
    /* JADX INFO: renamed from: c */
    public final de2 mo48193c(String str) {
        this.f48280c = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.de2
    /* JADX INFO: renamed from: d */
    public final de2 mo48194d(String str) {
        this.f48281d = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.de2
    /* JADX INFO: renamed from: e */
    public final ee2 mo48195e() {
        Activity activity = this.f48278a;
        if (activity != null) {
            return new hd2(activity, this.f48279b, this.f48280c, this.f48281d, null);
        }
        C18248r0.m88772a("Missing required properties: activity");
        return null;
    }
}
