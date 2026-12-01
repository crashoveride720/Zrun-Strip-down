package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11807bt;
import com.umeng.ccg.C11902a;

/* JADX INFO: loaded from: classes4.dex */
public final class c61 {

    /* JADX INFO: renamed from: a */
    public final j22 f45153a;

    /* JADX INFO: renamed from: b */
    public final l53 f45154b;

    public c61(j22 j22Var, l53 l53Var) {
        this.f45153a = j22Var;
        this.f45154b = l53Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m47655a(long j10, int i10) {
        String str;
        i22 i22VarM51083a = this.f45153a.m51083a();
        i22VarM51083a.m50568a(this.f45154b.f51866b.f51171b);
        i22VarM51083a.m50570c(C11902a.f67838w, "ad_closed");
        i22VarM51083a.m50570c("show_time", String.valueOf(j10));
        i22VarM51083a.m50570c("ad_format", "app_open_ad");
        int i11 = i10 - 1;
        if (i11 == 0) {
            str = C11807bt.f67029aM;
        } else if (i11 == 1) {
            str = "bb";
        } else if (i11 == 2) {
            str = C11902a.f67816a;
        } else if (i11 != 3) {
            str = i11 != 4 ? C11807bt.f67030aN : "ac";
        } else {
            str = "cb";
        }
        i22VarM51083a.m50570c("acr", str);
        i22VarM51083a.m50571d();
    }
}
