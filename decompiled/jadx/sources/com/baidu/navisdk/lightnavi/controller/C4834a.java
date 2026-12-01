package com.baidu.navisdk.lightnavi.controller;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractC4541a;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.base.InterfaceC4542b;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.InterfaceC4581e;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.lightnavi.data.C4846a;
import com.baidu.navisdk.lightnavi.listener.InterfaceC4847a;
import com.baidu.navisdk.lightnavi.listener.InterfaceC4848b;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.logic.C7370l;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4834a extends AbstractC4541a {

    /* JADX INFO: renamed from: g */
    private static final String f22802g = "a";

    /* JADX INFO: renamed from: h */
    private static volatile C4834a f22803h;

    /* JADX INFO: renamed from: a */
    private InterfaceC4847a f22804a;

    /* JADX INFO: renamed from: b */
    private C4845l f22805b;

    /* JADX INFO: renamed from: c */
    private C4846a f22806c;

    /* JADX INFO: renamed from: d */
    private final AbstractHandlerC7427b f22807d = new a("LNM");

    /* JADX INFO: renamed from: e */
    private final AbstractC4584a f22808e = new b();

    /* JADX INFO: renamed from: f */
    private final InterfaceC4542b f22809f = new c(this);

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.a$a */
    public class a extends AbstractHandlerC7427b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4437);
            observe(4612);
            observe(4613);
            observe(4211);
            observe(4212);
            observe(4107);
            observe(4098);
            observe(4172);
            observe(4216);
            observe(4100);
            observe(4422);
            observe(4113);
            observe(4104);
            observe(4105);
            observe(4106);
            observe(4404);
            observe(4152);
            observe(4153);
            observe(4116);
            observe(4171);
            observe(4423);
            observe(4424);
            observe(4219);
            observe(4418);
            observe(4213);
            observe(4214);
            observe(4417);
            observe(4405);
            observe(4429);
            observe(4433);
            observe(4383);
            observe(4385);
            observe(4384);
            observe(4432);
            observe(4420);
            observe(4475);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (LogUtil.LOGGABLE) {
                String str = C4834a.f22802g;
                StringBuilder sb2 = new StringBuilder("msg.what =");
                sb2.append(message.what);
                sb2.append("-->");
                sb2.append(message.what - 4096);
                sb2.append("，msg.arg1 = ");
                sb2.append(message.arg1);
                sb2.append("，msg.arg2 = ");
                sb2.append(message.arg2);
                LogUtil.m37974e(str, sb2.toString());
            }
            switch (message.what) {
                case 4098:
                    int i10 = message.arg1;
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                if (LogUtil.LOGGABLE) {
                                    LogUtil.m37974e(C4834a.f22802g, "雷达 偏航结束");
                                }
                                if (C4834a.this.f22804a != null) {
                                    C4834a.this.f22804a.mo18996f(message);
                                }
                                break;
                            } else if (i10 == 6) {
                                if (C4834a.this.f22804a != null) {
                                    C4834a.this.f22804a.mo18983a(message);
                                }
                                break;
                            } else if (i10 != 12) {
                            }
                        }
                        if (LogUtil.LOGGABLE) {
                            if (i10 == 12) {
                                LogUtil.m37974e(C4834a.f22802g, "雷达 静默偏航");
                            } else {
                                LogUtil.m37974e(C4834a.f22802g, "雷达 偏航");
                            }
                        }
                        if (C4834a.this.f22804a != null) {
                            C4834a.this.f22804a.mo18995e(message);
                        }
                    } else if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18979a();
                    }
                    break;
                case 4100:
                case 4113:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18991c(message);
                    }
                    break;
                case 4107:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19008r(message);
                    }
                    break;
                case 4116:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18988b(message.arg1 == 1);
                    }
                    C4834a.this.m21763c().m21893a(message.arg1 == 1);
                    C4834a.this.m21776n();
                    break;
                case 4152:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18988b(false);
                    }
                    C4834a.this.m21763c().m21893a(false);
                    break;
                case 4153:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18988b(true);
                    }
                    C4834a.this.m21763c().m21893a(true);
                    break;
                case 4169:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19003m(message);
                    }
                    break;
                case 4171:
                    int i11 = message.arg1;
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18988b(i11 > 0);
                    }
                    break;
                case 4172:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19000j(message);
                    }
                    break;
                case 4211:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18998h(message);
                    }
                    break;
                case 4212:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19004n(message);
                    }
                    break;
                case 4213:
                    C7369k.m38753r().f35163s = true;
                    C7370l.getInstance().m38780a(C4665a.m20958c().m20959a());
                    break;
                case 4214:
                    C7369k.m38753r().f35163s = false;
                    C7370l.getInstance().m38779a();
                    break;
                case 4219:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18980a(message.arg1);
                    }
                    break;
                case 4383:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19005o(message);
                    }
                    break;
                case 4384:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19001k(message);
                    }
                    break;
                case 4385:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19011y(message);
                    }
                    break;
                case 4402:
                    C4834a.this.m21763c().m21892a(message.arg1);
                    break;
                case 4404:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19002l(message);
                    }
                    break;
                case 4405:
                    C4834a.this.m21763c().m21897c(message.arg1);
                    break;
                case 4413:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18988b(false);
                    }
                    C4834a.this.m21763c().m21893a(false);
                    break;
                case 4417:
                    if (message.arg1 == 1) {
                        C4834a.this.m21761b(message.arg2);
                    }
                    break;
                case 4418:
                    C4834a.this.m21752d(message.arg1);
                    break;
                case 4420:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18993d(message);
                    }
                    break;
                case 4422:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18997g(message);
                    }
                    break;
                case 4423:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19009s(message);
                    }
                    break;
                case 4424:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19006p(message);
                    }
                    break;
                case 4429:
                    C4834a.this.m21763c().m21898c(message.arg1 == 0);
                    C4834a.this.m21776n();
                    break;
                case 4432:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18986b(message.arg1);
                    }
                    break;
                case 4433:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19010t(message);
                    }
                    break;
                case 4437:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18981a(message.arg1, message.arg2);
                    }
                    break;
                case 4475:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18987b(message);
                    }
                    break;
                case 4612:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo18999i(message);
                    }
                    break;
                case 4613:
                    if (C4834a.this.f22804a != null) {
                        C4834a.this.f22804a.mo19007q(message);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.a$b */
    public class b extends AbstractC4584a {
        public b() {
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "Light-Naving-RP";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public boolean isPersist() {
            return true;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public boolean mustOnMainThread() {
            return true;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 1) {
                LogUtil.m37974e(C4834a.f22802g, "RP_NORMAL_START");
                if (C4834a.this.f22804a != null) {
                    C4834a.this.f22804a.mo18989c();
                    return;
                }
                return;
            }
            if (i10 == 5) {
                LogUtil.m37974e(C4834a.f22802g, "RP_NORMAL_CANCLE");
                return;
            }
            if (i10 == 145) {
                LogUtil.m37974e(C4834a.f22802g, "SYNC_OPERATION");
                if (C4834a.this.f22804a != null) {
                    C4834a.this.f22804a.mo18985b();
                    return;
                }
                return;
            }
            if (i10 == 97) {
                LogUtil.m37974e(C4834a.f22802g, "onRoutePlan IPO_NORMAL_SUCCESS");
                if (C4834a.this.f22804a != null) {
                    C4834a.this.f22804a.mo18994e();
                    return;
                }
                return;
            }
            if (i10 != 98) {
                return;
            }
            LogUtil.m37974e(C4834a.f22802g, "IPO_NORMAL_FAILED");
            if (C4834a.this.f22804a != null) {
                C4834a.this.f22804a.mo18992d();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.a$c */
    public class c implements InterfaceC4542b {
        public c(C4834a c4834a) {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(C4834a.f22802g, "bnObserver type:" + i10 + ",event:" + i11);
            }
            if (1 == i10 && LogUtil.LOGGABLE && obj != null && (obj instanceof InterfaceC4581e.c)) {
                String str = C4834a.f22802g;
                StringBuilder sb2 = new StringBuilder("TYPE_ROUTE_PLAN mFailType:");
                InterfaceC4581e.c cVar = (InterfaceC4581e.c) obj;
                sb2.append(cVar.f21857a);
                sb2.append(",mFailText:");
                sb2.append(cVar.f21858b);
                LogUtil.m37974e(str, sb2.toString());
            }
        }
    }

    private C4834a() {
        LogUtil.m37974e(f22802g, "--BNLightNaviManager");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m21752d(int i10) {
        String str = f22802g;
        LogUtil.m37974e(str, "handleMainSlaveViaductResultMsg source:" + i10);
        if (i10 == 3) {
            if (C5388a.m25907f().m25909a().m25924c() == 0 || C5388a.m25907f().m25909a().m25924c() == 1) {
                C5388a.m25907f().m25909a().m25922b(1);
            } else {
                C5388a.m25907f().m25909a().m25922b(3);
            }
        } else if (i10 == 4) {
            if (C5388a.m25907f().m25909a().m25924c() == 0 || C5388a.m25907f().m25909a().m25924c() == 1) {
                C5388a.m25907f().m25909a().m25922b(1);
            } else {
                C5388a.m25907f().m25909a().m25922b(3);
            }
        } else if (i10 == 5) {
            if (C5388a.m25907f().m25909a().m25924c() == 0 || C5388a.m25907f().m25909a().m25924c() == 2) {
                C5388a.m25907f().m25909a().m25922b(2);
            } else {
                C5388a.m25907f().m25909a().m25922b(3);
            }
        } else if (i10 == 6) {
            if (C5388a.m25907f().m25909a().m25924c() == 0 || C5388a.m25907f().m25909a().m25924c() == 2) {
                C5388a.m25907f().m25909a().m25922b(2);
            } else {
                C5388a.m25907f().m25909a().m25922b(2);
            }
        } else if (i10 == 7) {
            LogUtil.m37974e(str, "handleMainSlaveViaductResultMsg UNKNOWN_ROUTE_PLAN_RESULT");
        }
        m21753e(i10);
    }

    /* JADX INFO: renamed from: e */
    private void m21753e(int i10) {
        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C4665a.m20958c().m20959a().getResources().getStringArray(C4662R.array.main_aux_bridge_change_ret)[i10 - 3]);
        InterfaceC4847a interfaceC4847a = this.f22804a;
        if (interfaceC4847a != null) {
            interfaceC4847a.mo18990c(i10);
        }
    }

    public static C4834a getInstance() {
        if (f22803h == null) {
            synchronized (C4834a.class) {
                try {
                    if (f22803h == null) {
                        f22803h = new C4834a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22803h;
    }

    /* JADX INFO: renamed from: a */
    public void m21756a(float f10) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN) {
            m21763c().m21895b((int) (((double) f10) * 3.6d));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21761b(int i10) {
        Bundle bundle = new Bundle();
        if (!JNIGuidanceControl.getInstance().getViaPoint(i10, bundle)) {
            LogUtil.m37974e(f22802g, "onArriveViaPoint: Error --> GetViaPoint returns false");
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f22802g, "onArriveViaPoint: index --> " + i10 + ", bundle: " + bundle);
        }
        int i11 = (int) (bundle.getDouble("x") * 100000.0d);
        int i12 = (int) (bundle.getDouble("y") * 100000.0d);
        bundle.getInt(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        EnumC5120b.INSTANCE.m23661a(new GeoPoint(i11, i12));
    }

    /* JADX INFO: renamed from: c */
    public C4846a m21763c() {
        C4846a c4846a = this.f22806c;
        return c4846a == null ? new C4846a() : c4846a;
    }

    /* JADX INFO: renamed from: f */
    public void m21768f() {
        C4845l c4845l = this.f22805b;
        if (c4845l != null) {
            c4845l.m21884c();
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m21769g() {
        return m21763c().m21899c();
    }

    /* JADX INFO: renamed from: h */
    public boolean m21770h() {
        return m21763c().m21900d();
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m21771i() {
        C4845l c4845l = this.f22805b;
        if (c4845l == null) {
            return false;
        }
        return c4845l.m21886e();
    }

    /* JADX INFO: renamed from: j */
    public boolean m21772j() {
        return m21755a() > m21760b();
    }

    /* JADX INFO: renamed from: k */
    public boolean m21773k() {
        return m21763c().m21901e();
    }

    /* JADX INFO: renamed from: l */
    public boolean m21774l() {
        return m21770h() && m21769g();
    }

    /* JADX INFO: renamed from: m */
    public void m21775m() {
        LogUtil.m37974e(f22802g, "unInit");
        BNRoutePlaner.getInstance().m20490b(this.f22808e);
        C7439b.m39159b(this.f22807d);
        BNRoutePlaner.getInstance().deleteObserver(this.f22809f);
        C7370l.getInstance().m38779a();
        C4845l c4845l = this.f22805b;
        if (c4845l != null) {
            c4845l.m21888g();
        }
        this.f22805b = null;
        this.f22806c = null;
        f22803h = null;
        this.f22804a = null;
    }

    /* JADX INFO: renamed from: n */
    public void m21776n() {
        if (this.f22804a != null) {
            this.f22804a.mo18982a(m21755a(), m21773k() && m21772j() && m21774l(), m21773k());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m21764c(int i10) {
        C4845l c4845l = this.f22805b;
        if (c4845l != null) {
            c4845l.m21881a(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m21765c(boolean z10) {
        InterfaceC4847a interfaceC4847a = this.f22804a;
        if (interfaceC4847a != null) {
            interfaceC4847a.mo18984a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21750a(Bundle bundle) {
        JNIGuidanceControl.getInstance().getRemainRouteInfo(bundle);
    }

    /* JADX INFO: renamed from: a */
    public boolean m21759a(int i10) {
        return C4835b.m21777c().m21778a(i10) > 0;
    }

    /* JADX INFO: renamed from: a */
    public void m21758a(boolean z10) {
        m21764c(z10 ? 2 : -1);
    }

    /* JADX INFO: renamed from: a */
    public int m21755a() {
        return m21763c().m21891a();
    }

    /* JADX INFO: renamed from: a */
    public void m21757a(InterfaceC4847a interfaceC4847a) {
        this.f22804a = interfaceC4847a;
    }

    /* JADX INFO: renamed from: e */
    public void m21767e() {
        this.f22805b = new C4845l();
        this.f22806c = new C4846a();
        C7439b.m39156a(this.f22807d);
        BNRoutePlaner.getInstance().m20481a(this.f22808e, true);
        BNRoutePlaner.getInstance().addObserver(this.f22809f);
    }

    /* JADX INFO: renamed from: b */
    public int m21760b() {
        return m21763c().m21894b();
    }

    /* JADX INFO: renamed from: b */
    public void m21762b(boolean z10) {
        m21763c().m21896b(z10);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC4848b m21766d() {
        C4845l c4845l = this.f22805b;
        if (c4845l != null) {
            return c4845l.m21883b();
        }
        return null;
    }
}
