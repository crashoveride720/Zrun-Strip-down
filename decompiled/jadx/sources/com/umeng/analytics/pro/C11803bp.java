package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.vivo.identifier.IdentifierManager;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bp */
/* JADX INFO: loaded from: classes3.dex */
public class C11803bp implements InterfaceC11792be {
    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zM84926a = IdentifierManager.m84926a(context);
        C11806bs.m64704a("getOAID", "isSupported", Boolean.valueOf(zM84926a));
        if (zM84926a) {
            return IdentifierManager.m84928b(context);
        }
        return null;
    }
}
