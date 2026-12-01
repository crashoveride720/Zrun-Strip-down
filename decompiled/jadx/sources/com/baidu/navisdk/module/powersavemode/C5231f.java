package com.baidu.navisdk.module.powersavemode;

import android.app.Activity;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import com.artillery.wechat.model.ResultKt;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4760h;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7278n;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.listener.ChargeStatusReceiver;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.module.powersavemode.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5231f implements InterfaceC5227b {

    /* JADX INFO: renamed from: h */
    private static volatile C5231f f25512h;

    /* JADX INFO: renamed from: a */
    private C5226a f25513a = null;

    /* JADX INFO: renamed from: b */
    private long f25514b = 0;

    /* JADX INFO: renamed from: c */
    private long f25515c = 0;

    /* JADX INFO: renamed from: d */
    private int f25516d = 0;

    /* JADX INFO: renamed from: e */
    private C4751a.a f25517e = new a();

    /* JADX INFO: renamed from: f */
    private AbstractHandlerC4544d f25518f = new b("Naving5");

    /* JADX INFO: renamed from: g */
    private ContentObserver f25519g = new c(new HandlerC7426a());

    /* JADX INFO: renamed from: com.baidu.navisdk.module.powersavemode.f$a */
    public class a implements C4751a.a {
        public a() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4760h) {
                C4760h c4760h = (C4760h) obj;
                int i10 = c4760h.f22440b;
                boolean z10 = c4760h.f22439a;
                C5231f.this.m24799b(i10, z10);
                if (C5231f.this.m24796a(i10, z10)) {
                    C7411b.m39083r().m39087a("b.c.1", "12", C5231f.this.f25513a.m24776d() + SystemInfoUtil.COMMA + C5231f.this.f25513a.m24772b(), C5231f.this.f25513a.m24774c() + "");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.powersavemode.f$b */
    public class b extends AbstractHandlerC7427b {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4421);
            observe(0);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            String str;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaveMode", "mMsgHandler what:" + message.what);
            }
            int i10 = message.what;
            if (i10 == 0) {
                if (C5231f.this.f25513a == null || !C5231f.this.f25513a.m24777d(false)) {
                    return;
                }
                C7411b.m39083r().m39087a("b.c.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C5231f.this.f25513a.m24776d() + SystemInfoUtil.COMMA + C5231f.this.f25513a.m24772b(), C5231f.this.f25513a.m24774c() + "");
                return;
            }
            if (i10 == 1) {
                if (C5231f.this.f25513a != null) {
                    C5231f.this.f25513a.m24775c(C4547a.getInstance().m20135a());
                }
                C5231f.this.f25518f.sendEmptyMessageDelayed(1, 10000L);
                return;
            }
            if (i10 == 2) {
                C5230e.f25511a[6] = true;
                C5231f.this.m24807q();
                return;
            }
            if (i10 == 4421 && C5231f.this.f25513a != null) {
                if (C5231f.this.f25513a.m24773b(message.arg1 == 0)) {
                    str = C5231f.this.f25513a.m24776d() + SystemInfoUtil.COMMA + C5231f.this.f25513a.m24772b();
                } else {
                    str = "0,0";
                }
                C7411b.m39083r().m39087a("b.c.3", message.arg1 + "", str, C5231f.this.f25513a.m24774c() + "");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.powersavemode.f$c */
    public class c extends ContentObserver {
        public c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            super.onChange(z10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaveMode", "selfChange:" + z10);
            }
            if (z10 || C5231f.this.f25513a == null || !C5231f.this.f25513a.m24778e()) {
                return;
            }
            C5231f.this.m24804n();
        }
    }

    private C5231f() {
    }

    /* JADX INFO: renamed from: b */
    private void m24800b(boolean z10) {
        if (EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b()) {
            ChargeStatusReceiver.m38598b(C4665a.m20958c().m20959a());
            C4751a.m21395a().m21399a(this.f25517e);
            C7439b.m39159b(this.f25518f);
            C5226a c5226a = this.f25513a;
            if (c5226a != null) {
                c5226a.m24771a(z10);
                this.f25513a = null;
            }
            AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
            if (abstractC4714bM21157g == null || !abstractC4714bM21157g.mo21251y0()) {
                InterfaceC4705a interfaceC4705aM21158h = C4678c.m21147p().m21158h();
                if (interfaceC4705aM21158h != null) {
                    interfaceC4705aM21158h.mo21224g(true);
                }
            } else {
                InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g.mo21247B();
                if (interfaceC4724iMo21247B != null) {
                    interfaceC4724iMo21247B.mo21294e(true);
                }
            }
            C4665a.m20958c().m20959a().getContentResolver().unregisterContentObserver(this.f25519g);
            this.f25518f.removeMessages(1);
            this.f25518f.removeMessages(2);
            this.f25518f.removeMessages(0);
            this.f25518f.removeCallbacks(null);
            m24809s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m24804n() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "changeBrightnessByUser");
        }
        int iM38181b = C7278n.m38181b(C4665a.m20958c().m20959a());
        int iM38178a = C7278n.m38178a(C4665a.m20958c().m20959a());
        C7411b.m39083r().m39087a("b.c", iM38178a + "", iM38181b + "", null);
        m24800b(false);
    }

    /* JADX INFO: renamed from: o */
    public static InterfaceC5227b m24805o() {
        if (f25512h == null) {
            synchronized (C5231f.class) {
                try {
                    if (f25512h == null) {
                        f25512h = new C5231f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25512h;
    }

    /* JADX INFO: renamed from: p */
    private boolean m24806p() {
        int length = C5230e.f25511a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!C5230e.f25511a[i10]) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("PowerSaveMode", "isSwitchAllOpen index:" + i10);
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public boolean m24807q() {
        if (this.f25513a == null || !m24806p()) {
            return false;
        }
        return this.f25513a.m24780g();
    }

    /* JADX INFO: renamed from: r */
    private void m24808r() {
        Activity activityM20961b = C4665a.m20958c().m20961b();
        if (activityM20961b != null) {
            C7278n.m38179a(activityM20961b, 4101);
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "requestSettingsWriteAuth err:");
        }
    }

    /* JADX INFO: renamed from: s */
    private void m24809s() {
        int length = C5230e.f25511a.length;
        for (int i10 = 0; i10 < length; i10++) {
            C5230e.f25511a[i10] = true;
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: a */
    public void mo24782a(int i10) {
        if (i10 == 2) {
            mo24781a();
        } else if (m24810m()) {
            mo24784c();
        } else {
            m24808r();
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: c */
    public void mo24784c() {
        if (EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b() && this.f25513a == null) {
            ChargeStatusReceiver.m38597a(C4665a.m20958c().m20959a());
            if (!m24810m()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("PowerSaveMode", "onStart FAIL:");
                    return;
                }
                return;
            }
            this.f25514b = 0L;
            this.f25515c = 0L;
            this.f25516d = 0;
            C5226a c5226a = new C5226a();
            this.f25513a = c5226a;
            c5226a.m24769a();
            this.f25513a.m24775c(C4547a.getInstance().m20135a());
            C5230e.f25511a[6] = false;
            m24797a(false);
            this.f25513a.m24773b(JNIGuidanceControl.getInstance().isCurScreenDark());
            C7439b.m39156a(this.f25518f);
            C4751a.m21395a().m21400a(this.f25517e, C4760h.class, new Class[0]);
            Uri uriFor = Settings.System.getUriFor("screen_brightness");
            Uri uriFor2 = Settings.System.getUriFor("screen_brightness_mode");
            Context contextM20959a = C4665a.m20958c().m20959a();
            contextM20959a.getContentResolver().registerContentObserver(uriFor, true, this.f25519g);
            contextM20959a.getContentResolver().registerContentObserver(uriFor2, true, this.f25519g);
            this.f25518f.sendEmptyMessageDelayed(1, 600000L);
            this.f25518f.sendEmptyMessageDelayed(2, 10000L);
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: d */
    public void mo24785d() {
        C5230e.f25511a[2] = true;
        if (m24807q()) {
            C7411b.m39083r().m39087a("b.c.1", "6", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: e */
    public void mo24786e() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "onGuideStart");
        }
        C5230e.f25511a[4] = false;
        if (m24797a(true)) {
            C7411b.m39083r().m39087a("b.c.1", "9", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: f */
    public void mo24787f() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "onTouchMapDown");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f25515c > 600000) {
            this.f25516d = 0;
        }
        long j10 = this.f25514b;
        if (jElapsedRealtime - j10 < 100) {
            int i10 = this.f25516d + 1;
            this.f25516d = i10;
            if (i10 == 1) {
                this.f25515c = j10;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaveMode", "mTouchInterruptCnt：" + this.f25516d);
            }
        }
        if (this.f25516d < 2 || jElapsedRealtime - this.f25515c >= 600000) {
            return;
        }
        mo24781a();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "touch over times");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: g */
    public void mo24788g() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "onFastRouteStart");
        }
        C5230e.f25511a[5] = false;
        if (m24807q()) {
            C7411b.m39083r().m39087a("b.c.1", "10", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: h */
    public void mo24789h() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PowerSaveMode", "onStopRouteGuide:");
        }
        C5226a c5226a = this.f25513a;
        if (c5226a == null || !c5226a.m24773b(false)) {
            return;
        }
        C7411b.m39083r().m39087a("b.c.1", "11", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: i */
    public void mo24790i() {
        C5230e.f25511a[2] = false;
        if (m24797a(true)) {
            C7411b.m39083r().m39087a("b.c.1", "5", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: j */
    public void mo24791j() {
        C5230e.f25511a[3] = true;
        if (m24807q()) {
            C7411b.m39083r().m39087a("b.c.1", ResultKt.QUERY_DEVICE_TYPE, this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: k */
    public boolean mo24792k() {
        C5226a c5226a = this.f25513a;
        return c5226a != null && c5226a.m24779f();
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: l */
    public void mo24793l() {
        C5230e.f25511a[3] = false;
        if (m24797a(true)) {
            C7411b.m39083r().m39087a("b.c.1", "7", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m24810m() {
        return C7278n.m38183c(C4665a.m20958c().m20959a());
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    public void onBackground() {
        C5230e.f25511a[0] = false;
        if (m24797a(true)) {
            C7411b.m39083r().m39087a("b.c.1", "3", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    public void onForeground() {
        C5230e.f25511a[0] = true;
        if (m24807q()) {
            C7411b.m39083r().m39087a("b.c.1", "4", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    public void onResume() {
        C5230e.f25511a[1] = true;
        if (m24807q()) {
            C7411b.m39083r().m39087a("b.c.1", "14", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    public void onStop() {
        C5230e.f25511a[1] = false;
        if (m24797a(true)) {
            C7411b.m39083r().m39087a("b.c.1", "13", this.f25513a.m24776d() + SystemInfoUtil.COMMA + this.f25513a.m24772b(), this.f25513a.m24774c() + "");
        }
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: a */
    public void mo24781a() {
        m24800b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m24796a(int i10, boolean z10) {
        C5226a c5226a = this.f25513a;
        if (c5226a != null) {
            return c5226a.m24770a(i10, z10);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m24797a(boolean z10) {
        C5226a c5226a = this.f25513a;
        if (c5226a != null) {
            return c5226a.m24771a(z10);
        }
        return false;
    }

    @Override // com.baidu.navisdk.module.powersavemode.InterfaceC5227b
    /* JADX INFO: renamed from: b */
    public void mo24783b() {
        C5044f.e eVar = C5044f.m23195c().f24121d;
        if (eVar == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("PowerSaveMode", "cloudconfig is null");
            }
        } else {
            if (!eVar.f24187a) {
                EnumC4802b.FUNC_POWER_SAVE_MODE.m21673a(false);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("PowerSaveMode", "cloudconfig closed");
                    return;
                }
                return;
            }
            int[] iArr = eVar.f24188b;
            C5228c.f25505a = iArr[0];
            C5228c.f25506b = iArr[1];
            C5228c.f25507c = iArr[2];
            int[] iArr2 = eVar.f24189c;
            C5229d.f25508a = iArr2[0];
            C5229d.f25509b = iArr2[1];
            C5229d.f25510c = iArr2[2];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m24799b(int i10, boolean z10) {
        if (i10 < 0) {
            return;
        }
        InterfaceC4705a interfaceC4705aM21158h = C4678c.m21147p().m21158h();
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
        if (i10 < 20) {
            if (interfaceC4705aM21158h != null && interfaceC4705aM21158h.mo21228u0()) {
                interfaceC4705aM21158h.mo21224g(false);
                return;
            }
            if (abstractC4714bM21157g == null || interfaceC4724iMo21247B == null || !interfaceC4724iMo21247B.mo21306p()) {
                return;
            }
            interfaceC4724iMo21247B.mo21294e(false);
            InterfaceC4733n interfaceC4733nMo21250c0 = abstractC4714bM21157g.mo21250c0();
            if (interfaceC4733nMo21250c0 != null) {
                interfaceC4733nMo21250c0.mo21351g();
            }
            C7411b.m39083r().m39087a("b.c.4", "0", null, null);
            return;
        }
        if (interfaceC4705aM21158h != null && interfaceC4705aM21158h.mo21228u0()) {
            interfaceC4705aM21158h.mo21224g(true);
            return;
        }
        if (abstractC4714bM21157g == null || interfaceC4724iMo21247B == null || interfaceC4724iMo21247B.mo21306p()) {
            return;
        }
        interfaceC4724iMo21247B.mo21294e(true);
        InterfaceC4733n interfaceC4733nMo21250c1 = abstractC4714bM21157g.mo21250c0();
        if (interfaceC4733nMo21250c1 != null) {
            interfaceC4733nMo21250c1.mo21351g();
        }
        C7411b.m39083r().m39087a("b.c.4", "1", null, null);
    }
}
