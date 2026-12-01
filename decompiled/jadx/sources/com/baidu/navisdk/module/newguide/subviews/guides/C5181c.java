package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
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
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5590f;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5181c extends AbstractC5180b {

    /* JADX INFO: renamed from: j */
    private View f25188j;

    /* JADX INFO: renamed from: k */
    private View f25189k;

    /* JADX INFO: renamed from: l */
    private ImageView f25190l;

    /* JADX INFO: renamed from: m */
    private TextView f25191m;

    /* JADX INFO: renamed from: n */
    private TextView f25192n;

    /* JADX INFO: renamed from: o */
    private TextView f25193o;

    /* JADX INFO: renamed from: p */
    private TextView f25194p;

    /* JADX INFO: renamed from: q */
    private TextView f25195q;

    /* JADX INFO: renamed from: r */
    private TextView f25196r;

    /* JADX INFO: renamed from: s */
    private View f25197s;

    /* JADX INFO: renamed from: t */
    private boolean f25198t;

    /* JADX INFO: renamed from: u */
    private d f25199u;

    /* JADX INFO: renamed from: v */
    private boolean f25200v;

    /* JADX INFO: renamed from: w */
    private C5978b f25201w;

    /* JADX INFO: renamed from: x */
    private InterfaceC1017b0<C5586b> f25202x;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.c$a */
    public class a implements InterfaceC1017b0<C5586b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeExitMainRo", "update RGDefaultModeExitMainRoadGuideView data:" + c5586b);
            }
            if (c5586b != null) {
                C5181c.this.m24423a(c5586b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.c$b */
    public class b implements View.OnClickListener {
        public b(C5181c c5181c) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeExitMainRo", "onClick: mTurnIcon");
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo20026r();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.c$c */
    public class c implements View.OnClickListener {
        public c(C5181c c5181c) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeExitMainRo", "onClick: ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.c$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void m24435a(boolean z10);
    }

    public C5181c(C5978b c5978b, Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25188j = null;
        this.f25189k = null;
        this.f25190l = null;
        this.f25191m = null;
        this.f25192n = null;
        this.f25193o = null;
        this.f25194p = null;
        this.f25195q = null;
        this.f25196r = null;
        this.f25197s = null;
        this.f25198t = false;
        this.f25200v = false;
        this.f25202x = new a();
        this.f25201w = c5978b;
        m24420Y();
        if (m37702P()) {
            m24419X();
        } else {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeExitMainRo", "RGDefaultModeExitMainRoadGuideView: not main thead");
            }
        }
        mo24429V();
    }

    /* JADX INFO: renamed from: X */
    private void m24419X() {
        C5590f c5590f;
        if (this.f25198t || this.f25200v) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeExitMainRo", "bindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (c5978bM34245v == null || (c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class)) == null || lifecycleOwnerM34231h == null) {
            return;
        }
        this.f25200v = true;
        c5590f.m27274d().observe(lifecycleOwnerM34231h, this.f25202x);
    }

    /* JADX INFO: renamed from: Y */
    private void m24420Y() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeExitMainRo", "initViews - orientation = " + this.f34379f);
        }
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeExitMainRo", "initViews null == mRootViewGroup");
                return;
            }
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.nsdk_layout_rg_exit_main_road_guide_view_stub);
        if (viewStub != null) {
            try {
                viewStub.inflate();
            } catch (Exception e10) {
                e10.printStackTrace();
                if (EnumC7268i.PRO_NAV.m38117c()) {
                    EnumC7268i.PRO_NAV.m38116c("RGDefaultModeExitMainRo", "initViews: " + e10.toString());
                }
            }
        }
        View viewFindViewById = this.f34375b.findViewById(C4662R.id.bn_rg_exit_guide_main_layout);
        this.f25188j = viewFindViewById;
        if (viewFindViewById == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("RGDefaultModeExitMainRo", "initViews: null == mSimpleGuideView");
                return;
            }
            return;
        }
        this.f25189k = viewFindViewById.findViewById(C4662R.id.bn_rg_exit_guide_layout);
        this.f25190l = (ImageView) this.f25188j.findViewById(C4662R.id.bnav_rg_sg_turn_icon);
        this.f25191m = (TextView) this.f25188j.findViewById(C4662R.id.bnav_rg_hw_after_meters_multi_tv);
        this.f25192n = (TextView) this.f25188j.findViewById(C4662R.id.bnav_rg_hw_after_label_info);
        this.f25193o = (TextView) this.f25188j.findViewById(C4662R.id.bnav_rg_hw_exit_code);
        this.f25194p = (TextView) this.f25188j.findViewById(C4662R.id.bnav_rg_hw_go_where_tv);
        this.f25195q = (TextView) this.f25188j.findViewById(C4662R.id.bn_rg_exit_main_next_road_name);
        this.f25196r = (TextView) this.f25188j.findViewById(C4662R.id.bn_rg_exit_main_next_road_name_head);
        this.f25197s = this.f25188j.findViewById(C4662R.id.bn_rg_exit_main_next_road_name_layout);
        ImageView imageView = this.f25190l;
        if (imageView != null) {
            imageView.setOnClickListener(new b(this));
        }
        this.f25188j.setOnClickListener(new c(this));
        m24421Z();
    }

    /* JADX INFO: renamed from: Z */
    private void m24421Z() {
        if (this.f25189k != null) {
            C5121a.m23683e().m23688a(this.f25189k, C4662R.drawable.bn_bg_rg_exit_main_road_guide_view);
        }
        View view = this.f25197s;
        if (view != null) {
            C7080b.m37787a(view, C4662R.drawable.bn_bg_rg_exit_main_road_follow_guide_view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24423a(C5586b c5586b) {
        if (c5586b.m27237j() == 4 && this.f25188j != null) {
            int iM27242n = c5586b.m27242n();
            if (iM27242n != 0 && this.f25190l != null) {
                try {
                    if (C7035b.m37503a()) {
                        Drawable drawable = JarUtils.getResources().getDrawable(iM27242n);
                        this.f25190l.setImageDrawable(drawable);
                        if (drawable == null) {
                            C7411b.m39083r().m39086a("11.0.3.1359", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        }
                    } else {
                        this.f25190l.setImageDrawable(C7035b.m37501a(iM27242n));
                    }
                } catch (OutOfMemoryError unused) {
                }
            } else if (iM27242n == 0) {
                C7411b.m39083r().m39086a("11.0.3.1359", "1", "0");
            } else {
                C7411b.m39083r().m39086a("11.0.3.1359", "1", "1");
            }
            TextView textView = this.f25191m;
            if (textView != null && this.f25192n != null) {
                textView.setText(c5586b.m27220c());
                this.f25192n.setText(c5586b.m27224d());
                boolean zEquals = "现在".equals(c5586b.m27220c());
                TextView textView2 = this.f25191m;
                if (zEquals) {
                    textView2.setTextSize(0, JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_36dp));
                    this.f25191m.setPadding(0, C4969c.m22765a(12.0f), 0, 10);
                } else {
                    textView2.setTextSize(0, JarUtils.getResources().getDimension(C4662R.dimen.nsdk_rg_guide_txt_size_num));
                    this.f25191m.setPadding(0, C4969c.m22765a(2.0f), 0, 0);
                }
            }
            if (this.f25193o != null) {
                boolean zIsEmpty = TextUtils.isEmpty(c5586b.m27229f());
                TextView textView3 = this.f25193o;
                if (zIsEmpty) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setVisibility(0);
                    this.f25193o.setText(c5586b.m27229f());
                }
            }
            TextView textView4 = this.f25194p;
            if (textView4 != null && !textView4.getText().equals(c5586b.m27227e())) {
                this.f25194p.setText(c5586b.m27227e());
            }
            boolean z10 = (mo24417a(c5586b.m27231g(), c5586b.m27245q()) || TextUtils.isEmpty(c5586b.m27241m())) ? false : true;
            if (C6851a.m35113X1().m35360w0()) {
                z10 = false;
            }
            if (!z10) {
                this.f25197s.setVisibility(8);
                d dVar = this.f25199u;
                if (dVar != null) {
                    dVar.m24435a(false);
                    return;
                }
                return;
            }
            this.f25196r.setText(c5586b.m27235i());
            this.f25195q.setText(c5586b.m27241m());
            this.f25197s.setVisibility(0);
            this.f25195q.setVisibility(0);
            this.f25196r.setVisibility(0);
            d dVar2 = this.f25199u;
            if (dVar2 != null) {
                dVar2.m24435a(true);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m24424a0() {
        if (this.f25198t) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeExitMainRo", "unBindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            this.f25200v = false;
            C5590f c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class);
            if (c5590f != null) {
                c5590f.m27274d().removeObserver(this.f25202x);
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: R */
    public View mo24425R() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeExitMainRo", "getCurrentPanelView() mSimpleGuideView:" + this.f25188j);
        }
        return this.f25188j;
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

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m24424a0();
        super.mo23860b();
        C7089k.m37846a(this.f25190l);
        ImageView imageView = this.f25190l;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f25198t) {
            return false;
        }
        super.mo23955g();
        m24419X();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeExitMainRo", "show() - mSimpleGuideView = " + this.f25188j);
        }
        View view = this.f25188j;
        if (view != null) {
            m37687a(view, 0);
            this.f25188j.requestLayout();
            C5978b c5978b = this.f25201w;
            if (c5978b == null || !c5978b.m29105a("RGDeviceStateComponent", 10003)) {
                C6828x.m34987a().m35332o1();
            }
        }
        mo24429V();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        GuidePanelMessage guidePanelMessage = new GuidePanelMessage();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        guidePanelMessage.setStringBuilder(spannableStringBuilder);
        try {
            guidePanelMessage.setIcon(this.f25190l.getDrawable().mutate().getConstantState().newDrawable());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        m37688a(this.f25191m, spannableStringBuilder);
        m37688a(this.f25192n, spannableStringBuilder);
        if (m37689a(this.f25193o)) {
            m37688a(this.f25193o, spannableStringBuilder);
        }
        spannableStringBuilder.append("\n");
        m37688a(this.f25194p, spannableStringBuilder);
        return guidePanelMessage;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: b */
    public void mo24432b(String str) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        m24421Z();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeExitMainRo", "hide() - mSimpleGuideView = " + this.f25188j);
        }
        m24424a0();
        View view = this.f25188j;
        if (view != null) {
            m37687a(view, 8);
        }
        d dVar = this.f25199u;
        if (dVar != null) {
            dVar.m24435a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24430a(d dVar) {
        this.f25199u = dVar;
    }
}
