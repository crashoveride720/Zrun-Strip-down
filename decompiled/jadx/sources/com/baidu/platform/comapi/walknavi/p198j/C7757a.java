package com.baidu.platform.comapi.walknavi.p198j;

import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p212f.C7806a;
import com.baidu.platform.comapi.wnplatform.p223p.C7861l;
import com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer;
import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a;
import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b;
import com.baidu.platform.comjni.jninative.tts.WNaviTTSPlayer;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.j.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7757a extends BaseTTSPlayer {

    /* JADX INFO: renamed from: e */
    private boolean f37553e = false;

    /* JADX INFO: renamed from: f */
    private InterfaceC7874b f37554f = null;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.j.a$a */
    public class a implements InterfaceC7873a {
        public a() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a
        public int getTTSState() {
            return C7757a.this.m41529d();
        }

        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a
        public int playTTSText(String str, int i10, int i11) {
            return C7757a.this.m41527a(str, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m41527a(String str, int i10) {
        C7799a.m42019c("yang12", "playTTSText--->" + str + "type:" + i10);
        if (C7699b.f37275a != C7699b.m41013m().m41120v() && C7699b.f37276b == C7699b.m41013m().m41120v()) {
            if (i10 == 1) {
                C7861l.m42352a().m42359c(C7806a.m42048b().m42050c());
                return 1;
            }
            if (i10 == 2) {
                C7861l.m42352a().m42357b(C7806a.m42048b().m42049a());
                return 1;
            }
            if (C7861l.m42352a().m42358b()) {
                return 0;
            }
            return m41528b(str, false);
        }
        return m41528b(str, false);
    }

    /* JADX INFO: renamed from: b */
    public int m41528b(String str, boolean z10) {
        InterfaceC7874b interfaceC7874b = this.f37554f;
        if (interfaceC7874b == null || this.f37553e) {
            return 0;
        }
        return interfaceC7874b.mo42097a(str, z10);
    }

    /* JADX INFO: renamed from: d */
    public int m41529d() {
        InterfaceC7874b interfaceC7874b = this.f37554f;
        if (interfaceC7874b != null) {
            return interfaceC7874b.mo42096a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public void m41530e() {
        InterfaceC7874b interfaceC7874b = this.f37554f;
        if (interfaceC7874b != null) {
            interfaceC7874b.release();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m41531f() {
        InterfaceC7874b interfaceC7874b = this.f37554f;
        if (interfaceC7874b != null) {
            interfaceC7874b.mo42098b();
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        this.f37553e = false;
        if (C7699b.m41013m().m41118t() == 4) {
            return true;
        }
        m41531f();
        WNaviTTSPlayer.setTTSPlayerListener(new a());
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m41530e();
        WNaviTTSPlayer.setTTSPlayerListener(null);
        BaseTTSPlayer.m42407b();
        BaseTTSPlayer.f38316b = null;
        this.f37553e = false;
        this.f37554f = null;
    }

    @Override // com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer
    /* JADX INFO: renamed from: a */
    public void mo40227a(InterfaceC7874b interfaceC7874b) {
        this.f37554f = interfaceC7874b;
        this.f37553e = true;
    }
}
