package com.google.android.gms.internal.ads;

import ae.EnumC0200t;
import com.umeng.ccg.C11902a;

/* JADX INFO: loaded from: classes4.dex */
public final class qz1 {

    /* JADX INFO: renamed from: a */
    public final j22 f55261a;

    public qz1(j22 j22Var) {
        this.f55261a = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m54896a(an3 an3Var) {
        boolean zM46371r0 = an3Var.m46371r0();
        j22 j22Var = this.f55261a;
        if (zM46371r0) {
            i22 i22VarM51083a = j22Var.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "aq_ad_closed");
            i22VarM51083a.m50570c("gqi", an3Var.m46363j0());
            i22VarM51083a.m50570c("aq_ad_duration", String.valueOf(an3Var.m46364k0()));
            i22VarM51083a.m50570c("aq_ad_bounce_cnt", String.valueOf(an3Var.m46365l0()));
            i22VarM51083a.m50570c("aq_time_away", String.valueOf(an3Var.m46368o0()));
            return i22VarM51083a.m50572e().equals(EnumC0200t.SUCCESS);
        }
        i22 i22VarM51083a2 = j22Var.m51083a();
        i22VarM51083a2.m50570c(C11902a.f67838w, "aq_ad_kill");
        i22VarM51083a2.m50570c("gqi", an3Var.m46363j0());
        i22VarM51083a2.m50570c("aq_ad_duration", String.valueOf(an3Var.m46364k0()));
        i22VarM51083a2.m50570c("aq_ad_bounce_cnt", String.valueOf(an3Var.m46365l0()));
        i22VarM51083a2.m50570c("aq_time_away", String.valueOf(an3Var.m46368o0()));
        i22VarM51083a2.m50570c("aq_is_os_kill", String.valueOf(an3Var.m46367n0()));
        return i22VarM51083a2.m50572e().equals(EnumC0200t.SUCCESS);
    }
}
