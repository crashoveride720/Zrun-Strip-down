package com.baidu.navisdk.pronavi.logic.service.highway.servicearea;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.service.C4928a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.pronavi.model.C5251g;
import com.baidu.navisdk.module.pronavi.model.C5253i;
import com.baidu.navisdk.module.routeresultbase.view.template.selector.C5334a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p743y0.C20365c;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5830b {

    /* JADX INFO: renamed from: a */
    private final C5466i f27888a;

    /* JADX INFO: renamed from: b */
    private volatile int f27889b;

    /* JADX INFO: renamed from: c */
    private volatile int f27890c;

    /* JADX INFO: renamed from: d */
    private volatile int f27891d;

    /* JADX INFO: renamed from: e */
    private volatile int f27892e;

    /* JADX INFO: renamed from: f */
    private volatile int f27893f;

    /* JADX INFO: renamed from: g */
    private volatile C20365c<String> f27894g;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo28412a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.b$c */
    public static final class c extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList<C5249e> f27895a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5830b f27896b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ b f27897c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f27898d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ArrayList<C5249e> f27899e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ArrayList<C5249e> arrayList, C5830b c5830b, b bVar, boolean z10, ArrayList<C5249e> arrayList2) {
            super("handleResultOnMainThread-callback", null);
            this.f27895a = arrayList;
            this.f27896b = c5830b;
            this.f27897c = bVar;
            this.f27898d = z10;
            this.f27899e = arrayList2;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "handlePullDatasDone");
            }
            ArrayList<C5249e> arrayList = this.f27895a;
            C5830b c5830b = this.f27896b;
            b bVar = this.f27897c;
            boolean z10 = this.f27898d;
            ArrayList<C5249e> arrayList2 = this.f27899e;
            synchronized (this) {
                try {
                    if (arrayList.isEmpty()) {
                        c5830b.m28438c();
                    }
                    C5253i c5253i = new C5253i();
                    c5253i.m24988a(c5830b.f27894g);
                    c5253i.m24994d(c5830b.f27889b);
                    c5253i.m24987a(c5830b.f27893f);
                    c5253i.m24990b(c5830b.f27892e);
                    c5253i.m24992c(c5830b.f27891d);
                    c5253i.m24996e(c5830b.f27890c);
                    c5830b.f27888a.m26471a(c5253i);
                    c5830b.f27888a.m26477b(arrayList);
                    if (bVar != null) {
                        bVar.mo28412a();
                    }
                    if (z10) {
                        c5830b.m28431a(arrayList2);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        }
    }

    static {
        new a(null);
    }

    public C5830b(C5466i c5466i) {
        c5466i.getClass();
        this.f27888a = c5466i;
        this.f27894g = new C20365c<>();
    }

    /* JADX INFO: renamed from: b */
    private final boolean m28436b() {
        boolean z10 = C5369b.m25766i().mo21373f() && C5369b.m25766i().mo21367a() == 0;
        boolean zM21675b = EnumC4802b.FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO.m21675b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighServicePanelRepository", "isShowEmptyParkingSpaceInfoScene--> isCar-->" + z10 + ", FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO is -->" + zM21675b);
        }
        return z10 && zM21675b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m28438c() {
        this.f27890c = 0;
        this.f27889b = 0;
        this.f27891d = 0;
        this.f27892e = 0;
        this.f27893f = 0;
        this.f27888a.m26480c((C5249e) null);
        this.f27888a.m26483d((C5249e) null);
        this.f27888a.m26475b((C5249e) null);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m28445a(boolean z10, b bVar) {
        ArrayList<Bundle> arrayList;
        long j10;
        int i10;
        C5251g.c cVarM24916d;
        try {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> isPullAll= " + z10);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList<Bundle> arrayList2 = new ArrayList<>();
            boolean subscribeListData = JNIGuidanceControl.getInstance().getSubscribeListData(arrayList2);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> getSubscribeListData from JNI 耗时： " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", 共拉取数据(条)： " + arrayList2.size());
            }
            if (!subscribeListData) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> getSubscribeListData return false!");
                }
                m28432a(new ArrayList<>(), null, z10, new ArrayList<>());
                return;
            }
            if (arrayList2.isEmpty()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> subscribeList.isEmpty, return false!");
                }
                m28432a(new ArrayList<>(), null, z10, new ArrayList<>());
                return;
            }
            if (C5334a.m25457b() != null && enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("pullAllServiceAreaDatas-> sSubscribedIds:");
                for (String str : C5334a.m25457b()) {
                    str.getClass();
                    sb2.append(", " + str);
                }
                EnumC7268i.PRO_NAV.m38122e("RGHighServicePanelRepository", sb2.toString());
            }
            ArrayList<C5249e> arrayList3 = new ArrayList<>();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<C5249e> arrayList5 = new ArrayList<>();
            m28438c();
            this.f27888a.m26487g().clear();
            this.f27888a.m26469a(m28425a());
            this.f27894g = this.f27888a.m26491k().m24995e();
            int size = arrayList2.size();
            int i11 = 0;
            boolean z11 = false;
            while (i11 < size) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d() && arrayList2.get(i11) != null) {
                    enumC7268i2.m38122e("RGHighServicePanelRepository", "高速详情面板Item: " + arrayList2.get(i11));
                }
                if (arrayList2.get(i11) != null) {
                    Bundle bundle = arrayList2.get(i11);
                    bundle.getClass();
                    C5249e c5249eM28427a = m28427a(bundle);
                    arrayList3.add(c5249eM28427a);
                    if (!m28433a(c5249eM28427a)) {
                        if (c5249eM28427a.m24889s() == 4 && c5249eM28427a.m24892v() && !TextUtils.isEmpty(c5249eM28427a.m24881k())) {
                            this.f27888a.m26487g().add(c5249eM28427a);
                        }
                        if (c5249eM28427a.m24889s() == 1) {
                            this.f27890c++;
                        } else if (c5249eM28427a.m24889s() == 4) {
                            this.f27889b++;
                            if (c5249eM28427a.m24859b(2)) {
                                this.f27893f++;
                                if (enumC7268i2.m38120d()) {
                                    enumC7268i2.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> 第" + this.f27893f + "个充电站(普通服务区)： " + c5249eM28427a);
                                }
                            }
                            if (this.f27888a.m26494n() == null) {
                                this.f27888a.m26483d(c5249eM28427a);
                                if (enumC7268i2.m38120d()) {
                                    enumC7268i2.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> 记录最近的服务区： " + this.f27888a.m26494n());
                                }
                            }
                        } else if (c5249eM28427a.m24889s() == 3 || c5249eM28427a.m24889s() == 5) {
                            this.f27891d++;
                            if (this.f27888a.m26493m() == null) {
                                this.f27888a.m26480c(c5249eM28427a);
                                if (enumC7268i2.m38120d()) {
                                    enumC7268i2.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> 记录最近的服务区： " + this.f27888a.m26493m());
                                }
                            }
                        } else if (c5249eM28427a.m24889s() == 7) {
                            this.f27889b++;
                            this.f27893f++;
                            if (enumC7268i2.m38120d()) {
                                enumC7268i2.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> 第" + this.f27893f + "个充电站(充电站服务区融合)： " + c5249eM28427a);
                            }
                            C4878b c4878b = (C4878b) c5249eM28427a.m24848a("charge_station_info");
                            if (c4878b != null && c4878b.m22105s()) {
                                this.f27888a.m26484d(true);
                            }
                            if (this.f27888a.m26494n() == null) {
                                this.f27888a.m26483d(c5249eM28427a);
                                if (enumC7268i2.m38120d()) {
                                    enumC7268i2.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> 记录最近的服务区： " + this.f27888a.m26494n());
                                }
                            }
                            if (this.f27888a.m26492l() == null) {
                                this.f27888a.m26475b(c5249eM28427a);
                                if (enumC7268i2.m38120d()) {
                                    enumC7268i2.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> 记录最近的服务区： " + this.f27888a.m26492l());
                                }
                            }
                        }
                        if (!z11 && c5249eM28427a.m24889s() != 3 && c5249eM28427a.m24889s() != 5) {
                            arrayList5.add(c5249eM28427a);
                        }
                        z11 = !z10 && arrayList5.size() >= 2;
                        if (!this.f27894g.isEmpty() && this.f27894g.contains(c5249eM28427a.m24878i())) {
                            arrayList4.add(String.valueOf(c5249eM28427a.m24878i()));
                            if (enumC7268i2.m38120d()) {
                                enumC7268i2.m38122e("RGHighServicePanelRepository", "当前路线仍存在已订阅的站点：" + c5249eM28427a);
                            }
                        }
                        if (C5334a.m25457b() != null) {
                            if (enumC7268i2.m38120d()) {
                                enumC7268i2.m38122e("RGHighServicePanelRepository", "data: " + c5249eM28427a);
                            }
                            C5251g c5251gM24860c = c5249eM28427a.m24860c();
                            if (c5251gM24860c != null && (cVarM24916d = c5251gM24860c.m24916d()) != null) {
                                i10 = i11;
                                j10 = jCurrentTimeMillis;
                                Bundle bundleM38255a = C7286r.m38255a((int) cVarM24916d.m24943a(), (int) cVarM24916d.m24945b());
                                double d10 = bundleM38255a.getDouble("LLx");
                                double d11 = bundleM38255a.getDouble("LLy");
                                int iM24888r = c5249eM28427a.m24888r();
                                C15518n0 c15518n0 = C15518n0.f83341a;
                                arrayList = arrayList2;
                                double d12 = 10000;
                                if (C5334a.m25456a(String.format("%.0f_%.0f_%d", Arrays.copyOf(new Object[]{Double.valueOf(d10 * d12), Double.valueOf(d12 * d11), Integer.valueOf(iM24888r)}, 3)))) {
                                    c5249eM28427a.m24863c(true);
                                    arrayList4.add(String.valueOf(c5249eM28427a.m24878i()));
                                    if (enumC7268i2.m38120d()) {
                                        enumC7268i2.m38122e("RGHighServicePanelRepository", "当前路线存在已订阅的站点：" + c5249eM28427a);
                                    }
                                }
                            }
                        }
                    }
                    arrayList = arrayList2;
                    j10 = jCurrentTimeMillis;
                    i10 = i11;
                } else {
                    arrayList = arrayList2;
                    j10 = jCurrentTimeMillis;
                    i10 = i11;
                }
                i11 = i10 + 1;
                jCurrentTimeMillis = j10;
                arrayList2 = arrayList;
            }
            long j11 = jCurrentTimeMillis;
            if (this.f27888a.m26487g().size() > 0 && this.f27888a.m26488h().size() > 0) {
                C6784b.m34169g0().m34233j().m20786j().m19141e("RGHighwayPanelService").m19123a(800003).m19126a();
            }
            C5334a.m25455a();
            this.f27894g.addAll(arrayList4);
            ArrayList<C5249e> value = this.f27888a.m26473b().getValue();
            if (value != null) {
                value.clear();
            }
            ArrayList<C5249e> value2 = this.f27888a.m26473b().getValue();
            if (value2 != null) {
                value2.addAll(arrayList3);
            }
            this.f27888a.m26472a(arrayList3);
            this.f27888a.m26478b(arrayList5.size() > 0 && z10);
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas-> 拉取数据总耗时：" + (System.currentTimeMillis() - j11) + ", size of allServiceAreaList = " + arrayList3.size());
            }
            m28432a(arrayList5, bVar, z10, new ArrayList<>(arrayList3));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m28435b(C5249e c5249e) {
        C4878b c4878bM36465c = C6932d.m36465c(c5249e.m24878i());
        if (c4878bM36465c == null) {
            return;
        }
        c5249e.m24857b("charge_station_info", c4878bM36465c);
        if (c5249e.m24889s() == 6) {
            if (c4878bM36465c.m22090f() == 3) {
                c5249e.m24865d(1);
            } else if (c4878bM36465c.m22090f() == 5) {
                c5249e.m24865d(2);
            } else {
                c5249e.m24865d(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28444a(boolean z10) {
        m28445a(z10, (b) null);
    }

    /* JADX INFO: renamed from: a */
    private final C5249e m28427a(Bundle bundle) {
        C5249e c5249e = new C5249e();
        String string = bundle.getString("strUniqueId");
        c5249e.m24872f(string);
        C20365c<String> c20365cM24995e = this.f27888a.m26491k().m24995e();
        string.getClass();
        c5249e.m24863c(c20365cM24995e.contains(string));
        int i10 = bundle.getInt("enType");
        c5249e.m24874g(i10);
        int i11 = bundle.getInt("enSubType");
        c5249e.m24871f(i11);
        c5249e.m24879i(bundle.getString("uid"));
        c5249e.m24856b(bundle.getString("dynaInfo"));
        c5249e.m24853a(m28429a(i11));
        c5249e.m24875g(bundle.getString("strName"));
        c5249e.m24866d(bundle.getString("strExitIDName"));
        String string2 = bundle.getString("strExitDrName");
        string2.getClass();
        String strM28428a = m28428a(string2);
        c5249e.m24862c(strM28428a);
        String string3 = bundle.getString("strExitRoadName");
        string3.getClass();
        String strM28428a2 = m28428a(string3);
        c5249e.m24869e(strM28428a2);
        c5249e.m24861c(bundle.getInt("unAddDist"));
        double d10 = bundle.getDouble("x", 0.0d);
        double d11 = bundle.getDouble("y", 0.0d);
        double d12 = ComplexPt.TEN_THOUSAND;
        c5249e.m24852a(new GeoPoint((int) (d10 * d12), (int) (d11 * d12)));
        c5249e.m24850a(this.f27888a.m26482d());
        if (i10 == 2 || i10 == 3 || i10 == 5) {
            if (C7283p0.m38228d(strM28428a)) {
                strM28428a = strM28428a2;
            }
            c5249e.m24875g(strM28428a);
        }
        if (i10 == 6 || i10 == 7) {
            m28435b(c5249e);
        }
        if (i10 == 4) {
            boolean z10 = bundle.getBoolean("parkingAvailable");
            String string4 = bundle.getString("strUID");
            c5249e.m24858b(z10);
            c5249e.m24877h(string4);
            if (m28436b() && z10 && !TextUtils.isEmpty(string4)) {
                c5249e.m24854a(EnumC5120b.INSTANCE.m23668a(string4));
                c5249e.m24865d(1);
            }
        }
        c5249e.m24851a(new C4928a(bundle.getInt("stationStatus"), bundle.getInt("brand"), bundle.getInt(AnnotatedPrivateKey.LABEL), bundle.getInt("gasType")));
        return c5249e;
    }

    /* JADX INFO: renamed from: a */
    private final List<Integer> m28429a(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 2) != 0) {
            arrayList.add(2);
        }
        if ((i10 & 32) != 0) {
            arrayList.add(32);
        }
        if ((i10 & 16) != 0) {
            arrayList.add(16);
        }
        if ((i10 & 4) != 0) {
            arrayList.add(4);
        }
        if ((i10 & 8) != 0) {
            arrayList.add(8);
        }
        if ((i10 & 1) != 0) {
            arrayList.add(1);
        }
        if ((i10 & 256) != 0) {
            arrayList.add(256);
        }
        if ((i10 & 128) != 0) {
            arrayList.add(128);
        }
        if ((i10 & 64) != 0) {
            arrayList.add(64);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m28433a(C5249e c5249e) {
        if (c5249e.m24889s() == 2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas isBadData-> 入口直接跳过");
            }
            this.f27892e++;
            return true;
        }
        if (c5249e.m24889s() != 3 && c5249e.m24889s() != 5) {
            if (c5249e.m24889s() == 6) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas isBadData-> 单独的充电站，直接过滤");
                }
                return true;
            }
            if (c5249e.m24889s() == 7) {
                C4878b c4878b = (C4878b) c5249e.m24848a("charge_station_info");
                EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas AREA_TYPE_CHARGE_SERVICE: " + c4878b);
                }
                if (c4878b == null) {
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas isBadData-> 没有获取到充电站数据，展示默认ui\n data = " + c5249e);
                    }
                    c5249e.m24874g(4);
                } else if ((c4878b.m22088e().m22131h() <= 0 && c4878b.m22088e().m22123d() <= 0) || TextUtils.isEmpty(c4878b.m22098l())) {
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas isBadData-> 充电站快慢充总数都为0或者充电站名称为空，展示默认ui\n data = " + c5249e);
                    }
                    c5249e.m24874g(4);
                }
            }
        } else if (C7283p0.m38228d(c5249e.m24867e()) && C7283p0.m38228d(c5249e.m24873g())) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas isBadData-> 出口没有道路名和方向名，直接过滤");
            }
            return true;
        }
        if (c5249e.m24847a() > 0 && c5249e.m24847a() - this.f27888a.m26482d() > 0) {
            return false;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("RGHighServicePanelRepository", "pullAllServiceAreaDatas isBadData-> 积算距离为负数，抛弃该服务区!, data.getAddDist()= " + c5249e.m24847a() + ", mCurAddDist= " + this.f27888a.m26482d());
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private final String m28428a(String str) {
        if (C7283p0.m38228d(str)) {
            return str;
        }
        if (C19606c0.m93814G(str, "方向", false, 2, null)) {
            str = str.substring(0, C19614g0.m93928s0(str, "方向", 0, false, 6, null));
        }
        String str2 = str;
        return C19614g0.m93895a0(str2, SystemInfoUtil.COMMA, false, 2, null) ? C19606c0.m93824Q(str2, SystemInfoUtil.COMMA, " ", false, 4, null) : str2;
    }

    /* JADX INFO: renamed from: a */
    private final int m28425a() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getVehicleInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighServicePanelRepository", "getAddDist: " + bundle);
        }
        return bundle.getInt("vehicle_angle_add_dist");
    }

    /* JADX INFO: renamed from: a */
    private final synchronized void m28432a(ArrayList<C5249e> arrayList, b bVar, boolean z10, ArrayList<C5249e> arrayList2) throws Throwable {
        try {
            try {
                C7418c.m39119a().mo18732a((AbstractC7421f) new c(arrayList, this, bVar, z10, arrayList2), new C7420e(2, 0));
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28431a(ArrayList<C5249e> arrayList) {
        C5251g.c cVarM24916d;
        C5251g.a aVarM24903a;
        C5251g.a aVarM24903a2;
        C5251g.a aVarM24903a3;
        C5251g.a aVarM24903a4;
        C5251g.a aVarM24903a5;
        C5251g.a aVarM24903a6;
        C5251g.c cVarM24916d2;
        C5251g.c cVarM24916d3;
        BNDynamicOverlay dynamicOverlay = BNMapController.getDynamicOverlay();
        dynamicOverlay.hideAll(1005);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            for (C5249e c5249e : arrayList) {
                if (c5249e != null && (c5249e.m24889s() == 4 || c5249e.m24889s() == 7)) {
                    C5251g c5251gM24860c = c5249e.m24860c();
                    if (c5251gM24860c != null && (cVarM24916d = c5251gM24860c.m24916d()) != null && cVarM24916d.m24947c()) {
                        C4873b c4873b = new C4873b();
                        C5251g c5251gM24860c2 = c5249e.m24860c();
                        String strM24939e = null;
                        Double dValueOf = (c5251gM24860c2 == null || (cVarM24916d3 = c5251gM24860c2.m24916d()) == null) ? null : Double.valueOf(cVarM24916d3.m24943a());
                        dValueOf.getClass();
                        double dDoubleValue = dValueOf.doubleValue();
                        C5251g c5251gM24860c3 = c5249e.m24860c();
                        Double dValueOf2 = (c5251gM24860c3 == null || (cVarM24916d2 = c5251gM24860c3.m24916d()) == null) ? null : Double.valueOf(cVarM24916d2.m24945b());
                        dValueOf2.getClass();
                        c4873b.m22037a(new C7505c(dDoubleValue, dValueOf2.doubleValue()));
                        c4873b.m22038a(c5249e.m24878i());
                        C5251g c5251gM24860c4 = c5249e.m24860c();
                        Integer numValueOf = (c5251gM24860c4 == null || (aVarM24903a6 = c5251gM24860c4.m24903a()) == null) ? null : Integer.valueOf(aVarM24903a6.m24935c());
                        numValueOf.getClass();
                        c4873b.m22042b(numValueOf.intValue());
                        C5251g c5251gM24860c5 = c5249e.m24860c();
                        String strM24938d = (c5251gM24860c5 == null || (aVarM24903a5 = c5251gM24860c5.m24903a()) == null) ? null : aVarM24903a5.m24938d();
                        C5251g c5251gM24860c6 = c5249e.m24860c();
                        String strValueOf = String.valueOf((c5251gM24860c6 == null || (aVarM24903a4 = c5251gM24860c6.m24903a()) == null) ? null : Integer.valueOf(aVarM24903a4.m24929a()));
                        C5251g c5251gM24860c7 = c5249e.m24860c();
                        String strValueOf2 = String.valueOf((c5251gM24860c7 == null || (aVarM24903a3 = c5251gM24860c7.m24903a()) == null) ? null : Integer.valueOf(aVarM24903a3.m24940f()));
                        C5251g c5251gM24860c8 = c5249e.m24860c();
                        String strM24932b = (c5251gM24860c8 == null || (aVarM24903a2 = c5251gM24860c8.m24903a()) == null) ? null : aVarM24903a2.m24932b();
                        C5251g c5251gM24860c9 = c5249e.m24860c();
                        if (c5251gM24860c9 != null && (aVarM24903a = c5251gM24860c9.m24903a()) != null) {
                            strM24939e = aVarM24903a.m24939e();
                        }
                        c4873b.m22040a(strM24938d, strValueOf, strValueOf2, strM24932b, strM24939e);
                        arrayList2.add(c4873b);
                    }
                }
            }
        }
        dynamicOverlay.setDataSet(1005, (List<C4873b>) arrayList2);
        dynamicOverlay.showAll(1005);
    }
}
