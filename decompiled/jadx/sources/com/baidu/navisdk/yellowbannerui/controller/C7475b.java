package com.baidu.navisdk.yellowbannerui.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.baidu.mapframework.statistics.ControlLogStatistics;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4762j;
import com.baidu.navisdk.framework.message.bean.C4770r;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.p159ui.baseview.interfaces.InterfaceC6646a;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.navisdk.yellowbannerui.C7467c;
import com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a;
import com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b;
import com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7478c;
import com.baidu.navisdk.yellowbannerui.view.AbstractC7479a;
import com.baidu.navisdk.yellowbannerui.view.C7481c;
import com.baidu.navisdk.yellowbannerui.view.params.C7486a;
import com.baidu.navisdk.yellowtipdata.model.data.C7492a;
import com.baidu.navisdk.yellowtipdata.model.data.C7493b;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;
import com.baidu.navisdk.yellowtipdata.model.data.C7498g;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.controller.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7475b {

    /* JADX INFO: renamed from: a */
    private Context f35802a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f35803b;

    /* JADX INFO: renamed from: d */
    private AbstractC7479a f35805d;

    /* JADX INFO: renamed from: e */
    private C7467c f35806e;

    /* JADX INFO: renamed from: g */
    private InterfaceC7478c f35808g;

    /* JADX INFO: renamed from: h */
    private d f35809h;

    /* JADX INFO: renamed from: n */
    private final InterfaceC7476a f35815n;

    /* JADX INFO: renamed from: c */
    private InterfaceC7477b f35804c = null;

    /* JADX INFO: renamed from: f */
    private HandlerC7426a f35807f = null;

    /* JADX INFO: renamed from: i */
    private int f35810i = -1;

    /* JADX INFO: renamed from: j */
    private boolean f35811j = false;

    /* JADX INFO: renamed from: k */
    private boolean f35812k = false;

    /* JADX INFO: renamed from: l */
    private boolean f35813l = false;

    /* JADX INFO: renamed from: m */
    private boolean f35814m = false;

    /* JADX INFO: renamed from: o */
    private int f35816o = 0;

    /* JADX INFO: renamed from: p */
    private final c f35817p = new c(this, null);

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.controller.b$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f35818a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f35819b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, int i10, boolean z10) {
            super(str, str2);
            this.f35818a = i10;
            this.f35819b = z10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C7475b.this.m39403c(this.f35818a, this.f35819b);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.controller.b$b */
    public class b extends HandlerC7426a {
        public b() {
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteCarYBannerControl", "countTimesHandle --> msg = " + message + ", curRouteIndex = " + C7475b.this.f35810i);
            }
            if (message == null) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteCarYBannerControl", "countTimesHandle --> routeCarYBannerDataManager = " + C7475b.this.f35806e);
            }
            if (C7475b.this.f35806e == null || C7475b.this.f35806e.m39378e() == null) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RouteCarYBannerControl", "countTimesHandle --> routeCarYBannerDataManager or routeCarYBannerDataManager.getMainViewVisibleFlag() is null!!!");
                    return;
                }
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                if (C7475b.this.f35806e.m39378e().length >= 1) {
                    C7475b.this.f35806e.m39378e()[0] = false;
                }
                int i11 = C7475b.this.f35810i;
                C7475b c7475b = C7475b.this;
                if (i11 == 0) {
                    c7475b.m39430a(false);
                    return;
                } else {
                    c7475b.m39408d(0);
                    return;
                }
            }
            if (i10 == 2) {
                if (C7475b.this.f35806e.m39378e().length >= 2) {
                    C7475b.this.f35806e.m39378e()[1] = false;
                }
                int i12 = C7475b.this.f35810i;
                C7475b c7475b2 = C7475b.this;
                if (i12 == 1) {
                    c7475b2.m39430a(false);
                    return;
                } else {
                    c7475b2.m39408d(1);
                    return;
                }
            }
            if (i10 == 3) {
                if (C7475b.this.f35806e.m39378e().length >= 3) {
                    C7475b.this.f35806e.m39378e()[2] = false;
                }
                int i13 = C7475b.this.f35810i;
                C7475b c7475b3 = C7475b.this;
                if (i13 == 2) {
                    c7475b3.m39430a(false);
                    return;
                } else {
                    c7475b3.m39408d(2);
                    return;
                }
            }
            if (i10 != 4) {
                return;
            }
            int i14 = 0;
            while (true) {
                int length = C7475b.this.f35806e.m39378e().length;
                C7475b c7475b4 = C7475b.this;
                if (i14 >= length) {
                    c7475b4.m39430a(false);
                    return;
                } else {
                    c7475b4.f35806e.m39378e()[i14] = false;
                    i14++;
                }
            }
        }
    }

    public C7475b(Context context, C7467c c7467c) {
        this.f35802a = context;
        this.f35806e = c7467c;
        this.f35815n = c7467c.m39364a();
    }

    /* JADX INFO: renamed from: b */
    private void m39402b(C7495d c7495d) {
        C7467c c7467c = this.f35806e;
        if (c7467c == null || c7467c.m39386m() || c7495d == null || c7495d.m39663c() == null) {
            return;
        }
        InterfaceC7477b interfaceC7477b = this.f35804c;
        if (interfaceC7477b != null) {
            interfaceC7477b.mo18820a(c7495d.m39654a(), c7495d);
        }
        this.f35806e.m39370b(true);
        C7411b.m39083r().m39087a("2.h.1", String.valueOf(c7495d.m39654a()), null, null);
        if (c7495d.m39654a() == 3 && "1".equals(c7495d.m39663c().m39695a())) {
            if (this.f35806e.m39379f() == null) {
                this.f35806e.m39366a(c7495d.m39663c().m39720e());
            }
            if (this.f35806e.m39379f() == null || this.f35806e.m39379f().equals(c7495d.m39663c().m39720e())) {
                this.f35806e.m39377e(this.f35806e.m39375d() + 1);
            } else {
                this.f35806e.m39366a(c7495d.m39663c().m39720e());
                this.f35806e.m39377e(1);
            }
            this.f35815n.mo18812a(this.f35806e.m39375d(), this.f35806e.m39379f());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m39406c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteCarYBannerControl", "setYBannerViewVisible --> show = " + z10 + ", routeCarYBannerBaseView = " + this.f35805d + ", mainView = " + this.f35803b);
        }
        if (this.f35805d == null || this.f35803b == null) {
            return;
        }
        if (this.f35806e.m39378e() != null) {
            int length = this.f35806e.m39378e().length;
            int i10 = this.f35810i;
            if (length > i10 && i10 >= 0) {
                this.f35806e.m39378e()[this.f35810i] = z10;
            }
        }
        if (!z10) {
            if (this.f35805d.m33430c()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RouteCarYBannerControl", "setYBannerViewVisible --> hideRouteCarYBannerBaseView");
                }
                this.f35805d.m33428b(this.f35806e.m39388o() != null && this.f35806e.m39388o().m39674f());
                this.f35804c.mo39324b(false);
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("setYBannerViewVisible --> mYBannerViewChange = ");
            sb2.append(this.f35804c);
            sb2.append(", mYBannerViewChange.isViewAllStatus = ");
            InterfaceC7477b interfaceC7477b = this.f35804c;
            sb2.append(interfaceC7477b != null && interfaceC7477b.mo39321a());
            sb2.append(", routeCarYBannerBaseView.isShowing = ");
            sb2.append(this.f35805d.m33430c());
            enumC7268i.m38122e("RouteCarYBannerControl", sb2.toString());
        }
        InterfaceC7477b interfaceC7477b2 = this.f35804c;
        if (interfaceC7477b2 == null || interfaceC7477b2.mo39321a() || this.f35805d.m33430c()) {
            return;
        }
        if (enumC7268i.m38120d()) {
            StringBuilder sb3 = new StringBuilder("setYBannerViewVisible --> showRouteCarYBannerBaseView isHasAnim = ");
            sb3.append(this.f35816o == 1);
            enumC7268i.m38122e("RouteCarYBannerControl", sb3.toString());
        }
        this.f35805d.m33431c(true);
        this.f35804c.mo39324b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public synchronized void m39408d(int i10) {
        try {
            C7467c c7467c = this.f35806e;
            if (c7467c == null) {
                return;
            }
            C7495d c7495dM39369b = c7467c.m39369b(i10);
            if (c7495dM39369b != null && !c7495dM39369b.m39676g()) {
                this.f35806e.m39371b()[i10] = null;
            } else if (this.f35806e.m39374c() != null && i10 >= 0 && i10 < this.f35806e.m39374c().length && !this.f35806e.m39374c()[i10]) {
                this.f35806e.m39374c()[i10] = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m39411e(int i10) {
        if (i10 == 0) {
            m39420l().removeMessages(1);
        } else if (i10 == 1) {
            m39420l().removeMessages(2);
        } else {
            if (i10 != 2) {
                return;
            }
            m39420l().removeMessages(3);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m39414g() {
        AbstractC7479a abstractC7479a;
        if (this.f35806e.m39385l() || (abstractC7479a = this.f35805d) == null) {
            return;
        }
        abstractC7479a.m33422a(false);
        this.f35805d = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public String m39416h() {
        if (this.f35815n.mo18819g() == 2) {
            return "CarLimitManagePG_Motorbike";
        }
        if (this.f35815n.mo18819g() == 3) {
            return "CarLimitManagePG_Truck";
        }
        return this.f35815n.mo18817e() == 1 ? "CarLimitManagePG_NewEnergy" : "CarLimitManagePG_Car";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public int m39417i() {
        int i10 = this.f35816o;
        if (i10 != 1) {
            return i10;
        }
        int iM39381h = this.f35806e.m39381h();
        int iM39380g = this.f35806e.m39380g();
        int i11 = 2;
        if (iM39381h != 2) {
            i11 = 3;
            if (iM39381h != 3) {
                return iM39380g == 1 ? 4 : 1;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: j */
    private void m39418j() {
        this.f35807f = new b();
    }

    /* JADX INFO: renamed from: k */
    private boolean m39419k() {
        return this.f35812k || this.f35813l || this.f35814m;
    }

    /* JADX INFO: renamed from: l */
    private Handler m39420l() {
        if (this.f35807f == null) {
            m39418j();
        }
        return this.f35807f;
    }

    /* JADX INFO: renamed from: m */
    private void m39421m() {
        m39420l().removeMessages(4);
    }

    /* JADX INFO: renamed from: n */
    private void m39422n() {
        int i10;
        if (this.f35806e == null || (i10 = this.f35810i) < 0 || i10 >= 3) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteCarYBannerControl", "setRouteYBannerViewCountDownAndVisible --> isFutureTripCal = " + BNRoutePlaner.getInstance().m20378y() + ", routeCarYBannerDataManager.isGlobalType = " + this.f35806e.m39385l() + ", routeCarYBannerDataManager.getMainViewVisibleFlag = " + Arrays.toString(this.f35806e.m39378e()) + ", routeCarYBannerDataManager.isGlobalType = " + this.f35806e.m39385l());
        }
        if (this.f35806e.m39385l()) {
            m39406c(true);
        } else {
            m39406c(this.f35806e.m39378e() != null && this.f35806e.m39378e()[this.f35810i]);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m39431a(boolean z10, boolean z11, boolean z12) {
        int i10;
        int i11;
        int i12;
        try {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteCarYBannerControl", "dismissCurTips --> isByClick = " + z10 + " isByClickUgc = " + z11 + " isForceHasNoAnim = " + z12 + " routeCarYBannerDataManager = " + this.f35806e);
            }
            C7467c c7467c = this.f35806e;
            if (c7467c == null) {
                return;
            }
            C7495d c7495dM39388o = c7467c.m39388o();
            if (z10 && c7495dM39388o != null) {
                C7411b.m39083r().m39087a("2.h.2", String.valueOf(c7495dM39388o.m39654a()), null, null);
            }
            InterfaceC7478c interfaceC7478c = this.f35808g;
            if (interfaceC7478c != null && !z11) {
                interfaceC7478c.m39458a(z10);
            }
            if (this.f35806e.m39371b() != null && this.f35810i < this.f35806e.m39371b().length && this.f35810i >= 0) {
                this.f35806e.m39371b()[this.f35810i] = null;
            }
            if (c7495dM39388o == null || c7495dM39388o.m39676g()) {
                ViewGroup viewGroup = this.f35803b;
                if (viewGroup != null && this.f35805d != null && viewGroup.getVisibility() == 0) {
                    boolean zIsShown = this.f35803b.isShown();
                    AbstractC7479a abstractC7479a = this.f35805d;
                    if (zIsShown) {
                        abstractC7479a.m33428b((c7495dM39388o == null || !c7495dM39388o.m39674f() || m39419k() || z12) ? false : true);
                    } else {
                        abstractC7479a.m33428b(false);
                    }
                }
                boolean zM39385l = this.f35806e.m39385l();
                C7467c c7467c2 = this.f35806e;
                if (zM39385l) {
                    if (c7467c2.m39374c() != null && (i12 = this.f35810i) >= 0 && i12 < this.f35806e.m39374c().length && !this.f35806e.m39374c()[this.f35810i]) {
                        Arrays.fill(this.f35806e.m39374c(), true);
                    }
                    if (this.f35806e.m39378e() != null) {
                        for (int i13 = 0; i13 < this.f35806e.m39378e().length; i13++) {
                            this.f35806e.m39378e()[i13] = false;
                        }
                    }
                    m39421m();
                } else {
                    if (c7467c2.m39374c() != null && (i11 = this.f35810i) >= 0 && i11 < this.f35806e.m39374c().length && !this.f35806e.m39374c()[this.f35810i]) {
                        this.f35806e.m39374c()[this.f35810i] = true;
                    }
                    if (this.f35806e.m39378e() != null && (i10 = this.f35810i) >= 0 && i10 < this.f35806e.m39378e().length) {
                        this.f35806e.m39378e()[this.f35810i] = false;
                    }
                    m39411e(this.f35810i);
                }
            } else {
                m39406c(false);
            }
            InterfaceC7477b interfaceC7477b = this.f35804c;
            if (interfaceC7477b != null) {
                interfaceC7477b.mo39324b(false);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m39439f() {
        m39420l().removeMessages(1);
        m39420l().removeMessages(2);
        m39420l().removeMessages(3);
        m39420l().removeMessages(4);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.controller.b$c */
    public final class c extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        private int f35822a;

        /* JADX INFO: renamed from: b */
        private boolean f35823b;

        private c() {
            super("RouteCarYBannerControl::informYBannerShow", null);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C7475b.this.f35810i < 0 || C7475b.this.f35810i >= 3 || C7475b.this.f35806e == null || C7475b.this.f35806e.m39369b(this.f35822a) == null || C7475b.this.f35805d == null || C7475b.this.f35806e.m39378e() == null || !C7475b.this.f35806e.m39378e()[this.f35822a]) {
                return null;
            }
            C7486a c7486aM39467l = C7475b.this.f35805d.m39467l();
            c7486aM39467l.m39495c(this.f35823b);
            C7475b.this.f35805d.mo39462a(c7486aM39467l);
            C7475b.this.f35805d.m33431c(false);
            if (C7475b.this.f35804c == null) {
                return null;
            }
            C7475b.this.f35804c.mo39324b(true);
            return null;
        }

        public /* synthetic */ c(C7475b c7475b, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m39438e() {
        LogUtil.m37974e("RouteCarYBannerControl", "reset --> yellow banner reset!");
        m39439f();
    }

    /* JADX INFO: renamed from: d */
    public void m39437d() {
        if (this.f35803b == null) {
            this.f35803b = (ViewGroup) JarUtils.inflate(this.f35802a, C4662R.layout.nsdk_layout_route_banner_yellow_tips_root_layout, null);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m39409d(C7495d c7495d) {
        InterfaceC7477b interfaceC7477b;
        if (this.f35805d != null) {
            this.f35805d.mo39461a(c7495d.m39663c().m39703b(), this.f35816o == 1 && (interfaceC7477b = this.f35804c) != null && interfaceC7477b.mo39326d());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.controller.b$d */
    public class d implements InterfaceC6646a.b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC7477b f35825a;

        /* JADX INFO: renamed from: b */
        private final C7467c f35826b;

        /* JADX INFO: renamed from: c */
        private C7495d f35827c;

        public d(InterfaceC7477b interfaceC7477b, C7467c c7467c) {
            this.f35825a = interfaceC7477b;
            this.f35826b = c7467c;
        }

        /* JADX INFO: renamed from: a */
        private void m39444a(C7492a c7492a, C7495d c7495d, int i10, InterfaceC6646a interfaceC6646a) {
            InterfaceC7477b interfaceC7477b;
            String strM39619c = c7492a.m39619c();
            if (EnumC7268i.PRO_NAV.m38114b()) {
                TipTool.onCreateDebugToast(C7475b.this.f35802a, "JUMP:" + strM39619c);
            }
            strM39619c.getClass();
            switch (strM39619c) {
                case "gotoCarLimitPage":
                    m39450b(c7495d, i10);
                    break;
                case "pushUgcDetailPage":
                    m39451c();
                    break;
                case "gotoFavoritePage":
                    m39453d();
                    break;
                case "localSetCarNum":
                    m39457h();
                    break;
                case "gotoPermitLimitPage":
                    m39452c(c7495d, i10);
                    break;
                case "localEvadeRoute":
                    m39447a(c7495d, i10, interfaceC6646a);
                    break;
                case "referenceCallRoute":
                    m39449b();
                    break;
                case "refreshRoute":
                    m39456g();
                    break;
                case "pushExplainOrUgcPage":
                    InterfaceC7477b interfaceC7477b2 = this.f35825a;
                    if (interfaceC7477b2 != null && interfaceC7477b2.mo39327e()) {
                        m39445a(c7495d);
                        break;
                    } else {
                        m39451c();
                        break;
                    }
                    break;
                case "gotoEtaTab":
                    if (C4666b.m20983U() && (interfaceC7477b = this.f35825a) != null) {
                        interfaceC7477b.mo39331i();
                        break;
                    }
                    break;
                case "gotoVehiclePassPage":
                    m39448a(c7495d.m39663c().m39739k());
                    break;
                case "enterRoadPredictionMode":
                    C7411b.m39083r().m39087a("2.x.1.1", "3", null, null);
                    m39454e();
                    break;
                case "quickClose":
                    m39455f();
                    break;
            }
        }

        /* JADX INFO: renamed from: b */
        private void m39449b() {
            C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
            String strM22514i = c4927f.m22514i();
            String strM39742l = this.f35827c.m39663c().m39742l();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteCarYBannerControl", "clickPermitLimitButton(), totalPermitInfoIds=" + strM22514i + ", currentPermitInfoId=" + strM39742l);
            }
            if (TextUtils.isEmpty(strM39742l)) {
                return;
            }
            if (TextUtils.isEmpty(strM22514i)) {
                strM22514i = strM39742l;
            } else if (!C7283p0.m38220a(strM22514i.split(SystemInfoUtil.COMMA), strM39742l)) {
                strM22514i = strM39742l + SystemInfoUtil.COMMA + strM22514i;
            }
            c4927f.m22486a(strM22514i);
            this.f35825a.mo39319a(strM22514i);
        }

        /* JADX INFO: renamed from: c */
        private void m39452c(C7495d c7495d, int i10) {
            String strM39742l = c7495d.m39663c().m39742l();
            if (LogUtil.LOGGABLE) {
                TipTool.onCreateDebugToast(C7475b.this.f35802a, "通行证类型的限行黄条");
                LogUtil.m37974e("RouteCarYBannerControl", "YELLOW_PERMIT_LIMIT permitInfoId:" + strM39742l);
            }
            if (TextUtils.isEmpty(strM39742l)) {
                return;
            }
            C4770r c4770r = new C4770r(1);
            Bundle bundle = new Bundle();
            boolean z10 = i10 == 1;
            bundle.putBoolean("has_bottom_panel_anim", z10);
            bundle.putBoolean("has_bottom_panel_close_btn", z10);
            bundle.putBoolean("has_top_left_back_btn", !z10);
            C4751a.m21395a().m21403a(c4770r);
        }

        /* JADX INFO: renamed from: d */
        private void m39453d() {
            InterfaceC7477b interfaceC7477b = this.f35825a;
            if (interfaceC7477b != null) {
                interfaceC7477b.mo39333k();
            }
        }

        /* JADX INFO: renamed from: e */
        private void m39454e() {
            InterfaceC7477b interfaceC7477b = this.f35825a;
            if (interfaceC7477b != null) {
                interfaceC7477b.mo39322b();
            }
        }

        /* JADX INFO: renamed from: f */
        private void m39455f() {
            if (this.f35827c == null) {
                return;
            }
            C7411b.m39083r().m39087a("2.h.6", null, null, null);
            C4751a.m21395a().m21403a(new C4762j(0));
            C7475b.this.f35815n.mo18814b(false);
            C7475b.this.m39433b(false);
            this.f35826b.m39372c(true);
            this.f35825a.mo39330h();
        }

        /* JADX INFO: renamed from: g */
        private void m39456g() {
            InterfaceC7477b interfaceC7477b = this.f35825a;
            if (interfaceC7477b != null) {
                interfaceC7477b.mo39325c();
            }
        }

        /* JADX INFO: renamed from: h */
        private void m39457h() {
            ControlLogStatistics.getInstance().addLog("CarRouteDMapPG.localPlateSetting");
            C7411b.m39083r().m39087a("2.d", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            if (!TextUtils.isEmpty(C7475b.this.f35815n.mo18816d())) {
                C7475b.this.f35815n.mo18814b(true);
            }
            if (!TextUtils.isEmpty(C7475b.this.f35815n.mo18816d())) {
                C7475b.this.f35815n.mo18814b(true);
                InterfaceC7477b interfaceC7477b = this.f35825a;
                if (interfaceC7477b != null) {
                    interfaceC7477b.mo39330h();
                    return;
                }
                return;
            }
            InterfaceC7477b interfaceC7477b2 = this.f35825a;
            if (interfaceC7477b2 != null) {
                boolean zMo39332j = interfaceC7477b2.mo39332j();
                InterfaceC7477b interfaceC7477b3 = this.f35825a;
                if (zMo39332j) {
                    interfaceC7477b3.mo39329g();
                    return;
                }
                interfaceC7477b3.mo39320a(true);
                Bundle bundle = new Bundle();
                bundle.putString("is_new_energy", String.valueOf(C7475b.this.f35815n.mo18817e()));
                bundle.putString("source", C7475b.this.m39416h());
                C4666b.m21025b(C7475b.this.f35815n.mo18819g(), bundle);
            }
        }

        /* JADX INFO: renamed from: c */
        private void m39451c() {
            if (this.f35825a != null) {
                Bundle bundle = new Bundle();
                C7498g c7498gM39663c = this.f35827c.m39663c();
                if (c7498gM39663c != null) {
                    bundle.putInt("yellow_id", c7498gM39663c.m39733i());
                    bundle.putString("event_id", c7498gM39663c.m39724f());
                    bundle.putInt(MapParams.PanoramaKeys.EVENT_TYPE, c7498gM39663c.m39727g());
                    bundle.putBoolean("is_jump_flag", c7498gM39663c.m39757s());
                    bundle.putBoolean("is_panel_flag", c7498gM39663c.m39758t());
                    bundle.putInt("road_no", c7498gM39663c.m39745m());
                    this.f35825a.mo39316a(bundle);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private void m39450b(C7495d c7495d, int i10) {
            if (TextUtils.isEmpty(c7495d.m39663c().m39716d())) {
                return;
            }
            C4770r c4770r = new C4770r(1);
            Bundle bundle = new Bundle();
            boolean z10 = i10 == 1;
            bundle.putBoolean("has_bottom_panel_anim", z10);
            bundle.putBoolean("has_bottom_panel_close_btn", z10);
            bundle.putBoolean("has_top_left_back_btn", !z10);
            C4751a.m21395a().m21403a(c4770r);
        }

        /* JADX INFO: renamed from: a */
        private void m39440a() {
            if (C7086h.m37839a()) {
                LogUtil.m37974e("RouteCarYBannerControl", "clickCloseButton --> double click close button");
                return;
            }
            if (this.f35827c == null) {
                return;
            }
            C7475b.this.m39430a(true);
            InterfaceC7477b interfaceC7477b = this.f35825a;
            if (interfaceC7477b != null) {
                interfaceC7477b.mo18821b(this.f35827c.m39654a(), this.f35827c);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m39442a(InterfaceC6646a interfaceC6646a, int i10) {
            C7411b.m39083r().m39087a("2.h.3", String.valueOf(this.f35827c.m39654a()), "0", null);
            m39445a(this.f35827c);
        }

        /* JADX INFO: renamed from: a */
        private void m39443a(C7492a c7492a, InterfaceC6646a interfaceC6646a, int i10) {
            if (this.f35827c == null) {
                EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RouteCarYBannerControl", "clickYellowBannerNew routeCarYBannerModel is null");
                    return;
                }
                return;
            }
            C7411b.m39083r().m39087a("2.h.3", String.valueOf(this.f35827c.m39654a()), null, "0");
            int iM39617a = c7492a.m39617a();
            if (iM39617a == 1) {
                String strM39619c = c7492a.m39619c();
                if (TextUtils.isEmpty(strM39619c)) {
                    return;
                }
                C4666b.m21051e(strM39619c);
                return;
            }
            if (iM39617a == 2) {
                m39446a(this.f35827c, 0);
                return;
            }
            if (iM39617a != 3) {
                if (iM39617a == 4) {
                    m39445a(this.f35827c);
                    return;
                } else {
                    if (iM39617a != 5) {
                        return;
                    }
                    m39444a(c7492a, this.f35827c, i10, interfaceC6646a);
                    return;
                }
            }
            String strM39619c2 = c7492a.m39619c();
            if (TextUtils.isEmpty(strM39619c2)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("openapi", strM39619c2);
            C4666b.m20999a(32, (Object) bundle);
        }

        @Override // com.baidu.navisdk.p159ui.baseview.interfaces.InterfaceC6646a.b
        /* JADX INFO: renamed from: a */
        public void mo33394a(InterfaceC6646a interfaceC6646a, int i10, Object... objArr) {
            Object obj;
            if (objArr == null || objArr.length == 0 || !(objArr[0] instanceof C7495d)) {
                return;
            }
            if (C7084f.m37825a(300L)) {
                EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
                if (enumC7268i.m38114b()) {
                    enumC7268i.m38113b("RouteCarYBannerControl", "onClick --> yellow banner click,fast click, return");
                }
                return;
            }
            this.f35827c = (C7495d) objArr[0];
            int iIntValue = (objArr.length <= 1 || (obj = objArr[1]) == null || !(obj instanceof Integer)) ? 0 : ((Integer) obj).intValue();
            EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i2.m38114b()) {
                enumC7268i2.m38113b("RouteCarYBannerControl", "yellow banner click: what is " + i10 + ",invokeSource:" + iIntValue);
            }
            switch (i10) {
                case 1:
                    C7411b.m39083r().m39086a("14.1.1", String.valueOf(C7475b.this.m39417i()), String.valueOf(this.f35827c.m39654a()));
                    m39440a();
                    break;
                case 2:
                    C7411b.m39083r().m39086a("14.1.3", String.valueOf(C7475b.this.m39417i()), String.valueOf(this.f35827c.m39654a()));
                    m39442a(interfaceC6646a, iIntValue);
                    break;
                case 3:
                    m39441a(0);
                    break;
                case 4:
                    m39441a(1);
                    break;
                case 5:
                    m39441a(2);
                    break;
                case 6:
                    C7411b.m39083r().m39086a("14.1.2", String.valueOf(C7475b.this.m39417i()), String.valueOf(this.f35827c.m39654a()));
                    m39443a(this.f35827c.m39663c().m39710c(), interfaceC6646a, iIntValue);
                    break;
                case 7:
                    m39443a((C7492a) objArr[2], interfaceC6646a, iIntValue);
                    break;
            }
        }

        /* JADX INFO: renamed from: a */
        private void m39447a(C7495d c7495d, int i10, InterfaceC6646a interfaceC6646a) {
            C4770r c4770r = new C4770r(1);
            Bundle bundle = new Bundle();
            boolean z10 = i10 == 1;
            bundle.putBoolean("has_bottom_panel_anim", z10);
            bundle.putBoolean("has_bottom_panel_close_btn", z10);
            bundle.putBoolean("has_top_left_back_btn", !z10);
            C4751a.m21395a().m21403a(c4770r);
        }

        /* JADX INFO: renamed from: a */
        private void m39441a(int i10) {
            C7495d c7495d;
            if (this.f35825a == null || (c7495d = this.f35827c) == null || c7495d.m39663c() == null || this.f35827c.m39663c().m39736j() == null || i10 < 0 || i10 >= this.f35827c.m39663c().m39736j().size()) {
                return;
            }
            C7411b.m39083r().m39087a("2.h.3", String.valueOf(this.f35827c.m39654a()), String.valueOf(this.f35827c.m39663c().m39736j().size()), null);
            LogUtil.m37974e("RouteCarYBannerControl", "clickEndRecommendButton --> position is " + i10);
            m39446a(this.f35827c, i10);
        }

        /* JADX INFO: renamed from: a */
        private void m39448a(String str) {
            InterfaceC7477b interfaceC7477b = this.f35825a;
            if (interfaceC7477b != null) {
                interfaceC7477b.mo39323b(str);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m39445a(C7495d c7495d) {
            InterfaceC7477b interfaceC7477b = this.f35825a;
            if (interfaceC7477b != null) {
                interfaceC7477b.mo39318a(c7495d);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m39446a(C7495d c7495d, int i10) {
            C7493b c7493b;
            C7498g c7498gM39663c = c7495d.m39663c();
            if (c7498gM39663c == null) {
                return;
            }
            Bundle bundle = new Bundle();
            if (c7495d.m39654a() == 39) {
                bundle.putBoolean("restore_dest_cal", true);
            }
            List<C7493b> listM39736j = c7498gM39663c.m39736j();
            if (listM39736j == null || listM39736j.size() <= i10 || i10 < 0 || (c7493b = listM39736j.get(i10)) == null || this.f35825a == null) {
                return;
            }
            RoutePlanNode routePlanNodeM39625a = C7493b.f35947f.m39625a(c7493b);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteCarYBannerControl", "changeDest --> routePlanNode = " + routePlanNodeM39625a);
            }
            if (routePlanNodeM39625a == null) {
                return;
            }
            this.f35825a.mo39317a(routePlanNodeM39625a, bundle);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m39434b(int i10) {
        LogUtil.m37974e("RouteCarYBannerControl", "removeAllYBannerDataByGlobal --> globalTipType is " + i10);
        if (!this.f35806e.m39373c(i10)) {
            return false;
        }
        m39406c(false);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m39432b() {
        AbstractC7479a abstractC7479a = this.f35805d;
        if (abstractC7479a != null) {
            abstractC7479a.m33422a(false);
            this.f35805d = null;
        }
        InterfaceC7477b interfaceC7477b = this.f35804c;
        if (interfaceC7477b != null) {
            interfaceC7477b.mo39324b(false);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m39401b(int i10, boolean z10) {
        C7418c.m39119a().mo18732a((AbstractC7421f) new a("showRouteCarYBannerInChildThread-".concat(C7475b.class.getSimpleName()), null, i10, z10), new C7420e(1, 0));
    }

    /* JADX INFO: renamed from: b */
    public void m39433b(boolean z10) {
        m39431a(z10, false, true);
    }

    /* JADX INFO: renamed from: c */
    public ViewGroup m39435c() {
        m39437d();
        return this.f35803b;
    }

    /* JADX INFO: renamed from: c */
    public void m39436c(int i10) {
        m39428a(i10, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public int m39403c(int i10, boolean z10) {
        InterfaceC7477b interfaceC7477b;
        LogUtil.m37974e("RouteCarYBannerControl", "showRouteCarYBannerInMainThread() --> curRouteIndex = " + i10);
        this.f35810i = i10;
        this.f35811j = z10;
        m39437d();
        ViewGroup viewGroup = this.f35803b;
        if (viewGroup != null && viewGroup.getParent() != null) {
            ((ViewGroup) this.f35803b.getParent()).setVisibility(0);
        }
        this.f35806e.m39376d(this.f35810i);
        C7495d c7495dM39369b = this.f35806e.m39369b(i10);
        if (c7495dM39369b != null && c7495dM39369b.m39663c() != null) {
            m39414g();
            if (this.f35806e.m39383j() != null && (interfaceC7477b = this.f35804c) != null && interfaceC7477b.mo39328f() && this.f35806e.m39387n()) {
                m39402b(c7495dM39369b);
                m39409d(c7495dM39369b);
                m39405c(c7495dM39369b);
                return -2;
            }
            if (!this.f35806e.m39384k() && this.f35806e.m39385l()) {
                m39409d(c7495dM39369b);
                m39405c(c7495dM39369b);
                return -3;
            }
            LogUtil.m37974e("RouteCarYBannerControl", "showRouteCarYBannerInMainThread() --> routeCarYBannerModel = " + c7495dM39369b);
            m39399a(c7495dM39369b);
            int iM39654a = c7495dM39369b.m39654a();
            if (iM39654a == 35) {
                this.f35815n.mo18811a(true);
            } else if (iM39654a == 55) {
                this.f35815n.mo18810a(System.currentTimeMillis());
                C7411b.m39083r().m39087a("2.h.7", "", null, null);
            }
            this.f35806e.m39368a(false);
            m39422n();
            m39402b(c7495dM39369b);
            return 0;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteCarYBannerControl", "showRouteCarYBannerInMainThread --> cur route has not routeCarYBannerModel, force dismiss last yellow banner!!!");
        }
        m39432b();
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private void m39405c(C7495d c7495d) {
        AbstractC7479a abstractC7479a = this.f35805d;
        if (abstractC7479a == null) {
            return;
        }
        C7486a c7486aM39467l = abstractC7479a.m39467l();
        c7486aM39467l.m39490a(m39423a(this.f35810i));
        c7486aM39467l.m39495c(this.f35811j);
        this.f35805d.mo39462a(c7486aM39467l);
    }

    /* JADX INFO: renamed from: a */
    public int m39423a(int i10) {
        C7467c c7467c = this.f35806e;
        if (c7467c == null) {
            return -1;
        }
        return c7467c.m39363a(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m39428a(int i10, boolean z10) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            m39401b(i10, z10);
            return;
        }
        int iM39403c = m39403c(i10, z10);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteCarYBannerControl", "showRouteCarYBanner --> ret: " + iM39403c);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39426a(int i10, String str, int i11) {
        m39427a(i10, str, i11, this.f35811j);
    }

    /* JADX INFO: renamed from: a */
    public void m39427a(int i10, String str, int i11, boolean z10) {
        if (m39419k()) {
            LogUtil.m37974e("RouteCarYBannerControl", "handleYBannerDataFromHalfway --> isBackFromXXNavi");
            return;
        }
        this.f35810i = i11;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteCarYBannerControl", "handleYBannerDataFromHalfway --> tipType is " + i10 + ", title is " + str);
        }
        this.f35806e.m39365a(i10, str);
        m39439f();
        if (LogUtil.LOGGABLE && this.f35802a != null) {
            C7495d c7495dM39369b = this.f35806e.m39369b(0);
            C7495d c7495dM39369b2 = this.f35806e.m39369b(1);
            C7495d c7495dM39369b3 = this.f35806e.m39369b(2);
            StringBuilder sb2 = new StringBuilder("handleYBannerDataFromHalfway --> 筛完小黄条type --------------------------------\n第一条路线：");
            sb2.append(c7495dM39369b == null ? "null" : Integer.valueOf(c7495dM39369b.m39654a()));
            sb2.append("\n第二条路线：");
            sb2.append(c7495dM39369b2 == null ? "null" : Integer.valueOf(c7495dM39369b2.m39654a()));
            sb2.append("\n第三条路线：");
            sb2.append(c7495dM39369b3 != null ? Integer.valueOf(c7495dM39369b3.m39654a()) : "null");
            LogUtil.m37974e("RouteCarYBannerControl", sb2.toString());
        }
        m39428a(this.f35810i, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m39425a() {
        LogUtil.m37974e("RouteCarYBannerControl", "destroy --> yellow banner destroy!");
        C7467c c7467c = this.f35806e;
        if (c7467c != null) {
            this.f35815n.mo18812a(c7467c.m39375d(), this.f35806e.m39379f());
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f35817p, true);
        m39439f();
        m39438e();
        m39406c(false);
        AbstractC7479a abstractC7479a = this.f35805d;
        if (abstractC7479a != null) {
            abstractC7479a.m33422a(false);
        }
        this.f35806e = null;
        this.f35803b = null;
        this.f35804c = null;
        this.f35807f = null;
    }

    /* JADX INFO: renamed from: a */
    private void m39399a(C7495d c7495d) {
        C7486a c7486a = new C7486a();
        c7486a.m33402b((ViewGroup) null);
        c7486a.m33399a(this.f35803b);
        c7486a.m39492a(this.f35804c.isLongDistance());
        c7486a.m39491a(c7495d);
        c7486a.m33400a(this.f35809h);
        c7486a.m39493b(this.f35816o);
        c7486a.m39490a(m39423a(this.f35810i));
        boolean z10 = false;
        if (this.f35816o == 1) {
            c7486a.m39495c(this.f35811j);
        } else {
            c7486a.m39495c(false);
        }
        if (this.f35806e.m39382i() == null) {
            if (this.f35816o == 1 && this.f35804c.mo39326d()) {
                z10 = true;
            }
            c7486a.m39494b(z10);
            AbstractC7479a abstractC7479aM39489a = C7481c.m39489a(this.f35802a, c7486a);
            this.f35805d = abstractC7479aM39489a;
            if (abstractC7479aM39489a == null) {
                LogUtil.m37974e("RouteCarYBannerControl", "getRouteYBannerView --> routeCarYBannerBaseView is null");
                return;
            } else {
                abstractC7479aM39489a.m33427b();
                C7411b.m39083r().m39086a("14.1.0", String.valueOf(m39417i()), String.valueOf(c7495d.m39654a()));
                return;
            }
        }
        this.f35806e.m39382i().m39391a(c7495d.m39654a());
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m39429a(InterfaceC7477b interfaceC7477b) {
        this.f35804c = interfaceC7477b;
    }

    /* JADX INFO: renamed from: a */
    public void m39430a(boolean z10) {
        m39431a(z10, false, false);
    }

    /* JADX INFO: renamed from: a */
    public d m39424a(InterfaceC7477b interfaceC7477b, C7467c c7467c) {
        d dVar = new d(interfaceC7477b, c7467c);
        this.f35809h = dVar;
        return dVar;
    }
}
