package com.baidu.navisdk.lightnavi.controller;

import android.app.Activity;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.baidu.navisdk.C6458t;
import com.baidu.navisdk.comapi.geolocate.AbstractC4553a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.lightnavi.listener.InterfaceC4848b;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.module.vmsr.C5381c;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7271j0;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.AbstractC7364f;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.statistic.C7396i;
import com.baidu.navisdk.util.statistic.C7401n;
import com.baidu.navisdk.util.statistic.LightNaviStatItem;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l */
/* JADX INFO: loaded from: classes2.dex */
public class C4845l {

    /* JADX INFO: renamed from: a */
    private volatile boolean f22841a;

    /* JADX INFO: renamed from: b */
    public boolean f22842b;

    /* JADX INFO: renamed from: c */
    private C4906l f22843c;

    /* JADX INFO: renamed from: d */
    private AbstractC7364f f22844d;

    /* JADX INFO: renamed from: g */
    private AbstractC7421f<String, String> f22847g;

    /* JADX INFO: renamed from: e */
    private ContentObserver f22845e = null;

    /* JADX INFO: renamed from: f */
    private InterfaceC4848b f22846f = null;

    /* JADX INFO: renamed from: h */
    private final AbstractC4553a f22848h = new b();

    /* JADX INFO: renamed from: i */
    HandlerC7426a f22849i = new f(this, "LightRouteGuideScene");

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (BNSettingManager.isShowJavaLog()) {
                TipTool.onCreateToastDialog(C4845l.this.m21879k(), "提示：丢星超过60秒重新添加系统Gps监听");
            }
            C4845l.this.f22842b = true;
            C7411b.m39083r().m39087a("8.3.6", null, null, null);
            SDKDebugFileUtil.get(SDKDebugFileUtil.NAVING_FLPLOC_FILENAME).add("lost Satellites more than 60s ReAddGpsLocation");
            C4845l.this.m21889h();
            C4845l.this.m21880a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l$b */
    public class b extends AbstractC4553a {

