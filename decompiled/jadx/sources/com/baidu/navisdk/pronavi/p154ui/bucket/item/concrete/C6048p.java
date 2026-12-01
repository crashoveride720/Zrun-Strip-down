package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.ugc.replenishdetails.C6554g;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.ugc.utils.C6614e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.p */
/* JADX INFO: loaded from: classes2.dex */
public class C6048p extends C6007c {

    /* JADX INFO: renamed from: n */
    private boolean f28397n;

    /* JADX INFO: renamed from: o */
    private boolean f28398o;

    /* JADX INFO: renamed from: p */
    private boolean f28399p;

    /* JADX INFO: renamed from: q */
    private int f28400q;

    /* JADX INFO: renamed from: r */
    private boolean f28401r;

    /* JADX INFO: renamed from: s */
    private RGImageTextBtn f28402s;

    /* JADX INFO: renamed from: t */
    private boolean f28403t;

    /* JADX INFO: renamed from: u */
    private final C4751a.a f28404u;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.p$a */
    public class a implements C4751a.a {
        public a() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d() && obj != null) {
                enumC7268i.m38122e("UgcModule_UgcReport", "onEvent: " + obj.toString());
            }
            if (obj instanceof C6554g) {
                C6554g c6554g = (C6554g) obj;
                if (c6554g.f30805b == 2) {
                    if (c6554g.f30804a || C6048p.this.f28400q == c6554g.f30808e) {
                        int i10 = C4662R.drawable.nsdk_rg_ic_ugc_report_innavi;
                        boolean z10 = c6554g.f30804a;
                        C6048p c6048p = C6048p.this;
                        String str = "上报";
                        if (z10) {
                            c6048p.f28400q = c6554g.f30808e;
                            int i11 = c6554g.f30806c;
                            if (i11 > 0) {
                                i10 = i11;
                            }
                            str = TextUtils.isEmpty(c6554g.f30807d) ? "上报" : c6554g.f30807d;
                            if (c6554g.f30808e == 1) {
                                C7411b.m39083r().m39087a("e.1.4", c6554g.f30805b + "", "6", null);
                            } else {
                                C7411b.m39083r().m39087a("e.1.2", c6554g.f30805b + "", "3", null);
                            }
                        } else {
                            c6048p.f28400q = 0;
                        }
                        C6048p.this.m29452a(!c6554g.f30804a, str, i10);
                    }
                }
            }
        }
    }

    public C6048p(C5978b c5978b, C6002c c6002c) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_rg_ic_ugc_report_innavi, "上报", (LifecycleOwner) null);
        this.f28397n = false;
        this.f28398o = false;
        this.f28399p = true;
        this.f28400q = 0;
        this.f28401r = false;
        this.f28402s = null;
        this.f28403t = false;
        a aVar = new a();
        this.f28404u = aVar;
        C4751a.m21395a().m21400a(aVar, C6554g.class, new Class[0]);
    }

    /* JADX INFO: renamed from: A */
    private void m29446A() {
        if (this.f28402s == null || this.f28397n || !this.f28399p) {
            return;
        }
        if (TextUtils.isEmpty(C6561c.m32726d(4102))) {
            this.f28397n = true;
        } else {
            if (this.f28398o) {
                return;
            }
            m29448C();
        }
    }

    /* JADX INFO: renamed from: B */
    private void m29447B() {
        InterfaceC5954b interfaceC5954bM37590c;
        if (this.f28275f == null || (interfaceC5954bM37590c = C7050b.m37590c()) == null) {
            return;
        }
        interfaceC5954bM37590c.mo28964b("UgcReport", this.f28275f);
    }

    /* JADX INFO: renamed from: C */
    private void m29448C() {
        C6614e.m33258a(4102, this.f28402s.icon, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m29452a(boolean z10, CharSequence charSequence, int i10) {
        this.f28399p = z10;
        m29290d(i10);
        m29289a(charSequence);
        RGImageTextBtn rGImageTextBtn = this.f28402s;
        if (rGImageTextBtn == null) {
            this.f28403t = true;
            return;
        }
        this.f28403t = false;
        rGImageTextBtn.setTextSize(m29457e(z10));
        int iM29456d = m29456d(z10);
        this.f28402s.m31173b(iM29456d, iM29456d, m29455c(z10));
        RGImageTextBtn rGImageTextBtn2 = this.f28402s;
        if (z10) {
            rGImageTextBtn2.setTextContent(charSequence);
            if (TextUtils.isEmpty(C6561c.m32726d(4102))) {
                this.f28402s.setIcon(i10);
            } else {
                m29448C();
            }
        } else {
            rGImageTextBtn2.setTextContent(charSequence);
            this.f28402s.setIcon(i10);
        }
        if (this.f28282i != C4662R.drawable.nsdk_rg_ic_ugc_report_innavi) {
            m29447B();
        }
    }

    /* JADX INFO: renamed from: d */
    private int m29456d(boolean z10) {
        if (C6828x.m34987a().m35163G0()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_img_width);
        }
        return z10 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_26dp) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_24dp);
    }

    /* JADX INFO: renamed from: e */
    private int m29457e(boolean z10) {
        if (C6828x.m34987a().m35163G0()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_text_size_new);
        }
        return z10 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_text_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
    }

    /* JADX INFO: renamed from: b */
    public void m29458b(boolean z10) {
        this.f28401r = z10;
        refreshVisible();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (!BNSettingManager.isUgcButtonEnable()) {
            return 8;
        }
        if (!EnumC4802b.FUNC_UGC_REPORT_BTN.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_UgcReport", "showUgcBtnLayout force hide , return!");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y() || C6929b0.m36405D().m36445n() || this.f28270a.m29115f0()) {
            return 8;
        }
        return (m29260b(RGFSMTable.FsmState.BrowseMap) || this.f28401r) ? 0 : 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        super.loadBucketItem(viewGroup, i10, context);
        this.f28402s = m29291x();
        if (this.f28403t) {
            m29452a(this.f28399p, this.f28283j, this.f28282i);
        }
        m29276w();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        C4751a.m21395a().m21399a(this.f28404u);
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 0) {
            m29446A();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: y */
    public String[] mo29292y() {
        return new String[]{"UgcReport", "RGCommonWidget"};
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.p$b */
    public class b implements InterfaceC7447e {
        public b() {
        }

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e
        /* JADX INFO: renamed from: a */
        public void mo29460a(String str, View view, Bitmap bitmap, int i10) {
            C7080b.m37786a(view);
            C6048p.this.f28397n = true;
            C6048p.this.f28398o = false;
        }

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e
        /* JADX INFO: renamed from: a */
        public void mo29459a(String str, View view) {
            C6048p.this.f28398o = true;
        }
    }

    /* JADX INFO: renamed from: c */
    private int m29455c(boolean z10) {
        if (C6828x.m34987a().m35163G0()) {
            return 0;
        }
        if (z10) {
            return ScreenUtil.getInstance().dip2px(-4);
        }
        return ScreenUtil.getInstance().dip2px(-2);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        if (C7086h.m37839a()) {
            return;
        }
        InterfaceC7030a interfaceC7030aM26210z = this.f28270a.m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37327a(2, false);
        }
        if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
            C6828x.m34987a().m35227a(0L);
        }
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_reprot_ugc"));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo29255a(boolean z10) {
        super.mo29255a(z10);
        m29447B();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public String mo29285a(String str) {
        if (this.f28282i == C4662R.drawable.nsdk_rg_ic_ugc_report_innavi && "RGImgTintColor".equals(str)) {
            return null;
        }
        return str;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29287a(InterfaceC5953a interfaceC5953a) {
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x == null || interfaceC5953a == null) {
            return;
        }
        interfaceC5953a.mo28983a(rGImageTextBtnM29291x.text);
        interfaceC5953a.mo28981a(rGImageTextBtnM29291x);
        interfaceC5953a.mo28982a(rGImageTextBtnM29291x.icon);
    }
}
