package com.baidu.navisdk.p159ui.routeguide.control.indoorpark;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import com.artillery.wechat.model.ResultKt;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.commontool.C4550d;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.cloudconfig.config.C5035a;
import com.baidu.navisdk.module.newguide.controllers.C5129c;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.control.C6806g;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.C6890a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.C6894e;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot.ViewOnClickListenerC6906d;
import com.baidu.navisdk.p159ui.routeguide.model.C6943n;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pronavi.data.model.C5461d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.ugc.interaction.C6524c;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C6813d extends AbstractC6811b {

    /* JADX INFO: renamed from: a */
    private InterfaceC6891b f32285a;

    /* JADX INFO: renamed from: d */
    private boolean f32288d;

    /* JADX INFO: renamed from: e */
    private boolean f32289e;

    /* JADX INFO: renamed from: g */
    private boolean f32291g;

    /* JADX INFO: renamed from: h */
    private boolean f32292h;

    /* JADX INFO: renamed from: i */
    private int f32293i;

    /* JADX INFO: renamed from: j */
    private boolean f32294j;

    /* JADX INFO: renamed from: k */
    private boolean f32295k;

    /* JADX INFO: renamed from: l */
    private boolean f32296l;

    /* JADX INFO: renamed from: n */
    private RoutePlanNode f32298n;

    /* JADX INFO: renamed from: f */
    private boolean f32290f = false;

    /* JADX INFO: renamed from: m */
    private int f32297m = 0;

    /* JADX INFO: renamed from: o */
    private boolean f32299o = false;

    /* JADX INFO: renamed from: p */
    private boolean f32300p = false;

    /* JADX INFO: renamed from: q */
    private boolean f32301q = false;

    /* JADX INFO: renamed from: r */
    private C1014a0<Boolean> f32302r = new C1014a0<>();

    /* JADX INFO: renamed from: s */
    private final BluetoothListenerReceiver.InterfaceC6809a f32303s = new d();

    /* JADX INFO: renamed from: t */
    final AbstractC7421f<String, String> f32304t = new e("mAutoRecorverFullViewTask", null);

    /* JADX INFO: renamed from: u */
    private final C6890a.c f32305u = new f();

    /* JADX INFO: renamed from: v */
    private final AbstractRunnableC7425b f32306v = new g("mFixBuildingIdTask");

    /* JADX INFO: renamed from: w */
    private final AbstractC7421f<String, String> f32307w = new j("mCheckBluetoothRunnable", null);

    /* JADX INFO: renamed from: x */
    private final AbstractHandlerC4544d f32308x = new b("mRoutePlanResultHandler");

    /* JADX INFO: renamed from: b */
    private C6943n f32286b = new C6943n();

    /* JADX INFO: renamed from: c */
    private final C6812c f32287c = new C6812c();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$b */
    public class b extends AbstractHandlerC7427b {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "mRoutePlanResultHandler message's what is" + message.what + ", arg1=" + message.arg1 + ", arg2=" + message.arg2);
            }
            if (message.what == 4099) {
                int i10 = message.arg1;
                if (i10 == 0) {
                    Bundle bundle = new Bundle();
                    BNRoutePlaner.getInstance().m20338a(new ArrayList<>(), bundle);
                    if (bundle.containsKey("unRoutePlanID")) {
                        if (C6813d.this.f32293i == bundle.getInt("unRoutePlanID")) {
                            C6813d.this.m34618c(1);
                            if (!C6813d.this.f32295k) {
                                C6813d.this.m34562Q();
                            }
                            if (C6813d.this.f32286b.m36680s()) {
                                C6813d.this.m34597h(false);
                            }
                            C6806g c6806g = C6806g.f32247a;
                            RoutePlanNode routePlanNodeM34485c = c6806g.m34485c();
                            if (enumC7268i.m38120d()) {
                                enumC7268i.m38122e("RGIndoorParkC", "OriginalEndNode=" + routePlanNodeM34485c + ", beforeEndNode=" + C6813d.this.f32298n);
                            }
                            if (routePlanNodeM34485c == null && C6813d.this.f32298n != null) {
                                c6806g.m34482b(C6813d.this.f32298n);
                            }
                        }
                    }
                } else if (i10 == 579) {
                    C6813d.this.f32287c.m34543a("室内算路异常");
                    C7411b.m39083r().m39087a("3.y.7.1", "5", null, null);
                }
            }
            C6813d.this.f32287c.m34539a();
            C7439b.m39159b(C6813d.this.f32308x);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$c */
    public class c extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f32311a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f32312b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ double f32313c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ double f32314d;

        public c(String str, String str2, double d10, double d11) {
            this.f32311a = str;
            this.f32312b = str2;
            this.f32313c = d10;
            this.f32314d = d11;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "onClickIndoorParkSpace-onCancelBtnClick->");
            }
            C6813d.this.f32287c.m34539a();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "onClickIndoorParkSpace-onConfirmBtnClick->name:" + this.f32311a + ",uid:" + this.f32312b + ",latitude:" + this.f32313c + ",mArriveOutdoorDest=" + C6813d.this.f32296l);
            }
            C6943n.a aVarM36667g = C6813d.this.f32286b.m36667g();
            if (aVarM36667g == null) {
                aVarM36667g = new C6943n.a();
            }
            aVarM36667g.m36696b(this.f32311a);
            Bundle bundleM38261b = C7286r.m38261b((int) this.f32314d, (int) this.f32313c);
            int i10 = bundleM38261b.getInt("LLx");
            int i11 = bundleM38261b.getInt("LLy");
            aVarM36667g.m36698c(this.f32312b);
            aVarM36667g.m36691a(i10);
            aVarM36667g.m36695b(i11);
            if (C6813d.this.m34580a(aVarM36667g, C6813d.this.f32296l ? 29 : 57)) {
                C6813d.this.m34564S();
            }
            TTSPlayerControl.stopVoiceTTSOutput();
            C6784b.m34169g0().m34217b(false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$d */
    public class d implements BluetoothListenerReceiver.InterfaceC6809a {
        public d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.control.indoorpark.BluetoothListenerReceiver.InterfaceC6809a
        /* JADX INFO: renamed from: a */
        public void mo30801a(boolean z10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "BluetoothListener->enable=" + z10);
            }
            C6813d c6813d = C6813d.this;
            if (z10) {
                c6813d.m34559N();
            } else {
                c6813d.m34566U();
            }
            C6813d.this.m34599i(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$e */
    public class e extends AbstractC7421f<String, String> {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            BNRouteGuider.getInstance().setBrowseStatus(false);
            C6813d.this.m34628g(true);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$f */
    public class f implements C6890a.c {
        public f() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.C6890a.c
        /* JADX INFO: renamed from: a */
        public void mo34648a(String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "FloorClickListener-> floorId=" + str);
            }
            C6823s.m34780f0().m34941u();
            C6813d.this.f32287c.m34539a();
            C6813d.this.f32287c.m34544a(str, C6813d.this.f32286b.m36672k());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$g */
    public class g extends AbstractRunnableC7425b {
        public g(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6813d.this.f32286b.m36666f(C6813d.this.m34553H());
            C6813d.this.m34568W();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$h */
    public class h extends C6920u.l {
        public h() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().m39087a("3.v.a", "3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C6813d.this.m34533a(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C6813d.this.m34567V();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$i */
    public class i extends C6920u.l {
        public i() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "showArriveStallNotification-> AutoHide!");
            }
            C7411b.m39083r().m39087a("3.v.a", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C6813d.this.m34533a(true);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "showArriveStallNotification-> 更多车位!");
            }
            C7411b.m39083r().m39087a("3.y.7", null, "1", null);
            C6813d.this.m34616b(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "showArriveStallNotification-> quitNavi!");
            }
            C7411b.m39083r().m39087a("3.y.7", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C7411b.m39083r().m39087a("3.v.a", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C6813d.this.m34533a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$j */
    public class j extends AbstractC7421f<String, String> {
        public j(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            boolean zM34549c = C6813d.this.f32287c.m34549c();
            if (!zM34549c) {
                C6813d.this.m34566U();
            }
            C6813d.this.m34599i(zM34549c);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$l */
    public static class l {

        /* JADX INFO: renamed from: a */
        private static final C6813d f32324a = new C6813d();
    }

    /* JADX INFO: renamed from: E */
    private void m34550E() {
        C5978b c5978bM34557L = m34557L();
        C6810a c6810a = c5978bM34557L != null ? (C6810a) c5978bM34557L.m25968b(C6810a.class) : null;
        if (c6810a == null || c6810a.m34526b().getValue() == null) {
            return;
        }
        c6810a.m34526b().setValue(null);
    }

    /* JADX INFO: renamed from: F */
    private void m34551F() {
        BNMapController.getInstance().setPreFinishStatus(true);
    }

    /* JADX INFO: renamed from: G */
    private void m34552G() {
        InterfaceC6891b interfaceC6891b = this.f32285a;
        if (interfaceC6891b != null) {
            interfaceC6891b.m35861a();
            this.f32285a.m35866b();
            this.f32285a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public String m34553H() {
        C4906l c4906lM38669a = C7361c.m38661l().m38669a(3, 10000);
        String str = c4906lM38669a != null ? c4906lM38669a.f23374q : null;
        String strM15558b = C3588e.m15545k().m15558b();
        return (!TextUtils.equals(((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22523o().mName, "我的位置") ? TextUtils.isEmpty(strM15558b) : !TextUtils.isEmpty(str)) ? strM15558b : str;
    }

    /* JADX INFO: renamed from: I */
    private Context m34554I() {
        return C6784b.m34169g0().m34226e();
    }

    /* JADX INFO: renamed from: J */
    private int m34555J() {
        return ((this.f32286b.m36680s() && this.f32286b.m36682u()) || this.f32286b.m36684w()) ? 4 : 3;
    }

    /* JADX INFO: renamed from: K */
    public static C6813d m34556K() {
        return l.f32324a;
    }

    /* JADX INFO: renamed from: L */
    private C5978b m34557L() {
        return C6784b.m34169g0().m34245v();
    }

    /* JADX INFO: renamed from: M */
    private boolean m34558M() {
        return this.f32286b.m36682u() || this.f32286b.m36679r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public void m34559N() {
        C6823s.m34780f0().m34916f(129);
    }

    /* JADX INFO: renamed from: O */
    private boolean m34560O() {
        return this.f32286b.m36683v();
    }

    /* JADX INFO: renamed from: P */
    private void m34561P() {
        C5461d c5461d;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "quitIndoorParkNavi-> ");
        }
        C5978b c5978bM34557L = m34557L();
        m34631j();
        C6741d.m33915k().m33923b(8, true);
        m34563R();
        m34552G();
        if (c5978bM34557L != null) {
            c5978bM34557L.m20786j().m19141e("RGSettingPageComponent").m19123a(10002).m19126a();
        }
        C6784b.m34169g0().m34238o().mo21313w();
        C4547a.getInstance().m20138c(BNCommSettingManager.getInstance().getNaviDayAndNightMode());
        m34556K().m34630i();
        if (!C6378a.f29433a.m31110k()) {
            C6784b.m34169g0().m34238o().mo21300j();
        }
        C5129c.m23770c();
        if (c5978bM34557L != null && (c5461d = (C5461d) c5978bM34557L.m25968b(C5461d.class)) != null) {
            c5461d.m26423a(-1, -1);
        }
        m34644w();
        C5367a.m25758d(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m34562Q() {
        if (this.f32286b.m36652b() == 2) {
            String strM36678q = this.f32286b.m36678q();
            if (TextUtils.isEmpty(strM36678q)) {
                if (this.f32294j) {
                    strM36678q = C6806g.f32247a.m34488e() ? "当前特斯拉超级充电站车位已满，自动为您推荐充电站周围最近车位" : "预定车位已被占用，为您推荐其它可用车位";
                } else {
                    strM36678q = C6806g.f32247a.m34488e() ? "自动为您推荐可用特斯拉超级充电桩" : "自动为您推荐可用车位";
                }
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "recalcResponse isIndoorParkStall = " + this.f32294j + ", ttsText = " + strM36678q);
            }
            TTSPlayerControl.playTTS(strM36678q, 1);
        }
    }

    /* JADX INFO: renamed from: R */
    private void m34563R() {
        BNMapController.getInstance().setPreFinishStatus(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m34564S() {
        if (2 != C5232a.f25532j) {
            C4550d.m20144c().m20148a(C4665a.m20958c().m20959a(), System.currentTimeMillis() / 1000);
            C4550d.m20144c().m20147a(C4665a.m20958c().m20959a(), C4550d.f21790c);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m34565T() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "showArriveStallNotification->");
        }
        if (!C6823s.m34780f0().m34878b(128)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGIndoorParkC", "showArriveStallNotification allowOperableNotificationShow false");
                return;
            }
            return;
        }
        C6823s.m34780f0().m34941u();
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        String strM36689a = (c4927f == null || c4927f.m22508g() == null) ? "" : c4927f.m22508g().mName;
        if (this.f32286b.m36667g() != null) {
            strM36689a = this.f32286b.m36667g().m36689a();
        }
        this.f32287c.m34537a(strM36689a, m34558M(), new i()).mo23955g();
        C7411b.m39083r().m39087a("3.y.7", "1", null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m34566U() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "showOpenBluetoothNotification->");
        }
        if (C6823s.m34780f0().m34878b(129)) {
            this.f32287c.m34535a(new h()).mo23955g();
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGIndoorParkC", "showOpenBluetoothNotification allowOperableNotificationShow false");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m34567V() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "startBluetoothSetting->");
        }
        C6784b.m34169g0().m34220c().startActivityForResult(new Intent("android.settings.BLUETOOTH_SETTINGS"), 4108);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m34568W() {
        InterfaceC6891b interfaceC6891b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "switchCurFloor isStartMode: " + this.f32286b.m36686y() + ", " + this.f32286b.m36670i());
        }
        if (this.f32286b.m36686y() || !this.f32286b.m36682u()) {
            String strM34586d = m34586d(this.f32286b.m36664f());
            if (m34595g(strM34586d) && (interfaceC6891b = this.f32285a) != null) {
                interfaceC6891b.mo35865a(strM34586d);
            }
            this.f32286b.m36654b(strM34586d);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m34569X() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "updateStallName->");
        }
        InterfaceC6891b interfaceC6891b = this.f32285a;
        if (interfaceC6891b != null) {
            interfaceC6891b.mo35867c();
        }
    }

    /* JADX INFO: renamed from: a */
    private HashMap<String, String> m34570a(String str, int i10, int i11) {
        HashMap<String, String> mapM38524a = C7325a.m38524a();
        mapM38524a.put("uid", str);
        mapM38524a.put("end_uid", str);
        C4906l c4906lM38701c = C7359a.m38638j().m38701c();
        if (c4906lM38701c != null) {
            Bundle bundleM38260b = C7286r.m38260b(c4906lM38701c.f23359b, c4906lM38701c.f23358a);
            double d10 = bundleM38260b.getDouble("MCx_D", 0.0d);
            double d11 = bundleM38260b.getDouble("MCy_D", 0.0d);
            String plainString = new BigDecimal(Double.toString(d10)).toPlainString();
            String plainString2 = new BigDecimal(Double.toString(d11)).toPlainString();
            mapM38524a.put("start_x", plainString);
            mapM38524a.put("start_y", plainString2);
            if (i11 == 1 && !TextUtils.isEmpty(c4906lM38701c.f23373p)) {
                mapM38524a.put("start_floor", "" + c4906lM38701c.f23373p);
            }
        }
        RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
        if (routePlanNodeM22508g != null) {
            Bundle bundleM38262c = C7286r.m38262c(routePlanNodeM22508g.getLongitudeE6(), routePlanNodeM22508g.getLatitudeE6());
            double d12 = bundleM38262c.getDouble("MCx_D", 0.0d);
            double d13 = bundleM38262c.getDouble("MCy_D", 0.0d);
            String plainString3 = new BigDecimal(Double.toString(d12)).toPlainString();
            String plainString4 = new BigDecimal(Double.toString(d13)).toPlainString();
            mapM38524a.put("end_x", plainString3);
            mapM38524a.put("end_y", plainString4);
            if (!TextUtils.isEmpty(routePlanNodeM22508g.mFloorId)) {
                mapM38524a.put("end_floor", routePlanNodeM22508g.mFloorId);
            }
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(38, bundle);
            Bundle bundleM38260b2 = C7286r.m38260b(bundle.getDouble("x", 0.0d), bundle.getDouble("y", 0.0d));
            double d14 = bundleM38260b2.getDouble("MCx_D", 0.0d);
            double d15 = bundleM38260b2.getDouble("MCy_D", 0.0d);
            String plainString5 = new BigDecimal(Double.toString(d14)).toPlainString();
            String plainString6 = new BigDecimal(Double.toString(d15)).toPlainString();
            mapM38524a.put("guide_x", plainString5);
            mapM38524a.put("guide_y", plainString6);
        }
        if (i11 == 0) {
            mapM38524a.put("req_distanc", "200");
        } else {
            mapM38524a.put("req_distanc", "100");
        }
        mapM38524a.put("req_indoor", "" + i11);
        if (routePlanNodeM22508g != null && i11 == 0 && TextUtils.equals(this.f32286b.m36674m(), routePlanNodeM22508g.mUID)) {
            try {
                mapM38524a.put("indoorpark_ext", this.f32286b.m36675n());
            } catch (Exception e10) {
                EnumC7268i.PRO_NAV.m38115c("put indoorpark_ext err:" + e10.getLocalizedMessage());
            }
        }
        Bundle bundle2 = new Bundle();
        boolean indoorCrossFloorYawInfo = JNIGuidanceControl.getInstance().getIndoorCrossFloorYawInfo(bundle2);
        if (!indoorCrossFloorYawInfo) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "getReqParams->getIndoorCrossFloorYawInfo false");
            }
        }
        if (indoorCrossFloorYawInfo) {
            String string = bundle2.getString("sessionId");
            if (!TextUtils.isEmpty(string)) {
                mapM38524a.put("session_id", string);
            }
        }
        C6806g c6806g = C6806g.f32247a;
        String strM34479b = c6806g.m34479b();
        if (!TextUtils.isEmpty(strM34479b)) {
            mapM38524a.put("indoorpark_ext", strM34479b);
        }
        if (c6806g.m34488e()) {
            mapM38524a.put("from", "navi_newenergy");
        }
        if (!C4820j.m21710e()) {
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null && !TextUtils.isEmpty(interfaceC4704lM21161k.mo19959S())) {
                mapM38524a.put("cloud_token", interfaceC4704lM21161k.mo19959S());
            }
            mapM38524a.put("cloud_sdk_service", "lbs_navsdk_mini");
            mapM38524a.put("from", "lbs_navsdk_mini");
        }
        return mapM38524a;
    }

    /* JADX INFO: renamed from: d */
    private String m34586d(String str) {
        if (!this.f32286b.m36686y() || TextUtils.isEmpty(str)) {
            String str2 = !this.f32286b.m36671j().isEmpty() ? this.f32286b.m36671j().get(0) : "B1";
            if (TextUtils.isEmpty(str) || !this.f32286b.m36671j().contains(str)) {
                return str2;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    private void m34588e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "updateBluetoothSignal: " + i10);
        }
        C5978b c5978bM34557L = m34557L();
        C6810a c6810a = c5978bM34557L != null ? (C6810a) c5978bM34557L.m25968b(C6810a.class) : null;
        if (c6810a != null) {
            C6810a.a value = c6810a.m34526b().getValue();
            int iM34528a = value != null ? value.m34528a() : 0;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "updateBluetoothSignal: " + iM34528a + " ->" + i10);
            }
            if (iM34528a != i10) {
                if (value == null) {
                    value = new C6810a.a();
                }
                value.m34529a(i10);
                c6810a.m34526b().setValue(value);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m34591f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "updateNaviMode: " + i10);
        }
        C5978b c5978bM34557L = m34557L();
        C6810a c6810a = c5978bM34557L != null ? (C6810a) c5978bM34557L.m25968b(C6810a.class) : null;
        if (c6810a != null) {
            int iIntValue = c6810a.m34527c().getValue() != null ? c6810a.m34527c().getValue().intValue() : 0;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "updateNaviMode: " + iIntValue + "->" + i10);
            }
            if (iIntValue != i10) {
                c6810a.m34527c().setValue(Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m34595g(String str) {
        String strM36672k = this.f32286b.m36672k();
        EnumC7268i enumC7268i = EnumC7268i.INDOOR_PARK;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("RGIndoorParkC", "switchIndoorMapFloor-> floor=" + str + ", mainBid=" + strM36672k);
        }
        if (TextUtils.isEmpty(strM36672k)) {
            strM36672k = m34553H();
            enumC7268i.m38105a("RGIndoorParkC", "fixBuildingId " + strM36672k);
        }
        if (TextUtils.isEmpty(strM36672k)) {
            return false;
        }
        this.f32287c.m34544a(str, strM36672k);
        this.f32286b.m36654b(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m34599i(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "updateBluetoothState: " + z10);
        }
        C5978b c5978bM34557L = m34557L();
        C6810a c6810a = c5978bM34557L != null ? (C6810a) c5978bM34557L.m25968b(C6810a.class) : null;
        if (c6810a != null) {
            C6810a.a value = c6810a.m34526b().getValue();
            boolean z11 = value != null && value.m34531b();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "updateBluetoothState: " + z11 + " ->" + z10);
            }
            if (z11 != z10) {
                if (value == null) {
                    value = new C6810a.a();
                }
                value.m34530a(z10);
                c6810a.m34526b().setValue(value);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public void m34605A() {
        this.f32301q = false;
    }

    /* JADX INFO: renamed from: B */
    public void m34606B() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "showIParkNaviMapClass: ");
        }
        if (this.f32287c != null) {
            this.f32297m = m34555J();
            this.f32287c.m34546a(true, m34555J());
        }
    }

    /* JADX INFO: renamed from: C */
    public void m34607C() {
        this.f32287c.m34545a(true);
    }

    /* JADX INFO: renamed from: D */
    public void m34608D() {
        String strM36689a;
        RoutePlanNode routePlanNodeM36655c = this.f32286b.m36655c();
        C6943n c6943n = this.f32286b;
        if (routePlanNodeM36655c != null) {
            strM36689a = c6943n.m36655c().mName;
        } else {
            strM36689a = c6943n.m36667g() != null ? this.f32286b.m36667g().m36689a() : null;
        }
        C6943n c6943n2 = this.f32286b;
        c6943n2.m36648a(this.f32287c.m34538a(false, c6943n2.m36676o(), this.f32286b.m36677p(), strM36689a));
    }

    /* JADX INFO: renamed from: b */
    public void m34616b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "enterIndoorParkState->isIndoorParkNavi = " + z10 + ", isIndoorParkNaviMode = " + this.f32286b.m36683v() + ", mIndoorParkView:" + this.f32285a);
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.Voice)) {
            C4338e.m19198E().m19241d();
        }
        this.f32291g = false;
        this.f32292h = false;
        this.f32290f = false;
        RouteGuideFSM.getInstance().setFullViewByUser(false);
        this.f32289e = true;
        this.f32288d = z10;
        this.f32302r.setValue(Boolean.TRUE);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_INDOOR_PARK);
        if (this.f32285a == null) {
            m34573a((AbstractC6811b) this);
        }
        if (z10) {
            C7411b.m39083r().m39089b("3.1.4");
            this.f32285a.mo35870u();
            if (m34560O()) {
                m34571a(1000L);
                this.f32287c.m34542a(m34554I(), this.f32303s);
            }
            m34563R();
            this.f32286b.m36683v();
        } else {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_INDOOR_PARK_CHOOSE);
            C6828x.m34987a().m35248b();
            this.f32287c.m34541a(m34554I());
            this.f32285a.mo35869t();
            this.f32285a.mo35864a(this.f32305u);
        }
        m34568W();
    }

    /* JADX INFO: renamed from: c */
    public void m34618c(int i10) {
        JNIGuidanceControl.getInstance().setIndoorParkStatus(i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "setIndoorParkStatusToEngine-> stallTallType = " + i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m34629h() {
        this.f32296l = true;
        this.f32286b.m36687z();
        int iM36652b = this.f32286b.m36652b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "handleAction-> action = " + iM36652b);
        }
        if (iM36652b == 0) {
            C7411b.m39083r().m39087a("3.y.7.1", ResultKt.QUERY_DEVICE_TYPE, null, null);
            m34533a(false);
            return true;
        }
        if (iM36652b == 1) {
            if (this.f32286b.m36651a()) {
                m34572a((RoutePlanNode) null);
                return true;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "handleAction-ACTION_SHOW_MORE_STALL_CARD FloorList:" + this.f32286b.m36671j().size() + ", MainBid:" + this.f32286b.m36672k());
            }
            C7411b.m39083r().m39087a("3.v.a", "3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C7411b.m39083r().m39087a("3.y.7.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            m34533a(false);
            this.f32287c.m34543a("没有bid或楼层list");
            return true;
        }
        if (iM36652b != 2) {
            if (iM36652b == 3) {
                this.f32287c.m34543a("引擎错误上抛end2");
                C7411b.m39083r().m39087a("3.y.7.1", "7", null, null);
                m34533a(false);
                return true;
            }
            if (iM36652b != 4) {
                if (iM36652b != 5) {
                    return false;
                }
                this.f32287c.m34543a("车位服务控制功能下线");
                C7411b.m39083r().m39087a("3.y.7.1", "6", null, null);
                return false;
            }
            this.f32287c.m34543a("车位服务未响应");
            C7411b.m39083r().m39087a("3.v.a", "3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C7411b.m39083r().m39087a("3.y.7.1", "3", null, null);
            m34533a(false);
            return true;
        }
        if (this.f32286b.m36651a()) {
            this.f32287c.m34543a("到达室外终点时算路未成功");
            C7411b.m39083r().m39087a("3.y.7.1", "4", null, null);
            m34572a(this.f32286b.m36655c());
            return true;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "handleAction-ACTION_CALC_ROUTE FloorList:" + this.f32286b.m36671j().size() + ", MainBid:" + this.f32286b.m36672k());
        }
        C7411b.m39083r().m39087a("3.v.a", "3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        C7411b.m39083r().m39087a("3.y.7.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        m34533a(false);
        this.f32287c.m34543a("没有bid或楼层list");
        return true;
    }

    /* JADX INFO: renamed from: j */
    public void m34631j() {
        this.f32287c.m34545a(false);
    }

    /* JADX INFO: renamed from: n */
    public boolean m34635n() {
        return this.f32286b.m36683v();
    }

    /* JADX INFO: renamed from: o */
    public boolean m34636o() {
        return this.f32286b.m36684w();
    }

    /* JADX INFO: renamed from: p */
    public boolean m34637p() {
        return this.f32300p;
    }

    /* JADX INFO: renamed from: q */
    public boolean m34638q() {
        return this.f32299o;
    }

    /* JADX INFO: renamed from: r */
    public boolean m34639r() {
        if (this.f32286b.m36683v()) {
            return true;
        }
        return !this.f32288d && this.f32286b.m36681t();
    }

    /* JADX INFO: renamed from: s */
    public void m34640s() {
        this.f32286b.m36687z();
        m34618c(0);
        RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
        int parkType = routePlanNodeM22508g.getParkType();
        String uid = routePlanNodeM22508g.getUID();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "onArriveOutdoorDestNear-> IndoorParkType=" + parkType + ", uid=" + uid);
        }
        if (C7270j.m38149b(parkType)) {
            this.f32286b.m36645a(4);
            m34593f(uid);
        } else if (C7270j.m38147a(parkType)) {
            this.f32286b.m36645a(4);
            m34589e(uid);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m34641t() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "onArriveStallDest-> ");
        }
        this.f32295k = true;
        if (this.f32286b.m36681t()) {
            String strM34547b = this.f32287c.m34547b();
            if (!TextUtils.isEmpty(strM34547b) && this.f32286b.m36671j().contains(strM34547b)) {
                this.f32286b.m36654b(strM34547b);
            }
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32307w, true);
        BNRoutePlaner.getInstance().m20363o();
        C6828x.m34987a().m35269c0();
        BNRouteGuider.getInstance().stopRouteGuide();
        C6741d.m33915k().m33933i();
        m34551F();
        m34565T();
        BNRoutePlaner.getInstance().m20368q(10);
    }

    /* JADX INFO: renamed from: u */
    public void m34642u() {
        m34571a(500L);
    }

    /* JADX INFO: renamed from: v */
    public void m34643v() {
        if (m34632k()) {
            m34625f();
        } else {
            m34617c();
        }
    }

    /* JADX INFO: renamed from: w */
    public void m34644w() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "onIndoorNaviDestroy-> isIndoorParkState=" + this.f32289e);
        }
        if (m34634m()) {
            this.f32287c.m34539a();
            m34630i();
        }
        m34552G();
        this.f32287c.m34541a(m34554I());
        this.f32286b = new C6943n();
        this.f32285a = null;
        this.f32288d = false;
        this.f32289e = false;
        this.f32294j = false;
        this.f32295k = false;
        this.f32296l = false;
        this.f32299o = false;
        this.f32300p = false;
        this.f32302r.setValue(Boolean.FALSE);
        m34591f(0);
        m34550E();
        C7424a.m39130a(this.f32306v);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32304t, true);
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32307w, true);
        C7439b.m39159b(this.f32308x);
    }

    /* JADX INFO: renamed from: x */
    public void m34645x() {
        this.f32287c.m34543a("室内导航异常!");
        C7411b.m39083r().m39087a("3.y.7.1", "1", null, null);
        m34533a(false);
    }

    /* JADX INFO: renamed from: y */
    public void m34646y() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "onYawing-> ");
        }
        this.f32291g = true;
        InterfaceC6891b interfaceC6891b = this.f32285a;
        if (interfaceC6891b != null) {
            interfaceC6891b.mo35868n();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m34647z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "onYawingComplete->: " + this.f32292h);
        }
        this.f32291g = false;
        InterfaceC6891b interfaceC6891b = this.f32285a;
        if (interfaceC6891b != null) {
            interfaceC6891b.mo35860E();
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m34632k() {
        return this.f32290f;
    }

    /* JADX INFO: renamed from: l */
    public boolean m34633l() {
        return this.f32288d;
    }

    /* JADX INFO: renamed from: m */
    public boolean m34634m() {
        return this.f32289e;
    }

    /* JADX INFO: renamed from: c */
    public void m34619c(boolean z10) {
        this.f32290f = z10;
    }

    /* JADX INFO: renamed from: c */
    public boolean m34620c(String str) {
        this.f32286b.m36654b(str);
        return m34595g(str);
    }

    /* JADX INFO: renamed from: c */
    public void m34617c() {
        C7411b.m39083r().m39087a("3.3.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        m34619c(true);
        C6784b.m34169g0().m34244u().m37274c(true);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$a */
    public class a extends AbstractC7333g {
        public a() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "requestIndoorParkInfo->onFailure ,statusCode + " + i10 + "responseString=" + str + SystemInfoUtil.COMMA + th2);
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "requestIndoorParkInfo-> onSuccess! responseString = " + str);
            }
            C6813d.this.m34576a(str, false);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m34587d(int i10) {
        return i10 == 1 || C6378a.f29433a.m31110k();
    }

    /* JADX INFO: renamed from: d */
    public void m34621d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("RGIndoorParkC", "enterIndoorBrowseState");
        }
        this.f32292h = true;
    }

    /* JADX INFO: renamed from: d */
    public void m34622d(boolean z10) {
        this.f32286b.m36650a(z10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.d$k */
    public class k extends AbstractC7333g {
        public k() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "requestStallInfo->onFailure ,statusCode + " + i10 + "responseString=" + str + SystemInfoUtil.COMMA + th2);
            }
            LogUtil.out("RGIndoorParkC", "requestStallInfo->onFailure ,statusCode + " + i10 + "responseString=" + str + SystemInfoUtil.COMMA + th2);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "requestStallInfo-> onSuccess! responseString = " + str);
            }
            LogUtil.out("RGIndoorParkC", "requestStallInfo-> onSuccess! responseString = " + str);
            C6813d.this.m34576a(str, true);
        }
    }

    /* JADX INFO: renamed from: g */
    public AbstractC1063x<Boolean> m34627g() {
        return this.f32302r;
    }

    /* JADX INFO: renamed from: g */
    public void m34628g(boolean z10) {
        this.f32287c.m34548b(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m34624e(boolean z10) {
        this.f32300p = z10;
    }

    /* JADX INFO: renamed from: e */
    public void m34623e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("RGIndoorParkC", "enterIndoorNormalState：" + this.f32291g);
        }
        this.f32292h = false;
    }

    /* JADX INFO: renamed from: f */
    public void m34626f(boolean z10) {
        this.f32299o = z10;
    }

    /* JADX INFO: renamed from: f */
    private void m34593f(String str) {
        HashMap<String, String> mapM34570a = m34570a(str, 2, 0);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "requestStallInfo->params:" + mapM34570a);
        }
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("IndoorParkService") + "/parking/api/navi/rpbyparkingspace", mapM34570a, new k(), null);
    }

    /* JADX INFO: renamed from: i */
    public void m34630i() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "hideIParkNaviMapClass: ");
        }
        C6812c c6812c = this.f32287c;
        if (c6812c != null) {
            int i10 = this.f32297m;
            if (i10 == 3 || i10 == 4) {
                c6812c.m34546a(false, i10);
                this.f32297m = 0;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m34589e(String str) {
        HashMap<String, String> mapM34570a = m34570a(str, 1, 0);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "requestIndoorParkInfo->params:" + mapM34570a);
        }
        RoutePlanNode routePlanNode = new RoutePlanNode();
        routePlanNode.setUID(str);
        C6806g c6806g = C6806g.f32247a;
        c6806g.m34476a(routePlanNode);
        c6806g.m34484b(true);
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("IndoorParkService") + "/parking/api/navi/rpbyparkbid", mapM34570a, new a(), null);
    }

    /* JADX INFO: renamed from: f */
    public void m34625f() {
        C7411b.m39083r().m39087a("3.3.1", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        m34619c(false);
        C6784b.m34169g0().m34244u().m37278o();
    }

    /* JADX INFO: renamed from: b */
    public void m34614b(int i10) {
        m34588e(i10);
    }

    /* JADX INFO: renamed from: b */
    private void m34581b(RoutePlanNode routePlanNode) {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (routePlanNode == null) {
            routePlanNode = c4927f.m22508g();
        }
        if (routePlanNode != null) {
            C6815k.m34664g().m34675f();
            C6815k.m34664g().m34667a(new ViewOnClickListenerC6906d(routePlanNode.getName(), m34556K().mo34532a()));
            if (C7270j.m38149b(routePlanNode.getParkType())) {
                TTSPlayerControl.playTTS("预订车位已被占用，点击更多车位，查看空闲车位", 1);
                return;
            } else {
                if (C7270j.m38147a(routePlanNode.getParkType())) {
                    TTSPlayerControl.playTTS("点击更多车位，查看空闲车位", 1);
                    return;
                }
                return;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "showMoreStallCard-> endNode == null !!");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m34615b(String str) {
        this.f32286b.m36663e(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.control.indoorpark.AbstractC6811b
    /* JADX INFO: renamed from: b */
    public boolean mo34534b() {
        return this.f32286b.m36681t() && this.f32286b.m36679r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m34597h(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "onNaviBegin-> isIndoorParkNavi=" + z10);
        }
        if (z10) {
            if (this.f32286b.m36686y()) {
                C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
                String str = c4927f.m22523o().mBuildingID;
                this.f32286b.m36666f(str);
                if (str == null) {
                    C7424a.m39134a(this.f32306v, 3000L);
                }
                String strM34547b = this.f32287c.m34547b();
                if (TextUtils.isEmpty(strM34547b)) {
                    strM34547b = c4927f.m22523o().mFloorId;
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGIndoorParkC", "onNaviBegin-> setCurFloor=" + strM34547b);
                }
                this.f32286b.m36654b(strM34547b);
            }
            C6823s.m34780f0().m34862a(false, false, false);
            String strM23132i = null;
            if (!this.f32286b.m36651a()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGIndoorParkC", "onNaviBegin-> quitNavi!");
                }
                this.f32286b.m36650a(false);
                this.f32287c.m34543a("没有bid或楼层list");
                C7411b.m39083r().m39087a("3.v.a", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
                C7411b.m39083r().m39087a("3.y.7.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
                m34533a(false);
                return;
            }
            this.f32286b.m36650a(false);
            this.f32296l = false;
            m34616b(true);
            if (this.f32301q) {
                return;
            }
            C5035a c5035a = C5044f.m23195c().f24128g0;
            if (BNSettingManager.supportBD() && c5035a.m23133j()) {
                strM23132i = c5035a.m23132i();
            }
            if (TextUtils.isEmpty(strM23132i)) {
                strM23132i = "即将为您开启内部路导航";
            }
            TTSPlayerControl.playTTS(strM23132i, 1);
            this.f32301q = true;
            return;
        }
        if (m34634m()) {
            C7424a.m39130a(this.f32306v);
            m34561P();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_INDOOR_PARK);
            C6828x.m34987a().m35216Z0();
            C3588e.m15545k().m15560b(false);
        }
        this.f32286b.m36646a(((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g());
    }

    /* JADX INFO: renamed from: a */
    public void m34613a(String str, String str2, double d10, double d11, int i10) {
        Context contextM34226e;
        if (m34633l()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "onClickIndoorParkSpace->isIndoorParkNavi ! return");
                return;
            }
            return;
        }
        if (C6805f.f32242a.m34440d()) {
            LogUtil.m37974e("RGIndoorParkC", "onClickIndoorParkSpace->isAceParkNavi ! return");
            return;
        }
        C6823s.m34780f0().m34941u();
        if (i10 == 5) {
            this.f32287c.m34540a(d11, d10);
            if (!C6823s.m34780f0().m34878b(130)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGIndoorParkC", "onClickIndoorParkSpace allowOperableNotificationShow false");
                    return;
                }
                return;
            }
            this.f32287c.m34536a(str, new c(str, str2, d10, d11)).mo23955g();
            return;
        }
        if (i10 == 6) {
            Context contextM34226e2 = C6784b.m34169g0().m34226e();
            if (contextM34226e2 != null) {
                TipTool.onCreateToastDialog(contextM34226e2, "当前车位被占用");
                return;
            }
            return;
        }
        if (i10 != 7 || (contextM34226e = C6784b.m34169g0().m34226e()) == null) {
            return;
        }
        TipTool.onCreateToastDialog(contextM34226e, "当前车位不可用");
    }

    /* JADX INFO: renamed from: a */
    private void m34572a(RoutePlanNode routePlanNode) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("enterArriveDestState-> endNode=");
            sb2.append(routePlanNode != null ? routePlanNode.toString() : null);
            enumC7268i.m38122e("RGIndoorParkC", sb2.toString());
        }
        BNRoutePlaner.getInstance().m20363o();
        C6828x.m34987a().m35269c0();
        BNRouteGuider.getInstance().stopRouteGuide();
        C6741d.m33915k().m33933i();
        C5231f.m24805o().mo24789h();
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.Voice)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.VOICE_STATE_EXIT);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENTER_ARRIVE_DEST);
        C6828x.m34987a().m35216Z0();
        C6524c.m32484a().m32504a(2);
        BNRoutePlaner.getInstance().m20368q(10);
        m34581b(routePlanNode);
    }

    /* JADX INFO: renamed from: a */
    private void m34573a(AbstractC6811b abstractC6811b) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("indoorPark", "initIndoorParkView-> isOrientationPortrait");
        }
        C5978b c5978bM34557L = m34557L();
        if (c5978bM34557L == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38108a("initIndoorParkView uiContext is null", new Exception());
                return;
            }
            return;
        }
        this.f32285a = new C6894e(C6784b.m34169g0().m34226e(), m34587d(c5978bM34557L.mo26199o()) ? (ViewGroup) C6851a.m35113X1().m35159F().findViewById(C4662R.id.bnav_rg_indoor_park_container) : null, abstractC6811b, m34557L());
    }

    /* JADX INFO: renamed from: a */
    public void m34610a(ViewGroup viewGroup, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("indoorPark", "orientationChanged-> orientation=" + i10);
        }
        if (this.f32285a == null || !m34587d(i10)) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(C4662R.id.bnav_rg_indoor_park_container);
        this.f32285a.mo35862a(viewGroup2);
        if (C6378a.f29433a.m31110k()) {
            this.f32285a.m35863a(viewGroup2, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34611a(C6943n c6943n) {
        if (c6943n != null) {
            if (this.f32286b == null) {
                this.f32286b = new C6943n();
            }
            this.f32286b.m36659d(c6943n.m36676o());
            this.f32286b.m36662e(c6943n.m36677p());
            this.f32286b.m36657c(c6943n.m36669h());
            if (c6943n.m36667g() != null) {
                this.f32286b.m36647a(c6943n.m36667g());
                m34569X();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34612a(String str) {
        this.f32286b.m36660d(str);
    }

    /* JADX INFO: renamed from: a */
    public void m34609a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "onNaviModeSwitch new: " + i10 + ", last:" + this.f32286b.m36673l());
        }
        this.f32286b.m36656c(i10);
        m34597h(this.f32286b.m36685x());
        m34591f(i10);
    }

    /* JADX INFO: renamed from: a */
    private void m34571a(long j10) {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32307w, false);
        C7418c.m39119a().mo39124a(this.f32307w, new C7420e(2, 0), j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34576a(String str, boolean z10) {
        JSONObject jSONObject;
        String strM36689a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkC", "handleIndoorParkInfoResponse-> isIndoorStall = " + z10);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.getInt("errno") != 0 || (jSONObject = jSONObject2.getJSONObject("data")) == null) {
                return;
            }
            m34577a(jSONObject, z10);
            RoutePlanNode routePlanNodeM36655c = this.f32286b.m36655c();
            C6943n c6943n = this.f32286b;
            if (routePlanNodeM36655c != null) {
                strM36689a = c6943n.m36655c().mName;
            } else {
                strM36689a = c6943n.m36667g() != null ? this.f32286b.m36667g().m36689a() : null;
            }
            C6943n c6943n2 = this.f32286b;
            c6943n2.m36648a(this.f32287c.m34538a(z10, c6943n2.m36676o(), this.f32286b.m36677p(), strM36689a));
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                e10.printStackTrace();
                enumC7268i2.m38122e("RGIndoorParkC", "handleIndoorParkInfoResponse-> exception! e = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34577a(JSONObject jSONObject, boolean z10) throws Exception {
        int i10 = jSONObject.getInt("type");
        this.f32286b.m36665f(i10);
        this.f32286b.m36649a(jSONObject);
        C6806g c6806g = C6806g.f32247a;
        c6806g.m34483b(jSONObject.toString());
        if (!this.f32286b.m36651a() && i10 != 4) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "parseStallData-> allowEnterIndoorPark return false!!!!");
                return;
            }
            return;
        }
        if (i10 == 1) {
            if (z10) {
                this.f32286b.m36645a(3);
                m34618c(1);
            }
        } else if (i10 == 2) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGIndoorParkC", "parseStallData-> TYPE_STALL_RECOMMEND，oldStall=" + this.f32286b.toString());
            }
            if (this.f32286b.m36667g() == null) {
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGIndoorParkC", "parseStallData-> curStall == null!! return");
                    return;
                }
                return;
            } else {
                this.f32294j = z10;
                m34580a(this.f32286b.m36667g(), 2);
                this.f32286b.m36645a(2);
            }
        } else if (i10 == 3) {
            this.f32286b.m36645a(1);
        } else if (i10 == 4) {
            this.f32286b.m36645a(5);
        }
        c6806g.m34486c((RoutePlanNode) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m34580a(C6943n.a aVar, int i10) {
        if (aVar == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkC", "changeIndoorParkStall-> stall = null!!!");
            }
            return false;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGIndoorParkC", "changeIndoorParkStall-> stall = " + aVar.toString() + ", entry =" + i10);
        }
        GeoPoint geoPoint = new GeoPoint();
        geoPoint.setLatitudeE6(aVar.m36699d());
        geoPoint.setLongitudeE6(aVar.m36697c());
        if (!geoPoint.isValid()) {
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGIndoorParkC", "changeIndoorParkStall-> !gp.isValid , carGeoPt = " + geoPoint.toString());
            }
            return false;
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeMo99640clone = c4927f.m22508g() != null ? c4927f.m22508g().mo99640clone() : null;
        RoutePlanNode routePlanNode = new RoutePlanNode(geoPoint, 8, aVar.m36689a(), (String) null, aVar.m36693b());
        routePlanNode.mNodeType = 0;
        if (!C6784b.m34169g0().m34238o().mo21282a(routePlanNode, i10)) {
            return false;
        }
        this.f32286b.m36646a(routePlanNodeMo99640clone);
        this.f32298n = routePlanNodeMo99640clone;
        this.f32293i = BNRoutePlaner.getInstance().m20375v();
        C7439b.m39156a(this.f32308x);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.control.indoorpark.AbstractC6811b
    /* JADX INFO: renamed from: a */
    public C6943n mo34532a() {
        return this.f32286b;
    }
}
