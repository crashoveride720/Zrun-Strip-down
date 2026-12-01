package com.baidu.platform.comapi.bikenavi.p172ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.bikenavi.adapter.IBNaviStatusListener;
import com.baidu.mapapi.bikenavi.model.BikeNaviDisplayOption;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.platform.comapi.bikenavi.widget.C7585b;
import com.baidu.platform.comapi.bikenavi.widget.ViewOnClickListenerC7584a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.p197i.EnumC7755b;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7763b;
import com.baidu.platform.comapi.walknavi.p199k.p202f.InterfaceC7765a;
import com.baidu.platform.comapi.walknavi.p199k.p203g.C7768a;
import com.baidu.platform.comapi.walknavi.widget.DialogC7780b;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p214h.C7810b;
import com.baidu.platform.comapi.wnplatform.p215i.C7814d;
import com.baidu.platform.comapi.wnplatform.p215i.C7815e;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c;
import com.baidu.platform.comapi.wnplatform.p220m.C7831a;
import com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b;
import com.baidu.platform.comapi.wnplatform.p223p.C7856g;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7867b;
import com.baidu.platform.comapi.wnplatform.walkmap.InterfaceC7877b;
import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.voicelib.llm.LlmConfig;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes3.dex */
public class BikeUiController extends AbstractC7847b {

    /* JADX INFO: renamed from: a */
    private View f36425a;

    /* JADX INFO: renamed from: b */
    private Activity f36426b;

    /* JADX INFO: renamed from: c */
    private ViewOnClickListenerC7584a f36427c;

    /* JADX INFO: renamed from: d */
    private C7585b f36428d;

    /* JADX INFO: renamed from: e */
    private DialogC7780b f36429e;

    /* JADX INFO: renamed from: f */
    private DialogC7780b f36430f;

    /* JADX INFO: renamed from: h */
    private boolean f36432h;

    /* JADX INFO: renamed from: j */
    private long f36434j;

    /* JADX INFO: renamed from: k */
    private boolean f36435k;

    /* JADX INFO: renamed from: l */
    private double f36436l;

    /* JADX INFO: renamed from: m */
    private Bitmap f36437m;

    /* JADX INFO: renamed from: n */
    private BitmapDescriptor f36438n;

    /* JADX INFO: renamed from: o */
    private final BikeUiRes f36439o;

    /* JADX INFO: renamed from: p */
    private boolean f36440p;

    /* JADX INFO: renamed from: q */
    LatLng f36441q;

    /* JADX INFO: renamed from: g */
    private InterfaceC7765a f36431g = null;

    /* JADX INFO: renamed from: i */
    private IBNaviStatusListener f36433i = null;

    /* JADX INFO: renamed from: r */
    private Handler f36442r = new Handler();

