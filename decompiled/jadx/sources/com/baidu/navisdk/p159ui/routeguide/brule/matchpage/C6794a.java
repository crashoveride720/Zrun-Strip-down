package com.baidu.navisdk.p159ui.routeguide.brule.matchpage;

import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.condition.InterfaceC4480n;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.matchpage.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6794a implements InterfaceC4480n {

    /* JADX INFO: renamed from: a */
    private final C6798e f32168a;

    public C6794a() {
        C6798e.f fVar = new C6798e.f();
        fVar.m34294a(true);
        fVar.m34296b(true);
        fVar.m34297c(true);
        this.f32168a = fVar.m34295a();
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
    /* JADX INFO: renamed from: a */
    public EnumC4482d mo19800a(List<String> list) {
        return this.f32168a.m34292a();
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
    /* JADX INFO: renamed from: e */
    public String mo19801e() {
        return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
    }
}
