package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6756c;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.pronavi.data.p138vm.C5498d;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5684c;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.AbstractC6220c;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6222e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.t */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6919t extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    protected ViewGroup f33323i;

    /* JADX INFO: renamed from: j */
    private View f33324j;

    /* JADX INFO: renamed from: k */
    protected View f33325k;

    /* JADX INFO: renamed from: l */
    public Animation f33326l;

    /* JADX INFO: renamed from: m */
    public Animation f33327m;

    /* JADX INFO: renamed from: n */
    protected int f33328n;

    /* JADX INFO: renamed from: o */
    protected int f33329o;

    /* JADX INFO: renamed from: p */
    protected boolean f33330p;

    /* JADX INFO: renamed from: q */
    protected c f33331q;

    /* JADX INFO: renamed from: r */
    protected e f33332r;

    /* JADX INFO: renamed from: s */
    protected d f33333s;

    /* JADX INFO: renamed from: t */
    protected int f33334t;

    /* JADX INFO: renamed from: u */
    protected boolean f33335u;

    /* JADX INFO: renamed from: v */
    private final Animation.AnimationListener f33336v;

    /* JADX INFO: renamed from: w */
    private final Animation.AnimationListener f33337w;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.t$a */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMNotificationBaseView", "notification show onAnimationEnd");
            }
            c cVar = AbstractC6919t.this.f33331q;
            if (cVar != null) {
                cVar.mo35846b();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.t$b */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMNotificationBaseView", "notification hide onAnimationEnd");
            }
            c cVar = AbstractC6919t.this.f33331q;
            if (cVar != null) {
                cVar.mo35848d();
            }
            AbstractC6919t.this.mo23860b();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.t$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo35845a();

        /* JADX INFO: renamed from: b */
        void mo35846b();

        /* JADX INFO: renamed from: c */
        void mo35847c();

        /* JADX INFO: renamed from: d */
        void mo35848d();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.t$d */
    public interface d {
        void onDismiss();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.t$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo34407a();

        /* JADX INFO: renamed from: a */
        void mo34347a(boolean z10);

        /* JADX INFO: renamed from: b */
        void mo34275b();

        /* JADX INFO: renamed from: b */
        void mo34348b(boolean z10);

        /* JADX INFO: renamed from: c */
        void mo34276c();

        /* JADX INFO: renamed from: d */
        void mo34408d();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.t$f */
    public static class f implements e {
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34347a(boolean z10) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34348b(boolean z10) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }
    }

    public AbstractC6919t(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f33323i = null;
        this.f33324j = null;
        this.f33325k = null;
        this.f33326l = null;
        this.f33327m = null;
        this.f33328n = 0;
        this.f33329o = 0;
        this.f33330p = false;
        this.f33331q = null;
        this.f33332r = null;
        this.f33333s = null;
        this.f33334t = 0;
        this.f33335u = false;
        this.f33336v = new a();
        this.f33337w = new b();
        m36235U();
    }

    /* JADX INFO: renamed from: U */
    private void m36235U() {
        if (this.f34375b == null || this.f34374a == null) {
            return;
        }
        this.f33335u = true;
        if (C4820j.m21710e()) {
            this.f33324j = C6828x.m34987a().m35219a(this);
            this.f33323i = C6828x.m34987a().m35247b(this);
        } else {
            this.f33324j = C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_panel);
            this.f33323i = C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_container);
        }
        if (this.f33324j == null || this.f33323i == null) {
            return;
        }
        boolean z10 = this.f33335u;
        Context context = this.f34374a;
        if (z10) {
            this.f33326l = JarUtils.loadAnimation(context, C4662R.anim.nsdk_anim_fast_fade_in);
            this.f33327m = JarUtils.loadAnimation(this.f34374a, C4662R.anim.nsdk_anim_fast_fade_out);
        } else {
            this.f33326l = JarUtils.loadAnimation(context, C4662R.anim.nsdk_anim_rg_slide_in_bottom);
            this.f33327m = JarUtils.loadAnimation(this.f34374a, C4662R.anim.nsdk_anim_rg_slide_out_bottom);
        }
    }

    /* JADX INFO: renamed from: V */
    private boolean m36236V() {
        Animation animation;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMNotificationBaseView", "notification showWithAnim");
        }
        if (this.f33324j == null || this.f33323i == null || this.f33325k == null || (animation = this.f33326l) == null) {
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("mNotificationViewPanel = null ? ");
                sb2.append(this.f33324j == null);
                sb2.append(" mViewContainer = null ? ");
                sb2.append(this.f33323i == null);
                sb2.append(" mNotificationView = null ? ");
                sb2.append(this.f33325k == null);
                sb2.append(this.f33326l);
                sb2.append(this.f33326l == null);
                enumC7268i.m38122e("RGMMNotificationBaseView", sb2.toString());
            }
            return false;
        }
        if (animation.hasStarted() && !this.f33326l.hasEnded()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMNotificationBaseView", "notification show anim running");
            }
            return false;
        }
        this.f33324j.setVisibility(0);
        this.f33323i.setVisibility(0);
        this.f33325k.setVisibility(0);
        this.f33326l.setAnimationListener(this.f33336v);
        this.f33325k.startAnimation(this.f33326l);
        c cVar = this.f33331q;
        if (cVar != null) {
            cVar.mo35845a();
        }
        e eVar = this.f33332r;
        if (eVar != null) {
            eVar.mo34407a();
            this.f33332r.mo34347a(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: W */
    private void m36237W() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMNotificationBaseView", "notification showWithoutAnim");
        }
        View view = this.f33324j;
        if (view == null || this.f33323i == null || this.f33325k == null) {
            return;
        }
        view.setVisibility(0);
        this.f33323i.setVisibility(0);
        this.f33325k.setVisibility(0);
        c cVar = this.f33331q;
        if (cVar != null) {
            cVar.mo35845a();
        }
        e eVar = this.f33332r;
        if (eVar != null) {
            eVar.mo34408d();
            this.f33332r.mo34347a(false);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: K */
    public void mo30386K() {
        super.mo30386K();
    }

    /* JADX INFO: renamed from: R */
    public View m36238R() {
        return this.f33325k;
    }

    /* JADX INFO: renamed from: S */
    public void mo30387S() {
        super.mo23955g();
        m36237W();
        if ((this instanceof C6920u) || (this instanceof C6888i)) {
            m36239d(true);
        }
    }

    /* JADX INFO: renamed from: T */
    public abstract void mo30388T();

    /* JADX INFO: renamed from: a */
    public void mo30391a(int i10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMNotificationBaseView", "notificationBaseView hide");
            enumC7268i.m38125f("RGMMNotificationBaseViewhide");
        }
        if (i10 == 2 || i10 == 1 || ((RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.BrowseMap) && !mo23778f()) || C4627a.m20760i().m20768c())) {
            mo30388T();
            mo35920f(bundle);
            mo23860b();
            d dVar = this.f33333s;
            if (dVar != null) {
                dVar.onDismiss();
            }
        } else if (i10 == 3) {
            mo35920f(bundle);
        } else {
            mo30388T();
            mo36240e(bundle);
            d dVar2 = this.f33333s;
            if (dVar2 != null) {
                dVar2.onDismiss();
            }
        }
        super.mo23851a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("notification dispose()， mNotificationView==null?");
            sb2.append(this.f33325k == null);
            sb2.append(", mViewContainer==null?");
            sb2.append(this.f33323i == null);
            enumC7268i.m38122e("RGMMNotificationBaseView", sb2.toString());
        }
        View view = this.f33325k;
        if (view != null) {
            view.clearAnimation();
            this.f33325k.setVisibility(8);
        }
        ViewGroup viewGroup = this.f33323i;
        if (viewGroup != null) {
            viewGroup.clearDisappearingChildren();
            this.f33323i.removeView(this.f33325k);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("caoyujieTodo", "removeView mNotificationView, mViewContainer.views = " + this.f33323i.getChildCount());
            }
        }
        ArrayList<C6895j> arrayListM34915f = C6823s.m34780f0().m34915f();
        ArrayList<C6222e> arrayListM34918g = C6823s.m34780f0().m34918g();
        ArrayList<C6920u> arrayListM34925k = C6823s.m34780f0().m34925k();
        ArrayList<C6888i> arrayListM34900d = C6823s.m34780f0().m34900d();
        if (this.f33335u) {
            if (this instanceof AbstractC6220c) {
                if ((arrayListM34915f == null || arrayListM34915f.isEmpty()) && (arrayListM34918g == null || arrayListM34918g.isEmpty())) {
                    ViewGroup viewGroup2 = this.f33323i;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                    View view2 = this.f33324j;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
                if ((this instanceof C6222e) && arrayListM34918g != null && !arrayListM34918g.isEmpty()) {
                    arrayListM34918g.clear();
                }
                if ((this instanceof C6895j) && arrayListM34915f != null && !arrayListM34915f.isEmpty()) {
                    arrayListM34915f.clear();
                }
            } else if ((arrayListM34925k == null || arrayListM34925k.isEmpty()) && (arrayListM34900d == null || arrayListM34900d.isEmpty())) {
                ViewGroup viewGroup3 = this.f33323i;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                View view3 = this.f33324j;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
        } else if ((arrayListM34915f == null || arrayListM34915f.isEmpty()) && ((arrayListM34925k == null || arrayListM34925k.isEmpty()) && ((arrayListM34900d == null || arrayListM34900d.isEmpty()) && (arrayListM34918g == null || arrayListM34918g.isEmpty())))) {
            ViewGroup viewGroup4 = this.f33323i;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            View view4 = this.f33324j;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        d dVar = this.f33333s;
        if (dVar != null) {
            dVar.onDismiss();
        }
        this.f33333s = null;
        this.f33325k = null;
        this.f33323i = null;
        this.f33324j = null;
        this.f34375b = null;
        this.f34376c = null;
        this.f34374a = null;
        Animation animation = this.f33326l;
        if (animation != null) {
            animation.reset();
        }
        this.f33326l = null;
        Animation animation2 = this.f33327m;
        if (animation2 != null) {
            animation2.reset();
        }
        this.f33327m = null;
    }

    /* JADX INFO: renamed from: d */
    public void m36239d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMNotificationBaseView", "notify panel excute = " + z10);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGMMNotificationBaseView", "notifyPanel: uiContext == null");
                C16412h0.m82600a("notifyPanel: uiContext == null");
                return;
            }
            return;
        }
        if (z10) {
            ((C5701c) c5978bM34245v.mo25969c(C5701c.class)).m27852b(true);
            ((C6756c) c5978bM34245v.mo25969c(C6756c.class)).m34017a(true);
            ((C5498d) c5978bM34245v.mo25969c(C5498d.class)).m26778a(Boolean.TRUE);
            C6828x.m34987a().m35260b1();
            ((C5548c) C6784b.m34169g0().m34245v().mo25969c(C5548c.class)).m27088a(true);
            return;
        }
        if (((C5701c) c5978bM34245v.mo25969c(C5701c.class)).m27855f().getValue() == EnumC5684c.SHOW_NOTIFICATION) {
            ((C5701c) c5978bM34245v.mo25969c(C5701c.class)).m27851a(false);
        }
        ((C5701c) c5978bM34245v.mo25969c(C5701c.class)).m27852b(false);
        ((C6756c) c5978bM34245v.mo25969c(C6756c.class)).m34017a(false);
        ((C5498d) c5978bM34245v.mo25969c(C5498d.class)).m26778a(Boolean.FALSE);
        C6828x.m34987a().m35260b1();
        ((C5548c) C6784b.m34169g0().m34245v().mo25969c(C5548c.class)).m27088a(false);
    }

    /* JADX INFO: renamed from: e */
    public void mo36240e(Bundle bundle) {
        Animation animation;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMNotificationBaseView", "notification hideWithAnim");
        }
        c cVar = this.f33331q;
        if (cVar != null) {
            cVar.mo35847c();
        }
        e eVar = this.f33332r;
        if (eVar != null) {
            eVar.mo34275b();
            this.f33332r.mo34348b(true);
        }
        if (this.f33325k == null || this.f33327m == null || (animation = this.f33326l) == null) {
            return;
        }
        if ((!animation.hasStarted() || this.f33326l.hasEnded()) && this.f33325k.isShown()) {
            if (!this.f33327m.hasStarted() || this.f33327m.hasEnded()) {
                this.f33327m.setAnimationListener(this.f33337w);
                this.f33325k.startAnimation(this.f33327m);
                return;
            } else {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGMMNotificationBaseView", "notification hide anim running");
                    return;
                }
                return;
            }
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMNotificationBaseView", "notification show anim running");
        }
        this.f33325k.clearAnimation();
        c cVar2 = this.f33331q;
        if (cVar2 != null) {
            cVar2.mo35846b();
        }
        c cVar3 = this.f33331q;
        if (cVar3 != null) {
            cVar3.mo35848d();
        }
        mo23860b();
    }

    /* JADX INFO: renamed from: f */
    public void mo35920f(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMNotificationBaseView", "notification hideWithoutAnim");
        }
        super.mo24555d(bundle);
        c cVar = this.f33331q;
        if (cVar != null) {
            cVar.mo35847c();
        }
        e eVar = this.f33332r;
        if (eVar != null) {
            eVar.mo34276c();
            this.f33332r.mo34348b(false);
        }
        View view = this.f33325k;
        if (view == null) {
            return;
        }
        view.clearAnimation();
        this.f33325k.setVisibility(8);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMNotificationBaseView", "notificationBaseView show");
            enumC7268i.m38125f("RGMMNotificationBaseViewshow");
        }
        super.mo23955g();
        boolean zM36236V = m36236V();
        if (!zM36236V) {
            mo30391a(2, (Bundle) null);
            return zM36236V;
        }
        if (!(this instanceof C6920u) && !(this instanceof C6888i)) {
            return zM36236V;
        }
        m36239d(true);
        return zM36236V;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: h */
    public void mo23869h() {
        super.mo23869h();
        C6828x.m34987a().m35258b(true, !C7050b.m37602j().m21265a(), this.f33323i);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        ViewGroup viewGroup = this.f33323i;
        if (viewGroup == null || !viewGroup.isShown()) {
            return null;
        }
        return new View[]{this.f33323i};
    }

    public AbstractC6919t(Context context, ViewGroup viewGroup) {
        super(context, viewGroup);
        this.f33323i = null;
        this.f33324j = null;
        this.f33325k = null;
        this.f33326l = null;
        this.f33327m = null;
        this.f33328n = 0;
        this.f33329o = 0;
        this.f33330p = false;
        this.f33331q = null;
        this.f33332r = null;
        this.f33333s = null;
        this.f33334t = 0;
        this.f33335u = false;
        this.f33336v = new a();
        this.f33337w = new b();
        m36235U();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC6919t mo35843a(e eVar) {
        this.f33332r = eVar;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public void m36241e(boolean z10) {
        C5701c c5701c;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5701c = (C5701c) c5978bM34245v.mo25969c(C5701c.class)) == null) {
            return;
        }
        c5701c.m27853d().setValue(Boolean.valueOf(z10));
    }
}
