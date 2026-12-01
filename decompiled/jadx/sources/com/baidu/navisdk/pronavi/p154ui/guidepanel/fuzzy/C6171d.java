package com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.fuzzy.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6171d extends AbstractC6169b {

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.fuzzy.d$a */
    public class a implements View.OnClickListener {
        public a(C6171d c6171d) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public C6171d(Context context, ViewGroup viewGroup) {
        this(context, viewGroup, null);
    }

    /* JADX INFO: renamed from: Z */
    private void m30145Z() {
        if (this.f28760i != null) {
            C5121a.m23683e().m23691b(this.f28760i);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6169b
    /* JADX INFO: renamed from: X */
    public String mo30140X() {
        return "RGMMFuzzyGuideViewNew";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        m30145Z();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6169b
    /* JADX INFO: renamed from: e */
    public void mo30142e(boolean z10) {
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.nsdk_layout_rg_mapmode_main_sub_fuzzy_guide_stub);
        if (viewStub != null) {
            viewStub.inflate();
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f34375b.findViewById(C4662R.id.nsdk_layout_rg_mapmode_main_sub_fuzzy_guide_panel);
        this.f28760i = viewGroup2;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setOnClickListener(new a(this));
        m30145Z();
        this.f28762k = (ImageView) this.f28760i.findViewById(C4662R.id.fuzzy_logo);
        this.f28761j = (TextView) this.f28760i.findViewById(C4662R.id.fuzzy_tv);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6169b, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMFuzzyGuideViewNew", "RGMMFuzzyGuideView show()");
        }
        C6828x.m34987a().m35167H1();
        return super.mo23955g();
    }

    public C6171d(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
    }
}
