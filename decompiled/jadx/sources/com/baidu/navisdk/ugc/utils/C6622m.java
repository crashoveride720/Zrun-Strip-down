package com.baidu.navisdk.ugc.utils;

import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C6622m {

    /* JADX INFO: renamed from: a */
    public static final C6622m f31316a = new C6622m();

    private C6622m() {
    }

    /* JADX INFO: renamed from: a */
    public final void m33294a(JSONObject jSONObject) {
        String strM37807g;
        jSONObject.getClass();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcReportHelper", "[playAddProgressSuccessBroadcast] responseData :" + jSONObject);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("help_info");
        if (jSONObjectOptJSONObject != null) {
            strM37807g = jSONObjectOptJSONObject.optString("broadcast_copy");
            strM37807g.getClass();
        } else {
            strM37807g = C7080b.m37807g(C4662R.string.ugc_string_rg_common_notification_report_success_content);
            strM37807g.getClass();
        }
        TTSPlayerControl.playTTS(strM37807g, 1);
    }
}
