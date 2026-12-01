package com.baidu.platform.comapi.walknavi;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.baidu.bikenavi.C3594R;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.location.LocationConst;
import com.baidu.mapapi.bikenavi.adapter.IBNaviStatusListener;
import com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener;
import com.baidu.mapapi.bikenavi.model.BikeNaviDisplayOption;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.inner.MapBound;
import com.baidu.mapapi.walknavi.adapter.IWMoreNPCModelOnClickListener;
import com.baidu.mapapi.walknavi.adapter.IWNPCEngineInitListener;
import com.baidu.mapapi.walknavi.adapter.IWNPCLoadAndInitListener;
import com.baidu.mapapi.walknavi.adapter.IWNaviStatusListener;
import com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener;
import com.baidu.mapapi.walknavi.model.BaseNpcModel;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.bikenavi.p172ui.BikeUiController;
import com.baidu.platform.comapi.bikenavi.p172ui.LightBikeUIController;
import com.baidu.platform.comapi.bikenavi.tts.BikeTTSPlayer;
import com.baidu.platform.comapi.walknavi.fsm.WGuideFSM;
import com.baidu.platform.comapi.walknavi.p182c.AbstractC7700a;
import com.baidu.platform.comapi.walknavi.p183d.C7703a;
import com.baidu.platform.comapi.walknavi.p184e.C7705b;
import com.baidu.platform.comapi.walknavi.p184e.InterfaceC7704a;
import com.baidu.platform.comapi.walknavi.p186g.C7709a;
import com.baidu.platform.comapi.walknavi.p186g.C7713e;
import com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c;
import com.baidu.platform.comapi.walknavi.p198j.C7757a;
import com.baidu.platform.comapi.walknavi.p199k.C7758a;
import com.baidu.platform.comapi.walknavi.p199k.C7759b;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7763b;
import com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c;
import com.baidu.platform.comapi.walknavi.p199k.p202f.InterfaceC7765a;
import com.baidu.platform.comapi.walknavi.widget.DialogC7780b;
import com.baidu.platform.comapi.walknavi.widget.p204d.C7783b;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.C7834c;
import com.baidu.platform.comapi.wnplatform.model.C7837e;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p205a.C7789a;
import com.baidu.platform.comapi.wnplatform.p207b.C7794a;
import com.baidu.platform.comapi.wnplatform.p208c.C7798d;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p213g.C7808b;
import com.baidu.platform.comapi.wnplatform.p215i.C7816f;
import com.baidu.platform.comapi.wnplatform.p216j.C7824h;
import com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7818b;
import com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7821e;
import com.baidu.platform.comapi.wnplatform.p218k.C7829c;
import com.baidu.platform.comapi.wnplatform.p221n.C7845a;
import com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b;
import com.baidu.platform.comapi.wnplatform.p223p.C7853d;
import com.baidu.platform.comapi.wnplatform.p223p.C7854e;
import com.baidu.platform.comapi.wnplatform.p223p.C7856g;
import com.baidu.platform.comapi.wnplatform.p223p.C7860k;
import com.baidu.platform.comapi.wnplatform.p223p.C7863n;
import com.baidu.platform.comapi.wnplatform.p223p.C7864o;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7866a;
import com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer;
import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b;
import com.baidu.platform.comapi.wnplatform.walkmap.C7878c;
import com.baidu.platform.comjni.jninative.tts.WNaviTTSPlayer;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7699b implements InterfaceC7765a {

    /* JADX INFO: renamed from: a */
    public static int f37275a = 0;

    /* JADX INFO: renamed from: b */
    public static int f37276b = 1;

    /* JADX INFO: renamed from: A */
    private Context f37277A;

    /* JADX INFO: renamed from: B */
    private Context f37278B;

    /* JADX INFO: renamed from: C */
    private Handler f37279C;

    /* JADX INFO: renamed from: D */
    private int f37280D;

    /* JADX INFO: renamed from: E */
    private int f37281E;

    /* JADX INFO: renamed from: F */
    private LatLng f37282F;

    /* JADX INFO: renamed from: G */
    private LatLng f37283G;

    /* JADX INFO: renamed from: H */
    private C7837e f37284H;

    /* JADX INFO: renamed from: I */
    private int f37285I;

    /* JADX INFO: renamed from: J */
    private int f37286J;

    /* JADX INFO: renamed from: K */
    private boolean f37287K;

    /* JADX INFO: renamed from: L */
    private WalkNaviDisplayOption f37288L;

    /* JADX INFO: renamed from: M */
    private BikeNaviDisplayOption f37289M;

    /* JADX INFO: renamed from: N */
    private ArrayList<C7709a> f37290N;

    /* JADX INFO: renamed from: O */
    private ArrayList<BaseNpcModel> f37291O;

    /* JADX INFO: renamed from: P */
    private Bitmap f37292P;

    /* JADX INFO: renamed from: Q */
    private Bitmap f37293Q;

    /* JADX INFO: renamed from: R */
    private boolean f37294R;

    /* JADX INFO: renamed from: S */
    private int f37295S;

    /* JADX INFO: renamed from: T */
    private float f37296T;

    /* JADX INFO: renamed from: U */
    private DialogC7780b f37297U;

    /* JADX INFO: renamed from: V */
    private boolean f37298V;

    /* JADX INFO: renamed from: W */
    private int f37299W;

    /* JADX INFO: renamed from: X */
    private Context f37300X;

    /* JADX INFO: renamed from: Y */
    private FrameLayout f37301Y;

    /* JADX INFO: renamed from: Z */
    private final BroadcastReceiver f37302Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f37303a0;

    /* JADX INFO: renamed from: c */
    private C7705b f37304c;

    /* JADX INFO: renamed from: d */
    private C7824h f37305d;

    /* JADX INFO: renamed from: e */
    private C7794a f37306e;

    /* JADX INFO: renamed from: f */
    private C7816f f37307f;

    /* JADX INFO: renamed from: g */
    private WGuideFSM f37308g;

    /* JADX INFO: renamed from: h */
    private C7878c f37309h;

    /* JADX INFO: renamed from: i */
    private AbstractC7700a f37310i;

    /* JADX INFO: renamed from: j */
    private C7863n f37311j;

    /* JADX INFO: renamed from: k */
    private BaseTTSPlayer f37312k;

    /* JADX INFO: renamed from: l */
    private C7829c f37313l;

    /* JADX INFO: renamed from: m */
    private C7798d f37314m;

    /* JADX INFO: renamed from: n */
    private C7834c f37315n;

    /* JADX INFO: renamed from: o */
    private AbstractC7847b f37316o;

    /* JADX INFO: renamed from: p */
    private AbstractC7847b f37317p;

    /* JADX INFO: renamed from: q */
    private boolean f37318q;

    /* JADX INFO: renamed from: r */
    private C7845a f37319r;

    /* JADX INFO: renamed from: s */
    private C7789a f37320s;

    /* JADX INFO: renamed from: t */
    private WalkPlan f37321t;

    /* JADX INFO: renamed from: u */
    private C7808b f37322u;

    /* JADX INFO: renamed from: v */
    private IWNaviStatusListener f37323v;

    /* JADX INFO: renamed from: w */
    private IBNaviStatusListener f37324w;

    /* JADX INFO: renamed from: x */
    private int f37325x;

    /* JADX INFO: renamed from: y */
    private int f37326y;

    /* JADX INFO: renamed from: z */
    private Bundle f37327z;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zM41903g = WorkModeConfig.m41893b().m41903g();
            C7699b c7699b = C7699b.this;
            if (zM41903g) {
                c7699b.m41110k().run("[查看全览]按钮点击");
            } else {
                c7699b.m41110k().runEntryState();
            }
            if (!WorkModeConfig.m41893b().m41902f() || C7699b.this.f37284H == null) {
                return;
            }
            C7699b.m41013m().m41117s().m42441e().getMap().switchBaseIndoorMapFloor(C7699b.this.f37284H.m42205b(), C7699b.this.f37284H.m42202a());
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f37331a;

        public c(String str) {
            this.f37331a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7699b.this.m41110k().setInitialState(this.f37331a);
            C7699b.this.m41110k().runCurrentState();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$d */
    public class d implements DialogC7780b.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WifiManager f37333a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C7759b.z f37334b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f37335c;

        public d(WifiManager wifiManager, C7759b.z zVar, int i10) {
            this.f37333a = wifiManager;
            this.f37334b = zVar;
            this.f37335c = i10;
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
        /* JADX INFO: renamed from: a */
        public void mo40288a() {
            this.f37333a.setWifiEnabled(true);
            C7759b.z zVar = this.f37334b;
            if (zVar != null) {
                zVar.mo41130b(this.f37335c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$e */
    public class e implements DialogC7780b.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7759b.z f37337a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f37338b;

        public e(C7759b.z zVar, int i10) {
            this.f37337a = zVar;
            this.f37338b = i10;
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
        /* JADX INFO: renamed from: a */
        public void mo40288a() {
            C7759b.z zVar = this.f37337a;
            if (zVar != null) {
                zVar.mo41129a(this.f37338b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$g */
    public class g implements WalkNaviModeSwitchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f37341a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f37342b;

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$g$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7699b.m41013m().m41086c(1);
            }
        }

        public g(int i10, boolean z10) {
            this.f37341a = i10;
            this.f37342b = z10;
        }

        @Override // com.baidu.platform.comapi.walknavi.WalkNaviModeSwitchListener
        public void onFailed() {
        }

        @Override // com.baidu.platform.comapi.walknavi.WalkNaviModeSwitchListener
        public void onSuccess() {
            C7699b.this.f37299W = this.f37341a;
            if (C7699b.this.f37316o != null && (C7699b.this.f37316o instanceof C7759b)) {
                ((C7759b) C7699b.this.f37316o).m41595b(this.f37341a, this.f37342b);
            }
            if (WorkModeConfig.m41893b().m41904h()) {
                C7699b.m41013m().m41086c(0);
            } else if (WorkModeConfig.m41893b().m41900d()) {
                new Handler(Looper.myLooper()).postDelayed(new a(), 400L);
            } else if (WorkModeConfig.m41893b().m41903g()) {
                C7699b.m41013m().m41086c(3);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$h */
    public class h extends BroadcastReceiver {

        /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$h$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7860k.m42350a(C7699b.this.f37277A, C7703a.f37369a);
            }
        }

        public h() {
        }

        /* JADX INFO: renamed from: a */
        private void m41131a(Context context) {
            int iM42351b = C7860k.m42351b(C7699b.this.f37277A);
            if (iM42351b != 0) {
                C7703a.f37369a = iM42351b;
                C7860k.m42350a(C7699b.this.f37277A, 0);
            }
        }

        /* JADX INFO: renamed from: b */
        private void m41132b(Context context) {
            C7699b.this.f37279C.postDelayed(new a(), 2000L);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            if (TelephonyManager.EXTRA_STATE_RINGING.equals(stringExtra)) {
                m41131a(context);
            } else if (TelephonyManager.EXTRA_STATE_OFFHOOK.equals(stringExtra)) {
                m41131a(context);
            } else if (TelephonyManager.EXTRA_STATE_IDLE.equals(stringExtra)) {
                m41132b(context);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        static final C7699b f37347a = new C7699b(null);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$j */
    public enum j {
        NORMAL(0),
        AR(1),
        LIGHT(3);


        /* JADX INFO: renamed from: e */
        private final int f37352e;

        j(int i10) {
            this.f37352e = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m41133a() {
            return this.f37352e;
        }
    }

    private C7699b() {
        this.f37304c = null;
        this.f37305d = null;
        this.f37306e = null;
        this.f37307f = null;
        this.f37308g = null;
        this.f37309h = null;
        this.f37311j = null;
        this.f37312k = null;
        this.f37313l = null;
        this.f37314m = null;
        this.f37315n = null;
        this.f37316o = null;
        this.f37317p = null;
        this.f37318q = true;
        this.f37319r = null;
        this.f37321t = null;
        this.f37322u = null;
        this.f37323v = null;
        this.f37324w = null;
        this.f37325x = 0;
        this.f37326y = 0;
        this.f37327z = new Bundle();
        this.f37279C = new Handler();
        this.f37285I = -1;
        this.f37286J = -1;
        this.f37287K = false;
        this.f37290N = new ArrayList<>();
        this.f37291O = new ArrayList<>();
        this.f37292P = null;
        this.f37293Q = null;
        this.f37294R = false;
        this.f37295S = 0;
        this.f37296T = LlmConfig.TEMPERATURE_MIN;
        this.f37298V = false;
        this.f37302Z = new h();
        this.f37303a0 = false;
    }

    /* JADX INFO: renamed from: P */
    private void m40999P() {
        if (WorkModeConfig.m41893b().m41906j()) {
            this.f37312k = new C7757a();
        } else if (WorkModeConfig.m41893b().m41901e()) {
            this.f37312k = new BikeTTSPlayer();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m41006b(ArrayList<BaseNpcModel> arrayList) {
        ArrayList<BaseNpcModel> arrayList2 = this.f37291O;
        if (arrayList2 != null) {
            arrayList2.clear();
        } else {
            this.f37291O = new ArrayList<>();
        }
        if (this.f37292P == null) {
            this.f37292P = BitmapFactory.decodeResource(C7865a.m42388e(), C3594R.drawable.wsdk_icon_classic);
        }
        BaseNpcModel baseNpcModel = new BaseNpcModel();
        baseNpcModel.setDownLoadKey("");
        baseNpcModel.setIcon(this.f37292P);
        baseNpcModel.setOriginTitle("经典");
        baseNpcModel.setLoadFromLocal(true);
        this.f37291O.add(baseNpcModel);
        if (this.f37293Q == null) {
            this.f37293Q = BitmapFactory.decodeResource(C7865a.m42388e(), C3594R.drawable.wsdk_icon_tutu);
        }
        BaseNpcModel baseNpcModel2 = new BaseNpcModel();
        baseNpcModel2.setDownLoadKey("10279765");
        baseNpcModel2.setIcon(this.f37293Q);
        baseNpcModel2.setOriginTitle("图图");
        baseNpcModel2.setLoadFromLocal(false);
        this.f37291O.add(baseNpcModel2);
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        this.f37291O.addAll(arrayList);
    }

    /* JADX INFO: renamed from: c0 */
    private void m41008c0() {
        C7703a.f37370b = 19;
    }

    /* JADX INFO: renamed from: d0 */
    private void m41010d0() {
        if (WorkModeConfig.m41893b().m41906j()) {
            if (m41013m().m41121w().m42361a("WALKNAVI_THREED_MAP_ON_OFF", true)) {
                m41013m().m41073a(OverLookingMode.OverLooking_3D);
            } else {
                m41013m().m41073a(OverLookingMode.OverLooking_2D);
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m41011j0() {
        BroadcastReceiver broadcastReceiver;
        try {
            Context context = this.f37277A;
            if (context == null || (broadcastReceiver = this.f37302Z) == null) {
                return;
            }
            context.unregisterReceiver(broadcastReceiver);
        } catch (IllegalArgumentException e10) {
            C7799a.m42017b(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: l */
    private int m41012l() {
        int iMo40278k = m41020G() != null ? m41020G().mo40278k() : 0;
        if (iMo40278k <= 0) {
            return 12;
        }
        return iMo40278k;
    }

    /* JADX INFO: renamed from: m */
    public static C7699b m41013m() {
        return i.f37347a;
    }

    /* JADX INFO: renamed from: A */
    public C7824h m41014A() {
        if (this.f37305d == null) {
            this.f37305d = new C7824h();
        }
        return this.f37305d;
    }

    /* JADX INFO: renamed from: B */
    public C7829c m41015B() {
        if (this.f37313l == null) {
            this.f37313l = new C7829c();
        }
        return this.f37313l;
    }

    /* JADX INFO: renamed from: C */
    public LatLng m41016C() {
        return this.f37282F;
    }

    /* JADX INFO: renamed from: D */
    public Point m41017D() {
        return CoordUtil.ll2point(this.f37282F);
    }

    /* JADX INFO: renamed from: E */
    public BaseTTSPlayer m41018E() {
        return this.f37312k;
    }

    /* JADX INFO: renamed from: F */
    public C7845a m41019F() {
        if (this.f37319r == null) {
            this.f37319r = new C7845a();
        }
        return this.f37319r;
    }

    /* JADX INFO: renamed from: G */
    public AbstractC7847b m41020G() {
        return m41013m().m41109j() == j.LIGHT.m41133a() ? this.f37317p : this.f37316o;
    }

    /* JADX INFO: renamed from: H */
    public boolean m41021H() {
        return m41121w().m42361a("WALKNAVI_FIRST_CLICK_NORMAL_AR_ENTRANCE", true);
    }

    /* JADX INFO: renamed from: I */
    public WalkNaviDisplayOption m41022I() {
        return this.f37288L;
    }

    /* JADX INFO: renamed from: J */
    public int m41023J() {
        return this.f37299W;
    }

    /* JADX INFO: renamed from: K */
    public ArrayList<BaseNpcModel> m41024K() {
        ArrayList<BaseNpcModel> arrayList = this.f37291O;
        if (arrayList == null || arrayList.size() == 0) {
            m41006b((ArrayList<BaseNpcModel>) null);
        }
        return this.f37291O;
    }

    /* JADX INFO: renamed from: L */
    public ArrayList<C7709a> m41025L() {
        ArrayList<C7709a> arrayList = this.f37290N;
        if (arrayList == null || arrayList.size() == 0) {
            m41003a((ArrayList<BaseNpcModel>) null);
        }
        return this.f37290N;
    }

    /* JADX INFO: renamed from: M */
    public WalkPlan m41026M() {
        return this.f37321t;
    }

    /* JADX INFO: renamed from: N */
    public boolean m41027N() {
        SensorManager sensorManager;
        List<Sensor> sensorList;
        Iterator<Sensor> it;
        Context contextM42391a = C7866a.m42391a();
        if (contextM42391a == null || (sensorManager = (SensorManager) contextM42391a.getSystemService(C11807bt.f67045ac)) == null || (sensorList = sensorManager.getSensorList(-1)) == null || (it = sensorList.iterator()) == null) {
            return true;
        }
        while (it.hasNext()) {
            if (it.next().getType() == 11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: O */
    public void m41028O() {
        m41117s().m42444h();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m41029Q() {
        return this.f37287K;
    }

    /* JADX INFO: renamed from: R */
    public boolean m41030R() {
        return this.f37326y != 0;
    }

    /* JADX INFO: renamed from: S */
    public void m41031S() {
        if (m41013m().m41117s().f38333d) {
            m41013m().m41117s().m42450n();
        } else {
            m41110k().run("[查看全览]按钮点击");
        }
    }

    /* JADX INFO: renamed from: T */
    public void m41032T() {
        AbstractC7847b abstractC7847b;
        C7767c c7767cM41583B;
        if (!C7713e.m41203d().m41224f() || (abstractC7847b = this.f37316o) == null || !(abstractC7847b instanceof C7759b) || (c7767cM41583B = ((C7759b) abstractC7847b).m41583B()) == null) {
            return;
        }
        c7767cM41583B.m41736b(false);
    }

    /* JADX INFO: renamed from: U */
    public void m41033U() {
        if (C7713e.m41203d().m41224f()) {
            C7713e.m41203d().m41230l();
        }
    }

    /* JADX INFO: renamed from: V */
    public void m41034V() {
        m41032T();
        C7829c c7829c = this.f37313l;
        if (c7829c != null) {
            c7829c.m42176d();
        }
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b != null) {
            abstractC7847b.mo40258a((InterfaceC7765a) null);
            this.f37316o.mo40283p();
        }
        AbstractC7847b abstractC7847b2 = this.f37317p;
        if (abstractC7847b2 != null) {
            abstractC7847b2.mo40258a((InterfaceC7765a) null);
            this.f37317p.mo40283p();
        }
    }

    /* JADX INFO: renamed from: W */
    public void m41035W() {
        m41116r().m41931b();
    }

    /* JADX INFO: renamed from: X */
    public void m41036X() {
        this.f37298V = false;
        C7713e.m41203d().m41227i();
        C7794a c7794a = this.f37306e;
        if (c7794a != null && c7794a.m41970p()) {
            this.f37306e.m41980z();
        }
        if (this.f37309h != null) {
            m41013m().m41117s().m42440d(0);
        }
        m41013m().m41117s().m42448l();
        m41013m().m41098f(false);
        m41011j0();
        m41037Y();
        this.f37287K = false;
    }

    /* JADX INFO: renamed from: Y */
    public void m41037Y() {
        C7853d.m42311a(this.f37277A);
        this.f37326y = 0;
        this.f37323v = null;
        this.f37324w = null;
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b != null) {
            abstractC7847b.mo40258a((InterfaceC7765a) null);
            this.f37316o.release();
            this.f37316o = null;
        }
        AbstractC7847b abstractC7847b2 = this.f37317p;
        if (abstractC7847b2 != null) {
            abstractC7847b2.mo40258a((InterfaceC7765a) null);
            this.f37317p.release();
            this.f37317p = null;
        }
        C7824h c7824h = this.f37305d;
        if (c7824h != null) {
            c7824h.release();
            this.f37305d = null;
        }
        C7794a c7794a = this.f37306e;
        if (c7794a != null) {
            c7794a.release();
            this.f37306e = null;
        }
        C7816f c7816f = this.f37307f;
        if (c7816f != null) {
            c7816f.release();
            this.f37307f = null;
        }
        WGuideFSM wGuideFSM = this.f37308g;
        if (wGuideFSM != null) {
            wGuideFSM.release();
            this.f37308g = null;
        }
        C7878c c7878c = this.f37309h;
        if (c7878c != null) {
            c7878c.release();
            this.f37309h = null;
        }
        if (this.f37310i != null) {
            throw null;
        }
        C7863n c7863n = this.f37311j;
        if (c7863n != null) {
            c7863n.release();
            this.f37311j = null;
        }
        C7829c c7829c = this.f37313l;
        if (c7829c != null) {
            c7829c.release();
            this.f37313l = null;
        }
        C7798d c7798d = this.f37314m;
        if (c7798d != null) {
            c7798d.release();
            this.f37314m = null;
        }
        C7834c c7834c = this.f37315n;
        if (c7834c != null) {
            c7834c.release();
            this.f37315n = null;
        }
        C7845a c7845a = this.f37319r;
        if (c7845a != null) {
            c7845a.release();
            this.f37319r = null;
        }
        C7808b c7808b = this.f37322u;
        if (c7808b != null) {
            c7808b.release();
            this.f37322u = null;
        }
        if (this.f37320s != null) {
            throw null;
        }
        ArrayList<C7709a> arrayList = this.f37290N;
        if (arrayList != null) {
            arrayList.clear();
            this.f37290N = null;
        }
        ArrayList<BaseNpcModel> arrayList2 = this.f37291O;
        if (arrayList2 != null) {
            arrayList2.clear();
            this.f37291O = null;
        }
        Bitmap bitmap = this.f37292P;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f37292P.recycle();
            this.f37292P = null;
        }
        Bitmap bitmap2 = this.f37293Q;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f37293Q.recycle();
            this.f37293Q = null;
        }
        BaseTTSPlayer baseTTSPlayer = this.f37312k;
        if (baseTTSPlayer != null) {
            baseTTSPlayer.release();
            this.f37312k = null;
        }
        this.f37305d = null;
        this.f37306e = null;
        this.f37307f = null;
        this.f37308g = null;
        this.f37311j = null;
        this.f37313l = null;
        this.f37314m = null;
        this.f37315n = null;
        this.f37316o = null;
        this.f37317p = null;
        this.f37319r = null;
        this.f37327z = null;
        this.f37325x = 0;
        this.f37277A = null;
        this.f37321t = null;
        C7763b.m41668a();
        C7864o.m42364b().m42365a();
        C7865a.m42390g();
    }

    /* JADX INFO: renamed from: Z */
    public void m41038Z() {
        if (this.f37289M != null) {
            this.f37289M = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41072a(Activity activity, Bundle bundle) {
        boolean zM42361a;
        m41116r().m41976v();
        this.f37277A = activity;
        this.f37278B = activity;
        try {
            if (bundle != null) {
                C7763b.f37668a = bundle.getInt("wnavi_mode", 1);
            } else {
                C7763b.f37668a = 1;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (m41013m().m41118t() != 4) {
            if (m41018E() != null) {
                m41018E().ready();
            }
            if (WorkModeConfig.m41893b().m41906j()) {
                zM42361a = m41013m().m41121w().m42361a("WALKNAVI_VOICE_ON_OFF", true);
            } else {
                zM42361a = WorkModeConfig.m41893b().m41901e() ? m41013m().m41121w().m42361a("BIKENAVI_VOICE_ON_OFF", true) : true;
            }
            if (zM42361a) {
                WNaviTTSPlayer.resumeVoiceTTSOutput();
            } else {
                WNaviTTSPlayer.pauseVoiceTTSOutput();
            }
        } else {
            WNaviTTSPlayer.pauseVoiceTTSOutput();
        }
        int iM41109j = m41109j();
        j jVar = j.LIGHT;
        if (iM41109j == jVar.m41133a()) {
            WNaviTTSPlayer.pauseVoiceTTSOutput();
        }
        m41117s().ready();
        if (m41109j() == jVar.m41133a()) {
            if (this.f37317p == null) {
                if (WorkModeConfig.m41893b().m41906j()) {
                    this.f37317p = new C7758a(activity);
                } else if (WorkModeConfig.m41893b().m41901e()) {
                    this.f37317p = new LightBikeUIController(activity);
                }
            }
            AbstractC7847b abstractC7847b = this.f37317p;
            if (abstractC7847b == null || abstractC7847b.mo40270d()) {
                return false;
            }
            this.f37317p.ready();
        } else {
            if (this.f37316o == null) {
                if (WorkModeConfig.m41893b().m41906j()) {
                    this.f37316o = new C7759b(activity);
                } else if (WorkModeConfig.m41893b().m41901e()) {
                    this.f37316o = new BikeUiController(activity);
                }
            }
            AbstractC7847b abstractC7847b2 = this.f37316o;
            if (abstractC7847b2 == null || abstractC7847b2.mo40270d()) {
                return false;
            }
            this.f37316o.ready();
        }
        m41095e0();
        if (m41013m().m41118t() != 4 && !m41114p().m42011e()) {
            m41114p().m42000a(this.f37277A);
        }
        m41123y().ready();
        m41014A().ready();
        m41035W();
        int i10 = C7763b.f37668a;
        if (i10 == 1) {
            m41114p().m42009c(activity);
        } else if (i10 == 3) {
            m41019F().ready();
        }
        m41008c0();
        m41117s().m42449m();
        this.f37326y = 2;
        m41010d0();
        int i11 = 16;
        if (WorkModeConfig.m41893b().m41906j()) {
            if (this.f37281E == j.AR.m41133a()) {
                i11 = 2;
            } else if (this.f37281E != jVar.m41133a()) {
                i11 = 1;
            }
            m41013m().m41045a(m41000a(i11), true);
            int iM42317a = C7856g.m42317a(m41026M());
            if (iM42317a == 2 || iM42317a == 3) {
                m41013m().m41051a(this.f37277A, (C7759b.z) null, iM42317a, C7856g.m42316a());
            }
        } else if (WorkModeConfig.m41893b().m41901e()) {
            if (m41109j() == jVar.m41133a()) {
                m41013m().m41086c(jVar.m41133a());
                WorkModeConfig.m41893b().m41895a(16);
            } else {
                m41013m().m41086c(0);
                WorkModeConfig.m41893b().m41895a(1);
            }
        }
        m41117s().m42441e().getMap().setBaiduHeatMapEnabled(false);
        m41117s().m42441e().getMap().setTrafficEnabled(false);
        m41117s().m42441e().getMap().setMyLocationEnabled(false);
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    public void m41074a0() {
        if (this.f37288L != null) {
            this.f37288L = null;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m41083b0() {
        m41033U();
        if (WorkModeConfig.m41893b().m41901e()) {
            m41117s().m42440d(1);
        } else if (WorkModeConfig.m41893b().m41906j()) {
            if (m41023J() == 1) {
                m41117s().m42440d(1);
            } else if (m41023J() == 2) {
                m41117s().m42440d(0);
            }
        }
        if (this.f37316o != null) {
            m41015B().m42173a(this.f37277A, this.f37316o.mo40279l());
            this.f37316o.mo40258a(this);
            this.f37316o.mo40285r();
        }
        if (this.f37317p != null) {
            m41015B().m42173a(this.f37277A, this.f37317p.mo40279l());
            this.f37317p.mo40258a(this);
            this.f37317p.mo40285r();
        }
        if (m41013m().m41117s().f38333d) {
            m41013m().m41117s().m42450n();
        } else {
            m41110k().runCurrentState();
        }
    }

    /* JADX INFO: renamed from: c */
    public View m41084c(Activity activity) {
        if (WorkModeConfig.m41893b().m41906j()) {
            AbstractC7847b abstractC7847b = this.f37317p;
            if (abstractC7847b != null && (abstractC7847b instanceof LightBikeUIController)) {
                abstractC7847b.mo40258a((InterfaceC7765a) null);
                this.f37317p.release();
                this.f37317p = null;
            }
            if (this.f37317p == null) {
                this.f37317p = new C7758a(activity);
            }
        } else if (WorkModeConfig.m41893b().m41901e()) {
            AbstractC7847b abstractC7847b2 = this.f37317p;
            if (abstractC7847b2 != null && (abstractC7847b2 instanceof C7758a)) {
                abstractC7847b2.mo40258a((InterfaceC7765a) null);
                this.f37317p.release();
                this.f37317p = null;
            }
            if (this.f37317p == null) {
                this.f37317p = new LightBikeUIController(activity);
            }
        }
        return this.f37317p.mo40275h();
    }

    /* JADX INFO: renamed from: d */
    public void m41091d(boolean z10) {
        m41116r().m41943e(z10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m41094e(boolean z10) {
        return m41121w().m42363b("WALKNAVI_FIRST_CLICK_NORMAL_AR_ENTRANCE", z10);
    }

    /* JADX INFO: renamed from: e0 */
    public void m41095e0() {
        int iMo40273f;
        int iMo40274g;
        if (m41020G() != null) {
            iMo40273f = m41020G().mo40273f();
            iMo40274g = m41020G().mo40274g();
        } else {
            iMo40273f = 0;
            iMo40274g = 0;
        }
        m41117s().m42426a(iMo40273f, iMo40274g);
    }

    /* JADX INFO: renamed from: f */
    public void m41098f(boolean z10) {
        if (z10) {
            C7854e.m42313a(true);
            WorkModeConfig.m41893b().m41895a(WorkModeConfig.m41893b().m41894a() | 4);
        } else {
            C7854e.m42313a(false);
            WorkModeConfig.m41893b().m41895a(WorkModeConfig.m41893b().m41894a() & (-5));
        }
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m41099f0() {
        if (this.f37326y < 2) {
            return false;
        }
        this.f37287K = true;
        MapStatus mapStatusM42439d = m41117s().m42439d();
        this.f37326y = 3;
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b != null && (abstractC7847b instanceof C7759b)) {
            abstractC7847b.mo40282o();
        }
        m41117s().m42440d(1);
        m41116r().m41952h(m41012l());
        if (C7763b.f37668a != 4) {
            if (WorkModeConfig.m41893b().m41900d()) {
                m41086c(j.AR.m41133a());
            } else if (WorkModeConfig.m41893b().m41903g()) {
                m41086c(j.LIGHT.m41133a());
            } else {
                m41086c(j.NORMAL.m41133a());
            }
            if (m41017D() != null) {
                m41116r().m41921a(m41017D().f36417x, m41017D().f36418y, 0, (String) null, (String) null);
            }
            m41116r().m41979y();
        }
        m41013m().m41116r().m41938c(true);
        m41117s().m42428a(mapStatusM42439d);
        if (C7763b.f37668a == 4) {
            m41116r().m41975u();
            return true;
        }
        this.f37279C.postDelayed(new b(), 500L);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m41101g(int i10) {
        m41116r().m41937c(i10);
    }

    /* JADX INFO: renamed from: g0 */
    public void m41102g0() {
        m41013m().m41098f(true);
        if (WorkModeConfig.m41893b().m41904h()) {
            m41117s().m42441e().getMap().setMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder(m41117s().m42441e().getMap().getMapStatus()).zoom(22.0f).build()));
            if (RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D.equals(m41013m().m41110k().getCurrentEvent())) {
                m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public C7705b m41103h() {
        if (this.f37304c == null) {
            this.f37304c = new C7705b();
        }
        return this.f37304c;
    }

    /* JADX INFO: renamed from: h0 */
    public void m41105h0() {
        this.f37304c.m41161f();
    }

    /* JADX INFO: renamed from: i */
    public EngineOptions m41106i() {
        C7705b c7705b = this.f37304c;
        if (c7705b == null) {
            return null;
        }
        return c7705b.m41157b();
    }

    /* JADX INFO: renamed from: i0 */
    public void m41108i0() {
        C7705b c7705b = this.f37304c;
        if (c7705b != null) {
            c7705b.release();
        }
    }

    /* JADX INFO: renamed from: j */
    public int m41109j() {
        return this.f37281E;
    }

    /* JADX INFO: renamed from: k */
    public WGuideFSM m41110k() {
        if (this.f37308g == null) {
            this.f37308g = new WGuideFSM();
        }
        return this.f37308g;
    }

    /* JADX INFO: renamed from: k0 */
    public void m41111k0() {
        if (m41030R()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_token", true);
            bundle.putBoolean("is_phoneinfo", true);
            Set<String> setKeySet = bundle.keySet();
            if (setKeySet == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                for (String str : setKeySet) {
                    if (!TextUtils.equals(str, "glr") && !TextUtils.equals(str, "glv")) {
                        jSONObject.put(str, String.valueOf(bundle.get(str)));
                    }
                }
                m41013m().m41116r().m41933b(jSONObject.toString());
            } catch (Exception e10) {
                C7799a.m42017b(e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m41112n() {
        return this.f37303a0;
    }

    /* JADX INFO: renamed from: o */
    public Bundle[] m41113o() {
        return m41116r().m41956i();
    }

    /* JADX INFO: renamed from: p */
    public C7798d m41114p() {
        if (this.f37314m == null) {
            this.f37314m = new C7798d();
        }
        return this.f37314m;
    }

    /* JADX INFO: renamed from: q */
    public boolean m41115q() {
        C7705b c7705b = this.f37304c;
        return c7705b != null && c7705b.m41160e() > 0;
    }

    /* JADX INFO: renamed from: r */
    public C7794a m41116r() {
        if (this.f37306e == null) {
            this.f37306e = new C7794a();
        }
        return this.f37306e;
    }

    /* JADX INFO: renamed from: s */
    public C7878c m41117s() {
        if (this.f37309h == null) {
            this.f37309h = new C7878c();
        }
        return this.f37309h;
    }

    /* JADX INFO: renamed from: t */
    public int m41118t() {
        return this.f37280D;
    }

    /* JADX INFO: renamed from: u */
    public MapBound m41119u() {
        new Bundle();
        Bundle bundleM41961k = m41013m().m41116r().m41961k();
        if (bundleM41961k == null) {
            return null;
        }
        int i10 = bundleM41961k.getInt("left");
        int i11 = bundleM41961k.getInt("bottom");
        int i12 = bundleM41961k.getInt("right");
        int i13 = bundleM41961k.getInt("top");
        MapBound mapBound = new MapBound();
        mapBound.setPtLB(new Point(i10, i11));
        mapBound.setPtRT(new Point(i12, i13));
        return mapBound;
    }

    /* JADX INFO: renamed from: v */
    public int m41120v() {
        return this.f37285I;
    }

    /* JADX INFO: renamed from: w */
    public C7863n m41121w() {
        if (this.f37311j == null) {
            this.f37311j = new C7863n();
        }
        return this.f37311j;
    }

    /* JADX INFO: renamed from: x */
    public Bundle m41122x() {
        return this.f37327z;
    }

    /* JADX INFO: renamed from: y */
    public C7816f m41123y() {
        if (this.f37307f == null) {
            this.f37307f = new C7816f();
        }
        return this.f37307f;
    }

    /* JADX INFO: renamed from: z */
    public int m41124z() {
        return this.f37295S;
    }

    /* JADX INFO: renamed from: d */
    public BikeNaviDisplayOption m41089d() {
        return this.f37289M;
    }

    /* JADX INFO: renamed from: g */
    public LatLng m41100g() {
        return this.f37283G;
    }

    /* JADX INFO: renamed from: d */
    public void m41090d(int i10) {
        this.f37281E = i10;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$f */
    public class f implements C7759b.z {
        public f() {
        }

        @Override // com.baidu.platform.comapi.walknavi.p199k.C7759b.z
        /* JADX INFO: renamed from: a */
        public void mo41129a(int i10) {
            C7699b.m41013m().m41020G().mo40271e();
        }

        @Override // com.baidu.platform.comapi.walknavi.p199k.C7759b.z
        /* JADX INFO: renamed from: b */
        public void mo41130b(int i10) {
        }

        @Override // com.baidu.platform.comapi.walknavi.p199k.C7759b.z
        /* JADX INFO: renamed from: a */
        public void mo41128a() {
        }
    }

    /* JADX INFO: renamed from: e */
    public void m41093e(int i10) {
        m41116r().m41949g(i10);
    }

    /* JADX INFO: renamed from: i */
    public void m41107i(int i10) {
        this.f37295S = i10;
    }

    /* JADX INFO: renamed from: e */
    public Context m41092e() {
        return this.f37277A;
    }

    /* JADX INFO: renamed from: h */
    public void m41104h(int i10) {
        m41116r().m41962k(i10);
    }

    /* JADX INFO: renamed from: f */
    public void m41097f(int i10) {
        this.f37280D = i10;
    }

    /* JADX INFO: renamed from: f */
    public C7834c m41096f() {
        if (this.f37315n == null) {
            this.f37315n = new C7834c();
        }
        return this.f37315n;
    }

    /* JADX INFO: renamed from: c */
    public void m41085c() {
        m41117s().m42435b();
    }

    /* JADX INFO: renamed from: c */
    public void m41087c(ArrayList<BaseNpcModel> arrayList) {
        m41006b(arrayList);
        m41003a(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public void m41086c(int i10) {
        C7794a c7794a = this.f37306e;
        if (c7794a != null) {
            c7794a.m41958j(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m41088c(boolean z10) {
        return m41116r().m41941d(z10);
    }

    public /* synthetic */ C7699b(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.b$a */
    public class a implements InterfaceC7711c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IWNPCEngineInitListener f37328a;

        public a(IWNPCEngineInitListener iWNPCEngineInitListener) {
            this.f37328a = iWNPCEngineInitListener;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41126a(int i10, String str) {
            C7799a.m42017b("downloadnpc:responseCode = " + i10 + ", responseMessage = " + str);
            if (i10 == 0) {
                C7699b.this.f37294R = true;
                this.f37328a.onSuccess();
                return;
            }
            if (i10 == 2 || i10 == 4 || i10 == 3) {
                C7699b.this.f37294R = false;
                this.f37328a.onFail("您的手机暂不支持3D模型导航");
                return;
            }
            if (i10 == 1) {
                C7699b.this.f37294R = false;
                this.f37328a.onFail("当前网络异常，请稍候再试");
            } else if (i10 == 6 || i10 == 5 || i10 == -1) {
                C7699b.this.f37294R = false;
                this.f37328a.onFail("初始化失败，请稍候再试");
            } else {
                C7699b.this.f37294R = false;
                this.f37328a.onFail("未知错误导致初始化失败");
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41127a(boolean z10, float f10) {
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.InterfaceC7711c
        /* JADX INFO: renamed from: a */
        public void mo41125a(int i10) {
        }
    }

    /* JADX INFO: renamed from: b */
    public View m41075b(Activity activity) {
        if (WorkModeConfig.m41893b().m41906j()) {
            AbstractC7847b abstractC7847b = this.f37316o;
            if (abstractC7847b != null && (abstractC7847b instanceof BikeUiController)) {
                abstractC7847b.mo40258a((InterfaceC7765a) null);
                this.f37316o.release();
                this.f37316o = null;
            }
            if (this.f37316o == null) {
                this.f37316o = new C7759b(activity);
            }
        } else if (WorkModeConfig.m41893b().m41901e()) {
            AbstractC7847b abstractC7847b2 = this.f37316o;
            if (abstractC7847b2 != null && (abstractC7847b2 instanceof C7759b)) {
                abstractC7847b2.mo40258a((InterfaceC7765a) null);
                this.f37316o.release();
                this.f37316o = null;
            }
            if (this.f37316o == null) {
                this.f37316o = new BikeUiController(activity);
            }
        }
        return this.f37316o.mo40275h();
    }

    /* JADX INFO: renamed from: b */
    public void m41080b(InterfaceC7821e interfaceC7821e) {
        m41014A().m42137b(interfaceC7821e);
    }

    /* JADX INFO: renamed from: b */
    public void m41079b(InterfaceC7818b interfaceC7818b) {
        m41014A().m42136b(interfaceC7818b);
    }

    /* JADX INFO: renamed from: b */
    public void m41081b(String str) {
    }

    @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.InterfaceC7765a
    /* JADX INFO: renamed from: b */
    public void mo41077b() {
        IWNaviStatusListener iWNaviStatusListener = this.f37323v;
        if (iWNaviStatusListener != null) {
            iWNaviStatusListener.onNaviExit();
        }
        IBNaviStatusListener iBNaviStatusListener = this.f37324w;
        if (iBNaviStatusListener != null) {
            iBNaviStatusListener.onNaviExit();
        }
        m41036X();
    }

    /* JADX INFO: renamed from: b */
    public void m41078b(LatLng latLng) {
        this.f37282F = latLng;
    }

    /* JADX INFO: renamed from: b */
    public MapBound m41076b(int i10) {
        new Bundle();
        Bundle bundleM41942e = m41013m().m41116r().m41942e(i10);
        int i11 = bundleM41942e.getInt("left");
        int i12 = bundleM41942e.getInt("bottom");
        int i13 = bundleM41942e.getInt("right");
        int i14 = bundleM41942e.getInt("top");
        MapBound mapBound = new MapBound();
        mapBound.setPtLB(new Point(i11, i12));
        mapBound.setPtRT(new Point(i13, i14));
        return mapBound;
    }

    /* JADX INFO: renamed from: b */
    public void m41082b(boolean z10) {
        m41116r().m41938c(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m41043a(int i10, int i11) {
        WorkModeConfig.m41893b().m41899c(i10);
        WorkModeConfig.m41893b().m41897b(i11);
        m41101g(i10);
        m40999P();
    }

    /* JADX INFO: renamed from: a */
    public void m41047a(Activity activity, IWRouteGuidanceListener iWRouteGuidanceListener) {
        m41041a(activity).m42053a(iWRouteGuidanceListener);
    }

    /* JADX INFO: renamed from: a */
    public void m41046a(Activity activity, IBRouteGuidanceListener iBRouteGuidanceListener) {
        m41041a(activity).m42052a(iBRouteGuidanceListener);
    }

    /* JADX INFO: renamed from: a */
    public C7808b m41041a(Activity activity) {
        if (this.f37322u == null) {
            this.f37322u = new C7808b(activity);
        }
        return this.f37322u;
    }

    /* JADX INFO: renamed from: a */
    public void m41049a(Context context, long j10, EngineOptions engineOptions, InterfaceC7704a interfaceC7704a) {
        if (this.f37304c == null) {
            this.f37304c = new C7705b();
        }
        this.f37326y = 1;
        this.f37304c.m41155a(context, j10, engineOptions, interfaceC7704a);
        m41114p().m42000a(context);
        m41114p().m42009c(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m41071a(long j10) {
        C7705b c7705b = this.f37304c;
        if (c7705b == null) {
            return false;
        }
        return c7705b.m41156a(j10);
    }

    /* JADX INFO: renamed from: a */
    public void m41050a(Context context, MapView mapView) {
        m41117s().m42427a(context, mapView);
    }

    /* JADX INFO: renamed from: a */
    public void m41065a(InterfaceC7821e interfaceC7821e) {
        m41014A().m42131a(interfaceC7821e);
    }

    /* JADX INFO: renamed from: a */
    public void m41064a(InterfaceC7818b interfaceC7818b) {
        m41014A().m42130a(interfaceC7818b);
    }

    /* JADX INFO: renamed from: a */
    public void m41066a(WLocData wLocData) {
        C7798d c7798d = this.f37314m;
        if (c7798d == null || wLocData == null) {
            return;
        }
        c7798d.m42007b(wLocData);
    }

    /* JADX INFO: renamed from: a */
    public void m41063a(WalkNaviDisplayOption walkNaviDisplayOption) {
        this.f37288L = walkNaviDisplayOption;
    }

    /* JADX INFO: renamed from: a */
    public void m41056a(BikeNaviDisplayOption bikeNaviDisplayOption) {
        this.f37289M = bikeNaviDisplayOption;
    }

    /* JADX INFO: renamed from: a */
    public void m41068a(InterfaceC7874b interfaceC7874b) {
        m41018E().mo40227a(interfaceC7874b);
    }

    /* JADX INFO: renamed from: a */
    private void m41003a(ArrayList<BaseNpcModel> arrayList) {
        ArrayList<C7709a> arrayList2 = this.f37290N;
        if (arrayList2 != null) {
            arrayList2.clear();
        } else {
            this.f37290N = new ArrayList<>();
        }
        C7709a c7709a = new C7709a();
        c7709a.m41184a("");
        c7709a.m41189c("经典");
        c7709a.m41185a(true);
        c7709a.m41183a(this.f37292P);
        this.f37290N.add(c7709a);
        C7709a c7709a2 = new C7709a();
        c7709a2.m41184a("10279765");
        c7709a2.m41189c("图图");
        c7709a2.m41185a(false);
        c7709a2.m41183a(this.f37293Q);
        this.f37290N.add(c7709a2);
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        for (BaseNpcModel baseNpcModel : arrayList) {
            C7709a c7709a3 = new C7709a();
            c7709a3.m41184a(baseNpcModel.getDownLoadKey());
            c7709a3.m41189c(baseNpcModel.getOriginTitle());
            c7709a3.m41191d(baseNpcModel.getModelSize());
            c7709a3.m41187b(baseNpcModel.getLocalPath());
            c7709a3.m41183a(baseNpcModel.getIcon());
            c7709a3.m41185a(baseNpcModel.isLoadFromLocal());
            this.f37290N.add(c7709a3);
        }
    }

    /* JADX INFO: renamed from: a */
    public C7709a m41040a(String str) {
        ArrayList<C7709a> arrayListM41025L = m41025L();
        if (arrayListM41025L != null && arrayListM41025L.size() != 0) {
            for (C7709a c7709a : arrayListM41025L) {
                if (TextUtils.equals(c7709a.m41182a(), str)) {
                    return c7709a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m41062a(BaseNpcModel baseNpcModel) {
        C7767c c7767cM41583B;
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b == null || !(abstractC7847b instanceof C7759b) || (c7767cM41583B = ((C7759b) abstractC7847b).m41583B()) == null) {
            return;
        }
        c7767cM41583B.m41730a(baseNpcModel);
    }

    /* JADX INFO: renamed from: a */
    public RelativeLayout m41039a(C7783b.n nVar) {
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b instanceof C7759b) {
            return ((C7759b) abstractC7847b).m41590a(nVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m41059a(IWNPCEngineInitListener iWNPCEngineInitListener) {
        C7713e.m41203d().m41214b("10279765", new a(iWNPCEngineInitListener));
    }

    /* JADX INFO: renamed from: a */
    public void m41058a(IWMoreNPCModelOnClickListener iWMoreNPCModelOnClickListener) {
        C7767c c7767cM41583B;
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b == null || !(abstractC7847b instanceof C7759b) || (c7767cM41583B = ((C7759b) abstractC7847b).m41583B()) == null) {
            return;
        }
        c7767cM41583B.m41728a(iWMoreNPCModelOnClickListener);
    }

    /* JADX INFO: renamed from: a */
    public void m41060a(IWNPCLoadAndInitListener iWNPCLoadAndInitListener) {
        C7767c c7767cM41583B;
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b == null || !(abstractC7847b instanceof C7759b) || (c7767cM41583B = ((C7759b) abstractC7847b).m41583B()) == null) {
            return;
        }
        c7767cM41583B.m41729a(iWNPCLoadAndInitListener);
    }

    /* JADX INFO: renamed from: a */
    private int m41000a(int i10) {
        return (C7856g.m42324b() == 1 && C7856g.m42328c()) ? i10 | 4 : i10;
    }

    /* JADX INFO: renamed from: a */
    public void m41067a(C7837e c7837e) {
        this.f37284H = c7837e;
    }

    /* JADX INFO: renamed from: a */
    public void m41052a(Bundle bundle) {
        m41116r().m41950g(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m41044a(int i10, String str) {
        this.f37279C.postDelayed(new c(str), i10);
    }

    /* JADX INFO: renamed from: a */
    public void m41061a(IWNaviStatusListener iWNaviStatusListener) {
        this.f37323v = iWNaviStatusListener;
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b == null || !(abstractC7847b instanceof C7759b)) {
            return;
        }
        ((C7759b) abstractC7847b).m41592a(iWNaviStatusListener);
    }

    /* JADX INFO: renamed from: a */
    public void m41055a(IBNaviStatusListener iBNaviStatusListener) {
        this.f37324w = iBNaviStatusListener;
        AbstractC7847b abstractC7847b = this.f37316o;
        if (abstractC7847b == null || !(abstractC7847b instanceof BikeUiController)) {
            return;
        }
        ((BikeUiController) abstractC7847b).m40257a(iBNaviStatusListener);
    }

    /* JADX INFO: renamed from: a */
    public void m41051a(Context context, C7759b.z zVar, int i10, int i11) {
        if (context == null) {
            return;
        }
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                if (zVar != null) {
                    zVar.mo41130b(i10);
                    return;
                }
                return;
            } else {
                if (zVar != null) {
                    zVar.mo41128a();
                    return;
                }
                return;
            }
        }
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
            if (wifiManager.isWifiEnabled()) {
                if (zVar != null) {
                    zVar.mo41130b(i10);
                    return;
                }
                return;
            }
            Activity activity = (Activity) context;
            DialogC7780b dialogC7780bM41805b = new DialogC7780b(activity).m41804a(true).m41810d("温馨提示").m41803a("您所在的商户支持室内导航,开启WIFI即可使用室内导航").m41806b("不需要").m41802a(new e(zVar, i10)).m41808c("去开启").m41805b(new d(wifiManager, zVar, i10));
            this.f37297U = dialogC7780bM41805b;
            if (dialogC7780bM41805b.isShowing() || activity.isFinishing()) {
                return;
            }
            this.f37297U.show();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41070a(boolean z10, boolean z11) {
        if (z10) {
            int iM42317a = C7856g.m42317a(m41013m().m41026M());
            if (iM42317a == 1 || iM42317a == 4) {
                int iM42316a = C7856g.m42316a();
                if (this.f37298V) {
                    return;
                }
                this.f37298V = true;
                m41051a(this.f37277A, new f(), iM42317a, iM42316a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41045a(int i10, boolean z10) {
        WorkModeConfig.m41893b().m41895a(i10);
        IWNaviStatusListener iWNaviStatusListener = this.f37323v;
        if (iWNaviStatusListener != null) {
            iWNaviStatusListener.onWalkNaviModeChange(i10, new g(i10, z10));
        }
        if (z10) {
            if (WorkModeConfig.m41893b().m41902f()) {
                m41102g0();
            } else {
                m41013m().m41098f(false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41073a(OverLookingMode overLookingMode) {
        if (m41116r() != null) {
            return this.f37306e.m41926a(overLookingMode);
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.walknavi.p199k.p202f.InterfaceC7765a
    /* JADX INFO: renamed from: a */
    public void mo41042a() {
        IWNaviStatusListener iWNaviStatusListener = this.f37323v;
        if (iWNaviStatusListener != null) {
            iWNaviStatusListener.onNaviExit();
        }
        IBNaviStatusListener iBNaviStatusListener = this.f37324w;
        if (iBNaviStatusListener != null) {
            iBNaviStatusListener.onNaviExit();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41048a(Context context) {
        this.f37300X = context;
    }

    /* JADX INFO: renamed from: a */
    public void m41053a(FrameLayout frameLayout) {
        this.f37301Y = frameLayout;
    }

    /* JADX INFO: renamed from: a */
    public void m41057a(LatLng latLng) {
        this.f37283G = latLng;
    }

    /* JADX INFO: renamed from: a */
    public void m41054a(WalkPlan walkPlan) {
        this.f37321t = walkPlan;
    }

    /* JADX INFO: renamed from: a */
    public void m41069a(boolean z10) {
        this.f37303a0 = z10;
        C7816f c7816f = this.f37307f;
        if (c7816f != null) {
            c7816f.release();
            this.f37307f = null;
        }
    }
}