        /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l$b$a */
        public class a implements Runnable {
            public a(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                C4834a.getInstance().m21776n();
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l$b$b, reason: collision with other inner class name */
        public class RunnableC21515b implements Runnable {
            public RunnableC21515b(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                C4834a.getInstance().m21776n();
            }
        }

        public b() {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.AbstractC4553a, com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onGpsStatusChange(boolean z10, boolean z11) {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            enumC7268i.m38104a("From app: onGpsStatusChange enabled=" + z10 + ", available=" + z11);
            if (enumC7268i.m38114b()) {
                TipTool.onCreateToastDialog(C4845l.this.m21879k(), "来自应用: onGpsStatusChange enabled=" + z10 + ", available=" + z11);
                SDKDebugFileUtil.get(SDKDebugFileUtil.SYSLOC_FILENAME).add("From app: onGpsStatusChange enabled=" + z10 + ", available=" + z11);
            }
            C4834a.getInstance().m21762b(z10);
            C4845l.this.f22849i.post(new a(this));
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
            boolean z10;
            double d10;
            LightNaviStatItem.m38873s().m38879o();
            C4906l c4906l3 = c4906l2;
            C4845l.this.f22843c = c4906l3;
            if (c4906l == null) {
                z10 = false;
            } else {
                c4906l3 = c4906l;
                z10 = true;
            }
            if (SDKDebugFileUtil.getInstance().isShowCoreLog(2, 0, c4906l3.f23364g, null, null)) {
                d10 = 100000.0d;
                EnumC7268i.GPS.m38104a("sysloc=long:" + (c4906l3.f23359b * 100000.0d) + ", lati:" + (c4906l3.f23358a * 100000.0d) + ", speed:" + c4906l3.f23360c + ", direction:" + c4906l3.f23362e + ", accuracy:" + c4906l3.f23363f + ", bias:" + c4906l3.f23361d + ", locType:" + c4906l3.f23368k + ", satellitesNum:" + c4906l3.f23364g + ", isWgs84:" + z10);
            } else {
                d10 = 100000.0d;
            }
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightRouteGuideScene", "onWGS84LocationChange TYPE_LOC_GPS  longitude:" + c4906l3.f23359b + ", latitude:" + c4906l3.f23358a + " , type :" + c4906l3.f23368k + ", isWgs84:" + z10);
            }
            int i10 = c4906l3.f23368k;
            if (!z10) {
                if (C5044f.m23195c().f24119c.f24263K && i10 == 1) {
                    i10 = 2;
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("LightRouteGuideScene", "onWGS84LocationChange TYPE_LOC_GPS correct type" + c4906l3.f23368k);
                }
            }
            if (enumC7268i.m38114b()) {
                SDKDebugFileUtil.get(SDKDebugFileUtil.NAVING_SYSLOC_FILENAME).add("sysloc=long:" + (c4906l3.f23359b * d10) + ", lati:" + (c4906l3.f23358a * d10) + ", speed:" + c4906l3.f23360c + ", direction:" + c4906l3.f23362e + ", accuracy:" + c4906l3.f23363f + ", bias:" + c4906l3.f23361d + ", locType:" + c4906l3.f23368k + ", satellitesNum:" + c4906l3.f23364g + ", isWgs84:" + z10);
            }
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                BNRouteGuider.getInstance().triggerGPSDataChange((int) (c4906l3.f23359b * d10), (int) (c4906l3.f23358a * d10), c4906l3.f23360c, c4906l3.f23362e, c4906l3.f23363f, (float) c4906l3.f23365h, c4906l3.f23364g, i10, c4906l3.f23367j, z10 ? 1 : 2, c4906l3.f23372o, c4906l3.m22379a());
            }
            if (z10 && i10 == 1) {
                BNRouteGuider.getInstance().triggerStartLocationData((int) (c4906l3.f23359b * d10), (int) (c4906l3.f23358a * d10), (float) c4906l3.f23365h, c4906l3.f23360c, c4906l3.f23362e, c4906l3.f23363f, c4906l3.f23361d, i10, 0, c4906l3.f23367j);
            }
            C4834a.getInstance().m21756a(JNIGuidanceControl.getInstance().getCurAdjustedGPSSpeed());
            C5381c.m25823f().onLocationChange(c4906l);
            C4845l.this.f22849i.post(new RunnableC21515b(this));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l$c */
    public class c extends Handler {
        public c(C4845l c4845l) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l$d */
    public class d extends ContentObserver {
        public d(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            C4845l.this.m21882a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l$e */
    public class e implements Runnable {
        public e(C4845l c4845l) {
        }

        @Override // java.lang.Runnable
        public void run() {
            LogUtil.m37974e("LightRouteGuideScene", "--reset");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.l$f */
    public class f extends HandlerC7426a {
        public f(C4845l c4845l, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            super.onMessage(message);
        }
    }

    /* JADX INFO: renamed from: j */
    private Activity m21878j() {
        return C4839f.m21826n().m21833b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public Context m21879k() {
        return C4839f.m21826n().m21836c();
    }

    /* JADX INFO: renamed from: a */
    public void m21880a() {
        if (5 == C5232a.f25532j) {
            this.f22844d = C7359a.m38638j();
        }
        int i10 = C5232a.f25532j;
        if (1 == i10 || 6 == i10) {
            this.f22844d = C7361c.m38661l();
            C7411b.m39083r().m39087a("8.3.3", "1", null, null);
        }
        if (this.f22844d == null) {
            this.f22844d = C7361c.m38661l();
            C7411b.m39083r().m39087a("8.3.3", "1", null, null);
        }
        if (this.f22844d != null) {
            C7365g.m38703j().m38706a(this.f22844d);
            if (!C7369k.m38753r().f35143C) {
                C7369k.m38753r().m38770n();
            }
            if (this.f22844d.mo38670a(m21879k())) {
                C7418c.m39119a().mo18733a((AbstractCallableC7422g) m21887f(), false);
            } else {
                C7418c.m39119a().mo18733a((AbstractCallableC7422g) m21887f(), false);
                C7418c.m39119a().mo39124a(m21887f(), new C7420e(2, 0), 5000L);
            }
            this.f22844d.m38692a(this.f22848h);
        }
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4848b m21883b() {
        return this.f22846f;
    }

    /* JADX INFO: renamed from: c */
    public void m21884c() {
        this.f22841a = true;
        m21877a("9");
        C5232a.f25532j = 6;
        BNRouteGuider.getInstance().setLocateMode(1);
        BNRoutePlaner.getInstance().m20507j(C7365g.m38703j().m38707b());
        if (!C7369k.m38753r().f35143C) {
            C7369k.m38753r().m38770n();
        }
        BNRouteGuider.getInstance().startRouteGuide(true, 99);
        C7365g.m38703j().m38705a(m21879k());
        m21880a();
        C6458t.m31491c();
        C7396i.f35452b = SystemClock.elapsedRealtime();
        C7282p.m38198d().m38205b(200);
        if (!C4835b.m21777c().m21780a()) {
            C7401n.m39009d().m39014b(m21879k());
        }
        C5255k.f25693c = false;
        C4929a.m22560i().m22568a().f23568d = true;
        m21882a(false);
        m21885d();
    }

    /* JADX INFO: renamed from: d */
    public void m21885d() {
    }

    /* JADX INFO: renamed from: e */
    public boolean m21886e() {
        return this.f22841a;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC7421f<String, String> m21887f() {
        if (this.f22847g == null) {
            this.f22847g = new a("ReAddGpsLocationTask", null);
        }
        return this.f22847g;
    }

    /* JADX INFO: renamed from: g */
    public void m21888g() {
        C7271j0.m38152d().m38199a().post(new e(this));
        HandlerC7426a handlerC7426a = this.f22849i;
        if (handlerC7426a != null) {
            handlerC7426a.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m21889h() {
        AbstractC7364f abstractC7364f = this.f22844d;
        if (abstractC7364f != null) {
            abstractC7364f.m38699b(this.f22848h);
            this.f22844d.mo38676i();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m21890i() {
    }

    /* JADX INFO: renamed from: a */
    public void m21881a(int i10) {
        this.f22841a = false;
        C5232a.f25532j = 0;
        BNRouteGuider.getInstance().stopRouteGuide();
        C7282p.m38198d().m38205b(201);
        ProNaviStatItem.m38884L().mo20615l();
        if (i10 != 2) {
            C4929a.m22560i().m22571a(C4839f.m21826n().m21833b(), 1, false);
            C4929a.m22560i().f23673n = false;
            BNSettingManager.setQuitForExceptionInNaviMode(false);
        }
        m21889h();
        m21890i();
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) m21887f(), false);
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19966a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21877a(String str) {
        InterfaceC4848b interfaceC4848b = this.f22846f;
        if (interfaceC4848b != null) {
            interfaceC4848b.mo21846a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21882a(boolean z10) {
    }
}
