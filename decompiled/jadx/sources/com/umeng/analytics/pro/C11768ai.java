package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ai */
/* JADX INFO: loaded from: classes3.dex */
public class C11768ai implements InterfaceC11762ac {

    /* JADX INFO: renamed from: a */
    private int f66802a;

    public C11768ai(int i10) {
        this.f66802a = i10;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11762ac
    /* JADX INFO: renamed from: a */
    public boolean mo64539a() {
        long j10 = 0;
        try {
            SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM64612a != null) {
                j10 = sharedPreferencesM64612a.getLong(C11780au.f66862a, 0L);
                if (j10 >= this.f66802a) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "launch times skipped. times: " + j10 + " ; config: " + this.f66802a);
        return false;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11762ac
    /* JADX INFO: renamed from: b */
    public boolean mo64540b() {
        return !mo64539a();
    }

    @Override // com.umeng.analytics.pro.InterfaceC11762ac
    /* JADX INFO: renamed from: c */
    public long mo64541c() {
        return 0L;
    }
}
