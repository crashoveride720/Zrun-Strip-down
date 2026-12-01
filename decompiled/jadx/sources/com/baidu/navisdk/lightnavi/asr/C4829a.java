package com.baidu.navisdk.lightnavi.asr;

import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.asr.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4829a {

    /* JADX INFO: renamed from: b */
    private static C4829a f22787b;

    /* JADX INFO: renamed from: a */
    private a f22788a = a.INVALID;

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.asr.a$a */
    public enum a {
        INVALID,
        PREFER,
        ADD_VIA,
        ETA_QUERY,
        MODIFY_DES,
        DELETE_ALL_VIA
    }

    /* JADX INFO: renamed from: a */
    public void m21738a(a aVar) {
        EnumC7268i.ASR.m38122e("XDVoice", "setCalByVoice() curVoiceType is" + aVar);
        this.f22788a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static C4829a m21737a() {
        if (f22787b == null) {
            f22787b = new C4829a();
        }
        return f22787b;
    }
}
