package com.baidu.navisdk.p159ui.voice;

import android.text.TextUtils;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.voice.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7097b {
    /* JADX INFO: renamed from: a */
    public static boolean m37881a(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
            }
        }
        boolean z10 = !TextUtils.equals(sb2.toString(), BNSettingManager.getNewVoiceTaskIds());
        LogUtil.m37974e("VoiceNewVoiceManager", "checkHasNewVoice() : engineTaskIds = " + ((Object) sb2) + " savedIds =" + BNSettingManager.getNewVoiceTaskIds() + " hasNewVoice = " + z10);
        BNSettingManager.setNewVoiceTaskIds(sb2.toString());
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m37880a() {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o == null) {
            return null;
        }
        voiceInterfaceImplProxyM21165o.getNewVoiceInfoIdsFromEng();
        return null;
    }
}
