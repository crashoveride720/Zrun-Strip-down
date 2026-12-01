package com.baidu.navisdk.p159ui.routeguide.model;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.asr.EnumC4974d;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.instruction.EnumC6746e;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.InterfaceC7379e;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.y */
/* JADX INFO: loaded from: classes3.dex */
public class C6954y {

    /* JADX INFO: renamed from: x */
    private static C6954y f33845x;

    /* JADX INFO: renamed from: a */
    public boolean f33846a = false;

    /* JADX INFO: renamed from: b */
    public boolean f33847b = false;

    /* JADX INFO: renamed from: c */
    private int f33848c = -1;

    /* JADX INFO: renamed from: d */
    private int f33849d = 0;

    /* JADX INFO: renamed from: e */
    private int f33850e = -1;

    /* JADX INFO: renamed from: f */
    public int f33851f = -1;

    /* JADX INFO: renamed from: g */
    public int f33852g = -1;

    /* JADX INFO: renamed from: h */
    private String f33853h = null;

    /* JADX INFO: renamed from: i */
    private String f33854i = null;

    /* JADX INFO: renamed from: j */
    private String f33855j = null;

    /* JADX INFO: renamed from: k */
    private int f33856k = 0;

    /* JADX INFO: renamed from: l */
    private String f33857l = null;

    /* JADX INFO: renamed from: m */
    private String f33858m = null;

    /* JADX INFO: renamed from: n */
    private int f33859n = 0;

    /* JADX INFO: renamed from: o */
    private int f33860o = 0;

    /* JADX INFO: renamed from: p */
    private int f33861p = -1;

    /* JADX INFO: renamed from: q */
    private int f33862q = -1;

    /* JADX INFO: renamed from: r */
    public int f33863r = 0;

    /* JADX INFO: renamed from: s */
    private boolean f33864s = false;

    /* JADX INFO: renamed from: t */
    public String f33865t = null;

    /* JADX INFO: renamed from: u */
    private boolean f33866u = false;

    /* JADX INFO: renamed from: v */
    private int f33867v = 0;

    /* JADX INFO: renamed from: w */
    private final AbstractC6919t.e f33868w = new e(this);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.y$a */
    public class a implements View.OnClickListener {
        public a(C6954y c6954y) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6784b.m34169g0().m34201a(2, false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.y$c */
    public class c extends C6920u.l {
        public c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C6954y.this.f33846a = false;
            C6823s.m34780f0().m34916f(103);
            C6784b.m34169g0().m34244u().m37279p();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C6954y.this.f33846a = false;
            C6823s.m34780f0().m34916f(103);
            C6784b.m34169g0().m34244u().m37279p();
            C7411b.m39083r().m39087a("3.s.7", String.valueOf(C6954y.this.f33862q), "1", String.valueOf(C6954y.this.f33863r));
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C6954y.this.f33846a = false;
            Bundle bundle = new Bundle();
            bundle.putInt("source", 4);
            bundle.putInt("page", 1);
            bundle.putInt("onroute", 1);
            C6784b.m34169g0().m34216b(C6954y.this.f33853h, true, bundle);
            C7411b.m39083r().m39087a("3.s.7", String.valueOf(C6954y.this.f33862q), "5", String.valueOf(C6954y.this.f33863r));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.y$e */
    public class e extends AbstractC6919t.f {
        public e(C6954y c6954y) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRouteRecommendModel", "RGMMNotificationBaseView.NotificationDisplayListener - onShowWithAnim");
            }
            C6828x.m34987a().m35248b();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRouteRecommendModel", "RGMMNotificationBaseView.NotificationDisplayListener - onShowWithOutAnim");
            }
            C6828x.m34987a().m35248b();
        }
    }

    private C6954y() {
    }

