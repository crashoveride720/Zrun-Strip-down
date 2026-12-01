package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.ViewGroup;
import android.view.Window;
import java.util.Set;
import java.util.concurrent.Callable;
import okhttp3.internal.http2.Http2Connection;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class zt2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f61287a;

    /* JADX INFO: renamed from: b */
    public final ViewGroup f61288b;

    /* JADX INFO: renamed from: c */
    public final Context f61289c;

    /* JADX INFO: renamed from: d */
    public final Set f61290d;

    public zt2(tf4 tf4Var, ViewGroup viewGroup, Context context, Set set) {
        this.f61287a = tf4Var;
        this.f61290d = set;
        this.f61288b = viewGroup;
        this.f61289c = context;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ au2 m58797a() {
        ViewGroup viewGroup;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43872e7)).booleanValue() && (viewGroup = this.f61288b) != null && this.f61290d.contains("banner")) {
            return new au2(Boolean.valueOf(viewGroup.isHardwareAccelerated()));
        }
        Boolean boolValueOf = null;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43890f7)).booleanValue() && this.f61290d.contains("native")) {
            Context context = this.f61289c;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                Window window = activity.getWindow();
                if (window == null || (window.getAttributes().flags & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) == 0) {
                    try {
                        boolValueOf = Boolean.valueOf((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).flags & 512) != 0);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                } else {
                    boolValueOf = Boolean.TRUE;
                }
                return new au2(boolValueOf);
            }
        }
        return new au2(null);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f61287a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.yt2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f60502a.m58797a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 22;
    }
}
