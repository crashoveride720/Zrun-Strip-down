package com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.alphaanim.C6645a;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5546a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGBottomSubScriptView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private TextView f27305a;

    /* JADX INFO: renamed from: b */
    private int f27306b;

    /* JADX INFO: renamed from: c */
    private boolean f27307c;

    /* JADX INFO: renamed from: d */
    private boolean f27308d;

    /* JADX INFO: renamed from: e */
    private String f27309e;

    /* JADX INFO: renamed from: f */
    private WeakReference<C5978b> f27310f;

    /* JADX INFO: renamed from: g */
    private WeakReference<LifecycleOwner> f27311g;

    /* JADX INFO: renamed from: h */
    private C6645a f27312h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1017b0<Boolean> f27313i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC1017b0<Integer> f27314j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC1017b0<String> f27315k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC1017b0<Boolean> f27316l;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.RGBottomSubScriptView$b */
    public static final class AnimationAnimationListenerC5644b implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.RGBottomSubScriptView$c */
    public static final class AnimationAnimationListenerC5645c implements Animation.AnimationListener {
        public AnimationAnimationListenerC5645c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C6645a c6645a = RGBottomSubScriptView.this.f27312h;
            c6645a.getClass();
            c6645a.m33392d();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    static {
        new C5643a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGBottomSubScriptView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f27309e = "";
        this.f27313i = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGBottomSubScriptView.m27515a(this.f27325a, (Boolean) obj);
            }
        };
        this.f27314j = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGBottomSubScriptView.m27516a(this.f27326a, (Integer) obj);
            }
        };
        this.f27315k = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.e
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGBottomSubScriptView.m27517a(this.f27327a, (String) obj);
            }
        };
        this.f27316l = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.f
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGBottomSubScriptView.m27518a((Boolean) obj);
            }
        };
        LayoutInflater.from(context).inflate(C4662R.layout.bnav_rg_icar_bottom_subscript_layout, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(C4662R.id.bn_img_txt_btn_subscript);
        this.f27305a = textView;
        if (textView != null) {
            TextView textView2 = this.f27305a;
            textView2.getClass();
            this.f27312h = new C6645a(this, textView2);
        }
        m27527b();
    }

    /* JADX INFO: renamed from: b */
    private final void m27521b(String str) {
        C6645a c6645a;
        C6645a c6645a2;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSubScriptView", "ResultContent onChanged to " + str);
        }
        this.f27309e = str;
        m27529d();
        TextView textView = this.f27305a;
        if (textView != null && textView.getVisibility() == 0 && (c6645a2 = this.f27312h) != null) {
            c6645a2.m33391c();
        }
        m27526a(str);
        TextView textView2 = this.f27305a;
        if (textView2 == null || textView2.getVisibility() != 0 || (c6645a = this.f27312h) == null) {
            return;
        }
        c6645a.m33392d();
    }

    /* JADX INFO: renamed from: a */
    public final void m27525a() {
        WeakReference<C5978b> weakReference;
        C5978b c5978b;
        C5546a c5546a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSubScriptView", "bindData");
        }
        WeakReference<LifecycleOwner> weakReference2 = this.f27311g;
        if ((weakReference2 != null ? weakReference2.get() : null) == null || (weakReference = this.f27310f) == null || (c5978b = weakReference.get()) == null || (c5546a = (C5546a) c5978b.mo25969c(C5546a.class)) == null) {
            return;
        }
        C4749c<Boolean> c4749cM27037d = c5546a.m27037d();
        WeakReference<LifecycleOwner> weakReference3 = this.f27311g;
        LifecycleOwner lifecycleOwner = weakReference3 != null ? weakReference3.get() : null;
        lifecycleOwner.getClass();
        c4749cM27037d.observe(lifecycleOwner, this.f27313i);
        C4749c<Integer> c4749cM27041h = c5546a.m27041h();
        WeakReference<LifecycleOwner> weakReference4 = this.f27311g;
        LifecycleOwner lifecycleOwner2 = weakReference4 != null ? weakReference4.get() : null;
        lifecycleOwner2.getClass();
        c4749cM27041h.observe(lifecycleOwner2, this.f27314j);
        C4749c<String> c4749cM27040g = c5546a.m27040g();
        WeakReference<LifecycleOwner> weakReference5 = this.f27311g;
        LifecycleOwner lifecycleOwner3 = weakReference5 != null ? weakReference5.get() : null;
        lifecycleOwner3.getClass();
        c4749cM27040g.observe(lifecycleOwner3, this.f27315k);
        C4749c<Boolean> c4749cM27038e = c5546a.m27038e();
        WeakReference<LifecycleOwner> weakReference6 = this.f27311g;
        LifecycleOwner lifecycleOwner4 = weakReference6 != null ? weakReference6.get() : null;
        lifecycleOwner4.getClass();
        c4749cM27038e.observe(lifecycleOwner4, this.f27316l);
    }

    /* JADX INFO: renamed from: c */
    public final void m27528c() {
        C5978b c5978b;
        C5546a c5546a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSubScriptView", "unBindData");
        }
        WeakReference<C5978b> weakReference = this.f27310f;
        if (weakReference == null || (c5978b = weakReference.get()) == null || (c5546a = (C5546a) c5978b.mo25969c(C5546a.class)) == null) {
            return;
        }
        c5546a.m27037d().removeObserver(this.f27313i);
        c5546a.m27041h().removeObserver(this.f27314j);
        c5546a.m27040g().removeObserver(this.f27315k);
        c5546a.m27038e().removeObserver(this.f27316l);
    }

    /* JADX INFO: renamed from: d */
    public final void m27529d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSubScriptView", "updateSubScriptVisibility isFull = " + this.f27307c + " isSearch = " + this.f27308d + " preferRouteNum = " + this.f27306b + " content = " + this.f27309e);
        }
        if (this.f27307c || this.f27308d || (this.f27306b <= 0 && this.f27309e.length() <= 0)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGBottomSubScriptView", "updateSubScriptVisibility GONE");
            }
            TextView textView = this.f27305a;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSubScriptView", "updateSubScriptVisibility VISIBLE");
        }
        TextView textView2 = this.f27305a;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    public final void setOwner(LifecycleOwner lifecycleOwner) {
        this.f27311g = new WeakReference<>(lifecycleOwner);
    }

    public final void setUiContext(C5978b c5978b) {
        this.f27310f = new WeakReference<>(c5978b);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.RGBottomSubScriptView$a */
    public static final class C5643a {
        public /* synthetic */ C5643a(C15509j c15509j) {
            this();
        }

        private C5643a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27527b() {
        C6645a c6645a = this.f27312h;
        if (c6645a != null) {
            c6645a.m33390b(new AnimationAnimationListenerC5644b());
        }
        C6645a c6645a2 = this.f27312h;
        if (c6645a2 != null) {
            c6645a2.m33388a(new AnimationAnimationListenerC5645c());
        }
    }

    public /* synthetic */ RGBottomSubScriptView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGBottomSubScriptView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27515a(RGBottomSubScriptView rGBottomSubScriptView, Boolean bool) {
        rGBottomSubScriptView.getClass();
        bool.getClass();
        rGBottomSubScriptView.m27519a(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27516a(RGBottomSubScriptView rGBottomSubScriptView, Integer num) {
        rGBottomSubScriptView.getClass();
        num.getClass();
        rGBottomSubScriptView.m27514a(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27517a(RGBottomSubScriptView rGBottomSubScriptView, String str) {
        rGBottomSubScriptView.getClass();
        str.getClass();
        rGBottomSubScriptView.m27521b(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m27526a(String str) {
        str.getClass();
        TextView textView = this.f27305a;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: a */
    private final void m27519a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSubScriptView", "onUpdateFullState to " + z10);
        }
        this.f27307c = z10;
        m27529d();
    }

    /* JADX INFO: renamed from: a */
    private final void m27514a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomSubScriptView", "onUpdateSearchState to " + i10);
        }
        this.f27308d = i10 == 1;
        m27529d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27518a(Boolean bool) {
    }
}
