package com.baidu.navisdk.p159ui.flip;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public final class BNSectorFlipView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private AbstractC6704a<? extends AbstractC6706c> f31685a;

    /* JADX INFO: renamed from: b */
    private AbstractC6706c f31686b;

    /* JADX INFO: renamed from: c */
    private AbstractC6706c f31687c;

    /* JADX INFO: renamed from: d */
    private AbstractC6706c f31688d;

    /* JADX INFO: renamed from: e */
    private AbstractC6706c f31689e;

    /* JADX INFO: renamed from: f */
    private long f31690f;

    /* JADX INFO: renamed from: g */
    private long f31691g;

    /* JADX INFO: renamed from: h */
    private Runnable f31692h;

    /* JADX INFO: renamed from: i */
    private C6708a f31693i;

    /* JADX INFO: renamed from: j */
    private C6708a f31694j;

    /* JADX INFO: renamed from: k */
    private Animation.AnimationListener f31695k;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.flip.BNSectorFlipView$a */
    public static abstract class AbstractC6704a<VH extends AbstractC6706c> {
        /* JADX INFO: renamed from: a */
        public abstract int mo23786a();

        /* JADX INFO: renamed from: a */
        public abstract VH mo23790a(ViewGroup viewGroup);

        /* JADX INFO: renamed from: a */
        public abstract boolean mo23787a(AbstractC6706c abstractC6706c);

        /* JADX INFO: renamed from: b */
        public abstract void mo23788b(AbstractC6706c abstractC6706c);

        /* JADX INFO: renamed from: c */
        public abstract void mo23789c(AbstractC6706c abstractC6706c);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.flip.BNSectorFlipView$c */
    public static abstract class AbstractC6706c {

        /* JADX INFO: renamed from: a */
        private final View f31696a;

        public AbstractC6706c(View view) {
            view.getClass();
            this.f31696a = view;
        }

        /* JADX INFO: renamed from: a */
        public final View m33747a() {
            return this.f31696a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.flip.BNSectorFlipView$d */
    public static final class AnimationAnimationListenerC6707d implements Animation.AnimationListener {
        public AnimationAnimationListenerC6707d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            View viewM33747a;
            if (BNSectorFlipView.this.f31694j == null) {
                return;
            }
            AbstractC6706c abstractC6706c = BNSectorFlipView.this.f31689e;
            View viewM33747a2 = abstractC6706c != null ? abstractC6706c.m33747a() : null;
            if (viewM33747a2 != null) {
                viewM33747a2.setVisibility(8);
            }
            AbstractC6706c abstractC6706c2 = BNSectorFlipView.this.f31688d;
            if (abstractC6706c2 != null && (viewM33747a = abstractC6706c2.m33747a()) != null) {
                viewM33747a.startAnimation(BNSectorFlipView.this.f31694j);
            }
            AbstractC6706c abstractC6706c3 = BNSectorFlipView.this.f31688d;
            View viewM33747a3 = abstractC6706c3 != null ? abstractC6706c3.m33747a() : null;
            if (viewM33747a3 != null) {
                viewM33747a3.setVisibility(0);
            }
            if (BNSectorFlipView.this.f31689e != null) {
                AbstractC6704a abstractC6704a = BNSectorFlipView.this.f31685a;
                abstractC6704a.getClass();
                AbstractC6706c abstractC6706c4 = BNSectorFlipView.this.f31689e;
                abstractC6706c4.getClass();
                abstractC6704a.mo23789c(abstractC6706c4);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    static {
        new C6705b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNSectorFlipView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f31690f = 3000L;
        this.f31691g = 500L;
        m33734a(context);
    }

    /* JADX INFO: renamed from: d */
    private final void m33739d() {
        View viewM33747a;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSectorFlipView", "startFlipAnimationV2");
        }
        AbstractC6706c abstractC6706c = this.f31686b;
        AbstractC6706c abstractC6706c2 = null;
        if (abstractC6706c == null) {
            C15526s.m79949m("mViewHolder1");
            abstractC6706c = null;
        }
        if (abstractC6706c.m33747a().getVisibility() == 8) {
            AbstractC6706c abstractC6706c3 = this.f31687c;
            if (abstractC6706c3 == null) {
                C15526s.m79949m("mViewHolder2");
                abstractC6706c3 = null;
            }
            this.f31689e = abstractC6706c3;
            AbstractC6706c abstractC6706c4 = this.f31686b;
            if (abstractC6706c4 == null) {
                C15526s.m79949m("mViewHolder1");
            } else {
                abstractC6706c2 = abstractC6706c4;
            }
            this.f31688d = abstractC6706c2;
        } else {
            AbstractC6706c abstractC6706c5 = this.f31686b;
            if (abstractC6706c5 == null) {
                C15526s.m79949m("mViewHolder1");
                abstractC6706c5 = null;
            }
            this.f31689e = abstractC6706c5;
            AbstractC6706c abstractC6706c6 = this.f31687c;
            if (abstractC6706c6 == null) {
                C15526s.m79949m("mViewHolder2");
            } else {
                abstractC6706c2 = abstractC6706c6;
            }
            this.f31688d = abstractC6706c2;
        }
        if (this.f31693i == null) {
            C6708a c6708a = new C6708a(true, LlmConfig.TEMPERATURE_MIN, 90.0f);
            this.f31693i = c6708a;
            c6708a.setDuration(this.f31691g);
            C6708a c6708a2 = this.f31693i;
            if (c6708a2 != null) {
                c6708a2.setInterpolator(new AccelerateInterpolator());
            }
        }
        if (this.f31694j == null) {
            C6708a c6708a3 = new C6708a(true, -90.0f, LlmConfig.TEMPERATURE_MIN);
            this.f31694j = c6708a3;
            c6708a3.setDuration(this.f31691g);
            C6708a c6708a4 = this.f31694j;
            if (c6708a4 != null) {
                c6708a4.setInterpolator(new DecelerateInterpolator());
            }
        }
        if (this.f31695k == null) {
            this.f31695k = new AnimationAnimationListenerC6707d();
        }
        C6708a c6708a5 = this.f31693i;
        if (c6708a5 != null) {
            c6708a5.setAnimationListener(this.f31695k);
        }
        AbstractC6706c abstractC6706c7 = this.f31689e;
        if (abstractC6706c7 != null && (viewM33747a = abstractC6706c7.m33747a()) != null) {
            viewM33747a.startAnimation(this.f31693i);
        }
        Runnable runnable = this.f31692h;
        if (runnable != null) {
            postDelayed(runnable, this.f31690f);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m33740e() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSectorFlipView", "stopFlipAnimation");
        }
        if (this.f31686b == null) {
            C15526s.m79949m("mViewHolder1");
        }
        AbstractC6706c abstractC6706c = this.f31686b;
        if (abstractC6706c == null) {
            C15526s.m79949m("mViewHolder1");
            abstractC6706c = null;
        }
        abstractC6706c.m33747a().clearAnimation();
        if (this.f31687c == null) {
            C15526s.m79949m("mViewHolder2");
        }
        AbstractC6706c abstractC6706c2 = this.f31687c;
        if (abstractC6706c2 == null) {
            C15526s.m79949m("mViewHolder2");
            abstractC6706c2 = null;
        }
        abstractC6706c2.m33747a().clearAnimation();
        AbstractC6706c abstractC6706c3 = this.f31688d;
        if (abstractC6706c3 != null) {
            View viewM33747a = abstractC6706c3.m33747a();
            if (viewM33747a != null) {
                viewM33747a.setVisibility(0);
            }
            AbstractC6706c abstractC6706c4 = this.f31688d;
            View viewM33747a2 = abstractC6706c4 != null ? abstractC6706c4.m33747a() : null;
            if (viewM33747a2 != null) {
                viewM33747a2.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            }
        }
        AbstractC6706c abstractC6706c5 = this.f31689e;
        if (abstractC6706c5 != null) {
            View viewM33747a3 = abstractC6706c5.m33747a();
            if (viewM33747a3 != null) {
                viewM33747a3.setVisibility(8);
            }
            AbstractC6706c abstractC6706c6 = this.f31689e;
            View viewM33747a4 = abstractC6706c6 != null ? abstractC6706c6.m33747a() : null;
            if (viewM33747a4 != null) {
                viewM33747a4.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            }
        }
        this.f31695k = null;
        this.f31694j = null;
        this.f31693i = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033 A[PHI: r0
      0x0033: PHI (r0v6 com.baidu.navisdk.ui.flip.BNSectorFlipView$c) = (r0v5 com.baidu.navisdk.ui.flip.BNSectorFlipView$c), (r0v8 com.baidu.navisdk.ui.flip.BNSectorFlipView$c) binds: [B:15:0x0037, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final void m33743a() {
        AbstractC6706c abstractC6706c;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSectorFlipView", "showDefault");
        }
        m33740e();
        AbstractC6706c abstractC6706c2 = this.f31686b;
        AbstractC6706c abstractC6706c3 = null;
        if (abstractC6706c2 == null) {
            C15526s.m79949m("mViewHolder1");
            abstractC6706c2 = null;
        }
        if (abstractC6706c2.m33747a().getVisibility() == 8) {
            abstractC6706c = this.f31687c;
            if (abstractC6706c == null) {
                C15526s.m79949m("mViewHolder2");
            } else {
                abstractC6706c3 = abstractC6706c;
            }
        } else {
            abstractC6706c = this.f31686b;
            if (abstractC6706c == null) {
                C15526s.m79949m("mViewHolder1");
            } else {
                abstractC6706c3 = abstractC6706c;
            }
        }
        AbstractC6704a<? extends AbstractC6706c> abstractC6704a = this.f31685a;
        if (abstractC6704a != null) {
            abstractC6704a.mo23788b(abstractC6706c3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m33745b() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSectorFlipView", "startFlip");
        }
        AbstractC6704a<? extends AbstractC6706c> abstractC6704a = this.f31685a;
        if (abstractC6704a == null) {
            C16412h0.m82600a("mAdapter == null");
            return;
        }
        AbstractC6706c abstractC6706c = this.f31686b;
        AbstractC6706c abstractC6706c2 = null;
        if (abstractC6706c == null) {
            C15526s.m79949m("mViewHolder1");
            abstractC6706c = null;
        }
        if (!abstractC6704a.mo23787a(abstractC6706c)) {
            AbstractC6704a<? extends AbstractC6706c> abstractC6704a2 = this.f31685a;
            abstractC6704a2.getClass();
            AbstractC6706c abstractC6706c3 = this.f31686b;
            if (abstractC6706c3 == null) {
                C15526s.m79949m("mViewHolder1");
                abstractC6706c3 = null;
            }
            abstractC6704a2.mo23789c(abstractC6706c3);
        }
        AbstractC6704a<? extends AbstractC6706c> abstractC6704a3 = this.f31685a;
        abstractC6704a3.getClass();
        AbstractC6706c abstractC6706c4 = this.f31687c;
        if (abstractC6706c4 == null) {
            C15526s.m79949m("mViewHolder2");
            abstractC6706c4 = null;
        }
        if (!abstractC6704a3.mo23787a(abstractC6706c4)) {
            AbstractC6704a<? extends AbstractC6706c> abstractC6704a4 = this.f31685a;
            abstractC6704a4.getClass();
            AbstractC6706c abstractC6706c5 = this.f31687c;
            if (abstractC6706c5 == null) {
                C15526s.m79949m("mViewHolder2");
            } else {
                abstractC6706c2 = abstractC6706c5;
            }
            abstractC6704a4.mo23789c(abstractC6706c2);
        }
        Runnable runnable = this.f31692h;
        if (runnable == null) {
            this.f31692h = new Runnable() { // from class: com.baidu.navisdk.ui.flip.b
                @Override // java.lang.Runnable
                public final void run() {
                    BNSectorFlipView.m33741e(this.f31704a);
                }
            };
        } else {
            boolean zRemoveCallbacks = removeCallbacks(runnable);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSectorFlipView", "startFlip remove result: " + zRemoveCallbacks);
            }
        }
        postDelayed(this.f31692h, this.f31690f);
    }

    /* JADX INFO: renamed from: c */
    public final void m33746c() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSectorFlipView", "stopFlip");
        }
        Runnable runnable = this.f31692h;
        if (runnable != null) {
            this.f31692h = null;
            boolean zRemoveCallbacks = removeCallbacks(runnable);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSectorFlipView", "stopFlip result " + zRemoveCallbacks);
            }
        }
        m33740e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSectorFlipView", "onAttachedToWindow");
        }
        AbstractC6704a<? extends AbstractC6706c> abstractC6704a = this.f31685a;
        if ((abstractC6704a != null ? abstractC6704a.mo23786a() : 0) > 0) {
            m33745b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSectorFlipView", "onDetachedFromWindow");
        }
        m33746c();
    }

    public final void setAdapter(AbstractC6704a<? extends AbstractC6706c> abstractC6704a) {
        abstractC6704a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSectorFlipView", "setAdapter");
        }
        if (this.f31685a == null) {
            removeAllViews();
        }
        this.f31685a = abstractC6704a;
        if (abstractC6704a == null) {
            return;
        }
        this.f31686b = abstractC6704a.mo23790a(this);
        AbstractC6704a<? extends AbstractC6706c> abstractC6704a2 = this.f31685a;
        abstractC6704a2.getClass();
        AbstractC6706c abstractC6706cMo23790a = abstractC6704a2.mo23790a(this);
        this.f31687c = abstractC6706cMo23790a;
        AbstractC6706c abstractC6706c = null;
        if (abstractC6706cMo23790a == null) {
            C15526s.m79949m("mViewHolder2");
            abstractC6706cMo23790a = null;
        }
        addView(abstractC6706cMo23790a.m33747a());
        AbstractC6706c abstractC6706c2 = this.f31687c;
        if (abstractC6706c2 == null) {
            C15526s.m79949m("mViewHolder2");
            abstractC6706c2 = null;
        }
        abstractC6706c2.m33747a().setVisibility(8);
        AbstractC6706c abstractC6706c3 = this.f31686b;
        if (abstractC6706c3 == null) {
            C15526s.m79949m("mViewHolder1");
            abstractC6706c3 = null;
        }
        addView(abstractC6706c3.m33747a());
        AbstractC6706c abstractC6706c4 = this.f31686b;
        if (abstractC6706c4 == null) {
            C15526s.m79949m("mViewHolder1");
        } else {
            abstractC6706c = abstractC6706c4;
        }
        abstractC6706c.m33747a().setVisibility(0);
    }

    public final void setTime(long j10) {
        m33735a(this, j10, 0L, 2, null);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.flip.BNSectorFlipView$b */
    public static final class C6705b {
        public /* synthetic */ C6705b(C15509j c15509j) {
            this();
        }

        private C6705b() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNSectorFlipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ BNSectorFlipView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNSectorFlipView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNSectorFlipView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        this.f31690f = 3000L;
        this.f31691g = 500L;
        m33734a(context);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m33735a(BNSectorFlipView bNSectorFlipView, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 3000;
        }
        if ((i10 & 2) != 0) {
            j11 = 500;
        }
        bNSectorFlipView.m33744a(j10, j11);
    }

    /* JADX INFO: renamed from: a */
    public final void m33744a(long j10, long j11) {
        this.f31690f = j10;
        this.f31691g = j11;
    }

    /* JADX INFO: renamed from: a */
    private final void m33734a(Context context) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m33741e(BNSectorFlipView bNSectorFlipView) {
        bNSectorFlipView.getClass();
        bNSectorFlipView.m33739d();
    }
}
