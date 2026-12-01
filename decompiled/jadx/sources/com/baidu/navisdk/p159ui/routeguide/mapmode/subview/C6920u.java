package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.module.pronavi.model.C5246b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j;
import com.baidu.navisdk.p159ui.routeguide.model.C6950u;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNFlowLayout;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.carlife.controller.C6122b;
import com.baidu.navisdk.pronavi.p154ui.carlife.controller.InterfaceC6123c;
import com.baidu.navisdk.pronavi.p154ui.carlife.controller.ViewOnKeyListenerC6121a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.C7377c;
import com.baidu.navisdk.util.navimageloader.InterfaceC7379e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u */
/* JADX INFO: loaded from: classes3.dex */
public class C6920u extends AbstractC6919t {

    /* JADX INFO: renamed from: A */
    private ImageView f33340A;

    /* JADX INFO: renamed from: A0 */
    private boolean f33341A0;

    /* JADX INFO: renamed from: B */
    private TextView f33342B;

    /* JADX INFO: renamed from: B0 */
    private List<k> f33343B0;

    /* JADX INFO: renamed from: C */
    private TextView f33344C;

    /* JADX INFO: renamed from: C0 */
    private l f33345C0;

    /* JADX INFO: renamed from: D */
    private TextView f33346D;

    /* JADX INFO: renamed from: D0 */
    private j f33347D0;

    /* JADX INFO: renamed from: E */
    private TextView f33348E;

    /* JADX INFO: renamed from: E0 */
    private ArrayList<ImageView> f33349E0;

    /* JADX INFO: renamed from: F */
    private View f33350F;

    /* JADX INFO: renamed from: F0 */
    private C5249e f33351F0;

    /* JADX INFO: renamed from: G */
    private CharSequence f33352G;

    /* JADX INFO: renamed from: G0 */
    protected boolean f33353G0;

    /* JADX INFO: renamed from: H */
    private String f33354H;

    /* JADX INFO: renamed from: H0 */
    private boolean f33355H0;

    /* JADX INFO: renamed from: I */
    private CharSequence f33356I;

    /* JADX INFO: renamed from: I0 */
    private boolean f33357I0;

    /* JADX INFO: renamed from: J */
    private CharSequence f33358J;

    /* JADX INFO: renamed from: J0 */
    private boolean f33359J0;

    /* JADX INFO: renamed from: K */
    private int f33360K;

    /* JADX INFO: renamed from: K0 */
    private boolean f33361K0;

    /* JADX INFO: renamed from: L */
    private int f33362L;

    /* JADX INFO: renamed from: L0 */
    private boolean f33363L0;

    /* JADX INFO: renamed from: M */
    private int f33364M;

    /* JADX INFO: renamed from: N */
    private int f33365N;

    /* JADX INFO: renamed from: O */
    private RelativeLayout f33366O;

    /* JADX INFO: renamed from: P */
    private RelativeLayout f33367P;

    /* JADX INFO: renamed from: Q */
    private TextView f33368Q;

    /* JADX INFO: renamed from: R */
    private TextView f33369R;

    /* JADX INFO: renamed from: S */
    private TextView f33370S;

    /* JADX INFO: renamed from: T */
    private BNFlowLayout f33371T;

    /* JADX INFO: renamed from: U */
    private View f33372U;

    /* JADX INFO: renamed from: V */
    private View f33373V;

    /* JADX INFO: renamed from: W */
    private View f33374W;

    /* JADX INFO: renamed from: X */
    private TextView f33375X;

    /* JADX INFO: renamed from: Y */
    private ImageView f33376Y;

    /* JADX INFO: renamed from: Z */
    private ImageView f33377Z;

    /* JADX INFO: renamed from: a0 */
    private ImageView f33378a0;

    /* JADX INFO: renamed from: b0 */
    private ImageView f33379b0;

    /* JADX INFO: renamed from: c0 */
    private ImageView f33380c0;

    /* JADX INFO: renamed from: d0 */
    private ImageView f33381d0;

    /* JADX INFO: renamed from: e0 */
    private View f33382e0;

    /* JADX INFO: renamed from: f0 */
    private String f33383f0;

    /* JADX INFO: renamed from: g0 */
    private String f33384g0;

    /* JADX INFO: renamed from: h0 */
    private int f33385h0;

    /* JADX INFO: renamed from: i0 */
    private int f33386i0;

    /* JADX INFO: renamed from: j0 */
    private int f33387j0;

    /* JADX INFO: renamed from: k0 */
    private Drawable f33388k0;

    /* JADX INFO: renamed from: l0 */
    private Drawable f33389l0;

    /* JADX INFO: renamed from: m0 */
    private Drawable f33390m0;

    /* JADX INFO: renamed from: n0 */
    private int f33391n0;

    /* JADX INFO: renamed from: o0 */
    private final LinearLayout f33392o0;

    /* JADX INFO: renamed from: p0 */
    private final LinearLayout f33393p0;

    /* JADX INFO: renamed from: q0 */
    private final TextView f33394q0;

    /* JADX INFO: renamed from: r0 */
    private final LinearLayout f33395r0;

    /* JADX INFO: renamed from: s0 */
    private String f33396s0;

    /* JADX INFO: renamed from: t0 */
    private C7376b f33397t0;

    /* JADX INFO: renamed from: u0 */
    private InterfaceC7379e f33398u0;

    /* JADX INFO: renamed from: v0 */
    private String f33399v0;

    /* JADX INFO: renamed from: w0 */
    private boolean f33400w0;

    /* JADX INFO: renamed from: x */
    private LinearLayout f33401x;

    /* JADX INFO: renamed from: x0 */
    private boolean f33402x0;

    /* JADX INFO: renamed from: y */
    private RelativeLayout f33403y;

    /* JADX INFO: renamed from: y0 */
    private C6950u f33404y0;

