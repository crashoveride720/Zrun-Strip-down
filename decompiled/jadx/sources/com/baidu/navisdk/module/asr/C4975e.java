package com.baidu.navisdk.module.asr;

import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4975e {
    /* JADX INFO: renamed from: a */
    public static C4675a m22779a(String str) {
        if (TextUtils.isEmpty(str)) {
            C4965a.m22720b().m22721a();
            return null;
        }
        if (C4338e.m19198E().m19261v() && !BNCommSettingManager.getInstance().isXDAwakened() && !BNCommSettingManager.getInstance().isVoiceBtnTipsPlayed()) {
            str = str + ",下次试试喊小度小度来跟我对话。";
            BNCommSettingManager.getInstance().setVoiceBtnTipsPlayed();
        }
        return new C4675a.a().m21143c(false).m21145e(true).m21140b(str).m21139a();
    }
}
