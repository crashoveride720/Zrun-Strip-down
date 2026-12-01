package com.baidu.navisdk.module.newguide.settings;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5141e extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    private TextView f24817i;

    /* JADX INFO: renamed from: j */
    private boolean f24818j;

    /* JADX INFO: renamed from: k */
    private Runnable f24819k;

    /* JADX INFO: renamed from: l */
    private RelativeLayout f24820l;

    /* JADX INFO: renamed from: m */
    private final HandlerC7426a f24821m;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.e$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5141e.this.m23952U();
            C5141e.this.f24819k = null;
        }
    }

    public C5141e(Context context, ViewGroup viewGroup) {
        super(context, viewGroup);
        this.f24818j = false;
        this.f24821m = new HandlerC7426a("RGSettingGuideManager");
    }

    /* JADX INFO: renamed from: R */
    private boolean m23949R() {
        if (!C4820j.m21710e() || this.f34375b == null) {
            return false;
        }
        if (this.f24818j) {
            return mo23778f();
        }
        int rGSettingBubbleShowTimes = BNCommSettingManager.getInstance().getRGSettingBubbleShowTimes();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingGuideManager", "show showTimes: " + rGSettingBubbleShowTimes);
        }
        if (rGSettingBubbleShowTimes >= 3 || 2 == this.f34379f) {
            return false;
        }
        if (C5232a.f25532j == 2) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingGuideManager", "show: return NE_Locate_Mode_RouteDemoGPS");
            }
            return false;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        C5480u c5480u = c5978bM34245v != null ? (C5480u) c5978bM34245v.m25968b(C5480u.class) : null;
        int iM26655c = c5480u != null ? c5480u.m26655c() : 0;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("show carSpeed: " + iM26655c);
        }
        return iM26655c <= 10;
    }

    /* JADX INFO: renamed from: S */
    private boolean m23950S() {
        Runnable runnable = this.f24819k;
        if (runnable != null) {
            this.f24821m.removeCallbacks(runnable);
            this.f24819k = null;
        }
        if (this.f24820l == null) {
            return false;
        }
        a aVar = new a();
        this.f24819k = aVar;
        this.f24821m.post(aVar);
        return true;
    }

    /* JADX INFO: renamed from: T */
    private void m23951T() {
        TextView textView = this.f24817i;
        if (textView != null) {
            ViewParent parent = textView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f24817i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m23952U() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingGuideManager", "showBubbleView: ");
        }
        if (this.f34374a == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGSettingGuideManager", "showBubbleView: mContext == null");
                return;
            }
            return;
        }
        String string = JarUtils.getResources().getString(C4662R.string.nsdk_rg_setting_bubble_tips);
        if (this.f24817i == null) {
            TextView textView = new TextView(this.f34374a);
            this.f24817i = textView;
            textView.setText(string);
            this.f24817i.setTextColor(-1);
            this.f24817i.setTextSize(13.0f);
            this.f24817i.setBackgroundResource(C4662R.drawable.nsdk_rr_bottom_bubble_bg);
            this.f24817i.setGravity(16);
        } else {
            m23951T();
        }
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_45dp);
        int dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_control_panel_bottom_margin);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, dimensionPixelSize);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        layoutParams.bottomMargin = dimensionPixelSize2;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingGuideManager", "showBubbleView bottomMargin: " + layoutParams.bottomMargin);
        }
        this.f24820l.addView(this.f24817i, layoutParams);
        this.f24820l.setVisibility(0);
        BNCommSettingManager.getInstance().putRGSettingBubbleShowTimes(BNCommSettingManager.getInstance().getRGSettingBubbleShowTimes() + 1);
        m37705d(5000);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: M */
    public void mo23839M() {
        super.mo23839M();
        mo23851a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        if (mo23778f()) {
            mo23851a();
        }
        Runnable runnable = this.f24819k;
        if (runnable != null) {
            this.f24821m.removeCallbacks(runnable);
            this.f24819k = null;
        }
        if (m23949R()) {
            m23950S();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingGuideManager", "show:" + this.f24818j);
        }
        if (!m23949R()) {
            return false;
        }
        boolean zM23950S = m23950S();
        this.f24818j = zM23950S;
        return zM23950S && super.mo23955g();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        Runnable runnable = this.f24819k;
        if (runnable != null) {
            this.f24821m.removeCallbacks(runnable);
            this.f24819k = null;
        }
        RelativeLayout relativeLayout = this.f24820l;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        mo30386K();
        m23951T();
    }
}
