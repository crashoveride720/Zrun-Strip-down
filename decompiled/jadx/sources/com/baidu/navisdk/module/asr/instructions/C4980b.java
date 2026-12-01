package com.baidu.navisdk.module.asr.instructions;

import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4340g;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4980b {
    /* JADX INFO: renamed from: a */
    public static C4675a m22793a(String str, String str2, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            C4338e.m19198E().m19241d();
            return null;
        }
        if (C4338e.m19198E().m19261v() && !BNCommSettingManager.getInstance().isXDAwakened() && !BNCommSettingManager.getInstance().isVoiceBtnTipsPlayed()) {
            str = str + ",下次试试喊小度小度来跟我对话。";
            BNCommSettingManager.getInstance().setVoiceBtnTipsPlayed();
        }
        return C4340g.m19268a(str, str2, z10);
    }

    /* JADX INFO: renamed from: b */
    public static C4675a m22800b(String str, boolean z10) {
        return new C4675a.a().m21143c(true).m21145e(true).m21140b(str).m21138a(z10).m21144d(z10).m21142c(C4338e.m19198E().m19251l().mo19330a()).m21139a();
    }

    /* JADX INFO: renamed from: b */
    public static C4675a m22799b(String str) {
        return m22794a(str, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m22797a(String str, String str2) {
        m22798a(str, str2, "0");
    }

    /* JADX INFO: renamed from: a */
    public static void m22798a(String str, String str2, String str3) {
        C7411b.m39083r().m39087a(str, str2, str3, C4338e.m19198E().m19261v() ? "1" : "0");
    }

    /* JADX INFO: renamed from: a */
    public static String m22795a(boolean z10, int i10) {
        if (z10) {
            return C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_no_new_route);
        }
        if (i10 == 2) {
            return C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_no_new_route);
        }
        if (i10 == 1) {
            return C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_no_new_route);
        }
        if (i10 == 6) {
            return C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_no_new_route);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C4675a m22794a(String str, boolean z10) {
        return m22793a(str, (String) null, z10);
    }

    /* JADX INFO: renamed from: a */
    public static void m22796a(String str) {
        m22797a(str, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static C4675a m22792a() {
        return C4340g.m19266a();
    }
}
