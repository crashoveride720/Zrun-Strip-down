package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.j */
/* JADX INFO: loaded from: classes3.dex */
public class C6966j {
    /* JADX INFO: renamed from: a */
    public static String m36987a() {
        C6961e c6961e = C6961e.f33903f;
        int iM36927a = c6961e.m36927a(true);
        if (iM36927a == 0) {
            return c6961e.m36934e() ? JarUtils.getResources().getString(C4662R.string.nsdk_diy_speak_items_standard) : JarUtils.getResources().getString(C4662R.string.nsdk_diy_speak_items_detail);
        }
        if (iM36927a == 1) {
            return JarUtils.getResources().getString(C4662R.string.nsdk_diy_speak_items_simple);
        }
        if (iM36927a != 6) {
            return iM36927a != 7 ? "" : JarUtils.getResources().getString(C4662R.string.nsdk_diy_speak_items_detail);
        }
        return JarUtils.getResources().getString(C4662R.string.nsdk_diy_speak_items_user_define);
    }
}
