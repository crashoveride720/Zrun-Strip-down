package com.baidu.navisdk.module.asr;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4757e;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.b */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C4966b implements C4751a.a {
    /* JADX INFO: renamed from: a */
    public void m22723a(boolean z10) {
        C4338e.m19198E().m19264y();
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        if (obj instanceof C4757e) {
            C4757e.a aVar = ((C4757e) obj).f22418b;
            if (aVar == C4757e.a.CANCEL) {
                C7411b.m39083r().m39087a("3.c.z.5", null, null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                C7411b.m39083r().m39087a("3.c.o.4", "1", "", "1");
                m22723a(true);
            } else if (aVar == C4757e.a.FINISH) {
                C7411b.m39083r().m39087a("3.c.o.4", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "", "1");
                m22723a(false);
            }
        }
    }
}