    /* JADX INFO: renamed from: A */
    private C6920u m36843A() {
        if (!C6823s.m34780f0().m34878b(103)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRouteRecommendModel", "getRouteInfoNotificationView allowOperableNotificationShow return false!");
            }
            return null;
        }
        String str = this.f33865t;
        if (str == null) {
            str = "您已切换到参考路线";
        }
        C6920u c6920uMo35843a = C6828x.m34987a().m35285f(103).m36311o(100).m36290e(m36851z().m36852a()).m36277a(str).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_confirm)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_negative)).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_route_recommend)).m36314p(true).m36276a(new d(this)).mo35843a(this.f33868w);
        c6920uMo35843a.m36303k(2);
        C7411b.m39083r().m39087a("3.s.3.1", "1", null, null);
        return c6920uMo35843a;
    }

    /* JADX INFO: renamed from: B */
    private C6920u m36844B() {
        if (!C6823s.m34780f0().m34878b(103)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRouteRecommendModel", "getRouteSwitchNotificationView allowOperableNotificationShow return false!");
            }
            return null;
        }
        String str = this.f33857l;
        if (str == null) {
            str = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(str);
        String str2 = this.f33858m;
        C6920u c6920uM36303k = C6828x.m34987a().m35285f(103).m36311o(this.f33860o == 2 ? 300 : 100).m36290e(30000).m36282b((CharSequence) (str2 != null ? str2 : "")).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_ok)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36314p(true).m36308m(true).m36276a(new b()).m36272a(new a(this)).mo35843a(this.f33868w).m36303k(2);
        int i10 = this.f33859n;
        if (i10 == 1001) {
            C7411b.m39083r().m39087a("3.s.6", String.valueOf(this.f33862q), "0", String.valueOf(this.f33863r));
            c6920uM36303k.m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_route_recommend_1001)).m36277a(spannedFromHtml);
            ImageView imageViewM36269W = c6920uM36303k.m36269W();
            if (imageViewM36269W != null) {
                imageViewM36269W.setTag(Integer.valueOf(C4662R.drawable.nsdk_notification_route_recommend_1001));
                return c6920uM36303k;
            }
        } else if (i10 == 1002) {
            C7411b.m39083r().m39087a("3.s.6", String.valueOf(this.f33862q), "0", String.valueOf(this.f33863r));
            c6920uM36303k.m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_route_recommend_1002)).m36277a(spannedFromHtml);
            ImageView imageViewM36269W2 = c6920uM36303k.m36269W();
            if (imageViewM36269W2 != null) {
                imageViewM36269W2.setTag(Integer.valueOf(C4662R.drawable.nsdk_notification_route_recommend_1002));
                return c6920uM36303k;
            }
        } else {
            String str3 = C4929a.m22560i().m22568a().f23603u0;
            String str4 = C4929a.m22560i().m22568a().f23605v0;
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                C7411b.m39083r().m39087a("3.s.6", String.valueOf(this.f33862q), "1", String.valueOf(this.f33863r));
                c6920uM36303k.m36278a(str3, new C7376b.b().m38832b(C4662R.drawable.nsdk_notification_route_recommend).m38831a(), (InterfaceC7379e) null).m36277a(Html.fromHtml(str4 + str));
                return c6920uM36303k;
            }
            C7411b.m39083r().m39087a("3.s.6", String.valueOf(this.f33862q), "0", String.valueOf(this.f33863r));
            c6920uM36303k.m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_route_recommend)).m36277a(spannedFromHtml);
            ImageView imageViewM36269W3 = c6920uM36303k.m36269W();
            if (imageViewM36269W3 != null) {
                imageViewM36269W3.setTag(Integer.valueOf(C4662R.drawable.nsdk_notification_route_recommend));
            }
        }
        return c6920uM36303k;
    }

    /* JADX INFO: renamed from: C */
    private C6895j m36845C() {
        C6895j c6895jM35916c;
        int i10;
        String strM36871h = m36851z().m36871h();
        if (TextUtils.isEmpty(strM36871h)) {
            c6895jM35916c = null;
        } else {
            Drawable drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_route_recommend);
            if (this.f33867v == 2) {
                drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_abnormal);
                i10 = 130;
            } else {
                i10 = 100;
            }
            c6895jM35916c = C6828x.m34987a().m35278e(123).m35925k(i10).m35914b(drawableM37806f).m35916c(strM36871h);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteRecommendModel", "getSupplyDataNoRouteNotificationView(), view = " + c6895jM35916c + " content = " + strM36871h);
        }
        return c6895jM35916c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public boolean m36846D() {
        int i10 = this.f33848c;
        return i10 == 7 || i10 == 13;
    }

    /* JADX INFO: renamed from: a */
    private void m36847a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("parseRouteInfo: bundle --> ");
            sb2.append(bundle == null ? "null" : bundle.toString());
            enumC7268i.m38122e("RGRouteRecommendModel", sb2.toString());
        }
        if (bundle == null) {
            m36887x();
            return;
        }
        this.f33859n = bundle.getInt("nIconID");
        this.f33860o = bundle.getInt("nPattern");
        bundle.getInt("nDisplayDuation");
        this.f33857l = bundle.getString("usContent");
        this.f33858m = bundle.getString("usSubContent");
        this.f33855j = bundle.getString("usReasonDesc");
        this.f33854i = bundle.getString("usVoiceContent");
        this.f33856k = bundle.getInt("usVoiceContentType");
        this.f33853h = bundle.getString("usInfoID");
        this.f33861p = bundle.getInt("enVoiceBroadType");
        this.f33862q = bundle.getInt("enPushType");
        this.f33863r = bundle.getInt("enUpdateRouteSource");
        this.f33854i = bundle.getString("usVoiceContent");
        bundle.getString("usVoiceTxt");
        this.f33865t = bundle.getString("usUITxt");
        bundle.getInt("enType");
        this.f33864s = bundle.getBoolean("ETAQueryNeedVia");
        bundle.getInt("unTime");
        this.f33851f = bundle.getInt("nBeginIndex", -1);
        this.f33852g = bundle.getInt("nEndIndex", -1);
        this.f33867v = bundle.getInt("enBaseMapType", 0);
        C6953x.m36842a(bundle);
    }

    /* JADX INFO: renamed from: z */
    public static C6954y m36851z() {
        if (f33845x == null) {
            f33845x = new C6954y();
        }
        return f33845x;
    }

    /* JADX INFO: renamed from: b */
    public String m36857b() {
        return C4980b.m22795a(this.f33866u, this.f33863r);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC6919t m36860c() {
        int i10 = this.f33848c;
        if (i10 == 3) {
            return m36843A();
        }
        if (i10 != 7) {
            if (i10 == 20) {
                return m36845C();
            }
            if (i10 != 29) {
                if (i10 != 13) {
                    if (i10 != 14) {
                        return null;
                    }
                }
            }
            return m36868f();
        }
        return m36844B();
    }

    /* JADX INFO: renamed from: d */
    public void m36864d(int i10) {
        this.f33862q = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m36867e(int i10) {
        this.f33850e = i10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x003f. Please report as an issue. */
    /* JADX INFO: renamed from: f */
    public C6920u m36868f() {
        String str;
        String str2;
        int i10;
        if (!EnumC4802b.FUNC_UGC_DETAILS.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b("RGRouteRecommendModel", "getUGCEventNotificationView: FUNC_UGC_DETAILS not enable");
            }
            return null;
        }
        int i11 = this.f33848c;
        if (i11 == 14 || i11 == 29) {
            int i12 = this.f33859n;
            if (i12 == 110) {
                str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174329/btn_ugc_event_notice_110@3x.png";
            } else if (i12 == 129) {
                str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174341/btn_ugc_event_notice_129@3x.png";
            } else if (i12 == 401) {
                str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174354/btn_ugc_event_notice_401@3x.png";
            } else if (i12 == 504) {
                str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174537/btn_ugc_event_notice_504@3x.png";
            } else if (i12 != 501 && i12 != 502) {
                switch (i12) {
                    case 101:
                        i10 = C4662R.drawable.nsdk_type_default_trafic_jam;
                        str2 = null;
                        break;
                    case 102:
                        str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174221/btn_ugc_event_notice_102@3x.png";
                        break;
                    case 103:
                        str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174241/btn_ugc_event_notice_103@3x.png";
                        break;
                    case 104:
                        str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174253/btn_ugc_event_notice_104@3x.png";
                        break;
                    case 105:
                        str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174304/btn_ugc_event_notice_105@3x.png";
                        break;
                    case 106:
                        i10 = C4662R.drawable.nsdk_type_default_road_police_color;
                        str2 = null;
                        break;
                    case 107:
                        str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174316/btn_ugc_event_notice_107@3x.png";
                        break;
                    default:
                        switch (i12) {
                            case 403:
                                str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174412/btn_ugc_event_notice_403@3x.png";
                                break;
                            case 404:
                                str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174454/btn_ugc_event_notice_404@3x.png";
                                break;
                            case 405:
                                str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174512/btn_ugc_event_notice_405@3x.png";
                                break;
                            default:
                                str2 = null;
                                break;
                        }
                        i10 = -1;
                        break;
                }
            } else {
                str = "https://lbsnavi.cdn.bcebos.com/base/online/20221205174524/btn_ugc_event_notice_501@3x.png";
            }
            str2 = str;
            i10 = -1;
        } else {
            str2 = null;
            i10 = -1;
        }
        if (!C6823s.m34780f0().m34878b(107)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGRouteRecommendModel", "getUGCEventNotificationView allowOperableNotificationShow return false!");
            }
            return null;
        }
        C6920u c6920uMo35843a = C6828x.m34987a().m35285f(107).m36311o(100).m36290e(10000).m36287c("查看详情").m36283b(C7080b.m37807g(C4662R.string.alert_cancel)).m36314p(true).m36308m(true).m36297h(C4662R.drawable.nsdk_route_result_to_navi_bg).m36292f(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_64dp)).m36276a(new c()).mo35843a(this.f33868w);
        if (i10 != -1) {
            c6920uMo35843a.m36288d(C7080b.m37806f(i10));
            c6920uMo35843a.m36316q(true);
        } else if (str2 != null) {
            c6920uMo35843a.m36318s(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_66dp));
            c6920uMo35843a.m36309n(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_66dp));
            c6920uMo35843a.m36293f(str2);
            c6920uMo35843a.m36316q(true);
        } else {
            c6920uMo35843a.m36316q(false);
        }
        if (TextUtils.isEmpty(this.f33858m)) {
            c6920uMo35843a.m36303k(2);
        }
        if (!TextUtils.isEmpty(this.f33857l)) {
            c6920uMo35843a.m36277a(this.f33857l);
        }
        if (!TextUtils.isEmpty(this.f33858m)) {
            c6920uMo35843a.m36282b((CharSequence) this.f33858m);
            c6920uMo35843a.m36315q(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp));
        }
        C7411b.m39083r().m39087a("3.s.6", String.valueOf(this.f33862q), "0", String.valueOf(this.f33863r));
        return c6920uMo35843a;
    }

    /* JADX INFO: renamed from: g */
    public int m36870g() {
        return this.f33856k;
    }

    /* JADX INFO: renamed from: h */
    public String m36871h() {
        return this.f33857l;
    }

    /* JADX INFO: renamed from: i */
    public String m36872i() {
        return this.f33853h;
    }

    /* JADX INFO: renamed from: j */
    public int m36873j() {
        return this.f33862q;
    }

    /* JADX INFO: renamed from: k */
    public int m36874k() {
        return this.f33850e;
    }

    /* JADX INFO: renamed from: l */
    public int m36875l() {
        return this.f33848c;
    }

    /* JADX INFO: renamed from: m */
    public int m36876m() {
        return this.f33861p;
    }

    /* JADX INFO: renamed from: n */
    public String m36877n() {
        return this.f33854i;
    }

    /* JADX INFO: renamed from: o */
    public void m36878o() {
        this.f33857l = "世界杯来了,韩乔生请求为您导航!";
        this.f33858m = "sub测试";
        this.f33863r = 5;
        this.f33861p = 0;
        this.f33854i = "为您找到一条通往人生巅峰的道路";
        this.f33860o = 0;
        this.f33859n = 0;
    }

    /* JADX INFO: renamed from: p */
    public boolean m36879p() {
        int i10 = this.f33863r;
        return i10 == 6 || i10 == 1 || i10 == 2 || i10 == 12;
    }

    /* JADX INFO: renamed from: q */
    public boolean m36880q() {
        return this.f33863r == 7;
    }

    /* JADX INFO: renamed from: r */
    public boolean m36881r() {
        return this.f33846a && m36846D();
    }

    /* JADX INFO: renamed from: s */
    public boolean m36882s() {
        return this.f33864s;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x003c, please report this as an issue */
    /* JADX INFO: renamed from: t */
    public boolean m36883t() {
        boolean zIsEmpty;
        EnumC7268i enumC7268i;
        boolean z10 = true;
        if (this.f33849d != 3) {
            int i10 = this.f33848c;
            if (i10 != 19) {
                if (i10 == 20) {
                    zIsEmpty = TextUtils.isEmpty(this.f33854i);
                } else if (TextUtils.isEmpty(this.f33857l) && TextUtils.isEmpty(this.f33858m)) {
                    z10 = false;
                }
            }
            if (!z10) {
                enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGRouteRecommendModel", "isParamsCorrect: fail mRouteInfoType:-->" + this.f33849d + "mContent: " + this.f33857l + ", mSubContent: " + this.f33858m + " mChangeRouteUITxt:" + this.f33865t);
                }
            }
            return z10;
        }
        zIsEmpty = TextUtils.isEmpty(this.f33865t);
        z10 = true ^ zIsEmpty;
        if (!z10) {
            enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRouteRecommendModel", "isParamsCorrect: fail mRouteInfoType:-->" + this.f33849d + "mContent: " + this.f33857l + ", mSubContent: " + this.f33858m + " mChangeRouteUITxt:" + this.f33865t);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: u */
    public boolean m36884u() {
        return this.f33863r == 4 && !m36885v();
    }

    /* JADX INFO: renamed from: v */
    public boolean m36885v() {
        return this.f33866u;
    }

    /* JADX INFO: renamed from: w */
    public boolean m36886w() {
        return m36885v() || m36879p();
    }

    /* JADX INFO: renamed from: x */
    public void m36887x() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteRecommendModel", "reset:  --> ");
        }
        this.f33853h = null;
        this.f33859n = 0;
        this.f33857l = null;
        this.f33858m = null;
        this.f33855j = null;
        this.f33854i = null;
        this.f33860o = 0;
        this.f33861p = -1;
        this.f33862q = -1;
        this.f33850e = -1;
        this.f33865t = null;
        this.f33864s = false;
    }

    /* JADX INFO: renamed from: y */
    public void m36888y() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteRecommendModel", "updateEngineNotificationData: mSubType --> " + this.f33848c + ",mRouteInfoType = " + this.f33849d);
        }
        if (this.f33849d == 0) {
            int i10 = this.f33848c;
            switch (i10) {
                case 0:
                case 1:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 13:
                case 14:
                case 15:
                case 16:
                case 19:
                case 20:
                case 21:
                    this.f33849d = 1;
                    break;
                case 2:
                case 10:
                case 11:
                case 12:
                case 17:
                case 18:
                default:
                    this.f33849d = i10;
                    break;
            }
        }
        Bundle bundle = new Bundle();
        if (BNRouteGuider.getInstance().getRouteInfoInUniform(this.f33849d, bundle)) {
            m36847a(bundle);
        } else {
            m36887x();
        }
    }

    /* JADX INFO: renamed from: d */
    public String m36863d() {
        return this.f33855j;
    }

    /* JADX INFO: renamed from: e */
    public int m36866e() {
        return this.f33849d;
    }

    /* JADX INFO: renamed from: d */
    public void m36865d(String str) {
        this.f33854i = str;
    }

    /* JADX INFO: renamed from: b */
    public void m36859b(String str) {
        this.f33853h = str;
    }

    /* JADX INFO: renamed from: b */
    public void m36858b(int i10) {
        this.f33859n = i10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.y$d */
    public class d extends C6920u.l {
        public d(C6954y c6954y) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C7411b.m39083r().m39087a("3.s.3.1", "4", null, null);
            C6954y.m36851z().f33846a = false;
            C6784b.m34169g0().m34244u().m37279p();
            BNRouteGuider.getInstance().refreshRoute(1);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().m39087a("3.s.3.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            C6954y.m36851z().f33846a = false;
            C6784b.m34169g0().m34244u().m37279p();
            BNRouteGuider.getInstance().refreshRoute(1);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C7411b.m39083r().m39087a("3.s.3.1", "3", null, null);
            C6954y.m36851z().f33846a = false;
            C6784b.m34169g0().m34244u().m37279p();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27642a(Bundle bundle) {
            mo27475a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m36862c(String str) {
        this.f33858m = str;
    }

    /* JADX INFO: renamed from: c */
    public void m36861c(int i10) {
        this.f33860o = i10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.y$b */
    public class b extends C6920u.l {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            if (C6954y.m36851z().f33846a) {
                C6784b.m34169g0().m34201a(2, false);
                C6741d.m33915k().m33926c(true);
            } else {
                C6741d.m33915k().m33926c(true);
                String strM37807g = C7080b.m37807g(C4662R.string.asr_rg_switch_route_cancel);
                if (C6954y.this.m36886w()) {
                    TTSPlayerControl.playXDTTSText(strM37807g, 1);
                } else {
                    TTSPlayerControl.playTTS(strM37807g, 1);
                }
            }
            C7411b.m39083r().m39087a("3.s.d", null, "1", null);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C6954y.m36851z().f33846a = false;
            C6784b.m34169g0().m34201a(4, false);
            if (C6954y.this.m36846D()) {
                EnumC4974d.INSTANCE.m22778a(false);
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            if (C6954y.this.f33863r == 6) {
                EnumC6746e.INSTANCE.m33960a(true);
            }
            C6954y.m36851z().f33846a = false;
            C6784b.m34169g0().m34201a(3, false);
            if (C6954y.this.m36846D()) {
                EnumC4974d.INSTANCE.m22778a(true);
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27642a(Bundle bundle) {
            C6784b.m34169g0().m34201a(2, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36853a(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public int m36852a() {
        int iM23227a;
        C5044f.g0 g0Var = C5044f.m23195c().f24115a;
        if (g0Var == null || (iM23227a = g0Var.m23227a()) <= 0) {
            return 30000;
        }
        return iM23227a * 1000;
    }

    /* JADX INFO: renamed from: a */
    public void m36855a(String str) {
        this.f33857l = str;
    }

    /* JADX INFO: renamed from: a */
    public void m36854a(int i10, int i11) {
        this.f33848c = i10;
        this.f33849d = i11;
    }

    /* JADX INFO: renamed from: a */
    public void m36856a(boolean z10) {
        this.f33866u = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m36869f(int i10) {
        this.f33861p = i10;
    }
}
