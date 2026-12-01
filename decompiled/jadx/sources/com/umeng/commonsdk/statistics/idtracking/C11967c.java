package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.C11996d;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11967c extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    public static final String f68291a = C11791bd.m64668b().m64671b(C11791bd.f66939l);

    /* JADX INFO: renamed from: b */
    public static final String f68292b = "key_umeng_sp_honor_oaid";

    /* JADX INFO: renamed from: c */
    private static final String f68293c = "honor_oaid";

    /* JADX INFO: renamed from: d */
    private Context f68294d;

    public C11967c(Context context) {
        super(f68293c);
        this.f68294d = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        if (!UMConfigure.shouldCollectOaid()) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** HonorOaidTracker.getId(): oaid开关已关闭。");
            return null;
        }
        if (FieldManager.allow(C11996d.f68474G)) {
            try {
                SharedPreferences sharedPreferences = this.f68294d.getSharedPreferences(f68291a, 0);
                if (sharedPreferences != null) {
                    return sharedPreferences.getString(f68292b, "");
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
