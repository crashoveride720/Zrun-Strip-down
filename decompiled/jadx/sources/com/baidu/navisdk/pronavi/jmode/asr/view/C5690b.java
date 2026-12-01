package com.baidu.navisdk.pronavi.jmode.asr.view;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.C2563r;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4747a;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6756c;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6759f;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.EnumC6760g;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5459b;
import com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5685a;
import com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import to.C18912h;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5690b implements InterfaceC5708a {

    /* JADX INFO: renamed from: l */
    public static final a f27465l = new a(null);

    /* JADX INFO: renamed from: m */
    private static final String f27466m = "XDMan";

    /* JADX INFO: renamed from: a */
    private final C5978b f27467a;

    /* JADX INFO: renamed from: b */
    private final LifecycleOwner f27468b;

    /* JADX INFO: renamed from: c */
    private LottieAnimationView f27469c;

    /* JADX INFO: renamed from: d */
    private LottieAnimationView f27470d;

    /* JADX INFO: renamed from: e */
    private LottieAnimationView f27471e;

    /* JADX INFO: renamed from: f */
    private LottieAnimationView f27472f;

    /* JADX INFO: renamed from: g */
    private LottieAnimationView f27473g;

    /* JADX INFO: renamed from: h */
    private ImageView f27474h;

    /* JADX INFO: renamed from: i */
    private View f27475i;

    /* JADX INFO: renamed from: j */
    private int f27476j;

    /* JADX INFO: renamed from: k */
    private final View.OnLayoutChangeListener f27477k;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.b$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27478a;

        static {
            int[] iArr = new int[EnumC6760g.values().length];
            iArr[EnumC6760g.START.ordinal()] = 1;
            iArr[EnumC6760g.RELISTEN.ordinal()] = 2;
            iArr[EnumC6760g.LISTEN.ordinal()] = 3;
            iArr[EnumC6760g.RECOGNIZE.ordinal()] = 4;
            iArr[EnumC6760g.PLAY.ordinal()] = 5;
            iArr[EnumC6760g.MUTIPLY_PLAY.ordinal()] = 6;
            iArr[EnumC6760g.REJECT.ordinal()] = 7;
            f27478a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.b$c */
    public static final class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5690b.f27465l.m27777a(), "onAnimationCancel: ");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4747a<C6759f> c4747aM26402c;
            C6759f value;
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5690b.f27465l.m27777a(), "onAnimationEnd: ");
            }
            C5459b c5459b = (C5459b) C5690b.this.m27776e().m25968b(C5459b.class);
            if (c5459b == null || (c4747aM26402c = c5459b.m26402c()) == null || (value = c4747aM26402c.getValue()) == null) {
                return;
            }
            C5690b c5690b = C5690b.this;
            if (value.m34055d() == EnumC6760g.START) {
                C5690b.m27755a(c5690b, value, false, false, 4, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5690b.f27465l.m27777a(), "onAnimationRepeat: ");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5690b.f27465l.m27777a(), "onAnimationStart: ");
            }
        }
    }

    public C5690b(C5978b c5978b, LifecycleOwner lifecycleOwner) {
        c5978b.getClass();
        lifecycleOwner.getClass();
        this.f27467a = c5978b;
        this.f27468b = lifecycleOwner;
        this.f27477k = new View.OnLayoutChangeListener() { // from class: com.baidu.navisdk.pronavi.jmode.asr.view.h
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                C5690b.m27753a(this.f27506a, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    private final boolean m27759b(C6759f c6759f) {
        if (c6759f.m34055d() != EnumC6760g.FINISH) {
            return false;
        }
        m27750a(this.f27469c);
        m27750a(this.f27470d);
        m27750a(this.f27472f);
        m27750a(this.f27471e);
        m27750a(this.f27473g);
        C2563r.m10892i(this.f27467a.mo20774a());
        return true;
    }

    /* JADX INFO: renamed from: g */
    private final void m27763g() {
        C4747a<C6759f> c4747aM26402c;
        AbstractC1063x<Boolean> abstractC1063xM34019e;
        C6756c c6756c = (C6756c) this.f27467a.mo25969c(C6756c.class);
        if (c6756c != null && (abstractC1063xM34019e = c6756c.m34019e()) != null) {
            abstractC1063xM34019e.observe(this.f27468b, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.asr.view.i
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5690b.m27756a(this.f27507a, (Boolean) obj);
                }
            });
        }
        C5459b c5459b = (C5459b) this.f27467a.m25968b(C5459b.class);
        if (c5459b == null || (c4747aM26402c = c5459b.m26402c()) == null) {
            return;
        }
        c4747aM26402c.observe(this.f27468b, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.asr.view.j
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5690b.m27754a(this.f27508a, (C6759f) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m27771a(C6759f c6759f, boolean z10, boolean z11) {
        AbstractC1063x<Boolean> abstractC1063xM34019e;
        c6759f.getClass();
        if (m27759b(c6759f)) {
            return;
        }
        C5691c.a aVar = C5691c.f27480f;
        C6756c c6756c = (C6756c) this.f27467a.mo25969c(C6756c.class);
        C5691c c5691cM27810a = aVar.m27810a(c6759f, z10, (c6756c == null || (abstractC1063xM34019e = c6756c.m34019e()) == null) ? false : C15526s.m79938b(abstractC1063xM34019e.getValue(), Boolean.TRUE));
        if (!z10 || c5691cM27810a.m27794b() == null) {
            LottieAnimationView lottieAnimationView = this.f27469c;
            if (lottieAnimationView != null) {
                lottieAnimationView.setRepeatCount(-1);
            }
            m27751a(this.f27469c, c5691cM27810a.m27796c());
            LottieAnimationView lottieAnimationView2 = this.f27470d;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setRepeatCount(-1);
            }
            m27751a(this.f27470d, c5691cM27810a.m27798d());
        } else {
            LottieAnimationView lottieAnimationView3 = this.f27471e;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setRepeatCount(0);
            }
            m27752a(this.f27471e, c5691cM27810a.m27794b(), true);
            LottieAnimationView lottieAnimationView4 = this.f27469c;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setRepeatCount(0);
            }
            m27751a(this.f27469c, c5691cM27810a.m27796c());
            m27750a(this.f27470d);
            m27750a(this.f27472f);
        }
        LottieAnimationView lottieAnimationView5 = this.f27473g;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setRepeatCount(-1);
        }
        m27751a(this.f27473g, c5691cM27810a.m27792a());
        if (z11) {
            LottieAnimationView lottieAnimationView6 = this.f27472f;
            if (lottieAnimationView6 != null) {
                lottieAnimationView6.setRepeatCount(-1);
            }
            LottieAnimationView lottieAnimationView7 = this.f27472f;
            Float fValueOf = lottieAnimationView7 != null ? Float.valueOf(lottieAnimationView7.getSpeed()) : null;
            LottieAnimationView lottieAnimationView8 = this.f27472f;
            if (lottieAnimationView8 != null) {
                lottieAnimationView8.setSpeed(c6759f.m34055d() == EnumC6760g.PLAY ? 1.0f : -1.0f);
            }
            LottieAnimationView lottieAnimationView9 = this.f27472f;
            C5691c.b bVarM27800e = c5691cM27810a.m27800e();
            LottieAnimationView lottieAnimationView10 = this.f27472f;
            m27752a(lottieAnimationView9, bVarM27800e, !C15526s.m79937a(fValueOf, lottieAnimationView10 != null ? Float.valueOf(lottieAnimationView10.getSpeed()) : null));
            ImageView imageView = this.f27474h;
            if (imageView != null) {
                switch (b.f27478a[c6759f.m34055d().ordinal()]) {
                    case 1:
                        imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_xd_is_listen));
                        break;
                    case 2:
                        imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_xd_is_listen));
                        break;
                    case 3:
                        imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_xd_is_listen));
                        break;
                    case 4:
                        imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_xd_is_think));
                        break;
                    case 5:
                        imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_xd_is_talk));
                        break;
                    case 6:
                        imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_xd_is_listen));
                        break;
                    case 7:
                        imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_xd_is_reject));
                        break;
                }
                imageView.setVisibility(0);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: d */
    public void mo27775d() {
        m27750a(this.f27472f);
        ImageView imageView = this.f27474h;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    /* JADX INFO: renamed from: e */
    public final C5978b m27776e() {
        return this.f27467a;
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    public void onPause() {
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    public void onResume() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m27777a() {
            return C5690b.f27466m;
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: c */
    public void mo27774c() {
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: b */
    public void mo27773b() {
        View view = this.f27475i;
        if (view == null) {
            C15526s.m79949m("mRootView");
            view = null;
        }
        view.removeOnLayoutChangeListener(this.f27477k);
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: a */
    public void mo27766a(int i10) {
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: a */
    public void mo27767a(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: a */
    public void mo27768a(View.OnClickListener onClickListener) {
        onClickListener.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: a */
    public void mo27769a(InterfaceC5685a interfaceC5685a) {
        interfaceC5685a.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: a */
    public void mo27770a(C6759f c6759f) {
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: a */
    public void mo27772a(String str) {
        str.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: a */
    public View mo27764a(Context context) {
        context.getClass();
        View viewM37781a = C7080b.m37781a(context, C4662R.layout.bnav_layout_xdman);
        viewM37781a.getClass();
        this.f27475i = viewM37781a;
        if (viewM37781a == null) {
            C15526s.m79949m("mRootView");
            viewM37781a = null;
        }
        this.f27469c = (LottieAnimationView) viewM37781a.findViewById(C4662R.id.man);
        View view = this.f27475i;
        if (view == null) {
            C15526s.m79949m("mRootView");
            view = null;
        }
        this.f27470d = (LottieAnimationView) view.findViewById(C4662R.id.manBg);
        View view2 = this.f27475i;
        if (view2 == null) {
            C15526s.m79949m("mRootView");
            view2 = null;
        }
        this.f27471e = (LottieAnimationView) view2.findViewById(C4662R.id.enter);
        View view3 = this.f27475i;
        if (view3 == null) {
            C15526s.m79949m("mRootView");
            view3 = null;
        }
        this.f27472f = (LottieAnimationView) view3.findViewById(C4662R.id.wave);
        View view4 = this.f27475i;
        if (view4 == null) {
            C15526s.m79949m("mRootView");
            view4 = null;
        }
        this.f27473g = (LottieAnimationView) view4.findViewById(C4662R.id.ball);
        View view5 = this.f27475i;
        if (view5 == null) {
            C15526s.m79949m("mRootView");
            view5 = null;
        }
        this.f27474h = (ImageView) view5.findViewById(C4662R.id.bottomTv);
        LottieAnimationView lottieAnimationView = this.f27469c;
        if (lottieAnimationView != null) {
            lottieAnimationView.m10696i(new c());
        }
        View view6 = this.f27475i;
        if (view6 == null) {
            C15526s.m79949m("mRootView");
            view6 = null;
        }
        view6.addOnLayoutChangeListener(this.f27477k);
        m27763g();
        View view7 = this.f27475i;
        if (view7 != null) {
            return view7;
        }
        C15526s.m79949m("mRootView");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27753a(C5690b c5690b, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        c5690b.getClass();
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f27466m, "mLayoutSizeChangeLis: " + i10 + ", " + i11 + ", " + i12 + ", " + i13);
        }
        c5690b.m27748a(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: a */
    private final void m27748a(int i10, int i11, int i12, int i13) {
        int i14;
        if ((i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) || this.f27476j == (i14 = i12 - i10)) {
            return;
        }
        int iM91896h = C18912h.m91896h(C18912h.m91896h(i14, 1125), C7080b.m37804d(C4662R.dimen.navi_dimens_375dp));
        LottieAnimationView lottieAnimationView = this.f27469c;
        if (lottieAnimationView != null) {
            m27749a(lottieAnimationView, iM91896h);
            LottieAnimationView lottieAnimationView2 = this.f27470d;
            if (lottieAnimationView2 != null) {
                m27749a(lottieAnimationView2, iM91896h);
                LottieAnimationView lottieAnimationView3 = this.f27471e;
                if (lottieAnimationView3 != null) {
                    m27749a(lottieAnimationView3, iM91896h);
                    LottieAnimationView lottieAnimationView4 = this.f27472f;
                    if (lottieAnimationView4 != null) {
                        m27749a(lottieAnimationView4, iM91896h);
                        int i15 = (iM91896h * 87) / 1125;
                        int i16 = (iM91896h * 135) / 1125;
                        ImageView imageView = this.f27474h;
                        if (imageView != null) {
                            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                            if (layoutParams != null) {
                                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                layoutParams2.leftMargin = i15;
                                layoutParams2.topMargin = i16;
                                layoutParams2.width = i16 * 2;
                                this.f27476j = i14;
                            } else {
                                layoutParams = null;
                            }
                            imageView.setLayoutParams(layoutParams);
                            return;
                        }
                        return;
                    }
                    C3582i.m15514a("null cannot be cast to non-null type android.view.View");
                    return;
                }
                C3582i.m15514a("null cannot be cast to non-null type android.view.View");
                return;
            }
            C3582i.m15514a("null cannot be cast to non-null type android.view.View");
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type android.view.View");
    }

    /* JADX INFO: renamed from: a */
    private final void m27749a(View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i10;
        } else {
            layoutParams = null;
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27756a(C5690b c5690b, Boolean bool) {
        c5690b.getClass();
        bool.getClass();
        c5690b.m27757a(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27754a(C5690b c5690b, C6759f c6759f) {
        c5690b.getClass();
        c6759f.getClass();
        m27755a(c5690b, c6759f, true, false, 4, null);
    }

    /* JADX INFO: renamed from: a */
    private final void m27757a(boolean z10) {
        C4747a<C6759f> c4747aM26402c;
        C5459b c5459b = (C5459b) this.f27467a.m25968b(C5459b.class);
        C6759f value = (c5459b == null || (c4747aM26402c = c5459b.m26402c()) == null) ? null : c4747aM26402c.getValue();
        C5691c.a aVar = C5691c.f27480f;
        C5691c c5691cM27810a = aVar.m27810a(value, false, z10);
        LottieAnimationView lottieAnimationView = this.f27472f;
        if (lottieAnimationView != null) {
            lottieAnimationView.setRepeatCount(-1);
        }
        LottieAnimationView lottieAnimationView2 = this.f27472f;
        Float fValueOf = lottieAnimationView2 != null ? Float.valueOf(lottieAnimationView2.getSpeed()) : null;
        LottieAnimationView lottieAnimationView3 = this.f27472f;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setSpeed((value != null ? value.m34055d() : null) == EnumC6760g.PLAY ? 1.0f : -1.0f);
        }
        LottieAnimationView lottieAnimationView4 = this.f27472f;
        C5691c.b bVarM27800e = c5691cM27810a.m27800e();
        LottieAnimationView lottieAnimationView5 = this.f27472f;
        m27752a(lottieAnimationView4, bVarM27800e, !C15526s.m79937a(fValueOf, lottieAnimationView5 != null ? Float.valueOf(lottieAnimationView5.getSpeed()) : null));
        LottieAnimationView lottieAnimationView6 = this.f27473g;
        if (lottieAnimationView6 != null) {
            lottieAnimationView6.setRepeatCount(-1);
        }
        m27751a(this.f27473g, c5691cM27810a.m27792a());
        LottieAnimationView lottieAnimationView7 = this.f27471e;
        if (lottieAnimationView7 != null) {
            lottieAnimationView7.setRepeatCount(1);
        }
        m27751a(this.f27471e, aVar.m27811a(z10).m27794b());
        if (C4338e.m19198E().m19259t()) {
            return;
        }
        if (!z10) {
            if ((value != null ? value.m34055d() : null) == EnumC6760g.INVALID) {
                m27771a(new C6759f(EnumC6760g.FINISH, null, null, null, 0, null, 62, null), false, false);
                return;
            }
        }
        m27771a(new C6759f(EnumC6760g.PLAY, null, null, null, 0, null, 62, null), false, false);
    }

    /* JADX INFO: renamed from: a */
    private final void m27751a(LottieAnimationView lottieAnimationView, C5691c.b bVar) {
        m27752a(lottieAnimationView, bVar, false);
    }

    /* JADX INFO: renamed from: a */
    private final void m27752a(LottieAnimationView lottieAnimationView, C5691c.b bVar, boolean z10) {
        Object tag;
        if (bVar != null) {
            if (!z10) {
                if (TextUtils.equals((lottieAnimationView == null || (tag = lottieAnimationView.getTag()) == null) ? null : tag.toString(), bVar.m27825a())) {
                    return;
                }
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.m10698k();
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.clearAnimation();
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageResource(0);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageAssetsFolder(bVar.m27826b());
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation(bVar.m27825a());
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.m10707t();
            }
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setTag(bVar.m27825a());
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m27750a(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.m10710w("{}", null);
            lottieAnimationView.m10698k();
            lottieAnimationView.clearAnimation();
            lottieAnimationView.setImageResource(0);
            lottieAnimationView.setTag(null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m27755a(C5690b c5690b, C6759f c6759f, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        c5690b.m27771a(c6759f, z10, z11);
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a
    /* JADX INFO: renamed from: a */
    public void mo27765a() {
    }
}
