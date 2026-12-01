package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.miui.deviceid.IdentifierManager;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bq */
/* JADX INFO: loaded from: classes3.dex */
class C11804bq implements InterfaceC11792be {
    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zM84856a = IdentifierManager.m84856a();
        C11806bs.m64704a("getOAID", "isSupported", Boolean.valueOf(zM84856a));
        if (zM84856a) {
            return IdentifierManager.m84857b(context);
        }
        return null;
    }
}
