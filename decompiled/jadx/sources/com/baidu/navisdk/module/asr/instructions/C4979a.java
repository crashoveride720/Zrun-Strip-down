package com.baidu.navisdk.module.asr.instructions;

import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.util.common.C7255b0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4979a {

    /* JADX INFO: renamed from: a */
    private static C4979a f23843a;

    private C4979a() {
    }

    /* JADX INFO: renamed from: a */
    public void m22791a(String str) {
        C4338e.m19198E().m19242d(true);
        C4338e.m19198E().m19240c(true);
        C7255b0.m37987a(true);
        if (TextUtils.equals(str, "scene_xd_power_save_wakeup_guide_high")) {
            BNSettingManager.setCloseAsrWakeUpPowerSave(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4979a m22790a() {
        if (f23843a == null) {
            f23843a = new C4979a();
        }
        return f23843a;
    }
}
