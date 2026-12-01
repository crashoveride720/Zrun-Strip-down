package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapapi.UIMsg;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.p159ui.routeguide.model.C6947r;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.q */
/* JADX INFO: loaded from: classes3.dex */
public class C6907q extends AbstractC7059d implements InterfaceC4721a {

    /* JADX INFO: renamed from: A */
    private int f33226A;

    /* JADX INFO: renamed from: B */
    private final InterfaceC1017b0<ArrayList<Integer>> f33227B;

    /* JADX INFO: renamed from: C */
    private final InterfaceC1017b0<Integer> f33228C;

    /* JADX INFO: renamed from: D */
    private C5588d f33229D;

    /* JADX INFO: renamed from: E */
    private int f33230E;

    /* JADX INFO: renamed from: i */
    private C5978b f33231i;

    /* JADX INFO: renamed from: j */
    private C5543m f33232j;

    /* JADX INFO: renamed from: k */
    private LifecycleOwner f33233k;

    /* JADX INFO: renamed from: l */
    private ViewGroup f33234l;

    /* JADX INFO: renamed from: m */
    private ViewGroup f33235m;

    /* JADX INFO: renamed from: n */
    private ViewGroup f33236n;

    /* JADX INFO: renamed from: o */
    private int f33237o;

    /* JADX INFO: renamed from: p */
    private int f33238p;

    /* JADX INFO: renamed from: q */
    private int f33239q;

    /* JADX INFO: renamed from: r */
    private SparseArray<ViewGroup> f33240r;

    /* JADX INFO: renamed from: s */
    private SparseArray<ImageView> f33241s;

    /* JADX INFO: renamed from: t */
    private int f33242t;

    /* JADX INFO: renamed from: u */
    private boolean f33243u;

    /* JADX INFO: renamed from: v */
    private boolean f33244v;

    /* JADX INFO: renamed from: w */
    private int f33245w;

    /* JADX INFO: renamed from: x */
    private boolean f33246x;

    /* JADX INFO: renamed from: y */
    private InterfaceC5953a f33247y;

