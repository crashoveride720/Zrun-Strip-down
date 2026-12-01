package com.baidu.navisdk.p159ui.routeguide.control.indoorpark;

import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.model.C6943n;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6811b {
    /* JADX INFO: renamed from: a */
    public abstract C6943n mo34532a();

    /* JADX INFO: renamed from: a */
    public void m34533a(boolean z10) {
        if (z10) {
            TTSPlayerControl.playTTS("导航结束", 1);
        }
        C6784b.m34169g0().m34219b0();
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo34534b();
}
