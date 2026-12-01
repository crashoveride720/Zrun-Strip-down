package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class my0 {

    /* JADX INFO: renamed from: a */
    public VersionInfoParcel f52919a;

    /* JADX INFO: renamed from: b */
    public Context f52920b;

    /* JADX INFO: renamed from: c */
    public long f52921c;

    /* JADX INFO: renamed from: d */
    public WeakReference f52922d;

    /* JADX INFO: renamed from: a */
    public final my0 m53182a(VersionInfoParcel versionInfoParcel) {
        this.f52919a = versionInfoParcel;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final my0 m53183b(Context context) {
        this.f52922d = new WeakReference(context);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.f52920b = context;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final my0 m53184c(long j10) {
        this.f52921c = j10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ VersionInfoParcel m53185d() {
        return this.f52919a;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context m53186e() {
        return this.f52920b;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m53187f() {
        return this.f52921c;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ WeakReference m53188g() {
        return this.f52922d;
    }
}
