package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.text.style.TypefaceSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.pronavi.data.p138vm.C5522f;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.drivertool.C7318e;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.map.C7528b;
import com.baidu.nplatform.comapi.map.InterfaceC7544i;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o */
/* JADX INFO: loaded from: classes3.dex */
public class C6901o extends AbstractC7059d implements InterfaceC6142b {

    /* JADX INFO: renamed from: m0 */
    private static String f33093m0 = "方向";

    /* JADX INFO: renamed from: A */
    private View f33094A;

    /* JADX INFO: renamed from: B */
    private View f33095B;

    /* JADX INFO: renamed from: C */
    private ImageView f33096C;

    /* JADX INFO: renamed from: D */
    private FrameLayout f33097D;

    /* JADX INFO: renamed from: E */
    private LinearLayout f33098E;

    /* JADX INFO: renamed from: F */
    private ImageView f33099F;

    /* JADX INFO: renamed from: G */
    private TextView f33100G;

    /* JADX INFO: renamed from: H */
    private RelativeLayout f33101H;

    /* JADX INFO: renamed from: I */
    private View f33102I;

    /* JADX INFO: renamed from: J */
    private TextView f33103J;

    /* JADX INFO: renamed from: K */
    private String f33104K;

    /* JADX INFO: renamed from: L */
    private String f33105L;

    /* JADX INFO: renamed from: M */
    private String f33106M;

    /* JADX INFO: renamed from: N */
    private int f33107N;

    /* JADX INFO: renamed from: O */
    private String f33108O;

    /* JADX INFO: renamed from: P */
    private String f33109P;

    /* JADX INFO: renamed from: Q */
    private String f33110Q;

    /* JADX INFO: renamed from: R */
    private int f33111R;

    /* JADX INFO: renamed from: S */
    private int f33112S;

    /* JADX INFO: renamed from: T */
    private int f33113T;

    /* JADX INFO: renamed from: U */
    private int f33114U;

    /* JADX INFO: renamed from: V */
    private boolean f33115V;

    /* JADX INFO: renamed from: W */
    private boolean f33116W;

    /* JADX INFO: renamed from: X */
    private int f33117X;

    /* JADX INFO: renamed from: Y */
    private int f33118Y;

    /* JADX INFO: renamed from: Z */
    private boolean f33119Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f33120a0;

    /* JADX INFO: renamed from: b0 */
    private Animation f33121b0;

    /* JADX INFO: renamed from: c0 */
    private Animation f33122c0;

    /* JADX INFO: renamed from: d0 */
    private TextView f33123d0;

    /* JADX INFO: renamed from: e0 */
    private ImageView f33124e0;

    /* JADX INFO: renamed from: f0 */
    private TextView f33125f0;

    /* JADX INFO: renamed from: g0 */
    private View f33126g0;

    /* JADX INFO: renamed from: h0 */
    private C5543m f33127h0;

    /* JADX INFO: renamed from: i */
    private boolean f33128i;

    /* JADX INFO: renamed from: i0 */
    private HashMap<View, Object> f33129i0;

    /* JADX INFO: renamed from: j */
    private boolean f33130j;

    /* JADX INFO: renamed from: j0 */
    private HashMap<View, Object> f33131j0;

    /* JADX INFO: renamed from: k */
    private boolean f33132k;

    /* JADX INFO: renamed from: k0 */
    private Animation.AnimationListener f33133k0;

    /* JADX INFO: renamed from: l */
    private View f33134l;

    /* JADX INFO: renamed from: l0 */
    private Animation.AnimationListener f33135l0;

    /* JADX INFO: renamed from: m */
    private RelativeLayout f33136m;

    /* JADX INFO: renamed from: n */
    private ViewGroup f33137n;

    /* JADX INFO: renamed from: o */
    private View f33138o;

    /* JADX INFO: renamed from: p */
    private ViewGroup f33139p;

    /* JADX INFO: renamed from: q */
    private InterfaceC7544i f33140q;

    /* JADX INFO: renamed from: r */
    private ImageView f33141r;

    /* JADX INFO: renamed from: s */
    private FrameLayout f33142s;

    /* JADX INFO: renamed from: t */
    private TextView f33143t;

    /* JADX INFO: renamed from: u */
    private TextView f33144u;

    /* JADX INFO: renamed from: v */
    private TextView f33145v;

    /* JADX INFO: renamed from: w */
    private TextView f33146w;

    /* JADX INFO: renamed from: x */
    private ImageView f33147x;

    /* JADX INFO: renamed from: y */
    private ProgressBar f33148y;

    /* JADX INFO: renamed from: z */
    private ImageView f33149z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7411b.m39083r().m39087a("3.q", null, String.valueOf(C6938i.m36542u().m36561e()), null);
            C6901o.this.mo29958H();
            C6938i.m36542u().m36556b(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o$b$a */
        public class a extends AbstractRunnableC7425b {
            public a(b bVar, String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
                if (c5978bM34245v != null) {
                    c5978bM34245v.m20786j().m19141e("RGEnlargeRoadMapComponent").m19123a(10001).m19126a();
                }
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7411b.m39083r().m39087a("3.q", null, String.valueOf(C6938i.m36542u().m36561e()), null);
            C6901o.this.mo29958H();
            C6938i.m36542u().m36556b(0);
            C7424a.m39137c(new a(this, ""));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7411b.m39083r().m39087a("3.q", null, String.valueOf(C6938i.m36542u().m36561e()), null);
            C6901o.this.mo29958H();
            C6938i.m36542u().m36556b(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o$d */
    public class d implements Animation.AnimationListener {
        public d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "showAnimationEnd: --> " + C6901o.this.m36029k0());
            }
            C6901o.this.m36033o0();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "onAnimationStart");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o$e */
    public class e implements InterfaceC7544i.a {
        public e(C6901o c6901o) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.nplatform.comapi.map.InterfaceC7544i.a
        /* JADX INFO: renamed from: a */
        public void mo36049a(InterfaceC7544i interfaceC7544i) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "onSurfaceViewDetachFromWindow");
            }
            if (interfaceC7544i == 0) {
                return;
            }
            interfaceC7544i.setDetachWindowListener(null);
            if (interfaceC7544i.getParent() == null) {
                return;
            }
            ((ViewGroup) interfaceC7544i.getParent()).removeView((View) interfaceC7544i);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o$f */
    public class f implements Animation.AnimationListener {
        public f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "hideAnimationEnd: --> ");
            }
            C6901o.this.m36025g0();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "hideAnimationStart: --> ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.o$g */
    public class g implements C4666b.c {
        public g(C6901o c6901o) {
        }
    }

