package com.baidu.navisdk.ugc.external;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.baidu.navisdk.comapi.ugc.AbstractC4625a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.TwoStateScrollView;
import com.baidu.navisdk.ugc.C6463a;
import com.baidu.navisdk.ugc.eventdetails.control.C6482a;
import com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a;
import com.baidu.navisdk.ugc.eventdetails.view.FeelChildEventView;
import com.baidu.navisdk.ugc.eventdetails.view.InterfaceC6506h;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6509c {

    /* JADX INFO: renamed from: i */
    private static boolean f30560i = false;

    /* JADX INFO: renamed from: a */
    private Context f30561a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f30562b;

    /* JADX INFO: renamed from: c */
    private boolean f30563c = false;

    /* JADX INFO: renamed from: d */
    protected View f30564d = null;

    /* JADX INFO: renamed from: e */
    protected ViewGroup f30565e = null;

    /* JADX INFO: renamed from: f */
    private C6463a f30566f;

    /* JADX INFO: renamed from: g */
    private AbstractC6508b f30567g;

    /* JADX INFO: renamed from: h */
    private Animation f30568h;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.c$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6509c.this.m32310f();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.c$b */
    public class b implements InterfaceC6506h {
        public b() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.view.InterfaceC6506h
        /* JADX INFO: renamed from: a */
        public boolean mo32128a(MotionEvent motionEvent) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "detail view count down time intercept ----- mCountDownTimer = " + C6509c.this.f30567g);
            }
            if (C6509c.this.f30567g.m32287b()) {
                return false;
            }
            C6509c.this.f30567g.m32285a();
            C6509c.this.f30567g.m32289d();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.c$c */
    public class c implements AbstractViewOnClickListenerC6499a.d0 {
        public c() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a.d0
        /* JADX INFO: renamed from: a */
        public void mo32127a(TwoStateScrollView.DragState dragState) {
            if (C6509c.this.f30567g != null) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "detail view count down time slide curstate = " + dragState);
                }
                if (dragState != TwoStateScrollView.DragState.TOP || C6509c.this.f30567g.m32287b()) {
                    return;
                }
                C6509c.this.f30567g.m32285a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.c$d */
    public class d implements AbstractViewOnClickListenerC6499a.c0 {
        public d() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6499a.c0
        /* JADX INFO: renamed from: a */
        public void mo32126a() {
            if (C6509c.this.f30567g != null) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "detail view count down time stop cuz chat room show");
                }
                if (C6509c.this.f30567g.m32287b()) {
                    return;
                }
                C6509c.this.f30567g.m32285a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.c$e */
    public class e extends AbstractC6508b {
        public e(long j10, long j11) {
            super(j10, j11);
        }

        @Override // com.baidu.navisdk.ugc.external.AbstractC6508b
        /* JADX INFO: renamed from: a */
        public void mo32286a(long j10) {
        }

        @Override // com.baidu.navisdk.ugc.external.AbstractC6508b
        /* JADX INFO: renamed from: c */
        public void mo32288c() {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "detail view count down time finish mCountDownTimer = " + C6509c.this.f30567g + " outAnim = " + C6509c.this.f30568h);
            }
            if (C6509c.this.f30566f == null || !C6509c.this.f30566f.m31496B() || C6509c.this.f30565e == null) {
                return;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "detail view count down time start anim");
            }
            C6509c c6509c = C6509c.this;
            c6509c.f30565e.startAnimation(c6509c.f30568h);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.c$f */
    public class f implements Animation.AnimationListener {
        public f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "detail view count down time anim end");
            }
            C6509c.this.m32310f();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public C6509c(Context context, ViewGroup viewGroup, C6463a.b bVar) {
        this.f30562b = viewGroup;
        this.f30561a = context;
        this.f30566f = new C6463a(bVar);
    }

    /* JADX INFO: renamed from: a */
    private void m32292a(String str, int i10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "initView");
        }
        ViewGroup viewGroup = this.f30565e;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        View view = this.f30564d;
        if (view != null) {
            view.setOnClickListener(new a());
        }
        View viewM31497a = this.f30566f.m31497a(this.f30561a, str, C4666b.m21059g(), bundle, i10);
        ViewGroup viewGroup2 = this.f30565e;
        if (viewGroup2 == null || viewM31497a == null) {
            m32310f();
            return;
        }
        viewGroup2.removeAllViews();
        this.f30565e.addView(viewM31497a, new ViewGroup.LayoutParams(-1, -1));
        if ((bundle.containsKey("page") ? bundle.getInt("page") : 1) == 1) {
            if (i10 == 2) {
                mo32305b();
            }
            m32296j();
            m32291a(viewM31497a);
        }
        m32304a(C7080b.m37800b());
    }

    /* JADX INFO: renamed from: j */
    private void m32296j() {
        this.f30567g = new e(10000, 1000);
        Animation animationLoadAnimation = JarUtils.loadAnimation(this.f30561a, C4662R.anim.ugc_anim_rg_slide_out_bottom);
        this.f30568h = animationLoadAnimation;
        animationLoadAnimation.setAnimationListener(new f());
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "detail view count down time start");
        }
        this.f30567g.m32289d();
    }

    /* JADX INFO: renamed from: k */
    private void m32297k() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "hideUgcDetailViePanel: ");
        }
        ViewGroup viewGroup = this.f30565e;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.f30565e.setVisibility(8);
        }
        View view = this.f30564d;
        if (view != null) {
            view.setOnClickListener(null);
            this.f30564d.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m32298l() {
        return f30560i;
    }

    /* JADX INFO: renamed from: b */
    public boolean m32306b(int i10) {
        C6463a c6463a = this.f30566f;
        return c6463a != null && c6463a.mo21357a(i10);
    }

    /* JADX INFO: renamed from: c */
    public void m32307c() {
        this.f30563c = false;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "hide: ");
        }
        f30560i = false;
        m32297k();
    }

    /* JADX INFO: renamed from: d */
    public boolean m32308d() {
        return this.f30563c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m32309e() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "onBackPress");
        }
        C6463a c6463a = this.f30566f;
        return c6463a != null && c6463a.mo21358p0();
    }

    /* JADX INFO: renamed from: f */
    public void m32310f() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "onDestroy --> ");
        }
        C6463a c6463a = this.f30566f;
        if (c6463a != null) {
            c6463a.onDestroy();
            this.f30566f = null;
        }
        AbstractC6508b abstractC6508b = this.f30567g;
        if (abstractC6508b != null) {
            abstractC6508b.m32285a();
        }
        m32307c();
    }

    /* JADX INFO: renamed from: g */
    public void m32311g() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "onPause: ");
        }
        C6463a c6463a = this.f30566f;
        if (c6463a != null) {
            c6463a.m31499c0();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m32312h() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "onResume: ");
        }
        C6463a c6463a = this.f30566f;
        if (c6463a != null) {
            c6463a.m31501y0();
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean mo32313i() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "show: ");
        }
        this.f30563c = true;
        f30560i = true;
        View view = this.f30564d;
        if (view != null) {
            view.setVisibility(0);
        }
        ViewGroup viewGroup = this.f30565e;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void mo32305b() {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static void m32294b(boolean z10) {
        f30560i = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m32303a(String str, Bundle bundle, int i10) {
        ViewGroup viewGroup = this.f30562b;
        if (viewGroup == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_EventDetails", "mRootViewGroup == null");
                return;
            }
            return;
        }
        this.f30564d = viewGroup.findViewById(C4662R.id.bnav_rg_ugc_detail_menu_panel);
        this.f30565e = (ViewGroup) this.f30562b.findViewById(C4662R.id.bnav_rg_ugc_detail_menu_container);
        m32292a(str, i10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m32304a(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    private void m32291a(View view) {
        if (view != null) {
            FeelChildEventView feelChildEventView = (FeelChildEventView) view.findViewById(C4662R.id.ugc_rc_details_bg);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "detail view count down time feelChildEventView = " + feelChildEventView);
            }
            if (feelChildEventView != null && this.f30567g != null) {
                feelChildEventView.setOnInterceptCallback(new b());
            }
        }
        if (C6482a.m31698I().m31777i() == null || !(C6482a.m31698I().m31777i() instanceof AbstractViewOnClickListenerC6499a)) {
            return;
        }
        AbstractViewOnClickListenerC6499a abstractViewOnClickListenerC6499a = (AbstractViewOnClickListenerC6499a) C6482a.m31698I().m31777i();
        abstractViewOnClickListenerC6499a.m32104a(new c());
        abstractViewOnClickListenerC6499a.m32103a(new d());
    }

    /* JADX INFO: renamed from: a */
    public void m32301a(int i10, int i11, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "onActivityResult");
        }
        C6463a c6463a = this.f30566f;
        if (c6463a != null) {
            c6463a.onActivityResult(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32299a() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "dispose: isViewShow --> " + f30560i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32300a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "hideTrafficLightPanel lightId: " + i10 + ", isViewShow: " + f30560i);
        }
        C6463a c6463a = this.f30566f;
        if (c6463a == null || !f30560i) {
            return;
        }
        c6463a.m31500p(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m32302a(AbstractC4625a abstractC4625a) {
        C6463a c6463a = this.f30566f;
        if (c6463a != null) {
            c6463a.m31498a(abstractC4625a);
        }
    }
}
