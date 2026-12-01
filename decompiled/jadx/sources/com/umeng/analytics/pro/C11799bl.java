package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.meizu.flyme.openidsdk.OpenIdHelper;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bl */
/* JADX INFO: loaded from: classes3.dex */
class C11799bl implements InterfaceC11792be {
    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zM84834a = OpenIdHelper.m84834a();
        C11806bs.m64704a("getOAID", "isSupported", Boolean.valueOf(zM84834a));
        if (zM84834a) {
            return OpenIdHelper.m84835b(context);
        }
        return null;
    }
}
