package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import p657ud.C19070s;
import p657ud.RunnableC19062k;

/* JADX INFO: loaded from: classes4.dex */
public final class ny0 {

    /* JADX INFO: renamed from: a */
    public final VersionInfoParcel f53574a;

    /* JADX INFO: renamed from: b */
    public final Context f53575b;

    /* JADX INFO: renamed from: c */
    public final long f53576c;

    /* JADX INFO: renamed from: d */
    public final WeakReference f53577d;

    public /* synthetic */ ny0(my0 my0Var, byte[] bArr) {
        this.f53574a = my0Var.m53185d();
        this.f53575b = my0Var.m53186e();
        this.f53577d = my0Var.m53188g();
        this.f53576c = my0Var.m53187f();
    }

    /* JADX INFO: renamed from: a */
    public final Context m53657a() {
        return this.f53575b;
    }

    /* JADX INFO: renamed from: b */
    public final Context m53658b() {
        return this.f53575b;
    }

    /* JADX INFO: renamed from: c */
    public final WeakReference m53659c() {
        return this.f53577d;
    }

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel m53660d() {
        return this.f53574a;
    }

    /* JADX INFO: renamed from: e */
    public final String m53661e() {
        return C19070s.m92441g().m98852P(this.f53575b, this.f53574a.afmaVersion);
    }

    /* JADX INFO: renamed from: f */
    public final ky0 m53662f() {
        return new ky0(this.f53575b, this.f53574a);
    }

    /* JADX INFO: renamed from: g */
    public final RunnableC19062k m53663g() {
        return new RunnableC19062k(this.f53575b, this.f53574a);
    }

    /* JADX INFO: renamed from: h */
    public final z60 m53664h() {
        return new z60(this.f53575b);
    }

    /* JADX INFO: renamed from: i */
    public final long m53665i() {
        return this.f53576c;
    }
}
