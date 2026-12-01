package com.baidu.platform.comapi.walknavi.widget.p204d;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.p055ar.NavigationConfiguration;
import com.baidu.p055ar.OnReciveCrossStreetFormLuaListener;
import com.baidu.p055ar.OnReciveFootBridgeFormLuaListener;
import com.baidu.p055ar.OnReciveShakeListener;
import com.baidu.p055ar.OnReciveTunnelFormLuaListener;
import com.baidu.p055ar.OnSetupComplete;
import com.baidu.p055ar.marker.IMarkerStateListener;
import com.baidu.p055ar.marker.PositioningModuleAddListener;
import com.baidu.p055ar.marker.model.LocationMarkerData;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p199k.C7759b;
import com.baidu.platform.comapi.walknavi.p199k.C7760c;
import com.baidu.platform.comapi.wnplatform.ArEngineHelper;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b;
import com.baidu.platform.comapi.wnplatform.p223p.C7859j;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7782a extends AbstractC7784c {

    /* JADX INFO: renamed from: a */
    public static boolean f37860a = false;

    /* JADX INFO: renamed from: A */
    private Timer f37861A;

    /* JADX INFO: renamed from: b */
    private boolean f37865b;

    /* JADX INFO: renamed from: c */
    private Context f37866c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f37867d;

    /* JADX INFO: renamed from: e */
    private final C7759b f37868e;

    /* JADX INFO: renamed from: f */
    private ImageView f37869f;

    /* JADX INFO: renamed from: g */
    private View f37870g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f37871h;

    /* JADX INFO: renamed from: i */
    private CheckBox f37872i;

    /* JADX INFO: renamed from: k */
    private RelativeLayout f37874k;

    /* JADX INFO: renamed from: l */
    private RelativeLayout f37875l;

    /* JADX INFO: renamed from: m */
    private TextView f37876m;

    /* JADX INFO: renamed from: n */
    private TextView f37877n;

    /* JADX INFO: renamed from: o */
    private TextView f37878o;

    /* JADX INFO: renamed from: p */
    private TextView f37879p;

    /* JADX INFO: renamed from: q */
    private TextView f37880q;

    /* JADX INFO: renamed from: r */
    private TextView f37881r;

    /* JADX INFO: renamed from: s */
    private ImageView f37882s;

    /* JADX INFO: renamed from: t */
    private TextView f37883t;

    /* JADX INFO: renamed from: u */
    private RelativeLayout f37884u;

    /* JADX INFO: renamed from: w */
    private RelativeLayout f37886w;

    /* JADX INFO: renamed from: y */
    private final C7760c f37888y;

    /* JADX INFO: renamed from: v */
    private boolean f37885v = false;

    /* JADX INFO: renamed from: x */
    private volatile boolean f37887x = false;

    /* JADX INFO: renamed from: z */
    private Handler f37889z = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: B */
    private IMarkerStateListener f37862B = new e();

    /* JADX INFO: renamed from: C */
    private boolean f37863C = false;

    /* JADX INFO: renamed from: D */
    private PositioningModuleAddListener f37864D = new f();

    /* JADX INFO: renamed from: j */
    private boolean f37873j = C7699b.m41013m().m41121w().m42361a("six_dof_ar_auto", false);

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC7847b f37890a;

        public a(AbstractC7847b abstractC7847b) {
            this.f37890a = abstractC7847b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7783b c7783bM41602x = ((C7759b) this.f37890a).m41602x();
            if (c7783bM41602x != null) {
                C7782a.this.f37874k.setVisibility(8);
                c7783bM41602x.m41866a();
                AbstractC7847b abstractC7847b = this.f37890a;
                if (abstractC7847b instanceof C7759b) {
                    ((C7759b) abstractC7847b).m41599f(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$b */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7782a.this.m41820b(1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7699b.m41013m().m41121w().m42363b("six_dof_ar_new_guide", false);
            if (C7782a.this.f37884u != null) {
                C7782a.this.f37884u.setVisibility(8);
            }
            if (C7782a.this.f37885v) {
                return;
            }
            C7782a.this.mo41835a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$e */
    public class e implements IMarkerStateListener {

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$e$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7699b.m41013m().m41081b("***onResuourceCreated");
                ArEngineHelper.m41871a().m41877a(true);
                C7782a.this.m41832k();
                if (C7782a.this.f37885v) {
                    C7782a.this.mo41835a(false);
                }
            }
        }

        public e() {
        }

        @Override // com.baidu.p055ar.marker.IMarkerStateListener
        public void compassResult(double d10) {
        }

        @Override // com.baidu.p055ar.marker.IMarkerStateListener
        public void onCoordinateResult(int i10, double[] dArr) {
        }

        @Override // com.baidu.p055ar.marker.IMarkerStateListener
        public void onError(int i10, String str) {
        }

        @Override // com.baidu.p055ar.marker.IMarkerStateListener
        public void onLocationResult(boolean z10, List<LocationMarkerData> list) {
        }

        @Override // com.baidu.p055ar.marker.IMarkerStateListener
        public void onResuourceCreated() {
            C7782a.this.m41817a(new a());
        }

        @Override // com.baidu.p055ar.marker.IMarkerStateListener
        public void onSessionCreated(boolean z10, String str) {
            C7699b.m41013m().m41081b("onCreateSessionEnd：" + z10 + str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$f */
    public class f implements PositioningModuleAddListener {
        public f() {
        }

        @Override // com.baidu.p055ar.marker.PositioningModuleAddListener
        public void addPositioningResult(boolean z10) {
            if (z10) {
                C7699b.m41013m().m41081b("run IMU callback!!!" + z10);
                C7782a.this.f37885v = true;
                ArEngineHelper.m41871a().m41879b(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$g */
    public class g implements OnReciveShakeListener {
        public g() {
        }

        @Override // com.baidu.p055ar.OnReciveShakeListener
        public void onShake(HashMap<String, Object> map) {
            C7859j.m42347b().m42348c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$h */
    public class h implements OnSetupComplete {
        public h() {
        }

        @Override // com.baidu.p055ar.OnSetupComplete
        public void onSetup() {
            C7782a.f37860a = true;
            C7699b.m41013m().m41081b("call loadcase!!!");
            if (ArEngineHelper.m41871a().m41878b() != null) {
                EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
                ArEngineHelper.m41871a().m41878b().runWithInitConfiguration(NavigationConfiguration.NPC_IMU, C7782a.this.f37864D, (engineOptionsM41106i == null || MapLanguage.ENGLISH != engineOptionsM41106i.getLanguageType()) ? "10327252" : "10333459");
                C7699b.m41013m().m41081b("run imu!!!");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$i */
    public class i implements OnReciveFootBridgeFormLuaListener {

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$i$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C7782a.this.f37868e != null) {
                    C7782a.this.f37868e.m41597c(4, true);
                }
            }
        }

        public i() {
        }

        @Override // com.baidu.p055ar.OnReciveFootBridgeFormLuaListener
        public void onReciveFootBridge(HashMap<String, Object> map) {
            MapTaskManager.postToMainThread(new a(), 0L);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$j */
    public class j implements OnReciveTunnelFormLuaListener {

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$j$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C7782a.this.f37868e != null) {
                    C7782a.this.f37868e.m41597c(5, true);
                }
            }
        }

        public j() {
        }

        @Override // com.baidu.p055ar.OnReciveTunnelFormLuaListener
        public void onReciveTunnel(HashMap<String, Object> map) {
            MapTaskManager.postToMainThread(new a(), 0L);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$k */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7782a.this.m41842e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$l */
    public class l implements OnReciveCrossStreetFormLuaListener {

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$l$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C7782a.this.f37868e != null) {
                    C7782a.this.f37868e.m41597c(3, false);
                    C7782a.this.f37868e.m41596b(true);
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$l$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C7782a.this.f37868e != null) {
                    C7782a.this.f37868e.m41585E();
                    C7782a.this.f37868e.m41596b(false);
                }
            }
        }

        public l() {
        }

        @Override // com.baidu.p055ar.OnReciveCrossStreetFormLuaListener
        public void onReciveCrossStreetHide(HashMap<String, Object> map) {
            C7699b.m41013m().m41081b("cross streect hide");
            MapTaskManager.postToMainThread(new b(), 0L);
        }

        @Override // com.baidu.p055ar.OnReciveCrossStreetFormLuaListener
        public void onReciveCrossStreetShow(HashMap<String, Object> map) {
            C7699b.m41013m().m41081b("cross streect show");
            MapTaskManager.postToMainThread(new a(), 0L);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$m */
    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7782a.this.f37886w != null) {
                C7782a.this.f37886w.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$n */
    public class n implements CompoundButton.OnCheckedChangeListener {
        public n() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            if (z10) {
                C7699b.m41013m().m41121w().m42363b("six_dof_ar_auto", true);
                C7782a.this.f37873j = true;
            } else {
                C7699b.m41013m().m41121w().m42363b("six_dof_ar_auto", false);
                C7782a.this.f37873j = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$o */
    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$p */
    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7782a.this.f37871h.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$q */
    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7782a.this.f37871h.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$r */
    public class r implements View.OnClickListener {
        public r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7782a.this.f37886w != null) {
                C7782a.this.f37886w.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$s */
    public class s implements View.OnTouchListener {
        public s() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.d.a$t */
    public class t implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC7847b f37915a;

        public t(AbstractC7847b abstractC7847b) {
            this.f37915a = abstractC7847b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f37915a != null) {
                C7782a.this.f37874k.setVisibility(8);
                this.f37915a.mo40284q();
            }
        }
    }

    public C7782a(Context context, ViewGroup viewGroup, AbstractC7847b abstractC7847b, C7760c c7760c) {
        this.f37865b = false;
        this.f37866c = context;
        this.f37867d = viewGroup;
        this.f37868e = (C7759b) abstractC7847b;
        this.f37888y = c7760c;
        this.f37869f = (ImageView) viewGroup.findViewById(C3594R.id.ar_setting_btn);
        this.f37871h = (RelativeLayout) viewGroup.findViewById(C3594R.id.setting_mask);
        this.f37870g = viewGroup.findViewById(C3594R.id.fake_touch_view);
        this.f37869f.setImageDrawable(C7865a.m42371a(context, c7760c.m41621O0()));
        ((TextView) viewGroup.findViewById(C3594R.id.title)).setText(C7865a.m42379b(context, c7760c.m41611E0()));
        ((TextView) viewGroup.findViewById(C3594R.id.switch_tx1)).setText(C7865a.m42379b(context, c7760c.m41620N0()));
        TextView textView = (TextView) viewGroup.findViewById(C3594R.id.switch_tx1);
        MapLanguage mapLanguageM42303x = c7760c.m42303x();
        MapLanguage mapLanguage = MapLanguage.CHINESE;
        textView.setTextSize(mapLanguageM42303x == mapLanguage ? 18.0f : 14.0f);
        ((TextView) viewGroup.findViewById(C3594R.id.switch_tx2)).setText(C7865a.m42379b(context, c7760c.m41608B0()));
        ((TextView) viewGroup.findViewById(C3594R.id.switch_tx2)).setTextSize(c7760c.m42303x() == mapLanguage ? 15.0f : 12.0f);
        ((TextView) viewGroup.findViewById(C3594R.id.user_guide)).setText(C7865a.m42379b(context, c7760c.m41619M0()));
        ((TextView) viewGroup.findViewById(C3594R.id.tvArLoading)).setText(C7865a.m42379b(context, c7760c.m41612F0()));
        ((TextView) viewGroup.findViewById(C3594R.id.tvArNavigationNewUpgradeTitle)).setText(C7865a.m42379b(context, c7760c.m41610D0()));
        viewGroup.findViewById(C3594R.id.guide_back).setOnClickListener(new k());
        viewGroup.findViewById(C3594R.id.user_guide).setOnClickListener(new m());
        m41825f();
        CheckBox checkBox = (CheckBox) viewGroup.findViewById(C3594R.id.ar_switch_check);
        this.f37872i = checkBox;
        if (this.f37873j) {
            checkBox.setChecked(true);
        } else {
            checkBox.setChecked(false);
        }
        this.f37872i.setOnCheckedChangeListener(new n());
        viewGroup.findViewById(C3594R.id.setting_panel).setOnClickListener(new o());
        viewGroup.findViewById(C3594R.id.setting_mask_quit).setOnClickListener(new p());
        this.f37869f.setOnClickListener(new q());
        TextView textView2 = (TextView) viewGroup.findViewById(C3594R.id.goto_guide);
        textView2.getPaint().setFlags(8);
        textView2.getPaint().setAntiAlias(true);
        textView2.setOnClickListener(new r());
        RelativeLayout relativeLayout = (RelativeLayout) viewGroup.findViewById(C3594R.id.error_mask);
        this.f37874k = relativeLayout;
        relativeLayout.setOnTouchListener(new s());
        this.f37875l = (RelativeLayout) viewGroup.findViewById(C3594R.id.loading_mask);
        TextView textView3 = (TextView) viewGroup.findViewById(C3594R.id.exit_nav);
        this.f37876m = textView3;
        textView3.setOnClickListener(new t(abstractC7847b));
        TextView textView4 = (TextView) viewGroup.findViewById(C3594R.id.go_normal_nav);
        this.f37877n = textView4;
        textView4.setOnClickListener(new a(abstractC7847b));
        this.f37878o = (TextView) viewGroup.findViewById(C3594R.id.test);
        this.f37879p = (TextView) viewGroup.findViewById(C3594R.id.test2);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewGroup.findViewById(C3594R.id.ar_guide_mask);
        this.f37884u = relativeLayout2;
        relativeLayout2.setOnTouchListener(new b());
        this.f37880q = (TextView) viewGroup.findViewById(C3594R.id.guide_text1);
        this.f37881r = (TextView) viewGroup.findViewById(C3594R.id.guide_text2);
        this.f37882s = (ImageView) viewGroup.findViewById(C3594R.id.guide_image);
        this.f37883t = (TextView) viewGroup.findViewById(C3594R.id.bottom_btn);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewGroup.findViewById(C3594R.id.six_dof_guide);
        this.f37886w = relativeLayout3;
        m41814a(relativeLayout3);
        String str = Build.BRAND;
        if ("huawei".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) {
            this.f37865b = true;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41814a(View view) {
        ((TextView) view.findViewById(C3594R.id.tvArIntroductionToUsingArPedestrianNavigation)).setText(this.f37888y.m41607A0());
        ((TextView) view.findViewById(C3594R.id.tvWhatIsArPedestrianNavigation)).setText(this.f37888y.m41625S0());
        ((TextView) view.findViewById(C3594R.id.tvArPedestrianNavigation)).setText(this.f37888y.m41617K0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr)).setText(this.f37888y.m41624R0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr1)).setText(this.f37888y.m41650r0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr1Content)).setText(this.f37888y.m41645m0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr2)).setText(this.f37888y.m41651s0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr2Content)).setText(this.f37888y.m41646n0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr3)).setText(this.f37888y.m41652t0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr3Content1)).setText(this.f37888y.m41647o0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr3Content2)).setText(this.f37888y.m41648p0());
        ((TextView) view.findViewById(C3594R.id.tvFunctionsOfAr3Content3)).setText(this.f37888y.m41649q0());
        ((TextView) view.findViewById(C3594R.id.tvCommonProblem)).setText(this.f37888y.m41636d0());
        ((TextView) view.findViewById(C3594R.id.tvCommonProblem1)).setText(this.f37888y.m41637e0());
        ((TextView) view.findViewById(C3594R.id.tvCommonProblem1Content)).setText(this.f37888y.m41638f0());
        ((TextView) view.findViewById(C3594R.id.tvCommonProblem2)).setText(this.f37888y.m41639g0());
        ((TextView) view.findViewById(C3594R.id.tvCommonProblem2Content)).setText(this.f37888y.m41640h0());
        ((TextView) view.findViewById(C3594R.id.tvCommonProblem3)).setText(this.f37888y.m41641i0());
        ((TextView) view.findViewById(C3594R.id.tvCommonProblem3Content)).setText(this.f37888y.m41642j0());
        ((TextView) view.findViewById(C3594R.id.tvAndroidSo)).setText(this.f37888y.m42283d());
        ((TextView) view.findViewById(C3594R.id.tvSystemVersion)).setText(this.f37888y.m42268P());
        ((TextView) view.findViewById(C3594R.id.tvSystemVersionAndroid)).setText(this.f37888y.m42269Q());
        ((TextView) view.findViewById(C3594R.id.tvSystemVersionIos)).setText(this.f37888y.m42270R());
        ((TextView) view.findViewById(C3594R.id.tvEquipmentRequirements)).setText(this.f37888y.m42297r());
        ((TextView) view.findViewById(C3594R.id.tvEquipmentRequirementsAndroid)).setText(this.f37888y.m42298s());
        ((TextView) view.findViewById(C3594R.id.tvEquipmentRequirementsIos)).setText(this.f37888y.m42299t());
        ((TextView) view.findViewById(C3594R.id.tvApplicationVersion)).setText(this.f37888y.m42284e());
        ((TextView) view.findViewById(C3594R.id.tvApplicationVersionAndroid)).setText(this.f37888y.m42285f());
        ((TextView) view.findViewById(C3594R.id.tvApplicationVersionIos)).setText(this.f37888y.m42286g());
        ((ImageView) view.findViewById(C3594R.id.ivGuide1)).setBackgroundResource(this.f37888y.m41653u0());
        ((ImageView) view.findViewById(C3594R.id.ivGuide2)).setBackgroundResource(this.f37888y.m41654v0());
        ((ImageView) view.findViewById(C3594R.id.ivGuide3)).setBackgroundResource(this.f37888y.m41655w0());
        ((ImageView) view.findViewById(C3594R.id.ivGuide4)).setBackgroundResource(this.f37888y.m41656x0());
        ((ImageView) view.findViewById(C3594R.id.ivGuide5)).setBackgroundResource(this.f37888y.m41657y0());
        ((ImageView) view.findViewById(C3594R.id.ivGuide6)).setBackgroundResource(this.f37888y.m41658z0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m41820b(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                TextView textView = this.f37880q;
                if (textView != null) {
                    textView.setText(C7865a.m42379b(this.f37866c, this.f37888y.m41618L0()));
                }
                TextView textView2 = this.f37881r;
                if (textView2 != null) {
                    textView2.setText(C7865a.m42379b(this.f37866c, this.f37888y.m41623Q0()));
                }
                TextView textView3 = this.f37883t;
                if (textView3 != null) {
                    textView3.setText(C7865a.m42379b(this.f37866c, this.f37888y.m42300u()));
                    this.f37883t.setOnClickListener(new d());
                }
                ImageView imageView = this.f37882s;
                if (imageView != null) {
                    imageView.setImageResource(C3594R.drawable.wsdk_horizontal);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView4 = this.f37880q;
        if (textView4 != null) {
            textView4.setText(C7865a.m42379b(this.f37866c, this.f37888y.m41609C0()));
        }
        TextView textView5 = this.f37881r;
        if (textView5 != null) {
            textView5.setText(C7865a.m42379b(this.f37866c, this.f37888y.m41644l0()));
        }
        TextView textView6 = this.f37883t;
        if (textView6 != null) {
            textView6.setText(C7865a.m42379b(this.f37866c, this.f37888y.m42258F()));
            this.f37883t.setOnClickListener(new c());
        }
        ImageView imageView2 = this.f37882s;
        if (imageView2 != null) {
            imageView2.setImageResource(C3594R.drawable.wsdk_vertical);
        }
        RelativeLayout relativeLayout = this.f37884u;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m41825f() {
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        if (walkNaviDisplayOptionM41022I != null) {
            m41839c(walkNaviDisplayOptionM41022I.isAutoChaneNaviMode());
        }
    }

    /* JADX INFO: renamed from: g */
    private void m41827g() {
        C7699b.m41013m().m41081b("initNavController");
        ArEngineHelper.m41871a().m41875a(this.f37862B);
        m41830h();
    }

    /* JADX INFO: renamed from: h */
    private void m41830h() {
        this.f37885v = false;
        f37860a = false;
        if (ArEngineHelper.m41871a().m41878b() == null) {
            return;
        }
        ArEngineHelper.m41871a().m41878b().setOnReciveShakeListener(new g());
        ArEngineHelper.m41871a().m41878b().setOnSetupComplete(new h());
        ArEngineHelper.m41871a().m41878b().setOnReciveFootBridgeFormLuaListener(new i());
        ArEngineHelper.m41871a().m41878b().setOnReciveTunnelFormLuaListener(new j());
        ArEngineHelper.m41871a().m41878b().setOnReciveCrossStreetFormLuaListener(new l());
    }

    /* JADX INFO: renamed from: j */
    private void m41831j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m41832k() {
        Point pointM41936c = C7699b.m41013m().m41116r().m41936c();
        if (pointM41936c == null || pointM41936c.getIntX() == 0 || pointM41936c.getIntY() == 0) {
            return;
        }
        float[] fArr = {(float) pointM41936c.getDoubleX(), (float) pointM41936c.getDoubleY()};
        C7699b.m41013m().m41081b("updateLocation DEFAULT !!!" + ((int) pointM41936c.getDoubleX()) + "|" + ((int) pointM41936c.getDoubleY()));
        ArEngineHelper.m41871a().m41878b().updateLocation(fArr, 1, true);
    }

    /* JADX INFO: renamed from: l */
    private void m41833l() {
        Timer timer;
        if (this.f37865b && (timer = this.f37861A) != null) {
            timer.cancel();
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.widget.p204d.AbstractC7784c
    /* JADX INFO: renamed from: c */
    public boolean mo41840c() {
        RelativeLayout relativeLayout = this.f37886w;
        return relativeLayout == null || relativeLayout.getVisibility() == 8 || this.f37886w.getVisibility() != 0;
    }

    @Override // com.baidu.platform.comapi.walknavi.widget.p204d.AbstractC7784c
    /* JADX INFO: renamed from: d */
    public void mo41841d() {
        if (WorkModeConfig.m41893b().m41900d()) {
            ImageView imageView = this.f37869f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            m41831j();
            return;
        }
        if (WorkModeConfig.m41893b().m41904h()) {
            this.f37887x = false;
            mo41835a(false);
            ImageView imageView2 = this.f37869f;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            RelativeLayout relativeLayout = this.f37871h;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            C7759b c7759b = this.f37868e;
            if (c7759b != null) {
                c7759b.m41585E();
                this.f37868e.m41596b(false);
            }
            m41843i();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m41842e() {
        RelativeLayout relativeLayout = this.f37886w;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m41843i() {
        this.f37887x = false;
        m41833l();
    }

    /* JADX INFO: renamed from: c */
    public void m41839c(boolean z10) {
        this.f37873j = z10;
    }

    @Override // com.baidu.platform.comapi.walknavi.widget.p204d.AbstractC7784c
    /* JADX INFO: renamed from: b */
    public boolean mo41838b() {
        return this.f37885v;
    }

    @Override // com.baidu.platform.comapi.walknavi.widget.p204d.AbstractC7784c
    /* JADX INFO: renamed from: b */
    public void mo41837b(boolean z10) {
        if (z10) {
            if (C7699b.m41013m().m41121w().m42361a("six_dof_ar_new_guide", true)) {
                m41820b(0);
                m41827g();
                return;
            } else {
                m41827g();
                mo41835a(true);
                return;
            }
        }
        if (C7699b.m41013m().m41121w().m42361a("six_dof_ar_new_guide", true)) {
            m41820b(0);
        }
        if (!this.f37885v) {
            m41827g();
        }
        mo41835a(true);
        this.f37863C = ArEngineHelper.m41871a().m41885h();
        C7699b.m41013m().m41081b("ArEngine resume:" + this.f37863C);
    }

    @Override // com.baidu.platform.comapi.walknavi.widget.p204d.AbstractC7784c
    /* JADX INFO: renamed from: a */
    public boolean mo41836a() {
        return this.f37873j;
    }

    @Override // com.baidu.platform.comapi.walknavi.widget.p204d.AbstractC7784c
    /* JADX INFO: renamed from: a */
    public void mo41835a(boolean z10) {
        RelativeLayout relativeLayout = this.f37875l;
        if (relativeLayout == null) {
            return;
        }
        if (z10) {
            relativeLayout.setVisibility(0);
        } else {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.widget.p204d.AbstractC7784c
    /* JADX INFO: renamed from: a */
    public void mo41834a(int i10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m41817a(Runnable runnable) {
        runnable.run();
    }
}
