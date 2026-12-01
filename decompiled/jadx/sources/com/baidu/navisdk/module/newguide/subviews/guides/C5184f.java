package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.module.asr.busi.C4969c;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6869e0;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5590f;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5184f extends AbstractC5179a {

    /* JADX INFO: renamed from: A */
    private InterfaceC1017b0<C5586b> f25227A;

    /* JADX INFO: renamed from: B */
    private C5978b f25228B;

    /* JADX INFO: renamed from: j */
    private View f25229j;

    /* JADX INFO: renamed from: k */
    private RelativeLayout f25230k;

    /* JADX INFO: renamed from: l */
    private RelativeLayout f25231l;

    /* JADX INFO: renamed from: m */
    private ImageView f25232m;

    /* JADX INFO: renamed from: n */
    private TextView f25233n;

    /* JADX INFO: renamed from: o */
    private TextView f25234o;

    /* JADX INFO: renamed from: p */
    private TextView f25235p;

    /* JADX INFO: renamed from: q */
    private TextView f25236q;

    /* JADX INFO: renamed from: r */
    private LinearLayout f25237r;

    /* JADX INFO: renamed from: s */
    private TextView f25238s;

    /* JADX INFO: renamed from: t */
    private TextView f25239t;

    /* JADX INFO: renamed from: u */
    private TextView f25240u;

    /* JADX INFO: renamed from: v */
    private ImageView f25241v;

    /* JADX INFO: renamed from: w */
    private Animation f25242w;

    /* JADX INFO: renamed from: x */
    private boolean f25243x;

    /* JADX INFO: renamed from: y */
    private C6869e0 f25244y;

    /* JADX INFO: renamed from: z */
    private boolean f25245z;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.f$a */
    public class a implements InterfaceC1017b0<C5586b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "update defaultModeGuide data:" + c5586b);
            }
            if (c5586b != null) {
                C5184f.this.m24471b(c5586b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.f$b */
    public class b implements View.OnClickListener {
        public b(C5184f c5184f) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "onClick: mTurnIcon");
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo20026r();
            }
        }
    }

    public C5184f(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25229j = null;
        this.f25230k = null;
        this.f25231l = null;
        this.f25232m = null;
        this.f25233n = null;
        this.f25234o = null;
        this.f25235p = null;
        this.f25236q = null;
        this.f25238s = null;
        this.f25239t = null;
        this.f25240u = null;
        this.f25241v = null;
        this.f25242w = null;
        this.f25243x = false;
        this.f25245z = false;
        this.f25227A = new a();
        this.f25228B = C6784b.m34169g0().m34245v();
        m24467Z();
        if (m37702P()) {
            m24464W();
        } else {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "RGMMDefaultModeGuideNewView: not main thead");
            }
        }
        mo24429V();
    }

    /* JADX INFO: renamed from: W */
    private void m24464W() {
        C5590f c5590f;
        if (this.f25245z) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "bindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (c5978bM34245v == null || (c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class)) == null || lifecycleOwnerM34231h == null) {
            return;
        }
        this.f25245z = true;
        c5590f.m27274d().observe(lifecycleOwnerM34231h, this.f25227A);
    }

    /* JADX INFO: renamed from: X */
    private void m24465X() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("default guide view exitVdrLowPrecisionGuideView: ");
            C6869e0 c6869e0 = this.f25244y;
            sb2.append(c6869e0 != null && c6869e0.m35624c());
            enumC7268i.m38122e("VdrModeGuide", sb2.toString());
        }
        C6869e0 c6869e1 = this.f25244y;
        if (c6869e1 == null || !c6869e1.m35624c()) {
            return;
        }
        RelativeLayout relativeLayout = this.f25230k;
        if (relativeLayout != null && relativeLayout.getVisibility() != 0) {
            m37687a((View) this.f25230k, 0);
        }
        this.f25244y.m35619a();
    }

    /* JADX INFO: renamed from: Y */
    private void m24466Y() {
        ImageView imageView = this.f25241v;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        this.f25241v.clearAnimation();
        m37687a(this.f25241v, 4);
    }

    /* JADX INFO: renamed from: Z */
    private void m24467Z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "initViews - orientation = " + this.f34379f);
        }
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "initViews null == mRootViewGroup");
                return;
            }
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.nsdk_layout_rg_mapmode_main_sub_simple_guide_stub);
        if (viewStub != null) {
            viewStub.inflate();
        }
        View viewFindViewById = this.f34375b.findViewById(C4662R.id.bnav_rg_new_simpleguide_open);
        this.f25229j = viewFindViewById;
        if (viewFindViewById == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGMMDefaultModeGuideNewView", "initViews null == mSimpleGuideView");
                return;
            }
            return;
        }
        this.f25230k = (RelativeLayout) viewFindViewById.findViewById(C4662R.id.nav_guide_info_layout);
        this.f25237r = (LinearLayout) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_info_text_layout);
        this.f25231l = (RelativeLayout) this.f25229j.findViewById(C4662R.id.bnav_rg_simpleguide_inner_progress);
        this.f25232m = (ImageView) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_turn_icon);
        this.f25233n = (TextView) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_after_meters_info);
        this.f25234o = (TextView) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_after_label_info);
        this.f25235p = (TextView) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_link_info);
        this.f25236q = (TextView) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_go_where_info);
        this.f25238s = (TextView) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_location_info);
        this.f25239t = (TextView) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_satellite_info);
        this.f25240u = (TextView) this.f25229j.findViewById(C4662R.id.bnav_rg_sg_satellite_info_other);
        this.f25241v = (ImageView) this.f25229j.findViewById(C4662R.id.progress_cycle);
        ImageView imageView = this.f25232m;
        if (imageView != null) {
            imageView.setOnClickListener(new b(this));
        }
        m24472b0();
    }

    /* JADX INFO: renamed from: a */
    private void m24469a(C5586b c5586b) {
        int iM27242n = c5586b.m27242n();
        if (iM27242n != 0 && this.f25232m != null) {
            try {
                m24476e(iM27242n);
                if (C7035b.m37503a()) {
                    Drawable drawable = JarUtils.getResources().getDrawable(iM27242n);
                    this.f25232m.setImageDrawable(drawable);
                    if (drawable == null) {
                        C7411b.m39083r().m39086a("11.0.3.1359", "0", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                    }
                } else {
                    this.f25232m.setImageDrawable(C7035b.m37501a(iM27242n));
                }
            } catch (OutOfMemoryError unused) {
            }
        } else if (iM27242n == 0) {
            C7411b.m39083r().m39086a("11.0.3.1359", "0", "0");
        } else {
            C7411b.m39083r().m39086a("11.0.3.1359", "0", "1");
        }
        TextView textView = this.f25233n;
        if (textView != null && this.f25234o != null) {
            textView.setText(c5586b.m27220c());
            this.f25234o.setText(c5586b.m27224d());
            boolean zEquals = "现在".equals(c5586b.m27220c());
            TextView textView2 = this.f25233n;
            if (zEquals) {
                textView2.setTextSize(0, JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_36dp));
                this.f25233n.setPadding(0, C4969c.m22765a(10.0f), 0, 10);
            } else {
                textView2.setTextSize(0, JarUtils.getResources().getDimension(C4662R.dimen.nsdk_rg_guide_txt_size_num));
                this.f25233n.setPadding(0, 0, 0, 0);
            }
        }
        TextView textView3 = this.f25235p;
        if (textView3 != null) {
            textView3.setText(c5586b.m27235i());
        }
        if (this.f25236q != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "mGoWhereInfoTV.setText --> " + c5586b.m27241m());
            }
            this.f25236q.setText(c5586b.m27241m());
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m24470a0() {
        RelativeLayout relativeLayout;
        if (this.f25244y == null) {
            this.f25244y = new C6869e0();
        }
        boolean zM35622a = this.f25244y.m35622a((ViewGroup) this.f25229j, C4662R.id.bnav_rg_vdr_low_precision_guide_layout);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "default guide view intoVdrLowPrecisionGuideView: " + zM35622a);
        }
        if (!zM35622a || (relativeLayout = this.f25230k) == null || relativeLayout.getVisibility() == 8) {
            return;
        }
        m37687a((View) this.f25230k, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m24471b(C5586b c5586b) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "updatePanelData: " + c5586b);
        }
        if (this.f25243x) {
            return;
        }
        if (this.f25229j == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "updatePanelData: mSimpleGuideView == null");
                return;
            }
            return;
        }
        int iM27237j = c5586b.m27237j();
        if (iM27237j == 5 || iM27237j == 4 || iM27237j == 1) {
            return;
        }
        if (iM27237j == 0) {
            m24466Y();
            m24465X();
            m24469a(c5586b);
            m24475d0();
        } else if (iM27237j == 3) {
            m24466Y();
            m24477e(c5586b.m27241m());
            m24480f0();
        } else if (iM27237j == 6) {
            mo24432b(c5586b.m27240l());
        } else if (iM27237j == 7) {
            m24466Y();
            m24474d(c5586b.m27240l());
            if (!C6929b0.m36405D().m36449r()) {
                C6848a.m35100d().m35102a(true);
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_NAVI_READY);
            }
        }
        mo24417a(c5586b.m27231g(), c5586b.m27245q());
    }

    /* JADX INFO: renamed from: b0 */
    private void m24472b0() {
        if (this.f25229j != null) {
            C5121a.m23683e().m23691b(this.f25229j);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m24473c(String str) {
        RelativeLayout relativeLayout;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "showCalcRouteLoading-> mSimpleGuideView= " + this.f25229j + SystemInfoUtil.COMMA + str);
        }
        m24481g(false);
        m24483h(false);
        TextView textView = this.f25239t;
        if (textView != null && this.f25240u != null) {
            m37687a(textView, 8);
            m37687a(this.f25240u, 8);
        }
        if (this.f25238s != null && (relativeLayout = this.f25231l) != null) {
            m37687a((View) relativeLayout, 0);
            m37687a(this.f25238s, 0);
            this.f25238s.setText(str);
            m24478e0();
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "showCalcRouteLoading-> mLocationInfoTV= " + this.f25238s + ", mProgressLayout=" + this.f25231l);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m24474d(String str) {
        RelativeLayout relativeLayout;
        m24483h(false);
        m24481g(false);
        TextView textView = this.f25239t;
        if (textView != null && this.f25240u != null) {
            m37687a(textView, 8);
            m37687a(this.f25240u, 8);
        }
        if (this.f25238s == null || (relativeLayout = this.f25231l) == null) {
            return;
        }
        m37687a((View) relativeLayout, 0);
        m37687a(this.f25238s, 0);
        this.f25238s.setText(str);
    }

    /* JADX INFO: renamed from: d0 */
    private void m24475d0() {
        m24479f(false);
        m24481g(true);
        m24483h(false);
    }

    /* JADX INFO: renamed from: e */
    private void m24476e(int i10) {
        if (this.f25230k != null) {
            Object tag = this.f25232m.getTag();
            int iIntValue = tag instanceof Integer ? ((Integer) tag).intValue() : 0;
            if (iIntValue != i10) {
                TranslateAnimation translateAnimation = new TranslateAnimation(ScreenUtil.getInstance().dip2px(90), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                translateAnimation.setDuration(600L);
                this.f25230k.startAnimation(translateAnimation);
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "updateTurnIconWithAnim lastResId: " + iIntValue + ", resId:" + i10);
                }
            }
            this.f25232m.setTag(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m24478e0() {
        if (this.f25243x) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("guide_info", "showSatelliteProgressView -- ");
        }
        ImageView imageView = this.f25241v;
        if (imageView != null) {
            m37687a(imageView, 0);
            if (this.f25241v.getAnimation() == null || !this.f25241v.getAnimation().hasStarted() || this.f25241v.getAnimation().hasEnded()) {
                if (this.f25242w == null) {
                    this.f25242w = C7080b.m37798b(this.f34374a, C4662R.anim.nsdk_anim_satellite_progress_wait);
                }
                this.f25242w.setInterpolator(new LinearInterpolator());
                if (this.f25242w != null) {
                    this.f25241v.clearAnimation();
                    this.f25241v.startAnimation(this.f25242w);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m24479f(boolean z10) {
        if (this.f25243x) {
            z10 = false;
        }
        int i10 = z10 ? 0 : 8;
        TextView textView = this.f25238s;
        if (textView != null && textView.getVisibility() != i10) {
            m37687a(this.f25238s, i10);
        }
        TextView textView2 = this.f25239t;
        if (textView2 == null || this.f25240u == null || textView2.getVisibility() == i10) {
            return;
        }
        m37687a(this.f25239t, i10);
        m37687a(this.f25240u, i10);
    }

    /* JADX INFO: renamed from: f0 */
    private void m24480f0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("VdrModeGuide", "default guide view showVdrLowPrecisionInfoView");
        }
        m24479f(false);
        m24481g(false);
        m24483h(true);
    }

    /* JADX INFO: renamed from: g */
    private void m24481g(boolean z10) {
        if (this.f25243x) {
            z10 = false;
        }
        int i10 = z10 ? 0 : 8;
        TextView textView = this.f25233n;
        if (textView != null && textView.getVisibility() != i10) {
            m37687a(this.f25233n, i10);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "justSetNormalSGInfoVisible mAfterMetersInfoTV - " + z10);
            }
        }
        TextView textView2 = this.f25234o;
        if (textView2 != null && textView2.getVisibility() != i10) {
            m37687a(this.f25234o, i10);
        }
        TextView textView3 = this.f25235p;
        if (textView3 != null && textView3.getVisibility() != i10) {
            m37687a(this.f25235p, i10);
        }
        TextView textView4 = this.f25236q;
        if (textView4 != null && textView4.getVisibility() != i10) {
            m37687a(this.f25236q, i10);
        }
        ImageView imageView = this.f25232m;
        if (imageView == null || imageView.getVisibility() == i10) {
            return;
        }
        m37687a(this.f25232m, i10);
    }

    /* JADX INFO: renamed from: g0 */
    private void m24482g0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "unBindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            this.f25245z = false;
            C5590f c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class);
            if (c5590f != null) {
                c5590f.m27274d().removeObserver(this.f25227A);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m24483h(boolean z10) {
        RelativeLayout relativeLayout;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "default guide view setVdrLowPrecisionGuideVisibility: " + z10);
        }
        C6869e0 c6869e0 = this.f25244y;
        if (c6869e0 != null) {
            c6869e0.m35621a(z10);
        }
        if (z10 || (relativeLayout = this.f25230k) == null || relativeLayout.getVisibility() == 0) {
            return;
        }
        m37687a((View) this.f25230k, 0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: R */
    public View mo24425R() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "getCurrentPanelView() mSimpleGuideView:" + this.f25229j);
        }
        return this.f25229j;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: S */
    public int mo24426S() {
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_default_top_guide_panel_total_min_height);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: T */
    public void mo24427T() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: U */
    public void mo24428U() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: V */
    public void mo24429V() {
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        Drawable drawableNewDrawable;
        GuidePanelMessage guidePanelMessage = new GuidePanelMessage();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        if (this.f34368i.containsKey(this.f25231l) && ((Integer) this.f34368i.get(this.f25231l)).intValue() == 0 && (m37689a(this.f25238s) || m37689a(this.f25239t))) {
            guidePanelMessage.setIcon(m37704c(C4662R.drawable.bnav_common_progress_cycle));
            if (m37689a(this.f25238s)) {
                m37688a(this.f25238s, spannableStringBuilder);
            }
            if (m37689a(this.f25239t)) {
                m37688a(this.f25239t, spannableStringBuilder);
            }
            if (m37689a(this.f25240u)) {
                spannableStringBuilder.append("\n");
                m37688a(this.f25240u, spannableStringBuilder);
            }
        } else {
            C6869e0 c6869e0 = this.f25244y;
            if (c6869e0 == null || !c6869e0.m35624c()) {
                try {
                    drawableNewDrawable = this.f25232m.getDrawable().mutate().getConstantState().newDrawable();
                } catch (Exception e10) {
                    e10.printStackTrace();
                    drawableNewDrawable = null;
                }
                guidePanelMessage.setIcon(drawableNewDrawable);
                if (m37689a(this.f25233n)) {
                    m37688a(this.f25233n, spannableStringBuilder);
                }
                if (m37689a(this.f25234o)) {
                    m37688a(this.f25234o, spannableStringBuilder);
                }
                if (m37689a(this.f25235p)) {
                    m37688a(this.f25235p, spannableStringBuilder);
                }
                if (m37689a(this.f25236q)) {
                    spannableStringBuilder.append("\n");
                    m37688a(this.f25236q, spannableStringBuilder);
                }
            } else {
                guidePanelMessage.setIcon(m37704c(C4662R.drawable.nsdk_drawable_rg_ic_turn_along));
                m37688a((TextView) this.f25244y.m35623b().findViewById(C4662R.id.bnav_rg_vdr_guide_go_tv), spannableStringBuilder);
                m37688a((TextView) this.f25244y.m35623b().findViewById(C4662R.id.bnav_rg_vdr_go_where_multi_tv), spannableStringBuilder);
                spannableStringBuilder.append("\n");
                m37688a((TextView) this.f25244y.m35623b().findViewById(C4662R.id.bnav_rg_vdr_direction), spannableStringBuilder);
            }
        }
        guidePanelMessage.setStringBuilder(spannableStringBuilder);
        return guidePanelMessage;
    }

    /* JADX INFO: renamed from: e */
    public void m24484e(boolean z10) {
        Log.e("gblog", "隐藏诱导");
        this.f25243x = z10;
        C6929b0.m36405D().m36434f(!z10);
        C6828x.m34987a().m35311k(!z10 ? 0 : 8);
        if (z10) {
            m24479f(false);
            mo23851a();
        } else {
            mo23955g();
            m24479f(true);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m24477e(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("VdrModeGuide", "default guide view updateVdrGuideView: ");
        }
        if (this.f25244y == null) {
            m24470a0();
        }
        RelativeLayout relativeLayout = this.f25230k;
        if (relativeLayout != null && relativeLayout.getVisibility() != 8) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("VdrModeGuide", "default guide view mGuideInfoLayout set gone");
            }
            m37687a((View) this.f25230k, 8);
        }
        C6869e0 c6869e0 = this.f25244y;
        if (c6869e0 == null || str == null) {
            return;
        }
        c6869e0.m35620a(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f25243x) {
            return false;
        }
        m24464W();
        super.mo23955g();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "show() - mSimpleGuideView = " + this.f25229j);
        }
        View view = this.f25229j;
        if (view != null) {
            m37687a(view, 0);
            this.f25229j.requestLayout();
            C5978b c5978b = this.f25228B;
            if (c5978b == null || !c5978b.m29105a("RGDeviceStateComponent", 10003)) {
                C6828x.m34987a().m35332o1();
            }
        }
        mo24429V();
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m24482g0();
        super.mo23860b();
        C7089k.m37846a(this.f25232m);
        ImageView imageView = this.f25232m;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: b */
    public void mo24432b(String str) {
        if (this.f25243x) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "showYawingProgressView:" + str);
        }
        m24473c(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        m24472b0();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeGuideNewView", "hide() - mSimpleGuideView = " + this.f25229j);
        }
        m24482g0();
        View view = this.f25229j;
        if (view != null) {
            m37687a(view, 8);
        }
    }
}
