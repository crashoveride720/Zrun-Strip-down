package com.baidu.navisdk.pronavi.p154ui.yaw;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6820p;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j;
import com.baidu.navisdk.p159ui.routeguide.module.convoy.C6956a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.C5457m;
import com.baidu.navisdk.pronavi.data.p138vm.C5487a0;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: loaded from: classes2.dex */
public final class RGYawComponent extends RGUiModuleGroup<C5978b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGYawComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: a */
    private final void m31076a(C5457m.c cVar) {
        if (C6828x.m34987a().m35148B0()) {
            return;
        }
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return;
        }
        C4927f c4927f = (C4927f) abstractC4922aM22466a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("handleYawPanelData high," + c4927f.m22528t() + ", state:" + c4927f.m22517j());
        }
        int iM22517j = c4927f.m22517j();
        if (c4927f.m22528t() && iM22517j == 3) {
            C7411b.m39083r().m39089b("3.6.4.2");
            String strM37807g = C7080b.m37807g(C4662R.string.nsdk_yawing_success_on_bridge);
            strM37807g.getClass();
            C6820p.m34717b().m34721b(3);
            C6823s.m34780f0().m34854a(strM37807g, true);
            return;
        }
        if (!c4927f.m22528t() || iM22517j != 4) {
            m31079b(cVar);
            return;
        }
        C7411b.m39083r().m39089b("3.6.4.3");
        String strM37807g2 = C7080b.m37807g(C4662R.string.nsdk_yawing_success_under_bridge);
        strM37807g2.getClass();
        C6820p.m34717b().m34721b(4);
        C6823s.m34780f0().m34854a(strM37807g2, true);
    }

    /* JADX INFO: renamed from: b */
    private final void m31079b(C5457m.c cVar) {
        boolean z10 = cVar.m26394b().m26388a() == 1;
        String strM26389b = cVar.m26394b().m26389b();
        String strM26392e = cVar.m26394b().m26392e();
        String strM26390c = cVar.m26394b().m26390c();
        int i10 = z10 ? 300 : 100;
        Drawable drawableM37806f = z10 ? C7080b.m37806f(C4662R.drawable.nsdk_notification_yaw) : C7080b.m37806f(C4662R.drawable.nsdk_notification_success);
        if (TextUtils.isEmpty(strM26389b) || !z10) {
            strM26389b = C7080b.m37807g(C4662R.string.nsdk_route_result_yawing_success);
            strM26389b.getClass();
        }
        if (TextUtils.isEmpty(strM26390c) || !z10) {
            strM26390c = C7080b.m37807g(C4662R.string.nsdk_route_result_yawing_success);
            strM26390c.getClass();
        }
        TTSPlayerControl.playTTS(strM26390c, 1);
        C6895j c6895jM35917d = C6828x.m34987a().m35278e(112).m35925k(i10).m35914b(drawableM37806f).m35916c(strM26389b).m35917d(strM26392e);
        c6895jM35917d.m35921g(cVar.m26394b().m26391d() * 1000);
        c6895jM35917d.mo23955g();
        C7411b.m39083r().mo21702a("11.0.19.1702", z10 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1");
    }

    /* JADX INFO: renamed from: e */
    private final void m31080e(int i10) {
        if (i10 != 65) {
            if (i10 != 66) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleYawStatus : YAWING_FAILED");
            }
            C6784b.m34169g0().m34227e(true);
            C6828x.m34987a().m35302i(false);
            C6828x.m34987a().m35330o(true);
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g, "handleYawStatus : YAWING_SUCCESS");
        }
        C6803d.m34416j().m34421a(10, true);
        C6828x.m34987a().m35330o(false);
        if (C6784b.m34169g0().m34185O()) {
            C6784b.m34169g0().m34227e(false);
            C7411b.m39083r().m39087a("3.6.4.1", null, "1", null);
        }
        C6784b.m34169g0().m34198a();
        C6828x.m34987a().m35302i(false);
        if (BNRoutePlaner.getInstance().m20332B() && C6956a.f33873c) {
            C6956a.f33873c = false;
            ((C5978b) this.f22320i).m20786j().m19141e("RGSettingPageComponent").m19123a(10001).m19126a();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGYawComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        C5487a0 c5487a0 = (C5487a0) ((C5978b) this.f22320i).mo25969c(C5487a0.class);
        if (c5487a0 != null) {
            c5487a0.m26714e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.yaw.a
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGYawComponent.m31077a(this.f29431a, (C5457m.c) obj);
                }
            });
            c5487a0.m26713d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.yaw.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGYawComponent.m31078a(this.f29432a, (Integer) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31078a(RGYawComponent rGYawComponent, Integer num) {
        rGYawComponent.getClass();
        if (num != null) {
            rGYawComponent.m31080e(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31077a(RGYawComponent rGYawComponent, C5457m.c cVar) {
        rGYawComponent.getClass();
        if (cVar != null) {
            boolean zM34935p = C6823s.m34780f0().m34935p(2);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(rGYawComponent.f22318g, "yawTransPanelData : hasShowLocalMsg = " + zM34935p + ", data = " + cVar);
            }
            if (zM34935p || cVar.m26393a() != 1) {
                return;
            }
            rGYawComponent.m31076a(cVar);
        }
    }
}
