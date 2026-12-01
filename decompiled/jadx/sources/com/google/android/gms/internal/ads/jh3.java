package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class jh3 implements mh3 {

    /* JADX INFO: renamed from: e */
    public static final jh3 f50818e = new jh3(new nh3());

    /* JADX INFO: renamed from: a */
    public Date f50819a;

    /* JADX INFO: renamed from: b */
    public boolean f50820b;

    /* JADX INFO: renamed from: c */
    public final nh3 f50821c;

    /* JADX INFO: renamed from: d */
    public boolean f50822d;

    public jh3(nh3 nh3Var) {
        this.f50821c = nh3Var;
    }

    /* JADX INFO: renamed from: b */
    public static jh3 m51359b() {
        return f50818e;
    }

    @Override // com.google.android.gms.internal.ads.mh3
    /* JADX INFO: renamed from: a */
    public final void mo51360a(boolean z10) {
        if (!this.f50822d && z10) {
            Date date = new Date();
            Date date2 = this.f50819a;
            if (date2 == null || date.after(date2)) {
                this.f50819a = date;
                if (this.f50820b) {
                    Iterator it = lh3.m52285a().m52290f().iterator();
                    while (it.hasNext()) {
                        ((dg3) it.next()).m48208g().m49282n(m51361c());
                    }
                }
            }
        }
        this.f50822d = z10;
    }

    /* JADX INFO: renamed from: c */
    public final Date m51361c() {
        Date date = this.f50819a;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m51362d(Context context) {
        if (this.f50820b) {
            return;
        }
        nh3 nh3Var = this.f50821c;
        nh3Var.m53476d(context);
        nh3Var.m53480h(this);
        nh3Var.m53477e();
        this.f50822d = nh3Var.f53344b;
        this.f50820b = true;
    }
}
