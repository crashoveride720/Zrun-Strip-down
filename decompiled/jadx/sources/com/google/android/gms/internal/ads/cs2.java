package com.google.android.gms.internal.ads;

import com.baidu.tts.client.SpeechSynthesizer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cs2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45513a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45514b;

    /* JADX INFO: renamed from: c */
    public final bi5 f45515c;

    public cs2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f45513a = bi5Var;
        this.f45514b = bi5Var2;
        this.f45515c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static cs2 m47916a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new cs2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Object objMo45900p = ((wn2) this.f45513a).mo45900p();
        br2 br2Var = (br2) this.f45514b.mo45900p();
        if (true == ((List) this.f45515c.mo45900p()).contains(SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) {
            objMo45900p = br2Var;
        }
        ai5.m46273b(objMo45900p);
        return objMo45900p;
    }
}
