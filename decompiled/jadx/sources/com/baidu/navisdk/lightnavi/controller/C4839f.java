package com.baidu.navisdk.lightnavi.controller;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4766n;
import com.baidu.navisdk.lightnavi.asr.C4829a;
import com.baidu.navisdk.lightnavi.asr.C4830b;
import com.baidu.navisdk.lightnavi.asr.C4832c;
import com.baidu.navisdk.lightnavi.asr.busi.C4831a;
import com.baidu.navisdk.lightnavi.listener.InterfaceC4847a;
import com.baidu.navisdk.lightnavi.listener.InterfaceC4848b;
import com.baidu.navisdk.lightnavi.model.C4849a;
import com.baidu.navisdk.lightnavi.utils.C4850a;
import com.baidu.navisdk.lightnavi.utils.C4852c;
import com.baidu.navisdk.module.lightnav.listener.InterfaceC5102a;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.routepreference.C5265d;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.LightNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4839f {

    /* JADX INFO: renamed from: a */
    private Context f22815a;

    /* JADX INFO: renamed from: b */
    private Activity f22816b;

    /* JADX INFO: renamed from: c */
    private AbstractC7421f f22817c;

    /* JADX INFO: renamed from: d */
    private AbstractC7421f f22818d;

    /* JADX INFO: renamed from: e */
    private AbstractC7421f f22819e;

    /* JADX INFO: renamed from: f */
    private AbstractC7421f f22820f;

    /* JADX INFO: renamed from: g */
    private C4838e f22821g;

    /* JADX INFO: renamed from: h */
    private C4844k f22822h;

    /* JADX INFO: renamed from: i */
    private C4843j f22823i;

    /* JADX INFO: renamed from: j */
    private C4840g f22824j;

    /* JADX INFO: renamed from: k */
    private C4841h f22825k;

    /* JADX INFO: renamed from: l */
    private InterfaceC5102a f22826l;

    /* JADX INFO: renamed from: m */
    private boolean f22827m;

    /* JADX INFO: renamed from: n */
    private boolean f22828n;

    /* JADX INFO: renamed from: o */
    private boolean f22829o;

    /* JADX INFO: renamed from: p */
    private int f22830p;

    /* JADX INFO: renamed from: q */
    private boolean f22831q;

    /* JADX INFO: renamed from: r */
    private Long f22832r;

    /* JADX INFO: renamed from: s */
    private boolean f22833s;

    /* JADX INFO: renamed from: t */
    private C4832c f22834t;

    /* JADX INFO: renamed from: u */
    private boolean f22835u;

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.f$a */
    public class a extends AbstractRunnableC7425b {
        public a(C4839f c4839f, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            BNMapController.getInstance().setMonitorMode(ViewOnKeyListenerC7547l.d.NaviNormal);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.f$c */
    public class c implements C4751a.a {
        public c() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4766n) {
                C4839f.this.m21811d(((C4766n) obj).f22449a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.f$d */
    public class d implements InterfaceC4848b {
        public d() {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4848b
        /* JADX INFO: renamed from: a */
        public void mo21846a(String str) {
            if (C4839f.this.f22826l != null) {
                C4839f.this.f22826l.m23464a(str);
            } else {
                C4666b.m21067h(str);
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4848b
        public void onArriveDest() {
            if (C4839f.this.f22826l != null) {
                C4839f.this.f22826l.onArriveDest();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.f$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public static final C4839f f22839a = new C4839f(null);
    }

    private C4839f() {
        this.f22832r = -1L;
        this.f22833s = true;
        new b();
        new C4830b();
        new c();
        new d();
        new a(this, "BNMapMonitor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m21811d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "networkChange " + i10);
        }
        m21816e(i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000d A[PHI: r1
      0x000d: PHI (r1v3 int) = (r1v2 int), (r1v4 int) binds: [B:5:0x0005, B:8:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: e */
    private void m21816e(int i10) {
        int i11 = 0;
        if (i10 != 0) {
            int i12 = 2;
            if (i10 == 1) {
                i11 = i12;
            } else if (i10 != 2) {
                i12 = 3;
                if (i10 == 3) {
                    i11 = i12;
                }
            } else {
                i11 = 1;
            }
        }
        C7411b.m39083r().m39087a("3.n.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, i11 + "", null);
    }

    /* JADX INFO: renamed from: l */
    private void m21824l() {
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "cancelStateChangeTask");
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f22819e, false);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f22820f, false);
    }

    /* JADX INFO: renamed from: m */
    private void m21825m() {
        this.f22834t.m21744a(false);
        this.f22831q = true;
        m21795a(1, true, 3);
        this.f22822h.m21865a();
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public static C4839f m21826n() {
        return e.f22839a;
    }

    /* JADX INFO: renamed from: o */
    private void m21827o() {
        m21806b(false);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m21828a(int i10) {
        boolean zIsLightSavePowerEnabled = BNSettingManager.isLightSavePowerEnabled();
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "onGuideStart isCurEnableSavePow = " + zIsLightSavePowerEnabled);
        }
        if (zIsLightSavePowerEnabled) {
            if (i10 != 2 && i10 != 3 && i10 != 4) {
                C5231f.m24805o().mo24786e();
                return;
            }
            C5231f.m24805o().mo24788g();
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f22818d, false);
            C7418c.m39119a().mo39124a(this.f22818d, new C7420e(9, 0), (i10 == 2 || i10 == 3) ? 5000 : 20000);
        }
    }

    /* JADX INFO: renamed from: b */
    public Activity m21833b() {
        Activity activity = this.f22816b;
        if (activity != null) {
            return activity;
        }
        InterfaceC5102a interfaceC5102a = this.f22826l;
        if (interfaceC5102a == null || interfaceC5102a.m23465b() == null) {
            return null;
        }
        return (Activity) this.f22826l.m23465b();
    }

    /* JADX INFO: renamed from: c */
    public Context m21836c() {
        Context context = this.f22815a;
        if (context != null) {
            return context;
        }
        InterfaceC5102a interfaceC5102a = this.f22826l;
        if (interfaceC5102a == null || interfaceC5102a.m23465b() == null) {
            return null;
        }
        return this.f22826l.m23465b();
    }

    /* JADX INFO: renamed from: h */
    public void m21842h() {
        C4841h c4841h = this.f22825k;
        if (c4841h == null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f22820f, false);
        } else {
            c4841h.m21855a();
            throw null;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m21843i() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f22819e, false);
    }

    /* JADX INFO: renamed from: j */
    public void m21844j() {
        if (this.f22835u) {
            m21824l();
            m21845k();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m21845k() {
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "startStateChangeTask");
        }
        if (C4842i.m21856a() == 2) {
            C7418c.m39119a().mo39124a(this.f22820f, new C7420e(9, 0), 30000L);
        } else {
            C7418c.m39119a().mo39124a(this.f22819e, new C7420e(9, 0), 10000L);
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m21840f() {
        return this.f22828n;
    }

    /* JADX INFO: renamed from: g */
    public boolean m21841g() {
        return this.f22827m;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m21822j(C4839f c4839f) {
        c4839f.m21825m();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m21809c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "doAfterRouteChange ");
        }
        C4852c.m21924a(false, 0);
        m21795a(1, false, i10);
    }

    /* JADX INFO: renamed from: b */
    public void m21834b(int i10) {
        this.f22830p = i10;
    }

    /* JADX INFO: renamed from: b */
    private void m21806b(boolean z10) {
        Bundle bundle = new Bundle();
        C4834a.m21750a(bundle);
        m21800a(C4849a.m21902a(bundle));
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public void m21837c(int i10, int i11) {
        this.f22824j.m21847a(i10);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public int m21838d() {
        return C4842i.m21856a();
    }

    /* JADX INFO: renamed from: d */
    private void m21812d(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "updateRouteHideInfo");
        }
        this.f22821g.m21793a(i11);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public void m21835b(int i10, int i11) {
        this.f22824j.m21847a(i10);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m21813d(C4839f c4839f) {
        c4839f.m21827o();
        throw null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.f$b */
    public class b implements InterfaceC4847a {
        public b() {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18983a(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onArriveDest  time = " + message.arg2 + "dist=" + message.arg1);
            }
            C4839f.this.f22829o = true;
            if (C4834a.getInstance().m21766d() != null) {
                C4834a.getInstance().m21766d().onArriveDest();
            }
            C5388a.m25907f().m25909a().m25923b(true);
            TipTool.onCreateToastDialog(C4839f.this.f22815a, JarUtils.getResources().getString(C4662R.string.nsdk_light_navi_will_quit));
            C7418c.m39119a().mo39124a(C4839f.this.f22817c, new C7420e(9, 0), 2000L);
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: b */
        public void mo18987b(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onViaListRemainInfoUpdate  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: c */
        public void mo18991c(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onUpdateSimpleGuide  msg.arg2 >  " + message.arg2 + "msg.arg1=" + message.arg1);
            }
            C4839f.this.f22822h.m21869a(message, C4839f.this.m21841g());
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: d */
        public void mo18992d() {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onCalRouteFail isYaw = " + C4839f.this.f22827m);
            }
            C4839f.this.f22831q = false;
            C4839f.m21817e(C4839f.this, false);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: e */
        public void mo18995e(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onYawingRerouting  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
            C4839f.this.f22831q = true;
            C4839f.this.f22827m = true;
            C4839f.this.f22828n = false;
            C4839f.this.m21834b(2);
            C7411b.m39083r().m39087a("4.h", message.arg1 == 12 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1", null, null);
            C4839f.this.m21795a(1, true, 2);
            C4338e.m19198E().m19241d();
            C4839f.this.f22834t.m21744a(false);
            C4829a.m21737a().m21738a(C4829a.a.INVALID);
            C4839f.this.f22822h.m21873d();
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: f */
        public void mo18996f(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onYawingRerouteSuccess  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
            C4839f.this.f22831q = false;
            C4839f.this.f22827m = false;
            C4839f.this.f22828n = false;
            C7411b.m39083r().m39087a("4.h.1", "1", null, null);
            LightNaviStatItem.m38873s().m38878n();
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: g */
        public void mo18997g(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onSimpleMapHide  msg.what = " + message.what + ",msg.arg2 = " + message.arg2 + " ,msg.arg1 = " + message.arg1);
            }
            C4839f.this.f22822h.m21872c();
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: h */
        public void mo18998h(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onIPORoadConditionUpdate  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
            C4839f.this.f22822h.m21874e();
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: i */
        public void mo18999i(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onIPOLockScreen  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: j */
        public void mo19000j(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onOtherRoute  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
            int i10 = message.arg1;
            C4839f.this.f22831q = false;
            C4839f.m21817e(C4839f.this, true);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: k */
        public void mo19001k(Message message) {
            if (C4839f.this.f22824j == null) {
                return;
            }
            C4839f.this.f22824j.m21850a(message);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: l */
        public void mo19002l(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "isYellowBarHide  msg > " + message.arg2 + "dist=" + message.arg1);
            }
            C4839f.this.m21809c(10);
            C4839f.m21797a(C4839f.this, message.arg1, message.arg2);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: m */
        public void mo19003m(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "avoidTrafficJam  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: n */
        public void mo19004n(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onIPORoadConditionHide  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
            C4839f.this.f22822h.m21866a(1);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: o */
        public void mo19005o(Message message) {
            if (C4839f.this.f22824j == null) {
                return;
            }
            C4839f.this.f22824j.m21851a(message, true);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: p */
        public void mo19006p(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onOverSpeedHide  msg.what = " + message.what + ",msg.arg2 = " + message.arg2 + " ,msg.arg1 = " + message.arg1);
            }
            C4839f.this.f22822h.m21871b();
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: q */
        public void mo19007q(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onIPOAddressScreen  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: r */
        public void mo19008r(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onRemainInfoUpdate  msg > = " + message.arg2 + SystemInfoUtil.COMMA + message.arg1);
            }
            C4839f.m21813d(C4839f.this);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: s */
        public void mo19009s(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onOverSpeedUpdate  msg.what = " + message.what + ",msg.arg2 = " + message.arg2 + " ,msg.arg1 = " + message.arg1);
            }
            C4839f.this.f22822h.m21870a(true, message);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: t */
        public void mo19010t(Message message) {
            if (!C4839f.this.m21832a()) {
                EnumC7268i enumC7268i = EnumC7268i.LIGHT;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("LightNaviControlCenter", "onUpdateLimitInfo,plate empty or not enable limit");
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(19, bundle);
            if (C4839f.this.f22822h != null) {
                C4839f.this.f22822h.m21868a(bundle);
                throw null;
            }
            String string = bundle.containsKey("interveneId") ? bundle.getString("interveneId", "") : "";
            String string2 = bundle.containsKey("limitInfo") ? bundle.getString("limitInfo", "") : "";
            EnumC7268i enumC7268i2 = EnumC7268i.LIGHT;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("LightNaviControlCenter", "onUpdateLimitInfo，interveneId:" + string + " ,limitInfo:" + string2);
            }
            C4839f.this.m21801a(string);
            C4839f.this.m21828a(4);
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: y */
        public void mo19011y(Message message) {
            if (C4839f.this.f22824j == null) {
                return;
            }
            C4839f.this.f22824j.m21854b(true);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: b */
        public void mo18985b() {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onSyncOperation() ");
            }
            if (C4831a.m21741b()) {
                C4831a.m21740a(false);
                C4831a.m21739a();
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: b */
        public void mo18986b(int i10) {
            C6553f.m32663s().m32664a();
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: b */
        public void mo18988b(boolean z10) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onGpsStatusChange  gpsFixed = " + z10);
            }
            C4839f.this.f22822h.m21867a(true, z10);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: d */
        public void mo18993d(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder(" light onUgcEvent: ");
                sb2.append(message == null ? "null" : message.toString());
                enumC7268i.m38122e("LightNaviControlCenter", sb2.toString());
            }
            C6553f.m32663s().m32666a(message);
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: c */
        public void mo18989c() {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onCalStart() mCalType is " + C4839f.this.f22830p);
            }
            int i10 = C4839f.this.f22830p;
            if (i10 == 0 || i10 == 1 || i10 == 7) {
                C4839f.m21822j(C4839f.this);
                throw null;
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: c */
        public void mo18990c(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", " lonMainAuxiliaryBridgeSwitchComplete,source: " + i10);
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18982a(int i10, boolean z10, boolean z11) {
            if (C4839f.this.f22824j == null) {
                return;
            }
            C4839f.this.f22824j.m21849a(i10, z10, z11);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18980a(int i10) {
            if (C4842i.m21856a() == 2) {
                i10 = 0;
            }
            C4839f.this.f22824j.m21853b(i10);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: e */
        public void mo18994e() {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "onCalRouteSuccess isYaw = " + C4839f.this.f22827m + " , mCalType = " + C4839f.this.f22830p);
            }
            C4839f.this.f22831q = false;
            C4839f.m21817e(C4839f.this, true);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18981a(int i10, int i11) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18979a() {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "zoomToFullView");
            }
            C4852c.m21924a(false, 0);
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18984a(boolean z10) {
            EnumC7268i enumC7268i = EnumC7268i.LIGHT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNaviControlCenter", "showSafetyGuide  show = " + z10);
            }
            if (C4839f.this.f22823i == null) {
                if (z10) {
                    C4338e.m19198E().m19241d();
                }
                if (C4839f.this.f22834t != null) {
                    C4839f.this.f22834t.m21747c(!z10);
                    return;
                }
                return;
            }
            C4839f.this.f22823i.m21864a(z10);
            throw null;
        }
    }

    public /* synthetic */ C4839f(b bVar) {
        this();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m21817e(C4839f c4839f, boolean z10) {
        c4839f.m21802a(z10);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m21839e() {
        return this.f22831q;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m21797a(C4839f c4839f, int i10, int i11) {
        c4839f.m21812d(i10, i11);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21801a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "requestAndShowMapLimitZone:" + str);
        }
        if (this.f22826l == null || !m21832a() || TextUtils.isEmpty(str)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("interveneId", str);
        this.f22826l.m23463a(8, bundle);
    }

    /* JADX INFO: renamed from: a */
    private void m21800a(C4849a c4849a) {
        String strM21917a = C4850a.m21917a(c4849a.m21913e());
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "updateWillArriveInfo  willArrive = " + strM21917a);
        }
        this.f22823i.m21863a(strM21917a);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21795a(int i10, boolean z10, int i11) {
        m21831a(i10, z10, i11, (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    public void m21831a(int i10, boolean z10, int i11, Bundle bundle) {
        C4842i.m21858a(i10, z10, i11, bundle);
    }

    /* JADX INFO: renamed from: a */
    private void m21802a(boolean z10) {
        this.f22834t.m21744a(true);
        this.f22824j.m21852a(z10);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m21832a() {
        boolean z10 = C5265d.m25064i().mo23487g() && !TextUtils.isEmpty(C4814h.m21682a());
        EnumC7268i enumC7268i = EnumC7268i.LIGHT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNaviControlCenter", "canShowLimitInfo:" + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public void m21829a(int i10, int i11) {
        C4852c.m21922a(0);
        this.f22824j.m21847a(i10);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m21830a(int i10, int i11, Bundle bundle) {
        this.f22824j.m21848a(i10, bundle);
        throw null;
    }
}
