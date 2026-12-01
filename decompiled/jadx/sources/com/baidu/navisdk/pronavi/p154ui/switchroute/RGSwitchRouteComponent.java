package com.baidu.navisdk.pronavi.p154ui.switchroute;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.event.C4489c;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget;
import com.baidu.navisdk.module.asr.busi.C4971e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.instruction.EnumC6746e;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.C5454j;
import com.baidu.navisdk.pronavi.data.p138vm.C5621z;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.util.common.C7271j0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSwitchRouteComponent extends RGUiModuleGroup<C5978b> {

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.switchroute.RGSwitchRouteComponent$a */
    public static final class C6367a extends ImageLoaderCustomTarget<Drawable> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6895j f29410a;

        public C6367a(C6895j c6895j) {
            this.f29410a = c6895j;
        }

        @Override // com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onImageLoaderResourceReady(Drawable drawable) {
            C6895j c6895j = this.f29410a;
            if (drawable == null) {
                c6895j.m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_success));
            } else {
                c6895j.m35914b(drawable);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSwitchRouteComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: a */
    private final void m31014a(C5454j c5454j) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleSwitchRouteData: hasCalcRouteOk = " + C6784b.m34169g0().m34171A());
        }
        if (!C6784b.m34169g0().m34171A()) {
            C7271j0.m38152d().m38200a(502);
            C7271j0.m38152d().m38205b(502);
            return;
        }
        if (c5454j.m26362f() == 1) {
            if (c5454j.m26352b() == 0) {
                C7411b.m39083r().m39087a("3.s.3", null, "1", null);
            } else if (c5454j.m26352b() == 1 || c5454j.m26352b() == 2) {
                C7411b.m39083r().m39087a("3.s.3", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            }
            if (!TextUtils.isEmpty(c5454j.m26358e())) {
                if (!C6851a.m35113X1().m35169I0()) {
                    TTSPlayerControl.stopVoiceTTSOutput();
                }
                TTSPlayerControl.playTTS("叮", 1);
                TTSPlayerControl.playTTS(c5454j.m26358e(), 1);
            }
            m31016b(c5454j);
            return;
        }
        EnumC6746e enumC6746e = EnumC6746e.INSTANCE;
        if (enumC6746e.m33961b()) {
            C7411b.m39083r().m39087a("3.c.j.7.5", enumC6746e.m33957a(), "1", null);
            enumC6746e.m33960a(false);
        }
        m31016b(c5454j);
        if (C4971e.m22769c().m22773b()) {
            C4971e.m22769c().m22772a(false);
            C6784b.m34169g0().m34244u().m37272a(4000L);
            TTSPlayerControl.playXDTTSText(C4971e.m22769c().m22770a(), 1);
            return;
        }
        String strM37807g = C7080b.m37807g(C4662R.string.asr_rg_switch_route_success);
        if (!TextUtils.isEmpty(c5454j.m26358e())) {
            strM37807g = c5454j.m26358e();
        }
        if (C6954y.m36851z().m36886w()) {
            TTSPlayerControl.playXDTTSText(strM37807g, 1);
            return;
        }
        TTSPlayerControl.playTTS(strM37807g, 1);
        int iM26363g = c5454j.m26363g();
        if (iM26363g == 0) {
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_multi_route_switch"));
        } else {
            if (iM26363g != 9) {
                return;
            }
            C4505a.m19873a().m19879a(new C4489c("asr_e_s_weak_fast_route_yes"));
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m31016b(C5454j c5454j) {
        if (TextUtils.isEmpty(c5454j.m26357d())) {
            String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_rp_build_success);
            strM37807g.getClass();
            c5454j.m26354b(strM37807g);
        }
        boolean z10 = c5454j.m26349a() == 1;
        String strM26355c = c5454j.m26355c();
        int i10 = z10 ? 300 : 100;
        C6895j c6895jM35278e = C6828x.m34987a().m35278e(108);
        c6895jM35278e.m35925k(i10).m35921g(10000).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_success)).m35916c(c5454j.m26357d()).mo23955g();
        ImageLoader.with(((C5978b) this.f22320i).mo20774a()).load(strM26355c).placeHolder(C7080b.m37806f(C4662R.drawable.nsdk_notification_success)).into(new C6367a(c6895jM35278e));
        C7411b.m39083r().mo21702a("11.0.19.1703", z10 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1");
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSwitchRouteComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C1065y<C5454j> c1065yM27401d;
        super.mo27552r();
        C5621z c5621z = (C5621z) ((C5978b) this.f22320i).mo25969c(C5621z.class);
        if (c5621z == null || (c1065yM27401d = c5621z.m27401d()) == null) {
            return;
        }
        c1065yM27401d.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.switchroute.a
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGSwitchRouteComponent.m31015a(this.f29411a, (C5454j) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31015a(RGSwitchRouteComponent rGSwitchRouteComponent, C5454j c5454j) {
        rGSwitchRouteComponent.getClass();
        if (c5454j != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(rGSwitchRouteComponent.f22318g, "switchRouteData = " + c5454j);
            }
            rGSwitchRouteComponent.m31014a(c5454j);
        }
    }
}