    /* JADX INFO: renamed from: s */
    private Runnable f36443s = new Runnable() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.1
        @Override // java.lang.Runnable
        public void run() {
            if (C7699b.m41013m().m41116r().m41972r()) {
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR);
            }
        }
    };

    /* JADX INFO: renamed from: t */
    final Runnable f36444t = new Runnable() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.2
        @Override // java.lang.Runnable
        public void run() {
        }
    };

    /* JADX INFO: renamed from: u */
    final Runnable f36445u = new Runnable() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.3
        @Override // java.lang.Runnable
        public void run() {
            BikeUiController bikeUiController = BikeUiController.this;
            bikeUiController.m40261a(true, bikeUiController.f36439o.m42256D());
        }
    };

    /* JADX INFO: renamed from: v */
    private int f36446v = -1;

    /* JADX INFO: renamed from: w */
    private DialogTimer f36447w = null;

    /* JADX INFO: renamed from: x */
    private InterfaceC7877b f36448x = new InterfaceC7877b() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.9
    };

    public class DialogTimer extends CountDownTimer {

        /* JADX INFO: renamed from: a */
        Activity f36458a;

        /* JADX INFO: renamed from: b */
        DialogC7780b f36459b;

        public DialogTimer(long j10, long j11, Activity activity, DialogC7780b dialogC7780b) {
            super(j10, j11);
            this.f36458a = activity;
            this.f36459b = dialogC7780b;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            BikeUiController.this.mo40271e();
            Activity activity = this.f36458a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.f36459b.dismiss();
        }

        @Override // android.os.CountDownTimer
        @SuppressLint({"SetTextI18n"})
        public void onTick(long j10) {
            DialogC7780b dialogC7780b = this.f36459b;
            if (dialogC7780b != null) {
                ((Button) dialogC7780b.m41801a()).setText(C7865a.m42379b(this.f36458a, BikeUiController.this.f36439o.m42267O()) + "(" + ((j10 / 1000) - 1) + ")");
            }
        }
    }

    public BikeUiController(Activity activity) {
        this.f36426b = activity;
        EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
        BikeUiRes bikeUiRes = new BikeUiRes(activity.getApplicationContext(), engineOptionsM41106i == null ? MapLanguage.CHINESE : engineOptionsM41106i.getLanguageType());
        this.f36439o = bikeUiRes;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C7865a.m42388e(), bikeUiRes.m42266N());
        this.f36437m = bitmapDecodeResource;
        this.f36438n = BitmapDescriptorFactory.fromBitmap(bitmapDecodeResource);
        this.f36425a = C7865a.m42372a(activity, C3594R.layout.wsdk_layout_bikenavi_ui_layout, null);
        m40236F();
        m40240K();
        m40253E();
        this.f36435k = true;
    }

    /* JADX INFO: renamed from: B */
    private void m40234B() {
        C7699b.m41013m().m41014A().m42132a(this);
        C7699b.m41013m().m41123y().m42077a((InterfaceC7811a) this);
        C7699b.m41013m().m41123y().m42079a((InterfaceC7813c) this);
        C7699b.m41013m().m41114p().m42001a(this);
    }

    /* JADX INFO: renamed from: C */
    private void m40235C() {
        Bitmap bitmap = this.f36437m;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f36437m.recycle();
            this.f36437m = null;
        }
        BitmapDescriptor bitmapDescriptor = this.f36438n;
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
            this.f36438n = null;
        }
    }

    /* JADX INFO: renamed from: F */
    private void m40236F() {
        if (C7699b.m41013m().m41117s().m42445i()) {
            C7699b.m41013m().m41117s().m42441e().getMap().addOverlay(new MarkerOptions().position(m40248w()).icon(this.f36438n).zIndex(9).draggable(false));
        }
        this.f36427c = new ViewOnClickListenerC7584a(this.f36426b, this, this.f36425a, this.f36439o);
        this.f36428d = new C7585b(this.f36426b, this, this.f36425a, this.f36439o);
        mo40255a(this.f36426b, C7699b.m41013m().m41117s().m42441e(), 70, 0, 0, mo40277j() + 60);
    }

    /* JADX INFO: renamed from: H */
    private void m40237H() {
        try {
            if (this.f36430f == null) {
                DialogC7780b dialogC7780bM41805b = new DialogC7780b(this.f36426b).m41810d(C7865a.m42379b(this.f36426b, this.f36439o.m42271S())).m41803a(C7865a.m42379b(this.f36426b, this.f36439o.m42304y())).m41806b(C7865a.m42379b(this.f36426b, this.f36439o.m42265M())).m41807c().m41802a(new DialogC7780b.c() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.7
                    @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
                    /* JADX INFO: renamed from: a */
                    public void mo40288a() {
                        try {
                            BikeUiController.this.f36426b.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        } catch (Exception unused) {
                            C7768a.m41751a(BikeUiController.this.f36426b, C7865a.m42379b(BikeUiController.this.f36426b, BikeUiController.this.f36439o.m42301v()));
                        }
                    }
                }).m41808c(C7865a.m42379b(this.f36426b, this.f36439o.m42288i())).m41805b(new DialogC7780b.c() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.6
                    @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
                    /* JADX INFO: renamed from: a */
                    public void mo40288a() {
                        BikeUiController.this.m40250z();
                    }
                });
                this.f36430f = dialogC7780bM41805b;
                dialogC7780bM41805b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.8
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        BikeUiController.this.m40250z();
                    }
                });
            }
            Activity activity = this.f36426b;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.f36430f.show();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: I */
    private void m40238I() {
        this.f36434j = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: J */
    private void m40239J() {
        C7699b.m41013m().m41014A().m42138b(this);
        C7699b.m41013m().m41123y().m42080b((InterfaceC7811a) this);
        C7699b.m41013m().m41123y().m42082b((InterfaceC7813c) this);
        C7699b.m41013m().m41114p().m42005b(this);
    }

    /* JADX INFO: renamed from: K */
    private void m40240K() {
        int iM41957j = C7699b.m41013m().m41116r().m41957j();
        C7799a.m42019c("yang10", "all size:" + iM41957j);
        if (iM41957j > 2) {
            int i10 = iM41957j - 2;
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            C7699b.m41013m().m41116r().m41935b(iArr, iArr2, iArr3);
            C7810b.m42059a().m42061a(this.f36426b, iArr, iArr2, iArr3);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m40245t() {
        if (this.f36432h) {
            return;
        }
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if (bikeNaviDisplayOptionM41089d == null || bikeNaviDisplayOptionM41089d.getShowDialogEnable()) {
            if (C7699b.m41013m().m41114p().m42010d()) {
                m40246u();
            } else {
                m40237H();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private void m40246u() {
        Activity activity;
        if (this.f36430f == null || (activity = this.f36426b) == null || activity.isFinishing()) {
            return;
        }
        if (this.f36430f.isShowing()) {
            this.f36430f.dismiss();
        }
        this.f36430f = null;
    }

    /* JADX INFO: renamed from: v */
    private void m40247v() {
        int i10 = (int) (this.f36436l * 100.0d);
        int i11 = 3;
        if (i10 >= 0 && i10 < 30) {
            C7831a.m42177a().m42178a(MapBundleKey.OfflineMapKey.OFFLINE_RATION, 0);
        } else if (i10 >= 30 && i10 < 50) {
            C7831a.m42177a().m42178a(MapBundleKey.OfflineMapKey.OFFLINE_RATION, 1);
        } else if (i10 >= 50 && i10 < 80) {
            C7831a.m42177a().m42178a(MapBundleKey.OfflineMapKey.OFFLINE_RATION, 2);
        } else if (i10 >= 80 && i10 <= 100) {
            C7831a.m42177a().m42178a(MapBundleKey.OfflineMapKey.OFFLINE_RATION, 3);
        }
        C7831a.m42177a().m42180a("BikeNaviPG.realDisAndTotalDisRatio");
        int i12 = this.f36446v;
        if (i12 >= 0 && i12 <= 1000) {
            i11 = 0;
        } else if (i12 > 1000 && i12 <= 3000) {
            i11 = 1;
        } else if (i12 > 3000 && i12 <= 5000) {
            i11 = 2;
        } else if (i12 <= 5000 || i12 > 10000) {
            if (i12 > 10000 && i12 <= 20000) {
                i11 = 4;
            } else if (i12 > 20000 && i12 <= 30000) {
                i11 = 5;
            } else if (i12 <= 30000 || i12 > 50000) {
                i11 = i12 > 50000 ? 7 : -1;
            } else {
                i11 = 6;
            }
        }
        C7831a.m42177a().m42178a("distance", i11);
        C7831a.m42177a().m42180a("BikeNaviPG.navDistance");
    }

    /* JADX INFO: renamed from: w */
    private LatLng m40248w() {
        if (this.f36441q == null) {
            this.f36441q = C7699b.m41013m().m41016C();
        }
        return this.f36441q;
    }

    /* JADX INFO: renamed from: y */
    private void m40249y() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m40250z() {
        C7756c.m41499a();
        Activity activity = this.f36426b;
        if (activity != null) {
            C7768a.m41751a(activity, C7865a.m42379b(activity, this.f36439o.m42273U()));
        }
    }

    /* JADX INFO: renamed from: A */
    public void m40251A() {
        C7799a.m42019c("yang13", "call quitNavWhenConfirm:" + this.f36431g);
        InterfaceC7765a interfaceC7765a = this.f36431g;
        if (interfaceC7765a != null) {
            interfaceC7765a.mo41077b();
            this.f36431g = null;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m40252D() {
        Runnable runnable;
        Handler handler = this.f36442r;
        if (handler == null || (runnable = this.f36444t) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: E */
    public void m40253E() {
        if (WorkModeConfig.m41893b().m41904h()) {
            C7699b.m41013m().m41117s().m42441e().showScaleControl(true);
            C7699b.m41013m().m41117s().m42441e().showZoomControls(false);
            C7699b.m41013m().m41117s().m42441e().getMap().getUiSettings().setAllGesturesEnabled(true);
            mo40255a(this.f36426b, C7699b.m41013m().m41117s().m42441e(), 60, 0, 0, 75);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m40254G() {
        C7831a.m42177a().m42180a("FootNaviAutoComplete");
        ViewOnClickListenerC7584a viewOnClickListenerC7584a = this.f36427c;
        if (viewOnClickListenerC7584a != null) {
            viewOnClickListenerC7584a.m41674d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40261a(boolean z10, int i10) {
        BikeUiController bikeUiController;
        Activity activity;
        try {
            Activity activity2 = this.f36426b;
            try {
                if (activity2 == null || activity2.isFinishing()) {
                    C7831a.m42177a().m42180a("BikeNaviPG.exitNavi");
                    m40251A();
                    return;
                }
                BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
                if (bikeNaviDisplayOptionM41089d != null && !bikeNaviDisplayOptionM41089d.getShowExitDialogEnable()) {
                    mo40271e();
                    return;
                }
                DialogC7780b dialogC7780bM41810d = new DialogC7780b(this.f36426b).m41804a(true).m41810d(C7865a.m42379b(this.f36426b, this.f36439o.m42271S()));
                int i11 = C7763b.f37668a;
                Activity activity3 = this.f36426b;
                this.f36429e = dialogC7780bM41810d.m41803a(i11 == 2 ? C7865a.m42379b(activity3, i10) : C7865a.m42379b(activity3, i10)).m41808c(C7865a.m42379b(this.f36426b, this.f36439o.m42267O())).m41809d().m41805b(new DialogC7780b.c() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.5
                    @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
                    /* JADX INFO: renamed from: a */
                    public void mo40288a() {
                        DialogTimer dialogTimer = BikeUiController.this.f36447w;
                        BikeUiController bikeUiController2 = BikeUiController.this;
                        if (dialogTimer == null) {
                            bikeUiController2.mo40271e();
                        } else {
                            bikeUiController2.f36447w.onFinish();
                            BikeUiController.this.f36447w.cancel();
                        }
                    }
                }).m41806b(C7865a.m42379b(this.f36426b, this.f36439o.m42288i())).m41802a(new DialogC7780b.c() { // from class: com.baidu.platform.comapi.bikenavi.ui.BikeUiController.4
                    @Override // com.baidu.platform.comapi.walknavi.widget.DialogC7780b.c
                    /* JADX INFO: renamed from: a */
                    public void mo40288a() {
                        if (BikeUiController.this.f36447w != null) {
                            BikeUiController.this.f36447w.cancel();
                        }
                    }
                });
                if (z10) {
                    bikeUiController = this;
                    DialogTimer dialogTimer = bikeUiController.new DialogTimer(7000L, 1000L, this.f36426b, this.f36429e);
                    bikeUiController.f36447w = dialogTimer;
                    dialogTimer.start();
                } else {
                    bikeUiController = this;
                }
                if (bikeUiController.f36429e.isShowing() || (activity = bikeUiController.f36426b) == null || activity.isFinishing()) {
                    return;
                }
                bikeUiController.f36429e.show();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: b */
    public void mo16555b(Bundle bundle) {
        if (bundle.getInt("updatetype") == C7815e.f38089b) {
            int i10 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist);
            int i11 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
            StringBuffer stringBuffer = new StringBuffer();
            MapLanguage mapLanguageM42303x = this.f36439o.m42303x();
            C7856g.m42322a(i10, mapLanguageM42303x, stringBuffer);
            this.f36427c.m40344a(stringBuffer.toString(), C7856g.m42320a(i11, mapLanguageM42303x));
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: c */
    public void mo40266c(int i10) {
        Runnable runnable;
        Handler handler = this.f36442r;
        if (handler == null || (runnable = this.f36443s) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f36442r.postDelayed(this.f36443s, i10);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: d */
    public void mo16557d(Bundle bundle) {
        try {
            double dDoubleValue = new BigDecimal((bundle.getFloat("curSpeed") * 3600.0f) / 1000.0f).setScale(1, 4).doubleValue();
            double dDoubleValue2 = new BigDecimal((bundle.getFloat("maxSpeed") * 3600.0f) / 1000.0f).setScale(1, 4).doubleValue();
            double dDoubleValue3 = new BigDecimal((bundle.getFloat("avgSpeed") * 3600.0f) / 1000.0f).setScale(1, 4).doubleValue();
            float f10 = bundle.getInt("AddDist") / 1000.0f;
            this.f36446v = bundle.getInt("AddDist");
            double dDoubleValue4 = new BigDecimal(f10).setScale(1, 4).doubleValue();
            double dDoubleValue5 = new BigDecimal(bundle.getInt("RouteDist") / 1000.0f).setScale(1, 4).doubleValue();
            this.f36427c.m40339a(new BigDecimal(bundle.getFloat("realDistance")).setScale(1, 4).doubleValue(), bundle.getLong("secTime"));
            float f11 = bundle.getFloat("calorie");
            C7799a.m42017b("bike cal:" + f11 + "or:" + bundle.getFloat("calorie"));
            double dDoubleValue6 = new BigDecimal((double) f11).setScale(1, 4).doubleValue();
            float f12 = bundle.getFloat("altidiff");
            float f13 = bundle.getFloat("altitude");
            this.f36436l = dDoubleValue4 / dDoubleValue5;
            this.f36427c.m40338a(dDoubleValue, dDoubleValue3, dDoubleValue2);
            this.f36427c.m40340a((float) dDoubleValue6, f12, f13);
        } catch (Exception unused) {
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: e */
    public void mo16558e(Bundle bundle) {
        int i10 = bundle.getInt("simpleUpdateType");
        if (i10 == 0 || i10 == 3 || !bundle.containsKey("maneuverKind") || !bundle.containsKey("nDistance2GP")) {
            return;
        }
        int i11 = bundle.getInt("maneuverKind");
        int iM40232a = BNavR.m40232a(C7814d.m42062a(RouteGuideKind.values()[i11]));
        int i12 = bundle.getInt("nDistance2GP");
        int i13 = ((i12 + 5) / 10) * 10;
        String string = bundle.getString("usGuideText");
        if (string == null) {
            string = "";
        }
        String strTrim = string.trim();
        if ("到达目的地".equals(strTrim) || "Arrived at destination".equals(strTrim)) {
            m40286s();
        }
        StringBuilder sb2 = new StringBuilder();
        if (i11 != 0) {
            C7799a.m42017b("update guidance type:" + i11 + "dis:" + i12);
            StringBuffer stringBuffer = new StringBuffer();
            C7856g.m42322a(i13, this.f36439o.m42303x(), stringBuffer);
            sb2.append(stringBuffer);
            int i14 = bundle.getInt("enSpliceType");
            if (i14 == 1) {
                sb2.append(C7865a.m42379b(this.f36426b, this.f36439o.m42302w()));
            } else if (i14 == 3) {
                sb2.append(C7865a.m42379b(this.f36426b, this.f36439o.m42281b()));
            }
            this.f36428d.m40355a(iM40232a, sb2.toString());
            this.f36428d.m40357e();
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: f */
    public int mo40273f() {
        return C7867b.m42392b().m42395d() - ((int) (C7867b.m42392b().m42393a() * 30.0f));
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: g */
    public int mo40274g() {
        return (int) (C7867b.m42392b().m42393a() * 45.0f);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: h */
    public View mo40275h() {
        return this.f36425a;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: i */
    public float mo40276i() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: j */
    public int mo40277j() {
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if (bikeNaviDisplayOptionM41089d == null || bikeNaviDisplayOptionM41089d.getCustomBottomView() == null) {
            return 0;
        }
        return bikeNaviDisplayOptionM41089d.getBottomViewHeight();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: k */
    public int mo40278k() {
        return 0;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: l */
    public Handler mo40279l() {
        return null;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: m */
    public int mo40280m() {
        return 0;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: n */
    public void mo40281n() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: o */
    public void mo40282o() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    public void onFinalEnd(Message message) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    public void onIndoorEnd(Message message) {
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
        m40249y();
        C7699b.m41013m().m41116r().m41931b();
        C7699b.m41013m().m41116r().m41979y();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: p */
    public void mo40283p() {
        this.f36432h = true;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: q */
    public void mo40284q() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: r */
    public void mo40285r() {
        this.f36432h = false;
        m40245t();
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        m40234B();
        m40238I();
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m40239J();
        Handler handler = this.f36442r;
        if (handler != null) {
            handler.removeCallbacks(this.f36444t);
            this.f36442r = null;
        }
        m40235C();
    }

    /* JADX INFO: renamed from: s */
    public void m40286s() {
        Runnable runnable;
        Handler handler = this.f36442r;
        if (handler == null || (runnable = this.f36445u) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f36442r.postDelayed(this.f36445u, 3000L);
    }

    /* JADX INFO: renamed from: x */
    public InterfaceC7765a m40287x() {
        return this.f36431g;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: c */
    public void mo40267c(Message message) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: c */
    public void mo16556c(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a
    /* JADX INFO: renamed from: f */
    public void mo16559f(Bundle bundle) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: c */
    public void mo40265c() {
        Runnable runnable;
        Handler handler = this.f36442r;
        if (handler == null || (runnable = this.f36443s) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: b */
    public void mo40262b() {
        Runnable runnable;
        ViewOnClickListenerC7584a viewOnClickListenerC7584a = this.f36427c;
        if (viewOnClickListenerC7584a != null) {
            viewOnClickListenerC7584a.m41674d();
        }
        Handler handler = this.f36442r;
        if (handler == null || (runnable = this.f36444t) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f36442r.postDelayed(this.f36444t, BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a
    /* JADX INFO: renamed from: b */
    public void mo40263b(int i10) {
        m40245t();
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: b */
    public void mo40264b(Message message) {
        C7831a.m42177a().m42180a("BikeNaviPG.farAway");
        C7799a.m42019c("yang13", "call onRouteFarAway");
        C7756c.m41499a();
        C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
        C7585b c7585b = this.f36428d;
        if (c7585b != null) {
            c7585b.m40355a(C3594R.drawable.bn_faraway_route_blue, C7865a.m42379b(this.f36426b, this.f36439o.m42282c()));
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: e */
    public void mo40272e(Message message) {
        m40254G();
        if (C7699b.m41013m().m41089d() == null || C7699b.m41013m().m41089d().getShowDialogWithExitNavi()) {
            m40286s();
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    /* JADX INFO: renamed from: a */
    public void mo16550a(int i10) {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: e */
    public void mo40271e() {
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d;
        this.f36440p = true;
        C7756c.m41499a();
        m40247v();
        View view = this.f36425a;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeAllViews();
            }
            this.f36425a = null;
        }
        Activity activity = this.f36426b;
        if (activity != null && !activity.isFinishing() && ((bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d()) == null || !bikeNaviDisplayOptionM41089d.isIsRunInFragment())) {
            this.f36426b.finish();
        }
        C7699b.m41013m().m41038Z();
        this.f36426b = null;
        m40251A();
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
    public void m40257a(IBNaviStatusListener iBNaviStatusListener) {
        this.f36433i = iBNaviStatusListener;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40260a(boolean z10) {
        ViewOnClickListenerC7584a viewOnClickListenerC7584a = this.f36427c;
        if (viewOnClickListenerC7584a != null) {
            viewOnClickListenerC7584a.m40347c(z10);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c
    /* JADX INFO: renamed from: a */
    public void mo40256a(Message message) {
        C7831a.m42177a().m42180a("BikeNaviPG.reRoute");
        C7799a.m42019c("yang13", "call onReRouteComplete");
        if (this.f36432h) {
            return;
        }
        C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40255a(Context context, View view, int i10, int i11, int i12, int i13) {
        super.mo40255a(context, view, i10, i11, i12, i13);
    }

    @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
    /* JADX INFO: renamed from: a */
    public void mo16549a() {
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: a */
    public void mo40258a(InterfaceC7765a interfaceC7765a) {
        this.f36431g = interfaceC7765a;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: d */
    public boolean mo40270d() {
        return this.f36425a == null || this.f36426b == null;
    }

    @Override // com.baidu.platform.comapi.wnplatform.p222o.AbstractC7847b
    /* JADX INFO: renamed from: d */
    public void mo40268d(int i10) {
        ViewOnClickListenerC7584a viewOnClickListenerC7584a = this.f36427c;
        if (viewOnClickListenerC7584a != null) {
            viewOnClickListenerC7584a.m40341a(i10);
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a
    /* JADX INFO: renamed from: d */
    public void mo40269d(Message message) {
        Activity activity = this.f36426b;
        if (activity == null || activity.isFinishing() || message.arg1 != 0) {
            return;
        }
        C7756c.m41501a(EnumC7755b.REFRESH_GUIDANCE);
        C7585b c7585b = this.f36428d;
        if (c7585b != null) {
            c7585b.m40355a(C3594R.drawable.bn_gps_blue, C7865a.m42379b(this.f36426b, this.f36439o.m42253A()));
            this.f36428d.m40358g();
        }
    }
}
