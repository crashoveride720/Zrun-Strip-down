package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Map;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class gb0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final hb0 f48249a;

    public gb0(hb0 hb0Var) {
        this.f48249a = hb0Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        boolean zEquals = "1".equals(map.get("transparentBackground"));
        boolean zEquals2 = "1".equals(map.get("blur"));
        float f10 = LlmConfig.TEMPERATURE_MIN;
        try {
            if (map.get("blurRadius") != null) {
                f10 = Float.parseFloat((String) map.get("blurRadius"));
            }
        } catch (NumberFormatException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Fail to parse float", e10);
        }
        hb0 hb0Var = this.f48249a;
        hb0Var.m50283a(zEquals);
        hb0Var.m50284b(zEquals2, f10);
        sv0Var.mo54421c1(zEquals, (int) f10);
    }
}
