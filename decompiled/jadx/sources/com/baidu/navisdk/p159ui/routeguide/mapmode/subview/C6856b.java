package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.cloudconfig.config.C5035a;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.p159ui.alphaanim.BNTextViewFadeInOut;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNVisibleListenTextView;
import com.baidu.navisdk.pronavi.data.C5452h;
import com.baidu.navisdk.pronavi.data.p138vm.C5498d;
import com.baidu.navisdk.pronavi.data.p138vm.roadname.C5581b;
import com.baidu.navisdk.pronavi.logic.roadname.C5791a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6380c;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6856b extends AbstractC7059d {

    /* JADX INFO: renamed from: A */
    private View f32651A;

    /* JADX INFO: renamed from: B */
    private TextView f32652B;

    /* JADX INFO: renamed from: C */
    private boolean f32653C;

    /* JADX INFO: renamed from: D */
    private C5978b f32654D;

    /* JADX INFO: renamed from: E */
    private BNTextViewFadeInOut f32655E;

    /* JADX INFO: renamed from: F */
    private C6851a.n f32656F;

    /* JADX INFO: renamed from: G */
    private boolean f32657G;

    /* JADX INFO: renamed from: i */
    private ViewGroup f32658i;

    /* JADX INFO: renamed from: j */
    private RelativeLayout f32659j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f32660k;

    /* JADX INFO: renamed from: l */
    private TextView f32661l;

    /* JADX INFO: renamed from: m */
    private View f32662m;

    /* JADX INFO: renamed from: n */
    private BNVisibleListenTextView f32663n;

    /* JADX INFO: renamed from: o */
    private TextView f32664o;

    /* JADX INFO: renamed from: p */
    private TextView f32665p;

    /* JADX INFO: renamed from: q */
    private ImageView f32666q;

    /* JADX INFO: renamed from: r */
    private boolean f32667r;

    /* JADX INFO: renamed from: s */
    private int f32668s;

    /* JADX INFO: renamed from: t */
    private int f32669t;

    /* JADX INFO: renamed from: u */
    private AnimationDrawable f32670u;

    /* JADX INFO: renamed from: v */
    private ValueAnimator f32671v;

    /* JADX INFO: renamed from: w */
    private ValueAnimator f32672w;

    /* JADX INFO: renamed from: x */
    private AnimatorSet f32673x;

    /* JADX INFO: renamed from: y */
    private ViewGroup f32674y;

    /* JADX INFO: renamed from: z */
    private View f32675z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b$a */
    public class a implements C6851a.n {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a.n
        /* JADX INFO: renamed from: a */
        public void mo24411a() {
            C6856b.this.m35478S();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (C6856b.this.f32674y == null || C6856b.this.f32675z == null) {
                return;
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (!C6856b.this.f32667r) {
                fFloatValue = 2.0f - fFloatValue;
            }
            C6856b c6856b = C6856b.this;
            if (fFloatValue < 1.0f) {
                c6856b.f32674y.setVisibility(0);
                C6856b.this.f32674y.setRotationX(fFloatValue * 180.0f);
                C6856b.this.f32674y.setAlpha(C6856b.this.m35446a(1.0f - fFloatValue));
            } else {
                c6856b.f32674y.setVisibility(8);
            }
            C6856b c6856b2 = C6856b.this;
            if (fFloatValue < 1.0f) {
                c6856b2.f32675z.setVisibility(8);
                return;
            }
            float f10 = fFloatValue - 1.0f;
            c6856b2.f32675z.setVisibility(0);
            C6856b.this.f32675z.setRotationX((f10 * 180.0f) - 180.0f);
            C6856b.this.f32675z.setAlpha(C6856b.this.m35446a(f10));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b$c */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (C6856b.this.f32674y == null || C6856b.this.f32675z == null) {
                return;
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            boolean z10 = C6856b.this.f32667r;
            C6856b c6856b = C6856b.this;
            View view = z10 ? c6856b.f32675z : c6856b.f32674y;
            double d10 = fFloatValue;
            float fSin = (float) (((double) (((float) (((((double) (-40)) / 12.566370614359172d) * d10) + ((double) 40))) * (C6856b.this.f32667r ? 1 : -1))) * Math.sin(d10));
            view.setVisibility(0);
            view.setRotationX(fSin);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b$d */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C6856b c6856b = C6856b.this;
            c6856b.m35455a(c6856b.f32667r, C6856b.this.f32668s);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (C6856b.this.f32667r) {
                return;
            }
            C6856b c6856b = C6856b.this;
            c6856b.m35454a(c6856b.m35441V(), C6856b.this.m35443X());
            C6856b.this.m35468e0();
            C6856b.this.f32670u = null;
        }
    }

    public C6856b(C5978b c5978b, Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f32667r = false;
        this.f32668s = -1;
        this.f32669t = 0;
        this.f32653C = false;
        this.f32655E = null;
        this.f32657G = false;
        this.f32654D = c5978b;
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            this.f32653C = interfaceC4704lM21161k.mo19955J();
        }
        m35482d(this.f32653C);
    }

    /* JADX INFO: renamed from: U */
    private void m35440U() {
        AnimatorSet animatorSet = this.f32673x;
        if (animatorSet != null && (animatorSet.isRunning() || this.f32673x.isStarted())) {
            this.f32673x.cancel();
        }
        AnimationDrawable animationDrawable = this.f32670u;
        if (animationDrawable != null) {
            animationDrawable.stop();
            this.f32670u = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public String m35441V() {
        C5498d c5498d;
        C5978b c5978b = this.f32654D;
        String strM26779d = (c5978b == null || (c5498d = (C5498d) c5978b.mo25969c(C5498d.class)) == null) ? null : c5498d.m26779d();
        return (strM26779d == null || strM26779d.isEmpty()) ? C7080b.m37807g(C4662R.string.nsdk_string_rg_sg_cur_road_word) : strM26779d;
    }

    /* JADX INFO: renamed from: W */
    private int m35442W() {
        C4723c c4723cM37699L = m37699L();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameView", "getPortraitMarginBottom: " + c4723cM37699L);
        }
        int i10 = c4723cM37699L.f22389c;
        if (i10 == 2) {
            return c4723cM37699L.f22390d + C6851a.m35113X1().m35320m();
        }
        if (i10 == 3 && c4723cM37699L.m21273g(true)) {
            return C6851a.m35113X1().m35320m();
        }
        C5978b c5978b = this.f32654D;
        return C5121a.m23683e().m23684a() + ((c5978b == null || !c5978b.m26186K()) ? 0 : C7050b.m37588c(this.f32654D)) + C6851a.m35113X1().m35320m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public int m35443X() {
        return this.f32657G ? 5 : 9;
    }

    /* JADX INFO: renamed from: Y */
    private void m35444Y() {
        this.f32657G = false;
        BNTextViewFadeInOut bNTextViewFadeInOut = this.f32655E;
        if (bNTextViewFadeInOut != null) {
            bNTextViewFadeInOut.m33380a();
            this.f32655E = null;
        }
        BNVisibleListenTextView bNVisibleListenTextView = this.f32663n;
        if (bNVisibleListenTextView != null && bNVisibleListenTextView.getVisibility() != 8) {
            this.f32663n.setVisibility(8);
        }
        View view = this.f32662m;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.f32662m.setVisibility(8);
    }

    /* JADX INFO: renamed from: Z */
    private void m35445Z() {
        if (this.f32671v == null || this.f32672w == null || this.f32673x == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 2.0f);
            this.f32671v = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1000L);
            this.f32671v.setInterpolator(new AccelerateInterpolator());
            this.f32671v.reverse();
            this.f32671v.addUpdateListener(new b());
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 12.566371f);
            this.f32672w = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(500L);
            this.f32672w.addUpdateListener(new c());
            AnimatorSet animatorSet = new AnimatorSet();
            this.f32673x = animatorSet;
            animatorSet.addListener(new d());
            this.f32673x.play(this.f32671v).before(this.f32672w);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35454a(String str, int i10) {
        if (this.f32653C) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGCurRoadNameView", "updateRoadName --> " + str + ", isVdrLocation:" + this.f32667r + ", " + i10);
        }
        if (BNSettingManager.isRoadNameEnable() && str != null) {
            if (str.length() > i10) {
                str = str.substring(0, i10 - 1).concat("...");
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCurRoadNameView", "updateRoadName 2: ".concat(str));
            }
            if (this.f32661l == null || this.f32674y == null) {
                return;
            }
            boolean zM35461b = m35461b(str);
            ViewGroup viewGroup = this.f32674y;
            if (zM35461b) {
                viewGroup.setVisibility(8);
                this.f32661l.setText("");
            } else {
                viewGroup.setVisibility(0);
                this.f32661l.setText(str);
                m35483e(C5254j.m24998g().f25687j);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m35457a0() {
        if (RouteGuideFSM.getInstance().isBrowseState()) {
            LogUtil.m37974e("RGCurRoadNameView", "isShouldShowRoadNameView --> 沿途搜索态、操作态不显示当前路名！");
            return false;
        }
        if (C6929b0.m36405D().m36456y()) {
            LogUtil.m37974e("RGCurRoadNameView", "isShouldShowRoadNameView --> 偏航时不显示当前路名！");
            return false;
        }
        String topState = RouteGuideFSM.getInstance().getTopState();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameView", "isShouldShowCurrentView: " + topState);
        }
        if (!RGFSMTable.FsmState.HUD.equals(topState) && !RGFSMTable.FsmState.HUDMirror.equals(topState)) {
            return true;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameView", "isShouldShowCurrentView: HUD");
        }
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    private void m35462b0() {
        if (m37700N()) {
            this.f32674y.setPadding(C7080b.m37804d(C4662R.dimen.navi_dimens_5dp), 0, 0, 0);
        } else if (!m37701O()) {
            this.f32674y.setPadding(C7080b.m37804d(C4662R.dimen.navi_dimens_15dp), 0, 0, 0);
        }
        this.f32674y.requestLayout();
    }

    /* JADX INFO: renamed from: d0 */
    private void m35465d0() {
        ViewGroup viewGroup;
        if (!this.f32667r || this.f32670u == null || (viewGroup = this.f32658i) == null || viewGroup.getVisibility() != 0) {
            return;
        }
        this.f32670u.start();
    }

    /* JADX INFO: renamed from: e */
    private void m35467e(boolean z10) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("doAnim,road2vdr:");
            sb2.append(z10);
            sb2.append(",isVdrLocation:");
            sb2.append(this.f32667r);
            sb2.append(",mAnimatorSet valid:");
            sb2.append(this.f32673x != null);
            LogUtil.m37974e("RGCurRoadNameView", sb2.toString());
        }
        m35445Z();
        AnimatorSet animatorSet = this.f32673x;
        if (animatorSet != null) {
            if (animatorSet.isRunning() || this.f32673x.isStarted()) {
                this.f32673x.cancel();
            }
            this.f32673x.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public void m35468e0() {
        AnimationDrawable animationDrawable;
        if (!this.f32667r || (animationDrawable = this.f32670u) == null) {
            return;
        }
        animationDrawable.stop();
    }

    /* JADX INFO: renamed from: f */
    private void m35471f(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGCurRoadNameView", "exitVdrLocation,isVdrLocation: " + this.f32667r + SystemInfoUtil.COMMA + z10);
        }
        if (this.f32667r) {
            this.f32667r = false;
            this.f32668s = 0;
            if (!z10 || C6813d.m34556K().m34635n()) {
                m35455a(this.f32667r, 0);
            } else {
                m35467e(false);
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m35472f0() {
        if (this.f32664o == null || !m37701O()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f32664o.getLayoutParams();
        if (m37700N()) {
            layoutParams.height = m35469f(C4662R.dimen.navi_dimens_39dp);
            layoutParams.width = m35469f(C4662R.dimen.navi_dimens_39dp);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    /* JADX INFO: renamed from: g */
    private void m35473g(int i10) {
        String strM23129f;
        C5035a c5035a = C5044f.m23195c().f24128g0;
        String strM23131h = null;
        if (!BNSettingManager.supportBD()) {
            strM23129f = null;
        } else if (i10 == 100 && this.f32669t > 2 && c5035a.m23133j()) {
            strM23131h = c5035a.m23130g();
            strM23129f = c5035a.m23128e();
        } else if ((i10 == 1 && c5035a.m23134k()) || (i10 == 5 && c5035a.m23135l())) {
            strM23131h = c5035a.m23131h();
            strM23129f = c5035a.m23129f();
        } else {
            strM23129f = null;
        }
        boolean zIsEmpty = TextUtils.isEmpty(strM23131h);
        TextView textView = this.f32665p;
        if (zIsEmpty) {
            textView.setText(JarUtils.getResources().getString(C4662R.string.nsdk_vdr_gps_weak_tips));
            this.f32666q.setVisibility(0);
        } else {
            textView.setText(strM23131h);
            boolean zIsEmpty2 = TextUtils.isEmpty(strM23129f);
            ImageView imageView = this.f32666q;
            if (zIsEmpty2) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
            }
        }
        if (TextUtils.isEmpty(strM23129f)) {
            this.f32666q.setImageResource(C4662R.drawable.nsdk_vdr_location_signal_animation);
            return;
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a != null) {
            ImageLoader.with(contextM20959a).load(strM23129f).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(this.f32666q);
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m35476g0() {
        LinearLayout linearLayout = this.f32660k;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (m37700N()) {
                layoutParams.height = m35469f(C4662R.dimen.navi_dimens_40dp);
            } else {
                layoutParams.height = m35469f(C4662R.dimen.navi_dimens_36dp);
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: Q */
    public void mo23840Q() {
        super.mo23840Q();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGCurRoadNameView", "caoyujie-->isAnyEnlargeRoadMapShowing: " + C6938i.m36542u().m36568l() + ", isEnlargeOrColladaShow: " + C6828x.m34987a().m35354u0());
        }
        if (C6938i.m36542u().m36568l() && C6828x.m34987a().m35354u0()) {
            m35477R();
        } else {
            m35479T();
        }
    }

    /* JADX INFO: renamed from: R */
    public void m35477R() {
        ViewGroup viewGroup;
        if (m37700N() || (viewGroup = this.f32658i) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.width = C7049a.f34325a.m37569b() - C6828x.m34987a().m35345s();
            if (C6854a.m35415c().m35423b()) {
                layoutParams2.width -= ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c()) * 2;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCurRoadNameView", "lxktest: width = " + layoutParams2.width);
            }
            layoutParams2.addRule(11);
            this.f32658i.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m35478S() {
        if (m37700N()) {
            C6380c.f29443a.m31121a(this.f32659j, m35442W());
        }
        m35476g0();
    }

    /* JADX INFO: renamed from: T */
    public void m35479T() {
        ViewGroup viewGroup;
        if (m37700N() || (viewGroup = this.f32658i) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            int iM37569b = C7049a.f34325a.m37569b() - C6828x.m34987a().m35362x();
            if (C6854a.m35415c().m35423b()) {
                iM37569b -= ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c()) * 2;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCurRoadNameView", "lxktest: width = " + iM37569b);
            }
            if (iM37569b != layoutParams2.width) {
                layoutParams2.width = iM37569b;
                layoutParams2.addRule(11);
                this.f32658i.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35481b(ViewGroup viewGroup) {
        if (this.f34375b == null) {
            return;
        }
        this.f32658i = viewGroup;
        if (viewGroup == null) {
            EnumC7268i.PRO_NAV.m38104a("mCurRoadContainer is null");
            return;
        }
        if (viewGroup.getChildCount() > 0) {
            this.f32658i.removeAllViews();
        }
        RelativeLayout relativeLayout = this.f32659j;
        if (relativeLayout == null) {
            RelativeLayout relativeLayout2 = (RelativeLayout) this.f32654D.m26176A().mo26160a(this.f34374a, C4662R.layout.nsdk_layout_rg_mapmode_cur_road_name, "road_name");
            this.f32659j = relativeLayout2;
            this.f32660k = (LinearLayout) relativeLayout2.findViewById(C4662R.id.bnav_rg_road_name);
            this.f32661l = (TextView) this.f32659j.findViewById(C4662R.id.bnav_rg_road_name_tv);
            this.f32662m = this.f32659j.findViewById(C4662R.id.bnav_rg_road_name_divide_line);
            this.f32663n = (BNVisibleListenTextView) this.f32659j.findViewById(C4662R.id.bnav_rg_road_name_suffix);
            this.f32664o = (TextView) this.f32659j.findViewById(C4662R.id.bnav_rg_cur_road_speed_tv);
            this.f32674y = (ViewGroup) this.f32659j.findViewById(C4662R.id.bnav_rg_road_container);
            this.f32665p = (TextView) this.f32659j.findViewById(C4662R.id.bnav_rg_vdr_gps_weak_tip);
            this.f32666q = (ImageView) this.f32659j.findViewById(C4662R.id.bnav_rg_vdr_gps_weak_icon);
            this.f32675z = this.f32659j.findViewById(C4662R.id.bnav_rg_vdr_container);
            this.f32651A = this.f32659j.findViewById(C4662R.id.bnav_rg_tunnel_container);
            this.f32652B = (TextView) this.f32659j.findViewById(C4662R.id.bn_tunnel_txt);
        } else if (relativeLayout.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f32659j.getParent()).removeView(this.f32659j);
        }
        if (this.f32659j != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(12);
            layoutParams.addRule(14);
            if (m37700N()) {
                layoutParams.bottomMargin = C5121a.m23683e().m23684a();
            } else {
                C5978b c5978b = this.f32654D;
                if (c5978b != null && c5978b.m26182G()) {
                    layoutParams.bottomMargin = 0;
                } else if (this.f32654D != null) {
                    layoutParams.bottomMargin = m35469f(C4662R.dimen.navi_dimens_4dp);
                }
            }
            this.f32658i.addView(this.f32659j, layoutParams);
        }
        this.f32656F = new a();
        C6828x.m34987a().m35237a(this.f32656F);
        m35476g0();
    }

    /* JADX INFO: renamed from: d */
    public void m35482d(boolean z10) {
        Log.e("gblog", "hideview");
        this.f32653C = z10;
        if (z10) {
            mo23851a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        RelativeLayout relativeLayout = this.f32659j;
        if (relativeLayout == null || !relativeLayout.isShown()) {
            return null;
        }
        return new View[]{this.f32659j};
    }

    /* JADX INFO: renamed from: f */
    private int m35469f(int i10) {
        C5978b c5978b = this.f32654D;
        if (c5978b != null) {
            return c5978b.m26176A().mo26157a("road_name", i10);
        }
        return JarUtils.getResources().getDimensionPixelOffset(i10);
    }

    /* JADX INFO: renamed from: e */
    public void m35483e(int i10) {
        TextView textView = this.f32664o;
        if (textView == null) {
            EnumC7268i.PRO_NAV.m38122e("RGCurRoadNameView", "updateLimitSpeed , view = null");
            return;
        }
        if (i10 > 0) {
            textView.setText(Integer.toString(i10));
            this.f32664o.setVisibility(0);
            m35472f0();
            m35475g(true);
            m35462b0();
            return;
        }
        textView.setVisibility(8);
        m35475g(false);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        m35476g0();
    }

    /* JADX INFO: renamed from: a */
    public boolean m35480a(C5791a.b bVar) {
        if (this.f32653C || !m35457a0() || !BNSettingManager.isRoadNameEnable()) {
            return false;
        }
        ViewGroup viewGroup = this.f32658i;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        boolean zM35460b = m35460b(bVar);
        if (zM35460b) {
            super.mo23955g();
        }
        return zM35460b;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f("hideCurRoadName");
        }
        if (this.f32667r) {
            m35468e0();
        }
        ViewGroup viewGroup = this.f32658i;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m35475g(boolean z10) {
        if (this.f32660k == null || this.f32661l == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameView", "moveRoadName: 限速圆圈可见性有变，路名移向右边：" + z10);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f32660k.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f32661l.getLayoutParams();
        if (z10) {
            layoutParams.setMarginStart(m35469f(C4662R.dimen.navi_dimens_12dp));
            if (m37701O() && m37700N()) {
                layoutParams2.setMarginStart(m35469f(C4662R.dimen.navi_dimens_18dp));
            } else {
                layoutParams2.setMarginStart(m35469f(C4662R.dimen.navi_dimens_14dp));
            }
        } else {
            layoutParams.setMarginStart(m35469f(C4662R.dimen.navi_dimens_0dp));
            layoutParams2.setMarginStart(m35469f(C4662R.dimen.navi_dimens_0dp));
        }
        this.f32660k.setLayoutParams(layoutParams);
        this.f32661l.setLayoutParams(layoutParams2);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
    }

    /* JADX INFO: renamed from: a */
    private void m35451a(C5452h c5452h) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameView", "handleSuffix: " + c5452h + ", " + this.f32657G);
        }
        if (m35459b(c5452h)) {
            ArrayList<? extends CharSequence> arrayListM26348c = c5452h.m26348c();
            this.f32657G = true;
            if (this.f32655E == null) {
                this.f32655E = new BNTextViewFadeInOut(this.f34374a);
            }
            BNVisibleListenTextView bNVisibleListenTextView = this.f32663n;
            if (bNVisibleListenTextView != null) {
                if (bNVisibleListenTextView.getVisibility() != 0) {
                    this.f32663n.setVisibility(0);
                }
                this.f32655E.m33381a(this.f32674y, this.f32663n);
                this.f32655E.m33382a(arrayListM26348c, c5452h.m26345a());
                C7080b.m37791a((TextView) this.f32663n, c5452h.m26347b());
            }
            View view = this.f32662m;
            if (view == null || view.getVisibility() == 0) {
                return;
            }
            this.f32662m.setVisibility(0);
            return;
        }
        m35444Y();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m35456a(boolean z10, SpannableStringBuilder spannableStringBuilder) {
        if (z10) {
            ViewGroup viewGroup = this.f32674y;
            if (viewGroup != null && viewGroup.getVisibility() != 8) {
                this.f32674y.setVisibility(8);
            }
            View view = this.f32651A;
            if (view != null && view.getVisibility() != 0) {
                C7411b.m39083r().mo21702a("11.0.9.1713", "ANDROID");
                this.f32651A.setVisibility(0);
            }
            if (spannableStringBuilder != null) {
                this.f32652B.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        View view2 = this.f32651A;
        if (view2 == null || view2.getVisibility() == 8) {
            return;
        }
        this.f32651A.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    private void m35450a(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGCurRoadNameView", "openVdrLocation,isVdrLocation: " + this.f32667r + ",vdrStateDescription:" + i10);
        }
        this.f32668s = i10;
        this.f32669t = i11;
        boolean z10 = this.f32667r;
        if (z10) {
            m35455a(z10, i10);
            return;
        }
        this.f32667r = true;
        ViewGroup viewGroup = this.f32674y;
        if (viewGroup != null && viewGroup.getVisibility() == 0 && !C6813d.m34556K().m34635n()) {
            m35467e(true);
        } else {
            m35455a(this.f32667r, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public float m35446a(float f10) {
        return ((float) (Math.cos(((double) (f10 + 1.0f)) * 3.141592653589793d) / 2.0d)) + 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35455a(boolean z10, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameView", "handlerRoadNameVdrStatus: " + z10);
        }
        if (z10) {
            ViewGroup viewGroup = this.f32674y;
            if (viewGroup != null && viewGroup.getVisibility() != 8) {
                this.f32674y.setVisibility(8);
            }
            View view = this.f32675z;
            if (view != null && view.getVisibility() != 0) {
                this.f32675z.setVisibility(0);
            }
            m35473g(i10);
            if (C5032a.m23099b().m23110b("disable_animation", false)) {
                return;
            }
            Drawable[] compoundDrawables = this.f32665p.getCompoundDrawables();
            if (compoundDrawables.length == 4) {
                this.f32670u = (AnimationDrawable) compoundDrawables[0];
            }
            m35465d0();
            return;
        }
        m35468e0();
        this.f32670u = null;
        View view2 = this.f32675z;
        if (view2 == null || view2.getVisibility() == 8) {
            return;
        }
        this.f32675z.setVisibility(8);
    }

    /* JADX INFO: renamed from: b */
    private boolean m35460b(C5791a.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameView", "updateShowData: " + bVar);
        }
        if (bVar == null) {
            return false;
        }
        int iM28285e = bVar.m28285e();
        if (iM28285e == 2) {
            m35444Y();
            Object objM28277a = bVar.m28277a();
            m35456a(false, (SpannableStringBuilder) null);
            if (objM28277a instanceof C5581b) {
                C5581b c5581b = (C5581b) objM28277a;
                m35450a(c5581b.m27170b(), c5581b.m27169a());
            } else {
                m35471f(true);
            }
        } else if (iM28285e != 3) {
            m35471f(true);
            m35456a(false, (SpannableStringBuilder) null);
            C5452h c5452hM28284d = bVar.m28284d();
            this.f32657G = m35459b(c5452hM28284d);
            m35454a(bVar.m28283c(), m35443X());
            m35451a(c5452hM28284d);
        } else {
            m35471f(false);
            m35444Y();
            Object objM28277a2 = bVar.m28277a();
            if (objM28277a2 instanceof SpannableStringBuilder) {
                m35456a(true, (SpannableStringBuilder) objM28277a2);
            } else {
                m35456a(false, (SpannableStringBuilder) null);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m35459b(C5452h c5452h) {
        return (c5452h == null || c5452h.m26348c() == null || c5452h.m26348c().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m35461b(String str) {
        return C7283p0.m38228d(str) || "无名路".equals(str) || "当前道路".equals(str) || "无数据道路".equals(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        m35440U();
        m35444Y();
        C6828x.m34987a().m35254b(this.f32656F);
    }
}
