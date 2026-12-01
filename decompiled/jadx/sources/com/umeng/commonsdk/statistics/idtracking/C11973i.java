package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.C11996d;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.i */
/* JADX INFO: loaded from: classes3.dex */
public class C11973i extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    public static final String f68315a = C11791bd.m64668b().m64671b(C11791bd.f66939l);

    /* JADX INFO: renamed from: b */
    public static final String f68316b = "key_umeng_sp_oaid";

    /* JADX INFO: renamed from: c */
    public static final String f68317c = "key_umeng_sp_oaid_required_time";

    /* JADX INFO: renamed from: d */
    private static final String f68318d = "oaid";

    /* JADX INFO: renamed from: e */
    private Context f68319e;

    public C11973i(Context context) {
        super(f68318d);
        this.f68319e = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        if (!UMConfigure.shouldCollectOaid()) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** OaidTracking.getId(): oaid开关已关闭。");
            return null;
        }
        if (FieldManager.allow(C11996d.f68474G)) {
            try {
                SharedPreferences sharedPreferences = this.f68319e.getSharedPreferences(f68315a, 0);
                if (sharedPreferences != null) {
                    return sharedPreferences.getString(f68316b, "");
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
