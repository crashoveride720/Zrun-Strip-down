package com.baidu.navisdk.pronavi.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.AttributeSet;
import android.view.animation.Animation;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.alphaanim.C6645a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSwitcherBtm extends RGImageTextBtn {

    /* JADX INFO: renamed from: p */
    public static final C6393a f29498p = new C6393a(null);

    /* JADX INFO: renamed from: d */
    private int f29499d;

    /* JADX INFO: renamed from: e */
    private long f29500e;

    /* JADX INFO: renamed from: f */
    private List<? extends CharSequence> f29501f;

    /* JADX INFO: renamed from: g */
    private C6645a f29502g;

    /* JADX INFO: renamed from: h */
    private boolean f29503h;

    /* JADX INFO: renamed from: i */
    private boolean f29504i;

    /* JADX INFO: renamed from: j */
    private boolean f29505j;

    /* JADX INFO: renamed from: k */
    private boolean f29506k;

    /* JADX INFO: renamed from: l */
    private boolean f29507l;

    /* JADX INFO: renamed from: m */
    private boolean f29508m;

    /* JADX INFO: renamed from: n */
    private C6396d f29509n;

    /* JADX INFO: renamed from: o */
    private final BroadcastReceiver f29510o;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGSwitcherBtm$b */
    public static final class AnimationAnimationListenerC6394b implements Animation.AnimationListener {
        public AnimationAnimationListenerC6394b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            RGSwitcherBtm rGSwitcherBtm = RGSwitcherBtm.this;
            rGSwitcherBtm.setTextContent(rGSwitcherBtm.getCurText());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGFullViewBtn", "textAnimationHelper show start");
            }
            RGSwitcherBtm rGSwitcherBtm = RGSwitcherBtm.this;
            rGSwitcherBtm.setTextContent(rGSwitcherBtm.getCurText());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGSwitcherBtm$c */
    public static final class AnimationAnimationListenerC6395c implements Animation.AnimationListener {
        public AnimationAnimationListenerC6395c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C6645a c6645a = RGSwitcherBtm.this.f29502g;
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
                enumC7268i.m38122e("RGFullViewBtn", "textAnimationHelper hide start");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGSwitcherBtm$d */
    public static final class C6396d extends AbstractRunnableC7425b {
        public C6396d() {
            super("");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (RGSwitcherBtm.this.f29505j) {
                RGSwitcherBtm.this.f29499d++;
                if (RGSwitcherBtm.this.f29499d >= RGSwitcherBtm.this.f29501f.size()) {
                    RGSwitcherBtm.this.f29499d = 0;
                }
                RGSwitcherBtm.this.m31186a(true);
                C7424a.m39134a(this, RGSwitcherBtm.this.f29500e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSwitcherBtm(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        this.f29500e = 5000L;
        this.f29501f = new ArrayList();
        this.f29503h = true;
        this.f29504i = true;
        this.f29509n = new C6396d();
        this.f29510o = new BroadcastReceiver() { // from class: com.baidu.navisdk.pronavi.widget.RGSwitcherBtm$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                context2.getClass();
                intent.getClass();
                String action = intent.getAction();
                if (C15526s.m79938b("android.intent.action.SCREEN_OFF", action)) {
                    this.f29514a.f29504i = false;
                    this.f29514a.m31196f();
                } else if (C15526s.m79938b("android.intent.action.USER_PRESENT", action)) {
                    this.f29514a.f29504i = true;
                    this.f29514a.m31189b(false);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m31186a(boolean z10) {
        C6645a c6645a = this.f29502g;
        if (c6645a != null) {
            c6645a.m33387a();
        }
        CharSequence curText = getCurText();
        boolean zM79938b = C15526s.m79938b(getText().getText(), curText);
        if (!z10 || zM79938b) {
            setTextContent(curText);
        } else {
            C6645a c6645a2 = this.f29502g;
            if (c6645a2 != null) {
                c6645a2.m33391c();
            }
        }
        this.f29503h = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m31189b(boolean z10) {
        boolean z11 = false;
        boolean z12 = this.f29507l && this.f29506k && this.f29504i;
        if (z10 && !this.f29503h) {
            z11 = true;
        }
        if (z12 != this.f29505j) {
            if (z12) {
                m31186a(z11);
                C7424a.m39134a(this.f29509n, this.f29500e);
            } else {
                C7424a.m39130a(this.f29509n);
            }
            this.f29505j = z12;
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m31194e() {
        C6645a c6645a = this.f29502g;
        if (c6645a != null) {
            c6645a.m33390b(new AnimationAnimationListenerC6394b());
        }
        C6645a c6645a2 = this.f29502g;
        if (c6645a2 != null) {
            c6645a2.m33388a(new AnimationAnimationListenerC6395c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m31196f() {
        m31189b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence getCurText() {
        if (this.f29501f.isEmpty()) {
            return "";
        }
        List<? extends CharSequence> list = this.f29501f;
        return list.get(this.f29499d % list.size());
    }

    /* JADX INFO: renamed from: c */
    public final void m31198c() {
        this.f29506k = true;
        m31196f();
    }

    /* JADX INFO: renamed from: d */
    public final void m31199d() {
        this.f29506k = false;
        m31196f();
    }

    @Override // com.baidu.navisdk.pronavi.widget.RGImageTextBtn, com.baidu.navisdk.p159ui.widget.BNImageTextBtn
    public void inflateAndInitView(Context context) {
        context.getClass();
        super.inflateAndInitView(context);
        this.f29502g = new C6645a(this, getText());
        m31194e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                getContext().registerReceiver(this.f29510o, intentFilter, 4);
            } else {
                getContext().registerReceiver(this.f29510o, intentFilter);
            }
        } catch (Throwable unused) {
        }
        this.f29508m = true;
        m31198c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f29507l = false;
        if (this.f29508m) {
            this.f29508m = false;
            try {
                getContext().unregisterReceiver(this.f29510o);
            } catch (Throwable unused) {
            }
        }
        m31196f();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f29507l = i10 == 0;
        m31189b(false);
    }

    public final void setContents(List<? extends CharSequence> list) {
        list.getClass();
        m31199d();
        C6645a c6645a = this.f29502g;
        if (c6645a != null) {
            c6645a.m33387a();
        }
        this.f29503h = true;
        this.f29501f = list;
        this.f29499d = 0;
        m31198c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGSwitcherBtm$a */
    public static final class C6393a {
        public /* synthetic */ C6393a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final RGImageTextBtn m31200a(Context context, int i10, List<? extends CharSequence> list, int i11, int i12, int i13, int i14, int i15) {
            context.getClass();
            list.getClass();
            RGSwitcherBtm rGSwitcherBtm = new RGSwitcherBtm(context, null, 0, i12, 6, null);
            rGSwitcherBtm.setOrientation(0);
            rGSwitcherBtm.m31171a(i11, i13, i14);
            rGSwitcherBtm.setContents(list);
            rGSwitcherBtm.setIcon(i10);
            rGSwitcherBtm.setTextColor(i15);
            return rGSwitcherBtm;
        }

        private C6393a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGSwitcherBtm(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        context.getClass();
    }

    public /* synthetic */ RGSwitcherBtm(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? C4662R.drawable.bnav_rg_btn_new_transparency_bg : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGSwitcherBtm(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }
}
