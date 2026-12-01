package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.umeng.ccg.C11902a;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class ua2 {

    /* JADX INFO: renamed from: a */
    public final Context f57844a;

    /* JADX INFO: renamed from: b */
    public final tf4 f57845b;

    /* JADX INFO: renamed from: c */
    public final tf4 f57846c;

    /* JADX INFO: renamed from: d */
    public final lh5 f57847d;

    /* JADX INFO: renamed from: e */
    public final VersionInfoParcel f57848e;

    /* JADX INFO: renamed from: f */
    public final qa2 f57849f;

    /* JADX INFO: renamed from: g */
    public final j22 f57850g;

    public ua2(Context context, tf4 tf4Var, tf4 tf4Var2, lh5 lh5Var, VersionInfoParcel versionInfoParcel, qa2 qa2Var, j22 j22Var) {
        this.f57844a = context;
        this.f57845b = tf4Var;
        this.f57846c = tf4Var2;
        this.f57847d = lh5Var;
        this.f57848e = versionInfoParcel;
        this.f57849f = qa2Var;
        this.f57850g = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m56445a() {
        C19070s.m92441g();
        if (C21148d2.m98822f(this.f57844a.getPackageName())) {
            this.f57846c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.sa2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f56321a.m56446b();
                }
            });
            return;
        }
        ra2 ra2Var = new ra2(this);
        xa2 xa2VarMo54644p = this.f57849f.mo54644p();
        xa2VarMo54644p.mo45897a(ra2Var);
        final c92 c92VarMo46793k = xa2VarMo54644p.mo45898k().mo46793k();
        tf4 tf4Var = this.f57845b;
        Objects.requireNonNull(c92VarMo46793k);
        tf4Var.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ta2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c92VarMo46793k.m47699c();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ j22 m56448d() {
        return this.f57850g;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m56447c() {
        try {
            ((qb2) this.f57847d.m52294p()).mo53508K(this.f57848e.afmaVersion);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43935hg)).booleanValue()) {
                i22 i22VarM51083a = this.f57850g.m51083a();
                i22VarM51083a.m50570c(C11902a.f67838w, "ptard");
                i22VarM51083a.m50570c("ptard", "l");
                i22VarM51083a.m50571d();
            }
        } catch (RemoteException | NullPointerException e10) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43952ig)).booleanValue()) {
                C19070s.m92446l().m57511l(e10, "Preconnect Local");
            }
        }
    }
}
