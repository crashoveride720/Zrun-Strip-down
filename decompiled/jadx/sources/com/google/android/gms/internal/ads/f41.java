package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class f41 implements z21 {

    /* JADX INFO: renamed from: a */
    public final t52 f47320a;

    public f41(t52 t52Var) {
        this.f47320a = t52Var;
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        String str = (String) map.get("test_mode_enabled");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f47320a.m55993d(str.equals(SpeechSynthesizer.PARAM_OPEN_UPLOG));
    }
}