    /* JADX INFO: renamed from: z */
    private LinearLayout f33405z;

    /* JADX INFO: renamed from: z0 */
    private boolean f33406z0;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$a */
    public class a implements View.OnClickListener {
        public a(C6920u c6920u) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$b */
    public class b implements AbstractC6919t.c {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: a */
        public void mo35845a() {
            if (C6920u.this.f33400w0) {
                C6828x.m34987a().m35352t1();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: b */
        public void mo35846b() {
            C6920u.this.m36248d0();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: c */
        public void mo35847c() {
            if (C6823s.m34780f0().m34881b(C6920u.this.f33404y0)) {
                return;
            }
            C6828x.m34987a().m35204U();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: d */
        public void mo35848d() {
            C6920u.this.m36263l0();
            C6920u.this.m36262k0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMOperableNotificationView", "click cancel");
            }
            C6920u.this.f33355H0 = true;
            C6920u.this.mo30391a(1, (Bundle) null);
            if (C6920u.this.f33345C0 != null) {
                C6920u.this.f33345C0.mo27476b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMOperableNotificationView", "click confirm");
            }
            C6920u.this.f33355H0 = true;
            C6920u.this.mo30391a(1, (Bundle) null);
            if (C6920u.this.f33345C0 != null) {
                C6920u.this.f33345C0.mo27477c();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMOperableNotificationView", "click mid");
            }
            C6920u.this.f33355H0 = true;
            C6920u.this.mo30391a(1, (Bundle) null);
            if (C6920u.this.f33345C0 != null) {
                C6920u.this.f33345C0.mo30700d();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6920u.this.f33355H0 = true;
            j jVar = C6920u.this.f33347D0;
            C6920u c6920u = C6920u.this;
            if (jVar != null) {
                c6920u.f33347D0.mo34161a();
            } else if (c6920u.f33345C0 != null) {
                C6920u.this.f33345C0.mo27476b();
            }
            C6920u.this.mo30391a(1, (Bundle) null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$g */
    public class g implements View.OnTouchListener {
        public g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("onTouchView: needResetWhenTouchView = ");
                sb2.append(C6920u.this.f33404y0 == null ? null : Boolean.valueOf(C6920u.this.f33404y0.f33815m));
                enumC7268i.m38122e("RGMMOperableNotificationView", sb2.toString());
            }
            if (C6920u.this.f33404y0 == null || C6920u.this.f33404y0.f33805c <= 0 || !C6920u.this.f33404y0.f33815m) {
                return false;
            }
            C6920u.this.f33404y0.m36817b();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$h */
    public class h extends AbstractRunnableC7425b {
        public h(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6920u.this.m36259i0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$i */
    public class i implements InterfaceC6123c {
        public i() {
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.carlife.controller.InterfaceC6123c
        /* JADX INFO: renamed from: a */
        public int mo29868a() {
            return 1;
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.carlife.controller.InterfaceC6123c
        /* JADX INFO: renamed from: b */
        public List<View> mo29869b() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(C6920u.this.f33370S);
            arrayList.add(C6920u.this.f33368Q);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo34161a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$k */
    public static final class k {

        /* JADX INFO: renamed from: a */
        public String f33415a;

        /* JADX INFO: renamed from: b */
        public int f33416b = C7080b.m37796b(C4662R.color.nsdk_rg_operable_notification_label_border);

        /* JADX INFO: renamed from: c */
        public int f33417c = C7080b.m37796b(C4662R.color.nsdk_rg_operable_notification_subtitle);

        /* JADX INFO: renamed from: d */
        public int f33418d = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_12dp);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.u$l */
    public static abstract class l {
        /* JADX INFO: renamed from: a */
        public abstract void mo27475a();

        /* JADX INFO: renamed from: a */
        public void mo27642a(Bundle bundle) {
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo27476b();

        /* JADX INFO: renamed from: c */
        public abstract void mo27477c();

        /* JADX INFO: renamed from: d */
        public void mo30700d() {
        }
    }

    public C6920u(Context context, ViewGroup viewGroup, int i10) {
        super(context, viewGroup);
        this.f33401x = null;
        this.f33403y = null;
        this.f33405z = null;
        this.f33340A = null;
        this.f33342B = null;
        this.f33344C = null;
        this.f33346D = null;
        this.f33348E = null;
        this.f33350F = null;
        this.f33352G = null;
        this.f33354H = null;
        this.f33356I = null;
        this.f33358J = null;
        this.f33360K = 0;
        this.f33362L = 0;
        this.f33364M = 0;
        this.f33365N = 0;
        this.f33366O = null;
        this.f33367P = null;
        this.f33368Q = null;
        this.f33369R = null;
        this.f33370S = null;
        this.f33371T = null;
        this.f33372U = null;
        this.f33373V = null;
        this.f33374W = null;
        this.f33375X = null;
        this.f33383f0 = null;
        this.f33384g0 = null;
        this.f33385h0 = 0;
        this.f33386i0 = 0;
        this.f33387j0 = 0;
        this.f33388k0 = null;
        this.f33389l0 = null;
        this.f33390m0 = null;
        this.f33391n0 = 0;
        this.f33392o0 = null;
        this.f33393p0 = null;
        this.f33394q0 = null;
        this.f33395r0 = null;
        this.f33396s0 = null;
        this.f33397t0 = null;
        this.f33398u0 = null;
        this.f33399v0 = null;
        this.f33400w0 = false;
        this.f33402x0 = false;
        this.f33404y0 = null;
        this.f33406z0 = false;
        this.f33341A0 = false;
        this.f33343B0 = null;
        this.f33345C0 = null;
        this.f33347D0 = null;
        this.f33353G0 = false;
        this.f33355H0 = false;
        this.f33357I0 = false;
        this.f33359J0 = false;
        this.f33361K0 = false;
        this.f33363L0 = false;
        this.f33334t = i10;
        this.f33399v0 = String.valueOf(hashCode());
        m36261j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public void m36248d0() {
        TextView textView = this.f33370S;
        if (textView != null) {
            textView.setClickable(true);
            this.f33370S.setOnClickListener(new c());
        }
        TextView textView2 = this.f33368Q;
        if (textView2 != null) {
            textView2.setClickable(true);
            this.f33368Q.setOnClickListener(new d());
        }
        TextView textView3 = this.f33369R;
        if (textView3 != null) {
            textView3.setOnClickListener(new e());
        }
        View view = this.f33382e0;
        if (view != null) {
            view.setOnClickListener(new f());
        }
        View view2 = this.f33325k;
        if (view2 != null) {
            view2.setOnTouchListener(new g());
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m36250e0() {
        Context context = this.f34374a;
        if (context == null) {
            return;
        }
        boolean z10 = C6851a.m35113X1().m35144A() == 1;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(z10 ? C4662R.dimen.navi_dimens_30dp : C4662R.dimen.navi_dimens_26dp);
        TextView textView = this.f33369R;
        boolean z11 = textView != null && textView.getVisibility() == 0;
        TextView textView2 = this.f33370S;
        boolean z12 = textView2 != null && textView2.getVisibility() == 0;
        if (z11) {
            TextView textView3 = this.f33370S;
            if (z10) {
                if (textView3 != null) {
                    ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
                    layoutParams.width = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_48dp);
                    layoutParams.height = dimensionPixelSize;
                    this.f33370S.setLayoutParams(layoutParams);
                }
            } else if (textView3 != null) {
                ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
                layoutParams2.height = dimensionPixelSize;
                if (C6378a.f29433a.m31110k()) {
                    layoutParams2.width = context.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_icar_dimens_76dp);
                } else {
                    layoutParams2.width = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_40dp);
                }
                this.f33370S.setLayoutParams(layoutParams2);
            }
        } else {
            TextView textView4 = this.f33370S;
            if (textView4 != null) {
                ViewGroup.LayoutParams layoutParams3 = textView4.getLayoutParams();
                layoutParams3.width = 0;
                layoutParams3.height = dimensionPixelSize;
                this.f33370S.setLayoutParams(layoutParams3);
            }
        }
        TextView textView5 = this.f33369R;
        if (textView5 != null) {
            ViewGroup.LayoutParams layoutParams4 = textView5.getLayoutParams();
            layoutParams4.height = dimensionPixelSize;
            this.f33369R.setLayoutParams(layoutParams4);
        }
        TextView textView6 = this.f33368Q;
        if (textView6 != null) {
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) textView6.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) c0718b).height = dimensionPixelSize;
            ((ViewGroup.MarginLayoutParams) c0718b).width = 0;
            if (z11 || z12) {
                ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = C7080b.m37805e(C4662R.dimen.navi_dimens_6dp);
                c0718b.f3346V = 1.0f;
            } else {
                ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = 0;
                c0718b.f3346V = 0.5f;
            }
            this.f33368Q.setLayoutParams(c0718b);
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m36252f0() {
        int iM35144A = C6851a.m35113X1().m35144A();
        TextView textView = this.f33342B;
        if (iM35144A == 2) {
            if (textView != null) {
                textView.setTextSize(0, this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_17dp));
            }
        } else if (textView != null) {
            textView.setTextSize(0, this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp));
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m36255g0() {
        TextView textView;
        TextView textView2;
        TextView textView3 = this.f33346D;
        if (textView3 == null || textView3.getVisibility() != 8 || (textView = this.f33348E) == null || textView.getVisibility() != 0 || (textView2 = this.f33370S) == null) {
            return;
        }
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) textView2.getLayoutParams();
        c0718b.f3397x = C4665a.m20958c().m20959a().getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_35dp);
        this.f33370S.setLayoutParams(c0718b);
    }

    /* JADX INFO: renamed from: h0 */
    private void m36257h0() {
        if (C4820j.m21710e()) {
            m36252f0();
            m36255g0();
            m36250e0();
            C7424a.m39137c(new h("adjustUI"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public void m36259i0() {
        ViewGroup.LayoutParams layoutParams;
        int iM35144A = C6851a.m35113X1().m35144A();
        View view = this.f33325k;
        if (view == null || view.getLayoutParams() == null || (layoutParams = this.f33325k.getLayoutParams()) == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMOperableNotificationView", "operable cur height = " + this.f33325k.getHeight() + "minheight = " + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_100dp));
        }
        if (iM35144A == 2 && C6378a.f29433a.m31110k() && this.f33325k.getHeight() < JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_icar_dimens_100dp)) {
            layoutParams.height = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_icar_dimens_100dp);
        }
        this.f33325k.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: j0 */
    private void m36261j0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("new RGMMOperableNotificationView type:" + this.f33334t + ",mViewID:" + this.f33399v0);
        }
        if (this.f33323i == null || this.f34374a == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM21710e = C4820j.m21710e();
        Context context = this.f34374a;
        if (zM21710e) {
            this.f33325k = C7080b.m37781a(context, C4662R.layout.nsdk_layout_rg_mapmode_operable_notification_j);
        } else {
            this.f33325k = C7080b.m37781a(context, C4662R.layout.nsdk_layout_rg_mapmode_operable_notification);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        TipTool.onCreateDebugToast(this.f34374a, "绘制时间= " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms");
        View view = this.f33325k;
        if (view == null) {
            return;
        }
        view.setOnClickListener(new a(this));
        this.f33323i.addView(this.f33325k);
        this.f33382e0 = this.f33325k.findViewById(C4662R.id.close);
        this.f33342B = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_maintitle_text);
        this.f33346D = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_subtitle_text);
        this.f33348E = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_subtitle_text_1);
        this.f33350F = this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_subtitle_split_line);
        this.f33368Q = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_confirm_text);
        this.f33369R = (TextView) this.f33325k.findViewById(C4662R.id.mid_button);
        this.f33370S = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_cancel_text);
        this.f33371T = (BNFlowLayout) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_labels);
        this.f33373V = this.f33325k.findViewById(C4662R.id.hw_service_icon_layout);
        this.f33376Y = (ImageView) this.f33325k.findViewById(C4662R.id.hw_item_icon_park);
        this.f33377Z = (ImageView) this.f33325k.findViewById(C4662R.id.hw_item_icon_petrol_station);
        this.f33378a0 = (ImageView) this.f33325k.findViewById(C4662R.id.hw_item_icon_diningroom);
        this.f33379b0 = (ImageView) this.f33325k.findViewById(C4662R.id.hw_item_icon_wc);
        this.f33380c0 = (ImageView) this.f33325k.findViewById(C4662R.id.hw_item_icon_garage);
        this.f33381d0 = (ImageView) this.f33325k.findViewById(C4662R.id.hw_item_icon_shop);
        this.f33374W = this.f33325k.findViewById(C4662R.id.bnavi_rg_hw_service_panel_empty_parking_place_container);
        this.f33375X = (TextView) this.f33325k.findViewById(C4662R.id.bnavi_rg_hw_service_panel_empty_parking_place_count);
        this.f33375X = (TextView) this.f33325k.findViewById(C4662R.id.bnavi_rg_hw_service_panel_empty_parking_place_count);
        if (!C4820j.m21710e()) {
            this.f33403y = (RelativeLayout) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_title_layout);
            this.f33340A = (ImageView) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_icon);
            this.f33344C = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_maintitle_label);
            this.f33405z = (LinearLayout) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_subtitle_layout);
            this.f33366O = (RelativeLayout) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_confirm_btn_layout);
            this.f33367P = (RelativeLayout) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_cancel_btn_layout);
            this.f33401x = (LinearLayout) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_layout);
            this.f33371T = (BNFlowLayout) this.f33325k.findViewById(C4662R.id.bnav_rg_operable_notification_labels);
            this.f33372U = this.f33325k.findViewById(C4662R.id.service_area_layout);
        }
        ArrayList<ImageView> arrayList = new ArrayList<>();
        this.f33349E0 = arrayList;
        arrayList.add(this.f33376Y);
        this.f33349E0.add(this.f33377Z);
        this.f33349E0.add(this.f33378a0);
        this.f33349E0.add(this.f33379b0);
        this.f33349E0.add(this.f33380c0);
        this.f33349E0.add(this.f33381d0);
        m36262k0();
        this.f33331q = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public void m36262k0() {
        View view = this.f33325k;
        if (view != null) {
            view.setOnTouchListener(null);
        }
        RelativeLayout relativeLayout = this.f33366O;
        if (relativeLayout == null || this.f33367P == null) {
            return;
        }
        relativeLayout.setClickable(false);
        this.f33367P.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public void m36263l0() {
        C6823s.m34780f0().m34892c(this);
    }

    /* JADX INFO: renamed from: m0 */
    private void m36264m0() {
        if (this.f33350F == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f33356I) || TextUtils.isEmpty(this.f33358J)) {
            this.f33350F.setVisibility(8);
        } else {
            this.f33350F.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m36265n0() {
        m36280a0();
        m36277a(this.f33352G);
        m36289d(this.f33354H);
        m36282b(this.f33356I);
        m36286c(this.f33358J);
        m36301j(this.f33360K);
        m36313p(this.f33362L);
        m36305l(this.f33364M);
        m36317r(this.f33365N);
        m36264m0();
        m36288d(this.f33388k0);
        m36278a(this.f33396s0, this.f33397t0, this.f33398u0);
        m36307m(this.f33391n0);
        m36287c(this.f33383f0);
        m36283b(this.f33384g0);
        m36285c(this.f33389l0);
        m36281b(this.f33390m0);
        m36299i(this.f33385h0);
        m36295g(this.f33386i0);
        m36279a(this.f33343B0);
        m36273a(this.f33351F0);
        m36294f(this.f33341A0);
    }

    /* JADX INFO: renamed from: r */
    private void m36266r(boolean z10) {
        LinearLayout.LayoutParams layoutParams;
        if (this.f33403y != null) {
            int iM37804d = z10 ? C7080b.m37804d(C4662R.dimen.navi_dimens_25dp) : C7080b.m37804d(C4662R.dimen.navi_dimens_17dp);
            this.f33403y.setPadding(0, iM37804d, 0, iM37804d);
        }
        ImageView imageView = this.f33340A;
        if (imageView != null) {
            imageView.setScaleType(z10 ? ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_CENTER);
        }
        LinearLayout linearLayout = this.f33405z;
        if (linearLayout == null || (layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams()) == null) {
            return;
        }
        layoutParams.topMargin = z10 ? C7080b.m37804d(C4662R.dimen.navi_dimens_8dp) : C7080b.m37804d(C4662R.dimen.navi_dimens_3dp);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: K */
    public void mo30386K() {
        this.f33329o = -1;
        C6950u c6950u = this.f33404y0;
        if (c6950u != null) {
            CountDownTimer countDownTimer = c6950u.f33807e;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            C6950u c6950u2 = this.f33404y0;
            c6950u2.f33812j = false;
            c6950u2.f33811i = false;
            m36284b0();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: S */
    public void mo30387S() {
        super.mo30387S();
        m36248d0();
        m36257h0();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: T */
    public void mo30388T() {
        C6823s.m34780f0().m34906d(this.f33404y0);
        C6950u c6950u = this.f33404y0;
        if (c6950u != null) {
            c6950u.m36816a();
            this.f33404y0 = null;
        }
    }

    /* JADX INFO: renamed from: U */
    public void m36267U() {
        this.f33355H0 = true;
        l lVar = this.f33345C0;
        if (lVar != null) {
            lVar.mo27475a();
        }
    }

    /* JADX INFO: renamed from: V */
    public int m36268V() {
        return 1;
    }

    /* JADX INFO: renamed from: W */
    public ImageView m36269W() {
        return this.f33340A;
    }

    /* JADX INFO: renamed from: X */
    public void mo27966X() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29104a(false);
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m36270Y() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onTouchMap: needResetWhenTouchMap = ");
            C6950u c6950u = this.f33404y0;
            sb2.append(c6950u == null ? null : Boolean.valueOf(c6950u.f33816n));
            enumC7268i.m38122e("RGMMOperableNotificationView", sb2.toString());
        }
        C6950u c6950u2 = this.f33404y0;
        if (c6950u2 == null || c6950u2.f33805c <= 0 || !c6950u2.f33816n) {
            return;
        }
        c6950u2.m36817b();
    }

    /* JADX INFO: renamed from: Z */
    public C6920u m36271Z() {
        if (!ViewOnKeyListenerC6121a.m29847f().m29852b()) {
            return this;
        }
        ViewOnKeyListenerC6121a.m29847f().m29850a(new C6122b(), new i());
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m36273a(C5249e c5249e) {
        C5246b c5246b;
        this.f33351F0 = c5249e;
        if (c5249e == null || c5249e.m24889s() != 4) {
            View view = this.f33372U;
            if (view != null) {
                view.setVisibility(8);
            }
            return this;
        }
        this.f33373V.setVisibility(0);
        this.f33374W.setVisibility(c5249e.m24892v() ? 0 : 8);
        if (!c5249e.m24892v() || (c5246b = (C5246b) c5249e.m24848a("parking_lot_info")) == null || c5246b.m24831a() <= 0) {
            this.f33374W.setVisibility(8);
        } else {
            this.f33374W.setVisibility(0);
            this.f33375X.setText(String.valueOf(c5246b.m24831a()));
        }
        C6885j.m35716a(new ArrayList(c5249e.m24887q()), this.f33349E0, C6885j.f32889a);
        return this;
    }

    /* JADX INFO: renamed from: a0 */
    public C6920u m36280a0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LinearLayout linearLayout = this.f33392o0;
        if (linearLayout != null && this.f33334t == 107 && (marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()) != null) {
            marginLayoutParams.rightMargin = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_9dp);
            this.f33392o0.requestLayout();
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6920u m36283b(String str) {
        if (this.f33370S != null && !TextUtils.isEmpty(str)) {
            this.f33384g0 = str;
            if (this.f33334t != 107 || this.f33394q0 == null) {
                C6950u c6950u = this.f33404y0;
                if (c6950u == null || c6950u.f33810h <= 0 || !c6950u.f33811i || c6950u.f33812j) {
                    this.f33370S.setText(str);
                } else {
                    this.f33370S.setText(str + " (" + this.f33404y0.f33810h + "s)");
                }
                this.f33370S.setVisibility(this.f33341A0 ? 8 : 0);
                RelativeLayout relativeLayout = this.f33367P;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
            } else {
                this.f33393p0.setVisibility(0);
                C6950u c6950u2 = this.f33404y0;
                if (c6950u2 == null || c6950u2.f33810h <= 0 || !c6950u2.f33811i || !c6950u2.f33812j) {
                    this.f33394q0.setVisibility(8);
                } else {
                    this.f33394q0.setText(" (" + this.f33404y0.f33810h + "s)");
                }
                this.f33370S.setVisibility(8);
                RelativeLayout relativeLayout2 = this.f33367P;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                    return this;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    public C6920u m36284b0() {
        if (this.f33334t == 107) {
            TextView textView = this.f33394q0;
            if (textView != null) {
                textView.setVisibility(0);
                C6950u c6950u = this.f33404y0;
                if (c6950u == null || c6950u.f33810h <= 0 || !c6950u.f33811i) {
                    this.f33394q0.setVisibility(8);
                    return this;
                }
                this.f33394q0.setText(this.f33404y0.f33810h + "s");
                return this;
            }
        } else {
            C6950u c6950u2 = this.f33404y0;
            if (c6950u2 == null || !c6950u2.f33812j) {
                if (this.f33370S != null && !TextUtils.isEmpty(this.f33384g0)) {
                    C6950u c6950u3 = this.f33404y0;
                    if (c6950u3 == null || c6950u3.f33810h <= 0 || !c6950u3.f33811i) {
                        this.f33370S.setText(this.f33384g0);
                    } else {
                        this.f33370S.setText(this.f33384g0 + " (" + this.f33404y0.f33810h + "s)");
                    }
                    this.f33370S.setVisibility(this.f33341A0 ? 8 : 0);
                }
            } else if (this.f33368Q != null && !TextUtils.isEmpty(this.f33383f0)) {
                C6950u c6950u4 = this.f33404y0;
                if (c6950u4 == null || c6950u4.f33810h <= 0 || !c6950u4.f33811i) {
                    this.f33368Q.setText(this.f33383f0);
                } else {
                    this.f33368Q.setText(this.f33383f0 + " (" + this.f33404y0.f33810h + "s)");
                }
                this.f33368Q.setVisibility(0);
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6920u m36287c(String str) {
        if (this.f33368Q != null && !TextUtils.isEmpty(str)) {
            this.f33383f0 = str;
            this.f33368Q.setText(str);
            if (this.f33334t == 107 && this.f33394q0 != null) {
                this.f33393p0.setVisibility(0);
                C6950u c6950u = this.f33404y0;
                if (c6950u == null || c6950u.f33810h <= 0 || !c6950u.f33811i || !c6950u.f33812j) {
                    this.f33394q0.setVisibility(8);
                } else {
                    this.f33394q0.setText(" (" + this.f33404y0.f33810h + "s)");
                }
                this.f33368Q.setText(str);
                this.f33368Q.setVisibility(0);
                this.f33366O.setVisibility(0);
                return this;
            }
            C6950u c6950u2 = this.f33404y0;
            if (c6950u2 == null || c6950u2.f33810h <= 0 || !c6950u2.f33811i || !c6950u2.f33812j) {
                this.f33368Q.setText(str);
            } else {
                this.f33368Q.setText(str + " (" + this.f33404y0.f33810h + "s)");
            }
            this.f33368Q.setVisibility(0);
            RelativeLayout relativeLayout = this.f33366O;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C6920u m36289d(String str) {
        this.f33354H = str;
        if (this.f33344C == null) {
            return this;
        }
        if (TextUtils.isEmpty(str)) {
            this.f33354H = null;
            this.f33344C.setVisibility(8);
            return this;
        }
        this.f33344C.setText(str);
        this.f33344C.setVisibility(0);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C6920u m36291e(String str) {
        if (this.f33369R != null && !TextUtils.isEmpty(str)) {
            this.f33369R.setText(str);
            this.f33369R.setVisibility(0);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C6920u m36293f(String str) {
        if (C4820j.m21710e()) {
            this.f33396s0 = str;
            ImageView imageView = this.f33340A;
            if (imageView != null) {
                imageView.setVisibility(0);
                ImageLoader.with(this.f34374a).load(str).placeHolder(C4662R.drawable.nsdk_icon_default_pic).into(this.f33340A);
            }
        }
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        CountDownTimer countDownTimer;
        TextView textView = this.f33342B;
        if (textView != null && TextUtils.isEmpty(textView.getText())) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMOperableNotificationView", "标题都没有，不展示了");
            }
            return false;
        }
        if (C6823s.m34780f0().m34930m(146)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMMOperableNotificationView", "当前已经存在国际化退出导航的面板了，就不触发后续消失展示的逻辑了");
            }
            return false;
        }
        mo27966X();
        C4338e.m19198E().m19219a(m36268V());
        C6823s.m34780f0().m34939s();
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37245b().m34519c();
        }
        if (this.f33404y0 == null) {
            this.f33404y0 = new C6950u(this, this.f33399v0, this.f33328n, this.f33329o, this.f33352G, this.f33354H, this.f33356I, this.f33358J, this.f33360K, this.f33362L, this.f33364M, this.f33365N, this.f33383f0, this.f33384g0, this.f33385h0, this.f33386i0, this.f33388k0, this.f33391n0, this.f33389l0, this.f33390m0, this.f33345C0, this.f33332r, this.f33333s, this.f33396s0, this.f33397t0, this.f33398u0, this.f33334t, this.f33400w0, this.f33402x0, 2, this.f33406z0, this.f33330p, this.f33387j0, this.f33343B0, this.f33351F0, this.f33353G0, this.f33357I0, this.f33341A0, this.f33359J0, this.f33361K0, this.f33363L0);
        }
        if (!C6823s.m34780f0().m34897c(this.f33404y0)) {
            C6823s.m34780f0().m34849a(this.f33404y0);
            m36241e(false);
            super.mo23955g();
            m36257h0();
        }
        C6950u c6950u = this.f33404y0;
        if (c6950u == null || (countDownTimer = c6950u.f33807e) == null || this.f33329o <= 0) {
            return true;
        }
        countDownTimer.start();
        return true;
    }

    /* JADX INFO: renamed from: h */
    public C6920u m36297h(int i10) {
        RelativeLayout relativeLayout = this.f33366O;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundResource(i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C6920u m36299i(int i10) {
        TextView textView = this.f33368Q;
        if (textView == null) {
            return this;
        }
        this.f33385h0 = i10;
        C7080b.m37791a(textView, i10);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C6920u m36301j(int i10) {
        TextView textView = this.f33342B;
        if (textView != null && i10 != -1 && !this.f33335u) {
            this.f33360K = i10;
            C7080b.m37791a(textView, i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C6920u m36304k(boolean z10) {
        this.f33357I0 = z10;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C6920u m36305l(int i10) {
        if (i10 > 0) {
            this.f33364M = i10;
            TextView textView = this.f33342B;
            if (textView != null) {
                textView.setTextSize(0, i10);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C6920u m36307m(int i10) {
        LinearLayout linearLayout = this.f33401x;
        if (linearLayout == null) {
            return this;
        }
        if (linearLayout.getBackground() == null) {
            LogUtil.m37974e("RGMMOperableNotificationView", "OperableNotification setNotificationColor, mNotificationLayout.getBackground() == null!!");
            return this;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38124f();
        }
        this.f33391n0 = i10;
        Drawable background = this.f33401x.getBackground();
        background.clearColorFilter();
        background.setColorFilter(C7080b.m37796b(i10), PorterDuff.Mode.SRC_IN);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C6920u m36309n(int i10) {
        ImageView imageView = this.f33340A;
        if (imageView != null && i10 > 0) {
            this.f33387j0 = i10;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = i10;
            layoutParams.height = i10;
            this.f33340A.setLayoutParams(layoutParams);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C6920u m36311o(int i10) {
        this.f33328n = i10;
        if (this.f33335u || i10 == 100) {
            m36307m(C4662R.color.nsdk_rg_operable_notification_background);
            m36301j(C4662R.color.nsdk_rg_operable_notification_maintitle);
            m36313p(C4662R.color.nsdk_rg_operable_notification_subtitle);
            m36317r(C7080b.m37804d(C4662R.dimen.navi_dimens_16dp));
            m36285c(C7080b.m37802c(C4662R.drawable.nsdk_note_confirm_bt_bg_selector, true));
            m36281b(C7080b.m37802c(C4662R.drawable.nsdk_note_cancel_bt_bg_selector, true));
            m36299i(C4662R.color.nsdk_note_confirm_bt_txt_selector);
            m36295g(C4662R.color.nsdk_note_cancel_bt_txt_selector);
            this.f33329o = 10000;
            return this;
        }
        if (i10 == 200) {
            m36307m(C4662R.color.nsdk_rg_operable_notification_background);
            m36301j(C4662R.color.nsdk_rg_operable_notification_maintitle);
            m36313p(C4662R.color.nsdk_rg_operable_notification_subtitle);
            m36317r(C7080b.m37804d(C4662R.dimen.navi_dimens_16dp));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(C7080b.m37778a(C4662R.color.nsdk_rg_operable_notification_middle_priority_confirm_background, true));
            gradientDrawable.setCornerRadius(ScreenUtil.getInstance().dip2px(30));
            m36285c(gradientDrawable);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(ScreenUtil.getInstance().dip2px(1), C7080b.m37778a(C4662R.color.nsdk_cl_bg_a, true));
            gradientDrawable2.setColor(C7080b.m37778a(C4662R.color.nsdk_rg_operable_notification_background, true));
            gradientDrawable2.setCornerRadius(ScreenUtil.getInstance().dip2px(30));
            m36281b(gradientDrawable2);
            m36299i(C4662R.color.nsdk_rg_operable_notification_middle_priority_confirm_text);
            m36295g(C4662R.color.nsdk_rg_operable_notification_middle_priority_cancel_text);
            this.f33329o = 15000;
            return this;
        }
        if (i10 == 300) {
            m36307m(C4662R.color.nsdk_rg_operable_notification_high_priority_background);
            m36301j(C4662R.color.nsdk_rg_operable_notification_high_priority_maintitle);
            m36313p(C4662R.color.nsdk_rg_operable_notification_high_priority_subtitle);
            m36317r(C7080b.m37804d(C4662R.dimen.navi_dimens_16dp));
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setColor(C7080b.m37778a(C4662R.color.nsdk_rg_operable_notification_high_priority_confirm_background, true));
            gradientDrawable3.setCornerRadius(ScreenUtil.getInstance().dip2px(30));
            m36285c(gradientDrawable3);
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            gradientDrawable4.setStroke(ScreenUtil.getInstance().dip2px(1), C7080b.m37778a(R.color.white, true));
            gradientDrawable4.setColor(C7080b.m37778a(C4662R.color.nsdk_rg_operable_notification_high_priority_background, true));
            gradientDrawable4.setCornerRadius(ScreenUtil.getInstance().dip2px(30));
            m36281b(gradientDrawable4);
            m36299i(C4662R.color.nsdk_rg_operable_notification_high_priority_confirm_text);
            m36295g(C4662R.color.nsdk_rg_operable_notification_high_priority_cancel_text);
            this.f33329o = 20000;
        }
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C6920u m36313p(int i10) {
        if (i10 != -1 && !this.f33335u) {
            this.f33362L = i10;
            TextView textView = this.f33346D;
            if (textView != null) {
                C7080b.m37791a(textView, i10);
            }
            TextView textView2 = this.f33348E;
            if (textView2 != null) {
                C7080b.m37791a(textView2, i10);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C6920u m36315q(int i10) {
        LinearLayout linearLayout = this.f33405z;
        if (linearLayout == null) {
            return this;
        }
        ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin = i10;
        this.f33405z.requestLayout();
        return this;
    }

    /* JADX INFO: renamed from: s */
    public C6920u m36318s(int i10) {
        LinearLayout linearLayout = this.f33392o0;
        if (linearLayout == null) {
            return this;
        }
        linearLayout.setMinimumHeight(i10);
        this.f33392o0.requestLayout();
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C6920u m36303k(int i10) {
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C6920u m36298h(boolean z10) {
        this.f33406z0 = z10;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C6920u m36300i(boolean z10) {
        this.f33330p = z10;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public void m36306l(boolean z10) {
        this.f33355H0 = z10;
    }

    /* JADX INFO: renamed from: j */
    public C6920u m36302j(boolean z10) {
        this.f33359J0 = z10;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C6920u m36316q(boolean z10) {
        ImageView imageView = this.f33340A;
        if (imageView == null) {
            return this;
        }
        imageView.setVisibility(z10 ? 0 : 8);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: e */
    public void mo36240e(Bundle bundle) {
        super.mo36240e(bundle);
        m36254g(bundle);
    }

    /* JADX INFO: renamed from: n */
    public C6920u m36310n(boolean z10) {
        this.f33363L0 = z10;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C6920u m36314p(boolean z10) {
        this.f33400w0 = z10;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C6920u m36290e(int i10) {
        this.f33329o = i10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C6920u m36288d(Drawable drawable) {
        ImageView imageView = this.f33340A;
        if (imageView != null && drawable != null) {
            this.f33388k0 = drawable;
            imageView.setImageDrawable(drawable);
            this.f33340A.setVisibility(0);
        }
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: f */
    public void mo35920f(Bundle bundle) {
        super.mo35920f(bundle);
        m36262k0();
        m36254g(bundle);
    }

    /* JADX INFO: renamed from: f */
    public C6920u m36292f(int i10) {
        LinearLayout linearLayout = this.f33395r0;
        if (linearLayout != null && i10 > 0) {
            linearLayout.getLayoutParams().height = i10;
            this.f33395r0.requestLayout();
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C6920u m36294f(boolean z10) {
        TextView textView = this.f33370S;
        if (textView == null) {
            return this;
        }
        this.f33341A0 = z10;
        textView.setVisibility(z10 ? 8 : 0);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C6920u m36308m(boolean z10) {
        this.f33353G0 = z10;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C6920u m36317r(int i10) {
        if (i10 > 0) {
            this.f33365N = i10;
            TextView textView = this.f33346D;
            if (textView != null) {
                textView.setTextSize(0, i10);
            }
            TextView textView2 = this.f33348E;
            if (textView2 != null) {
                textView2.setTextSize(0, i10);
            }
        }
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: a */
    public void mo30391a(int i10, Bundle bundle) {
        CountDownTimer countDownTimer;
        if (i10 != 3 && (countDownTimer = this.f33404y0.f33807e) != null) {
            countDownTimer.cancel();
        }
        super.mo30391a(i10, bundle);
        m36239d(false);
        m36262k0();
        m36272a((View.OnClickListener) null);
        ViewOnKeyListenerC6121a.m29847f().m29848a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
    }

    /* JADX INFO: renamed from: a */
    public C6920u m36277a(CharSequence charSequence) {
        if (this.f33342B != null && !TextUtils.isEmpty(charSequence)) {
            this.f33352G = charSequence;
            if (this.f33335u) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append(this.f33352G);
                if (!TextUtils.isEmpty(this.f33354H)) {
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.append((CharSequence) this.f33354H);
                    int length = spannableStringBuilder.length();
                    int length2 = length - this.f33354H.length();
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#00C093")), length2, length, 34);
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(C7080b.m37804d(C4662R.dimen.navi_dimens_14dp)), length2, length, 34);
                }
                this.f33342B.setText(spannableStringBuilder);
            } else {
                this.f33342B.setText(charSequence);
            }
            this.f33342B.setVisibility(0);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m36278a(String str, C7376b c7376b, InterfaceC7379e interfaceC7379e) {
        if (this.f33340A == null) {
            return this;
        }
        this.f33396s0 = str;
        this.f33397t0 = c7376b;
        this.f33398u0 = interfaceC7379e;
        C7377c.m38836d().m38841a(str, this.f33340A, c7376b, interfaceC7379e);
        this.f33340A.setVisibility(0);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m36276a(l lVar) {
        this.f33345C0 = lVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m36272a(View.OnClickListener onClickListener) {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGXDVoiceComponent").m19123a(1112).m19132b("close_click_listener", onClickListener).m19126a();
        }
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: a */
    public C6920u mo35843a(AbstractC6919t.e eVar) {
        this.f33332r = eVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m36274a(AbstractC6919t.d dVar) {
        this.f33333s = dVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m36279a(List<k> list) {
        this.f33343B0 = list;
        if (this.f33371T != null) {
            if (list != null && list.size() > 0) {
                this.f33371T.setVisibility(0);
                m36245b(list);
                m36266r(true);
                return this;
            }
            this.f33371T.setVisibility(8);
            m36266r(false);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m36275a(j jVar) {
        this.f33347D0 = jVar;
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
        m36265n0();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m36263l0();
        super.mo23860b();
    }

    /* JADX INFO: renamed from: b */
    public C6920u m36282b(CharSequence charSequence) {
        if (this.f33346D != null && !TextUtils.isEmpty(charSequence) && C4820j.m21710e()) {
            this.f33356I = charSequence;
            this.f33346D.setText(charSequence);
            this.f33346D.setVisibility(0);
            m36264m0();
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6920u m36286c(CharSequence charSequence) {
        if (this.f33348E != null && !TextUtils.isEmpty(charSequence) && C4820j.m21710e()) {
            this.f33358J = charSequence;
            this.f33348E.setText(charSequence);
            this.f33348E.setVisibility(0);
            m36264m0();
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6920u m36281b(Drawable drawable) {
        if (this.f33367P != null && drawable != null && (!this.f33335u || !C4820j.m21710e())) {
            this.f33390m0 = drawable;
            this.f33367P.setBackgroundDrawable(drawable);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6920u m36285c(Drawable drawable) {
        if (this.f33366O != null && drawable != null && (!this.f33335u || !C4820j.m21710e())) {
            this.f33389l0 = drawable;
            this.f33366O.setBackgroundDrawable(drawable);
        }
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    private void m36245b(List<k> list) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp);
        int dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp);
        int dimensionPixelSize3 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_2dp);
        layoutParams.setMargins(0, 0, dimensionPixelSize, 0);
        BNFlowLayout bNFlowLayout = this.f33371T;
        if (bNFlowLayout != null) {
            bNFlowLayout.removeAllViews();
        }
        for (k kVar : list) {
            TextView textView = new TextView(this.f34374a);
            textView.setText(kVar.f33415a);
            textView.setGravity(17);
            textView.setPadding(dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize3);
            textView.setTextColor(kVar.f33417c);
            textView.setTextSize(0, kVar.f33418d);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setStroke(1, kVar.f33416b);
            gradientDrawable.setCornerRadius(ScreenUtil.getInstance().dip2px(2));
            textView.setBackground(gradientDrawable);
            BNFlowLayout bNFlowLayout2 = this.f33371T;
            if (bNFlowLayout2 != null) {
                bNFlowLayout2.addView(textView, layoutParams);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public C6920u m36312o(boolean z10) {
        this.f33361K0 = z10;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m36296g(boolean z10) {
    }

    /* JADX INFO: renamed from: g */
    private void m36254g(Bundle bundle) {
        l lVar;
        if (this.f33355H0 || (lVar = this.f33345C0) == null) {
            return;
        }
        this.f33355H0 = true;
        lVar.mo27642a(bundle);
    }

    /* JADX INFO: renamed from: g */
    public C6920u m36295g(int i10) {
        TextView textView = this.f33370S;
        if (textView != null && !this.f33335u) {
            this.f33386i0 = i10;
            C7080b.m37791a(textView, i10);
        }
        return this;
    }
}
