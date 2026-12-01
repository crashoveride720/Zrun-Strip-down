package com.baidu.platform.comapi.bikenavi.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.bikenavi.controllers.BNavigatorWrapper;
import com.baidu.mapapi.bikenavi.model.BikeNaviDisplayOption;
import com.baidu.mapapi.bikenavi.model.C3765a;
import com.baidu.mapapi.bikenavi.model.C3766b;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.platform.comapi.bikenavi.p172ui.BikeUiController;
import com.baidu.platform.comapi.bikenavi.p172ui.BikeUiRes;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.p197i.EnumC7755b;
import com.baidu.platform.comapi.walknavi.p199k.p202f.AbstractC7766b;
import com.baidu.platform.comapi.walknavi.p199k.p203g.C7769b;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p220m.C7831a;
import com.baidu.platform.comapi.wnplatform.p222o.EnumC7848c;
import com.baidu.platform.comapi.wnplatform.p223p.C7856g;
import com.baidu.platform.comapi.wnplatform.p223p.C7857h;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.a */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC7584a extends AbstractC7766b implements View.OnClickListener {

    /* JADX INFO: renamed from: b */
    private static int f36484b = 0;

    /* JADX INFO: renamed from: c */
    private static int f36485c = 135;

    /* JADX INFO: renamed from: d */
    private static int f36486d = 90;

    /* JADX INFO: renamed from: A */
    private TextView f36487A;

    /* JADX INFO: renamed from: B */
    private TextView f36488B;

    /* JADX INFO: renamed from: C */
    private TextView f36489C;

    /* JADX INFO: renamed from: D */
    private TextView f36490D;

    /* JADX INFO: renamed from: E */
    private TextView f36491E;

    /* JADX INFO: renamed from: F */
    private TextView f36492F;

    /* JADX INFO: renamed from: G */
    private TextView f36493G;

    /* JADX INFO: renamed from: H */
    private TextView f36494H;

    /* JADX INFO: renamed from: I */
    private TextView f36495I;

    /* JADX INFO: renamed from: J */
    private int f36496J;

    /* JADX INFO: renamed from: R */
    private final BikeUiRes f36504R;

    /* JADX INFO: renamed from: e */
    private Activity f36505e;

    /* JADX INFO: renamed from: i */
    private int f36509i;

    /* JADX INFO: renamed from: k */
    private BikeUiController f36511k;

    /* JADX INFO: renamed from: l */
    private ImageView f36512l;

    /* JADX INFO: renamed from: m */
    private ImageView f36513m;

    /* JADX INFO: renamed from: n */
    private RelativeLayout f36514n;

    /* JADX INFO: renamed from: o */
    private RelativeLayout f36515o;

    /* JADX INFO: renamed from: p */
    private RelativeLayout f36516p;

    /* JADX INFO: renamed from: q */
    private CustomScrollView f36517q;

    /* JADX INFO: renamed from: r */
    private TextView f36518r;

    /* JADX INFO: renamed from: s */
    private TextView f36519s;

    /* JADX INFO: renamed from: t */
    private LinearLayout f36520t;

    /* JADX INFO: renamed from: u */
    private TextView f36521u;

    /* JADX INFO: renamed from: v */
    private TextView f36522v;

    /* JADX INFO: renamed from: w */
    private View f36523w;

    /* JADX INFO: renamed from: x */
    private View f36524x;

    /* JADX INFO: renamed from: y */
    private ImageView f36525y;

    /* JADX INFO: renamed from: z */
    private ImageView f36526z;

    /* JADX INFO: renamed from: f */
    private final int f36506f = 1;

    /* JADX INFO: renamed from: g */
    private final int f36507g = 2;

    /* JADX INFO: renamed from: h */
    private final int f36508h = 3;

    /* JADX INFO: renamed from: j */
    private boolean f36510j = false;

    /* JADX INFO: renamed from: K */
    private int f36497K = 0;

    /* JADX INFO: renamed from: L */
    private boolean f36498L = true;

    /* JADX INFO: renamed from: M */
    private C3766b f36499M = null;

    /* JADX INFO: renamed from: N */
    private boolean f36500N = false;

    /* JADX INFO: renamed from: O */
    private C3765a f36501O = null;

    /* JADX INFO: renamed from: P */
    private boolean f36502P = false;

    /* JADX INFO: renamed from: Q */
    private boolean f36503Q = true;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zM41112n = C7699b.m41013m().m41112n();
            ViewOnClickListenerC7584a viewOnClickListenerC7584a = ViewOnClickListenerC7584a.this;
            if (!zM41112n) {
                viewOnClickListenerC7584a.f36511k.m40261a(false, ViewOnClickListenerC7584a.this.f36504R.m42289j());
            } else {
                if (viewOnClickListenerC7584a.f36511k == null || ViewOnClickListenerC7584a.this.f36511k.m40287x() == null) {
                    return;
                }
                ViewOnClickListenerC7584a.this.f36511k.m40287x().mo41042a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC7584a viewOnClickListenerC7584a = ViewOnClickListenerC7584a.this;
            viewOnClickListenerC7584a.f36496J = C7857h.m42337e(viewOnClickListenerC7584a.f36505e) - C7857h.m42333a(ViewOnClickListenerC7584a.this.f36505e, ViewOnClickListenerC7584a.f36485c + ViewOnClickListenerC7584a.f36484b);
            ViewOnClickListenerC7584a.this.f36517q.setBlankHeight(ViewOnClickListenerC7584a.this.f36496J);
            ViewOnClickListenerC7584a.this.f36517q.setStatusHeight(ViewOnClickListenerC7584a.this.f36496J + C7857h.m42333a(ViewOnClickListenerC7584a.this.f36505e, (ViewOnClickListenerC7584a.f36485c + ViewOnClickListenerC7584a.f36484b) - ViewOnClickListenerC7584a.f36486d), 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.a$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7848c status = ViewOnClickListenerC7584a.this.f36517q.getStatus();
            EnumC7848c enumC7848c = EnumC7848c.BOTTOM;
            ViewOnClickListenerC7584a viewOnClickListenerC7584a = ViewOnClickListenerC7584a.this;
            if (status == enumC7848c) {
                viewOnClickListenerC7584a.m40312b(true);
            } else if (viewOnClickListenerC7584a.f36517q.getStatus() == EnumC7848c.TOP) {
                ViewOnClickListenerC7584a.this.m40307a(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.a$e */
    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36531a;

        static {
            int[] iArr = new int[EnumC7848c.values().length];
            f36531a = iArr;
            try {
                iArr[EnumC7848c.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36531a[EnumC7848c.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.a$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view != ViewOnClickListenerC7584a.this.f36521u) {
                return;
            }
            boolean z10 = ViewOnClickListenerC7584a.this.f36510j;
            ViewOnClickListenerC7584a viewOnClickListenerC7584a = ViewOnClickListenerC7584a.this;
            if (z10) {
                if (viewOnClickListenerC7584a.f36521u != null) {
                    ViewOnClickListenerC7584a.this.f36521u.setText(C7865a.m42379b(ViewOnClickListenerC7584a.this.f36505e, ViewOnClickListenerC7584a.this.f36504R.m42290k()));
                }
                ViewOnClickListenerC7584a viewOnClickListenerC7584a2 = ViewOnClickListenerC7584a.this;
                viewOnClickListenerC7584a2.f36510j = !viewOnClickListenerC7584a2.f36510j;
                C7831a.m42177a().m42180a("BikeNaviPG.overview");
                C7699b.m41013m().m41110k().run("[查看全览]按钮点击");
                ViewOnClickListenerC7584a.this.f36522v.setVisibility(8);
                ViewOnClickListenerC7584a.this.f36511k.m40252D();
                ViewOnClickListenerC7584a.this.m40335j();
                ViewOnClickListenerC7584a.this.f36511k.mo40255a(ViewOnClickListenerC7584a.this.f36505e, C7699b.m41013m().m41117s().m42441e(), 10, 0, 0, ViewOnClickListenerC7584a.f36485c + ViewOnClickListenerC7584a.f36484b + 10);
            } else {
                if (viewOnClickListenerC7584a.f36521u != null) {
                    ViewOnClickListenerC7584a.this.f36521u.setText(C7865a.m42379b(ViewOnClickListenerC7584a.this.f36505e, ViewOnClickListenerC7584a.this.f36504R.m42274V()));
                }
                ViewOnClickListenerC7584a viewOnClickListenerC7584a3 = ViewOnClickListenerC7584a.this;
                viewOnClickListenerC7584a3.f36510j = !viewOnClickListenerC7584a3.f36510j;
                C7831a.m42177a().m42180a("BikeNaviPG.continue");
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
                ViewOnClickListenerC7584a.this.f36522v.setVisibility(0);
                C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
                C7699b.m41013m().m41116r().m41978x();
                ViewOnClickListenerC7584a.this.m40330h();
                ViewOnClickListenerC7584a.this.f36511k.mo40255a(ViewOnClickListenerC7584a.this.f36505e, C7699b.m41013m().m41117s().m42441e(), 70, 0, 0, ViewOnClickListenerC7584a.f36484b + 60);
            }
            if (C7699b.m41013m().m41117s().m42441e() != null) {
                C7699b.m41013m().m41117s().m42441e().requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.a$g */
    public class g extends AsyncTask<Integer, Integer, String> {

        /* JADX INFO: renamed from: a */
        private ScrollView f36533a;

        /* JADX INFO: renamed from: b */
        private boolean f36534b;

        /* JADX INFO: renamed from: c */
        private int f36535c = 15;

        public g(ScrollView scrollView, boolean z10) {
            this.f36533a = scrollView;
            this.f36534b = z10;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Integer... numArr) {
            try {
                int i10 = 153;
                int i11 = 0;
                if (this.f36534b) {
                    while (i11 < 153) {
                        i11 += this.f36535c;
                        publishProgress(Integer.valueOf(i11));
                        Thread.sleep(10L);
                    }
                    return null;
                }
                while (i10 > 0) {
                    i10 -= this.f36535c;
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    publishProgress(Integer.valueOf(i10));
                    Thread.sleep(10L);
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onProgressUpdate(Integer... numArr) {
            try {
                int iIntValue = numArr[0].intValue();
                String hexString = Integer.toHexString(iIntValue);
                if (hexString.length() == 1) {
                    hexString = "0".concat(hexString);
                }
                String str = "#" + hexString + "000000";
                C7799a.m42019c("yang12", "onProgressUpdate:" + str + "alpha:" + iIntValue);
                this.f36533a.setBackgroundColor(Color.parseColor(str));
                ViewOnClickListenerC7584a.this.f36497K = iIntValue;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public ViewOnClickListenerC7584a(Context context, BikeUiController bikeUiController, View view, BikeUiRes bikeUiRes) {
        this.f36505e = (Activity) context;
        this.f36511k = bikeUiController;
        this.f36504R = bikeUiRes;
        m40326f(view);
    }

    /* JADX INFO: renamed from: a */
    private boolean m40308a(BikeNaviDisplayOption bikeNaviDisplayOption) {
        if (bikeNaviDisplayOption == null) {
            Log.e("CustomWNaviView", "Load BottomSetting layout failed,BikeNaviDisplayOption is null.");
            return false;
        }
        int bottomSettingLayout = bikeNaviDisplayOption.getBottomSettingLayout();
        if (bottomSettingLayout == 0) {
            Log.e("CustomWNaviView", "BottomSetting layout resource is empty.");
            return false;
        }
        if (this.f36514n == null) {
            Log.e("CustomWNaviView", "BottomSetting layout add failed.");
            return false;
        }
        View viewInflate = LayoutInflater.from(this.f36505e).inflate(bottomSettingLayout, (ViewGroup) this.f36514n, false);
        if (viewInflate == null) {
            Log.e("CustomWNaviView", "Load BottomSetting layout failed,please checking layout.");
            return false;
        }
        if (!C7769b.m41752a().m41762a(this.f36505e, 6, bottomSettingLayout, this)) {
            Log.e("CustomWNaviView", "Parser BottomSetting layout failed,please checking layout.");
            return false;
        }
        C3765a c3765a = this.f36501O;
        if (c3765a == null) {
            Log.e("CustomWNaviView", "Parser BottomSetting layout failed,missing other keywords like TAG attribute or ID attribute.");
            return false;
        }
        if (TextUtils.isEmpty(c3765a.m16567c()) || TextUtils.isEmpty(this.f36501O.m16565b()) || TextUtils.isEmpty(this.f36501O.m16563a())) {
            Log.e("CustomWNaviView", "BottomSetting layout missing other keywords like TAG attribute or ID attribute.");
            return false;
        }
        try {
            this.f36513m = (ImageView) viewInflate.findViewById(Integer.parseInt(this.f36501O.m16567c().replace("@", "")));
            this.f36521u = (TextView) viewInflate.findViewById(Integer.parseInt(this.f36501O.m16565b().replace("@", "")));
            TextView textView = (TextView) viewInflate.findViewById(Integer.parseInt(this.f36501O.m16563a().replace("@", "")));
            this.f36522v = textView;
            if (this.f36513m == null || this.f36521u == null || textView == null) {
                Log.e("CustomWNaviView", "BottomSetting layout control initialize failed,Missing other keywords like TAG attribute or ID attribute.");
                return false;
            }
            this.f36514n.removeAllViews();
            this.f36514n.addView(viewInflate);
            this.f36502P = true;
            this.f36514n.setBackgroundColor(0);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            Log.e("CustomWNaviView", "BottomSetting layout control type error.");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m40313b(BikeNaviDisplayOption bikeNaviDisplayOption) {
        if (bikeNaviDisplayOption == null) {
            Log.e("CustomWNaviView", "Load BikeSpeed layout failed,BikeNaviDisplayOption is null.");
            return false;
        }
        int speedLayout = bikeNaviDisplayOption.getSpeedLayout();
        if (speedLayout == 0) {
            Log.e("CustomWNaviView", "BikeSpeed layout resource is empty.");
            return false;
        }
        if (this.f36520t == null) {
            Log.e("CustomWNaviView", "BikeSpeed layout add failed.");
            return false;
        }
        View viewInflate = LayoutInflater.from(this.f36505e).inflate(speedLayout, (ViewGroup) this.f36520t, false);
        if (viewInflate == null) {
            Log.e("CustomWNaviView", "Load BikeSpeed layout failed,please checking layout.");
            return false;
        }
        if (!C7769b.m41752a().m41762a(this.f36505e, 5, speedLayout, this)) {
            Log.e("CustomWNaviView", "Parser BikeSpeed layout failed,please checking layout.");
            return false;
        }
        C3766b c3766b = this.f36499M;
        if (c3766b == null) {
            Log.e("CustomWNaviView", "Parser BikeSpeed layout failed,missing other keywords like TAG attribute or ID attribute.");
            return false;
        }
        if (TextUtils.isEmpty(c3766b.m16569a()) || TextUtils.isEmpty(this.f36499M.m16571b())) {
            Log.e("CustomWNaviView", "BikeSpeed layout missing other keywords like TAG attribute or ID attribute.");
            return false;
        }
        try {
            this.f36518r = (TextView) viewInflate.findViewById(Integer.parseInt(this.f36499M.m16569a().replace("@", "")));
            TextView textView = (TextView) viewInflate.findViewById(Integer.parseInt(this.f36499M.m16571b().replace("@", "")));
            this.f36519s = textView;
            if (this.f36518r == null || textView == null) {
                Log.e("CustomWNaviView", "BikeSpeed layout control initialize failed,Missing other keywords like TAG attribute or ID attribute.");
                return false;
            }
            this.f36520t.removeAllViews();
            this.f36520t.addView(viewInflate);
            this.f36500N = true;
            this.f36520t.setBackgroundColor(0);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            Log.e("CustomWNaviView", "BikeSpeed layout control type error.");
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m40316c(View view) {
        this.f36517q = (CustomScrollView) view.findViewById(C3594R.id.vw_scroll);
        view.post(new b());
        View viewM42372a = C7865a.m42372a(this.f36505e, C3594R.layout.wsdk_layout_bikenavi_drawer, null);
        this.f36524x = viewM42372a;
        this.f36517q.addContentView(viewM42372a);
        this.f36517q.updateStatus(EnumC7848c.BOTTOM, false);
        this.f36525y = (ImageView) this.f36524x.findViewById(C3594R.id.icon_arrow_up);
        this.f36526z = (ImageView) this.f36524x.findViewById(C3594R.id.icon_arrow_down);
        this.f36487A = (TextView) this.f36524x.findViewById(C3594R.id.drawer_curspeed);
        this.f36488B = (TextView) this.f36524x.findViewById(C3594R.id.drawer_avgspeed);
        this.f36489C = (TextView) this.f36524x.findViewById(C3594R.id.drawer_maxspeed);
        this.f36490D = (TextView) this.f36524x.findViewById(C3594R.id.drawer_remain_dist);
        this.f36491E = (TextView) this.f36524x.findViewById(C3594R.id.drawer_remain_time);
        this.f36492F = (TextView) this.f36524x.findViewById(C3594R.id.drawer_calorie);
        this.f36493G = (TextView) this.f36524x.findViewById(C3594R.id.drawer_altiDiff);
        this.f36494H = (TextView) this.f36524x.findViewById(C3594R.id.drawer_altitude);
        this.f36495I = (TextView) this.f36524x.findViewById(C3594R.id.drawer_progress_info_tv);
        this.f36523w = this.f36524x.findViewById(C3594R.id.drawer_header);
        m40339a(0.0d, 0L);
        ((TextView) this.f36524x.findViewById(C3594R.id.tvRemainingDistance)).setText(C7865a.m42379b(this.f36505e, this.f36504R.m42262J()));
        ((TextView) this.f36524x.findViewById(C3594R.id.tvRemainingTime)).setText(C7865a.m42379b(this.f36505e, this.f36504R.m42264L()));
        ((TextView) this.f36524x.findViewById(C3594R.id.tvCurrentSpeed)).setText(C7865a.m42379b(this.f36505e, this.f36504R.m42292m()));
        ((TextView) this.f36524x.findViewById(C3594R.id.tvAverageVelocity)).setText(C7865a.m42379b(this.f36505e, this.f36504R.m42287h()));
        ((TextView) this.f36524x.findViewById(C3594R.id.tvTopSpeed)).setText(C7865a.m42379b(this.f36505e, this.f36504R.m42272T()));
        ((TextView) this.f36524x.findViewById(C3594R.id.tvAccumulatedClimb)).setText(C7865a.m42379b(this.f36505e, this.f36504R.m42279a()));
        ((TextView) this.f36524x.findViewById(C3594R.id.tvCurrentAltitude)).setText(C7865a.m42379b(this.f36505e, this.f36504R.m42291l()));
        this.f36523w.setOnClickListener(new c());
        this.f36517q.setOnScrollChangeListener(new d());
    }

    /* JADX INFO: renamed from: d */
    private void m40319d(View view) {
        if (view != null) {
            this.f36520t = (LinearLayout) view.findViewById(C3594R.id.speed_layout);
            BNavigatorWrapper.getWNavigator();
            BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
            if (bikeNaviDisplayOptionM41089d != null && !bikeNaviDisplayOptionM41089d.getShowSpeedLayout()) {
                this.f36520t.setVisibility(8);
            }
            if (bikeNaviDisplayOptionM41089d == null || !bikeNaviDisplayOptionM41089d.isUseCustomSpeedLayout()) {
                this.f36518r = (TextView) view.findViewById(C3594R.id.speed_tv);
                this.f36519s = (TextView) view.findViewById(C3594R.id.tv_speed_unit);
            } else {
                if (m40313b(bikeNaviDisplayOptionM41089d)) {
                    return;
                }
                this.f36518r = (TextView) view.findViewById(C3594R.id.speed_tv);
                this.f36519s = (TextView) view.findViewById(C3594R.id.tv_speed_unit);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m40324e(View view) {
        this.f36515o = (RelativeLayout) view.findViewById(C3594R.id.sync_view);
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if (bikeNaviDisplayOptionM41089d == null || bikeNaviDisplayOptionM41089d.getCustomBottomView() == null) {
            return;
        }
        this.f36515o.addView(bikeNaviDisplayOptionM41089d.getCustomBottomView());
        f36484b = bikeNaviDisplayOptionM41089d.getBottomViewHeight();
        this.f36515o.setVisibility(0);
    }

    /* JADX INFO: renamed from: f */
    private void m40326f(View view) {
        this.f36512l = (ImageView) view.findViewById(C3594R.id.bikenavi_btn_location);
        BNavigatorWrapper.getWNavigator();
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if (bikeNaviDisplayOptionM41089d != null && !bikeNaviDisplayOptionM41089d.getShowImageToLocation()) {
            this.f36512l.setVisibility(8);
        }
        m40319d(view);
        m40305a(view);
        m40316c(view);
        this.f36512l.setOnClickListener(this);
        this.f36521u.setOnClickListener(new f());
        this.f36513m.setOnClickListener(new a());
        m40332i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m40330h() {
        this.f36517q.setVisibility(8);
        BNavigatorWrapper.getWNavigator();
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if (bikeNaviDisplayOptionM41089d == null || bikeNaviDisplayOptionM41089d.getShowSpeedLayout()) {
            this.f36520t.setVisibility(0);
        } else {
            this.f36520t.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m40332i() {
        BNavigatorWrapper.getWNavigator();
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if (bikeNaviDisplayOptionM41089d == null || bikeNaviDisplayOptionM41089d.getBikeNaviTypeface() == null) {
            return;
        }
        TextView textView = this.f36518r;
        if (textView != null) {
            textView.setTypeface(bikeNaviDisplayOptionM41089d.getBikeNaviTypeface());
        }
        TextView textView2 = this.f36519s;
        if (textView2 != null) {
            textView2.setTypeface(bikeNaviDisplayOptionM41089d.getBikeNaviTypeface());
        }
        TextView textView3 = this.f36521u;
        if (textView3 != null) {
            textView3.setTypeface(bikeNaviDisplayOptionM41089d.getBikeNaviTypeface());
        }
        TextView textView4 = this.f36522v;
        if (textView4 != null) {
            textView4.setTypeface(bikeNaviDisplayOptionM41089d.getBikeNaviTypeface());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m40335j() {
        this.f36517q.setBackgroundColor(Color.parseColor("#00000000"));
        this.f36497K = 0;
        m40307a(false);
        this.f36517q.setVisibility(0);
        this.f36520t.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C3594R.id.bikenavi_btn_location) {
            if (!this.f36510j) {
                C7831a.m42177a().m42179a("status", "overview");
            }
            C7831a.m42177a().m42180a("BikeNaviPG.turnDire");
            int i10 = this.f36509i;
            if (i10 == 1) {
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
            } else if (i10 == 2) {
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_NORTH_2D);
            } else {
                if (i10 != 3) {
                    return;
                }
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.a$d */
    public class d implements CustomScrollView.InterfaceC7582c {
        public d() {
        }

        @Override // com.baidu.platform.comapi.bikenavi.widget.CustomScrollView.InterfaceC7582c
        /* JADX INFO: renamed from: a */
        public void mo40302a(EnumC7848c enumC7848c, EnumC7848c enumC7848c2) {
            if (enumC7848c == enumC7848c2) {
                return;
            }
            int i10 = e.f36531a[enumC7848c2.ordinal()];
            if (i10 == 1) {
                ViewOnClickListenerC7584a.this.f36525y.setVisibility(8);
                ViewOnClickListenerC7584a.this.f36526z.setVisibility(0);
                ViewOnClickListenerC7584a.this.m40321d(true);
            } else {
                if (i10 != 2) {
                    return;
                }
                ViewOnClickListenerC7584a.this.f36525y.setVisibility(0);
                ViewOnClickListenerC7584a.this.f36526z.setVisibility(8);
                ViewOnClickListenerC7584a.this.m40321d(false);
            }
        }

        @Override // com.baidu.platform.comapi.bikenavi.widget.CustomScrollView.InterfaceC7582c
        /* JADX INFO: renamed from: a */
        public void mo40301a(int i10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m40321d(boolean z10) {
        if (z10) {
            new g(this.f36517q, true).execute(new Integer[0]);
        } else if (this.f36497K != 0) {
            new g(this.f36517q, false).execute(new Integer[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m40311b(View view) {
        if (view != null) {
            this.f36513m = (ImageView) view.findViewById(C3594R.id.bikenavi_btn_back);
            TextView textView = (TextView) view.findViewById(C3594R.id.bikenavi_btn_lookover);
            this.f36521u = textView;
            textView.setText(C7865a.m42379b(this.f36505e, this.f36504R.m42274V()));
            this.f36522v = (TextView) view.findViewById(C3594R.id.bikenavi_overview_remain_info_tv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m40312b(boolean z10) {
        this.f36517q.updateStatus(EnumC7848c.TOP, z10);
        this.f36525y.setVisibility(8);
        this.f36526z.setVisibility(0);
        C7831a.m42177a().m42180a("BikeNaviPG.bigDrawer");
    }

    @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.AbstractC7766b
    /* JADX INFO: renamed from: b */
    public void mo40345b() {
        super.mo40345b();
        Animation animationM42383c = C7865a.m42383c(this.f36505e, C3594R.anim.wsdk_anim_rg_down_out);
        if (this.f36514n.isShown()) {
            this.f36514n.setAnimation(animationM42383c);
        }
        this.f36514n.setVisibility(8);
        RelativeLayout relativeLayout = this.f36516p;
        if (relativeLayout != null) {
            if (relativeLayout.isShown()) {
                this.f36516p.setAnimation(animationM42383c);
            }
            this.f36516p.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40305a(View view) {
        if (view != null) {
            m40324e(view);
            this.f36514n = (RelativeLayout) view.findViewById(C3594R.id.bikenav_bottom_bar_layout);
            BNavigatorWrapper.getWNavigator();
            BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
            if (bikeNaviDisplayOptionM41089d != null && bikeNaviDisplayOptionM41089d.isUseCustomBottomSetting()) {
                if (m40308a(bikeNaviDisplayOptionM41089d)) {
                    return;
                }
                m40311b(view);
                return;
            }
            m40311b(view);
            if (bikeNaviDisplayOptionM41089d != null && !bikeNaviDisplayOptionM41089d.getIsShowBottomGuideLayout()) {
                this.f36514n.setVisibility(8);
                this.f36503Q = false;
            } else {
                this.f36503Q = true;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40338a(double d10, double d11, double d12) {
        this.f36518r.setText(((int) d10) + "");
        this.f36487A.setText(d10 + "");
        this.f36489C.setText(d12 + "");
        this.f36488B.setText(d11 + "");
    }

    /* JADX INFO: renamed from: a */
    public void m40339a(double d10, long j10) {
        StringBuffer stringBuffer = new StringBuffer();
        MapLanguage mapLanguageM42303x = this.f36504R.m42303x();
        C7856g.m42322a((int) d10, mapLanguageM42303x, stringBuffer);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C7865a.m42379b(this.f36505e, this.f36504R.m40289b0()) + ((Object) stringBuffer) + " ");
        sb2.append(C7856g.m42320a((int) j10, mapLanguageM42303x));
        this.f36495I.setText(sb2.toString());
    }

    /* JADX INFO: renamed from: a */
    public void m40340a(float f10, float f11, float f12) {
        this.f36492F.setText(f10 + "");
        this.f36493G.setText(f11 + "");
        this.f36494H.setText(f12 + "");
    }

    /* JADX INFO: renamed from: a */
    public void m40344a(String str, String str2) {
        this.f36490D.setText(str);
        this.f36491E.setText(str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C7865a.m42379b(this.f36505e, this.f36504R.m42263K()) + ": ");
        sb2.append(str + " ");
        sb2.append(str2);
        this.f36522v.setText(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m40307a(boolean z10) {
        this.f36517q.updateStatus(EnumC7848c.BOTTOM, z10);
        this.f36525y.setVisibility(0);
        this.f36526z.setVisibility(8);
        C7831a.m42177a().m42180a("BikeNaviPG.smallDrawer");
    }

    /* JADX INFO: renamed from: a */
    public void m40341a(int i10) {
        if (i10 == C3594R.drawable.wsdk_drawable_rg_ic_walk_bike3d_new) {
            this.f36512l.setImageDrawable(this.f36505e.getResources().getDrawable(this.f36504R.m42276X()));
            this.f36509i = 2;
        } else if (i10 == C3594R.drawable.wsdk_drawable_rg_ic_north_walk_bike2d) {
            this.f36512l.setImageDrawable(this.f36505e.getResources().getDrawable(this.f36504R.m42275W()));
            this.f36509i = 1;
        } else if (i10 == C3594R.drawable.wsdk_drawable_rg_ic_locate_walk_bike_point) {
            this.f36512l.setImageDrawable(this.f36505e.getResources().getDrawable(C3594R.drawable.wsdk_drawable_rg_ic_locate_walk_bike_point));
            this.f36509i = 3;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40343a(C3766b c3766b) {
        this.f36499M = c3766b;
    }

    /* JADX INFO: renamed from: a */
    public void m40342a(C3765a c3765a) {
        this.f36501O = c3765a;
    }

    @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.AbstractC7766b
    /* JADX INFO: renamed from: c */
    public void mo40346c() {
        super.mo40346c();
        if (this.f36503Q) {
            Animation animationM42383c = C7865a.m42383c(this.f36505e, C3594R.anim.wsdk_anim_rg_down_in);
            if (!this.f36514n.isShown()) {
                this.f36514n.setAnimation(animationM42383c);
            }
            this.f36514n.setVisibility(0);
            RelativeLayout relativeLayout = this.f36516p;
            if (relativeLayout != null) {
                if (!relativeLayout.isShown()) {
                    this.f36516p.setAnimation(animationM42383c);
                }
                this.f36516p.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m40347c(boolean z10) {
        this.f36510j = z10;
        TextView textView = this.f36521u;
        if (z10) {
            if (textView != null) {
                textView.setText(C7865a.m42379b(this.f36505e, this.f36504R.m42274V()));
            }
            this.f36522v.setVisibility(0);
        } else {
            if (textView != null) {
                textView.setText(C7865a.m42379b(this.f36505e, this.f36504R.m42290k()));
            }
            this.f36522v.setVisibility(8);
        }
    }
}
