package com.baidu.navisdk.ugc.eventdetails.view;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.eventdetails.control.C6482a;
import com.baidu.navisdk.ugc.eventdetails.control.C6486e;
import com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a;
import com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c;
import com.baidu.navisdk.ugc.eventdetails.model.C6491a;
import com.baidu.navisdk.ugc.eventdetails.model.C6492b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.utils.C7431a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.e */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6503e implements InterfaceC6490c, View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private final C6482a f30458a;

    /* JADX INFO: renamed from: c */
    private View f30460c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f30461d;

    /* JADX INFO: renamed from: e */
    private ViewGroup f30462e;

    /* JADX INFO: renamed from: f */
    private View f30463f;

    /* JADX INFO: renamed from: g */
    private C6486e.d f30464g;

    /* JADX INFO: renamed from: i */
    private InterfaceC6488a f30466i;

    /* JADX INFO: renamed from: j */
    private C6491a f30467j;

    /* JADX INFO: renamed from: k */
    private ViewTreeObserver.OnGlobalLayoutListener f30468k;

    /* JADX INFO: renamed from: b */
    private View f30459b = null;

    /* JADX INFO: renamed from: h */
    private C6486e f30465h = new C6486e();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.e$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (ViewOnClickListenerC6503e.this.f30461d != null) {
                ViewOnClickListenerC6503e.this.f30461d.setVisibility(8);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.e$b */
    public class b implements C6486e.d {
        public b() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6486e.d
        public void onAction(int i10) {
            if (i10 != 1) {
                return;
            }
            EnumC7268i.UGC.m38122e("UgcModule_FixedEventDetails", "mOutlineLoadingListener: --> ACTION_RETRY");
            ViewOnClickListenerC6503e.this.m32242k();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.e$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewOnClickListenerC6503e.this.m32241j();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.e$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewOnClickListenerC6503e.this.f30458a.m31792x();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.e$e */
    public class e implements ViewTreeObserver.OnGlobalLayoutListener {
        public e() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewOnClickListenerC6503e.this.m32244b(1);
            ViewOnClickListenerC6503e viewOnClickListenerC6503e = ViewOnClickListenerC6503e.this;
            viewOnClickListenerC6503e.m32231a(viewOnClickListenerC6503e.f30461d);
            ViewOnClickListenerC6503e.this.f30460c.getViewTreeObserver().removeOnGlobalLayoutListener(ViewOnClickListenerC6503e.this.f30468k);
            ViewOnClickListenerC6503e.this.f30468k = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.e$f */
    public class f implements Animation.AnimationListener {
        public f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ViewOnClickListenerC6503e.this.m32242k();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public ViewOnClickListenerC6503e(Context context, C6491a c6491a, C6482a c6482a) {
        this.f30458a = c6482a;
        this.f30467j = c6491a;
        m32230a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m32230a(Context context) {
        if (context == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_FixedEventDetails", "BNUgcEventDetailsFixedView initViews context == null");
            }
            this.f30459b = null;
            return;
        }
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_details_fixed_panel_view, null);
        this.f30459b = viewInflate;
        if (viewInflate != null) {
            View viewFindViewById = viewInflate.findViewById(C4662R.id.ugc_rc_details_bg);
            this.f30460c = viewFindViewById;
            if (this.f30467j.f30060g == 4) {
                viewFindViewById.setBackgroundColor(Color.parseColor("#66000000"));
            } else {
                viewFindViewById.setBackgroundColor(JarUtils.getResources().getColor(R.color.transparent));
            }
            this.f30461d = (ViewGroup) this.f30459b.findViewById(C4662R.id.contents_loading_state_container);
            this.f30462e = (ViewGroup) this.f30459b.findViewById(C4662R.id.outline_container_outer);
            m32239f();
            if (this.f30467j.m31873l()) {
                return;
            }
            m32244b(1);
            m32242k();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m32237e() {
        if (this.f30462e == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_FixedEventDetails", "initFixedPanelOutlineView: --> outlineViewContainerOuter = null");
                return;
            }
            return;
        }
        C6492b c6492bM31778j = this.f30458a.m31778j();
        if (c6492bM31778j == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_FixedEventDetails", "updateFixedPanelData ,dataModel is null");
                return;
            }
            return;
        }
        if (c6492bM31778j.f30082c == 4101) {
            this.f30466i = new C6501c();
        } else {
            this.f30466i = new C6505g();
        }
        this.f30463f = this.f30466i.mo31835a(this.f30458a.m31773f());
        this.f30466i.mo31838b(new c());
        if (this.f30463f != null) {
            if (this.f30462e.getChildCount() == 0) {
                this.f30462e.addView(this.f30463f, new ViewGroup.LayoutParams(-1, -2));
                this.f30462e.setVisibility(0);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.UGC;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("UgcModule_FixedEventDetails", "initFixedPanelOutlineView: --> inflate fail");
        }
        C6482a c6482a = this.f30458a;
        if (c6482a != null) {
            c6482a.m31793y();
        }
        View view = this.f30459b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m32239f() {
        View view = this.f30460c;
        if (view != null && this.f30467j.f30060g != 3) {
            view.setOnClickListener(this);
        }
        ViewGroup viewGroup = this.f30461d;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        ViewGroup viewGroup2 = this.f30462e;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m32240i() {
        if (this.f30464g == null) {
            this.f30464g = new b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m32241j() {
        C6482a c6482a = this.f30458a;
        if (c6482a != null) {
            c6482a.m31793y();
        }
        View view = this.f30459b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m32242k() {
        int iM31865d = this.f30467j.m31865d();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_FixedEventDetails", "startGetData getDataSource: " + iM31865d);
        }
        if (iM31865d == 1) {
            if (this.f30458a.m31768c(this.f30467j.m31871j())) {
                return;
            }
            mo31845a(1, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed_try_again), false);
            return;
        }
        if (iM31865d == 3) {
            this.f30458a.m31780l();
            return;
        }
        if (iM31865d == 2) {
            C6491a c6491a = this.f30467j;
            int i10 = c6491a.f30064k;
            C6482a c6482a = this.f30458a;
            if (i10 == 3) {
                if (c6482a.m31768c(c6491a.m31871j())) {
                    return;
                }
                mo31845a(1, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed_try_again), false);
            } else {
                if (c6482a.m31761a()) {
                    return;
                }
                this.f30458a.m31783o();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m32243l() {
        if (this.f30466i == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_FixedEventDetails", "updateFixedPanelData mFixedPanel == null");
                return;
            }
            return;
        }
        C6492b c6492bM31778j = this.f30458a.m31778j();
        if (c6492bM31778j == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_FixedEventDetails", "updateFixedPanelData ,dataModel is null");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.UGC;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("UgcModule_FixedEventDetails", "updateFixedPanelData: " + c6492bM31778j);
        }
        this.f30466i.mo31837a(c6492bM31778j, this.f30458a.m31773f());
        if (c6492bM31778j.f30086g) {
            this.f30466i.mo31836a(new d());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32244b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_FixedEventDetails", "loadingStart: type --> " + i10);
        }
        if (i10 != 1) {
            C6486e c6486e = this.f30465h;
            if (c6486e != null) {
                c6486e.m31826a(this.f30458a.m31769d(), 1, null);
                return;
            }
            return;
        }
        ViewGroup viewGroup = this.f30461d;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        C6486e c6486e2 = this.f30465h;
        if (c6486e2 != null) {
            c6486e2.m31826a(this.f30458a.m31769d(), 2, this.f30461d);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: g */
    public int mo31850g() {
        View view = this.f30463f;
        int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
        return measuredHeight == 0 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_161dp) : measuredHeight;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onActivityResult(int i10, int i11, Intent intent) {
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public boolean onBackPressed() {
        C6482a c6482a = this.f30458a;
        if (c6482a == null) {
            return false;
        }
        c6482a.m31793y();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.ugc_rc_details_bg) {
            m32241j();
            return;
        }
        if (id2 == C4662R.id.view_avoid_congestion) {
            C7411b.m39083r().m39087a("3.u.2.3", "" + this.f30458a.m31781m(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C6482a c6482a = this.f30458a;
            if (c6482a != null) {
                c6482a.m31792x();
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onDestroy() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_FixedEventDetails", "BNUgcEventDetailsFixedView onDestroy");
        }
        View view = this.f30460c;
        if (view != null && this.f30468k != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f30468k);
            this.f30468k = null;
        }
        C6486e c6486e = this.f30465h;
        if (c6486e != null) {
            c6486e.m31824a();
            this.f30465h = null;
        }
        this.f30463f = null;
        InterfaceC6488a interfaceC6488a = this.f30466i;
        if (interfaceC6488a != null) {
            interfaceC6488a.onDestroy();
            this.f30466i = null;
        }
        this.f30467j = null;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onPause() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_FixedEventDetails", "onPause: --> ");
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onResume() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_FixedEventDetails", "onResume: --> ");
        }
        if (!this.f30467j.m31873l() || this.f30460c == null) {
            return;
        }
        if (this.f30468k == null) {
            this.f30468k = new e();
        }
        this.f30460c.getViewTreeObserver().addOnGlobalLayoutListener(this.f30468k);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: d */
    public View mo31849d() {
        return this.f30459b;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: b */
    public void mo31847b() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_FixedEventDetails", "onOutlineDataSetChanged: --> start: scrollViewInited = ");
        }
        m32237e();
        m32243l();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_FixedEventDetails", "onOutlineDataSetChanged: --> end");
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: b */
    public void mo31848b(Context context, int i10) {
        View view = this.f30459b;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f30459b);
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: a */
    public boolean mo31846a(int i10) {
        return false;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: a */
    public void mo31845a(int i10, String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_FixedEventDetails", "loadingEnd: --> type: " + i10 + ", suc: " + z10 + ", err: " + str);
        }
        if (i10 != 1) {
            C6486e c6486e = this.f30465h;
            if (c6486e != null) {
                c6486e.m31825a(1, z10, null, null);
            }
            TipTool.onCreateToastDialog(this.f30458a.m31773f(), str);
            return;
        }
        C6486e c6486e2 = this.f30465h;
        if (z10) {
            if (c6486e2 != null) {
                c6486e2.m31825a(2, z10, this.f30461d, null);
            }
            C7431a.m39141a(this.f30461d, 300, new a());
        } else if (c6486e2 != null) {
            m32240i();
            this.f30465h.m31825a(2, z10, this.f30461d, this.f30464g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32231a(View view) {
        if (view == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, view.getHeight(), LlmConfig.TEMPERATURE_MIN);
        translateAnimation.setDuration(200L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        translateAnimation.setAnimationListener(new f());
        view.startAnimation(translateAnimation);
    }
}
