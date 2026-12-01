package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class jp2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f50931a;

    /* JADX INFO: renamed from: b */
    public final tf4 f50932b;

    public jp2(tf4 tf4Var, Context context) {
        this.f50932b = tf4Var;
        this.f50931a = context;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        final ContentResolver contentResolver;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43756Xe)).booleanValue() && (contentResolver = this.f50931a.getContentResolver()) != null) {
            return this.f50932b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.ip2
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    ContentResolver contentResolver2 = contentResolver;
                    return new kp2(Settings.Secure.getString(contentResolver2, "advertising_id"), Settings.Secure.getInt(contentResolver2, "limit_ad_tracking", 0) == 1);
                }
            });
        }
        return jf4.m51318a(new kp2(null, false));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 61;
    }
}
