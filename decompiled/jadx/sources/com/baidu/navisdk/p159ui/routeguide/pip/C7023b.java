package com.baidu.navisdk.p159ui.routeguide.pip;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.util.Rational;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h;
import com.baidu.navisdk.module.pronavi.message.InterfaceC5241d;
import com.baidu.navisdk.module.pronavi.message.model.C5244c;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.roadcondition.C5260a;
import com.baidu.navisdk.module.roadcondition.InterfaceC5261b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.pip.config.C7026b;
import com.baidu.navisdk.p159ui.routeguide.pip.config.InterfaceC7025a;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.floatview.C5591a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7290t;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7023b extends AbstractC7022a implements InterfaceC5241d {

    /* JADX INFO: renamed from: A */
    private final BNMapObserver f34163A;

    /* JADX INFO: renamed from: a */
    private RGPipView f34164a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f34165b;

    /* JADX INFO: renamed from: c */
    private boolean f34166c;

    /* JADX INFO: renamed from: d */
    private Context f34167d;

    /* JADX INFO: renamed from: e */
    private float f34168e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4720h f34169f;

    /* JADX INFO: renamed from: g */
    private Bitmap f34170g;

    /* JADX INFO: renamed from: h */
    private boolean f34171h;

    /* JADX INFO: renamed from: i */
    private int f34172i;

    /* JADX INFO: renamed from: j */
    private boolean f34173j;

    /* JADX INFO: renamed from: k */
    private InterfaceC5261b f34174k;

    /* JADX INFO: renamed from: l */
    private C5260a.d f34175l;

    /* JADX INFO: renamed from: m */
    private boolean f34176m;

    /* JADX INFO: renamed from: n */
    private int f34177n;

    /* JADX INFO: renamed from: o */
    private int f34178o;

    /* JADX INFO: renamed from: p */
    private long f34179p;

    /* JADX INFO: renamed from: q */
    private boolean f34180q;

    /* JADX INFO: renamed from: s */
    private boolean f34182s;

    /* JADX INFO: renamed from: u */
    private final InterfaceC7025a f34184u;

    /* JADX INFO: renamed from: v */
    private InterfaceC7025a f34185v;

    /* JADX INFO: renamed from: w */
    private final AbstractRunnableC7425b f34186w;

    /* JADX INFO: renamed from: x */
    private boolean f34187x;

    /* JADX INFO: renamed from: y */
    private InterfaceC1017b0<C5586b> f34188y;

    /* JADX INFO: renamed from: z */
    private WeakReference<C5591a> f34189z;

    /* JADX INFO: renamed from: r */
    private int f34181r = 0;

    /* JADX INFO: renamed from: t */
    private boolean f34183t = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.b$a */
    public class a extends AbstractRunnableC7425b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (C7023b.this.f34181r >= 4) {
                return;
            }
            C7023b.m37379b(C7023b.this);
            if (C7023b.this.m37393o()) {
                return;
            }
            C7023b.this.m37391m();
            C7424a.m39134a(C7023b.this.f34186w, 1000L);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.b$b */
    public class b implements InterfaceC1017b0<C5586b> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("kpkkikkpk", "update simpleModeGuide data:" + c5586b);
            }
            C7023b.this.m37375a(c5586b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.b$c */
    public class c implements BNMapObserver {
        public c() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (i10 == 1 && i11 == 256) {
                C7023b.this.m37394p();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.b$d */
    public class d implements C5260a.d {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.b$d$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!BNavigatorLogic.f33983z0 || C7023b.this.f34164a == null) {
                    return;
                }
                C7023b.this.f34164a.m37371a(C7023b.this.f34174k.mo25037a());
            }
        }

        public d() {
        }

        @Override // com.baidu.navisdk.module.roadcondition.C5260a.d
        /* JADX INFO: renamed from: a */
        public void mo25040a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("kpkkikkpk", "loadRoadConditionDone: ");
            }
            if (BNavigatorLogic.f33983z0) {
                C7023b.this.f34165b.post(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.pip.b$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!BNavigatorLogic.f33983z0 || C7023b.this.f34164a == null) {
                return;
            }
            C7023b.this.f34164a.m37369a(C5254j.m24998g().m24999a());
        }
    }

    public C7023b() {
        C7026b c7026b = new C7026b();
        this.f34184u = c7026b;
        this.f34185v = c7026b;
        this.f34186w = new a("pip exp");
        this.f34187x = false;
        this.f34188y = new b();
        this.f34189z = null;
        this.f34163A = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37375a(C5586b c5586b) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("kpkkikkpk", "updatePanelData = " + c5586b);
        }
        if (c5586b == null || this.f34164a == null) {
            LogUtil.m37974e("kpkkikkpk", "updatePanelData --> guideData==null || mPipView == null");
            return;
        }
        switch (c5586b.m27237j()) {
            case 0:
            case 4:
            case 5:
                this.f34164a.m37372b();
                this.f34164a.setRemainDistStart(c5586b.m27220c());
                this.f34164a.setRemainDistEnd(c5586b.m27224d());
                this.f34164a.setTurnIconResource(c5586b.m27242n());
                this.f34164a.setSecondLineText(c5586b.m27241m());
                break;
            case 1:
            case 2:
                this.f34164a.m37368a();
                this.f34164a.setTurnIconResource(c5586b.m27242n());
                this.f34164a.setSingleText(c5586b.m27241m());
                break;
            case 3:
                this.f34164a.m37368a();
                this.f34164a.setTurnIconResource(c5586b.m27242n());
                this.f34164a.setSingleText(c5586b.m27235i() + c5586b.m27241m());
                break;
            case 6:
                this.f34164a.m37368a();
                this.f34164a.setTurnIcon(null);
                this.f34164a.setSingleText(c5586b.m27240l());
                break;
            case 7:
                this.f34164a.m37368a();
                this.f34164a.setTurnIcon(null);
                C5586b.a aVarM27210a = c5586b.m27210a();
                if (aVarM27210a != null) {
                    this.f34164a.setSingleText(aVarM27210a.m27248a() + aVarM27210a.m27250b());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: j */
    private synchronized void m37388j() {
        try {
            if (this.f34166c) {
                return;
            }
            if (this.f34185v == null) {
                this.f34185v = this.f34184u;
            }
            RGPipView rGPipView = new RGPipView(this.f34167d, this.f34185v);
            this.f34164a = rGPipView;
            this.f34165b.addView(rGPipView);
            this.f34166c = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m37389k() {
        C5591a c5591a;
        if (this.f34187x) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "bindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5591a = (C5591a) c5978bM34245v.mo25969c(C5591a.class)) == null) {
            return;
        }
        this.f34187x = true;
        this.f34189z = new WeakReference<>(c5591a);
        c5591a.m27287d().observeForever(this.f34188y);
    }

    /* JADX INFO: renamed from: l */
    private void m37390l() {
        C7008c c7008cM34236m;
        if (this.f34171h) {
            return;
        }
        C7411b.m39083r().mo21702a("3.x.8.1", this.f34172i + "");
        m37377a("enterPip");
        this.f34179p = System.currentTimeMillis();
        this.f34173j = false;
        this.f34171h = true;
        C6828x.m34987a().m35293g0();
        C6851a.m35113X1().m35159F().setVisibility(8);
        if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getCurrentState())) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        if (this.f34185v == null) {
            this.f34185v = this.f34184u;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("flip_car_logo_offset_y", this.f34185v.mo37412a(C6851a.m35113X1().m35144A()));
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_PIP, bundle);
        if (this.f34169f == null && (c7008cM34236m = C6784b.m34169g0().m34236m()) != null) {
            this.f34169f = c7008cM34236m.m37249e();
        }
        if (this.f34169f != null) {
            if (this.f34170g == null) {
                Drawable drawableCreateFromStream = null;
                try {
                    InputStream inputStreamOpen = C4665a.m20958c().m20959a().getAssets().open("car_icon_pip.png");
                    drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, null);
                    inputStreamOpen.close();
                } catch (IOException unused) {
                }
                if (drawableCreateFromStream != null) {
                    this.f34170g = ((BitmapDrawable) drawableCreateFromStream).getBitmap();
                }
            }
            Bitmap bitmap = this.f34170g;
            if (bitmap != null) {
                this.f34169f.mo21258a(bitmap);
            }
        }
        this.f34168e = BNMapController.getInstance().getDpiScale();
        BNMapController.getInstance().setDpiScale(this.f34185v.mo37420i());
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29104a(false);
            c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10001).m19126a();
        }
        C4338e.m19198E().m19233a(true);
        m37406g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m37391m() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "expand it");
        }
        try {
            Intent intent = new Intent(C4665a.m20958c().m20959a(), Class.forName("com.baidu.baidumaps.MapsActivity"));
            intent.setFlags(268566528);
            intent.putExtra("from_pip_arrived", true);
            C4665a.m20958c().m20959a().startActivity(intent);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m37392n() {
        return m37403d() && this.f34183t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public boolean m37393o() {
        int iMax = Math.max(BNMapController.getInstance().getScreenWidth(), BNMapController.getInstance().getScreenHeight());
        int iMin = Math.min(BNMapController.getInstance().getScreenWidth(), BNMapController.getInstance().getScreenHeight());
        boolean zM37378a = m37378a(iMax, iMin);
        return !zM37378a ? m37380b(iMax, iMin) : zM37378a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m37394p() {
        m37377a("map resize");
        if (this.f34180q && m37393o()) {
            m37400b();
            this.f34180q = false;
        } else {
            BNMapController.getInstance().setMapShowScreenRect(0, 0, BNMapController.getInstance().getScreenWidth(), BNMapController.getInstance().getScreenHeight() - ScreenUtil.getInstance().dip2px(45));
        }
    }

    /* JADX INFO: renamed from: q */
    private void m37395q() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "unBindVM: ");
        }
        WeakReference<C5591a> weakReference = this.f34189z;
        if (weakReference == null || !this.f34187x) {
            return;
        }
        this.f34187x = false;
        C5591a c5591a = weakReference.get();
        this.f34189z = null;
        if (c5591a != null) {
            c5591a.m27287d().removeObserver(this.f34188y);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m37396r() {
    }

    /* JADX INFO: renamed from: b */
    public void m37400b() {
        if (this.f34171h) {
            m37377a("exitPip");
            this.f34183t = false;
            this.f34171h = false;
            this.f34185v = this.f34184u;
            InterfaceC4720h interfaceC4720h = this.f34169f;
            if (interfaceC4720h != null) {
                interfaceC4720h.mo21260b();
            }
            if (this.f34168e != LlmConfig.TEMPERATURE_MIN) {
                BNMapController.getInstance().setDpiScale(this.f34168e);
            }
            this.f34168e = LlmConfig.TEMPERATURE_MIN;
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_PIP);
            if (this.f34176m) {
                this.f34176m = false;
            }
            m37402c();
            C6851a.m35113X1().m35159F().setVisibility(0);
            if (this.f34173j || this.f34182s) {
                return;
            }
            C7411b.m39083r().m39086a("3.x.8.3", this.f34172i + "", "1");
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f34179p) / 1000);
            C7411b.m39083r().mo21702a("3.x.8.4", iCurrentTimeMillis + "");
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37402c() {
        RGPipView rGPipView = this.f34164a;
        if (rGPipView != null) {
            rGPipView.setVisibility(8);
        }
        m37395q();
        BNMapController.getInstance().deleteObserver(this.f34163A);
        BNRouteGuider.getInstance().removeRGSubStatusListener(this);
        BNRouteGuider.getInstance().removeNaviListener(this);
    }

    /* JADX INFO: renamed from: e */
    public void m37404e() {
        boolean zIsScreenOn;
        if (C6784b.m34170h0()) {
            try {
                zIsScreenOn = ((PowerManager) this.f34167d.getSystemService("power")).isScreenOn();
            } catch (Exception unused) {
                zIsScreenOn = true;
            }
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("kpkkikkpk", "onBackground " + zIsScreenOn);
            }
            if (this.f34171h && zIsScreenOn) {
                C7411b.m39083r().mo21702a("3.x.8.2", this.f34172i + "");
                int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f34179p) / 1000);
                C7411b.m39083r().mo21702a("3.x.8.4", iCurrentTimeMillis + "");
                this.f34173j = true;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m37405f() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "onDestroy");
        }
        this.f34171h = false;
        if (this.f34168e != LlmConfig.TEMPERATURE_MIN) {
            BNMapController.getInstance().setDpiScale(this.f34168e);
        }
        m37402c();
    }

    /* JADX INFO: renamed from: g */
    public void m37406g() {
        m37388j();
        RGPipView rGPipView = this.f34164a;
        if (rGPipView != null) {
            rGPipView.setVisibility(0);
        }
        BNMapController.getInstance().addObserver(this.f34163A);
        BNRouteGuider.getInstance().addRGSubStatusListener(this);
        BNRouteGuider.getInstance().addNaviListener(this);
        m37389k();
        m37396r();
        m37408i();
    }

    /* JADX INFO: renamed from: h */
    public void m37407h() {
        if (m37403d() && BNavigatorLogic.f33983z0) {
            this.f34165b.post(new e());
        }
    }

    /* JADX INFO: renamed from: i */
    public void m37408i() {
        if (m37403d() && this.f34174k != null) {
            if (this.f34175l == null) {
                this.f34175l = new d();
            }
            this.f34174k.mo25038a(this.f34175l);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m37403d() {
        return this.f34171h;
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: e */
    public void mo20183e(Message message) {
        m37396r();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m37379b(C7023b c7023b) {
        int i10 = c7023b.f34181r;
        c7023b.f34181r = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: b */
    private boolean m37380b(int i10, int i11) {
        int i12 = this.f34177n / 10;
        int i13 = this.f34178o;
        if (Math.abs(i10 - i13) > i13 / 10 || Math.abs(i11 - this.f34177n) > i12) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (!enumC7268i.m38120d()) {
            return true;
        }
        enumC7268i.m38122e("kpkkikkpk", "is full surface");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m37401b(int i10) {
        this.f34183t = i10 == 3;
        this.f34172i = i10;
        this.f34177n = Math.min(BNMapController.getInstance().getScreenWidth(), BNMapController.getInstance().getScreenHeight());
        this.f34178o = Math.max(BNMapController.getInstance().getScreenWidth(), BNMapController.getInstance().getScreenHeight());
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "onPipReadyToShow min:" + this.f34177n + " max:" + this.f34178o + "，entry：" + i10);
        }
        if (this.f34183t || !C7290t.m38294j()) {
            m37390l();
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.message.InterfaceC5241d
    /* JADX INFO: renamed from: b */
    public Object mo24816b(C5244c c5244c) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m37399a(Context context, ViewGroup viewGroup) {
        this.f34167d = context;
        this.f34165b = viewGroup;
        this.f34174k = new C5260a();
    }

    /* JADX INFO: renamed from: a */
    private void m37377a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", str + " screen width:" + BNMapController.getInstance().getScreenWidth() + " height:" + BNMapController.getInstance().getScreenHeight());
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m37378a(int i10, int i11) {
        C6378a c6378a = C6378a.f29433a;
        int iM31096b = c6378a.m31096b(this.f34167d);
        int iM31098c = c6378a.m31098c(this.f34167d);
        int iMin = Math.min(iM31096b, iM31098c);
        int iMax = Math.max(iM31096b, iM31098c);
        int i12 = iMin / 2;
        if (Math.abs(i10 - iMax) > iMax / 2 || Math.abs(i11 - iMin) > i12) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (!enumC7268i.m38120d()) {
            return true;
        }
        enumC7268i.m38122e("kpkkikkpk", "is full screen");
        return true;
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: a */
    public void mo20179a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "onArriveDest");
        }
        this.f34182s = true;
        if (this.f34173j) {
            return;
        }
        C7411b.m39083r().m39086a("3.x.8.3", this.f34172i + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f34179p) / 1000);
        C7411b.m39083r().mo21702a("3.x.8.4", iCurrentTimeMillis + "");
        this.f34181r = 0;
        m37391m();
        C7424a.m39134a(this.f34186w, 500L);
    }

    @Override // com.baidu.navisdk.module.pronavi.message.InterfaceC5241d
    /* JADX INFO: renamed from: a */
    public void mo24814a(C5244c c5244c) {
        int iM24830a = c5244c.m24830a();
        if (iM24830a == 1) {
            m37396r();
        } else if (iM24830a == 2) {
            m37396r();
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.message.InterfaceC5241d
    /* JADX INFO: renamed from: a */
    public int[] mo24815a() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m37398a(int i10, Activity activity) {
        m37374a(i10, activity, this.f34184u);
    }

    /* JADX INFO: renamed from: a */
    private void m37374a(int i10, Activity activity, InterfaceC7025a interfaceC7025a) {
        Rational rational;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "enterPipMode: " + i10);
        }
        this.f34185v = interfaceC7025a;
        boolean zEnterPictureInPictureMode = false;
        try {
            PictureInPictureParams.Builder builder = new PictureInPictureParams.Builder();
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30) {
                rational = new Rational(41, 40);
            } else {
                rational = new Rational(3, 4);
            }
            builder.setAspectRatio(rational);
            if (i11 >= 31) {
                builder.setSeamlessResizeEnabled(false);
            }
            zEnterPictureInPictureMode = activity.enterPictureInPictureMode(builder.build());
        } catch (Throwable th2) {
            EnumC7268i enumC7268i2 = EnumC7268i.MAP;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("kpkkikkpk", "minimize exception:" + th2.getMessage());
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.MAP;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("kpkkikkpk", "minimize:" + zEnterPictureInPictureMode);
        }
        if (zEnterPictureInPictureMode) {
            m37401b(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37397a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "onConfigurationChanged:" + i10);
        }
        if (m37392n()) {
            C6851a.m35113X1().m35159F().setVisibility(8);
        }
    }
}
