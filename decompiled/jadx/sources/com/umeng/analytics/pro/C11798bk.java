package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bk */
/* JADX INFO: loaded from: classes3.dex */
public class C11798bk implements InterfaceC11792be {

    /* JADX INFO: renamed from: a */
    private static final int f66978a = 1;

    /* JADX INFO: renamed from: b */
    private OpenDeviceId f66979b;

    /* JADX INFO: renamed from: c */
    private boolean f66980c = false;

    /* JADX INFO: renamed from: d */
    private boolean f66981d = false;

    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f66980c) {
            OpenDeviceId openDeviceId = new OpenDeviceId();
            this.f66979b = openDeviceId;
            this.f66981d = openDeviceId.m84952a(context, (OpenDeviceId.CallBack<String>) null) == 1;
            this.f66980c = true;
        }
        C11806bs.m64704a("getOAID", "isSupported", Boolean.valueOf(this.f66981d));
        if (this.f66981d && this.f66979b.m84956c()) {
            return this.f66979b.m84953a();
        }
        return null;
    }
}
