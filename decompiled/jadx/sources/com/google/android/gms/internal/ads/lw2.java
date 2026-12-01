package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p641te.C18881c;
import p657ud.C19070s;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class lw2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f52304a;

    /* JADX INFO: renamed from: b */
    public final Context f52305b;

    /* JADX INFO: renamed from: c */
    public final VersionInfoParcel f52306c;

    /* JADX INFO: renamed from: d */
    public final String f52307d;

    public lw2(tf4 tf4Var, Context context, VersionInfoParcel versionInfoParcel, String str) {
        this.f52304a = tf4Var;
        this.f52305b = context;
        this.f52306c = versionInfoParcel;
        this.f52307d = str;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ mw2 m52499a() {
        Context context = this.f52305b;
        boolean zM91788g = C18881c.m91789a(context).m91788g();
        C19070s.m92441g();
        boolean zM98826h = C21148d2.m98826h(context);
        String str = this.f52306c.afmaVersion;
        C19070s.m92441g();
        boolean zM98828i = C21148d2.m98828i();
        C19070s.m92441g();
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return new mw2(zM91788g, zM98826h, str, zM98828i, applicationInfo == null ? 0 : applicationInfo.targetSdkVersion, DynamiteModule.m45865c(context, ModuleDescriptor.MODULE_ID), DynamiteModule.m45864a(context, ModuleDescriptor.MODULE_ID), this.f52307d);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f52304a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.kw2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f51703a.m52499a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 35;
    }
}
