package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j;

import com.baidu.entity.pb.AsrInfo;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model.C6783c;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6780f {

    /* JADX INFO: renamed from: a */
    private C6783c f32111a;

    public C6780f(C6783c c6783c) {
        this.f32111a = c6783c;
    }

    /* JADX INFO: renamed from: a */
    public void m34162a() {
        AsrInfo asrInfo = this.f32111a.f32142e;
        if (!asrInfo.getNeedMultiSpeak()) {
            C4338e.m19198E().m19229a(asrInfo.getSpeak().toStringUtf8());
            return;
        }
        C4354a c4354aMo19331b = C4338e.m19198E().m19251l().mo19331b();
        c4354aMo19331b.m19344c((Object) "query_server");
        c4354aMo19331b.m19341b(this.f32111a.f32139b.getCxtSpeech().toStringUtf8());
        c4354aMo19331b.m19345c(this.f32111a.f32139b.getRespNavi().toStringUtf8());
        C4338e.m19198E().m19236b(new C4675a.a().m21143c(true).m21145e(true).m21140b(asrInfo.getSpeak().toStringUtf8()).m21142c(c4354aMo19331b.m19339a()).m21139a());
    }
}
