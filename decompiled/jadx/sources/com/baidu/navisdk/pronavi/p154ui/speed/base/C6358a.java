package com.baidu.navisdk.pronavi.p154ui.speed.base;

import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.speed.helper.C6365d;
import com.baidu.navisdk.pronavi.p154ui.speed.helper.InterfaceC6366e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p402j1.C14715a;
import p614rp.C18237m;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.base.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6358a extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private C5978b f29321a;

    /* JADX INFO: renamed from: b */
    private View f29322b;

    /* JADX INFO: renamed from: c */
    private View f29323c;

    /* JADX INFO: renamed from: d */
    private View f29324d;

    /* JADX INFO: renamed from: e */
    private View f29325e;

    /* JADX INFO: renamed from: f */
    private TextView f29326f;

    /* JADX INFO: renamed from: g */
    private TextView f29327g;

    /* JADX INFO: renamed from: h */
    private boolean f29328h;

    /* JADX INFO: renamed from: i */
    private boolean f29329i;

    /* JADX INFO: renamed from: j */
    private int f29330j;

    /* JADX INFO: renamed from: k */
    private int f29331k;

    /* JADX INFO: renamed from: l */
    private int f29332l;

    /* JADX INFO: renamed from: m */
    private int f29333m;

    /* JADX INFO: renamed from: n */
    private int f29334n;

    /* JADX INFO: renamed from: o */
    private int f29335o;

    /* JADX INFO: renamed from: p */
    private int f29336p;

    /* JADX INFO: renamed from: q */
    private Typeface f29337q;

    /* JADX INFO: renamed from: r */
    private boolean f29338r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC20227i f29339s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.base.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<InterfaceC6366e> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC6366e invoke() {
            return C6358a.this.getRealAnimationHelper();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6358a(C5978b c5978b, AttributeSet attributeSet, int i10) {
        super(c5978b.mo20774a(), attributeSet, i10);
        c5978b.getClass();
        this.f29321a = c5978b;
        this.f29328h = true;
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
        typefaceDefaultFromStyle.getClass();
        this.f29337q = typefaceDefaultFromStyle;
        this.f29338r = true;
        this.f29339s = C20228j.m95603a(new b());
        mo28867a(this.f29321a);
        this.f29322b = findViewById(C4662R.id.bnav_rg_speed_out_circle_bg_layout);
        this.f29324d = findViewById(C4662R.id.bnav_rg_speed_inner_circle_bg_layout);
        this.f29323c = findViewById(C4662R.id.bnav_rg_speed_inner_circle_front_layout);
        this.f29325e = findViewById(C4662R.id.bnav_rg_speed_inner_circle_base_bg_layout);
        this.f29326f = (TextView) findViewById(C4662R.id.bnav_rg_cp_cur_car_speed);
        this.f29327g = (TextView) findViewById(C4662R.id.bnav_rg_cp_cur_car_speed_unit);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.navisdk.pronavi.ui.speed.base.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C6358a.m30953a(view, motionEvent);
            }
        });
        View view = this.f29324d;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f29325e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.f29322b;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        m30952a(this, "0", false, 0, null, 12, null);
    }

    /* JADX INFO: renamed from: b */
    private final void m30954b() {
        this.f29329i = false;
        m30958e();
        setViewStyle(false);
    }

    /* JADX INFO: renamed from: c */
    private final void m30956c() {
        if (!this.f29329i) {
            m30957d();
        }
        this.f29329i = true;
        setViewStyle(true);
    }

    /* JADX INFO: renamed from: d */
    private final void m30957d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSpeedView", "startOverSpeedAnim: " + this.f29338r);
        }
        if (this.f29338r) {
            getAnimationHelper().startAnimation();
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30958e() {
        this.f29329i = false;
        getAnimationHelper().mo31008a();
    }

    private final InterfaceC6366e getAnimationHelper() {
        return (InterfaceC6366e) this.f29339s.getValue();
    }

    private final void setCurSpeedColor(int i10) {
        if (this.f29330j == i10) {
            return;
        }
        this.f29330j = i10;
        TextView textView = this.f29326f;
        if (textView != null) {
            if (this.f29328h) {
                mo28878a(textView, i10);
            } else {
                textView.setTextColor(C14715a.m76421b(textView.getContext(), i10));
            }
        }
    }

    private final void setSpeedUnitColor(int i10) {
        if (this.f29331k == i10) {
            return;
        }
        this.f29331k = i10;
        TextView textView = this.f29327g;
        if (textView != null) {
            if (this.f29328h) {
                mo28878a(textView, i10);
            } else {
                textView.setTextColor(C14715a.m76421b(textView.getContext(), i10));
            }
        }
    }

    private final void setSpeedUnitStyle(Typeface typeface) {
        if (C15526s.m79938b(this.f29337q, typeface)) {
            return;
        }
        this.f29337q = typeface;
        TextView textView = this.f29327g;
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private final void setViewStyle(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSpeedView", "setViewStyle: " + z10);
        }
        setBg(mo28875a(z10));
        setOuterViewBgRes(mo30293e(z10));
        setInnerBgViewBgRes(m30961c(z10));
        setInnerBaseBgViewBgRes(mo30291b(z10));
        setInnerBgRes(mo30292d(z10));
        setCurSpeedColor(mo30294f(z10));
        setSpeedUnitColor(mo30294f(z10));
        setSpeedUnitStyle(getSpeedUnitStyle());
    }

    /* JADX INFO: renamed from: a */
    public final void m30960a(String str, boolean z10, int i10, String str2) {
        str.getClass();
        TextView textView = this.f29326f;
        if (textView != null) {
            textView.setLetterSpacing(C15526s.m79938b(str, HttpClient.ENDFLAG) ? LlmConfig.TEMPERATURE_MIN : -0.05f);
            textView.setText(str);
            if (i10 == 0) {
                i10 = getDefaultSpeedSize();
            }
            textView.setTextSize(0, i10);
        }
        if (z10) {
            m30956c();
        } else {
            m30954b();
        }
        TextView textView2 = this.f29327g;
        if (textView2 == null) {
            return;
        }
        if (str2 == null) {
            str2 = "km/h";
        }
        textView2.setText(str2);
    }

    /* JADX INFO: renamed from: f */
    public int mo30294f(boolean z10) {
        return z10 ? C4662R.color.bnav_speed_view_over_speed_text_color : C4662R.color.bnav_smart_green_light_text_color;
    }

    public int getDefaultSpeedSize() {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_speed_text_size);
    }

    public int getLayoutId() {
        return C4662R.layout.bnav_layout_rg_speed_view;
    }

    public final View getMInnerBaseBgView() {
        return this.f29325e;
    }

    public final View getMInnerBgView() {
        return this.f29324d;
    }

    public final View getMInnerView() {
        return this.f29323c;
    }

    public final View getMOutView() {
        return this.f29322b;
    }

    public InterfaceC6366e getRealAnimationHelper() {
        View view = this.f29323c;
        view.getClass();
        return new C6365d(this, view);
    }

    public Typeface getSpeedUnitStyle() {
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
        typefaceDefaultFromStyle.getClass();
        return typefaceDefaultFromStyle;
    }

    public final C5978b getUiContext() {
        return this.f29321a;
    }

    public final void setBg(int i10) {
        if (this.f29332l == i10) {
            return;
        }
        this.f29332l = i10;
        if (!this.f29328h) {
            setBackgroundResource(i10);
        } else if (i10 != 0) {
            mo28877a(this, i10);
        } else {
            mo28876a(this);
            setBackgroundResource(i10);
        }
    }

    public final void setInnerBaseBgViewBgRes(int i10) {
        if (this.f29335o == i10) {
            return;
        }
        this.f29335o = i10;
        View view = this.f29325e;
        if (view != null) {
            if (!this.f29328h) {
                view.setBackgroundResource(i10);
            } else if (i10 == 0) {
                mo28876a(view);
                view.setBackgroundResource(i10);
            } else {
                mo28877a(view, i10);
            }
            view.setVisibility(i10 == 0 ? 8 : 0);
        }
    }

    public final void setInnerBgRes(int i10) {
        if (this.f29333m == i10) {
            return;
        }
        this.f29333m = i10;
        View view = this.f29323c;
        if (view != null) {
            if (!this.f29328h) {
                view.setBackgroundResource(i10);
            } else if (i10 != 0) {
                mo28877a(view, i10);
            } else {
                mo28876a(view);
                view.setBackgroundResource(i10);
            }
        }
    }

    public final void setInnerBgViewBgRes(int i10) {
        if (this.f29334n == i10) {
            return;
        }
        this.f29334n = i10;
        View view = this.f29324d;
        if (view != null) {
            if (!this.f29328h) {
                view.setBackgroundResource(i10);
            } else if (i10 == 0) {
                mo28876a(view);
                view.setBackgroundResource(i10);
            } else {
                mo28877a(view, i10);
            }
            view.setVisibility(i10 == 0 ? 8 : 0);
        }
    }

    public final void setMInnerBaseBgView(View view) {
        this.f29325e = view;
    }

    public final void setMInnerBgView(View view) {
        this.f29324d = view;
    }

    public final void setMInnerView(View view) {
        this.f29323c = view;
    }

    public final void setMOutView(View view) {
        this.f29322b = view;
    }

    public final void setOuterViewBgRes(int i10) {
        View view;
        if (this.f29336p == i10 || (view = this.f29322b) == null) {
            return;
        }
        this.f29336p = i10;
        if (!this.f29328h) {
            view.setBackgroundResource(i10);
        } else if (i10 == 0) {
            mo28876a(view);
            view.setBackgroundResource(i10);
        } else {
            mo28877a(view, i10);
        }
        view.setVisibility(i10 == 0 ? 8 : 0);
    }

    public final void setSupportAnimator(boolean z10) {
        this.f29338r = z10;
        if (z10) {
            return;
        }
        m30958e();
    }

    public final void setUiContext(C5978b c5978b) {
        c5978b.getClass();
        this.f29321a = c5978b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.base.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public int mo30291b(boolean z10) {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public int mo30293e(boolean z10) {
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public int m30961c(boolean z10) {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int mo30292d(boolean z10) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m30953a(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void mo28867a(C5978b c5978b) {
        c5978b.getClass();
        C7080b.m37783a(c5978b.mo20774a(), getLayoutId(), this, true);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m30952a(C6358a c6358a, String str, boolean z10, int i10, String str2, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: setCurSpeed");
            return;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        if ((i11 & 8) != 0) {
            str2 = "km/h";
        }
        c6358a.m30960a(str, z10, i10, str2);
    }

    /* JADX INFO: renamed from: a */
    public int mo28875a(boolean z10) {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m30959a() {
        m30958e();
    }

    /* JADX INFO: renamed from: a */
    public void mo28878a(TextView textView, int i10) {
        textView.getClass();
        C7080b.m37791a(textView, i10);
    }

    /* JADX INFO: renamed from: a */
    public void mo28877a(View view, int i10) {
        view.getClass();
        C7080b.m37787a(view, i10);
    }

    /* JADX INFO: renamed from: a */
    public void mo28876a(View view) {
        view.getClass();
        C7080b.m37786a(view);
    }
}
