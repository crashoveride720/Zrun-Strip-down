package com.baidu.navisdk.pronavi.p154ui.speed;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.ace.C6727e;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.speed.helper.C6362a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p402j1.C14715a;
import p614rp.C18237m;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public class RG3DSpeedView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private View f29300a;

    /* JADX INFO: renamed from: b */
    private View f29301b;

    /* JADX INFO: renamed from: c */
    private View f29302c;

    /* JADX INFO: renamed from: d */
    private View f29303d;

    /* JADX INFO: renamed from: e */
    private TextView f29304e;

    /* JADX INFO: renamed from: f */
    private TextView f29305f;

    /* JADX INFO: renamed from: g */
    private boolean f29306g;

    /* JADX INFO: renamed from: h */
    private boolean f29307h;

    /* JADX INFO: renamed from: i */
    private boolean f29308i;

    /* JADX INFO: renamed from: j */
    private boolean f29309j;

    /* JADX INFO: renamed from: k */
    private boolean f29310k;

    /* JADX INFO: renamed from: l */
    private int f29311l;

    /* JADX INFO: renamed from: m */
    private int f29312m;

    /* JADX INFO: renamed from: n */
    private int f29313n;

    /* JADX INFO: renamed from: o */
    private int f29314o;

    /* JADX INFO: renamed from: p */
    private int f29315p;

    /* JADX INFO: renamed from: q */
    private int f29316q;

    /* JADX INFO: renamed from: r */
    private int f29317r;

    /* JADX INFO: renamed from: s */
    private boolean f29318s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC20227i f29319t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.RG3DSpeedView$b */
    public static final class C6355b extends AbstractC15528u implements InterfaceC16556a<C6362a> {
        public C6355b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6362a invoke() {
            RG3DSpeedView rG3DSpeedView = RG3DSpeedView.this;
            View mInnerBgView = rG3DSpeedView.getMInnerBgView();
            mInnerBgView.getClass();
            View mInnerextraFrontView = RG3DSpeedView.this.getMInnerextraFrontView();
            mInnerextraFrontView.getClass();
            return new C6362a(rG3DSpeedView, mInnerBgView, mInnerextraFrontView);
        }
    }

    static {
        new C6354a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RG3DSpeedView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f29306g = true;
        this.f29318s = true;
        this.f29319t = C20228j.m95603a(new C6355b());
        C7080b.m37783a(context, C4662R.layout.bnav_layout_rg_3d_speed_view, this, true);
        this.f29300a = findViewById(C4662R.id.bnav_rg_speed_out_circle_bg_layout);
        this.f29302c = findViewById(C4662R.id.bnav_rg_speed_inner_circle_bg_layout);
        this.f29303d = findViewById(C4662R.id.bnav_rg_speed_inner_circle_extra_front_layout);
        this.f29301b = findViewById(C4662R.id.bnav_rg_speed_inner_circle_front_layout);
        this.f29304e = (TextView) findViewById(C4662R.id.bnav_rg_cp_cur_car_speed);
        this.f29305f = (TextView) findViewById(C4662R.id.bnav_rg_cp_cur_car_speed_unit);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.navisdk.pronavi.ui.speed.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RG3DSpeedView.m30934a(view, motionEvent);
            }
        });
        View view = this.f29302c;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f29303d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.f29300a;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    /* JADX INFO: renamed from: b */
    private final void m30935b() {
        this.f29307h = false;
        m30942h();
        if (!this.f29308i && this.f29310k) {
            m30938d();
            this.f29308i = true;
        }
        m30932a(this, false, this.f29308i, false, 4, null);
    }

    /* JADX INFO: renamed from: c */
    private final void m30937c() {
        this.f29307h = false;
        this.f29308i = false;
        m30942h();
        m30941g();
        m30932a(this, false, false, false, 4, null);
    }

    /* JADX INFO: renamed from: d */
    private final void m30938d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedView", "startGreenLightAnim: " + this.f29318s);
        }
        if (this.f29318s) {
            getAnimationHelper().m30982d();
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30939e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedView", "startOverSpeedAnim: " + this.f29318s);
        }
        if (this.f29318s) {
            getAnimationHelper().m30983e();
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30940f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedView", "startSuperOverSpeedAnim: " + this.f29318s);
        }
        if (this.f29318s) {
            getAnimationHelper().m30984f();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30941g() {
        this.f29308i = false;
        getAnimationHelper().m30979a();
    }

    private final C6362a getAnimationHelper() {
        return (C6362a) this.f29319t.getValue();
    }

    /* JADX INFO: renamed from: h */
    private final void m30942h() {
        this.f29307h = false;
        this.f29309j = false;
        getAnimationHelper().m30980b();
        getAnimationHelper().m30981c();
    }

    /* JADX INFO: renamed from: i */
    private final void m30943i() {
        this.f29309j = false;
        getAnimationHelper().m30981c();
    }

    private final void setCurSpeedColor(int i10) {
        if (this.f29311l == i10) {
            return;
        }
        this.f29311l = i10;
        TextView textView = this.f29304e;
        if (textView != null) {
            if (this.f29306g) {
                C7080b.m37791a(textView, i10);
            } else {
                textView.setTextColor(C14715a.m76421b(textView.getContext(), i10));
            }
        }
    }

    private final void setOverSpeed(boolean z10) {
        this.f29308i = false;
        m30941g();
        boolean z11 = this.f29309j;
        if (z10) {
            if (!z11) {
                m30939e();
                m30940f();
                this.f29309j = true;
                this.f29307h = true;
            }
        } else if (z11) {
            m30943i();
        }
        if (!this.f29307h) {
            m30939e();
            this.f29307h = true;
        }
        m30933a(true, this.f29308i, z10);
    }

    private final void setSpeedUnitColor(int i10) {
        if (this.f29312m == i10) {
            return;
        }
        this.f29312m = i10;
        TextView textView = this.f29305f;
        if (textView != null) {
            if (this.f29306g) {
                C7080b.m37791a(textView, i10);
            } else {
                textView.setTextColor(C14715a.m76421b(textView.getContext(), i10));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30946a(String str, boolean z10, boolean z11, boolean z12, int i10, String str2, int i11, int i12, int i13) {
        str.getClass();
        TextView textView = this.f29304e;
        if (textView != null) {
            textView.setLetterSpacing(C15526s.m79938b(str, HttpClient.ENDFLAG) ? LlmConfig.TEMPERATURE_MIN : -0.05f);
            textView.setText(str);
            textView.setTextSize(0, i10);
        }
        int iM33842a = C6727e.f31810a.m33842a(str, i11, i12, i13);
        this.f29310k = z12;
        if (!z12) {
            m30941g();
        }
        if ((z10 || iM33842a == 3) && i13 != -1) {
            setOverSpeed(z11);
        } else if (z12 && iM33842a == 2) {
            m30935b();
        } else {
            m30937c();
        }
        TextView textView2 = this.f29305f;
        if (textView2 == null) {
            return;
        }
        if (str2 == null) {
            str2 = "km/h";
        }
        textView2.setText(str2);
    }

    public final View getMInnerBgView() {
        return this.f29302c;
    }

    public final View getMInnerView() {
        return this.f29301b;
    }

    public final View getMInnerextraFrontView() {
        return this.f29303d;
    }

    public final View getMOutView() {
        return this.f29300a;
    }

    public final void setBg(int i10) {
        if (this.f29313n == i10) {
            return;
        }
        this.f29313n = i10;
        if (!this.f29306g) {
            setBackgroundResource(i10);
        } else if (i10 != 0) {
            C7080b.m37787a(this, i10);
        } else {
            C7080b.m37786a(this);
            setBackgroundResource(i10);
        }
    }

    public final void setInnerBgRes(int i10) {
        if (this.f29314o == i10) {
            return;
        }
        this.f29314o = i10;
        View view = this.f29301b;
        if (view != null) {
            if (!this.f29306g) {
                view.setBackgroundResource(i10);
            } else if (i10 != 0) {
                C7080b.m37787a(view, i10);
            } else {
                C7080b.m37786a(view);
                view.setBackgroundResource(i10);
            }
        }
    }

    public final void setInnerBgViewBgRes(int i10) {
        if (this.f29315p == i10) {
            return;
        }
        this.f29315p = i10;
        View view = this.f29302c;
        if (view != null) {
            if (!this.f29306g) {
                view.setBackgroundResource(i10);
            } else if (i10 == 0) {
                C7080b.m37786a(view);
                view.setBackgroundResource(i10);
            } else {
                C7080b.m37787a(view, i10);
            }
            view.setAlpha(this.f29307h ? 0.4f : 1.0f);
            view.setVisibility(i10 == 0 ? 8 : 0);
        }
    }

    public final void setInnerExtraFrontBgRes(int i10) {
        if (this.f29316q == i10) {
            return;
        }
        this.f29316q = i10;
        View view = this.f29303d;
        if (view != null) {
            if (!this.f29306g) {
                view.setBackgroundResource(i10);
            } else if (i10 == 0) {
                C7080b.m37786a(view);
                view.setBackgroundResource(i10);
            } else {
                C7080b.m37787a(view, i10);
            }
            view.setVisibility(i10 == 0 ? 8 : 0);
        }
    }

    public final void setMInnerBgView(View view) {
        this.f29302c = view;
    }

    public final void setMInnerView(View view) {
        this.f29301b = view;
    }

    public final void setMInnerextraFrontView(View view) {
        this.f29303d = view;
    }

    public final void setMOutView(View view) {
        this.f29300a = view;
    }

    public final void setOuterViewBgRes(int i10) {
        View view;
        if (this.f29317r == i10 || (view = this.f29300a) == null) {
            return;
        }
        this.f29317r = i10;
        if (!this.f29306g) {
            view.setBackgroundResource(i10);
        } else if (i10 == 0) {
            C7080b.m37786a(view);
            view.setBackgroundResource(i10);
        } else {
            C7080b.m37787a(view, i10);
        }
        view.setVisibility(i10 == 0 ? 8 : 0);
    }

    public final void setSupportAnimator(boolean z10) {
        this.f29318s = z10;
        if (z10) {
            return;
        }
        m30941g();
        m30942h();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.RG3DSpeedView$a */
    public static final class C6354a {
        public /* synthetic */ C6354a(C15509j c15509j) {
            this();
        }

        private C6354a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public int m30948c(boolean z10, boolean z11) {
        if (z10 && z11) {
            return C4662R.drawable.bn_rg_ic_3d_speed_super_over;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public int m30947b(boolean z10, boolean z11) {
        if (z10) {
            return C4662R.drawable.bn_rg_ic_3d_speed_over_inner;
        }
        return C4662R.drawable.bnav_3d_speed_view_inner_circle_bg;
    }

    /* JADX INFO: renamed from: d */
    public int m30949d(boolean z10, boolean z11) {
        if (z10) {
            return C4662R.drawable.bn_rg_ic_3d_speed_over_inner;
        }
        if (z11) {
            return C4662R.drawable.bn_rg_ic_3d_speed_green_inner;
        }
        return C4662R.drawable.bn_rg_ic_3d_speed_normal_inner;
    }

    /* JADX INFO: renamed from: e */
    public int m30950e(boolean z10, boolean z11) {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public int m30951f(boolean z10, boolean z11) {
        if (z10) {
            return C4662R.color.bnav_3d_speed_view_over_speed_text_color;
        }
        if (z11) {
            return C4662R.color.bnav_3d_speed_view_green_speed_text_color;
        }
        return C4662R.color.bnav_3d_speed_view_normal_speed_text_color;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m30934a(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m30932a(RG3DSpeedView rG3DSpeedView, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: setViewStyle");
            return;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        rG3DSpeedView.m30933a(z10, z11, z12);
    }

    /* JADX INFO: renamed from: a */
    private final void m30933a(boolean z10, boolean z11, boolean z12) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DSpeedView", "setViewStyle: " + z10);
        }
        setBg(m30944a(z10, z11));
        setOuterViewBgRes(m30950e(z10, z11));
        setInnerBgViewBgRes(m30947b(z10, z11));
        setInnerExtraFrontBgRes(m30948c(z10, z12));
        setInnerBgRes(m30949d(z10, z11));
        setCurSpeedColor(m30951f(z10, z11));
        setSpeedUnitColor(m30951f(z10, z11));
    }

    /* JADX INFO: renamed from: a */
    public final void m30945a() {
        m30941g();
        m30942h();
    }

    /* JADX INFO: renamed from: a */
    public int m30944a(boolean z10, boolean z11) {
        return C4662R.drawable.bnav_3d_speed_view_out_circle_bg;
    }

    public /* synthetic */ RG3DSpeedView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RG3DSpeedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
