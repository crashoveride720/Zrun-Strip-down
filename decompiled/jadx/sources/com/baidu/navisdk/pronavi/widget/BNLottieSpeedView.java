package com.baidu.navisdk.pronavi.widget;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes2.dex */
public final class BNLottieSpeedView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private LottieAnimationView f29451a;

    /* JADX INFO: renamed from: b */
    private View f29452b;

    /* JADX INFO: renamed from: c */
    private View f29453c;

    /* JADX INFO: renamed from: d */
    private TextView f29454d;

    /* JADX INFO: renamed from: e */
    private TextView f29455e;

    /* JADX INFO: renamed from: f */
    private boolean f29456f;

    /* JADX INFO: renamed from: g */
    private boolean f29457g;

    /* JADX INFO: renamed from: h */
    private int f29458h;

    /* JADX INFO: renamed from: i */
    private int f29459i;

    /* JADX INFO: renamed from: j */
    private int f29460j;

    /* JADX INFO: renamed from: k */
    private int f29461k;

    /* JADX INFO: renamed from: l */
    private int f29462l;

    /* JADX INFO: renamed from: m */
    private int f29463m;

    /* JADX INFO: renamed from: n */
    private int f29464n;

    /* JADX INFO: renamed from: o */
    private int f29465o;

    /* JADX INFO: renamed from: p */
    private int f29466p;

    /* JADX INFO: renamed from: q */
    private int f29467q;

    /* JADX INFO: renamed from: r */
    private int f29468r;

    /* JADX INFO: renamed from: s */
    private int f29469s;

    /* JADX INFO: renamed from: t */
    private int f29470t;

    /* JADX INFO: renamed from: u */
    private String f29471u;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.BNLottieSpeedView$a */
    public static final class C6384a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNLottieSpeedView", "onAnimationCancel: ");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNLottieSpeedView", "onAnimationEnd: ");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNLottieSpeedView", "onAnimationRepeat: ");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            animator.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNLottieSpeedView", "onAnimationStart: ");
            }
        }
    }

    static {
        new C6385b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNLottieSpeedView(Context context, AttributeSet attributeSet, int i10) {
        int dimensionPixelSize;
        TextView textView;
        int dimensionPixelSize2;
        TextView textView2;
        int dimensionPixelSize3;
        int dimensionPixelSize4;
        super(context, attributeSet, i10);
        context.getClass();
        C7080b.m37783a(context, C4662R.layout.bnav_j_layout_lottie_speed, this, true);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(C4662R.id.bnav_rg_speed_over_lottie_anim_view);
        this.f29451a = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.m10696i(new C6384a());
        }
        this.f29452b = findViewById(C4662R.id.bnav_rg_speed_inner_circle_behind_layout);
        this.f29453c = findViewById(C4662R.id.bnav_rg_speed_inner_circle_front_layout);
        this.f29454d = (TextView) findViewById(C4662R.id.bnav_rg_cp_cur_car_speed);
        this.f29455e = (TextView) findViewById(C4662R.id.bnav_rg_cp_cur_car_speed_unit);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.navisdk.pronavi.widget.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BNLottieSpeedView.m31133a(view, motionEvent);
            }
        });
        String string = "km/h";
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNLottieSpeedView);
            typedArrayObtainStyledAttributes.getClass();
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_view_size) && (dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNLottieSpeedView_nsdk_speed_view_size, Integer.MAX_VALUE)) != Integer.MAX_VALUE) {
                getLayoutParams().width = dimensionPixelSize4;
                getLayoutParams().height = dimensionPixelSize4;
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_inner_circle_size) && (dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNLottieSpeedView_nsdk_speed_inner_circle_size, Integer.MAX_VALUE)) != Integer.MAX_VALUE) {
                View view = this.f29452b;
                ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.width = dimensionPixelSize3;
                }
                View view2 = this.f29452b;
                ViewGroup.LayoutParams layoutParams2 = view2 != null ? view2.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    layoutParams2.height = dimensionPixelSize3;
                }
                View view3 = this.f29453c;
                ViewGroup.LayoutParams layoutParams3 = view3 != null ? view3.getLayoutParams() : null;
                if (layoutParams3 != null) {
                    layoutParams3.width = dimensionPixelSize3;
                }
                View view4 = this.f29453c;
                ViewGroup.LayoutParams layoutParams4 = view4 != null ? view4.getLayoutParams() : null;
                if (layoutParams4 != null) {
                    layoutParams4.height = dimensionPixelSize3;
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_unit)) {
                string = typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNLottieSpeedView_nsdk_speed_unit);
                TextView textView3 = this.f29455e;
                if (textView3 != null) {
                    textView3.setText(string);
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_cur_speed_txt_size) && (dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNLottieSpeedView_nsdk_speed_cur_speed_txt_size, 0)) > 0 && (textView2 = this.f29454d) != null) {
                textView2.setTextSize(0, dimensionPixelSize2);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_km_h_txt_size) && (dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNLottieSpeedView_nsdk_speed_km_h_txt_size, 0)) > 0 && (textView = this.f29455e) != null) {
                textView.setTextSize(0, dimensionPixelSize);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_support_night)) {
                this.f29456f = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNLottieSpeedView_nsdk_speed_support_night, false);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_normal_text_color)) {
                this.f29463m = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNLottieSpeedView_nsdk_speed_normal_text_color, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_normal_bg)) {
                this.f29464n = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNLottieSpeedView_nsdk_speed_normal_bg, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_normal_behind_bg)) {
                this.f29465o = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNLottieSpeedView_nsdk_speed_normal_behind_bg, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_normal_front_bg)) {
                this.f29466p = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNLottieSpeedView_nsdk_speed_normal_front_bg, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_text_color)) {
                this.f29467q = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_text_color, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_bg)) {
                this.f29468r = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_bg, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_behind_bg)) {
                this.f29469s = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_behind_bg, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_front_bg)) {
                this.f29470t = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_front_bg, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_lottie_anim_asset_name)) {
                this.f29471u = typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNLottieSpeedView_nsdk_speed_over_lottie_anim_asset_name);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        m31140a("0", false, string);
    }

    /* JADX INFO: renamed from: b */
    private final void m31134b() {
        String str = this.f29471u;
        if (str != null && str.length() != 0) {
            m31138e();
        }
        setBg(this.f29464n);
        setInnerBehindBg(this.f29465o);
        setInnerFrontBg(this.f29466p);
        setCurSpeedColor(this.f29463m);
        setSpeedUnitColor(this.f29463m);
    }

    /* JADX INFO: renamed from: c */
    private final void m31136c() {
        String str;
        if (!this.f29457g && (str = this.f29471u) != null && str.length() != 0) {
            m31137d();
        }
        setBg(this.f29468r);
        setInnerBehindBg(this.f29469s);
        setInnerFrontBg(this.f29470t);
        setCurSpeedColor(this.f29467q);
        setSpeedUnitColor(this.f29467q);
    }

    /* JADX INFO: renamed from: d */
    private final void m31137d() {
    }

    /* JADX INFO: renamed from: e */
    private final void m31138e() {
    }

    private final void setBg(int i10) {
        if (this.f29460j == i10) {
            return;
        }
        this.f29460j = i10;
        if (!this.f29456f) {
            setBackgroundResource(i10);
        } else if (i10 != 0) {
            C7080b.m37787a(this, i10);
        } else {
            C7080b.m37786a(this);
            setBackgroundResource(i10);
        }
    }

    private final void setCurSpeedColor(int i10) {
        if (this.f29458h == i10) {
            return;
        }
        this.f29458h = i10;
        TextView textView = this.f29454d;
        if (textView != null) {
            if (this.f29456f) {
                C7080b.m37791a(textView, i10);
            } else {
                textView.setTextColor(C14715a.m76421b(textView.getContext(), i10));
            }
        }
    }

    private final void setInnerBehindBg(int i10) {
        if (this.f29461k == i10) {
            return;
        }
        this.f29461k = i10;
        View view = this.f29452b;
        if (view != null) {
            if (!this.f29456f) {
                view.setBackgroundResource(i10);
            } else if (i10 != 0) {
                C7080b.m37787a(view, i10);
            } else {
                C7080b.m37786a(view);
                view.setBackgroundResource(i10);
            }
        }
    }

    private final void setInnerFrontBg(int i10) {
        if (this.f29462l == i10) {
            return;
        }
        this.f29462l = i10;
        View view = this.f29453c;
        if (view != null) {
            if (!this.f29456f) {
                view.setBackgroundResource(i10);
            } else if (i10 != 0) {
                C7080b.m37787a(view, i10);
            } else {
                C7080b.m37786a(view);
                view.setBackgroundResource(i10);
            }
        }
    }

    private final void setSpeedUnitColor(int i10) {
        if (this.f29459i == i10) {
            return;
        }
        this.f29459i = i10;
        TextView textView = this.f29455e;
        if (textView != null) {
            if (this.f29456f) {
                C7080b.m37791a(textView, i10);
            } else {
                textView.setTextColor(C14715a.m76421b(textView.getContext(), i10));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31140a(String str, boolean z10, String str2) {
        str.getClass();
        TextView textView = this.f29454d;
        if (textView != null) {
            textView.setText(str);
        }
        if (z10) {
            m31136c();
        } else {
            m31134b();
        }
        this.f29457g = z10;
        TextView textView2 = this.f29455e;
        if (textView2 == null) {
            return;
        }
        if (str2 == null) {
            str2 = "km/h";
        }
        textView2.setText(str2);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.BNLottieSpeedView$b */
    public static final class C6385b {
        public /* synthetic */ C6385b(C15509j c15509j) {
            this();
        }

        private C6385b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m31133a(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m31139a() {
        m31138e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNLottieSpeedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ BNLottieSpeedView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNLottieSpeedView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