    public C6901o(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f33128i = false;
        this.f33130j = false;
        this.f33132k = false;
        this.f33134l = null;
        this.f33136m = null;
        this.f33137n = null;
        this.f33138o = null;
        this.f33139p = null;
        this.f33141r = null;
        this.f33142s = null;
        this.f33143t = null;
        this.f33144u = null;
        this.f33145v = null;
        this.f33146w = null;
        this.f33147x = null;
        this.f33148y = null;
        this.f33149z = null;
        this.f33116W = false;
        this.f33118Y = 0;
        this.f33119Z = false;
        this.f33120a0 = false;
        this.f33121b0 = null;
        this.f33122c0 = null;
        this.f33123d0 = null;
        this.f33124e0 = null;
        this.f33125f0 = null;
        this.f33126g0 = null;
        this.f33127h0 = null;
        this.f33129i0 = new HashMap<>();
        this.f33131j0 = new HashMap<>();
        this.f33133k0 = new d();
        this.f33135l0 = new f();
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            this.f33130j = interfaceC4704lM21161k.mo20004h0();
        }
        m36024g(false);
        m36027i0();
        mo29968c(this.f33130j);
    }

    /* JADX INFO: renamed from: V */
    private void m35999V() {
        int iM36543a;
        if (C6938i.m36542u().m36568l()) {
            return;
        }
        int iM36561e = C6938i.m36542u().m36561e();
        C7411b.m39083r().m39087a("3.q.1", String.valueOf(iM36561e), null, null);
        if (RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
            iM36543a = 5;
        } else if (RouteGuideParams.RasterType.DEST_STREET.equals(this.f33106M)) {
            iM36543a = 3;
        } else {
            iM36543a = RouteGuideParams.RasterType.VECTOR.equals(this.f33106M) ? 1 : C6938i.m36542u().m36543a(iM36561e);
        }
        BNRouteGuider.getInstance().setExpandMapStatics(false, iM36543a);
    }

    /* JADX INFO: renamed from: W */
    private void m36000W() {
        if (this.f33137n != null) {
            Animation animation = this.f33121b0;
            if (animation != null) {
                animation.setAnimationListener(null);
            }
            Animation animation2 = this.f33122c0;
            if (animation2 != null) {
                animation2.setAnimationListener(null);
            }
            this.f33137n.clearAnimation();
        }
    }

    /* JADX INFO: renamed from: X */
    private void m36001X() {
        if (mo23778f()) {
            if (this.f33140q == null || !RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
                return;
            }
            mo29956C();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "exePause-> isVisibility=" + mo23778f());
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m36002Y() {
        if (mo23778f() && C6938i.m36542u().m36568l()) {
            if (RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
                mo29974j();
                m36024g(true);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "exeResume-> isVisibility=" + mo23778f() + "isAnyEnlargeRoadMapShowing=" + C6938i.m36542u().m36568l());
        }
    }

    /* JADX INFO: renamed from: Z */
    private static int m36003Z() {
        return JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31116b());
    }

    /* JADX INFO: renamed from: a */
    private void m36009a(boolean z10, Bundle bundle, Object obj) {
        InterfaceC4704l interfaceC4704lM21161k;
        String string = bundle.getString("road_name");
        this.f33109P = bundle.getString(RouteGuideParams.RGKey.ExpandMap.REPLACE_TEXT);
        this.f33110Q = bundle.getString(RouteGuideParams.RGKey.ExpandMap.REPLACE_ARROW_MAP);
        int i10 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist);
        int i11 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist);
        String string2 = bundle.getString(RouteGuideParams.RGKey.ExpandMap.RasterType);
        int i12 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.StreetImageType);
        this.f33120a0 = bundle.getBoolean(RouteGuideParams.RGKey.ExpandMap.ForbidAnimation, false);
        this.f33116W = bundle.getBoolean("remain_dist_hide", false);
        if (!TextUtils.isEmpty(string)) {
            this.f33108O = string;
        }
        if (!TextUtils.isEmpty(this.f33110Q)) {
            this.f33111R = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.REPLACE_ARROW_MAP_RES_ID, 0);
        }
        this.f33106M = string2;
        this.f33107N = i12;
        this.f33112S = i10;
        this.f33113T = i11;
        boolean z11 = !z10;
        this.f33115V = z11;
        int i13 = 100;
        if (i11 > 0 && i10 > 0) {
            i13 = ((i10 - i11) * 100) / i10;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "!# mRoadName=" + this.f33108O + ", " + this.f33106M + ", updateRaster=" + this.f33115V);
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "!# Raster Pos = " + i13 + " Total = " + this.f33112S + " Rem = " + this.f33113T);
            StringBuilder sb2 = new StringBuilder("!# mReplaceText = ");
            sb2.append(this.f33109P);
            sb2.append(" mReplaceArrowMap = ");
            sb2.append(this.f33110Q);
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", sb2.toString());
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "!# mReplaceArrowMapResId = " + this.f33111R);
        }
        this.f33114U = i13;
        if (RouteGuideParams.RasterType.VECTOR.equals(this.f33106M) || RouteGuideParams.RasterType.DIRECT_BOARD.equals(this.f33106M) || RouteGuideParams.RasterType.GRID.equals(this.f33106M) || RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
            this.f33118Y = bundle.getInt("resid", 0);
        }
        if (RouteGuideParams.RasterType.VECTOR.equals(this.f33106M)) {
            bundle.getInt(RouteGuideParams.RGKey.ExpandMap.CarPosX, 0);
            bundle.getInt(RouteGuideParams.RGKey.ExpandMap.CarPosY, 0);
            this.f33117X = -bundle.getInt(RouteGuideParams.RGKey.ExpandMap.CarRotate, 0);
        } else {
            ImageView imageView = this.f33096C;
            if (imageView != null) {
                m36005a(imageView, 4);
            }
        }
        if (!RouteGuideParams.RasterType.STREET.equals(this.f33106M) || this.f33107N == 3) {
            FrameLayout frameLayout = this.f33097D;
            if (frameLayout != null) {
                m36005a((View) frameLayout, 4);
            }
            View view = this.f33095B;
            if (view != null) {
                m36005a(view, 4);
            }
        }
        this.f33104K = null;
        this.f33105L = null;
        if (C6784b.m34169g0().m34235l().m37233a() != null) {
            int i14 = C6929b0.f33539z.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.GP_ADD_DIST);
            C5249e c5249eM26486f = C6784b.m34169g0().m34235l().m37233a().m26486f();
            if (enumC7268i.m38120d()) {
                StringBuilder sb3 = new StringBuilder("updateRasterMapInfo, addDist=");
                sb3.append(i14);
                sb3.append(", directionData=");
                sb3.append(c5249eM26486f == null ? "null" : c5249eM26486f.toString());
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", sb3.toString());
            }
            if (c5249eM26486f == null || c5249eM26486f.m24847a() != i14 || C7283p0.m38228d(c5249eM26486f.m24870f())) {
                c5249eM26486f = null;
            }
            if (c5249eM26486f == null) {
                C5249e c5249eM26493m = C6784b.m34169g0().m34235l().m37233a() != null ? C6784b.m34169g0().m34235l().m37233a().m26493m() : null;
                if (enumC7268i.m38120d()) {
                    StringBuilder sb4 = new StringBuilder("updateRasterMapInfo, addDist=");
                    sb4.append(i14);
                    sb4.append(", nextExit=");
                    sb4.append(c5249eM26493m != null ? c5249eM26493m.toString() : "null");
                    enumC7268i.m38122e("RGMMEnlargeRoadMapView", sb4.toString());
                }
                if (c5249eM26493m != null && c5249eM26493m.m24883m() < 2000 && c5249eM26493m.m24847a() == i14) {
                    c5249eM26486f = c5249eM26493m;
                }
            }
            if (c5249eM26486f != null && c5249eM26486f.m24847a() == i14) {
                this.f33104K = "出口" + c5249eM26486f.m24870f();
                this.f33105L = c5249eM26486f.m24880j();
            }
        }
        if (obj == null) {
            m36030l0();
        } else {
            m36016d(z11);
        }
        boolean z12 = bundle.getBoolean(RouteGuideParams.RGKey.ExpandMap.ENLARGE_DYNAMIC_MAP_TYPE, false);
        if (z12 && this.f33139p.getVisibility() == 0 && (interfaceC4704lM21161k = C4678c.m21147p().m21161k()) != null) {
            Bitmap bitmapM36045S = m36045S();
            if (bitmapM36045S != null) {
                LogUtil.out("RGMMEnlargeRoadMapView", "bitmap" + bitmapM36045S + "updateProgress" + z10);
                C6938i.m36542u().m36546a(bitmapM36045S);
                if (z10) {
                    interfaceC4704lM21161k.mo19970a(C6784b.m34169g0().m34220c(), "Dynamic", bundle);
                } else {
                    interfaceC4704lM21161k.mo19989c(C6784b.m34169g0().m34220c(), "Dynamic", bundle);
                }
            }
            StringBuilder sb5 = new StringBuilder("isDynamic");
            sb5.append(z12);
            sb5.append("-----isShow= ");
            sb5.append(z10);
            sb5.append("---bitmap---");
            sb5.append(bitmapM36045S == null);
            sb5.append("---");
            sb5.append(this.f33141r.getVisibility());
            LogUtil.out("RGMMEnlargeRoadMapView", sb5.toString());
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static int m36011a0() {
        return C6378a.f29433a.m31099d() / 2;
    }

    /* JADX INFO: renamed from: b0 */
    public static int m36013b0() {
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private void m36015c(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "asyncLoadSheetView: lineData = " + str);
        }
        HashMap map = new HashMap();
        map.put("line_data", str);
        map.put("view_width", Integer.valueOf(this.f33142s.getWidth()));
        map.put("view_height", Integer.valueOf(this.f33142s.getHeight()));
        C4666b.m21012a((HashMap<String, Object>) map, new g(this));
    }

    /* JADX INFO: renamed from: d */
    private void m36016d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "update raster, raster type=" + this.f33106M + "show," + z10 + SystemInfoUtil.COMMA + this.f33119Z);
        }
        if (z10 || this.f33119Z) {
            this.f33119Z = false;
            if (RouteGuideParams.RasterType.DIRECT_BOARD.equals(this.f33106M)) {
                m36035q0();
            } else if (RouteGuideParams.RasterType.GRID.equals(this.f33106M)) {
                m36040v0();
            } else if (RouteGuideParams.RasterType.VECTOR.equals(this.f33106M)) {
                m36043y0();
            } else if (RouteGuideParams.RasterType.STREET.equals(this.f33106M)) {
                m36041w0();
            }
        }
        m36038t0();
        m36039u0();
        m36042x0();
        m36032n0();
    }

    /* JADX INFO: renamed from: d0 */
    public static int m36017d0() {
        C6378a c6378a = C6378a.f29433a;
        return c6378a.m31110k() ? JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31117c()) : c6378a.m31099d() / 2;
    }

    /* JADX INFO: renamed from: e */
    private void m36019e(boolean z10) {
        C5522f c5522f;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5522f = (C5522f) c5978bM34245v.mo25969c(C5522f.class)) == null) {
            return;
        }
        c5522f.m26870a(z10);
    }

    /* JADX INFO: renamed from: e0 */
    private int m36020e0() {
        int iM37843a = 0;
        if (this.f33143t == null || this.f33144u == null || this.f33103J == null || this.f33145v == null || this.f33146w == null || this.f33100G == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "getExitNameMaxWidth-> view == null,return ! ");
            }
            return 0;
        }
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_shadow_left) * 2;
        TextView textView = this.f33143t;
        int iM37843a2 = C7089k.m37843a(textView, textView.getText().toString());
        int dimensionPixelOffset2 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_margin_left);
        TextView textView2 = this.f33144u;
        int iM37843a3 = C7089k.m37843a(textView2, textView2.getText().toString());
        int dimensionPixelOffset3 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_unit_margin_left);
        int dimensionPixelOffset4 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_unit_margin_left);
        int dimensionPixelOffset5 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_next_turn_size);
        if (this.f33103J.getVisibility() == 0) {
            TextView textView3 = this.f33103J;
            iM37843a = C7089k.m37843a(textView3, textView3.getText().toString()) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_unit_margin_left);
        }
        TextView textView4 = this.f33145v;
        int iM37843a4 = C7089k.m37843a(textView4, textView4.getText().toString());
        int dimensionPixelOffset6 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_enter_text_margin_left);
        int iM31101e = (C6828x.m34987a().m35163G0() ? C6378a.f29433a.m31101e() : mo29955r()) - (((((((((((dimensionPixelOffset + iM37843a2) + dimensionPixelOffset2) + iM37843a3) + dimensionPixelOffset3) + dimensionPixelOffset4) + dimensionPixelOffset5) + iM37843a) + iM37843a4) + dimensionPixelOffset6) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_unit_margin_left)) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp));
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGMMEnlargeRoadMapView", "isNextTurnWidthEnough-> 剩余空间= " + iM31101e);
        }
        return iM31101e;
    }

    /* JADX INFO: renamed from: f */
    private void m36022f(boolean z10) {
        if (this.f33127h0 == null) {
            m36023f0();
        }
        C5543m c5543m = this.f33127h0;
        if (c5543m != null) {
            c5543m.m27002e().setValue(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: f0 */
    private C5543m m36023f0() {
        C5978b c5978bM34245v;
        if (this.f33127h0 == null && (c5978bM34245v = C6784b.m34169g0().m34245v()) != null) {
            this.f33127h0 = (C5543m) c5978bM34245v.mo25969c(C5543m.class);
        }
        return this.f33127h0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public void m36025g0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "hideEndAfter()");
        }
        m36024g(false);
        m36019e(false);
        if (BNSettingManager.isRootScreenOpen() && RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M) && enumC7268i.m38120d()) {
            C7318e.m38488l().m38496a();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static void m36026h0() {
        C6378a c6378a = C6378a.f29433a;
        int iM31101e = c6378a.m31101e() - (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left) * 2);
        int iM31099d = ((((c6378a.m31099d() / 2) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_top)) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_enlarge_bottom_shadow_height)) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left)) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_enlarge_guide_info_height);
        int iM31099d2 = (c6378a.m31099d() / 2) - (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left) * 2);
        int iM31099d3 = ((((c6378a.m31099d() / 2) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_top)) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_enlarge_bottom_shadow_height)) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left)) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_enlarge_guide_info_height);
        if (c6378a.m31110k()) {
            iM31099d3 = (m36003Z() - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top)) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_enlarge_bottom_shadow_height);
            iM31099d2 = m36003Z();
        }
        int i10 = iM31099d2;
        if (C6784b.m34169g0().m34244u().mo21352h()) {
            iM31099d -= ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            iM31099d3 -= ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
        }
        int i11 = iM31099d;
        int i12 = iM31099d3;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        int iM29107b = c5978bM34245v != null ? c5978bM34245v.m29107b("RGEnlargeLaneLineComponent", 10001) : 0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "initDynamicWindowShowSize: --> iVWidth: " + iM31101e + "iVHeight: " + i11 + ",iHWidth: " + i10 + ", iHHeight: " + i12 + ",iLaneHeight:" + iM29107b);
        }
        BNMapController.getInstance().setDynamicWindowShowSize(iM31101e, i11, i10, i12, iM29107b);
    }

    /* JADX INFO: renamed from: i0 */
    private void m36027i0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "initViews");
        }
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "mRootViewGroup == null");
                return;
            }
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.bnav_rg_enlarge_road_map_stub);
        if (viewStub != null) {
            try {
                viewStub.inflate();
            } catch (Exception e10) {
                if (EnumC7268i.PRO_NAV.m38120d()) {
                    EnumC7268i.PRO_NAV.m38122e("RGMMEnlargeRoadMapView", "initViews Exception :" + e10.getMessage());
                    return;
                }
                return;
            }
        }
        View viewFindViewById = this.f34375b.findViewById(C4662R.id.bnav_rg_enlarge_road_map_container);
        this.f33134l = viewFindViewById;
        if (viewFindViewById == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "mEnlargeRoadMapViewContainer == null");
                return;
            }
            return;
        }
        this.f33137n = (ViewGroup) viewFindViewById.findViewById(C4662R.id.bnav_rg_enlarge_road_map);
        this.f33136m = (RelativeLayout) this.f33134l.findViewById(C4662R.id.bnav_rg_vector_enlarge_guide_ly);
        ViewGroup viewGroup2 = (ViewGroup) this.f33134l.findViewById(C4662R.id.bnav_rg_enlarge_road_map);
        this.f33137n = viewGroup2;
        this.f33138o = viewGroup2.findViewById(C4662R.id.bnav_rg_vector_enlarge_guide_info_background);
        this.f33101H = (RelativeLayout) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_info);
        this.f33141r = (ImageView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_image);
        this.f33142s = (FrameLayout) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_image_layout);
        this.f33143t = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_remain_dist);
        this.f33144u = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_remain_dist_unit);
        this.f33101H = (RelativeLayout) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_info);
        this.f33141r = (ImageView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_image);
        this.f33143t = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_remain_dist);
        this.f33144u = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_remain_dist_unit);
        this.f33146w = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_next_road);
        this.f33145v = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_enter_enlarge_next_road);
        this.f33147x = (ImageView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_turn_icon);
        this.f33148y = (ProgressBar) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_progress);
        this.f33149z = (ImageView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_open_close);
        new Matrix();
        this.f33094A = this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_carpos_layout);
        this.f33096C = (ImageView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_carpos_image);
        this.f33097D = (FrameLayout) this.f33137n.findViewById(C4662R.id.bnav_rg_street_layout);
        this.f33095B = this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_image_mask);
        this.f33098E = (LinearLayout) this.f33137n.findViewById(C4662R.id.bnav_rg_next_turn_layout);
        this.f33099F = (ImageView) this.f33137n.findViewById(C4662R.id.bnav_rg_next_turn_image);
        this.f33100G = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_next_turn_text);
        this.f33139p = (ViewGroup) this.f34375b.findViewById(C4662R.id.bnav_rg_common_window_view_rl);
        this.f33102I = this.f33137n.findViewById(C4662R.id.bnav_enlarge_bottom_shadow);
        this.f33103J = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_high_way_exit_code);
        this.f33126g0 = this.f33137n.findViewById(C4662R.id.bnav_rg_next_turn_replace_layout);
        this.f33123d0 = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_enlarge_replace_text);
        this.f33125f0 = (TextView) this.f33137n.findViewById(C4662R.id.bnav_rg_next_turn_replace_text);
        this.f33124e0 = (ImageView) this.f33137n.findViewById(C4662R.id.bnav_rg_next_turn_replace_image);
        mo23869h();
        ViewGroup viewGroup3 = this.f33139p;
        if (viewGroup3 != null) {
            viewGroup3.setOnClickListener(new a());
        }
        if (C5032a.m23099b().m23105a("show_enlarge_close_btn", true)) {
            this.f33149z.setVisibility(0);
        }
        this.f33149z.setOnClickListener(new b());
        this.f33137n.setOnClickListener(new c());
        int iM35144A = C6828x.m34987a().m35144A();
        View view = this.f33102I;
        if (iM35144A != 2) {
            m36005a(view, 0);
            this.f33121b0 = JarUtils.loadAnimation(this.f34374a, C4662R.anim.nsdk_anim_rg_slide_in_top);
            this.f33122c0 = JarUtils.loadAnimation(this.f34374a, C4662R.anim.nsdk_anim_rg_slide_out_top);
            ViewGroup.LayoutParams layoutParams = this.f33137n.getLayoutParams();
            layoutParams.width = mo29954l();
            layoutParams.height = mo29953A();
            this.f33137n.requestLayout();
            ViewGroup viewGroup4 = this.f33139p;
            if (viewGroup4 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup4.getLayoutParams();
                layoutParams2.width = mo29954l();
                layoutParams2.height = mo29953A();
                this.f33139p.requestLayout();
                return;
            }
            return;
        }
        view.setVisibility(8);
        this.f33121b0 = JarUtils.loadAnimation(this.f34374a, C4662R.anim.nsdk_anim_rg_slide_in_left);
        this.f33122c0 = JarUtils.loadAnimation(this.f34374a, C4662R.anim.nsdk_anim_rg_slide_out_left);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f33137n.getLayoutParams();
        marginLayoutParams.width = mo29955r();
        marginLayoutParams.height = m36046T();
        C6378a c6378a = C6378a.f29433a;
        if (c6378a.m31110k()) {
            marginLayoutParams.leftMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
            marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top);
        }
        this.f33137n.requestLayout();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f33136m.getLayoutParams();
        if (c6378a.m31110k()) {
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
            marginLayoutParams2.rightMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_road_map_icar_margin_right);
        }
        this.f33136m.requestLayout();
        ViewGroup viewGroup5 = this.f33139p;
        if (viewGroup5 != null) {
            ViewGroup.LayoutParams layoutParams3 = viewGroup5.getLayoutParams();
            layoutParams3.width = mo29955r();
            layoutParams3.height = m36046T();
            this.f33139p.requestLayout();
        }
    }

    /* JADX INFO: renamed from: j0 */
    private boolean m36028j0() {
        int iM37843a;
        int iM37843a2;
        if (this.f33143t == null || this.f33144u == null || this.f33103J == null || this.f33145v == null || this.f33146w == null || this.f33100G == null || this.f33123d0 == null || this.f33125f0 == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "isNextTurnWidthEnough-> view == null,return ! ");
            }
            return false;
        }
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_shadow_left) * 2;
        TextView textView = this.f33143t;
        int iM37843a3 = C7089k.m37843a(textView, textView.getText().toString());
        int dimensionPixelOffset2 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_margin_left);
        int dimensionPixelOffset3 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_margin_left);
        TextView textView2 = this.f33144u;
        int iM37843a4 = C7089k.m37843a(textView2, textView2.getText().toString());
        int dimensionPixelOffset4 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_unit_margin_left);
        int dimensionPixelOffset5 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_unit_margin_left);
        int dimensionPixelOffset6 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_guide_first_turn_icon_size);
        if (this.f33103J.getVisibility() == 0) {
            TextView textView3 = this.f33103J;
            iM37843a = C7089k.m37843a(textView3, textView3.getText().toString());
        } else {
            iM37843a = 0;
        }
        TextView textView4 = this.f33145v;
        int iM37843a5 = C7089k.m37843a(textView4, textView4.getText().toString());
        int dimensionPixelOffset7 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_enter_text_margin_left);
        TextView textView5 = this.f33146w;
        int iM37843a6 = C7089k.m37843a(textView5, textView5.getText().toString());
        int dimensionPixelOffset8 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_remain_dist_unit_margin_left);
        int dimensionPixelOffset9 = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_10dp);
        boolean zIsEmpty = TextUtils.isEmpty(this.f33109P);
        if (zIsEmpty) {
            TextView textView6 = this.f33100G;
            iM37843a2 = C7089k.m37843a(textView6, textView6.getText().toString());
        } else {
            TextView textView7 = this.f33125f0;
            iM37843a2 = C7089k.m37843a(textView7, textView7.getText().toString());
        }
        int dimensionPixelOffset10 = iM37843a2 + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_enlarge_next_turn_size);
        int iM31101e = C6828x.m34987a().m35163G0() ? C6378a.f29433a.m31101e() : mo29955r();
        int i10 = dimensionPixelOffset + iM37843a3 + dimensionPixelOffset2 + iM37843a4 + dimensionPixelOffset4;
        int iM37843a7 = dimensionPixelOffset5 + i10 + dimensionPixelOffset6 + iM37843a + iM37843a5 + dimensionPixelOffset3 + dimensionPixelOffset7 + iM37843a6 + dimensionPixelOffset8 + dimensionPixelOffset9;
        if (!zIsEmpty) {
            iM37843a7 = i10 + dimensionPixelOffset9 + dimensionPixelOffset3 + C7089k.m37843a(this.f33123d0, this.f33109P + SystemInfoUtil.COMMA) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp);
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGMMEnlargeRoadMapView", "isNextTurnWidthEnough-> 总宽度= " + iM31101e + "剩余空间= " + (iM31101e - iM37843a7) + " 需要空间= " + dimensionPixelOffset10);
        }
        return iM31101e - iM37843a7 > dimensionPixelOffset10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public boolean m36029k0() {
        if (this.f33127h0 == null) {
            m36023f0();
        }
        C5543m c5543m = this.f33127h0;
        if (c5543m != null) {
            return c5543m.m27002e().getValue().booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: l0 */
    private void m36030l0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "update raster, raster type=" + this.f33106M + SystemInfoUtil.COMMA + this.f33115V + SystemInfoUtil.COMMA + this.f33119Z);
        }
        if (this.f33115V || this.f33119Z) {
            this.f33119Z = false;
            if (RouteGuideParams.RasterType.DIRECT_BOARD.equals(this.f33106M)) {
                m36035q0();
            } else if (RouteGuideParams.RasterType.GRID.equals(this.f33106M)) {
                m36040v0();
            } else if (RouteGuideParams.RasterType.VECTOR.equals(this.f33106M)) {
                m36043y0();
            } else if (RouteGuideParams.RasterType.STREET.equals(this.f33106M)) {
                m36041w0();
            }
        }
        m36038t0();
        m36039u0();
        m36042x0();
        m36032n0();
    }

    /* JADX INFO: renamed from: m0 */
    private void m36031m0() {
        Drawable drawableM36591d;
        if (!C6929b0.m36405D().m36454w() || (drawableM36591d = C6929b0.m36405D().m36428d().m36591d()) == null || this.f33098E == null || this.f33099F == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "初始化恢复 随后 内容（放大图）");
        }
        this.f33099F.setImageDrawable(drawableM36591d);
        mo29966b(0);
    }

    /* JADX INFO: renamed from: n0 */
    private void m36032n0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f33109P);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f33110Q);
        TextView textView = this.f33123d0;
        if (textView != null) {
            m36005a(textView, !zIsEmpty ? 0 : 8);
            this.f33123d0.setText(this.f33109P);
            m36018e(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_240dp));
        }
        View view = this.f33126g0;
        if (view == null || this.f33124e0 == null) {
            return;
        }
        if (zIsEmpty2) {
            m36005a(view, 8);
            return;
        }
        if (!m36028j0()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "空间不够隐藏mReplaceNextTurnLayout");
            }
            m36005a(this.f33126g0, 8);
            return;
        }
        m36005a(this.f33126g0, 0);
        TextView textView2 = this.f33123d0;
        if (textView2 != null) {
            textView2.setText(this.f33109P + SystemInfoUtil.COMMA);
        }
        try {
            boolean zM37503a = C7035b.m37503a();
            ImageView imageView = this.f33124e0;
            if (zM37503a) {
                imageView.setImageDrawable(JarUtils.getResources().getDrawable(this.f33111R));
            } else {
                imageView.setImageDrawable(C7035b.m37501a(this.f33111R));
            }
        } catch (Throwable unused) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMMEnlargeRoadMapView", "setReplaceNextTurnIcon setImageDrawable throwable");
            }
        }
        this.f33111R = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public void m36033o0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "showEndAfter()");
        }
        if (m36029k0()) {
            C6851a.m35113X1().m35257b(true);
        }
    }

    /* JADX INFO: renamed from: p0 */
    private void m36034p0() {
        if (C6938i.m36542u().m36558c() != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "!# updateVectorMapView: set bitmap");
            }
            this.f33141r.setImageBitmap(C6938i.m36542u().m36558c());
            this.f33141r.setBackgroundResource(R.color.transparent);
            m36005a(this.f33141r, 0);
            m36005a((View) this.f33142s, 8);
            m36005a(this.f33138o, 0);
        }
    }

    /* JADX INFO: renamed from: q0 */
    private synchronized void m36035q0() {
        try {
            ImageView imageView = this.f33141r;
            if (imageView != null && this.f33138o != null) {
                C7089k.m37846a(imageView);
                if (C6938i.m36542u().m36553b() != null && C6938i.m36542u().m36558c() != null) {
                    this.f33141r.setImageBitmap(C6938i.m36542u().m36553b());
                    this.f33141r.setBackgroundDrawable(new BitmapDrawable(C6938i.m36542u().m36558c()));
                }
                m36005a(this.f33138o, 0);
                m36005a(this.f33141r, 0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r0 */
    private void m36036r0() {
        C5978b c5978bM34245v;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "updateICarLaneViewByHide: ");
        }
        if (C6378a.f29433a.m31108i() || (c5978bM34245v = C6784b.m34169g0().m34245v()) == null) {
            return;
        }
        c5978bM34245v.m20786j().m19141e("GuidePanelICar").m19123a(20201).m19124a(Integer.valueOf(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_land_height) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top))).m19131b(Boolean.FALSE).m19126a();
    }

    /* JADX INFO: renamed from: s0 */
    private void m36037s0() {
        C5978b c5978bM34245v;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "updateICarLaneViewByShow: ");
        }
        C6378a c6378a = C6378a.f29433a;
        if (c6378a.m31108i() || (c5978bM34245v = C6784b.m34169g0().m34245v()) == null) {
            return;
        }
        int iM36003Z = m36003Z();
        if (C6784b.m34169g0().m34244u().mo21352h() || c6378a.m31108i()) {
            iM36003Z -= ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
        }
        c5978bM34245v.m20786j().m19141e("GuidePanelICar").m19123a(20201).m19124a(Integer.valueOf(iM36003Z)).m19131b(Boolean.TRUE).m19126a();
    }

    /* JADX INFO: renamed from: t0 */
    private void m36038t0() {
        String strValueOf;
        String strSubstring;
        int iEnd;
        if (this.f33143t == null || this.f33148y == null || this.f33097D == null || this.f33144u == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "updateProgress fail has null view");
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(this.f33113T, C7283p0.a.ZH, sb2);
        try {
            Matcher matcher = Pattern.compile("\\d+").matcher(sb2);
            if (!matcher.find() || (iEnd = matcher.end()) < 0 || iEnd >= sb2.length()) {
                strSubstring = "";
                strValueOf = strSubstring;
            } else {
                strValueOf = sb2.substring(0, iEnd);
                try {
                    strSubstring = sb2.substring(iEnd);
                } catch (Exception unused) {
                    strSubstring = "";
                }
            }
        } catch (Exception unused2) {
            strValueOf = "";
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGMMEnlargeRoadMapView", "updateProgress distance = " + ((Object) sb2) + ", distanceValue = " + strValueOf + ", distanceUnit = " + strSubstring);
        }
        if (!TextUtils.isEmpty(this.f33109P)) {
            strValueOf = String.valueOf(this.f33113T);
            strSubstring = "米后";
        }
        if (TextUtils.isEmpty(strValueOf) || TextUtils.isEmpty(strSubstring)) {
            m36005a(this.f33143t, 8);
            m36005a(this.f33144u, 8);
        } else {
            m36005a(this.f33143t, 0);
            m36005a(this.f33144u, 0);
            boolean z10 = this.f33116W;
            TextView textView = this.f33143t;
            if (z10) {
                textView.setText("现在");
                m36006a(this.f33143t, "现在");
                this.f33144u.setText("");
            } else {
                textView.setText(strValueOf);
                m36006a(this.f33143t, strValueOf);
                this.f33144u.setText(strSubstring);
            }
        }
        this.f33148y.setProgress(this.f33114U);
        if (RouteGuideParams.RasterType.STREET.equals(this.f33106M) && this.f33107N != 3) {
            m36005a(this.f33097D, 0);
        }
        View view = this.f33096C;
        if (view != null) {
            m36005a(view, 4);
        }
    }

    /* JADX INFO: renamed from: u0 */
    private void m36039u0() {
        if (this.f33146w == null || this.f33145v == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "updateRoadInfo fail view is null");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGMMEnlargeRoadMapView", "updateRoadInfo, roadName=" + this.f33108O + ", mHighWayExitCode=" + this.f33104K + ", mHighWayExitName=" + this.f33105L);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f33109P);
        if (!TextUtils.isEmpty(this.f33104K) && !TextUtils.isEmpty(this.f33105L)) {
            m36005a(this.f33103J, zIsEmpty ? 0 : 8);
            this.f33103J.setText(this.f33104K);
            this.f33145v.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_hw_go));
            m36021f(m36020e0());
            String str = this.f33105L + f33093m0;
            this.f33105L = str;
            this.f33146w.setText(str);
            m36005a(this.f33146w, zIsEmpty ? 0 : 8);
            m36005a(this.f33145v, zIsEmpty ? 0 : 8);
            return;
        }
        m36021f(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_234dp));
        m36005a(this.f33103J, 8);
        if (RouteGuideParams.RasterType.VECTOR.equals(this.f33106M) || RouteGuideParams.RasterType.DIRECT_BOARD.equals(this.f33106M) || RouteGuideParams.RasterType.GRID.equals(this.f33106M) || RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
            m36005a(this.f33146w, zIsEmpty ? 0 : 8);
            m36005a(this.f33145v, zIsEmpty ? 0 : 8);
            this.f33145v.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_enter));
            boolean zIsEmpty2 = TextUtils.isEmpty(this.f33108O);
            TextView textView = this.f33146w;
            if (zIsEmpty2) {
                textView.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_no_name_road));
                return;
            } else {
                textView.setText(this.f33108O);
                return;
            }
        }
        if (!RouteGuideParams.RasterType.STREET.equals(this.f33106M)) {
            m36005a(this.f33146w, 8);
            m36005a(this.f33145v, 8);
            return;
        }
        m36005a(this.f33145v, 0);
        this.f33145v.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive));
        boolean zIsEmpty3 = TextUtils.isEmpty(this.f33108O);
        TextView textView2 = this.f33146w;
        if (zIsEmpty3) {
            m36005a(textView2, 8);
        } else {
            m36005a(textView2, 0);
            this.f33146w.setText(this.f33108O);
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m36040v0() {
        ImageView imageView = this.f33141r;
        if (imageView == null || this.f33138o == null) {
            return;
        }
        C7089k.m37846a(imageView);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "updateSimpleModelView");
        }
        if (C6938i.m36542u().m36553b() != null && C6938i.m36542u().m36558c() != null) {
            this.f33141r.setImageBitmap(C6938i.m36542u().m36553b());
            this.f33141r.setBackgroundDrawable(new BitmapDrawable(C6938i.m36542u().m36558c()));
        } else if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "getArrowBitmap=" + C6938i.m36542u().m36553b() + ", getBGBitmap=" + C6938i.m36542u().m36558c());
        }
        m36005a(this.f33138o, 0);
        m36005a(this.f33141r, 0);
    }

    /* JADX INFO: renamed from: w0 */
    private void m36041w0() {
        if (this.f33141r == null || this.f33138o == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "updateStreetView, roadName=" + this.f33108O);
        }
        C7089k.m37846a(this.f33141r);
        if (TextUtils.isEmpty(C6938i.m36542u().m36563g())) {
            m36034p0();
        } else {
            this.f33132k = true;
            m36015c(C6938i.m36542u().m36563g());
        }
        if (this.f33095B == null || C7080b.m37800b()) {
            return;
        }
        this.f33095B.setVisibility(0);
    }

    /* JADX INFO: renamed from: x0 */
    private void m36042x0() {
        if (this.f33147x == null) {
            return;
        }
        if (!RouteGuideParams.RasterType.VECTOR.equals(this.f33106M) && !RouteGuideParams.RasterType.DIRECT_BOARD.equals(this.f33106M) && !RouteGuideParams.RasterType.GRID.equals(this.f33106M) && !RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
            m36005a(this.f33147x, 8);
            return;
        }
        int i10 = this.f33118Y;
        if (i10 == 0 || i10 == C4662R.drawable.nsdk_drawable_rg_ic_turn_via_1) {
            m36005a(this.f33147x, 8);
            return;
        }
        m36005a(this.f33147x, TextUtils.isEmpty(this.f33109P) ? 0 : 8);
        try {
            boolean zM37503a = C7035b.m37503a();
            ImageView imageView = this.f33147x;
            if (zM37503a) {
                imageView.setImageDrawable(JarUtils.getResources().getDrawable(this.f33118Y));
            } else {
                imageView.setImageDrawable(C7035b.m37501a(this.f33118Y));
            }
        } catch (Throwable unused) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "updateTurnIcon setImageDrawable throwable");
            }
        }
        this.f33118Y = 0;
    }

    /* JADX INFO: renamed from: y0 */
    private void m36043y0() {
        ImageView imageView = this.f33141r;
        if (imageView == null || this.f33138o == null) {
            return;
        }
        C7089k.m37846a(imageView);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "!# updateVectorMapView:");
        }
        if (C6938i.m36542u().m36558c() != null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "!# updateVectorMapView: set bitmap");
            }
            this.f33141r.setImageBitmap(C6938i.m36542u().m36558c());
            this.f33141r.setBackgroundResource(R.color.transparent);
        }
        m36005a(this.f33138o, 0);
        m36005a(this.f33141r, 0);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6141a
    /* JADX INFO: renamed from: A */
    public int mo29953A() {
        return ScreenUtil.getInstance().getHeightPixels() / 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: C */
    public void mo29956C() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "destroyCommonWindowView-> mCommonWindowMapGLSurfaceView= " + this.f33140q);
        }
        InterfaceC7544i interfaceC7544i = this.f33140q;
        if (interfaceC7544i == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (interfaceC7544i.getVisibility() == 0) {
            C7528b c7528b = C7528b.f36215a;
            if (c7528b.m39939b() || c7528b.m39938a()) {
                try {
                    ((ViewGroup) interfaceC7544i.getParent()).removeView((View) interfaceC7544i);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    EnumC7268i.PRO_NAV.m38105a("RGMMEnlargeRoadMapView", "RGMMEnlargeRoadMapView gltexture destroy removeView mParent NPE");
                }
            } else {
                this.f33140q.setDetachWindowListener(new e(this));
            }
        } else {
            try {
                ((ViewGroup) interfaceC7544i.getParent()).removeView((View) interfaceC7544i);
            } catch (Throwable th3) {
                th3.printStackTrace();
                EnumC7268i.PRO_NAV.m38105a("RGMMEnlargeRoadMapView", "RGMMEnlargeRoadMapView destroy removeView mParent NPE");
            }
        }
        m36024g(false);
        this.f33140q = null;
        if (this.f33128i) {
            Log.e("CommonWindow-Time", "destroyCommonWindowView隐藏耗时->" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: G */
    public void mo23837G() {
        super.mo23837G();
        m36001X();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: H */
    public void mo29958H() {
        C6784b.m34169g0().m34249z();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: I */
    public void mo29959I() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "reset: --> ");
        }
        C7089k.m37849b(this.f33141r);
        C7089k.m37849b(this.f33096C);
        mo29956C();
    }

    /* JADX INFO: renamed from: R */
    public void m36044R() {
        if (this.f33142s != null) {
            if (this.f33132k) {
                this.f33132k = false;
                C4666b.m21043d();
            }
            this.f33142s.removeAllViews();
            this.f33142s.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: S */
    public Bitmap m36045S() {
        InterfaceC7544i interfaceC7544i = this.f33140q;
        if (interfaceC7544i == null) {
            LogUtil.out("RGMMEnlargeRoadMapView", "mCommonWindowMapGLSurfaceView == null");
            return null;
        }
        LogUtil.out("RGMMEnlargeRoadMapView", "mCommonWindowMapGLSurfaceView is".concat(interfaceC7544i.getClass().getSimpleName()));
        return this.f33140q.getWindowBitmap();
    }

    /* JADX INFO: renamed from: T */
    public int m36046T() {
        C6378a c6378a = C6378a.f29433a;
        return c6378a.m31110k() ? m36003Z() : c6378a.m31099d() / 2;
    }

    /* JADX INFO: renamed from: U */
    public void m36047U() {
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState())) {
            if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState())) {
                this.f33119Z = true;
            } else {
                this.f33119Z = false;
            }
            mo24431b(C6938i.m36542u().m36562f());
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NextDirectionIndicator", "updateDataByLastest - resetNextTurenView()");
            }
            if (TextUtils.isEmpty(this.f33109P)) {
                m36031m0();
                return;
            }
            LinearLayout linearLayout = this.f33098E;
            if (linearLayout != null) {
                m36005a((View) linearLayout, 8);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: b */
    public boolean mo29966b(int i10) {
        boolean zIsEmpty = TextUtils.isEmpty(this.f33109P);
        LinearLayout linearLayout = this.f33098E;
        if (!zIsEmpty) {
            if (linearLayout != null) {
                m36005a((View) linearLayout, 8);
            }
            return false;
        }
        if (linearLayout == null || this.f33099F == null) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("mNextTurnImg showing? : ");
            sb2.append(this.f33099F.getVisibility() == 0);
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", sb2.toString());
        }
        if (i10 != 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "把随后gone掉了");
            }
            m36005a((View) this.f33098E, 8);
        } else if (m36028j0()) {
            m36005a((View) this.f33098E, 0);
        } else {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "把随后gone掉了");
            }
            m36005a((View) this.f33098E, 8);
        }
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f33130j) {
            return false;
        }
        if (C6378a.f29433a.m31110k() && RouteGuideParams.RasterType.STREET.equals(this.f33106M)) {
            return false;
        }
        super.mo23955g();
        if (this.f33137n != null) {
            m36022f(true);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "show: rasterType --> " + this.f33106M + ", forbidAnimation --> " + this.f33120a0);
            }
            m36005a((View) this.f33137n, 0);
            if (RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
                m36000W();
                m36024g(true);
                m36033o0();
            } else if (this.f33120a0) {
                this.f33120a0 = false;
                m36033o0();
            } else if (C4820j.m21708c()) {
                m36033o0();
            } else {
                this.f33121b0.setDuration(400L);
                this.f33121b0.setAnimationListener(this.f33133k0);
                this.f33137n.startAnimation(this.f33121b0);
            }
        }
        if (!RouteGuideParams.RasterType.VECTOR.equals(this.f33106M) && RouteGuideParams.RasterType.STREET.equals(this.f33106M) && this.f33107N != 3) {
            m36005a((View) this.f33097D, 0);
        }
        m36019e(true);
        m36047U();
        m36037s0();
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: h */
    public void mo23869h() {
        super.mo23869h();
        C6828x.m34987a().m35242a(this.f33134l);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: i */
    public void mo29973i() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "hideWithoutAnimation: rasterType --> " + this.f33106M);
        }
        mo23851a();
        m36024g(false);
        if (this.f33137n != null) {
            m36022f(false);
            this.f33137n.clearAnimation();
            m36005a((View) this.f33137n, 8);
        }
        View view = this.f33094A;
        if (view != null) {
            m36005a(view, 8);
        }
        ImageView imageView = this.f33096C;
        if (imageView != null) {
            m36005a(imageView, 4);
        }
        FrameLayout frameLayout = this.f33097D;
        if (frameLayout != null) {
            m36005a((View) frameLayout, 4);
        }
        View view2 = this.f33095B;
        if (view2 != null) {
            m36005a(view2, 4);
        }
        m36019e(false);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: j */
    public void mo29974j() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "initCommonWindowView-> mCommonWindowMapGLSurfaceView= " + this.f33140q + ", isVisible= " + C6784b.m34169g0().m34184N());
        }
        if (!C6784b.m34169g0().m34184N() || !C6784b.m34169g0().m34180J()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "initCommonWindowView-> isVisible= " + C6784b.m34169g0().m34184N() + ", isNaviPageOnTop= " + C6784b.m34169g0().m34180J());
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC7544i interfaceC7544i = this.f33140q;
        if (interfaceC7544i == null) {
            this.f33140q = C7528b.f36215a.m39936a(this.f34374a, 0, 0, LlmConfig.TEMPERATURE_MIN);
        } else if (interfaceC7544i.getParent() != null) {
            ((ViewGroup) this.f33140q.getParent()).removeView((View) this.f33140q);
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ViewGroup viewGroup = this.f33139p;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.f33139p.addView((View) this.f33140q, layoutParams);
            if (this.f33128i) {
                Log.e("CommonWindow-Time", "initCommonWindowView addView耗时->" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6141a
    /* JADX INFO: renamed from: l */
    public int mo29954l() {
        return -1;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: m */
    public boolean mo29975m() {
        boolean z10;
        ViewGroup viewGroup = this.f33137n;
        if (viewGroup != null) {
            z10 = viewGroup.getVisibility() == 0;
            if (z10) {
                return z10;
            }
        } else {
            z10 = false;
        }
        ViewGroup viewGroup2 = this.f33139p;
        if (viewGroup2 != null) {
            return viewGroup2.getVisibility() == 0;
        }
        return z10;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    public void onPause() {
        super.onPause();
        m36001X();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    public void onResume() {
        super.onResume();
        m36002Y();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: p */
    public void mo29976p() {
        m36026h0();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6141a
    /* JADX INFO: renamed from: r */
    public int mo29955r() {
        C6378a c6378a = C6378a.f29433a;
        if (c6378a.m31110k()) {
            return JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31117c());
        }
        int iM31099d = c6378a.m31099d() / 2;
        return C7050b.m37596e() > iM31099d ? C7050b.m37596e() : iM31099d;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: x */
    public SpannableStringBuilder mo29977x() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        m36008a(this.f33143t, spannableStringBuilder);
        m36008a(this.f33144u, spannableStringBuilder);
        m36008a(this.f33123d0, spannableStringBuilder);
        m36008a(this.f33125f0, spannableStringBuilder);
        m36007a(this.f33124e0, spannableStringBuilder);
        m36007a(this.f33147x, spannableStringBuilder);
        m36008a(this.f33103J, spannableStringBuilder);
        m36008a(this.f33145v, spannableStringBuilder);
        m36008a(this.f33146w, spannableStringBuilder);
        m36008a(this.f33100G, spannableStringBuilder);
        m36007a(this.f33099F, spannableStringBuilder);
        return spannableStringBuilder;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: z */
    public boolean mo29978z() {
        LinearLayout linearLayout = this.f33098E;
        if (linearLayout != null) {
            return linearLayout.isShown();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private void m36021f(int i10) {
        TextView textView = this.f33146w;
        if (textView == null || i10 <= 0 || textView.getMaxWidth() == i10) {
            return;
        }
        this.f33146w.setMaxWidth(i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: e */
    public void mo29970e() {
        super.mo29970e();
        m36002Y();
    }

    /* JADX INFO: renamed from: e */
    private void m36018e(int i10) {
        TextView textView = this.f33123d0;
        if (textView == null || i10 <= 0 || textView.getMaxWidth() == i10) {
            return;
        }
        this.f33123d0.setMaxWidth(i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: c */
    public void mo29967c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.f33137n != null) {
            m36009a(false, bundle, new Object());
        }
        if (BNSettingManager.isRootScreenOpen() && RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M) && EnumC7268i.PRO_NAV.m38120d()) {
            C7318e.m38488l().m38505g();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: c */
    public void mo29968c(boolean z10) {
        this.f33130j = z10;
        if (z10) {
            ViewGroup viewGroup = this.f33137n;
            if (viewGroup != null) {
                m36005a((View) viewGroup, 8);
            }
            mo23851a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
        if (bundle == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "b == null");
                return;
            }
            return;
        }
        if (this.f33137n != null) {
            m36009a(bundle.getBoolean(RouteGuideParams.RGKey.ExpandMap.UpdateProgress), bundle, (Object) null);
        } else {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMMEnlargeRoadMapView", "mEnlargeRoadMapView == null");
            }
        }
        if (BNSettingManager.isRootScreenOpen() && RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M) && EnumC7268i.PRO_NAV.m38120d()) {
            C7318e.m38488l().m38505g();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: b */
    public void mo29965b(boolean z10) {
        this.f33120a0 = z10;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "onDispose start.");
        }
        C7089k.m37846a(this.f33141r);
        m36044R();
        C7089k.m37846a(this.f33096C);
        mo29956C();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMEnlargeRoadMapView", "onDispose end.");
        }
        this.f33098E = null;
        this.f33099F = null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: d */
    public Bitmap mo29969d() {
        try {
            if (C6938i.m36542u().m36558c() == null) {
                return null;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(C6938i.m36542u().m36558c().getWidth(), C6938i.m36542u().m36558c().getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            Matrix matrix = new Matrix();
            canvas.drawBitmap(C6938i.m36542u().m36558c(), matrix, paint);
            if (RouteGuideParams.RasterType.DIRECT_BOARD.equals(this.f33106M) || RouteGuideParams.RasterType.GRID.equals(this.f33106M)) {
                if (C6938i.m36542u().m36553b() != null) {
                    canvas.drawBitmap(C6938i.m36542u().m36553b(), matrix, paint);
                }
            }
            return bitmapCreateBitmap;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m36048b(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    private void m36024g(boolean z10) {
        if (this.f33130j) {
            z10 = false;
        }
        if (this.f33139p != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "showCommonWindowView: --> " + z10 + ", mCommonWindowMapGLSurfaceView: " + this.f33140q);
            }
            C6851a.m35113X1().m35307j(z10);
            InterfaceC7544i interfaceC7544i = this.f33140q;
            if (z10) {
                if (interfaceC7544i != 0 && this.f33139p != null) {
                    m36005a((View) interfaceC7544i, 0);
                    ImageView imageView = this.f33141r;
                    if (imageView != null) {
                        m36005a(imageView, 4);
                    }
                }
                m36005a((View) this.f33139p, 0);
            } else {
                if (interfaceC7544i != 0) {
                    interfaceC7544i.awakeDrawWaitEvent();
                    m36005a((View) this.f33140q, 8);
                }
                m36005a((View) this.f33139p, 8);
            }
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("showCommonWindowView end --> mCommonWindowMapGLSurfaceView= ");
                InterfaceC7544i interfaceC7544i2 = this.f33140q;
                sb2.append(interfaceC7544i2 == null ? "null" : Integer.valueOf(interfaceC7544i2.getVisibility()));
                sb2.append(", mCommonWindowRl.getChildCount= ");
                ViewGroup viewGroup = this.f33139p;
                sb2.append(viewGroup != null ? Integer.valueOf(viewGroup.getChildCount()) : "null");
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", sb2.toString());
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        m36027i0();
        if (this.f33140q == null || !RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
            return;
        }
        if (this.f33128i) {
            Log.e("CommonWindow-Time", "orientationChanged->");
        }
        mo29956C();
        mo29974j();
    }

    /* JADX INFO: renamed from: a */
    private void m36006a(View view, Object obj) {
        this.f33129i0.put(view, obj);
    }

    /* JADX INFO: renamed from: a */
    private void m36005a(View view, int i10) {
        this.f33131j0.put(view, Integer.valueOf(i10));
        view.setVisibility(i10);
    }

    /* JADX INFO: renamed from: a */
    private void m36008a(TextView textView, SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length();
        if (textView != null && this.f33131j0.containsKey(textView) && ((Integer) this.f33131j0.get(textView)).intValue() == 0 && !TextUtils.isEmpty(textView.getText())) {
            spannableStringBuilder.append(textView.getText());
            Typeface typeface = Typeface.DEFAULT;
            if (Build.VERSION.SDK_INT >= 28) {
                spannableStringBuilder.setSpan(C6896j0.m35930a(typeface), length, spannableStringBuilder.length(), 34);
                return;
            } else {
                spannableStringBuilder.setSpan(new TypefaceSpan("sans-serif"), length, spannableStringBuilder.length(), 34);
                return;
            }
        }
        LogUtil.out("RGMMEnlargeRoadMapView", "setTextSpan fail");
    }

    /* JADX INFO: renamed from: a */
    private void m36007a(ImageView imageView, SpannableStringBuilder spannableStringBuilder) {
        LogUtil.out("RGMMEnlargeRoadMapView", spannableStringBuilder.toString());
        spannableStringBuilder.append(" ");
        int length = spannableStringBuilder.length();
        if (imageView != null && this.f33131j0.containsKey(imageView) && ((Integer) this.f33131j0.get(imageView)).intValue() == 0 && imageView.getDrawable() != null) {
            try {
                spannableStringBuilder.setSpan(new ImageSpan(imageView.getDrawable().mutate().getConstantState().newDrawable(), 1), length - 1, length, 33);
            } catch (Exception unused) {
            }
        } else {
            LogUtil.out("RGMMEnlargeRoadMapView", "setImageSpan fail");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        m36036r0();
        if (this.f33137n != null) {
            m36022f(false);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMEnlargeRoadMapView", "hide: rasterType --> " + this.f33106M);
            }
            if (RouteGuideParams.RasterType.COMMON_WINDOW.equals(this.f33106M)) {
                this.f33121b0.setAnimationListener(null);
                ViewGroup viewGroup = this.f33137n;
                if (viewGroup != null) {
                    m36005a((View) viewGroup, 8);
                }
                m36025g0();
            } else if (!this.f33120a0) {
                this.f33121b0.setAnimationListener(null);
                if (C4820j.m21708c()) {
                    m36025g0();
                } else {
                    this.f33122c0.setDuration(400L);
                    this.f33122c0.setAnimationListener(this.f33135l0);
                    this.f33137n.startAnimation(this.f33122c0);
                }
            } else {
                this.f33120a0 = false;
            }
        }
        View view = this.f33094A;
        if (view != null) {
            m36005a(view, 8);
        }
        ImageView imageView = this.f33096C;
        if (imageView != null) {
            m36005a(imageView, 4);
        }
        FrameLayout frameLayout = this.f33097D;
        if (frameLayout != null) {
            m36005a((View) frameLayout, 4);
        }
        View view2 = this.f33095B;
        if (view2 != null) {
            m36005a(view2, 4);
        }
        m36044R();
        m35999V();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b
    /* JADX INFO: renamed from: a */
    public boolean mo29962a(Drawable drawable) {
        ImageView imageView;
        if (!TextUtils.isEmpty(this.f33109P) || drawable == null || (imageView = this.f33099F) == null) {
            return false;
        }
        imageView.setImageDrawable(drawable);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static int m36004a(Context context) {
        int iM35341r = C6828x.m34987a().m35341r() - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_shadow_left);
        return C6784b.m34169g0().m34244u().mo21352h() ? iM35341r - ScreenUtil.getInstance().getStatusBarHeightFullScreen(context) : iM35341r;
    }
}
