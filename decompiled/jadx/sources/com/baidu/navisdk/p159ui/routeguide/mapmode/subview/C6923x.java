package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.floatview.C5591a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.x */
/* JADX INFO: loaded from: classes3.dex */
public class C6923x {

    /* JADX INFO: renamed from: a */
    private ViewGroup f33444a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f33445b;

    /* JADX INFO: renamed from: c */
    private WindowManager.LayoutParams f33446c;

    /* JADX INFO: renamed from: d */
    private WindowManager f33447d;

    /* JADX INFO: renamed from: l */
    private TextView f33455l;

    /* JADX INFO: renamed from: m */
    private TextView f33456m;

    /* JADX INFO: renamed from: n */
    private TextView f33457n;

    /* JADX INFO: renamed from: p */
    private TextView f33459p;

    /* JADX INFO: renamed from: r */
    private int f33461r;

    /* JADX INFO: renamed from: s */
    private float f33462s;

    /* JADX INFO: renamed from: t */
    private float f33463t;

    /* JADX INFO: renamed from: u */
    private float f33464u;

    /* JADX INFO: renamed from: v */
    private float f33465v;

    /* JADX INFO: renamed from: e */
    private View f33448e = null;

    /* JADX INFO: renamed from: f */
    private View f33449f = null;

    /* JADX INFO: renamed from: g */
    private View f33450g = null;

    /* JADX INFO: renamed from: h */
    private TextView f33451h = null;

    /* JADX INFO: renamed from: i */
    private TextView f33452i = null;

    /* JADX INFO: renamed from: j */
    private TextView f33453j = null;

    /* JADX INFO: renamed from: k */
    private TextView f33454k = null;

    /* JADX INFO: renamed from: o */
    private TextView f33458o = null;

    /* JADX INFO: renamed from: q */
    private ImageView f33460q = null;

    /* JADX INFO: renamed from: w */
    private boolean f33466w = false;

    /* JADX INFO: renamed from: x */
    private boolean f33467x = false;

    /* JADX INFO: renamed from: y */
    private InterfaceC1017b0<C5586b> f33468y = new a();

    /* JADX INFO: renamed from: z */
    private WeakReference<C5591a> f33469z = null;

