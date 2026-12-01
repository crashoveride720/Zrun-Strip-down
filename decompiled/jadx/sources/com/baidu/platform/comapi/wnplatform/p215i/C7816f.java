package com.baidu.platform.comapi.wnplatform.p215i;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;
import com.baidu.mapsdkplatform.comapi.map.MessageCenter;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p186g.C7713e;
import com.baidu.platform.comapi.walknavi.p186g.C7715g;
import com.baidu.platform.comapi.walknavi.p186g.C7716h;
import com.baidu.platform.comapi.walknavi.p199k.C7759b;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7762a;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7763b;
import com.baidu.platform.comapi.wnplatform.model.C7842j;
import com.baidu.platform.comapi.wnplatform.model.datastruct.C7836a;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7796b;
import com.baidu.platform.comapi.wnplatform.p218k.InterfaceC7828b;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.i.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7816f extends AbstractC7698a {

    /* JADX INFO: renamed from: a */
    private static int f38091a;

    /* JADX INFO: renamed from: b */
    private List<InterfaceC7811a> f38092b;

    /* JADX INFO: renamed from: c */
    private List<InterfaceC7813c> f38093c;

    /* JADX INFO: renamed from: d */
    private List<InterfaceC7812b> f38094d;

    /* JADX INFO: renamed from: e */
    private Handler f38095e = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: f */
    private InterfaceC7828b f38096f = new b();

    /* JADX INFO: renamed from: g */
    private InterfaceC7796b f38097g = new c();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.i.f$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        @SuppressLint({"HandlerLeak"})
        public void handleMessage(Message message) {
            C7759b c7759b;
            int i10 = message.what;
            if (i10 == 4098) {
                C7816f.this.m42074f(message);
                C7842j.m42232a().m42233a(message.what, message.arg1, message.arg2, null);
                return;
            }
            if (i10 == 4113) {
                Bundle bundle = new Bundle();
                if (C7699b.m41013m().m41116r().m41955i(bundle)) {
                    C7699b.m41013m().m41096f().m42191g(bundle);
                    C7842j.m42232a().m42233a(message.what, message.arg1, message.arg2, bundle);
                    if (C7816f.this.f38092b != null) {
                        for (InterfaceC7811a interfaceC7811a : C7816f.this.f38092b) {
                            if (interfaceC7811a != null) {
                                interfaceC7811a.onNaviLocationUpdate();
                            }
                        }
                    }
                    if (C7816f.this.f38094d != null) {
                        Iterator it = C7816f.this.f38094d.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC7812b) it.next()).mo16562a(C7699b.m41013m().m41096f().m42187c());
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i10 == 4116) {
                C7699b.m41013m().m41096f().m42188c(message.arg1);
                if (C7816f.this.f38092b != null) {
                    for (InterfaceC7811a interfaceC7811a2 : C7816f.this.f38092b) {
                        if (interfaceC7811a2 != null) {
                            interfaceC7811a2.onNaviLocationUpdate();
                        }
                    }
                }
                if (C7816f.this.f38094d != null) {
                    Iterator it2 = C7816f.this.f38094d.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC7812b) it2.next()).mo16561a(C7699b.m41013m().m41096f().m42186b());
                    }
                    return;
                }
                return;
            }
            if (i10 == 65301) {
                int i11 = message.arg1;
                if (i11 == 1 || i11 != 0 || C7699b.m41013m().m41020G() == null) {
                    return;
                }
                C7699b.m41013m().m41020G().mo40281n();
                return;
            }
            if (i10 == 4110) {
                C7715g.m41270b(false);
                return;
            }
            if (i10 == 4111) {
                int i12 = message.arg1;
                if (!(C7699b.m41013m().m41020G() instanceof C7759b) || (c7759b = (C7759b) C7699b.m41013m().m41020G()) == null) {
                    return;
                }
                c7759b.m41593a(RouteGuideKind.values()[i12]);
                return;
            }
            switch (i10) {
                case 4100:
                    if (C7816f.this.f38092b != null) {
                        Bundle bundle2 = new Bundle();
                        C7699b.m41013m().m41116r().m41966m(bundle2);
                        for (InterfaceC7811a interfaceC7811a3 : C7816f.this.f38092b) {
                            if (interfaceC7811a3 != null) {
                                interfaceC7811a3.mo16558e(bundle2);
                            }
                        }
                    }
                    break;
                case 4101:
                    if (C7816f.this.f38092b != null) {
                        Bundle bundle3 = new Bundle();
                        C7762a.m41666a(bundle3, 2, message.arg1, message.arg2);
                        C7842j.m42232a().m42233a(message.what, message.arg1, message.arg2, bundle3);
                        for (InterfaceC7811a interfaceC7811a4 : C7816f.this.f38092b) {
                            if (interfaceC7811a4 != null) {
                                interfaceC7811a4.mo16555b(bundle3);
                            }
                        }
                    }
                    break;
                case 4102:
                    if (C7816f.this.f38092b != null) {
                        for (InterfaceC7811a interfaceC7811a5 : C7816f.this.f38092b) {
                            if (interfaceC7811a5 != null) {
                                interfaceC7811a5.mo16556c(null);
                            }
                        }
                    }
                    break;
                default:
                    switch (i10) {
                        case 4105:
                            if (C7816f.this.f38092b != null) {
                                byte[] bArrM41944e = C7699b.m41013m().m41116r().m41944e();
                                for (InterfaceC7811a interfaceC7811a6 : C7816f.this.f38092b) {
                                    if (interfaceC7811a6 != null) {
                                        interfaceC7811a6.mo16554a(bArrM41944e);
                                    }
                                }
                            }
                            break;
                        case 4106:
                            if (C7816f.this.f38092b != null) {
                                Bundle bundleM41945f = C7699b.m41013m().m41116r().m41945f();
                                for (InterfaceC7811a interfaceC7811a7 : C7816f.this.f38092b) {
                                    if (interfaceC7811a7 != null) {
                                        interfaceC7811a7.mo16559f(bundleM41945f);
                                    }
                                }
                            }
                            break;
                        case 4107:
                            if (C7816f.this.f38092b != null) {
                                Bundle bundle4 = new Bundle();
                                C7699b.m41013m().m41052a(bundle4);
                                for (InterfaceC7811a interfaceC7811a8 : C7816f.this.f38092b) {
                                    if (interfaceC7811a8 != null) {
                                        interfaceC7811a8.mo16557d(bundle4);
                                    }
                                }
                            }
                            if (!C7715g.m41271b()) {
                                C7816f.this.m42076h();
                            }
                            break;
                        case 4108:
                            if (C7816f.this.f38092b != null) {
                                Bundle bundle5 = new Bundle();
                                C7699b.m41013m().m41116r().m41953h(bundle5);
                                for (InterfaceC7811a interfaceC7811a9 : C7816f.this.f38092b) {
                                    if (interfaceC7811a9 != null) {
                                        interfaceC7811a9.mo16553a(bundle5);
                                    }
                                }
                            }
                            break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.i.f$b */
    public class b implements InterfaceC7828b {
        public b() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p218k.InterfaceC7828b
        /* JADX INFO: renamed from: a */
        public void mo16560a(C7836a c7836a) {
            C7816f.m42068c();
            new DecimalFormat("######0.00");
            double d10 = c7836a.f38188d;
            double dM42442f = C7699b.m41013m().m41117s().m42442f();
            C7699b.m41013m().m41116r().m41919a(c7836a.f38185a, c7836a.f38186b, c7836a.f38187c, d10, c7836a.f38189e, c7836a.f38190f);
            MapStatus mapStatusM42437c = C7699b.m41013m().m41117s().m42437c();
            if (mapStatusM42437c != null) {
                double d11 = c7836a.f38188d - dM42442f;
                C7713e c7713eM41203d = C7713e.m41203d();
                double dM41272a = C7716h.m41272a(mapStatusM42437c.overlook);
                if (d11 < 0.0d) {
                    d11 += 360.0d;
                }
                c7713eM41203d.m41205a(dM41272a, C7716h.m41272a(d11) - 3.141592653589793d, 0.0d);
            }
            if (C7816f.f38091a % 5 == 0) {
                new StringBuilder("s:").append((int) d10);
                new StringBuilder("r:").append((int) dM42442f);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.i.f$c */
    public class c implements InterfaceC7796b {
        public c() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7796b
        /* JADX INFO: renamed from: a */
        public void mo41981a(WLocData wLocData) {
            if (wLocData == null) {
                return;
            }
            C7699b.m41013m().m41116r().m41924a(wLocData.longitude, wLocData.latitude, wLocData.speed, wLocData.direction, wLocData.accuracy, (float) wLocData.altitude, wLocData.buildingId, wLocData.floorId, wLocData.getLocType(), wLocData.coordType, wLocData.indoorState, wLocData.type, wLocData.networkLocType, wLocData.satellitesNum);
            Bundle bundle = new Bundle();
            bundle.putFloat("gpsSpeed", wLocData.speed);
            bundle.putFloat("gpsDirection", wLocData.direction);
            bundle.putDouble("gpsLongitude", wLocData.longitude);
            bundle.putDouble("gpsLatitude", wLocData.latitude);
            C7842j.m42232a().m42233a(7777, 0, 0, bundle);
        }
    }

    /* JADX INFO: renamed from: c */
    private Bundle m42069c(int i10) {
        return C7699b.m41013m().m41116r().m41946f(i10);
    }

    /* JADX INFO: renamed from: d */
    private void m42071d() {
        MessageCenter.registMessage(4098, this.f38095e);
        MessageCenter.registMessage(4100, this.f38095e);
        MessageCenter.registMessage(4101, this.f38095e);
        MessageCenter.registMessage(4106, this.f38095e);
        MessageCenter.registMessage(4113, this.f38095e);
        MessageCenter.registMessage(4116, this.f38095e);
    }

    /* JADX INFO: renamed from: e */
    private void m42072e() {
        MessageCenter.unregistMessage(4098, this.f38095e);
        MessageCenter.unregistMessage(4100, this.f38095e);
        MessageCenter.unregistMessage(4101, this.f38095e);
        MessageCenter.unregistMessage(4106, this.f38095e);
        MessageCenter.unregistMessage(4113, this.f38095e);
        MessageCenter.unregistMessage(4116, this.f38095e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m42074f(Message message) {
        List<InterfaceC7813c> list = this.f38093c;
        if (list == null) {
            return;
        }
        switch (message.arg1) {
            case 2:
                for (InterfaceC7813c interfaceC7813c : list) {
                    if (interfaceC7813c != null) {
                        interfaceC7813c.mo40264b(message);
                    }
                }
                C7715g.m41268a().mo41197c();
                break;
            case 3:
                for (InterfaceC7813c interfaceC7813c2 : list) {
                    if (interfaceC7813c2 != null) {
                        interfaceC7813c2.mo40267c(message);
                    }
                }
                C7715g.m41268a().mo41198d();
                break;
            case 4:
                C7699b.m41013m().m41096f().m42183a(m42069c(1), 1);
                C7699b.m41013m().m41096f().m42184a(C7699b.m41013m().m41116r().m41967m());
                List<InterfaceC7813c> list2 = this.f38093c;
                if (list2 != null) {
                    for (InterfaceC7813c interfaceC7813c3 : list2) {
                        if (interfaceC7813c3 != null) {
                            interfaceC7813c3.mo40256a(message);
                        }
                    }
                }
                break;
            case 5:
                for (InterfaceC7813c interfaceC7813c4 : list) {
                    if (interfaceC7813c4 != null) {
                        interfaceC7813c4.mo40272e(message);
                    }
                }
                break;
            case 6:
                for (InterfaceC7813c interfaceC7813c5 : list) {
                    if (interfaceC7813c5 != null) {
                        interfaceC7813c5.onIndoorEnd(message);
                    }
                }
                break;
            case 7:
                if (C7713e.m41203d().m41224f()) {
                    C7715g.m41268a().mo41201g();
                } else {
                    List<InterfaceC7813c> list3 = this.f38093c;
                    if (list3 != null) {
                        for (InterfaceC7813c interfaceC7813c6 : list3) {
                            if (interfaceC7813c6 != null) {
                                interfaceC7813c6.onFinalEnd(message);
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m42075g() {
        MessageCenter.unregistMessage(4098, this.f38095e);
        MessageCenter.unregistMessage(4100, this.f38095e);
        MessageCenter.unregistMessage(4101, this.f38095e);
        MessageCenter.unregistMessage(4102, this.f38095e);
        MessageCenter.unregistMessage(4105, this.f38095e);
        MessageCenter.unregistMessage(4106, this.f38095e);
        MessageCenter.unregistMessage(4107, this.f38095e);
        MessageCenter.unregistMessage(4111, this.f38095e);
        MessageCenter.unregistMessage(4110, this.f38095e);
        MessageCenter.unregistMessage(4108, this.f38095e);
        MessageCenter.unregistMessage(4113, this.f38095e);
        MessageCenter.unregistMessage(4116, this.f38095e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m42076h() {
        if (C7699b.m41013m().m41020G() != null) {
            if (C7699b.m41013m().m41020G().mo40276i() > 0.2d) {
                C7715g.m41268a().mo41193a();
            } else {
                C7715g.m41268a().mo41200f();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42078a(InterfaceC7812b interfaceC7812b) {
        if (interfaceC7812b == null) {
            return;
        }
        if (this.f38094d == null) {
            this.f38094d = new LinkedList();
        }
        this.f38094d.add(interfaceC7812b);
    }

    /* JADX INFO: renamed from: b */
    public void m42080b(InterfaceC7811a interfaceC7811a) {
        List<InterfaceC7811a> list = this.f38092b;
        if (list == null || interfaceC7811a == null) {
            return;
        }
        list.remove(interfaceC7811a);
        this.f38092b = null;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        if (C7699b.m41013m().m41109j() == 3) {
            m42071d();
        } else {
            m42073f();
        }
        int i10 = C7763b.f37668a;
        if (i10 == 1) {
            C7699b.m41013m().m41114p().m42002a(this.f38097g);
            C7699b.m41013m().m41116r().m41954i(1);
        } else if (i10 == 2) {
            C7699b.m41013m().m41116r().m41954i(2);
        } else if (i10 == 3) {
            C7699b.m41013m().m41019F().m42251a(this.f38097g);
            C7699b.m41013m().m41116r().m41954i(3);
        }
        C7699b.m41013m().m41015B().m42174a(this.f38096f);
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        if (C7699b.m41013m().m41109j() == 3) {
            m42072e();
        } else {
            m42075g();
        }
        this.f38095e = null;
        this.f38092b = null;
        this.f38093c = null;
        this.f38094d = null;
        C7699b.m41013m().m41114p().m42006b(this.f38097g);
        this.f38097g = null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m42068c() {
        int i10 = f38091a;
        f38091a = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public void m42082b(InterfaceC7813c interfaceC7813c) {
        List<InterfaceC7813c> list = this.f38093c;
        if (list == null || interfaceC7813c == null) {
            return;
        }
        list.remove(interfaceC7813c);
        this.f38093c = null;
    }

    /* JADX INFO: renamed from: b */
    public void m42081b(InterfaceC7812b interfaceC7812b) {
        List<InterfaceC7812b> list;
        if (interfaceC7812b == null || (list = this.f38094d) == null) {
            return;
        }
        list.remove(interfaceC7812b);
    }

    /* JADX INFO: renamed from: a */
    public void m42077a(InterfaceC7811a interfaceC7811a) {
        if (this.f38092b == null) {
            this.f38092b = new LinkedList();
        }
        this.f38092b.add(interfaceC7811a);
    }

    /* JADX INFO: renamed from: a */
    public void m42079a(InterfaceC7813c interfaceC7813c) {
        if (this.f38093c == null) {
            this.f38093c = new LinkedList();
        }
        this.f38093c.add(interfaceC7813c);
    }

    /* JADX INFO: renamed from: f */
    private void m42073f() {
        MessageCenter.registMessage(65301, this.f38095e);
        MessageCenter.registMessage(4098, this.f38095e);
        MessageCenter.registMessage(4100, this.f38095e);
        MessageCenter.registMessage(4101, this.f38095e);
        MessageCenter.registMessage(4102, this.f38095e);
        MessageCenter.registMessage(4105, this.f38095e);
        MessageCenter.registMessage(4106, this.f38095e);
        MessageCenter.registMessage(4107, this.f38095e);
        MessageCenter.registMessage(4111, this.f38095e);
        MessageCenter.registMessage(4110, this.f38095e);
        MessageCenter.registMessage(4108, this.f38095e);
        MessageCenter.registMessage(4113, this.f38095e);
        MessageCenter.registMessage(4116, this.f38095e);
    }
}
