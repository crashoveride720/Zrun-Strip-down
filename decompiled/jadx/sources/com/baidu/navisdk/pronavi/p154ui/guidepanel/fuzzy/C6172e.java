package com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.C6165d;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.C6166e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.fuzzy.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6172e extends AbstractC6169b {

    /* JADX INFO: renamed from: p */
    private C6166e f28768p;

    /* JADX INFO: renamed from: q */
    private View f28769q;

    /* JADX INFO: renamed from: r */
    private ImageView f28770r;

    /* JADX INFO: renamed from: s */
    private C6165d f28771s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.fuzzy.e$a */
    public class a implements View.OnClickListener {
        public a(C6172e c6172e) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleFuzzyGuideView", "onClick: ");
            }
        }
    }

    public C6172e(Context context, ViewGroup viewGroup) {
        super(context, viewGroup);
        C6784b.m34169g0().m34245v();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: S */
    public void mo30123S() {
        C6166e c6166e = this.f28768p;
        if (c6166e != null) {
            c6166e.m30105d();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: T */
    public void mo30124T() {
        if (this.f28760i == null || !m37700N()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f28760i.getLayoutParams();
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_panel_margin_top);
        if (marginLayoutParams == null || marginLayoutParams.topMargin == dimensionPixelOffset) {
            return;
        }
        marginLayoutParams.topMargin = dimensionPixelOffset;
        this.f28760i.requestLayout();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: U */
    public void mo30125U() {
        C6166e c6166e = this.f28768p;
        if (c6166e != null) {
            c6166e.m30109h();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: W */
    public void mo30127W() {
        mo30141Y();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6169b
    /* JADX INFO: renamed from: X */
    public String mo30140X() {
        return "RGSimpleFuzzyGuideView";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6169b
    /* JADX INFO: renamed from: Y */
    public void mo30141Y() {
        m30129d(C6828x.m34987a().m35187O0());
        super.mo30141Y();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        boolean zMo23858a = super.mo23858a(bundle);
        C6166e c6166e = this.f28768p;
        if (c6166e != null) {
            c6166e.m30108g();
        }
        return zMo23858a;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6169b, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        C6166e c6166e = this.f28768p;
        if (c6166e != null) {
            c6166e.m30101a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: d */
    public void mo24555d(Bundle bundle) {
        super.mo24555d(bundle);
        C6166e c6166e = this.f28768p;
        if (c6166e != null) {
            c6166e.m30104c();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6169b
    /* JADX INFO: renamed from: e */
    public void mo30142e(boolean z10) {
        ViewStub viewStub = (ViewStub) this.f34375b.findViewById(C4662R.id.bnav_rg_simple_mode_fuzzy_guide_stub);
        if (viewStub != null) {
            try {
                viewStub.inflate();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        ViewGroup viewGroup = (ViewGroup) this.f34375b.findViewById(C4662R.id.bnav_rg_simple_model_fuzzy_guide_panel);
        this.f28760i = viewGroup;
        this.f28762k = (ImageView) viewGroup.findViewById(C4662R.id.fuzzy_logo);
        this.f28760i.setOnClickListener(new a(this));
        this.f28769q = this.f28760i.findViewById(C4662R.id.bnav_rg_next_turn_layout);
        this.f28770r = (ImageView) this.f28760i.findViewById(C4662R.id.bnav_rg_sg_next_turn_icon);
        C6166e c6166e = this.f28768p;
        if (c6166e == null) {
            this.f28768p = new C6166e(this.f34374a, this.f28760i, null);
        } else if (z10) {
            c6166e.m30102a(this.f28760i, this.f34379f);
        }
        C6165d c6165d = this.f28771s;
        if (c6165d == null) {
            this.f28771s = new C6165d("FuzzySimpleGuide", this.f28760i);
        } else {
            c6165d.m30079a(this.f28760i);
        }
        this.f28771s.m30078a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: f */
    public void mo30131f(int i10) {
        m30147h(i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: g */
    public void mo30132g(int i10) {
        if (i10 == 0) {
            m30147h(0);
            C6828x.m34987a().m35186O();
        } else {
            m30147h(8);
            C6828x.m34987a().m35332o1();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m30147h(int i10) {
        if (this.f28769q != null) {
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("随后-setNextTurnVisible - visible=");
                sb2.append(i10 == 0);
                LogUtil.m37974e("RGSimpleFuzzyGuideView", sb2.toString());
            }
            this.f28769q.setVisibility(i10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: b */
    public void mo30128b(Drawable drawable) {
        m30146a(drawable);
    }

    /* JADX INFO: renamed from: a */
    public void m30146a(Drawable drawable) {
        ImageView imageView;
        if (drawable == null || (imageView = this.f28770r) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: e */
    public void mo30130e(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup = this.f28760i;
        if (viewGroup == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()) == null || marginLayoutParams.topMargin == i10) {
            return;
        }
        marginLayoutParams.topMargin = i10;
        this.f28760i.setLayoutParams(marginLayoutParams);
    }
}
