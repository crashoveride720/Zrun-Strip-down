package com.baidu.platform.comapi.walknavi.p199k;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.walknavi.adapter.IWNaviStatusListener;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.NavigationType;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p186g.C7715g;
import com.baidu.platform.comapi.walknavi.p197i.C7754a;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.p197i.EnumC7755b;
import com.baidu.platform.comapi.walknavi.p199k.p200d.C7761a;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7762a;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7763b;
import com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c;
import com.baidu.platform.comapi.walknavi.p199k.p202f.InterfaceC7765a;
import com.baidu.platform.comapi.walknavi.p199k.p203g.C7768a;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7771a;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7772b;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7775e;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7777g;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7778h;
import com.baidu.platform.comapi.walknavi.widget.C7779a;
import com.baidu.platform.comapi.walknavi.widget.C7781c;
import com.baidu.platform.comapi.walknavi.widget.DialogC7780b;
import com.baidu.platform.comapi.walknavi.widget.GuideContainerLinearLayout;
import com.baidu.platform.comapi.walknavi.widget.p204d.AbstractC7784c;
import com.baidu.platform.comapi.walknavi.widget.p204d.C7782a;
import com.baidu.platform.comapi.walknavi.widget.p204d.C7783b;
import com.baidu.platform.comapi.wnplatform.ArEngineHelper;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.datastruct.C7836a;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p214h.C7809a;
import com.baidu.platform.comapi.wnplatform.p214h.C7810b;
import com.baidu.platform.comapi.wnplatform.p215i.C7814d;
import com.baidu.platform.comapi.wnplatform.p215i.C7815e;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c;
import com.baidu.platform.comapi.wnplatform.p216j.C7825i;
import com.baidu.platform.comapi.wnplatform.p219l.C7830a;
import com.baidu.platform.comapi.wnplatform.p220m.C7831a;
import com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b;
import com.baidu.platform.comapi.wnplatform.p223p.C7854e;
import com.baidu.platform.comapi.wnplatform.p223p.C7856g;
import com.baidu.platform.comapi.wnplatform.p223p.C7857h;
import com.baidu.platform.comapi.wnplatform.p223p.C7864o;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7867b;
import com.baidu.platform.comapi.wnplatform.walkmap.C7878c;
import com.baidu.platform.comapi.wnplatform.walkmap.InterfaceC7877b;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7759b extends AbstractC7847b {

    /* JADX INFO: renamed from: A */
    private ImageView f37563A;

    /* JADX INFO: renamed from: B */
    private C7779a f37564B;

    /* JADX INFO: renamed from: D */
    private final C7760c f37566D;

    /* JADX INFO: renamed from: E */
    private Bitmap f37567E;

    /* JADX INFO: renamed from: F */
    private BitmapDescriptor f37568F;

    /* JADX INFO: renamed from: G */
    private long f37569G;

    /* JADX INFO: renamed from: H */
    private long f37570H;

    /* JADX INFO: renamed from: M */
    private boolean f37575M;

    /* JADX INFO: renamed from: N */
    private C7771a f37576N;

    /* JADX INFO: renamed from: R */
    public int f37580R;

    /* JADX INFO: renamed from: T */
    LatLng f37582T;

    /* JADX INFO: renamed from: W */
    private AbstractC7784c f37585W;

    /* JADX INFO: renamed from: Y */
    private View f37587Y;

    /* JADX INFO: renamed from: Z */
    private AnimationDrawable f37588Z;

    /* JADX INFO: renamed from: a */
    private Activity f37589a;

    /* JADX INFO: renamed from: a0 */
    public C7783b f37590a0;

    /* JADX INFO: renamed from: b */
    private View f37591b;

    /* JADX INFO: renamed from: c */
    private C7767c f37593c;

    /* JADX INFO: renamed from: c0 */
    private TextView f37594c0;

    /* JADX INFO: renamed from: d */
    private DialogC7780b f37595d;

    /* JADX INFO: renamed from: d0 */
    private ImageView f37596d0;

    /* JADX INFO: renamed from: e */
    private DialogC7780b f37597e;

    /* JADX INFO: renamed from: e0 */
    private LinearLayout f37598e0;

    /* JADX INFO: renamed from: f0 */
    private ImageView f37600f0;

    /* JADX INFO: renamed from: g0 */
    private Runnable f37602g0;

    /* JADX INFO: renamed from: j */
    private FrameLayout f37607j;

    /* JADX INFO: renamed from: k */
    private C7777g f37609k;

    /* JADX INFO: renamed from: l */
    private C7778h f37611l;

    /* JADX INFO: renamed from: n */
    private GuideContainerLinearLayout f37615n;

    /* JADX INFO: renamed from: o */
    private GuideContainerLinearLayout f37617o;

    /* JADX INFO: renamed from: q */
    private C7781c f37620q;

    /* JADX INFO: renamed from: s */
    private TextView f37622s;

    /* JADX INFO: renamed from: t */
    private boolean f37623t;

    /* JADX INFO: renamed from: u */
    private float f37624u;

    /* JADX INFO: renamed from: v */
    private double f37625v;

    /* JADX INFO: renamed from: z */
    private View f37629z;

    /* JADX INFO: renamed from: f */
    private InterfaceC7765a f37599f = null;

    /* JADX INFO: renamed from: g */
    private Handler f37601g = new Handler();

    /* JADX INFO: renamed from: h */
    private boolean f37603h = true;

    /* JADX INFO: renamed from: i */
    private y f37605i = null;

    /* JADX INFO: renamed from: m */
    private boolean f37613m = false;

    /* JADX INFO: renamed from: p */
    private boolean f37619p = false;

    /* JADX INFO: renamed from: r */
    private IWNaviStatusListener f37621r = null;

    /* JADX INFO: renamed from: w */
    public Bitmap f37626w = null;

    /* JADX INFO: renamed from: x */
    public Bitmap f37627x = null;

    /* JADX INFO: renamed from: y */
    public Bitmap f37628y = null;

    /* JADX INFO: renamed from: C */
    public C7761a f37565C = null;

    /* JADX INFO: renamed from: I */
    private boolean f37571I = true;

    /* JADX INFO: renamed from: J */
    private boolean f37572J = true;

    /* JADX INFO: renamed from: K */
    private boolean f37573K = false;

    /* JADX INFO: renamed from: L */
    private boolean f37574L = false;

    /* JADX INFO: renamed from: O */
    private Handler f37577O = new a0(this);

    /* JADX INFO: renamed from: P */
    private Handler f37578P = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: Q */
    private Runnable f37579Q = null;

    /* JADX INFO: renamed from: S */
    private Runnable f37581S = new r();

    /* JADX INFO: renamed from: U */
    private Runnable f37583U = new t();

    /* JADX INFO: renamed from: V */
    private Runnable f37584V = new u();

    /* JADX INFO: renamed from: X */
    private String f37586X = "";

    /* JADX INFO: renamed from: b0 */
    public boolean f37592b0 = false;

    /* JADX INFO: renamed from: h0 */
    final Runnable f37604h0 = new f();

    /* JADX INFO: renamed from: i0 */
    private Runnable f37606i0 = new j();

    /* JADX INFO: renamed from: j0 */
    C7779a.a f37608j0 = new l();

    /* JADX INFO: renamed from: k0 */
    private Runnable f37610k0 = null;

    /* JADX INFO: renamed from: l0 */
    private C7777g.a f37612l0 = new m();

    /* JADX INFO: renamed from: m0 */
    private int f37614m0 = -1;

    /* JADX INFO: renamed from: n0 */
    private final Runnable f37616n0 = new p();

    /* JADX INFO: renamed from: o0 */
    private InterfaceC7877b f37618o0 = new q();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$a */
    public class a implements BaiduMap.OnBaseIndoorMapListener {
        public a() {
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnBaseIndoorMapListener
        public void onBaseIndoorMapMode(boolean z10, MapBaseIndoorMapInfo mapBaseIndoorMapInfo) {
            if (!z10 || mapBaseIndoorMapInfo == null) {
                C7759b.this.f37565C.m41660a();
            } else if (WorkModeConfig.m41893b().m41902f()) {
                C7759b.this.f37565C.m41661a(mapBaseIndoorMapInfo);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$a0 */
    public static class a0 extends Handler {

        /* JADX INFO: renamed from: a */
        private WeakReference<C7759b> f37631a;

        public a0(C7759b c7759b) {
            this.f37631a = new WeakReference<>(c7759b);
        }

        /* JADX INFO: renamed from: a */
        private void m41603a(C7759b c7759b) {
            if (c7759b == null) {
                return;
            }
            c7759b.f37570H = 0L;
            c7759b.f37572J = true;
            if (c7759b.f37571I) {
                c7759b.f37571I = false;
                c7759b.f37569G = System.currentTimeMillis();
            }
            if ((c7759b.f37569G > 0 ? System.currentTimeMillis() - c7759b.f37569G : 0L) <= 500 || !WorkModeConfig.m41893b().m41904h() || c7759b.f37593c == null) {
                return;
            }
            c7759b.f37593c.m41739i();
        }

        /* JADX INFO: renamed from: b */
        private void m41604b(C7759b c7759b) {
            C7783b c7783b;
            if (c7759b == null) {
                return;
            }
            c7759b.f37569G = 0L;
            c7759b.f37571I = true;
            if (c7759b.f37572J) {
                c7759b.f37572J = false;
                c7759b.f37570H = System.currentTimeMillis();
            }
            if ((c7759b.f37570H > 0 ? System.currentTimeMillis() - c7759b.f37570H : 0L) <= 500 || !WorkModeConfig.m41893b().m41900d() || (c7783b = c7759b.f37590a0) == null) {
                return;
            }
            c7783b.m41866a();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C7759b c7759b;
            WeakReference<C7759b> weakReference = this.f37631a;
            if (weakReference == null || (c7759b = weakReference.get()) == null) {
                return;
            }
            int i10 = message.what;
            if (i10 != 2) {
                if (i10 == 3) {
                    c7759b.m41588Q();
                    return;
                }
                return;
            }
            C7836a c7836a = (C7836a) message.obj;
            if (ArEngineHelper.m41871a().m41878b() != null) {
                ArEngineHelper.m41871a().m41878b().updateHeading((float) c7836a.f38188d, (int) c7836a.f38191g);
            }
            if (c7759b.f37585W != null) {
                c7759b.f37585W.mo41834a((int) c7836a.f38188d);
            }
            double dAbs = Math.abs(c7836a.f38189e) - 90.0d;
            if (c7759b.f37580R != 2 || c7759b.f37585W == null || !c7759b.f37585W.mo41836a() || !c7759b.f37585W.mo41838b() || !c7759b.f37585W.mo41840c() || ArEngineHelper.m41871a().m41880c()) {
                if (ArEngineHelper.m41871a().m41880c()) {
                    if (Math.abs(dAbs) < 20.0d) {
                        c7759b.f37574L = false;
                        return;
                    } else {
                        if (Math.abs(dAbs) <= 40.0d || c7759b.f37574L) {
                            return;
                        }
                        c7759b.f37574L = true;
                        return;
                    }
                }
                return;
            }
            if (Math.abs(Math.abs(c7836a.f38190f) - 90.0d) <= 30.0d) {
                m41604b(c7759b);
                return;
            }
            if (Math.abs(dAbs) < 20.0d) {
                m41603a(c7759b);
            } else if (Math.abs(dAbs) > 40.0d) {
                if (!c7759b.f37573K) {
                    c7759b.f37573K = true;
                }
                m41604b(c7759b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$b */
    public class b implements DialogC7780b.c {
        public b() {
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
        /* JADX INFO: renamed from: a */
        public void mo40288a() {
            if (C7759b.this.f37605i != null) {
                C7759b.this.f37605i.cancel();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$c */
    public class c implements DialogC7780b.c {
        public c() {
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
        /* JADX INFO: renamed from: a */
        public void mo40288a() {
            y yVar = C7759b.this.f37605i;
            C7759b c7759b = C7759b.this;
            if (yVar == null) {
                c7759b.mo40271e();
            } else {
                c7759b.f37605i.onFinish();
                C7759b.this.f37605i.cancel();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AnimationDrawable f37634a;

        public d(AnimationDrawable animationDrawable) {
            this.f37634a = animationDrawable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f37634a == null || C7759b.this.f37600f0 == null) {
                return;
            }
            this.f37634a.stop();
            C7759b.this.f37600f0.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7759b.this.f37598e0.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$f */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7759b.this.f37593c != null) {
                C7759b.this.f37593c.m41673a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$g */
    public class g implements DialogC7780b.c {
        public g() {
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
        /* JADX INFO: renamed from: a */
        public void mo40288a() {
            C7759b.this.m41540I();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$h */
    public class h implements DialogC7780b.c {
        public h() {
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
        /* JADX INFO: renamed from: a */
        public void mo40288a() {
            try {
                C7759b.this.f37589a.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
                if (C7759b.this.f37589a != null) {
                    C7768a.m41751a(C7759b.this.f37589a, C7865a.m42379b(C7759b.this.f37589a, C7759b.this.f37566D.m42301v()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$i */
    public class i implements DialogInterface.OnCancelListener {
        public i() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C7759b.this.m41540I();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$j */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7699b.m41013m().m41116r().m41972r()) {
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$k */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7759b.this.f37580R = 2;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$l */
    public class l implements C7779a.a {
        public l() {
        }

        @Override // com.baidu.platform.comapi.walknavi.widget.C7779a.a
        /* JADX INFO: renamed from: a */
        public void mo41605a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.equals("stop")) {
                C7799a.m42019c("view listener", "stop");
            } else {
                C7799a.m42019c("view listener", "finish");
                C7759b.this.m41559b(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$m */
    public class m implements C7777g.a {
        public m() {
        }

        @Override // com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7777g.a
        /* JADX INFO: renamed from: a */
        public void mo41606a() {
            C7759b.this.m41600t();
            C7759b.this.m41598e(10000);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$n */
    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7699b.m41013m().m41116r().m41978x();
            C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
            C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$o */
    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7699b.m41013m().m41110k().runEntryState();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$p */
    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7759b c7759b = C7759b.this;
            c7759b.m41594a(true, c7759b.f37566D.m42256D());
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$q */
    public class q implements InterfaceC7877b {
        public q() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$r */
    public class r implements Runnable {
        public r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            if (C7759b.this.f37577O != null) {
                C7759b.this.f37577O.dispatchMessage(messageObtain);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$s */
    public class s implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f37650a;

        public s(int i10) {
            this.f37650a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapLanguage mapLanguage;
            MapLanguage mapLanguage2 = MapLanguage.CHINESE;
            EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
            if (engineOptionsM41106i != null && (mapLanguage = MapLanguage.ENGLISH) == engineOptionsM41106i.getLanguageType()) {
                mapLanguage2 = mapLanguage;
            }
            C7825i.m42146b().m42151a(C7759b.m41536C(), this.f37650a, mapLanguage2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$t */
    public class t implements Runnable {
        public t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7759b.this.m41588Q();
            C7699b.m41013m().m41121w().m42363b("WALKNAVI_AR_ADJUST_HAS_SHOW", true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$u */
    public class u implements Runnable {
        public u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7759b.this.f37589a != null) {
                C7699b.m41013m().m41121w().m42363b("WALKNAVI_AR_HINT_HAS_SHOW", true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$v */
    public class v implements Runnable {
        public v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7699b.m41013m().m41117s().m42428a(C7699b.m41013m().m41117s().m42437c());
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$w */
    public class w implements View.OnClickListener {
        public w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7759b.this.m41584D();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$x */
    public class x implements View.OnClickListener {
        public x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7759b.this.m41584D();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$y */
    public class y extends CountDownTimer {

        /* JADX INFO: renamed from: a */
        Activity f37657a;

        /* JADX INFO: renamed from: b */
        DialogC7780b f37658b;

        public y(long j10, long j11, Activity activity, DialogC7780b dialogC7780b) {
            super(j10, j11);
            this.f37657a = activity;
            this.f37658b = dialogC7780b;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Activity activity = this.f37657a;
            if (activity != null && !activity.isFinishing()) {
                this.f37658b.dismiss();
            }
            C7759b.this.mo40271e();
        }

        @Override // android.os.CountDownTimer
        @SuppressLint({"SetTextI18n"})
        public void onTick(long j10) {
            DialogC7780b dialogC7780b = this.f37658b;
            if (dialogC7780b != null) {
                ((Button) dialogC7780b.m41801a()).setText(C7865a.m42379b(this.f37657a, C7759b.this.f37566D.m42267O()) + "(" + (j10 / 1000) + ")");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.b$z */
    public interface z {
        /* JADX INFO: renamed from: a */
        void mo41128a();

        /* JADX INFO: renamed from: a */
        void mo41129a(int i10);

        /* JADX INFO: renamed from: b */
        void mo41130b(int i10);
    }

    public C7759b(Activity activity) {
        this.f37591b = null;
        this.f37569G = 0L;
        this.f37570H = 0L;
        this.f37580R = 0;
        this.f37570H = 0L;
        this.f37569G = 0L;
        this.f37580R = 0;
        this.f37589a = activity;
        EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
        C7760c c7760c = new C7760c(activity.getApplicationContext(), engineOptionsM41106i == null ? MapLanguage.CHINESE : engineOptionsM41106i.getLanguageType());
        this.f37566D = c7760c;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C7865a.m42388e(), c7760c.m42266N());
        this.f37567E = bitmapDecodeResource;
        this.f37568F = BitmapDescriptorFactory.fromBitmap(bitmapDecodeResource);
        this.f37591b = C7865a.m42372a(activity, C3594R.layout.wsdk_layout_rg_ui_layoutndof, null);
        m41569g(0);
        m41544N();
        m41549V();
        this.f37623t = true;
    }

    /* JADX INFO: renamed from: A */
    private LatLng m41535A() {
        if (this.f37582T == null) {
            this.f37582T = C7699b.m41013m().m41016C();
        }
        return this.f37582T;
    }

    /* JADX INFO: renamed from: C */
    public static WalkPlan m41536C() {
        return C7699b.m41013m().m41096f().m42189d().m42228e();
    }

    /* JADX INFO: renamed from: F */
    private void m41537F() {
        if (this.f37607j == null) {
            return;
        }
        C7779a c7779a = this.f37564B;
        if (c7779a == null || !c7779a.m41797a()) {
            this.f37607j.removeAllViews();
            C7779a c7779a2 = new C7779a(this.f37589a, 1);
            this.f37564B = c7779a2;
            C7779a.a aVar = this.f37608j0;
            if (aVar != null) {
                c7779a2.m41795a(aVar);
            }
            GuideContainerLinearLayout guideContainerLinearLayout = this.f37615n;
            if (guideContainerLinearLayout != null) {
                guideContainerLinearLayout.removeAllViews();
                this.f37615n.addView(this.f37564B);
            }
            GuideContainerLinearLayout guideContainerLinearLayout2 = this.f37615n;
            if (guideContainerLinearLayout2 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) guideContainerLinearLayout2.getLayoutParams();
                layoutParams.setMargins(20, 0, 20, 0);
                this.f37615n.setLayoutParams(layoutParams);
                this.f37607j.addView(this.f37615n);
            }
            C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
            return;
        }
        if (this.f37564B != null) {
            WalkPlan walkPlanM41536C = m41536C();
            String strM41951h = C7699b.m41013m().m41116r().m41951h();
            if (walkPlanM41536C == null || TextUtils.isEmpty(strM41951h)) {
                this.f37564B.m41796a("");
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(strM41951h) && !TextUtils.equals(strM41951h, "null")) {
                sb2.append(C7865a.m42379b(this.f37589a, this.f37566D.m42293n()) + SystemInfoUtil.COLON + strM41951h + "   ");
            }
            String strM42327c = C7856g.m42327c(walkPlanM41536C);
            if (!TextUtils.isEmpty(strM42327c)) {
                sb2.append(C7865a.m42379b(this.f37589a, this.f37566D.m42294o()) + SystemInfoUtil.COLON + strM42327c);
            }
            this.f37564B.m41796a(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: G */
    private void m41538G() {
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41674d();
        }
    }

    /* JADX INFO: renamed from: H */
    private void m41539H() {
        View view = this.f37591b;
        if (view != null) {
            View viewFindViewById = view.findViewById(C3594R.id.sensor_adjust_layout);
            this.f37587Y = viewFindViewById;
            viewFindViewById.setVisibility(8);
            this.f37587Y.setOnClickListener(new w());
            ImageView imageView = (ImageView) this.f37591b.findViewById(C3594R.id.sensor_adjust_iv_close);
            if (imageView != null) {
                imageView.setOnClickListener(new x());
            }
            ImageView imageView2 = (ImageView) this.f37591b.findViewById(C3594R.id.sensor_adjust_iv);
            if (imageView2 != null) {
                this.f37588Z = (AnimationDrawable) imageView2.getBackground();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m41540I() {
        C7756c.m41499a();
        Activity activity = this.f37589a;
        if (activity != null) {
            C7768a.m41751a(activity, C7865a.m42379b(activity, this.f37566D.m42273U()));
        }
    }

    /* JADX INFO: renamed from: K */
    private void m41541K() {
        C7699b.m41013m().m41014A().m42132a(this);
        C7699b.m41013m().m41123y().m42077a((InterfaceC7811a) this);
        C7699b.m41013m().m41123y().m42079a((InterfaceC7813c) this);
        C7699b.m41013m().m41114p().m42001a(this);
    }

    /* JADX INFO: renamed from: L */
    private void m41542L() {
        Bitmap bitmap = this.f37567E;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f37567E.recycle();
            this.f37567E = null;
        }
        BitmapDescriptor bitmapDescriptor = this.f37568F;
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
            this.f37568F = null;
        }
    }

    /* JADX INFO: renamed from: M */
    private void m41543M() {
        Bitmap bitmap = this.f37626w;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f37626w.recycle();
            this.f37626w = null;
        }
        Bitmap bitmap2 = this.f37627x;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f37627x.recycle();
            this.f37627x = null;
        }
        Bitmap bitmap3 = this.f37628y;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        this.f37628y.recycle();
        this.f37628y = null;
    }

    /* JADX INFO: renamed from: N */
    private void m41544N() {
        m41539H();
        if (C7699b.m41013m().m41117s().m42445i()) {
            C7699b.m41013m().m41117s().m42441e().getMap().addOverlay(new MarkerOptions().position(m41535A()).icon(this.f37568F).zIndex(9).draggable(false));
        }
        this.f37593c = new C7767c(this.f37589a, this, this.f37591b, this.f37566D);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f37589a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        C7756c.f37547b = displayMetrics.widthPixels;
        C7799a.m42019c("walk engine", "screen width" + C7756c.f37547b);
        C7761a c7761a = new C7761a((ViewGroup) this.f37591b, this.f37589a, this.f37566D);
        this.f37565C = c7761a;
        c7761a.m41663b();
        this.f37592b0 = false;
        boolean z10 = C7830a.f38167a;
        this.f37590a0 = new C7783b(this.f37589a, (ViewGroup) this.f37591b, this, this.f37566D);
        this.f37589a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        C7756c.f37547b = displayMetrics.widthPixels;
        C7799a.m42019c("walk engine", "screen width" + C7756c.f37547b);
        this.f37563A = (ImageView) this.f37591b.findViewById(C3594R.id.gps_status);
        this.f37629z = this.f37591b.findViewById(C3594R.id.wnavi_page_youdao_container);
        FrameLayout frameLayout = (FrameLayout) this.f37591b.findViewById(C3594R.id.framelayout);
        this.f37607j = frameLayout;
        frameLayout.setMinimumHeight(m41582z());
        this.f37615n = (GuideContainerLinearLayout) this.f37591b.findViewById(C3594R.id.normal_guide_view);
        this.f37617o = (GuideContainerLinearLayout) this.f37591b.findViewById(C3594R.id.segment_guide_view);
        this.f37593c.m41740j().setVisibility(4);
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        if (walkNaviDisplayOptionM41022I != null && !walkNaviDisplayOptionM41022I.getIsShowTopGuideLayout()) {
            this.f37629z.setVisibility(8);
        }
        Bundle bundleM41122x = C7699b.m41013m().m41122x();
        if (bundleM41122x != null) {
            if (bundleM41122x.containsKey("distance") || bundleM41122x.containsKey("time")) {
                this.f37593c.m41740j().setVisibility(0);
            }
            C7864o.m42364b().m42366a(bundleM41122x.getInt("time"), bundleM41122x.getInt("distance"), this.f37566D.m42303x());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C7865a.m42379b(this.f37589a, this.f37566D.m42263K()) + ": ");
            if (C7864o.m42364b().m42367c() != null) {
                sb2.append(C7864o.m42364b().m42367c() + " ");
            }
            if (C7864o.m42364b().m42368d() != null) {
                sb2.append(C7864o.m42364b().m42368d() + " ");
            }
            this.f37593c.m41740j().setText(sb2.toString());
            this.f37590a0.m41870e().setText(sb2.toString());
            this.f37590a0.m41869d().setText(sb2.toString());
        }
        C7775e.m41782a(C7756c.m41496a(this.f37589a));
        mo40259a("---- UI LOG ");
        this.f37598e0 = (LinearLayout) this.f37591b.findViewById(C3594R.id.top_hint_layout);
        this.f37594c0 = (TextView) this.f37591b.findViewById(C3594R.id.top_hint_tv);
        this.f37596d0 = (ImageView) this.f37591b.findViewById(C3594R.id.top_hint_iv);
        ImageView imageView = (ImageView) this.f37591b.findViewById(C3594R.id.mid_dlg);
        this.f37600f0 = imageView;
        imageView.setBackgroundResource(C3594R.drawable.wsdk_phone_down_anim);
        this.f37573K = false;
        this.f37574L = false;
        ((TextView) this.f37591b.findViewById(C3594R.id.bnav_rg_bar_tv)).setText(C7865a.m42379b(this.f37589a, this.f37566D.m42260H()));
    }

    /* JADX INFO: renamed from: P */
    private void m41545P() {
        if (this.f37589a == null) {
            return;
        }
        try {
            if (this.f37597e == null) {
                DialogC7780b dialogC7780bM41805b = new DialogC7780b(this.f37589a).m41810d(C7865a.m42379b(this.f37589a, this.f37566D.m42271S())).m41803a(C7865a.m42379b(this.f37589a, this.f37566D.m42304y())).m41806b(C7865a.m42379b(this.f37589a, this.f37566D.m42265M())).m41807c().m41802a(new h()).m41808c(C7865a.m42379b(this.f37589a, this.f37566D.m42288i())).m41805b(new g());
                this.f37597e = dialogC7780bM41805b;
                dialogC7780bM41805b.setOnCancelListener(new i());
            }
            Activity activity = this.f37589a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.f37597e.show();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: S */
    private void m41546S() {
        C7699b.m41013m().m41014A().m42138b(this);
        C7699b.m41013m().m41123y().m42080b((InterfaceC7811a) this);
        C7699b.m41013m().m41123y().m42082b((InterfaceC7813c) this);
        C7699b.m41013m().m41114p().m42005b(this);
    }

    /* JADX INFO: renamed from: T */
    private void m41547T() {
        C7771a c7771a;
        if (WorkModeConfig.m41893b().m41904h()) {
            C7771a c7771a2 = this.f37576N;
            if (c7771a2 != null) {
                c7771a2.setVisibility(0);
                return;
            }
            return;
        }
        if (!WorkModeConfig.m41893b().m41900d() || (c7771a = this.f37576N) == null) {
            return;
        }
        c7771a.setVisibility(8);
    }

    /* JADX INFO: renamed from: U */
    private void m41548U() {
        int iM41971q = C7699b.m41013m().m41116r().m41971q();
        C7799a.m42019c(MapItem.KEY_CLICK_TAG, "traffic size:" + iM41971q);
        if (iM41971q != 0) {
            int[] iArr = new int[iM41971q];
            int[] iArr2 = new int[iM41971q];
            int[] iArr3 = new int[iM41971q];
            C7699b.m41013m().m41116r().m41928a(iArr, iArr2, iArr3);
            C7809a.m42055a().m42057a(this.f37589a, iArr, iArr2, iArr3);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m41549V() {
        int iM41957j = C7699b.m41013m().m41116r().m41957j();
        C7799a.m42019c(MapItem.KEY_CLICK_TAG, "all size:" + iM41957j);
        if (iM41957j > 2) {
            int i10 = iM41957j - 2;
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            C7699b.m41013m().m41116r().m41935b(iArr, iArr2, iArr3);
            C7810b.m42059a().m42061a(this.f37589a, iArr, iArr2, iArr3);
        }
    }

    /* JADX INFO: renamed from: a */
    private C7754a m41553a(int i10, Bundle bundle) {
        C7756c.m41505c(i10);
        C7754a c7754a = new C7754a();
        c7754a.m41493f(bundle.getInt("uid"));
        c7754a.m41486c(C7775e.m41780a(bundle, "walk"));
        if (bundle.containsKey("enGuideType")) {
            c7754a.m41480b(((Integer) bundle.get("enGuideType")).intValue());
        }
        if (bundle.containsKey("nDistance2GP")) {
            c7754a.m41476a(((Integer) bundle.get("nDistance2GP")).intValue());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c7754a.m41479b());
            sb2.append("\n");
        }
        if (bundle.containsKey("usGuideText")) {
            c7754a.m41485c(bundle.getString("usGuideText"));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(bundle.getString("usGuideText"));
            sb3.append("\n");
        }
        if (bundle.containsKey("enSpliceType")) {
            c7754a.m41484c(((Integer) bundle.get("enSpliceType")).intValue());
        }
        if (bundle.containsKey("maneuverKind")) {
            int iIntValue = ((Integer) bundle.get("maneuverKind")).intValue();
            String strM42063b = C7814d.m42063b(RouteGuideKind.values()[iIntValue]);
            c7754a.m41488d(iIntValue);
            c7754a.m41489d(strM42063b);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(iIntValue);
            sb4.append("\n");
        }
        if (i10 == C7756c.m41514h()) {
            c7754a.m41491e(20);
            C7756c.m41511f(20);
        } else if (bundle.containsKey("nParagraphLength")) {
            c7754a.m41491e(bundle.getInt("nParagraphLength"));
            if (bundle.containsKey("nRemainDist")) {
                if (bundle.getInt("nRemainDist") == bundle.getInt("nParagraphLength")) {
                    C7756c.m41511f(bundle.getInt("nRemainDist") - 1);
                } else {
                    C7756c.m41511f(bundle.getInt("nRemainDist"));
                }
            }
        }
        if (WorkModeConfig.m41893b().m41900d() && c7754a.m41483c() == 0) {
            ArEngineHelper.m41871a().m41873a(c7754a.m41479b());
        }
        return c7754a;
    }

    /* JADX INFO: renamed from: g */
    private void m41569g(int i10) {
        MapTaskManager.getFixedThreadPool().execute(new s(i10));
    }

    /* JADX INFO: renamed from: s */
    private void m41578s() {
        Runnable runnable;
        Handler handler = this.f37601g;
        if (handler == null || (runnable = this.f37616n0) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f37601g.postDelayed(this.f37616n0, 3000L);
    }

    /* JADX INFO: renamed from: u */
    private void m41579u() {
        if (this.f37603h) {
            return;
        }
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        if (walkNaviDisplayOptionM41022I == null || walkNaviDisplayOptionM41022I.getShowDialogEnable()) {
            if (C7699b.m41013m().m41114p().m42010d()) {
                m41580v();
            } else {
                m41545P();
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private void m41580v() {
        Activity activity;
        try {
            if (this.f37597e == null || (activity = this.f37589a) == null || activity.isFinishing()) {
                return;
            }
            if (this.f37597e.isShowing()) {
                this.f37597e.dismiss();
            }
            this.f37597e = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: y */
    private int m41581y() {
        int iM42335c = (int) (((double) C7857h.m42335c(this.f37589a)) / 2.7d);
        int iM42333a = C7857h.m42333a(this.f37589a, C7857h.f38260d);
        if (iM42335c > iM42333a) {
            iM42335c = iM42333a;
        }
        return iM42335c - m41550a((Context) this.f37589a);
    }

    /* JADX INFO: renamed from: z */
    private int m41582z() {
        int iM42335c = (int) (((double) C7857h.m42335c(this.f37589a)) / 2.9d);
        int iM42333a = C7857h.m42333a(this.f37589a, C7857h.f38259c);
        return iM42335c > iM42333a ? iM42333a : iM42335c;
    }

    /* JADX INFO: renamed from: B */
    public C7767c m41583B() {
        return this.f37593c;
    }

    /* JADX INFO: renamed from: D */
    public void m41584D() {
        View view = this.f37587Y;
        if (view != null) {
            view.setVisibility(8);
        }
        AnimationDrawable animationDrawable = this.f37588Z;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    /* JADX INFO: renamed from: E */
    public void m41585E() {
        LinearLayout linearLayout = this.f37598e0;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: J */
    public void m41586J() {
        InterfaceC7765a interfaceC7765a = this.f37599f;
        if (interfaceC7765a != null) {
            interfaceC7765a.mo41077b();
            this.f37599f = null;
        }
    }

    /* JADX INFO: renamed from: O */
    public void m41587O() {
        C7831a.m42177a().m42180a("FootNaviAutoComplete");
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41674d();
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m41588Q() {
        View view = this.f37587Y;
        if (view != null) {
            view.setVisibility(0);
        }
        AnimationDrawable animationDrawable = this.f37588Z;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    /* JADX INFO: renamed from: R */
    public void m41589R() {
        if (WorkModeConfig.m41893b().m41904h()) {
            C7699b.m41013m().m41117s().m42441e().showScaleControl(true);
            C7699b.m41013m().m41117s().m42441e().showZoomControls(false);
            C7699b.m41013m().m41117s().m42441e().getMap().getUiSettings().setAllGesturesEnabled(true);
            mo40255a(this.f37589a, C7699b.m41013m().m41117s().m42441e(), 60, 0, 0, 75);
            return;
        }
        if (WorkModeConfig.m41893b().m41900d()) {
            C7699b.m41013m().m41117s().m42441e().showScaleControl(false);
            C7699b.m41013m().m41117s().m42441e().showZoomControls(false);
            C7699b.m41013m().m41117s().m42441e().getMap().getUiSettings().setAllGesturesEnabled(false);
            mo40255a(this.f37589a, C7699b.m41013m().m41117s().m42441e(), 0, 0, 0, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m41595b(int i10, boolean z10) {
        m41589R();
        if (!WorkModeConfig.m41893b().m41900d()) {
            if (WorkModeConfig.m41893b().m41904h()) {
                C7699b.m41013m().m41117s().m42441e().onResume();
                AbstractC7784c abstractC7784c = this.f37585W;
                if (abstractC7784c != null) {
                    abstractC7784c.mo41841d();
                }
                if (z10) {
                    m41599f(0);
                }
                ArEngineHelper.m41871a().m41884g();
                this.f37607j.setVisibility(0);
                this.f37577O.removeCallbacks(this.f37584V);
                this.f37577O.removeCallbacks(this.f37583U);
                m41554a(i10, z10);
                C7854e.m42313a(true);
                return;
            }
            return;
        }
        if (z10) {
            m41599f(1);
        }
        if (this.f37585W == null && ArEngineHelper.m41871a().m41882e() != NavigationType.ARCore && ArEngineHelper.m41871a().m41882e() != NavigationType.AREngine && ArEngineHelper.m41871a().m41882e() == NavigationType.ARIMU) {
            this.f37585W = new C7782a(this.f37589a, (ViewGroup) this.f37591b, this, this.f37566D);
        }
        AbstractC7784c abstractC7784c2 = this.f37585W;
        if (abstractC7784c2 != null) {
            abstractC7784c2.mo41837b(z10);
            this.f37585W.mo41841d();
        }
        this.f37607j.setVisibility(4);
        this.f37563A.setVisibility(4);
        C7699b.m41013m().m41121w().m42363b("WALKNAVI_FIRST_AR", false);
        if (!C7699b.m41013m().m41121w().m42361a("WALKNAVI_AR_HINT_HAS_SHOW", false)) {
            this.f37577O.postDelayed(this.f37584V, 10000L);
        }
        m41554a(i10, z10);
        C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
        C7699b.m41013m().m41116r().m41978x();
        this.f37577O.postDelayed(new v(), 500L);
    }

    /* JADX INFO: renamed from: c */
    public void m41597c(int i10, boolean z10) {
        if (i10 == 0) {
            this.f37594c0.setText(C7865a.m42379b(this.f37589a, this.f37566D.m42305z()));
            this.f37596d0.setBackgroundResource(C3594R.drawable.wsdk_warning_hint);
        } else if (i10 == 1) {
            this.f37594c0.setText(C7865a.m42379b(this.f37589a, this.f37566D.m42261I()));
            this.f37596d0.setBackgroundResource(C3594R.drawable.wsdk_ok_hint);
        } else if (i10 != 2) {
            if (i10 == 3) {
                this.f37594c0.setText(C7865a.m42379b(this.f37589a, this.f37566D.m41631Y0()));
                this.f37596d0.setBackgroundResource(C3594R.drawable.wsdk_warning_hint);
            } else if (i10 == 4) {
                this.f37594c0.setText(C7865a.m42379b(this.f37589a, this.f37566D.m41634b0()));
                this.f37596d0.setBackgroundResource(C3594R.drawable.wsdk_warning_hint);
            } else if (i10 == 5) {
                this.f37594c0.setText(C7865a.m42379b(this.f37589a, this.f37566D.m41635c0()));
                this.f37596d0.setBackgroundResource(C3594R.drawable.wsdk_warning_hint);
            }
        }
        this.f37598e0.setVisibility(0);
        Runnable runnable = this.f37602g0;
        if (runnable != null) {
            this.f37601g.removeCallbacks(runnable);
        }
        if (z10) {
            e eVar = new e();
            this.f37602g0 = eVar;
            this.f37601g.postDelayed(eVar, 3000L);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a
    /* JADX INFO: renamed from: d */
    public void mo40269d(Message message) {
        if (message.arg1 == 0 && this.f37589a != null && this.f37607j != null) {
            ArrayList arrayList = new ArrayList();
            boolean zM41902f = WorkModeConfig.m41893b().m41902f();
            Activity activity = this.f37589a;
            if (zM41902f) {
                arrayList.add(C7865a.m42379b(activity, this.f37566D.m41633a1()) + " ");
                arrayList.add(C7865a.m42379b(this.f37589a, this.f37566D.m41626T0()));
            } else {
                arrayList.add(C7865a.m42379b(activity, this.f37566D.m42277Y()) + " ");
                arrayList.add(C7865a.m42379b(this.f37589a, this.f37566D.m41632Z0()));
            }
            this.f37607j.removeAllViews();
            C7756c.m41499a();
            this.f37576N = new C7771a(this.f37589a, arrayList, C3594R.drawable.wn_gps_white);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f37615n.getLayoutParams();
            layoutParams.height = C7772b.m41764a(this.f37589a, 95.0f);
            layoutParams.gravity = 16;
            this.f37576N.setLayoutParams(layoutParams);
            this.f37607j.addView(this.f37576N);
            m41547T();
            C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
            if (WorkModeConfig.m41893b().m41900d()) {
                m41597c(0, true);
            }
        }
        ImageView imageView = this.f37563A;
        if (imageView != null) {
            imageView.setImageResource(C3594R.drawable.wsdk_gps_weak);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: e */
    public void mo16558e(Bundle bundle) {
        Activity activity;
        if (bundle == null || (activity = this.f37589a) == null || activity.isFinishing()) {
            return;
        }
        if (bundle.containsKey("floor") && !TextUtils.isEmpty(bundle.getString("floor"))) {
            String string = bundle.getString("floor");
            String string2 = !TextUtils.isEmpty(bundle.getString("building")) ? bundle.getString("building") : C7699b.m41013m().m41116r().m41948g();
            if (WorkModeConfig.m41893b().m41902f()) {
                this.f37565C.m41662a(string);
                C7854e.m42312a(string, string2, false);
            }
        }
        int i10 = bundle.getInt("simpleUpdateType");
        if (i10 == C7815e.f38088a || i10 == C7815e.f38090c) {
            return;
        }
        C7762a.m41666a(bundle, 1, bundle.getInt("nRemainDist"), bundle.getInt("nStartDist"));
        if (bundle.containsKey("uid")) {
            int iM41514h = bundle.getInt("uid");
            if (bundle.containsKey("usGuideText")) {
                String string3 = bundle.getString("usGuideText");
                if (string3 == null) {
                    string3 = "";
                }
                String strTrim = string3.trim();
                if (strTrim.equals("到达目的地") || strTrim.equals("Arrived at destination")) {
                    bundle.putInt("uid", C7756c.m41514h());
                    iM41514h = C7756c.m41514h();
                }
            }
            if (iM41514h == C7756c.m41512g() || C7756c.m41512g() == -1 || C7756c.m41524r() == EnumC7755b.REFRESH_GUIDANCE) {
                C7756c.m41500a(m41553a(iM41514h, bundle));
            }
        }
        m41537F();
        ImageView imageView = this.f37563A;
        if (imageView != null) {
            imageView.setImageResource(C3594R.drawable.wsdk_gps_ok);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: f */
    public void mo16559f(Bundle bundle) {
        C7799a.m42017b("onCompassInfoUpdate" + bundle.toString());
        if (C7699b.m41013m().m41118t() == 4 && bundle.containsKey("uid")) {
            C7756c.m41505c(bundle.getInt("uid"));
            C7754a c7754a = new C7754a();
            c7754a.m41493f(bundle.getInt("uid"));
            c7754a.m41486c(C7775e.m41780a(bundle, "compass"));
            c7754a.m41478a(C7775e.m41781a(bundle, false));
            c7754a.m41482b(C7775e.m41779a(bundle));
            if (bundle.containsKey("usGuideText")) {
                c7754a.m41485c(bundle.getString("usGuideText"));
            }
            if (bundle.containsKey("maneuverKind")) {
                c7754a.m41489d(C7814d.m42063b(RouteGuideKind.values()[bundle.getInt("maneuverKind")]));
            }
            if (bundle.containsKey("nParagraphLength")) {
                c7754a.m41491e(bundle.getInt("nParagraphLength"));
            }
            C7756c.m41500a(c7754a);
            this.f37607j.removeAllViews();
            new Handler().postDelayed(new o(), 500L);
            C7699b.m41013m().m41116r().m41938c(true);
            C7777g c7777g = new C7777g(this.f37589a, this);
            this.f37609k = c7777g;
            this.f37607j.addView(c7777g);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: j */
    public int mo40277j() {
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
        if (walkNaviDisplayOptionM41022I == null || walkNaviDisplayOptionM41022I.getCustomBottomView() == null) {
            return 0;
        }
        return walkNaviDisplayOptionM41022I.getBottomViewHeight();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: k */
    public int mo40278k() {
        return 12;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: m */
    public int mo40280m() {
        C7767c c7767c;
        if (this.f37607j == null || (c7767c = this.f37593c) == null || c7767c.m41741k() == null) {
            return 50;
        }
        return this.f37607j.getHeight() + this.f37593c.m41741k().getHeight();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: n */
    public void mo40281n() {
        this.f37565C.m41660a();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: o */
    public void mo40282o() {
        m41538G();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    public void onFinalEnd(Message message) {
        if (C7699b.m41013m().m41116r().m41973s()) {
            m41587O();
            if (C7699b.m41013m().m41022I() == null || C7699b.m41013m().m41022I().isShowDialogWithExitNavi()) {
                m41578s();
            }
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    public void onIndoorEnd(Message message) {
        if (C7699b.m41013m().m41116r().m41973s()) {
            C7699b.m41013m().m41098f(false);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    public void onNaviLocationUpdate() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    public void onRoutePlanStart() {
        C7699b.m41013m().m41116r().m41980z();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    public void onRoutePlanSuccess() {
        C7699b.m41013m().m41117s().m42440d(1);
        if (C7699b.m41013m().m41118t() == 4) {
            C7699b.m41013m().m41110k().setInitialState("Entry");
        }
        m41538G();
        C7699b.m41013m().m41116r().m41931b();
        C7699b.m41013m().m41116r().m41979y();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: p */
    public void mo40283p() {
        this.f37603h = true;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: q */
    public void mo40284q() {
        if (!C7699b.m41013m().m41112n()) {
            m41594a(false, this.f37566D.m42289j());
            return;
        }
        InterfaceC7765a interfaceC7765a = this.f37599f;
        if (interfaceC7765a != null) {
            interfaceC7765a.mo41042a();
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: r */
    public void mo40285r() {
        this.f37603h = false;
        if (C7699b.m41013m().m41118t() != 4) {
            m41579u();
        }
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41747w();
            this.f37593c.m41746s();
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        m41541K();
        m41555a(this.f37589a);
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m41546S();
        Handler handler = this.f37601g;
        if (handler != null) {
            handler.removeCallbacks(this.f37604h0);
            this.f37601g = null;
        }
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41738h();
        }
        m41543M();
        m41542L();
        this.f37622s = null;
    }

    /* JADX INFO: renamed from: t */
    public void m41600t() {
        Runnable runnable;
        Handler handler = this.f37601g;
        if (handler == null || (runnable = this.f37610k0) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: w */
    public AbstractC7784c m41601w() {
        return this.f37585W;
    }

    /* JADX INFO: renamed from: x */
    public C7783b m41602x() {
        return this.f37590a0;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: h */
    public View mo40275h() {
        return this.f37591b;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: i */
    public float mo40276i() {
        return this.f37624u;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: l */
    public Handler mo40279l() {
        return this.f37577O;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: g */
    public int mo40274g() {
        return (int) (C7867b.m42392b().m42393a() * 155.0f);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: c */
    public void mo16556c(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: c */
    public void mo40266c(int i10) {
        Runnable runnable;
        Handler handler = this.f37601g;
        if (handler == null || (runnable = this.f37606i0) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f37601g.postDelayed(this.f37606i0, i10);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: c */
    public void mo40265c() {
        Runnable runnable;
        Handler handler = this.f37601g;
        if (handler == null || (runnable = this.f37606i0) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: c */
    public void mo40267c(Message message) {
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41735b(3);
        }
        C7781c c7781c = this.f37620q;
        if (c7781c != null) {
            c7781c.m41811a(C3594R.drawable.wn_reroute, C7865a.m42379b(this.f37589a, this.f37566D.m42278Z()));
        }
        C7699b.m41013m().m41014A().m42140e();
    }

    /* JADX INFO: renamed from: f */
    public void m41599f(int i10) {
        Handler handler;
        if (i10 != 1 || (handler = this.f37601g) == null) {
            if (i10 == 0) {
                this.f37580R = i10;
                return;
            }
            return;
        }
        this.f37580R = i10;
        Runnable runnable = this.f37579Q;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        k kVar = new k();
        this.f37579Q = kVar;
        this.f37601g.postDelayed(kVar, 4000L);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: f */
    public int mo40273f() {
        return (int) (C7867b.m42392b().m42393a() * 30.0f);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: d */
    public boolean mo40270d() {
        return this.f37591b == null || this.f37589a == null;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: d */
    public void mo40268d(int i10) {
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41726a(i10);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: d */
    public void mo16557d(Bundle bundle) {
        double dDoubleValue = 0.0d;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        try {
            this.f37624u = bundle.getFloat("curSpeed");
            float f11 = bundle.getInt("AddDist") / 1000.0f;
            this.f37614m0 = bundle.getInt("AddDist");
            dDoubleValue = new BigDecimal(f11).setScale(1, 4).doubleValue();
            f10 = bundle.getInt("RouteDist") / 1000.0f;
            float f12 = bundle.getFloat("calorie");
            C7799a.m42017b("walk cal:" + f12 + "or:" + bundle.getFloat("calorie"));
            new BigDecimal((double) f12).setScale(1, 4).doubleValue();
        } catch (Exception e10) {
            C7799a.m42017b("exception" + e10.getMessage());
        }
        this.f37625v = dDoubleValue / ((double) f10);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: e */
    public void mo40271e() {
        WalkNaviDisplayOption walkNaviDisplayOptionM41022I;
        Activity activity;
        Runnable runnable;
        this.f37575M = true;
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41743o();
        }
        C7825i.m42146b().m42154d();
        Handler handler = this.f37577O;
        if (handler != null && (runnable = this.f37581S) != null) {
            handler.removeCallbacks(runnable);
        }
        DialogC7780b dialogC7780b = this.f37595d;
        if (dialogC7780b != null && dialogC7780b.isShowing() && (activity = this.f37589a) != null && !activity.isFinishing()) {
            this.f37595d.dismiss();
        }
        C7756c.m41499a();
        View view = this.f37591b;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                int i10 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (i10 >= viewGroup.getChildCount()) {
                        break;
                    }
                    viewGroup.removeView(viewGroup.getChildAt(i10));
                    i10++;
                }
            }
            this.f37591b = null;
        }
        Activity activity2 = this.f37589a;
        if (activity2 != null && !activity2.isFinishing() && ((walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I()) == null || !walkNaviDisplayOptionM41022I.isIsRunInFragment())) {
            this.f37589a.finish();
        }
        C7699b.m41013m().m41074a0();
        this.f37589a = null;
        ArEngineHelper.m41871a().m41884g();
        ArEngineHelper.m41871a().m41883f();
        m41586J();
    }

    /* JADX INFO: renamed from: e */
    public void m41598e(int i10) {
        Runnable runnable = this.f37610k0;
        if (runnable != null) {
            runnable.run();
        }
        n nVar = new n();
        this.f37610k0 = nVar;
        this.f37601g.postDelayed(nVar, i10);
    }

    /* JADX INFO: renamed from: b */
    public void m41596b(boolean z10) {
        ImageView imageView = this.f37600f0;
        if (imageView == null) {
            return;
        }
        if (z10) {
            AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getBackground();
            animationDrawable.start();
            this.f37601g.postDelayed(new d(animationDrawable), 1800L);
            this.f37600f0.setVisibility(0);
            return;
        }
        ((AnimationDrawable) imageView.getBackground()).stop();
        this.f37600f0.setVisibility(8);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: e */
    public void mo40272e(Message message) {
        if (C7699b.m41013m().m41116r().m41973s()) {
            C7699b.m41013m().m41070a(true, false);
            if (WorkModeConfig.m41893b().m41902f()) {
                return;
            }
            C7699b.m41013m().m41102g0();
            return;
        }
        m41587O();
        if (C7699b.m41013m().m41022I() == null || C7699b.m41013m().m41022I().isShowDialogWithExitNavi()) {
            m41578s();
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: b */
    public void mo40262b() {
        Runnable runnable;
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41674d();
        }
        Handler handler = this.f37601g;
        if (handler == null || (runnable = this.f37604h0) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f37601g.postDelayed(this.f37604h0, 20000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m41559b(String str) {
        GuideContainerLinearLayout guideContainerLinearLayout;
        Runnable runnable;
        try {
            Handler handler = this.f37577O;
            if (handler != null && (runnable = this.f37581S) != null) {
                handler.removeCallbacks(runnable);
            }
            GuideContainerLinearLayout guideContainerLinearLayout2 = this.f37617o;
            if (guideContainerLinearLayout2 != null) {
                guideContainerLinearLayout2.setVisibility(0);
            }
            C7831a.m42177a().m42180a("FootNaviPG.segment");
            C7756c.m41501a(EnumC7755b.GUIDING_TO_SEGMENTBROWSE);
            C7699b.m41013m().m41110k().run("强诱导转到分段");
            C7699b.m41013m().m41116r().m41975u();
            this.f37607j.removeAllViews();
            if (this.f37611l == null) {
                C7767c c7767c = this.f37593c;
                if (c7767c != null) {
                    c7767c.m41737c(false);
                }
                int iM41512g = C7756c.m41512g();
                if (str.equals("next")) {
                    C7799a.m42019c("chang view", "next");
                    C7756c.m41505c(iM41512g + 1);
                } else if (str.equals("last")) {
                    C7799a.m42019c("chang view", "last");
                    C7756c.m41505c(iM41512g - 1);
                }
                GuideContainerLinearLayout guideContainerLinearLayout3 = this.f37617o;
                if (guideContainerLinearLayout3 != null) {
                    this.f37607j.addView(guideContainerLinearLayout3);
                }
                C7777g c7777g = new C7777g(this.f37589a, this);
                this.f37609k = c7777g;
                c7777g.m41790a(this.f37612l0);
                if (this.f37609k == null || (guideContainerLinearLayout = this.f37617o) == null) {
                    return;
                }
                guideContainerLinearLayout.removeAllViews();
                this.f37617o.addView(this.f37609k);
                return;
            }
            throw null;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: a */
    public void mo16553a(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40259a(String str) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: a */
    public void mo16554a(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public RelativeLayout m41590a(C7783b.n nVar) {
        return this.f37590a0.m41865a(nVar);
    }

    /* JADX INFO: renamed from: a */
    private void m41554a(int i10, boolean z10) {
        if (this.f37607j != null) {
            if (WorkModeConfig.m41893b().m41900d()) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, m41581y());
                layoutParams.addRule(3, C3594R.id.walk_navi_youdao_inner_empty_top);
                this.f37607j.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, m41581y() + m41550a((Context) this.f37589a));
                layoutParams2.addRule(3, C3594R.id.walk_navi_youdao_inner_empty_top);
                this.f37629z.setLayoutParams(layoutParams2);
                this.f37607j.setBackgroundResource(C3594R.drawable.wsdk_newar_guide_bg);
            } else {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, m41582z());
                layoutParams3.addRule(3, C3594R.id.walk_navi_youdao_inner_empty_top);
                this.f37607j.setLayoutParams(layoutParams3);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, m41582z() + m41550a((Context) this.f37589a));
                layoutParams4.addRule(3, C3594R.id.walk_navi_youdao_inner_empty_top);
                this.f37629z.setLayoutParams(layoutParams4);
                this.f37629z.setBackgroundColor(0);
                this.f37607j.setPadding(0, 0, 0, 0);
                this.f37607j.setBackgroundResource(C3594R.drawable.wsdk_guide_bar_bg);
            }
        }
        if (this.f37615n != null) {
            boolean zM41900d = WorkModeConfig.m41893b().m41900d();
            GuideContainerLinearLayout guideContainerLinearLayout = this.f37615n;
            if (zM41900d) {
                guideContainerLinearLayout.setVisibility(8);
            } else {
                guideContainerLinearLayout.setVisibility(0);
            }
        }
        GuideContainerLinearLayout guideContainerLinearLayout2 = this.f37617o;
        if (guideContainerLinearLayout2 != null) {
            guideContainerLinearLayout2.setVisibility(8);
        }
        this.f37565C.m41664c();
        C7699b.m41013m().m41028O();
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41727a(i10, z10);
            if (WorkModeConfig.m41893b().m41900d()) {
                this.f37593c.m41742m();
            }
        }
        C7783b c7783b = this.f37590a0;
        if (c7783b != null) {
            c7783b.m41868b(i10);
        }
        m41547T();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: b */
    public void mo16555b(Bundle bundle) {
        if (bundle.getInt("updatetype") == C7815e.f38089b) {
            int i10 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist);
            m41591a(i10, bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime));
            C7825i.m42146b().m42152b(i10);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: b */
    public void mo40264b(Message message) {
        C7831a.m42177a().m42180a("FootNaviPG.farAway");
        this.f37607j.removeAllViews();
        C7756c.m41499a();
        C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
        C7781c c7781c = this.f37620q;
        if (c7781c != null) {
            c7781c.m41811a(C3594R.drawable.wn_faraway_route_blue, C7865a.m42379b(this.f37589a, this.f37566D.m42295p()));
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a
    /* JADX INFO: renamed from: b */
    public void mo40263b(int i10) {
        m41579u();
    }

    /* JADX INFO: renamed from: a */
    public static int m41550a(Context context) {
        Resources resources;
        int identifier;
        if (context != null && (identifier = (resources = context.getResources()).getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE)) > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private void m41555a(Activity activity) {
        BaiduMap map;
        C7878c c7878cM41117s = C7699b.m41013m().m41117s();
        if (c7878cM41117s == null || c7878cM41117s.m42441e() == null || (map = c7878cM41117s.m42441e().getMap()) == null) {
            return;
        }
        map.setOnBaseIndoorMapListener(new a());
    }

    /* JADX INFO: renamed from: a */
    public void m41594a(boolean z10, int i10) {
        Exception exc;
        String strM42379b;
        C7759b c7759b;
        Activity activity;
        System.out.println("WalkUIController showQuitDialog");
        try {
            Activity activity2 = this.f37589a;
            try {
                if (activity2 != null && !activity2.isFinishing()) {
                    WalkNaviDisplayOption walkNaviDisplayOptionM41022I = C7699b.m41013m().m41022I();
                    if (walkNaviDisplayOptionM41022I != null) {
                        try {
                            if (!walkNaviDisplayOptionM41022I.getShowExitDialogEnable()) {
                                mo40271e();
                                return;
                            }
                        } catch (Exception e10) {
                            exc = e10;
                        }
                    }
                    DialogC7780b dialogC7780bM41810d = new DialogC7780b(this.f37589a).m41804a(true).m41810d(C7865a.m42379b(this.f37589a, this.f37566D.m42271S()));
                    int i11 = C7763b.f37668a;
                    Activity activity3 = this.f37589a;
                    if (i11 == 2) {
                        strM42379b = C7865a.m42379b(activity3, this.f37566D.m42289j());
                    } else {
                        strM42379b = C7865a.m42379b(activity3, i10);
                    }
                    this.f37595d = dialogC7780bM41810d.m41803a(strM42379b).m41808c(C7865a.m42379b(this.f37589a, this.f37566D.m42267O())).m41809d().m41805b(new c()).m41806b(C7865a.m42379b(this.f37589a, this.f37566D.m42288i())).m41802a(new b());
                    if (z10) {
                        c7759b = this;
                        y yVar = c7759b.new y(6000L, 1000L, this.f37589a, this.f37595d);
                        c7759b.f37605i = yVar;
                        yVar.start();
                    } else {
                        c7759b = this;
                    }
                    if (c7759b.f37595d.isShowing() || (activity = c7759b.f37589a) == null || activity.isFinishing()) {
                        return;
                    }
                    c7759b.f37595d.show();
                    return;
                }
                C7831a.m42177a().m42180a("FootNaviPG.exitNavi");
                m41586J();
                return;
            } catch (Exception e11) {
                e = e11;
                exc = e;
            }
        } catch (Exception e12) {
            e = e12;
        }
        exc = e;
        exc.printStackTrace();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40258a(InterfaceC7765a interfaceC7765a) {
        this.f37599f = interfaceC7765a;
    }

    /* JADX INFO: renamed from: a */
    public void m41592a(IWNaviStatusListener iWNaviStatusListener) {
        this.f37621r = iWNaviStatusListener;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40260a(boolean z10) {
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41737c(z10);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    /* JADX INFO: renamed from: a */
    public void mo16550a(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public void m41593a(RouteGuideKind routeGuideKind) {
        if (C7715g.m41268a().mo41194a(routeGuideKind)) {
            C7715g.m41268a().mo41195b();
        }
        if (C7715g.m41268a().mo41196b(routeGuideKind)) {
            C7715g.m41268a().mo41199e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41591a(int i10, int i11) {
        C7864o.m42364b().m42366a(i11, i10, this.f37566D.m42303x());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C7865a.m42379b(this.f37589a, this.f37566D.m42263K()) + ": ");
        sb2.append(C7864o.m42364b().m42367c());
        sb2.append(" ");
        sb2.append(C7864o.m42364b().m42368d());
        C7767c c7767c = this.f37593c;
        if (c7767c != null && c7767c.m41740j() != null) {
            this.f37593c.m41740j().setText(sb2.toString());
        }
        this.f37590a0.m41867a(i10);
        this.f37590a0.m41869d().setText(sb2.toString());
        this.f37590a0.m41870e().setText(sb2.toString());
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: a */
    public void mo40256a(Message message) {
        C7831a.m42177a().m42180a("FootNaviPG.reRoute");
        if (!this.f37603h) {
            C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED);
        }
        m41548U();
        C7767c c7767c = this.f37593c;
        if (c7767c != null) {
            c7767c.m41735b(4);
        }
        C7779a c7779a = this.f37564B;
        if (c7779a != null) {
            c7779a.m41796a(C7865a.m42379b(this.f37589a, this.f37566D.m42280a0()));
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    /* JADX INFO: renamed from: a */
    public void mo16549a() {
        m41569g(1);
    }
}
