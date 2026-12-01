package com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6940k;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5590f;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.fuzzy.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6169b extends AbstractC6168a {

    /* JADX INFO: renamed from: i */
    protected ViewGroup f28760i;

    /* JADX INFO: renamed from: j */
    protected TextView f28761j;

    /* JADX INFO: renamed from: k */
    protected ImageView f28762k;

    /* JADX INFO: renamed from: l */
    public String f28763l;

    /* JADX INFO: renamed from: m */
    private boolean f28764m;

    /* JADX INFO: renamed from: n */
    private InterfaceC1017b0<C5586b> f28765n;

    /* JADX INFO: renamed from: o */
    private C5978b f28766o;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.fuzzy.b$a */
    public class a implements InterfaceC1017b0<C5586b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractC6169b.this.mo30140X(), "update RGFuzzyGuideBaseViewV2 data:" + c5586b);
            }
            if (c5586b != null) {
                AbstractC6169b.this.m30134a(c5586b);
            }
        }
    }

    public AbstractC6169b(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f28764m = false;
        this.f28765n = new a();
        this.f28766o = C6784b.m34169g0().m34245v();
        mo30142e(false);
        if (m37702P()) {
            m30133Z();
        } else {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo30140X(), "RGFuzzyGuideBaseViewV2: not main thead");
            }
        }
        mo30141Y();
    }

    /* JADX INFO: renamed from: Z */
    private void m30133Z() {
        C5590f c5590f;
        if (this.f28764m) {
            return;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (c5978bM34245v == null || (c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class)) == null || lifecycleOwnerM34231h == null) {
            return;
        }
        this.f28764m = true;
        c5590f.m27274d().observe(lifecycleOwnerM34231h, this.f28765n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m30134a(C5586b c5586b) {
        if (this.f28760i == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(mo30140X(), "updatePanelData: mFuzzyPanel == null");
                return;
            }
            return;
        }
        int iM27237j = c5586b.m27237j();
        if (iM27237j == 1) {
            m30137b(c5586b.m27241m());
            m30139f(false);
        } else {
            if (iM27237j != 2) {
                return;
            }
            m30137b(c5586b.m27241m());
            m30139f(true);
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m30136a0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo30140X(), "resetNextTurnVisible!");
        }
        C6929b0.m36405D().m36434f(false);
        C6828x.m34987a().m35310k();
    }

    /* JADX INFO: renamed from: b */
    private void m30137b(String str) {
        if (C7283p0.m38228d(str)) {
            str = this.f28763l;
        }
        if (this.f28761j == null || C7283p0.m38228d(str)) {
            return;
        }
        this.f28763l = str;
        this.f28761j.setText(str);
    }

    /* JADX INFO: renamed from: b0 */
    private void m30138b0() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            this.f28764m = false;
            C5590f c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class);
            if (c5590f != null) {
                c5590f.m27274d().removeObserver(this.f28765n);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m30139f(boolean z10) {
        Drawable drawableM35101a = z10 ? C6848a.m35100d().m35101a() : C6929b0.m36405D().m36430e();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo30140X(), "disposeNextTurnVisible -> nextTurnDrawable = " + drawableM35101a);
        }
        if (drawableM35101a == null) {
            m30136a0();
            return;
        }
        C6828x.m34987a().m35231a(drawableM35101a, (C6940k) null);
        C6929b0.m36405D().m36434f(true);
        C6828x.m34987a().m35311k(0);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: R */
    public GuidePanelMessage mo30122R() {
        return new GuidePanelMessage(m37704c(C4662R.drawable.bnav_drawable_set_off), new SpannableStringBuilder(TextUtils.isEmpty(this.f28761j.getText()) ? JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_fuzzy_panel_text, this.f28763l) : (String) this.f28761j.getText()));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.AbstractC6168a
    /* JADX INFO: renamed from: V */
    public void mo30126V() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo30140X(), "switchToSimpleGuidePanel ->");
        }
        m30136a0();
    }

    /* JADX INFO: renamed from: X */
    public abstract String mo30140X();

    /* JADX INFO: renamed from: Y */
    public void mo30141Y() {
        mo24431b((Bundle) null);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo30142e(boolean z10);

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo30140X(), "RGMMFuzzyGuideView show()");
        }
        super.mo23955g();
        m30133Z();
        ViewGroup viewGroup = this.f28760i;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        C5978b c5978b = this.f28766o;
        if (c5978b != null && c5978b.m29105a("RGDeviceStateComponent", 10003)) {
            return true;
        }
        C6828x.m34987a().m35332o1();
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m30138b0();
        super.mo23860b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        mo30142e(true);
        if (mo23778f()) {
            mo30141Y();
        }
    }

    public AbstractC6169b(Context context, ViewGroup viewGroup) {
        this(context, viewGroup, null);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo30140X(), "RGMMFuzzyGuideView hide()");
        }
        m30138b0();
        super.mo23851a();
        ViewGroup viewGroup = this.f28760i;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.f28763l = "";
    }
}
