package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p657ud.C19052a;

/* JADX INFO: loaded from: classes4.dex */
public final class nx1 implements Callable {

    /* JADX INFO: renamed from: a */
    public final C19052a f53558a;

    /* JADX INFO: renamed from: b */
    public final Context f53559b;

    /* JADX INFO: renamed from: c */
    public final j22 f53560c;

    /* JADX INFO: renamed from: d */
    public final qd2 f53561d;

    /* JADX INFO: renamed from: e */
    public final Executor f53562e;

    /* JADX INFO: renamed from: f */
    public final C9017gs f53563f;

    /* JADX INFO: renamed from: g */
    public final VersionInfoParcel f53564g;

    /* JADX INFO: renamed from: h */
    public final nd3 f53565h;

    /* JADX INFO: renamed from: i */
    public final ce2 f53566i;

    /* JADX INFO: renamed from: j */
    public final x53 f53567j;

    /* JADX INFO: renamed from: k */
    public final gd1 f53568k;

    public nx1(Context context, Executor executor, C9017gs c9017gs, VersionInfoParcel versionInfoParcel, C19052a c19052a, jw0 jw0Var, qd2 qd2Var, nd3 nd3Var, j22 j22Var, ce2 ce2Var, x53 x53Var, gd1 gd1Var) {
        this.f53559b = context;
        this.f53562e = executor;
        this.f53563f = c9017gs;
        this.f53564g = versionInfoParcel;
        this.f53558a = c19052a;
        this.f53561d = qd2Var;
        this.f53565h = nd3Var;
        this.f53560c = j22Var;
        this.f53566i = ce2Var;
        this.f53567j = x53Var;
        this.f53568k = gd1Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19052a m53639a() {
        return this.f53558a;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context m53640b() {
        return this.f53559b;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ j22 m53641c() {
        return this.f53560c;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        px1 px1Var = new px1(this);
        px1Var.m54459a();
        return px1Var;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ qd2 m53642d() {
        return this.f53561d;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Executor m53643e() {
        return this.f53562e;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9017gs m53644f() {
        return this.f53563f;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ VersionInfoParcel m53645g() {
        return this.f53564g;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ nd3 m53646h() {
        return this.f53565h;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ ce2 m53647i() {
        return this.f53566i;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ x53 m53648j() {
        return this.f53567j;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ gd1 m53649k() {
        return this.f53568k;
    }
}