    /* JADX INFO: renamed from: A */
    private float f33441A = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: B */
    private float f33442B = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: C */
    private boolean f33443C = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.x$a */
    public class a implements InterfaceC1017b0<C5586b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMRouteGuideFloatView", "update simpleModeGuide data:" + c5586b);
            }
            C6923x.this.m36349g(c5586b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.x$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7411b.m39083r().m39089b("3.x.3");
            C6923x.this.m36353a();
            C5255k.f25694d = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.x$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7086h.m37839a()) {
                return;
            }
            C7411b.m39083r().m39089b("3.x.4");
            C4666b.m21052e0();
            C6923x.this.m36353a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.x$d */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return C6923x.this.m36339a(motionEvent);
        }
    }

    public C6923x() {
        m36348g();
        m36350h();
        m36347f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m36339a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f33462s = motionEvent.getX();
            this.f33463t = motionEvent.getY();
            this.f33441A = motionEvent.getRawX();
            this.f33442B = motionEvent.getRawY();
            this.f33443C = false;
            return false;
        }
        if (action == 1) {
            m36352j();
            return this.f33443C;
        }
        if (action != 2) {
            return false;
        }
        this.f33464u = motionEvent.getRawX();
        this.f33465v = motionEvent.getRawY() - ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
        if (Math.abs(this.f33441A - motionEvent.getRawX()) > this.f33461r || Math.abs(this.f33442B - motionEvent.getRawY()) > this.f33461r) {
            this.f33443C = true;
        }
        m36352j();
        return false;
    }

    /* JADX INFO: renamed from: b */
    private int m36341b(C5586b c5586b) {
        TextView textView = this.f33459p;
        if (textView != null) {
            textView.setText(c5586b.m27241m());
        }
        ImageView imageView = this.f33460q;
        if (imageView == null) {
            return 2;
        }
        imageView.setImageResource(c5586b.m27242n());
        return 2;
    }

    /* JADX INFO: renamed from: c */
    private int m36342c(C5586b c5586b) {
        ImageView imageView = this.f33460q;
        if (imageView != null) {
            imageView.setImageResource(c5586b.m27242n());
        }
        if (!c5586b.m27244p()) {
            TextView textView = this.f33454k;
            if (textView != null && this.f33455l != null) {
                textView.setText(c5586b.m27220c());
                this.f33455l.setText(c5586b.m27224d());
            }
            TextView textView2 = this.f33456m;
            if (textView2 != null) {
                textView2.setText(m36337a(ScreenUtil.getInstance().dip2px(72), c5586b.m27241m()));
                this.f33456m.setVisibility(0);
            }
            TextView textView3 = this.f33458o;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            return 0;
        }
        TextView textView4 = this.f33451h;
        if (textView4 != null) {
            textView4.setText(c5586b.m27241m());
        }
        TextView textView5 = this.f33452i;
        if (textView5 != null) {
            textView5.setText(c5586b.m27220c());
        }
        TextView textView6 = this.f33453j;
        if (textView6 != null) {
            textView6.setText(c5586b.m27224d());
        }
        TextView textView7 = this.f33458o;
        if (textView7 == null) {
            return 1;
        }
        textView7.setVisibility(8);
        return 1;
    }

    /* JADX INFO: renamed from: d */
    private int m36343d(C5586b c5586b) {
        try {
            this.f33460q.setImageResource(c5586b.m27242n());
        } catch (Throwable unused) {
        }
        TextView textView = this.f33454k;
        if (textView != null && this.f33455l != null) {
            textView.setText("");
            this.f33455l.setText(c5586b.m27240l());
        }
        TextView textView2 = this.f33456m;
        if (textView2 == null) {
            return 3;
        }
        textView2.setText("");
        return 3;
    }

    /* JADX INFO: renamed from: e */
    private int m36344e(C5586b c5586b) {
        try {
            this.f33460q.setImageDrawable(JarUtils.getResources().getDrawable(c5586b.m27242n()));
        } catch (Throwable unused) {
        }
        TextView textView = this.f33454k;
        if (textView != null && this.f33455l != null) {
            textView.setText(c5586b.m27220c());
            this.f33455l.setText(c5586b.m27224d());
        }
        TextView textView2 = this.f33456m;
        if (textView2 != null) {
            textView2.setText(c5586b.m27241m());
        }
        TextView textView3 = this.f33458o;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        if (!c5586b.m27244p()) {
            return 0;
        }
        TextView textView4 = this.f33452i;
        if (textView4 != null) {
            textView4.setText(c5586b.m27220c());
        }
        TextView textView5 = this.f33453j;
        if (textView5 != null) {
            textView5.setText(c5586b.m27224d());
        }
        TextView textView6 = this.f33451h;
        if (textView6 == null) {
            return 1;
        }
        textView6.setText(c5586b.m27241m());
        return 1;
    }

    /* JADX INFO: renamed from: f */
    private void m36347f() {
        ViewGroup viewGroup = (ViewGroup) JarUtils.inflate(C4665a.m20958c().m20959a(), C4662R.layout.nsdk_layout_rg_mapmode_floatview_layout, null);
        this.f33444a = viewGroup;
        this.f33448e = viewGroup.findViewById(C4662R.id.bnav_rg_float_direction_mode);
        this.f33449f = this.f33444a.findViewById(C4662R.id.bnav_rg_float_along_mode);
        this.f33450g = this.f33444a.findViewById(C4662R.id.bnav_rg_float_fuzzy_mode);
        this.f33445b = (ViewGroup) this.f33444a.findViewById(C4662R.id.bnav_rg_floatview_content);
        this.f33460q = (ImageView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_turn_icon);
        this.f33454k = (TextView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_after_meters_multi_tv);
        this.f33456m = (TextView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_go_where_multi_tv);
        this.f33455l = (TextView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_after_label_info);
        this.f33457n = (TextView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_ic_code);
        this.f33458o = (TextView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_direction);
        this.f33451h = (TextView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_cur_road_name_tv);
        this.f33452i = (TextView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_cur_road_remain_dist_tv);
        this.f33453j = (TextView) this.f33444a.findViewById(C4662R.id.bnav_rg_float_cur_road_remain_dist_word);
        this.f33459p = (TextView) this.f33450g.findViewById(C4662R.id.bnav_rg_float_fuzzy_tv);
        this.f33444a.findViewById(C4662R.id.bnav_rg_float_control_panel_close).setOnClickListener(new b());
        this.f33444a.setOnClickListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m36349g(C5586b c5586b) {
        int iM36344e;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("RGMMRouteGuideFloatView", "updatePanelData = " + c5586b);
        }
        if (c5586b == null || this.f33444a == null) {
            LogUtil.m37974e("RGMMRouteGuideFloatView", "updatePanelData --> guideData==null || mFloatLayout == null");
            return;
        }
        switch (c5586b.m27237j()) {
            case 0:
            case 4:
                iM36344e = m36344e(c5586b);
                break;
            case 1:
            case 2:
                iM36344e = m36341b(c5586b);
                break;
            case 3:
                iM36344e = m36346f(c5586b);
                break;
            case 5:
                iM36344e = m36342c(c5586b);
                break;
            case 6:
                iM36344e = m36343d(c5586b);
                break;
            case 7:
                iM36344e = m36336a(c5586b);
                break;
            default:
                iM36344e = 0;
                break;
        }
        if (iM36344e == 0 || 3 == iM36344e) {
            this.f33448e.setVisibility(0);
            this.f33449f.setVisibility(8);
            this.f33450g.setVisibility(8);
        } else if (1 == iM36344e) {
            this.f33448e.setVisibility(8);
            this.f33449f.setVisibility(0);
            this.f33450g.setVisibility(8);
        } else if (2 == iM36344e) {
            this.f33448e.setVisibility(8);
            this.f33449f.setVisibility(8);
            this.f33450g.setVisibility(0);
        }
        this.f33445b.requestLayout();
        this.f33445b.invalidate();
    }

    /* JADX INFO: renamed from: h */
    private void m36350h() {
        this.f33461r = ScreenUtil.getInstance().dip2px(4);
        C6378a c6378a = C6378a.f29433a;
        c6378a.m31101e();
        c6378a.m31099d();
    }

    /* JADX INFO: renamed from: i */
    private void m36351i() {
        WeakReference<C5591a> weakReference = this.f33469z;
        if (weakReference == null || !this.f33467x) {
            return;
        }
        this.f33467x = false;
        C5591a c5591a = weakReference.get();
        this.f33469z = null;
        if (c5591a != null) {
            c5591a.m27287d().removeObserver(this.f33468y);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m36352j() {
        WindowManager.LayoutParams layoutParams = this.f33446c;
        layoutParams.x = (int) (this.f33464u - this.f33462s);
        layoutParams.y = (int) (this.f33465v - this.f33463t);
        try {
            this.f33447d.updateViewLayout(this.f33444a, layoutParams);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m36354b() {
        return this.f33466w;
    }

    /* JADX INFO: renamed from: d */
    public void m36356d() {
    }

    /* JADX INFO: renamed from: e */
    private void m36345e() {
        C5978b c5978bM34245v;
        C5591a c5591a;
        if (this.f33467x || (c5978bM34245v = C6784b.m34169g0().m34245v()) == null || (c5591a = (C5591a) c5978bM34245v.mo25969c(C5591a.class)) == null) {
            return;
        }
        this.f33467x = true;
        this.f33469z = new WeakReference<>(c5591a);
        c5591a.m27287d().observeForever(this.f33468y);
    }

    /* JADX INFO: renamed from: a */
    private String m36337a(int i10, String str) {
        int iLastIndexOf;
        TextView textView = this.f33456m;
        return (textView == null || C7089k.m37848a(textView, i10, str, 1) || (iLastIndexOf = str.lastIndexOf(" ")) < 0) ? str : m36337a(i10, str.substring(0, iLastIndexOf));
    }

    /* JADX INFO: renamed from: a */
    public void m36353a() {
        LogUtil.m37974e("RGMMRouteGuideFloatView", "hide");
        try {
            m36351i();
            ViewGroup viewGroup = this.f33444a;
            if (viewGroup != null && viewGroup.getParent() != null) {
                this.f33447d.removeView(this.f33444a);
            }
            this.f33466w = false;
        } catch (Exception e10) {
            LogUtil.m37974e("RGMMRouteGuideFloatView", "hide float excetion e:" + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m36355c() {
        LogUtil.m37974e("RGMMRouteGuideFloatView", "show :" + m36354b());
        if (m36354b()) {
            return true;
        }
        try {
            if (!C5255k.f25695e) {
                C5255k.f25695e = true;
                C7411b.m39083r().m39089b("3.x.2");
            }
            m36356d();
            this.f33444a.setOnTouchListener(new d());
            this.f33447d.addView(this.f33444a, this.f33446c);
            this.f33466w = true;
            m36345e();
            return true;
        } catch (Exception e10) {
            LogUtil.m37974e("RGMMRouteGuideFloatView", "float excetion e:" + e10.getMessage());
            this.f33466w = false;
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private int m36336a(C5586b c5586b) {
        try {
            this.f33460q.setImageDrawable(null);
        } catch (Throwable unused) {
        }
        TextView textView = this.f33454k;
        if (textView != null && this.f33455l != null) {
            textView.setText("");
            this.f33455l.setText("当前行驶在");
        }
        TextView textView2 = this.f33456m;
        if (textView2 == null) {
            return 3;
        }
        textView2.setText("无数据道路上");
        return 3;
    }

    /* JADX INFO: renamed from: g */
    private void m36348g() {
        this.f33446c = new WindowManager.LayoutParams();
        this.f33447d = (WindowManager) C4665a.m20958c().m20959a().getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.f33446c;
        layoutParams.type = 2038;
        layoutParams.format = 1;
        layoutParams.flags = 8;
        layoutParams.gravity = 51;
        layoutParams.x = C7080b.m37804d(C4662R.dimen.navi_dimens_25dp);
        WindowManager.LayoutParams layoutParams2 = this.f33446c;
        layoutParams2.y = 0;
        layoutParams2.width = C7080b.m37804d(C4662R.dimen.navi_dimens_196dp);
        this.f33446c.height = C7080b.m37804d(C4662R.dimen.navi_dimens_52dp);
    }

    /* JADX INFO: renamed from: f */
    private int m36346f(C5586b c5586b) {
        try {
            this.f33460q.setImageResource(c5586b.m27242n());
        } catch (Throwable unused) {
        }
        TextView textView = this.f33454k;
        if (textView != null && this.f33455l != null) {
            textView.setText(c5586b.m27235i());
            this.f33455l.setText("");
        }
        TextView textView2 = this.f33456m;
        if (textView2 != null) {
            textView2.setText(c5586b.m27241m());
        }
        TextView textView3 = this.f33458o;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        return 0;
    }
}
