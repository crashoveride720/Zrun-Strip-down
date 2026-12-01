package com.baidu.navisdk.adapter.impl;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.adapter.IBNCruiserManager;
import com.baidu.navisdk.comapi.geolocate.InterfaceC4554b;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.cruiser.control.C4646a;
import com.baidu.navisdk.cruiser.prefer.C4648a;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.model.C4868b;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.statistic.C7390d;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comjni.map.basemap.C7561a;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4280a implements IBNCruiserManager {

    /* JADX INFO: renamed from: j */
    private static volatile C4280a f21050j;

    /* JADX INFO: renamed from: a */
    private Context f21051a;

    /* JADX INFO: renamed from: b */
    private IBNCruiserManager.ICruiserListener f21052b;

    /* JADX INFO: renamed from: g */
    C4646a f21057g;

    /* JADX INFO: renamed from: h */
    private C7390d f21058h;

    /* JADX INFO: renamed from: c */
    private boolean f21053c = false;

    /* JADX INFO: renamed from: d */
    private boolean f21054d = false;

    /* JADX INFO: renamed from: e */
    private boolean f21055e = true;

    /* JADX INFO: renamed from: f */
    private boolean f21056f = true;

    /* JADX INFO: renamed from: i */
    private final InterfaceC4554b f21059i = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.a$a */
    public class a implements InterfaceC4554b {

        /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.a$a$a, reason: collision with other inner class name */
        public class C21511a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f21061a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ boolean f21062b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21511a(String str, String str2, boolean z10, boolean z11) {
                super(str, str2);
                this.f21061a = z10;
                this.f21062b = z11;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                boolean z10 = this.f21061a;
                a aVar = a.this;
                if (!z10) {
                    if (C4280a.this.f21055e && C4280a.this.f21056f && C4280a.this.f21058h != null) {
                        C4280a.this.f21058h.f35439n++;
                    }
                    C4280a.this.f21055e = false;
                    C4280a.this.f21056f = false;
                    return null;
                }
                C4280a.this.f21055e = true;
                C4280a.this.f21056f = this.f21062b;
                if (C4280a.this.f21056f || C4280a.this.f21058h == null) {
                    return null;
                }
                C4280a.this.f21058h.f35439n++;
                return null;
            }
        }

        public a() {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onGpsStatusChange(boolean z10, boolean z11) {
            LogUtil.out("BNCruiserManager", "onGpsStatusChange: enabled " + z10 + ", available " + z11);
            C7418c.m39119a().mo18732a((AbstractC7421f) new C21511a("startRouteCruise-".concat(a.class.getSimpleName()), null, z10, z11), new C7420e(8, 0));
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
            C4280a.this.m18857e();
            C4280a.this.m18859a(c4906l, c4906l2);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18850b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("closeElectronEye", !C4648a.m20841g().m20845c());
        bundle.putBoolean("closeSafetyNote", !C4648a.m20841g().m20847e());
        bundle.putBoolean("closePlayRouteTraffic", !C4648a.m20841g().m20846d());
        BNRouteGuider.getInstance().SetCruiseSetting(bundle);
        C5232a.f25532j = 1;
        BNRouteGuider.getInstance().setLocateMode(1);
        C4906l c4906lM22016f = C4864a.m22006g().m22016f();
        if (c4906lM22016f != null) {
            C4906l c4906lM99643clone = c4906lM22016f.m99643clone();
            c4906lM99643clone.f23360c = LlmConfig.TEMPERATURE_MIN;
            c4906lM99643clone.f23364g = 0;
            m18859a((C4906l) null, c4906lM99643clone);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m18854c() {
        C7369k.m38753r().mo38670a(this.f21051a);
        C7369k.m38753r().m38692a(this.f21059i);
    }

    /* JADX INFO: renamed from: d */
    private void m18855d() {
        BNRouteGuider.getInstance().setVoiceMode(BNSettingManager.getVoiceMode());
        BNRouteGuider.getInstance().SetOtherCameraSpeak(BNSettingManager.isElecCameraSpeakEnable());
        BNRouteGuider.getInstance().SetOverspeedSpeak(BNSettingManager.isSpeedCameraSpeakEnable());
        BNRouteGuider.getInstance().SetStraightSpeak(BNSettingManager.isStraightDirectSpeakEnable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m18857e() {
        if (this.f21054d) {
            return;
        }
        LogUtil.out("BNCruiserManager", "startRouteCruise");
        this.f21054d = true;
        BNRouteGuider.getInstance().startRouteCruise();
        C4646a c4646a = this.f21057g;
        if (c4646a != null) {
            c4646a.m20833a(true);
            this.f21057g.m20834b();
        }
        C7390d c7390d = this.f21058h;
        if (c7390d != null) {
            c7390d.f35437l = SystemClock.elapsedRealtime();
        }
        IBNCruiserManager.ICruiserListener iCruiserListener = this.f21052b;
        if (iCruiserListener != null) {
            iCruiserListener.onCruiserStart();
            this.f21052b = null;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m18858f() {
        C7390d c7390d = this.f21058h;
        if (c7390d != null) {
            c7390d.f35438m = BNRouteGuider.getInstance().getCurrentRouteDrvieDistance();
            this.f21058h.mo20600b(0);
        }
        if (this.f21053c) {
            BNRouteGuider.getInstance().stopRouteCruise();
            C4290d.m18929d().m18933a(false);
            this.f21053c = false;
            this.f21054d = false;
            C4646a c4646a = this.f21057g;
            if (c4646a != null) {
                c4646a.m20833a(false);
            }
        }
        C4646a c4646a2 = this.f21057g;
        if (c4646a2 != null) {
            c4646a2.m20837d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18859a(C4906l c4906l, C4906l c4906l2) {
        if (c4906l2 == null || !c4906l2.m22381b() || c4906l == null || !c4906l.m22381b()) {
            return;
        }
        LogUtil.out("BNCruiserManager", "updateLocation");
        C7561a.m40187a(c4906l2.m22380a(C4868b.m22026b().m22027a() == 2));
        BNRouteGuider.getInstance().triggerGPSDataChange((int) (c4906l.f23359b * 100000.0d), (int) (c4906l.f23358a * 100000.0d), c4906l.f23360c, c4906l.f23362e, c4906l.f23363f, (float) c4906l.f23365h, c4906l.f23364g, c4906l.f23368k, c4906l.f23367j, 1, c4906l.f23372o, c4906l.m22379a());
        BNRouteGuider.getInstance().triggerStartLocationData((int) (c4906l.f23359b * 100000.0d), (int) (c4906l.f23358a * 100000.0d), (float) c4906l.f23365h, c4906l.f23360c, c4906l.f23362e, c4906l.f23363f, c4906l.f23361d, c4906l.f23368k, 0, c4906l.f23367j);
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getVehicleInfo(bundle);
        float f10 = (float) bundle.getDouble("vehicle_angle");
        int i10 = (int) (c4906l2.f23360c * 3.6f);
        if (LogUtil.LOGGABLE) {
            LogUtil.out("BNCruiserManager", "updateLocation: speed " + i10 + ", angle " + f10 + ", " + c4906l2);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNCruiserManager
    public boolean isCruiserStarted() {
        C4815i.m21698b().m21701a("isCruiserStarted");
        return this.f21053c;
    }

    @Override // com.baidu.navisdk.adapter.IBNCruiserManager
    public void startCruiser(Context context, IBNCruiserManager.ICruiserListener iCruiserListener) {
        C4815i.m21698b().m21701a("startCruiser");
        LogUtil.out("BNCruiserManager", "startCruiser");
        if (this.f21053c) {
            return;
        }
        this.f21051a = context;
        this.f21053c = true;
        C4290d.m18929d().m18933a(true);
        this.f21052b = iCruiserListener;
        C4646a c4646a = new C4646a(this.f21051a);
        this.f21057g = c4646a;
        c4646a.m20836c();
        C7390d c7390dM38969n = C7390d.m38969n();
        this.f21058h = c7390dM38969n;
        c7390dM38969n.f35436k = SystemClock.elapsedRealtime();
        m18850b();
        m18854c();
    }

    @Override // com.baidu.navisdk.adapter.IBNCruiserManager
    public void stopCruise() {
        C4815i.m21698b().m21701a("stopCruise");
        LogUtil.out("ImportantCruiseBug", "quitCruise map onResume");
        this.f21052b = null;
        m18858f();
        C7369k.m38753r().m38699b(this.f21059i);
        C7369k.m38753r().mo38676i();
        m18855d();
    }

    /* JADX INFO: renamed from: a */
    public static C4280a m18847a() {
        if (f21050j == null) {
            synchronized (C4280a.class) {
                try {
                    if (f21050j == null) {
                        f21050j = new C4280a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f21050j;
    }
}
