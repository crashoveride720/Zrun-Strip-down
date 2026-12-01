package com.google.android.gms.internal.ads;

import com.baidu.tts.client.SpeechSynthesizer;
import java.io.IOException;
import java.util.Map;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class ga0 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        try {
            String str = (String) map.get("enabled");
            eb0 eb0Var = db0.f45804a;
            if (!o54.m53739e(SpeechSynthesizer.PARAM_OPEN_UPLOG, str) && !o54.m53739e(SpeechSynthesizer.PARAM_CLOSE_UPLOG, str)) {
                return;
            }
            oo3.m53964a(sv0Var.getContext()).m53967d(Boolean.parseBoolean(str));
        } catch (IOException e10) {
            C19070s.m92446l().m57511l(e10, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
        }
    }
}