    /* JADX INFO: renamed from: z */
    private Runnable f33248z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.q$a */
    public class a implements InterfaceC1017b0<ArrayList<Integer>> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<Integer> arrayList) {
            if (C6907q.this.m36121l0()) {
                C6907q.this.m36145a(arrayList);
                C6851a.m35113X1().m35243a(7, true, 2);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.q$b */
    public class b implements InterfaceC1017b0<Integer> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMLaneLineView", "onChanged: " + num);
            }
            C6907q.this.f33230E = num.intValue();
            int iIntValue = num.intValue();
            C6907q c6907q = C6907q.this;
            if (iIntValue == 1) {
                c6907q.m36120l(8);
            } else {
                c6907q.m36120l(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.q$c */
    public class c implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f33251a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Animation f33252b;

        public c(C6907q c6907q, View view, Animation animation) {
            this.f33251a = view;
            this.f33252b = animation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f33251a.startAnimation(this.f33252b);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.q$d */
    public class d implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f33253a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Animation f33254b;

        public d(C6907q c6907q, View view, Animation animation) {
            this.f33253a = view;
            this.f33254b = animation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f33253a.startAnimation(this.f33254b);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.q$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4330h c4330hM19126a;
            C6907q.this.m36125o0();
            if (C6828x.m34987a().m35163G0()) {
                if (C6828x.m34987a().m35363x0() || !C6828x.m34987a().m35369z0()) {
                    C6907q.this.m36147b0();
                } else {
                    int iM27001d = C6907q.this.f33232j != null ? C6907q.this.f33232j.m27001d() : 0;
                    if (EnumC7268i.PRO_NAV.m38120d()) {
                        StringBuilder sb2 = new StringBuilder("updateMarginTopForAssistViewIsDisplayed,是否需要移动车道线，mLineNumber = ");
                        sb2.append(iM27001d);
                        sb2.append(", isShowLaneLineView = ");
                        sb2.append(C6907q.this.m36121l0());
                        sb2.append(", mLaneLineView.getVisibility() = ");
                        sb2.append(C6907q.this.f33236n.getVisibility() == 0);
                        LogUtil.m37974e("RGMMLaneLineView", sb2.toString());
                    }
                    if (iM27001d <= 6) {
                        C6828x.m34987a().m35205U0();
                        C6907q.this.m36146a0();
                    } else {
                        if (C6907q.this.m36121l0() && C6907q.this.f33236n.getVisibility() == 0) {
                            C6828x.m34987a().m35196R0();
                        }
                        C6907q.this.m36147b0();
                    }
                }
            }
            if (LogUtil.LOGGABLE) {
                C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
                boolean z10 = (C6907q.this.f33231i == null || (c4330hM19126a = C6907q.this.f33231i.m20786j().m19141e("RGBucketGroupComponent").m19123a(2023).m19126a()) == null || !c4330hM19126a.m19165b("resultA")) ? false : true;
                StringBuilder sb3 = new StringBuilder("updateMarginTopForAssistViewIsDisplayed,高速看板是否正在显示 = ");
                sb3.append(z10);
                sb3.append(", isServiceAreaCanShow = ");
                sb3.append(c5466iM37233a == null ? "null" : Boolean.valueOf(c5466iM37233a.m26498r()));
                LogUtil.m37974e("RGMMLaneLineView", sb3.toString());
            }
            if (C6907q.this.f33243u || C6907q.this.f33244v) {
                C6907q.this.m36126p0();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.q$f */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6907q.this.m36121l0() && C6907q.this.mo23778f()) {
                return;
            }
            C6828x.m34987a().m35205U0();
            C6907q.this.m36125o0();
            C6907q.this.m36126p0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.q$g */
    public class g extends AbstractC5950c {
        public g(Integer... numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGMMLaneLineView";
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            if (C6907q.this.f33236n != null) {
                C6907q.this.f33236n.setBackgroundResource(C6907q.this.m36134T());
            }
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            mo28981a(C6907q.this.f33236n);
        }
    }

    public C6907q(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, int i10) {
        super(context, viewGroup, interfaceC7030a);
        this.f33234l = null;
        this.f33235m = null;
        this.f33236n = null;
        this.f33237o = 101;
        this.f33238p = C4662R.id.bnav_rg_lane_info_rr;
        this.f33239q = C4662R.layout.nsdk_layout_lane_line;
        this.f33242t = 0;
        this.f33243u = true;
        this.f33244v = false;
        this.f33245w = 0;
        this.f33246x = false;
        this.f33226A = -1;
        this.f33227B = new a();
        this.f33228C = new b();
        this.f33230E = 1;
        if (m37702P()) {
            m36132R();
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            this.f33246x = interfaceC4704lM21161k.mo19958Q();
        }
        m36118k(i10);
        mo23857a(C7080b.m37800b());
        m36148d(this.f33246x);
    }

    /* JADX INFO: renamed from: a */
    private ViewGroup m36099a(int i10, Drawable drawable, int i11, int i12, boolean z10) {
        ImageView imageView;
        ImageView imageView2;
        char c10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMLaneLineView", "generateLaneLineView: " + i10 + SystemInfoUtil.COMMA + drawable + SystemInfoUtil.COMMA + i11 + SystemInfoUtil.COMMA + i12 + ", " + z10);
        }
        int iM36151f = m36151f(i11);
        int iM36150e = m36150e(i11);
        int iM36152g = m36152g(i11);
        if (this.f33240r == null) {
            this.f33240r = new SparseArray<>();
        }
        ViewGroup viewGroup = this.f33240r.get(i10);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMLaneLineView", "generateLaneLineView2: " + viewGroup + SystemInfoUtil.COMMA + iM36151f + SystemInfoUtil.COMMA + iM36150e + SystemInfoUtil.COMMA + iM36152g);
        }
        if (viewGroup == null) {
            viewGroup = (ViewGroup) JarUtils.inflate(this.f34374a, C4662R.layout.nsdk_layout_lane_line_item, null);
            imageView = (ImageView) viewGroup.findViewById(C4662R.id.line_imageview);
            imageView2 = (ImageView) viewGroup.findViewById(C4662R.id.line_coverview);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM36151f, iM36150e);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM36151f, iM36152g);
            int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_1dp);
            layoutParams.rightMargin = dimensionPixelOffset;
            layoutParams.leftMargin = dimensionPixelOffset;
            layoutParams.addRule(13);
            imageView.setLayoutParams(layoutParams);
            if (i10 != i12 - 1 && z10) {
                layoutParams2.rightMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_1dp);
            }
            viewGroup.setLayoutParams(layoutParams2);
            viewGroup.setTag(Integer.valueOf(i11));
            this.f33240r.put(i10, viewGroup);
        } else {
            imageView = (ImageView) viewGroup.findViewById(C4662R.id.line_imageview);
            imageView2 = (ImageView) viewGroup.findViewById(C4662R.id.line_coverview);
            if (((Integer) viewGroup.getTag()).intValue() != i11) {
                viewGroup.setTag(Integer.valueOf(iM36150e));
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) viewGroup.getLayoutParams();
                layoutParams3.width = iM36151f;
                layoutParams3.height = iM36152g;
                if (i10 != i12 - 1 && z10) {
                    layoutParams3.rightMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_1dp);
                }
                viewGroup.setLayoutParams(layoutParams3);
            }
        }
        imageView2.clearAnimation();
        imageView.clearAnimation();
        imageView.setImageDrawable(drawable);
        int dimensionPixelOffset2 = this.f34374a.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_assist_panel_icon_radius);
        int color = Color.parseColor("#00FFFFFF");
        int color2 = Color.parseColor("#4DFFFFFF");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{color2, color, color2});
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMLaneLineView", "车道线推荐 ： " + z10 + "工程模式设置：" + BNSettingManager.isLaneLineDebugEnabled());
        }
        if (z10 || BNSettingManager.isLaneLineDebugEnabled()) {
            m36143a(imageView, 1.0f, 0.2f);
            m36143a(imageView2, 1.0f, 0.6f);
            if (i10 == 0) {
                c10 = 2;
            } else {
                c10 = i10 == i12 + (-1) ? (char) 3 : (char) 1;
            }
            if (i12 == 1) {
                c10 = 4;
            }
        } else {
            c10 = 0;
        }
        if (c10 == 0) {
            imageView2.setVisibility(8);
        } else if (c10 == 1) {
            imageView2.setVisibility(0);
        } else if (c10 == 2) {
            imageView2.setVisibility(0);
            float f10 = dimensionPixelOffset2;
            gradientDrawable.setCornerRadii(new float[]{f10, f10, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f10, f10});
        } else if (c10 == 3) {
            imageView2.setVisibility(0);
            float f11 = dimensionPixelOffset2;
            gradientDrawable.setCornerRadii(new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f11, f11, f11, f11, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN});
        } else if (c10 == 4) {
            imageView2.setVisibility(0);
            float f12 = dimensionPixelOffset2;
            gradientDrawable.setCornerRadii(new float[]{f12, f12, f12, f12, f12, f12, f12, f12});
        }
        imageView2.setImageDrawable(gradientDrawable);
        return viewGroup;
    }

    /* JADX INFO: renamed from: e0 */
    private ColorDrawable m36106e0() {
        return new ColorDrawable(5149694);
    }

    /* JADX INFO: renamed from: f0 */
    private int m36108f0() {
        return m36150e(this.f33242t);
    }

    /* JADX INFO: renamed from: g0 */
    private ArrayList<Integer> m36110g0() {
        C5543m c5543m = this.f33232j;
        if (c5543m != null) {
            return c5543m.m27003f().getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private ImageView m36111h(int i10) {
        if (this.f33241s == null) {
            this.f33241s = new SparseArray<>();
        }
        ImageView imageView = this.f33241s.get(i10);
        if (imageView != null) {
            int iM36108f0 = m36108f0();
            if (((Integer) imageView.getTag()).intValue() != iM36108f0) {
                imageView.setTag(Integer.valueOf(iM36108f0));
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.height = iM36108f0;
                imageView.setLayoutParams(layoutParams);
            }
            return imageView;
        }
        ImageView imageView2 = new ImageView(this.f34374a);
        int iM36108f1 = m36108f0();
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_1dp), iM36108f1);
        imageView2.setTag(Integer.valueOf(iM36108f1));
        imageView2.setLayoutParams(layoutParams2);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setImageDrawable(m36135U());
        this.f33241s.put(i10, imageView2);
        return imageView2;
    }

    /* JADX INFO: renamed from: h0 */
    private C6946q m36113h0() {
        C5543m c5543m = this.f33232j;
        if (c5543m != null) {
            return c5543m.m27006i().getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private int m36114i(int i10) {
        int iM31101e = C6828x.m34987a().m35163G0() ? C6378a.f29433a.m31101e() - (JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_shadow_left) * 2) : C7050b.m37599g();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMLaneLineView", "getLaneLineImageSize -> maxWidth <= 0,isOrientationPortrait: " + C6828x.m34987a().m35163G0() + ", maxWidth = " + iM31101e);
        }
        if (!C6828x.m34987a().m35163G0() && m36124n0()) {
            iM31101e -= JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_road_condition_bar_width) * 2;
        }
        int iM36151f = m36151f(0);
        int iM36151f2 = m36151f(1);
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_1dp) * (i10 - 1);
        if (iM31101e - ((iM36151f * i10) + dimensionPixelOffset) >= JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_30dp)) {
            return 0;
        }
        return iM31101e - ((iM36151f2 * i10) + dimensionPixelOffset) >= JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_30dp) ? 1 : 2;
    }

    /* JADX INFO: renamed from: i0 */
    private void m36115i0() {
        C5978b c5978b = this.f33231i;
        if (c5978b == null || this.f33233k == null) {
            return;
        }
        if (this.f33229D == null) {
            this.f33229D = (C5588d) c5978b.mo25969c(C5588d.class);
        }
        C5588d c5588d = this.f33229D;
        if (c5588d != null) {
            c5588d.m27261e().observe(this.f33233k, this.f33228C);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m36116j(int i10) {
        RelativeLayout.LayoutParams layoutParams = this.f33237o != 102 ? (RelativeLayout.LayoutParams) this.f33236n.getLayoutParams() : null;
        boolean z10 = true;
        if (layoutParams == null || this.f33237o == 102 || layoutParams.getRules()[11] != -1) {
            if (i10 < 6 && this.f33245w < 6) {
                z10 = false;
            }
            this.f33244v = z10;
        } else {
            this.f33244v = true;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMLaneLineView", "handleLaneCountChange: " + i10 + ",mLastLaneCount: " + this.f33245w + ", " + this.f33244v);
        }
        this.f33245w = i10;
    }

    /* JADX INFO: renamed from: j0 */
    private void m36117j0() {
        if (this.f33231i == null) {
            this.f33231i = C6784b.m34169g0().m34245v();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m36118k(int i10) {
        this.f33237o = i10;
        this.f33240r = new SparseArray<>();
        this.f33241s = new SparseArray<>();
        if (i10 == 100) {
            this.f33238p = C4662R.id.enlarge_lane_container;
            ViewStub viewStub = (ViewStub) this.f34375b.findViewById(C4662R.id.bnav_rg_enlarge_road_map_stub);
            if (viewStub != null) {
                try {
                    viewStub.inflate();
                } catch (Exception e10) {
                    if (EnumC7268i.PRO_NAV.m38120d()) {
                        EnumC7268i.PRO_NAV.m38122e("RGMMLaneLineView", "initViews Exception :" + e10.getMessage());
                        return;
                    }
                    return;
                }
            }
            this.f33239q = C4662R.layout.nsdk_layout_lane_line;
            this.f33234l = null;
        } else {
            this.f33238p = C4662R.id.bnav_rg_lane_info_rr;
            this.f33239q = C4662R.layout.nsdk_layout_lane_line;
            ViewGroup viewGroup = this.f34375b;
            if (viewGroup != null) {
                this.f33234l = (ViewGroup) viewGroup.findViewById(C4662R.id.bnav_rg_consecutive_lane_ll);
            }
            m36130t0();
        }
        ViewGroup viewGroup2 = this.f34375b;
        if (viewGroup2 != null) {
            this.f33235m = (ViewGroup) viewGroup2.findViewById(this.f33238p);
        }
        ViewGroup viewGroup3 = this.f33235m;
        if (viewGroup3 != null) {
            viewGroup3.removeAllViews();
        }
        ViewGroup viewGroup4 = (ViewGroup) JarUtils.inflate(this.f34374a, this.f33239q, null);
        this.f33236n = viewGroup4;
        viewGroup4.setBackgroundResource(m36134T());
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMLaneLineView", "initViews: mLaneLineView hashCode:" + this.f33236n.hashCode() + ",type:" + i10);
        }
        if (this.f33235m == null || this.f33236n == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGMMLaneLineView", "initViews:mLaneLineContainer== null &&  mLaneLineView == null");
                return;
            }
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(14);
        if (m36123m0()) {
            layoutParams.addRule(m37699L().m21264a(this.f34379f != 2));
        }
        this.f33235m.addView(this.f33236n, layoutParams);
        if (m36123m0()) {
            m36127q0();
        }
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m36119k0() {
        C6946q c6946qM36113h0 = m36113h0();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMLaneLineView", "isCanShowNormalLane: " + c6946qM36113h0);
        }
        if (c6946qM36113h0 == null) {
            return false;
        }
        return (c6946qM36113h0.m36756g() | this.f33226A) == -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m36120l(int i10) {
        if (this.f33235m == null) {
            return;
        }
        if (this.f33230E == 1 && this.f33237o == 101 && !C6828x.m34987a().m35163G0()) {
            this.f33235m.setVisibility(8);
        } else {
            this.f33235m.setVisibility(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public boolean m36121l0() {
        C5543m c5543m = this.f33232j;
        return c5543m != null && c5543m.m27008k();
    }

    /* JADX INFO: renamed from: m */
    private boolean m36122m(int i10) {
        ViewGroup.LayoutParams layoutParams;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMLaneLineView", "updateContainerHeight -> laneLineImageSize = " + i10);
        }
        ViewGroup viewGroup = this.f33236n;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            int iM36152g = m36152g(i10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMMLaneLineView", "updateContainerHeight -> layoutParams.height = " + layoutParams.height + ", height = " + iM36152g);
            }
            if (layoutParams.height != iM36152g) {
                layoutParams.height = iM36152g;
                this.f33236n.setLayoutParams(layoutParams);
                this.f33243u = true;
                return true;
            }
        }
        this.f33243u = false;
        return false;
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m36123m0() {
        return this.f33237o == 101;
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m36124n0() {
        m36117j0();
        C5978b c5978b = this.f33231i;
        C5612w c5612w = c5978b != null ? (C5612w) c5978b.mo25969c(C5612w.class) : null;
        return (c5612w != null ? c5612w.m27363f() : BNCommSettingManager.getInstance().getIsShowMapSwitch()) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public void m36125o0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMLaneLineView", "refreshLeftBucketMarginTop: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1018).m19126a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public void m36126p0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMLaneLineView", "refreshRightBucketMarginTop: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(UIMsg.m_AppUI.V_WM_PERMCHECK).m19126a();
        }
    }

    /* JADX INFO: renamed from: q0 */
    private void m36127q0() {
        if (this.f33247y == null) {
            g gVar = new g(new Integer[0]);
            this.f33247y = gVar;
            C5952e.f28160a.m29024a("RGLaneLine", gVar);
        }
    }

    /* JADX INFO: renamed from: r0 */
    private void m36128r0() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMLaneLineView", "resetEnlargeLaneLineViewMargin -> 放大图车道线容器挪位置了，不需要再重设边距");
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m36129s0() {
        ViewGroup viewGroup = this.f33236n;
        if (viewGroup != null) {
            viewGroup.post(new f());
        }
    }

    /* JADX INFO: renamed from: t0 */
    private void m36130t0() {
        ViewGroup viewGroup = this.f33234l;
        if (viewGroup == null || viewGroup.getLayoutParams() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f33234l.getLayoutParams();
        int iM36141a = m36141a(C6828x.m34987a().m35163G0(), false);
        if (iM36141a == -1 || iM36141a == marginLayoutParams.topMargin) {
            return;
        }
        marginLayoutParams.topMargin = iM36141a;
        this.f33234l.requestLayout();
    }

    /* JADX INFO: renamed from: u0 */
    private void m36131u0() {
        C5543m c5543m = this.f33232j;
        if (c5543m != null) {
            c5543m.m27003f().removeObserver(this.f33227B);
        }
        C5588d c5588d = this.f33229D;
        if (c5588d != null) {
            c5588d.m27261e().removeObserver(this.f33228C);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m36132R() {
        m36117j0();
        if (this.f33233k == null) {
            this.f33233k = C6784b.m34169g0().m34231h();
        }
        C5978b c5978b = this.f33231i;
        if (c5978b != null && this.f33232j == null) {
            this.f33232j = (C5543m) c5978b.mo25969c(C5543m.class);
        }
        C5543m c5543m = this.f33232j;
        if (c5543m != null && this.f33233k != null) {
            c5543m.m27003f().observe(this.f33233k, this.f33227B);
        }
        if (this.f33237o == 101) {
            m36115i0();
        }
    }

    /* JADX INFO: renamed from: S */
    public void m36133S() {
        if (m36121l0()) {
            LogUtil.m37974e("RGLaneInfoNewModel", "onOrientationChanged RGLaneInfoNewModel");
            m36145a(m36110g0());
        }
    }

    /* JADX INFO: renamed from: T */
    public int m36134T() {
        return C4662R.drawable.bnav_rg_bg_lane_line;
    }

    /* JADX INFO: renamed from: U */
    public Drawable m36135U() {
        try {
            return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_ic_lane_dotted_line);
        } catch (Throwable unused) {
            return new ColorDrawable(Color.parseColor("#77797A"));
        }
    }

    /* JADX INFO: renamed from: V */
    public int m36136V() {
        int iM36152g = m36152g(this.f33242t);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMLaneLineView", "getLaneLineViewHeight -> mLaneImageSize = " + this.f33242t + ", height = " + iM36152g);
        }
        return iM36152g;
    }

    /* JADX INFO: renamed from: W */
    public Rect m36137W() {
        ViewGroup viewGroup;
        Rect rect = new Rect();
        if (this.f33235m != null && (viewGroup = this.f33236n) != null) {
            viewGroup.getGlobalVisibleRect(rect);
        }
        return rect;
    }

    /* JADX INFO: renamed from: X */
    public View m36138X() {
        return this.f33235m;
    }

    /* JADX INFO: renamed from: Y */
    public View m36139Y() {
        return this.f33236n;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m36140Z() {
        return this.f33230E == 1;
    }

    /* JADX INFO: renamed from: a0 */
    public void m36146a0() {
        if (this.f33235m == null || this.f33237o == 100) {
            return;
        }
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_width);
        ViewGroup viewGroup = this.f33234l;
        if (viewGroup == null || viewGroup.getLayoutParams() == null) {
            return;
        }
        this.f33234l.getLayoutParams().width = (C6378a.f29433a.m31101e() - dimensionPixelOffset) - ScreenUtil.getInstance().dip2px(8);
        this.f33234l.requestLayout();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        this.f33240r = null;
        this.f33241s = null;
        m36131u0();
    }

    /* JADX INFO: renamed from: b0 */
    public void m36147b0() {
        ViewGroup viewGroup;
        if (this.f33235m == null || this.f33237o == 100 || (viewGroup = this.f33234l) == null || viewGroup.getLayoutParams() == null) {
            return;
        }
        this.f33234l.getLayoutParams().width = -1;
        this.f33234l.requestLayout();
    }

    /* JADX INFO: renamed from: d */
    public void m36148d(boolean z10) {
        this.f33246x = z10;
        if (z10) {
            mo23851a();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m36149d0() {
        ViewGroup viewGroup = this.f33234l;
        if (viewGroup == null || this.f33236n == null || this.f33237o == 100) {
            return;
        }
        Runnable runnable = this.f33248z;
        if (runnable == null) {
            this.f33248z = new e();
        } else {
            viewGroup.removeCallbacks(runnable);
        }
        this.f33234l.post(this.f33248z);
    }

    /* JADX INFO: renamed from: e */
    public int m36150e(int i10) {
        if (i10 == 0) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_lane_line_image_height_big);
        }
        return i10 == 1 ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_lane_line_image_height_medium) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_lane_line_image_height_small);
    }

    /* JADX INFO: renamed from: f */
    public int m36151f(int i10) {
        if (i10 == 0) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_lane_line_image_width_big);
        }
        return i10 == 1 ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_lane_line_image_width_medium) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_lane_line_image_width_small);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f33246x) {
            return false;
        }
        if (!m36119k0() && this.f33237o == 101) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMLaneLineView", "show NORMAL_LANE: hide");
            }
            return false;
        }
        if (m37699L().m21271e(m37700N())) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMMLaneLineView", "show: 横屏全屏车道级拦截车信");
            }
            return false;
        }
        if (C6741d.m33915k().m33928d()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGMMLaneLineView", "show: 小度语音唤醒态隐藏车信");
            }
            return false;
        }
        if (!BNCommSettingManager.getInstance().isShowLaneLine()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGMMLaneLineView", "show: not isShowLaneLine");
            }
            return false;
        }
        if (!BNSettingManager.isLaneLineEnable()) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("RGMMLaneLineView", "show: not isLaneLineEnable");
            }
            return false;
        }
        super.mo23955g();
        EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
        if (enumC7268i6.m38120d()) {
            StringBuilder sb2 = new StringBuilder("RGMMLaneLineView show(),mType = ");
            sb2.append(this.f33237o);
            sb2.append(", mLaneLineView.getChirld = ");
            ViewGroup viewGroup = this.f33236n;
            sb2.append(viewGroup == null ? "null" : Integer.valueOf(viewGroup.getChildCount()));
            enumC7268i6.m38122e("RGLaneInfoNewModel", sb2.toString());
        }
        ViewGroup viewGroup2 = this.f33236n;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
            if (this.f33237o != 101) {
                mo23869h();
                m36128r0();
            } else if (!C6741d.m33915k().m33928d()) {
                m36149d0();
            }
        }
        if (this.f33235m != null) {
            m36120l(0);
            if (enumC7268i6.m38120d()) {
                enumC7268i6.m38122e("RGLaneInfoNewModel", "RGMMLaneLineView show(),,mLaneLineContainer.isShown = " + this.f33235m.isShown());
            }
        } else if (enumC7268i6.m38120d()) {
            StringBuilder sb3 = new StringBuilder("RGMMLaneLineView show(),mType = ");
            sb3.append(this.f33237o);
            sb3.append(", mLaneLineContainer == null ?");
            sb3.append(this.f33235m == null);
            sb3.append(",mLaneLineView == null ? ");
            sb3.append(this.f33236n == null);
            enumC7268i6.m38122e("RGLaneInfoNewModel", sb3.toString());
        }
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: h */
    public void mo23869h() {
        super.mo23869h();
        if (this.f33237o == 100) {
            C6828x.m34987a().m35242a(this.f33235m);
            this.f33235m.getPaddingLeft();
            ((ViewGroup.MarginLayoutParams) this.f33235m.getLayoutParams()).leftMargin = this.f33235m.getPaddingLeft();
            this.f33235m.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        ViewGroup viewGroup = this.f33236n;
        if (viewGroup != null && this.f33237o == 101 && viewGroup.isShown()) {
            return new View[]{this.f33236n};
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public int m36152g(int i10) {
        if (i10 == 0) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_follow_layout_height_big);
        }
        if (i10 == 1) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_follow_layout_height_medium);
        }
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_follow_layout_height_small);
    }

    /* JADX INFO: renamed from: a */
    public void m36144a(ViewGroup viewGroup, int i10, int i11) {
        super.mo23854a(viewGroup, i10);
        m36118k(i11);
        mo23857a(C7080b.m37800b());
        if (m36121l0()) {
            LogUtil.m37974e("RGLaneInfoNewModel", "onOrientationChanged RGLaneInfoNewModel");
            m36145a(m36110g0());
            C6851a.m35113X1().m35243a(7, true, 2);
            C6851a.m35113X1().m35257b(C6851a.m35113X1().m35354u0());
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m36145a(ArrayList<Integer> arrayList) {
        ViewGroup viewGroup;
        Drawable drawableM37806f;
        C6946q c6946qM36113h0 = m36113h0();
        RGLineItem[] rGLineItemArrM36753e = c6946qM36113h0 == null ? null : c6946qM36113h0.m36753e();
        if (this.f34374a != null && (viewGroup = this.f33236n) != null && arrayList != null && rGLineItemArrM36753e != null) {
            viewGroup.removeAllViews();
            int size = arrayList.size();
            this.f33242t = m36114i(size);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMMLaneLineView", "updateImageView -> type:" + this.f33237o + "list = " + arrayList.size() + ", mLaneImageSize = " + this.f33242t);
            }
            m36116j(size);
            m36128r0();
            m36122m(this.f33242t);
            for (int i10 = 0; i10 < size; i10++) {
                int iIntValue = arrayList.get(i10).intValue();
                if (iIntValue == 99) {
                    drawableM37806f = m36106e0();
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGMMLaneLineView", "get error drawble");
                    }
                } else {
                    drawableM37806f = C7080b.m37806f(iIntValue);
                    if ((c6946qM36113h0 == null ? 0 : c6946qM36113h0.m36738a()) == 1 && C6947r.m36762a(iIntValue)) {
                        drawableM37806f = C7035b.m37502a(drawableM37806f);
                    }
                }
                Drawable drawable = drawableM37806f;
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGMMLaneLineView", "updateImageView: " + iIntValue + "，" + drawable);
                }
                if (C5044f.m23195c().f24119c.f24276X == 1) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RGMMLaneLineView", "云控关闭车道线动画");
                    }
                    rGLineItemArrM36753e[i10].bRecommend = false;
                    if (i10 < size - 1) {
                        rGLineItemArrM36753e[i10 + 1].bRecommend = false;
                    }
                }
                ViewGroup viewGroupM36099a = m36099a(i10, drawable, this.f33242t, size, rGLineItemArrM36753e[i10].bRecommend);
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGMMLaneLineView", "updateImageView end: " + i10 + "，" + viewGroupM36099a);
                }
                this.f33236n.addView(viewGroupM36099a);
                if (i10 < size - 1) {
                    try {
                        if (!rGLineItemArrM36753e[i10].bRecommend && !rGLineItemArrM36753e[i10 + 1].bRecommend) {
                            this.f33236n.addView(m36111h(i10));
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        EnumC7268i.PRO_NAV.m38120d();
                    }
                }
            }
            return;
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("updateImageView -> mContext = ");
            sb2.append(this.f34374a != null);
            sb2.append(", mLaneLineView = ");
            sb2.append(this.f33236n != null);
            sb2.append(", list= ");
            sb2.append(arrayList);
            sb2.append(", rgLineItemList = ");
            sb2.append(rGLineItemArrM36753e);
            LogUtil.m37974e("RGMMLaneLineView", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36143a(View view, float f10, float f11) {
        Animation animationM36142a = m36142a(f10, f11);
        Animation animationM36142a2 = m36142a(f11, f10);
        view.setAnimation(animationM36142a);
        view.setAnimation(animationM36142a2);
        animationM36142a.setAnimationListener(new c(this, view, animationM36142a2));
        animationM36142a2.setAnimationListener(new d(this, view, animationM36142a));
    }

    /* JADX INFO: renamed from: a */
    public Animation m36142a(float f10, float f11) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f10, f11);
        alphaAnimation.setInterpolator(new DecelerateInterpolator());
        alphaAnimation.setDuration(440L);
        return alphaAnimation;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoNewModel", "RGMMLaneLineView hide(), mType = " + this.f33237o);
        }
        if (this.f33235m != null && this.f33236n != null) {
            m36120l(8);
        } else if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("RGMMLaneLineView hide() mLaneLineContainer == null ?");
            sb2.append(this.f33235m == null);
            sb2.append(",mLaneLineView == null ? ");
            sb2.append(this.f33236n == null);
            enumC7268i.m38122e("RGLaneInfoNewModel", sb2.toString());
        }
        ViewGroup viewGroup = this.f33236n;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            if (this.f33237o == 101) {
                m36129s0();
            }
            this.f33240r = null;
        }
        if (enumC7268i.m38120d()) {
            StringBuilder sb3 = new StringBuilder("RGMMLaneLineView hide(), mType = ");
            sb3.append(this.f33237o);
            sb3.append(", mLaneLineView.isSown = ");
            ViewGroup viewGroup2 = this.f33236n;
            sb3.append(viewGroup2 != null && viewGroup2.isShown());
            enumC7268i.m38122e("RGLaneInfoNewModel", sb3.toString());
        }
        this.f33244v = false;
    }

    /* JADX INFO: renamed from: a */
    public int m36141a(boolean z10, boolean z11) {
        if (!z10) {
            return 0;
        }
        if (z11) {
            return (ScreenUtil.getInstance().getHeightPixels() / 2) - ScreenUtil.getInstance().dip2px(108);
        }
        if (!C7050b.m37611s()) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_panel_margin_top);
        }
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_shadow_bottom);
    }
}
