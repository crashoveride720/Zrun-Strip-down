package com.baidu.navisdk.module.asr.busi;

import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4970d {

    /* JADX INFO: renamed from: a */
    public static boolean f23827a = false;

    /* JADX INFO: renamed from: a */
    public static void m22766a(boolean z10) {
        String string;
        if (z10) {
            string = JarUtils.getResources().getString(C4662R.string.nav_voice_delete_all_via_success, ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g().mName);
        } else {
            string = JarUtils.getResources().getString(C4662R.string.nav_voice_delete_all_via_fail);
        }
        TTSPlayerControl.playXDTTSText(string, 1);
    }

    /* JADX INFO: renamed from: b */
    public static void m22768b(boolean z10) {
        f23827a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m22767a() {
        return f23827a;
    }
}
