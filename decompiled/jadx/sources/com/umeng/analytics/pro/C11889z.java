package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: renamed from: com.umeng.analytics.pro.z */
/* JADX INFO: loaded from: classes3.dex */
class C11889z implements InterfaceC11888y {

    /* JADX INFO: renamed from: a */
    private long f67765a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.umeng.analytics.pro.InterfaceC11888y
    /* JADX INFO: renamed from: a */
    public String mo65253a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (appkey == null) {
            C3552j.m15396a("Appkey is null or empty, Please check!");
            return null;
        }
        return UMUtils.MD5(jCurrentTimeMillis + appkey + "02:00:00:00:00:00");
    }

    @Override // com.umeng.analytics.pro.InterfaceC11888y
    /* JADX INFO: renamed from: a */
    public long mo65252a() {
        return this.f67765a;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11888y
    /* JADX INFO: renamed from: a */
    public void mo65254a(long j10) {
        this.f67765a = j10;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11888y
    /* JADX INFO: renamed from: a */
    public boolean mo65256a(long j10, long j11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (j10 == 0 || jCurrentTimeMillis - j10 >= this.f67765a) && j11 > 0 && jCurrentTimeMillis - j11 > this.f67765a;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11888y
    /* JADX INFO: renamed from: a */
    public void mo65255a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString("session_id", str);
            editorEdit.putLong(C11886w.f67746b, 0L);
            editorEdit.putLong(C11886w.f67749e, jCurrentTimeMillis);
            editorEdit.putLong(C11886w.f67750f, 0L);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
