package com.baidu.navisdk.p159ui.alphaanim;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.baidu.navisdk.p159ui.widget.BNVisibleListenTextView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes3.dex */
public final class BNTextViewFadeInOut {

    /* JADX INFO: renamed from: a */
    private final Context f31365a;

    /* JADX INFO: renamed from: b */
    private boolean f31366b;

    /* JADX INFO: renamed from: c */
    private int f31367c;

    /* JADX INFO: renamed from: d */
    private long f31368d;

    /* JADX INFO: renamed from: e */
    private final ArrayList<CharSequence> f31369e;

    /* JADX INFO: renamed from: f */
    private C6645a f31370f;

    /* JADX INFO: renamed from: g */
    private boolean f31371g;

    /* JADX INFO: renamed from: h */
    private boolean f31372h;

    /* JADX INFO: renamed from: i */
    private boolean f31373i;

    /* JADX INFO: renamed from: j */
    private boolean f31374j;

    /* JADX INFO: renamed from: k */
    private boolean f31375k;

    /* JADX INFO: renamed from: l */
    private ViewGroup f31376l;

    /* JADX INFO: renamed from: m */
    private BNVisibleListenTextView f31377m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC20227i f31378n;

    /* JADX INFO: renamed from: o */
    private final BroadcastReceiver f31379o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC20227i f31380p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f31381q;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$b */
    public static final class AnimationAnimationListenerC6640b implements Animation.AnimationListener {
        public AnimationAnimationListenerC6640b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "textAnimationHelper show end");
            }
            BNTextViewFadeInOut bNTextViewFadeInOut = BNTextViewFadeInOut.this;
            bNTextViewFadeInOut.m33354a(bNTextViewFadeInOut.m33356b());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "textAnimationHelper show start");
            }
            BNTextViewFadeInOut bNTextViewFadeInOut = BNTextViewFadeInOut.this;
            bNTextViewFadeInOut.m33354a(bNTextViewFadeInOut.m33356b());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$c */
    public static final class AnimationAnimationListenerC6641c implements Animation.AnimationListener {
        public AnimationAnimationListenerC6641c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "textAnimationHelper hide end");
            }
            C6645a c6645a = BNTextViewFadeInOut.this.f31370f;
            if (c6645a != null) {
                c6645a.m33392d();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "textAnimationHelper hide start");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$d */
    public static final class C6642d extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$d$a */
        public static final class a implements BNVisibleListenTextView.VisibleListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BNTextViewFadeInOut f31385a;

            public a(BNTextViewFadeInOut bNTextViewFadeInOut) {
                this.f31385a = bNTextViewFadeInOut;
            }

            @Override // com.baidu.navisdk.ui.widget.BNVisibleListenTextView.VisibleListener
            public void onVisibilityChanged(View view, int i10) {
                BNVisibleListenTextView.VisibleListener.DefaultImpls.onVisibilityChanged(this, view, i10);
            }

            @Override // com.baidu.navisdk.ui.widget.BNVisibleListenTextView.VisibleListener
            public void onWindowVisibilityChanged(int i10) {
                BNVisibleListenTextView.VisibleListener.DefaultImpls.onWindowVisibilityChanged(this, i10);
                this.f31385a.m33350a(i10);
            }
        }

        public C6642d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(BNTextViewFadeInOut.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$e */
    public static final class C6643e extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$e$a */
        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BNTextViewFadeInOut f31387a;

            public a(BNTextViewFadeInOut bNTextViewFadeInOut) {
                this.f31387a = bNTextViewFadeInOut;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                view.getClass();
                this.f31387a.m33373h();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                view.getClass();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNTextViewFadeInOut", ":onViewDetachedFromWindow ");
                }
                this.f31387a.m33375i();
            }
        }

        public C6643e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(BNTextViewFadeInOut.this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$f */
    public static final class C6644f extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$f$a */
        public static final class a extends AbstractRunnableC7425b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BNTextViewFadeInOut f31389a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BNTextViewFadeInOut bNTextViewFadeInOut) {
                super("BNTextViewFadeInOut");
                this.f31389a = bNTextViewFadeInOut;
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                if (this.f31389a.f31373i) {
                    this.f31389a.f31367c++;
                    if (this.f31389a.f31367c >= this.f31389a.f31369e.size()) {
                        this.f31389a.f31367c = 0;
                    }
                    this.f31389a.m33355a(true);
                    C7424a.m39134a(this, this.f31389a.f31368d);
                }
            }
        }

        public C6644f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(BNTextViewFadeInOut.this);
        }
    }

    static {
        new C6639a(null);
    }

    public BNTextViewFadeInOut(Context context) {
        context.getClass();
        this.f31365a = context;
        this.f31368d = 5000L;
        this.f31369e = new ArrayList<>();
        this.f31371g = true;
        this.f31372h = true;
        this.f31378n = C20228j.m95603a(new C6644f());
        this.f31379o = new BroadcastReceiver() { // from class: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                context2.getClass();
                intent.getClass();
                String action = intent.getAction();
                if (C15526s.m79938b("android.intent.action.SCREEN_OFF", action)) {
                    this.f31390a.f31372h = false;
                    this.f31390a.m33379l();
                } else if (C15526s.m79938b("android.intent.action.USER_PRESENT", action)) {
                    this.f31390a.f31372h = true;
                    this.f31390a.m33361b(false);
                }
            }
        };
        this.f31380p = C20228j.m95603a(new C6643e());
        this.f31381q = C20228j.m95603a(new C6642d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m33361b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTextViewFadeInOut", "updateRunning: " + z10);
        }
        boolean z11 = false;
        boolean z12 = this.f31375k && this.f31374j && this.f31372h;
        if (z10 && !this.f31371g) {
            z11 = true;
        }
        if (z12 != this.f31373i) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "updateRunning running: " + z12);
            }
            this.f31373i = z12;
            if (!z12) {
                C7424a.m39130a(m33368e());
            } else {
                m33355a(z11);
                C7424a.m39134a(m33368e(), this.f31368d);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final BNVisibleListenTextView.VisibleListener m33363c() {
        return (BNVisibleListenTextView.VisibleListener) this.f31381q.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final View.OnAttachStateChangeListener m33365d() {
        return (View.OnAttachStateChangeListener) this.f31380p.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final AbstractRunnableC7425b m33368e() {
        return (AbstractRunnableC7425b) this.f31378n.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final void m33370f() {
        if (this.f31366b || this.f31377m == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTextViewFadeInOut", "init: start");
        }
        this.f31366b = true;
        ViewGroup viewGroup = this.f31376l;
        if (viewGroup != null) {
            viewGroup.addOnAttachStateChangeListener(m33365d());
        }
        BNVisibleListenTextView bNVisibleListenTextView = this.f31377m;
        if (bNVisibleListenTextView != null) {
            bNVisibleListenTextView.setVisibleListener(m33363c());
        }
        if (this.f31377m == null || this.f31370f != null) {
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTextViewFadeInOut", "init: create");
        }
        ViewGroup viewGroup2 = this.f31376l;
        viewGroup2.getClass();
        BNVisibleListenTextView bNVisibleListenTextView2 = this.f31377m;
        bNVisibleListenTextView2.getClass();
        this.f31370f = new C6645a(viewGroup2, bNVisibleListenTextView2);
        m33371g();
        BNVisibleListenTextView bNVisibleListenTextView3 = this.f31377m;
        this.f31375k = bNVisibleListenTextView3 != null ? bNVisibleListenTextView3.isShown() : false;
    }

    /* JADX INFO: renamed from: g */
    private final void m33371g() {
        C6645a c6645a = this.f31370f;
        if (c6645a != null) {
            c6645a.m33390b(new AnimationAnimationListenerC6640b());
        }
        C6645a c6645a2 = this.f31370f;
        if (c6645a2 != null) {
            c6645a2.m33388a(new AnimationAnimationListenerC6641c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m33373h() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f31365a;
        if (i10 >= 33) {
            context.registerReceiver(this.f31379o, intentFilter, 4);
        } else {
            context.registerReceiver(this.f31379o, intentFilter);
        }
        m33377j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final void m33375i() {
        this.f31375k = false;
        try {
            this.f31365a.unregisterReceiver(this.f31379o);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "receiver not registed: error = " + e10.getMessage());
            }
        }
        m33379l();
    }

    /* JADX INFO: renamed from: j */
    private final void m33377j() {
        this.f31374j = true;
        m33379l();
    }

    /* JADX INFO: renamed from: k */
    private final void m33378k() {
        this.f31374j = false;
        m33379l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m33379l() {
        m33361b(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m33381a(ViewGroup viewGroup, BNVisibleListenTextView bNVisibleListenTextView) {
        viewGroup.getClass();
        bNVisibleListenTextView.getClass();
        if (C15526s.m79938b(viewGroup, this.f31376l) && C15526s.m79938b(bNVisibleListenTextView, this.f31377m)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "updateTextView: parentView or textView not change");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNTextViewFadeInOut", "updateTextView: parentView or textView change");
        }
        m33378k();
        this.f31366b = false;
        BNVisibleListenTextView bNVisibleListenTextView2 = this.f31377m;
        if (bNVisibleListenTextView2 != null) {
            bNVisibleListenTextView2.setVisibleListener(null);
        }
        ViewGroup viewGroup2 = this.f31376l;
        if (viewGroup2 != null) {
            viewGroup2.removeOnAttachStateChangeListener(m33365d());
        }
        C6645a c6645a = this.f31370f;
        if (c6645a != null) {
            c6645a.m33389b();
        }
        this.f31370f = null;
        this.f31376l = viewGroup;
        this.f31377m = bNVisibleListenTextView;
        if (this.f31369e.isEmpty()) {
            return;
        }
        m33360b(this.f31369e, this.f31368d);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.alphaanim.BNTextViewFadeInOut$a */
    public static final class C6639a {
        public /* synthetic */ C6639a(C15509j c15509j) {
            this();
        }

        private C6639a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m33360b(List<? extends CharSequence> list, long j10) {
        m33378k();
        this.f31368d = j10;
        C6645a c6645a = this.f31370f;
        if (c6645a != null) {
            c6645a.m33387a();
        }
        this.f31371g = true;
        this.f31369e.clear();
        this.f31369e.addAll(list);
        this.f31367c = 0;
        if (this.f31377m == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "updateContents: mTextView == null");
                return;
            }
            return;
        }
        if (this.f31369e.size() > 1) {
            m33370f();
            m33377j();
        } else {
            BNVisibleListenTextView bNVisibleListenTextView = this.f31377m;
            if (bNVisibleListenTextView == null) {
                return;
            }
            bNVisibleListenTextView.setText(m33356b());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m33382a(List<? extends CharSequence> list, long j10) {
        list.getClass();
        if (C15526s.m79938b(this.f31369e, list)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTextViewFadeInOut", "updateContents: contents is equals");
                return;
            }
            return;
        }
        m33360b(list, j10);
    }

    /* JADX INFO: renamed from: a */
    public final void m33380a() {
        m33378k();
        this.f31366b = false;
        BNVisibleListenTextView bNVisibleListenTextView = this.f31377m;
        if (bNVisibleListenTextView != null) {
            bNVisibleListenTextView.setVisibleListener(null);
        }
        ViewGroup viewGroup = this.f31376l;
        if (viewGroup != null) {
            viewGroup.removeOnAttachStateChangeListener(m33365d());
        }
        C6645a c6645a = this.f31370f;
        if (c6645a != null) {
            c6645a.m33389b();
        }
        this.f31370f = null;
        this.f31376l = null;
        this.f31377m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final CharSequence m33356b() {
        if (this.f31369e.isEmpty()) {
            return "";
        }
        ArrayList<CharSequence> arrayList = this.f31369e;
        CharSequence charSequence = arrayList.get(this.f31367c % arrayList.size());
        charSequence.getClass();
        return charSequence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m33350a(int i10) {
        this.f31375k = i10 == 0;
        m33361b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m33355a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTextViewFadeInOut", "changeText: " + z10);
        }
        C6645a c6645a = this.f31370f;
        if (c6645a != null) {
            c6645a.m33387a();
        }
        CharSequence charSequenceM33356b = m33356b();
        BNVisibleListenTextView bNVisibleListenTextView = this.f31377m;
        boolean zM79938b = C15526s.m79938b(bNVisibleListenTextView != null ? bNVisibleListenTextView.getText() : null, charSequenceM33356b);
        if (z10 && !zM79938b) {
            C6645a c6645a2 = this.f31370f;
            if (c6645a2 != null) {
                c6645a2.m33391c();
            }
        } else {
            m33354a(charSequenceM33356b);
        }
        this.f31371g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m33354a(CharSequence charSequence) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTextViewFadeInOut", "setTextContent: " + ((Object) charSequence));
        }
        BNVisibleListenTextView bNVisibleListenTextView = this.f31377m;
        if (bNVisibleListenTextView == null) {
            return;
        }
        bNVisibleListenTextView.setText(charSequence);
    }
}
