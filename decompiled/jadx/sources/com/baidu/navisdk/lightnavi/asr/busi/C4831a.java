package com.baidu.navisdk.lightnavi.asr.busi;

import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.asr.busi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4831a {

    /* JADX INFO: renamed from: a */
    private static boolean f22796a = false;

    /* JADX INFO: renamed from: a */
    public static void m21739a() {
        TTSPlayerControl.playXDTTSText(C7080b.m37807g(C4662R.string.asr_rg_switch_route_success), 1);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21741b() {
        return f22796a;
    }

    /* JADX INFO: renamed from: a */
    public static void m21740a(boolean z10) {
        f22796a = z10;
    }
}
