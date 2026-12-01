package com.baidu.navisdk.pronavi.logic.func.multimap;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.animation.AccelerateInterpolator;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicFunc;
import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5769a;
import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5770b;
import com.baidu.navisdk.pronavi.logic.func.multimap.helper.C5771a;
import com.baidu.navisdk.pronavi.logic.func.multimap.helper.C5772b;
import com.baidu.navisdk.pronavi.logic.func.multimap.interfaces.InterfaceC5776a;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5778a;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5779b;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5782e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapViewSurfaceListener;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGMultiMapStateFunc<C extends C5758a> extends RGBaseLogicFunc<C> {

    /* JADX INFO: renamed from: k */
    private C4750d<EnumC5770b> f27699k;

    /* JADX INFO: renamed from: l */
    private final C5772b f27700l;

    /* JADX INFO: renamed from: m */
    private final C5771a f27701m;

    /* JADX INFO: renamed from: n */
    private AnimatorSet f27702n;

    /* JADX INFO: renamed from: o */
    private int f27703o;

    /* JADX INFO: renamed from: p */
    private C5779b f27704p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27705q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.RGMultiMapStateFunc$a */
    public /* synthetic */ class C5764a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27706a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f27707b;

        static {
            int[] iArr = new int[EnumC5770b.values().length];
            iArr[EnumC5770b.D2.ordinal()] = 1;
            iArr[EnumC5770b.D3.ordinal()] = 2;
            iArr[EnumC5770b.SPLIT.ordinal()] = 3;
            f27706a = iArr;
            int[] iArr2 = new int[EnumC5769a.values().length];
            iArr2[EnumC5769a.ONE_MAP.ordinal()] = 1;
            iArr2[EnumC5769a.LANE.ordinal()] = 2;
            f27707b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.RGMultiMapStateFunc$b */
    public static final class C5765b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGMultiMapStateFunc<C> f27708a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5778a f27709b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C5782e f27710c;

        public C5765b(RGMultiMapStateFunc<C> rGMultiMapStateFunc, C5778a c5778a, C5782e c5782e) {
            this.f27708a = rGMultiMapStateFunc;
            this.f27709b = c5778a;
            this.f27710c = c5782e;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.getClass();
            super.onAnimationCancel(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27708a).f22318g, "startAnim onAnimationCancel");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            super.onAnimationEnd(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27708a).f22318g, "startAnim onAnimationEnd from");
            }
            InterfaceC5776a interfaceC5776aM28200b = this.f27709b.m28200b();
            if (interfaceC5776aM28200b != null) {
                EnumC5770b enumC5770b = (EnumC5770b) ((RGMultiMapStateFunc) this.f27708a).f27699k.getValue();
                if (enumC5770b == null) {
                    enumC5770b = EnumC5770b.D2;
                }
                enumC5770b.getClass();
                interfaceC5776aM28200b.m28195b(enumC5770b, this.f27710c.m28215f());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            animator.getClass();
            super.onAnimationStart(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27708a).f22318g, "startAnim onAnimationStart");
            }
            InterfaceC5776a interfaceC5776aM28200b = this.f27709b.m28200b();
            if (interfaceC5776aM28200b != null) {
                EnumC5770b enumC5770b = (EnumC5770b) ((RGMultiMapStateFunc) this.f27708a).f27699k.getValue();
                if (enumC5770b == null) {
                    enumC5770b = EnumC5770b.D2;
                }
                enumC5770b.getClass();
                interfaceC5776aM28200b.m28193a(enumC5770b, this.f27710c.m28215f());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.RGMultiMapStateFunc$c */
    public static final class C5766c extends AbstractC15528u implements InterfaceC16556a<MapViewSurfaceListener> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGMultiMapStateFunc<C> f27711a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5766c(RGMultiMapStateFunc<C> rGMultiMapStateFunc) {
            super(0);
            this.f27711a = rGMultiMapStateFunc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m28127a(RGMultiMapStateFunc rGMultiMapStateFunc, int i10, int i11) {
            rGMultiMapStateFunc.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) rGMultiMapStateFunc).f22318g, "onSurfaceChanged --> " + i10 + ':' + i11);
            }
            rGMultiMapStateFunc.m28126t();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final MapViewSurfaceListener invoke() {
            final RGMultiMapStateFunc<C> rGMultiMapStateFunc = this.f27711a;
            return new MapViewSurfaceListener() { // from class: com.baidu.navisdk.pronavi.logic.func.multimap.b
                @Override // com.baidu.platform.comapi.map.MapViewSurfaceListener
                public final void onSurfaceChanged(int i10, int i11) {
                    RGMultiMapStateFunc.C5766c.m28127a(rGMultiMapStateFunc, i10, i11);
                }
            };
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMultiMapStateFunc(C c10) {
        super(c10);
        c10.getClass();
        this.f27699k = new C4750d<>();
        this.f27700l = new C5772b(c10);
        this.f27701m = new C5771a(c10);
        this.f27703o = C6828x.m34987a().m35144A();
        this.f27705q = C20228j.m95603a(new C5766c(this));
    }

    /* JADX INFO: renamed from: b */
    private final void m28105b(C5782e c5782e) {
        m28117v();
        this.f27701m.m28150a(c5782e);
        this.f27700l.m28171a(c5782e);
        m28111h(c5782e);
    }

    /* JADX INFO: renamed from: c */
    private final void m28106c(C5782e c5782e) {
        m28117v();
        this.f27701m.m28152b(c5782e);
        this.f27700l.m28174b(c5782e);
        m28111h(c5782e);
    }

    /* JADX INFO: renamed from: d */
    private final void m28107d(C5782e c5782e) {
        m28117v();
        this.f27701m.m28153c(c5782e);
        this.f27700l.m28176c(c5782e);
        m28111h(c5782e);
    }

    /* JADX INFO: renamed from: f */
    private final void m28109f(C5782e c5782e) {
        m28117v();
        this.f27701m.m28155e(c5782e);
        this.f27700l.m28178e(c5782e);
        m28111h(c5782e);
    }

    /* JADX INFO: renamed from: g */
    private final void m28110g(C5782e c5782e) {
        m28117v();
        this.f27701m.m28156f(c5782e);
        this.f27700l.m28179f(c5782e);
        m28111h(c5782e);
    }

    /* JADX INFO: renamed from: h */
    private final void m28111h(final C5782e c5782e) {
        final C5778a c5778aM28210a = c5782e.m28210a();
        if (c5778aM28210a == null || c5778aM28210a.m28201c() < 0) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 100.0f);
        valueAnimatorOfFloat.setDuration(c5778aM28210a.m28201c());
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.pronavi.logic.func.multimap.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RGMultiMapStateFunc.m28103a(c5778aM28210a, this, c5782e, valueAnimator);
            }
        });
        c5778aM28210a.m28199a().add(valueAnimatorOfFloat);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(c5778aM28210a.m28199a());
        animatorSet.setDuration(c5778aM28210a.m28201c());
        animatorSet.addListener(new C5765b(this, c5778aM28210a, c5782e));
        this.f27702n = animatorSet;
        animatorSet.start();
    }

    /* JADX INFO: renamed from: i */
    private final void m28112i(C5782e c5782e) {
        m28119x();
        EnumC5770b value = this.f27699k.getValue();
        if (value == null) {
            value = EnumC5770b.D2;
        }
        int i10 = C5764a.f27706a[value.ordinal()];
        if (i10 == 2) {
            m28107d(c5782e);
        } else {
            if (i10 != 3) {
                return;
            }
            m28109f(c5782e);
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m28113j(C5782e c5782e) {
        m28119x();
        EnumC5770b value = this.f27699k.getValue();
        if (value == null) {
            value = EnumC5770b.D2;
        }
        int i10 = C5764a.f27706a[value.ordinal()];
        if (i10 == 1) {
            m28105b(c5782e);
        } else {
            if (i10 != 3) {
                return;
            }
            m28110g(c5782e);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m28115k(C5782e c5782e) {
        m28116u();
        EnumC5770b value = this.f27699k.getValue();
        if (value == null) {
            value = EnumC5770b.D2;
        }
        int i10 = C5764a.f27706a[value.ordinal()];
        if (i10 == 1) {
            m28106c(c5782e);
        } else {
            if (i10 != 2) {
                return;
            }
            m28108e(c5782e);
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m28116u() {
        MapController mapControllerM15517a = C3584a.m15515h().m15517a();
        if (mapControllerM15517a == null) {
            return;
        }
        mapControllerM15517a.setMapViewSurfaceListener(m28118w());
    }

    /* JADX INFO: renamed from: v */
    private final void m28117v() {
        AnimatorSet animatorSet = this.f27702n;
        if (animatorSet != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "cancelAnim --> ");
            }
            if (animatorSet.isRunning()) {
                animatorSet.cancel();
            }
            animatorSet.removeAllListeners();
            ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
            childAnimations.getClass();
            for (Animator animator : childAnimations) {
                animator.removeAllListeners();
                if (animator instanceof ValueAnimator) {
                    ((ValueAnimator) animator).removeAllUpdateListeners();
                }
            }
        }
        this.f27702n = null;
    }

    /* JADX INFO: renamed from: w */
    private final MapViewSurfaceListener m28118w() {
        return (MapViewSurfaceListener) this.f27705q.getValue();
    }

    /* JADX INFO: renamed from: x */
    private final void m28119x() {
        MapController mapControllerM15517a = C3584a.m15515h().m15517a();
        if (mapControllerM15517a == null) {
            return;
        }
        mapControllerM15517a.setMapViewSurfaceListener(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m28123a(C5782e c5782e) {
        c5782e.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "switch: " + c5782e + ",  mapState:" + this.f27699k.getValue());
        }
        this.f27703o = c5782e.m28214e();
        this.f27704p = c5782e.m28211b();
        int i10 = C5764a.f27706a[c5782e.m28215f().ordinal()];
        if (i10 == 1) {
            m28112i(c5782e);
        } else if (i10 == 2) {
            m28113j(c5782e);
        } else if (i10 == 3) {
            m28115k(c5782e);
        }
        this.f27699k.setValue(c5782e.m28215f());
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        if (this.f27699k.getValue() == EnumC5770b.D3 || this.f27699k.getValue() == EnumC5770b.SPLIT) {
            m28123a(new C5782e(EnumC5770b.D2, null, this.f27703o, null, null, 24, null));
        }
        m28117v();
        this.f27701m.m28144a(this.f27703o);
        this.f27700l.m28167a(this.f27703o);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGMultiMapStateFunc";
    }

    /* JADX INFO: renamed from: t */
    public final void m28126t() {
        C5771a c5771a = this.f27701m;
        int i10 = this.f27703o;
        EnumC5770b value = this.f27699k.getValue();
        if (value == null) {
            value = EnumC5770b.D2;
        }
        value.getClass();
        c5771a.m28146a(i10, value, this.f27704p);
        C5772b c5772b = this.f27700l;
        int i11 = this.f27703o;
        EnumC5770b value2 = this.f27699k.getValue();
        if (value2 == null) {
            value2 = EnumC5770b.D2;
        }
        value2.getClass();
        c5772b.m28169a(i11, value2, this.f27704p);
    }

    /* JADX INFO: renamed from: d */
    public final void m28125d(boolean z10) {
        this.f27700l.m28175b(z10);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
        this.f27700l.m28166a();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        this.f27700l.m28173b();
    }

    /* JADX INFO: renamed from: e */
    private final void m28108e(C5782e c5782e) {
        m28117v();
        this.f27701m.m28154d(c5782e);
        this.f27700l.m28177d(c5782e);
        m28111h(c5782e);
    }

    /* JADX INFO: renamed from: a */
    public final void m28120a(int i10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "preload3DMapHdRes: " + bundle + ", " + i10);
        }
        this.f27701m.m28145a(i10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m28122a(EnumC5769a enumC5769a, int i10, Bundle bundle) {
        enumC5769a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "update3DMap mapState:" + this.f27699k.getValue() + ", d3MapType: " + enumC5769a + ",  " + bundle + ", " + i10);
        }
        if (this.f27699k.getValue() != EnumC5770b.D2 && C5764a.f27707b[enumC5769a.ordinal()] == 2) {
            this.f27701m.m28149a(this.f27699k.getValue(), enumC5769a, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28101a(RGMultiMapStateFunc rGMultiMapStateFunc, int i10, C5779b c5779b, Bundle bundle, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c5779b = null;
        }
        if ((i11 & 4) != 0) {
            bundle = null;
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        rGMultiMapStateFunc.m28121a(i10, c5779b, bundle, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m28121a(int i10, C5779b c5779b, Bundle bundle, boolean z10) {
        this.f27703o = i10;
        this.f27704p = c5779b;
        m28117v();
        if (z10) {
            C5771a c5771a = this.f27701m;
            EnumC5770b value = this.f27699k.getValue();
            if (value == null) {
                value = EnumC5770b.D2;
            }
            value.getClass();
            c5771a.m28147a(i10, value, c5779b, bundle);
            C5772b c5772b = this.f27700l;
            EnumC5770b value2 = this.f27699k.getValue();
            if (value2 == null) {
                value2 = EnumC5770b.D2;
            }
            value2.getClass();
            c5772b.m28170a(i10, value2, c5779b, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28102a(RGMultiMapStateFunc rGMultiMapStateFunc, boolean z10, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        rGMultiMapStateFunc.m28124a(z10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m28124a(boolean z10, Bundle bundle) {
        this.f27701m.m28151a(z10);
        this.f27700l.m28172a(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28103a(C5778a c5778a, RGMultiMapStateFunc rGMultiMapStateFunc, C5782e c5782e, ValueAnimator valueAnimator) {
        InterfaceC5776a interfaceC5776aM28200b;
        c5778a.getClass();
        rGMultiMapStateFunc.getClass();
        c5782e.getClass();
        valueAnimator.getClass();
        if (!(valueAnimator.getAnimatedValue() instanceof Float) || (interfaceC5776aM28200b = c5778a.m28200b()) == null) {
            return;
        }
        EnumC5770b value = rGMultiMapStateFunc.f27699k.getValue();
        if (value == null) {
            value = EnumC5770b.D2;
        }
        value.getClass();
        EnumC5770b enumC5770bM28215f = c5782e.m28215f();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            interfaceC5776aM28200b.m28194a(value, enumC5770bM28215f, ((Float) animatedValue).floatValue());
        } else {
            C3582i.m15514a("null cannot be cast to non-null type kotlin.Float");
        }
    }
}
