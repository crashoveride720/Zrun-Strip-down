package com.baidu.platform.comapi.bikenavi.tts;

import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p212f.C7806a;
import com.baidu.platform.comapi.wnplatform.p223p.C7861l;
import com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer;
import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a;
import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b;
import com.baidu.platform.comjni.jninative.tts.WNaviTTSPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class BikeTTSPlayer extends BaseTTSPlayer {

    /* JADX INFO: renamed from: e */
    private InterfaceC7874b f36420e = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m40226a(String str, int i10) {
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
            return m40228b(str, false);
        }
        return m40228b(str, false);
    }

    /* JADX INFO: renamed from: b */
    public int m40228b(String str, boolean z10) {
        InterfaceC7874b interfaceC7874b = this.f36420e;
        if (interfaceC7874b != null) {
            return interfaceC7874b.mo42097a(str, z10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int m40229d() {
        InterfaceC7874b interfaceC7874b = this.f36420e;
        if (interfaceC7874b != null) {
            return interfaceC7874b.mo42096a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public void m40230e() {
        InterfaceC7874b interfaceC7874b = this.f36420e;
        if (interfaceC7874b != null) {
            interfaceC7874b.release();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m40231f() {
        InterfaceC7874b interfaceC7874b = this.f36420e;
        if (interfaceC7874b != null) {
            interfaceC7874b.mo42098b();
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        m40231f();
        WNaviTTSPlayer.setTTSPlayerListener(new InterfaceC7873a() { // from class: com.baidu.platform.comapi.bikenavi.tts.BikeTTSPlayer.1
            @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a
            public int getTTSState() {
                return BikeTTSPlayer.this.m40229d();
            }

            @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a
            public int playTTSText(String str, int i10, int i11) {
                return BikeTTSPlayer.this.m40226a(str, i11);
            }
        });
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m40230e();
        WNaviTTSPlayer.setTTSPlayerListener(null);
        BaseTTSPlayer.m42407b();
        BaseTTSPlayer.f38316b = null;
        this.f36420e = null;
    }

    @Override // com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer
    /* JADX INFO: renamed from: a */
    public void mo40227a(InterfaceC7874b interfaceC7874b) {
        this.f36420e = interfaceC7874b;
    }
}
