package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5490b;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.data.p138vm.C5600s;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.carlife.controller.ViewOnKeyListenerC6121a;
import com.baidu.navisdk.ugc.replenishdetails.C6548a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Arrays;
import kotlin.jvm.internal.C15518n0;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewQuitNaviComponent extends RGUiComponent<C5978b> implements InterfaceC4721a, View.OnClickListener {

    /* JADX INFO: renamed from: s */
    private View f29138s;

    /* JADX INFO: renamed from: t */
    private TextView f29139t;

    /* JADX INFO: renamed from: u */
    private ImageView f29140u;

    /* JADX INFO: renamed from: v */
    private View f29141v;

    /* JADX INFO: renamed from: w */
    private View f29142w;

    /* JADX INFO: renamed from: x */
    private EnumC4915u f29143x;

    /* JADX INFO: renamed from: y */
    private boolean f29144y;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGNewQuitNaviComponent$a */
    public static final class C6265a extends C6920u.l {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGNewQuitNaviComponent$a$a */
        public static final class a extends AbstractRunnableC7425b {
            public a() {
                super("quitNavToH5");
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                Window window;
                Activity activityM20961b = C4665a.m20958c().m20961b();
                if (activityM20961b != null && (window = activityM20961b.getWindow()) != null) {
                    window.setSoftInputMode(32);
                }
                C6548a c6548a = C6548a.f30778a;
                c6548a.m32640e();
                c6548a.m32635a();
            }
        }

        public C6265a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGNewQuitNaviComponent.this).f22318g, "onHideQuiteBtn: ");
            }
            C5490b c5490b = (C5490b) ((C5978b) RGNewQuitNaviComponent.this.m21129l()).mo25969c(C5490b.class);
            if (c5490b != null) {
                c5490b.m26722c(false);
            }
            C7411b.m39083r().mo21702a("3.7.5", "1");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGNewQuitNaviComponent.this.m30686R();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: d */
        public void mo30700d() {
            RGNewQuitNaviComponent.this.m30676K();
            C7424a.m39134a((AbstractRunnableC7425b) new a(), 2000L);
            C7411b.m39083r().m39086a("8.8.1.3", C5369b.m25766i().mo21367a() == 1 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewQuitNaviComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f29143x = EnumC4915u.BOTTOM;
        this.f29144y = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public final void m30676K() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "clickQuitNavi: ");
        }
        InterfaceC7030a interfaceC7030aM26210z = ((C5978b) m21129l()).m26210z();
        if (interfaceC7030aM26210z == null || !BNSettingManager.isQuitNaviEnable()) {
            return;
        }
        interfaceC7030aM26210z.mo37344n();
        C4943l.m22634x().m22645t();
        C7411b.m39083r().mo21702a("3.7.5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        C7411b.m39083r().m39087a("3.v.a", "1", "1", null);
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_quit_navi"));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX INFO: renamed from: L */
    private final String m30678L() {
        int i10;
        long j10;
        Bundle bundle = new Bundle();
        boolean routeDrivingInfo = BNRouteGuider.getInstance().getRouteDrivingInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getDrivingInfo: " + routeDrivingInfo + ',' + bundle);
        }
        if (bundle.containsKey("distance")) {
            long j11 = bundle.getLong("distance");
            if (j11 >= 0) {
                i10 = (int) j11;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        if (bundle.containsKey("time")) {
            j10 = bundle.getLong("time");
            if (j10 < 0) {
                j10 = 0;
            }
        } else {
            j10 = 0;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getDrivingInfo: drivingDistance = " + i10 + ", drivingTime = " + j10);
        }
        if (i10 < 0 || j10 < 0) {
            if (!enumC7268i.m38117c()) {
                return null;
            }
            enumC7268i.m38116c(this.f22318g, "getDrivingInfo data not valid");
            return null;
        }
        String strM38225c = i10 > 0 ? C7283p0.m38225c(i10) : "--米";
        String strM38224b = j10 > 0 ? C7283p0.m38224b(j10) : "--分钟";
        C15518n0 c15518n0 = C15518n0.f83341a;
        String str = String.format("%s %s %s", Arrays.copyOf(new Object[]{"已行驶", strM38225c, strM38224b}, 3));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getDrivingInfo: ".concat(str));
        }
        return str;
    }

    /* JADX INFO: renamed from: M */
    private final Typeface m30679M() {
        return (mo27578J() && this.f28203q == 2) ? Typeface.defaultFromStyle(1) : Typeface.defaultFromStyle(0);
    }

    /* JADX INFO: renamed from: N */
    private final void m30681N() {
        View view = this.f29138s;
        if (view != null) {
            view.setVisibility(8);
        }
        m29078E();
    }

    /* JADX INFO: renamed from: O */
    private final void m30683O() {
        this.f29141v = this.f34645j.findViewById(C4662R.id.bn_rg_bottombar_new_right_ly);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("initExitBtn exitBtn width = ");
            View view = this.f29141v;
            sb2.append(view != null ? Integer.valueOf(view.getWidth()) : null);
            sb2.append(' ');
            enumC7268i.m38122e(str, sb2.toString());
        }
        this.f29139t = (TextView) this.f34645j.findViewById(C4662R.id.bnav_rg_bottombar_new_right_btn);
        this.f29140u = (ImageView) this.f34645j.findViewById(C4662R.id.bnav_rg_bottombar_new_right_icon);
        this.f29142w = this.f34645j.findViewById(C4662R.id.add_report);
        View view2 = this.f29141v;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        TextView textView = this.f29139t;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.f29140u;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        View view3 = this.f29142w;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        ViewOnKeyListenerC6121a.m29847f().m29851b(this.f29139t);
    }

    /* JADX INFO: renamed from: P */
    private final boolean m30684P() {
        return (mo27578J() && this.f28203q == 2) ? false : true;
    }

    /* JADX INFO: renamed from: Q */
    private final boolean m30685Q() {
        View view = this.f29138s;
        return view != null && view.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final void m30686R() {
        if (C6805f.f32242a.m34436a()) {
            return;
        }
        C6548a.f30778a.m32635a();
        m30676K();
        ViewOnKeyListenerC6121a.m29847f().m29853c();
    }

    /* JADX INFO: renamed from: S */
    private final void m30687S() {
        String strM30678L = m30678L();
        C6920u c6920uM36277a = C6828x.m34987a().m35285f(10086).m36311o(100).m36290e(20000).m36277a("是否退出导航？");
        if (strM30678L == null) {
            strM30678L = "";
        }
        c6920uM36277a.m36282b((CharSequence) strM30678L).m36303k(2).m36304k(false).m36287c("退出导航").m36291e(C6548a.f30778a.m32638c().size() > 0 ? "完善上报" : null).m36283b("取消").m36271Z().m36276a(new C6265a()).m36272a(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RGNewQuitNaviComponent.m30690a(this.f29214a, view);
            }
        }).mo23955g();
        ViewOnKeyListenerC6121a.m29847f().m29854d();
    }

    /* JADX INFO: renamed from: T */
    private final void m30688T() {
        C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
        c5758aM34233j.getClass();
        C5758a.m28072a(c5758aM34233j, "RGVirtualHumanService", 1, "1307", null, null, 24, null);
    }

    /* JADX INFO: renamed from: e */
    private final void m30696e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeQuiteViewChange: isShowQuite = " + z10);
        }
        this.f29144y = z10;
        ImageView imageView = this.f29140u;
        if (imageView != null) {
            if (m30684P()) {
                imageView.setVisibility(0);
                C7080b.m37789a(imageView, m30697f(z10));
            } else {
                imageView.setVisibility(8);
            }
        }
        TextView textView = this.f29139t;
        if (textView != null) {
            textView.setVisibility(0);
            if (z10) {
                textView.setText(C4662R.string.nsdk_string_exit);
            } else {
                textView.setText(C4662R.string.nsdk_string_close_detail);
            }
            if (mo27578J() && this.f28203q == 2) {
                textView.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.nsdk_rg_icar_eta_quite_txt_size));
            } else {
                textView.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_14dp));
            }
            textView.setTypeface(m30679M());
        }
    }

    /* JADX INFO: renamed from: f */
    private final int m30697f(boolean z10) {
        return !z10 ? C4662R.drawable.bnav_bottom_new_right_pack : C4662R.drawable.bnav_bottom_new_right_exit;
    }

    /* JADX INFO: renamed from: g */
    private final void m30698g(boolean z10) {
        m30687S();
        if (z10) {
            m29078E();
            m29083e(10000);
        }
        C7411b.m39083r().m39089b("3.7.5");
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: I */
    public void mo27566I() {
        m30681N();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE /* 7001 */:
                View view = this.f29141v;
                if (view != null) {
                    view.setVisibility(0);
                }
                return null;
            case 7002:
                View view2 = this.f29141v;
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                return null;
            case 7003:
            default:
                return super.mo19154a(c4323a);
            case 7004:
                return C4330h.m19157a().m19159a(this);
            case 7005:
                Object objM19127a = c4323a.m19127a("need_reset_time_out");
                objM19127a.getClass();
                m30698g(((Boolean) objM19127a).booleanValue());
                return null;
            case 7006:
                if (m30685Q()) {
                    m30681N();
                }
                return null;
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30683O();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewQuitNaviComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_bottombar_new_ll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getClass();
        int id2 = view.getId();
        if (id2 == C4662R.id.bnav_rg_bottombar_new_right_btn || id2 == C4662R.id.bnav_rg_bottombar_new_right_icon) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "rightBtnClick: cutScrollStatus = " + this.f29143x);
            }
            if (this.f29143x != EnumC4915u.BOTTOM) {
                C5574q c5574q = (C5574q) ((C5978b) m21129l()).mo25969c(C5574q.class);
                if (c5574q != null) {
                    c5574q.m27142a(true);
                    return;
                }
                return;
            }
            if (((C5978b) m21129l()).m26208x() != null) {
                InterfaceC4704l interfaceC4704lM26208x = ((C5978b) m21129l()).m26208x();
                interfaceC4704lM26208x.getClass();
                interfaceC4704lM26208x.mo20038x0();
            }
            if (C4820j.m21711f() || C4820j.m21712g()) {
                m30686R();
            } else {
                m30698g(true);
                m30688T();
            }
            C5490b c5490b = (C5490b) ((C5978b) m21129l()).mo25969c(C5490b.class);
            if (c5490b != null) {
                c5490b.m26722c(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        final C5600s c5600s = (C5600s) ((C5978b) m21129l()).mo25969c(C5600s.class);
        if (c5600s != null) {
            c5600s.m27293d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.v
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewQuitNaviComponent.m30693a(this.f29210a, (Integer) obj);
                }
            });
            c5600s.m27294e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.w
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewQuitNaviComponent.m30691a(this.f29211a, c5600s, (EnumC4915u) obj);
                }
            });
        }
        C5574q c5574q = (C5574q) ((C5978b) m21129l()).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27145d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.x
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewQuitNaviComponent.m30692a(this.f29213a, (Boolean) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"bottom_eta_init"};
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: t */
    public boolean mo30203t() {
        if (!m30685Q()) {
            return false;
        }
        m30681N();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        m30696e(this.f29144y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30693a(RGNewQuitNaviComponent rGNewQuitNaviComponent, Integer num) {
        rGNewQuitNaviComponent.getClass();
        View view = rGNewQuitNaviComponent.f29141v;
        if (view == null) {
            return;
        }
        num.getClass();
        view.setVisibility(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30691a(RGNewQuitNaviComponent rGNewQuitNaviComponent, C5600s c5600s, EnumC4915u enumC4915u) {
        rGNewQuitNaviComponent.getClass();
        c5600s.getClass();
        if (enumC4915u != null) {
            rGNewQuitNaviComponent.f29143x = enumC4915u;
            EnumC4915u enumC4915u2 = EnumC4915u.BOTTOM;
            View view = rGNewQuitNaviComponent.f29141v;
            if (enumC4915u == enumC4915u2) {
                if (view != null) {
                    Integer value = c5600s.m27293d().getValue();
                    value.getClass();
                    view.setVisibility(value.intValue());
                }
                rGNewQuitNaviComponent.m30696e(true);
                return;
            }
            if (view != null) {
                view.setVisibility(0);
            }
            if (rGNewQuitNaviComponent.m30685Q()) {
                rGNewQuitNaviComponent.m30681N();
            }
            rGNewQuitNaviComponent.m30696e(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30692a(RGNewQuitNaviComponent rGNewQuitNaviComponent, Boolean bool) {
        rGNewQuitNaviComponent.getClass();
        if (bool == null || bool.booleanValue() || !rGNewQuitNaviComponent.m30685Q()) {
            return;
        }
        rGNewQuitNaviComponent.m30681N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30690a(RGNewQuitNaviComponent rGNewQuitNaviComponent, View view) {
        rGNewQuitNaviComponent.getClass();
        C5490b c5490b = (C5490b) ((C5978b) rGNewQuitNaviComponent.m21129l()).mo25969c(C5490b.class);
        if (c5490b != null) {
            c5490b.m26722c(false);
        }
        C7411b.m39083r().mo21702a("3.7.5", "1");
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m30681N();
    }
}
