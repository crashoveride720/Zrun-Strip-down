package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ah */
/* JADX INFO: loaded from: classes3.dex */
public class C11767ah implements InterfaceC11762ac {

    /* JADX INFO: renamed from: a */
    private String f66800a;

    /* JADX INFO: renamed from: b */
    private long f66801b;

    public C11767ah(String str, long j10) {
        this.f66800a = str;
        this.f66801b = j10;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11762ac
    /* JADX INFO: renamed from: a */
    public boolean mo64539a() {
        try {
            String str = C11780au.f66863b + this.f66800a;
            SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM64612a == null) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - sharedPreferencesM64612a.getLong(str, 0L);
            if (jCurrentTimeMillis > this.f66801b * 1000) {
                return true;
            }
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "internal period skipped. elapse: " + jCurrentTimeMillis + "; config: " + (this.f66801b * 1000));
            return false;
        } catch (Throwable unused) {
            return false;
        }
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
