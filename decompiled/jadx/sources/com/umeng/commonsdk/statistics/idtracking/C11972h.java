package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.h */
/* JADX INFO: loaded from: classes3.dex */
public class C11972h extends AbstractC11965a {

    /* JADX INFO: renamed from: a */
    private static final String f68313a = "mac";

    /* JADX INFO: renamed from: b */
    private Context f68314b;

    public C11972h(Context context) {
        super(f68313a);
        this.f68314b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC11965a
    /* JADX INFO: renamed from: f */
    public String mo65678f() {
        try {
            return DeviceConfig.getMac(this.f68314b);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                e10.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f68314b, e10);
            return null;
        }
    }
}
