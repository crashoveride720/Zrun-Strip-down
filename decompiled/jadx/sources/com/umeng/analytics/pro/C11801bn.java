package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.heytap.openid.sdk.OpenIDSDK;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bn */
/* JADX INFO: loaded from: classes3.dex */
public class C11801bn implements InterfaceC11792be {

    /* JADX INFO: renamed from: a */
    private boolean f66983a = false;

    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f66983a) {
            OpenIDSDK.m84821a(context);
            this.f66983a = true;
        }
        boolean zM84822a = OpenIDSDK.m84822a();
        C11806bs.m64704a("getOAID", "isSupported", Boolean.valueOf(zM84822a));
        if (zM84822a) {
            return OpenIDSDK.m84824c(context);
        }
        return null;
    }
}
