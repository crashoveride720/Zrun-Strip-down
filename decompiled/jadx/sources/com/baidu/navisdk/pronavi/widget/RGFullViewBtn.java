package com.baidu.navisdk.pronavi.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.alphaanim.C6645a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5547b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGFullViewBtn extends RGImageTextBtn {

    /* JADX INFO: renamed from: s */
    public static final C6386a f29472s = new C6386a(null);

    /* JADX INFO: renamed from: d */
    private TextView f29473d;

    /* JADX INFO: renamed from: e */
    private final String f29474e;

    /* JADX INFO: renamed from: f */
    private final String f29475f;

    /* JADX INFO: renamed from: g */
    private int f29476g;

    /* JADX INFO: renamed from: h */
    private boolean f29477h;

    /* JADX INFO: renamed from: i */
    private boolean f29478i;

    /* JADX INFO: renamed from: j */
    private C6645a f29479j;

    /* JADX INFO: renamed from: k */
    private C6645a f29480k;

    /* JADX INFO: renamed from: l */
    private WeakReference<C5978b> f29481l;

    /* JADX INFO: renamed from: m */
    private WeakReference<LifecycleOwner> f29482m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC1017b0<Boolean> f29483n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC1017b0<Integer> f29484o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC1017b0<String> f29485p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC1017b0<Integer> f29486q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC1017b0<Boolean> f29487r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGFullViewBtn$b */
    public static final class AnimationAnimationListenerC6387b implements Animation.AnimationListener {
        public AnimationAnimationListenerC6387b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGFullViewBtn", "iconAnimationHelper show start");
            }
            RGFullViewBtn rGFullViewBtn = RGFullViewBtn.this;
            rGFullViewBtn.setIcon(rGFullViewBtn.getBtnIcon());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGFullViewBtn$c */
    public static final class AnimationAnimationListenerC6388c implements Animation.AnimationListener {
        public AnimationAnimationListenerC6388c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C6645a c6645a = RGFullViewBtn.this.f29479j;
            c6645a.getClass();
            c6645a.m33392d();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGFullViewBtn", "iconAnimationHelper hide start");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGFullViewBtn$d */
    public static final class AnimationAnimationListenerC6389d implements Animation.AnimationListener {
        public AnimationAnimationListenerC6389d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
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
            RGFullViewBtn rGFullViewBtn = RGFullViewBtn.this;
            rGFullViewBtn.setTextContent(rGFullViewBtn.getBtnTitle());
            RGFullViewBtn rGFullViewBtn2 = RGFullViewBtn.this;
            rGFullViewBtn2.setTextColor(rGFullViewBtn2.getTitleColor());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGFullViewBtn$e */
    public static final class AnimationAnimationListenerC6390e implements Animation.AnimationListener {
        public AnimationAnimationListenerC6390e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C6645a c6645a = RGFullViewBtn.this.f29480k;
            c6645a.getClass();
            c6645a.m33392d();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGFullViewBtn(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        this.f29474e = "https://lbsnavi.cdn.bcebos.com/base/online/20230406141653/route_exploring_day@3x.gif";
        this.f29475f = "https://lbsnavi.cdn.bcebos.com/base/online/20230406164553/route_exploring_night@3x.gif";
        this.f29483n = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.widget.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGFullViewBtn.m31144a(this.f29541a, (Boolean) obj);
            }
        };
        this.f29484o = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.widget.e
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGFullViewBtn.m31151b(this.f29542a, (Integer) obj);
            }
        };
        this.f29485p = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.widget.f
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGFullViewBtn.m31146a(this.f29543a, (String) obj);
            }
        };
        this.f29486q = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.widget.g
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGFullViewBtn.m31145a(this.f29544a, (Integer) obj);
            }
        };
        this.f29487r = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.widget.h
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGFullViewBtn.m31147a((Boolean) obj);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private final void m31148a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "ResultContent onChanged to " + str);
        }
        if (C15526s.m79938b(getBtnTitle(), getText().getText())) {
            setTextContent(getBtnTitle());
            setTextColor(getTitleColor());
        } else {
            C6645a c6645a = this.f29480k;
            if (c6645a != null) {
                c6645a.m33391c();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m31156d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "onUpdateSearchState to " + i10);
        }
        if (i10 == 1) {
            this.f29478i = true;
            if (!this.f29477h) {
                if (getBtnIcon() != getIconResId()) {
                    C6645a c6645a = this.f29479j;
                    if (c6645a != null) {
                        c6645a.m33391c();
                    }
                } else {
                    setIcon(getBtnIcon());
                }
                if (C15526s.m79938b(getBtnTitle(), getText().getText())) {
                    setTextContent(getBtnTitle());
                    setTextColor(getTitleColor());
                } else {
                    C6645a c6645a2 = this.f29480k;
                    if (c6645a2 != null) {
                        c6645a2.m33391c();
                    }
                }
            }
        } else {
            this.f29478i = false;
            if (getBtnIcon() != getIconResId()) {
                C6645a c6645a3 = this.f29479j;
                if (c6645a3 != null) {
                    c6645a3.m33391c();
                }
            } else {
                setIcon(getBtnIcon());
            }
        }
        m31166e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getBtnIcon() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "getBtnIcon isFull = " + this.f29477h + " isSearch = " + this.f29478i);
        }
        if (this.f29477h) {
            return C4662R.drawable.nsdk_drawable_common_ic_fullview_exit;
        }
        if (this.f29478i) {
            return -100;
        }
        return C4662R.drawable.nsdk_drawable_common_ic_fullview_mode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBtnTitle() {
        C5978b c5978bM34245v;
        C5547b c5547b;
        String strM27069f;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "getBtnTitle isFull = " + this.f29477h + " isSearch = " + this.f29478i);
        }
        if (this.f29477h) {
            return "退出全览";
        }
        if (this.f29478i) {
            return "探测路线";
        }
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        return (c6784bM34169g0 == null || (c5978bM34245v = c6784bM34169g0.m34245v()) == null || (c5547b = (C5547b) c5978bM34245v.mo25969c(C5547b.class)) == null || (strM27069f = c5547b.m27069f()) == null || strM27069f.length() == 0) ? "全览" : strM27069f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getTitleColor() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "getTitleColor isFull = " + this.f29477h + " isSearch = " + this.f29478i);
        }
        if (this.f29477h) {
            return C4662R.color.nsdk_exit_full_view_btn_text_color;
        }
        return this.f29478i ? C4662R.color.nsdk_full_view_btn_search_text_color : C4662R.color.nsdk_cl_text_h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOwner(LifecycleOwner lifecycleOwner) {
        this.f29482m = new WeakReference<>(lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUiContext(C5978b c5978b) {
        this.f29481l = new WeakReference<>(c5978b);
    }

    @Override // com.baidu.navisdk.pronavi.widget.RGImageTextBtn
    /* JADX INFO: renamed from: b */
    public void mo31162b() {
        C5978b c5978b;
        C5547b c5547b;
        super.mo31162b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "unBindData");
        }
        WeakReference<C5978b> weakReference = this.f29481l;
        if (weakReference == null || (c5978b = weakReference.get()) == null || (c5547b = (C5547b) c5978b.mo25969c(C5547b.class)) == null) {
            return;
        }
        c5547b.m27067d().removeObserver(this.f29483n);
        c5547b.m27072i().removeObserver(this.f29484o);
        c5547b.m27070g().removeObserver(this.f29485p);
        c5547b.m27071h().removeObserver(this.f29486q);
        c5547b.m27068e().removeObserver(this.f29487r);
    }

    /* JADX INFO: renamed from: c */
    public void m31164c() {
        WeakReference<C5978b> weakReference;
        C5978b c5978b;
        C5547b c5547b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "bindData");
        }
        WeakReference<LifecycleOwner> weakReference2 = this.f29482m;
        if ((weakReference2 != null ? weakReference2.get() : null) == null || (weakReference = this.f29481l) == null || (c5978b = weakReference.get()) == null || (c5547b = (C5547b) c5978b.mo25969c(C5547b.class)) == null) {
            return;
        }
        C4749c<Boolean> c4749cM27067d = c5547b.m27067d();
        WeakReference<LifecycleOwner> weakReference3 = this.f29482m;
        LifecycleOwner lifecycleOwner = weakReference3 != null ? weakReference3.get() : null;
        lifecycleOwner.getClass();
        c4749cM27067d.observe(lifecycleOwner, this.f29483n);
        C4749c<Integer> c4749cM27072i = c5547b.m27072i();
        WeakReference<LifecycleOwner> weakReference4 = this.f29482m;
        LifecycleOwner lifecycleOwner2 = weakReference4 != null ? weakReference4.get() : null;
        lifecycleOwner2.getClass();
        c4749cM27072i.observe(lifecycleOwner2, this.f29484o);
        C4749c<String> c4749cM27070g = c5547b.m27070g();
        WeakReference<LifecycleOwner> weakReference5 = this.f29482m;
        LifecycleOwner lifecycleOwner3 = weakReference5 != null ? weakReference5.get() : null;
        lifecycleOwner3.getClass();
        c4749cM27070g.observe(lifecycleOwner3, this.f29485p);
        C4749c<Integer> c4749cM27071h = c5547b.m27071h();
        WeakReference<LifecycleOwner> weakReference6 = this.f29482m;
        LifecycleOwner lifecycleOwner4 = weakReference6 != null ? weakReference6.get() : null;
        lifecycleOwner4.getClass();
        c4749cM27071h.observe(lifecycleOwner4, this.f29486q);
        C4749c<Boolean> c4749cM27068e = c5547b.m27068e();
        WeakReference<LifecycleOwner> weakReference7 = this.f29482m;
        LifecycleOwner lifecycleOwner5 = weakReference7 != null ? weakReference7.get() : null;
        lifecycleOwner5.getClass();
        c4749cM27068e.observe(lifecycleOwner5, this.f29487r);
    }

    /* JADX INFO: renamed from: e */
    public final void m31166e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "updateSubScriptVisibility isFull = " + this.f29477h + " isSearch = " + this.f29478i + " preferRouteNum = " + this.f29476g);
        }
        if (this.f29477h || this.f29478i || this.f29476g <= 0) {
            TextView textView = this.f29473d;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = this.f29473d;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    @Override // com.baidu.navisdk.pronavi.widget.RGImageTextBtn, com.baidu.navisdk.p159ui.widget.BNImageTextBtn
    public void inflateAndInitView(Context context) {
        context.getClass();
        setICar(C6378a.f29433a.m31110k());
        m31169a();
        C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_image_text_full_btn, this, true);
        View viewFindViewById = findViewById(C4662R.id.bn_img_txt_btn_icon);
        viewFindViewById.getClass();
        setIcon((ImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(C4662R.id.bn_img_txt_btn_text);
        viewFindViewById2.getClass();
        setText((TextView) viewFindViewById2);
        this.f29473d = (TextView) findViewById(C4662R.id.bn_img_txt_btn_subscript);
        this.f29479j = new C6645a(this, getIcon());
        this.f29480k = new C6645a(this, getText());
        m31165d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "onAttachedToWindow");
        }
        m31164c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "onDetachedFromWindow");
        }
        mo31162b();
    }

    @Override // com.baidu.navisdk.pronavi.widget.RGImageTextBtn, com.baidu.navisdk.p159ui.widget.BNImageTextBtn
    public void setIcon(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "setIcon resID = " + i10);
        }
        setIconResId(i10);
        if (i10 == -100) {
            ComponentCallbacks2C8200b.m43549u(getContext()).m43646o(C7080b.m37800b() ? this.f29474e : this.f29475f).m71621k(C4662R.drawable.nsdk_drawable_common_ic_route_search).m43606D0(getIcon());
        } else {
            C7080b.m37789a(getIcon(), i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGFullViewBtn$a */
    public static final class C6386a {
        public /* synthetic */ C6386a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final RGImageTextBtn m31167a(Context context, int i10, CharSequence charSequence, int i11, int i12, int i13, int i14, C5978b c5978b, LifecycleOwner lifecycleOwner, int i15) {
            context.getClass();
            charSequence.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGFullViewBtn", "create RGFullViewBtn");
            }
            RGFullViewBtn rGFullViewBtn = new RGFullViewBtn(context, null, 0, i12, 6, null);
            rGFullViewBtn.setUiContext(c5978b);
            rGFullViewBtn.setOwner(lifecycleOwner);
            rGFullViewBtn.setOrientation(0);
            rGFullViewBtn.m31171a(i11, i13, i14);
            rGFullViewBtn.setTextContent(charSequence);
            rGFullViewBtn.setIcon(i10);
            rGFullViewBtn.setTextColor(i15);
            return rGFullViewBtn;
        }

        private C6386a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGFullViewBtn(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        context.getClass();
    }

    public /* synthetic */ RGFullViewBtn(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? C4662R.drawable.bnav_rg_btn_new_transparency_bg : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGFullViewBtn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31144a(RGFullViewBtn rGFullViewBtn, Boolean bool) {
        rGFullViewBtn.getClass();
        bool.getClass();
        rGFullViewBtn.m31149a(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31146a(RGFullViewBtn rGFullViewBtn, String str) {
        rGFullViewBtn.getClass();
        str.getClass();
        rGFullViewBtn.m31148a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31145a(RGFullViewBtn rGFullViewBtn, Integer num) {
        rGFullViewBtn.getClass();
        num.getClass();
        rGFullViewBtn.m31153c(num.intValue());
    }

    /* JADX INFO: renamed from: a */
    private final void m31149a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "onUpdateFullState to " + z10);
        }
        this.f29477h = z10;
        m31166e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31147a(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m31151b(RGFullViewBtn rGFullViewBtn, Integer num) {
        rGFullViewBtn.getClass();
        num.getClass();
        rGFullViewBtn.m31156d(num.intValue());
    }

    /* JADX INFO: renamed from: b */
    public final void m31163b(int i10) {
        TextView textView = this.f29473d;
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(i10));
    }

    /* JADX INFO: renamed from: d */
    public final void m31165d() {
        C6645a c6645a = this.f29479j;
        if (c6645a != null) {
            c6645a.m33390b(new AnimationAnimationListenerC6387b());
        }
        C6645a c6645a2 = this.f29479j;
        if (c6645a2 != null) {
            c6645a2.m33388a(new AnimationAnimationListenerC6388c());
        }
        C6645a c6645a3 = this.f29480k;
        if (c6645a3 != null) {
            c6645a3.m33390b(new AnimationAnimationListenerC6389d());
        }
        C6645a c6645a4 = this.f29480k;
        if (c6645a4 != null) {
            c6645a4.m33388a(new AnimationAnimationListenerC6390e());
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m31153c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullViewBtn", "RouteNum onChanged to " + i10);
        }
        this.f29476g = i10;
        m31163b(i10);
        m31166e();
    }
}
