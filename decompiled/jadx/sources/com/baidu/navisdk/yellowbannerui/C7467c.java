package com.baidu.navisdk.yellowbannerui;

import android.text.TextUtils;
import android.util.SparseIntArray;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.yellowbannerui.config.C7473f;
import com.baidu.navisdk.yellowbannerui.controller.C7474a;
import com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7476a;
import com.baidu.navisdk.yellowtipdata.interfaces.InterfaceC7487a;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;
import com.baidu.navisdk.yellowtipdata.model.data.C7496e;
import com.baidu.navisdk.yellowtipdata.model.data.C7498g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7467c {

    /* JADX INFO: renamed from: a */
    private int f35748a;

    /* JADX INFO: renamed from: b */
    private int f35749b;

    /* JADX INFO: renamed from: c */
    private int f35750c;

    /* JADX INFO: renamed from: d */
    private String f35751d;

    /* JADX INFO: renamed from: e */
    private boolean f35752e;

    /* JADX INFO: renamed from: f */
    private boolean f35753f;

    /* JADX INFO: renamed from: g */
    private final ArrayList<ArrayList<C7495d>> f35754g;

    /* JADX INFO: renamed from: h */
    private final ArrayList<ArrayList<C7495d>> f35755h;

    /* JADX INFO: renamed from: i */
    private volatile C7495d[] f35756i;

    /* JADX INFO: renamed from: j */
    private final HashMap<Integer, String> f35757j;

    /* JADX INFO: renamed from: k */
    private boolean f35758k;

    /* JADX INFO: renamed from: l */
    private boolean f35759l;

    /* JADX INFO: renamed from: m */
    private boolean[] f35760m;

    /* JADX INFO: renamed from: n */
    private boolean[] f35761n;

    /* JADX INFO: renamed from: o */
    private boolean f35762o;

    /* JADX INFO: renamed from: p */
    private boolean f35763p;

    /* JADX INFO: renamed from: q */
    private SparseIntArray f35764q;

    /* JADX INFO: renamed from: r */
    private final a f35765r;

    /* JADX INFO: renamed from: s */
    private C7495d f35766s;

    /* JADX INFO: renamed from: t */
    private C7495d f35767t;

    /* JADX INFO: renamed from: u */
    private boolean f35768u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC7476a f35769v;

    /* JADX INFO: renamed from: w */
    private InterfaceC7487a f35770w;

    /* JADX INFO: renamed from: x */
    private C7473f f35771x;

    /* JADX INFO: renamed from: y */
    private final int f35772y;

    /* JADX INFO: renamed from: z */
    private final int f35773z;

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.c$a */
    public static class a implements Comparator<C7495d> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C7495d c7495d, C7495d c7495d2) {
            return c7495d.m39659b() - c7495d2.m39659b();
        }
    }

    public C7467c(int i10, int i11, InterfaceC7476a interfaceC7476a) {
        this.f35748a = 1;
        this.f35749b = 0;
        this.f35750c = 0;
        this.f35751d = null;
        this.f35752e = false;
        this.f35753f = false;
        this.f35754g = new ArrayList<>();
        this.f35755h = new ArrayList<>();
        this.f35756i = null;
        this.f35757j = new HashMap<>();
        this.f35758k = false;
        this.f35759l = false;
        this.f35760m = null;
        this.f35761n = null;
        this.f35762o = true;
        this.f35763p = false;
        this.f35765r = new a();
        this.f35768u = false;
        this.f35772y = i10;
        this.f35773z = i11;
        this.f35769v = interfaceC7476a;
        m39354r();
    }

    /* JADX INFO: renamed from: A */
    private void m39339A() {
        int[] iArr = new int[3];
        Arrays.fill(iArr, -1);
        C7495d[] c7495dArr = this.f35756i;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "setRouteBannerBgIdArr(), curCarBannerDataArr = " + Arrays.toString(c7495dArr));
        }
        if (c7495dArr == null) {
            return;
        }
        int iMin = Math.min(3, c7495dArr.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            C7495d c7495d = c7495dArr[i10];
            C7498g c7498gM39663c = c7495d == null ? null : c7495d.m39663c();
            iArr[i10] = c7498gM39663c == null ? -1 : c7498gM39663c.m39703b();
        }
    }

    /* JADX INFO: renamed from: B */
    private void m39340B() {
        C7495d[] c7495dArr = new C7495d[3];
        for (int i10 = 0; i10 < 3; i10++) {
            c7495dArr[i10] = m39352h(i10);
        }
        this.f35756i = c7495dArr;
    }

    /* JADX INFO: renamed from: C */
    private void m39341C() {
        C7495d[] c7495dArr = this.f35756i;
        for (int i10 = 0; i10 < 3; i10++) {
            C7495d c7495d = c7495dArr[i10];
            if (c7495d != null && c7495d.m39671e()) {
                ArrayList<C7495d> arrayList = this.f35755h.get(i10);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    if (!arrayList.get(i11).m39671e()) {
                        C7495d c7495d2 = arrayList.get(i11);
                        arrayList.remove(c7495d2);
                        arrayList.add(0, c7495d2);
                        break;
                    }
                }
                if (arrayList.isEmpty()) {
                    c7495dArr[i10] = null;
                } else {
                    C7495d c7495d3 = arrayList.get(0);
                    if (c7495d3 == null || c7495d3.m39671e()) {
                        c7495dArr[i10] = null;
                    } else {
                        c7495dArr[i10] = c7495d3;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private void m39342D() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "updateYBannerData()");
        }
        this.f35762o = true;
        C7474a.m39392c().m39395b();
        m39359w();
        m39353q();
        if (!m39387n()) {
            this.f35766s = null;
        }
        m39357u();
        m39356t();
        m39362z();
    }

    /* JADX INFO: renamed from: a */
    private void m39343a(int i10, C7495d c7495d) {
        if (this.f35755h.size() == 0) {
            m39354r();
        }
        if (c7495d == null || c7495d.m39663c() == null || TextUtils.isEmpty(c7495d.m39663c().m39756r())) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("addYBannerToSingleRoute --> routeIndex:");
            sb2.append(i10);
            sb2.append(",id:");
            sb2.append(c7495d.m39654a());
            sb2.append(",iconType:");
            sb2.append(c7495d.m39663c().m39730h());
            sb2.append(",title:");
            sb2.append(c7495d.m39663c().m39756r());
            sb2.append(",subTitle:");
            sb2.append(c7495d.m39663c().m39750o());
            sb2.append(",assistInfo:");
            sb2.append(c7495d.m39663c().m39695a());
            sb2.append(",priority:");
            sb2.append(c7495d.m39659b());
            sb2.append(",backGroundId:");
            sb2.append(c7495d.m39663c().m39703b());
            sb2.append(",end_button_info:");
            sb2.append(c7495d.m39663c().m39736j() != null ? Integer.valueOf(c7495d.m39663c().m39736j().size()) : "0");
            LogUtil.m37974e("YellowBannerManager", sb2.toString());
        }
        if (c7495d.m39654a() == 33 && this.f35768u) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("YellowBannerManager", "addYBannerToSingleRoute --> poi is from baidu map, should not add openapi yellow banner!!!");
                return;
            }
            return;
        }
        if (BNRoutePlaner.getInstance().m20378y()) {
            if (m39351g(c7495d.m39654a())) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("YellowBannerManager", "addYBannerToSingleRoute --> future tip page can not show this yellow tip!!!");
                    return;
                }
                return;
            } else if (this.f35769v.mo18815c() && c7495d.m39654a() == 35) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("YellowBannerManager", "addYBannerToSingleRoute --> showed common future trip tip in future tip page");
                    return;
                }
                return;
            }
        }
        m39347b(c7495d.m39654a(), c7495d);
        if (m39349c(c7495d.m39654a(), c7495d)) {
            return;
        }
        if (c7495d.m39654a() == 3 && this.f35763p) {
            LogUtil.m37974e("YellowBannerManager", "Already clicked QuickCloseBtn,will not show car plate setting yaw");
        } else {
            if (c7495d.m39654a() < 0) {
                return;
            }
            this.f35755h.get(i10).add(c7495d);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m39346b(C7495d c7495d) {
        if (c7495d == null || c7495d.m39654a() == -1 || c7495d.m39663c() == null || this.f35759l) {
            return;
        }
        this.f35759l = true;
        if (this.f35755h.get(0).size() == 0) {
            c7495d.m39663c().m39696a(m39350f(c7495d.m39654a()));
            m39344a(c7495d);
            return;
        }
        Iterator<C7495d> it = this.f35755h.get(0).iterator();
        while (it.hasNext()) {
            if (it.next().m39654a() != c7495d.m39654a()) {
                c7495d.m39663c().m39696a(m39350f(c7495d.m39654a()));
                m39344a(c7495d);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m39348c(C7495d c7495d) {
        if (c7495d == null || c7495d.m39654a() == -1 || c7495d.m39663c() == null) {
            return;
        }
        this.f35757j.clear();
        C7498g c7498gM39663c = c7495d.m39663c();
        int iM39654a = c7495d.m39654a();
        if (iM39654a == 2) {
            LogUtil.m37974e("YellowBannerManager", "addGlobleYBanner YBannerType.Net_error " + this.f35758k);
            c7498gM39663c.m39711c(BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED);
        } else if (iM39654a == 8) {
            c7498gM39663c.m39711c(BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED);
        } else if (iM39654a == 17) {
            c7498gM39663c.m39711c(BNMapObserver.EventMapView.EVENT_CLICKED_BASE_LAYER);
        } else if (iM39654a == 11) {
            c7498gM39663c.m39711c(BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN);
        } else if (iM39654a != 12) {
            c7498gM39663c = null;
        } else {
            c7498gM39663c.m39711c(BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER);
        }
        if (c7498gM39663c != null) {
            C7495d[] c7495dArr = new C7495d[3];
            c7498gM39663c.m39696a(m39350f(c7495d.m39654a()));
            for (int i10 = 0; i10 < 3; i10++) {
                c7495dArr[i10] = c7495d;
            }
            this.f35756i = c7495dArr;
        }
    }

    /* JADX INFO: renamed from: f */
    private int m39350f(int i10) {
        if (this.f35764q == null) {
            m39355s();
        }
        try {
            return this.f35764q.get(i10, 1);
        } catch (Exception unused) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m39351g(int i10) {
        return (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 24 || i10 == 25 || i10 == 31 || i10 == 35) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    private C7495d m39352h(int i10) {
        if (this.f35755h.size() <= i10 || i10 < 0 || this.f35755h.get(i10) == null || this.f35755h.get(i10).size() <= 0) {
            return null;
        }
        ArrayList<C7495d> arrayList = this.f35755h.get(i10);
        Collections.sort(arrayList, this.f35765r);
        return arrayList.get(0);
    }

    /* JADX INFO: renamed from: q */
    private void m39353q() {
        m39340B();
        m39361y();
        m39339A();
    }

    /* JADX INFO: renamed from: r */
    private void m39354r() {
        if (this.f35755h.size() > 0) {
            return;
        }
        for (int i10 = 0; i10 < 3; i10++) {
            this.f35755h.add(new ArrayList<>());
        }
        for (int i11 = 0; i11 < 3; i11++) {
            this.f35754g.add(new ArrayList<>());
        }
        this.f35750c = this.f35769v.mo18813b();
        this.f35751d = this.f35769v.mo18809a();
    }

    /* JADX INFO: renamed from: s */
    private void m39355s() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.f35764q = sparseIntArray;
        sparseIntArray.put(1, 0);
        this.f35764q.put(2, 0);
        this.f35764q.put(8, 1);
        this.f35764q.put(11, 2);
        this.f35764q.put(12, 1);
        this.f35764q.put(16, 0);
        this.f35764q.put(17, 1);
    }

    /* JADX INFO: renamed from: t */
    private void m39356t() {
        if (this.f35761n == null) {
            this.f35761n = new boolean[3];
        }
        for (int i10 = 0; i10 < 3; i10++) {
            this.f35761n[i10] = false;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m39357u() {
        if (this.f35760m == null) {
            this.f35760m = new boolean[3];
        }
        for (int i10 = 0; i10 < 3; i10++) {
            this.f35760m[i10] = true;
        }
    }

    /* JADX INFO: renamed from: v */
    private boolean m39358v() {
        C7495d c7495d;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "isMixYBannerData(), curCarBannerDataArr = " + Arrays.toString(this.f35756i));
        }
        C7495d[] c7495dArr = this.f35756i;
        if (c7495dArr == null) {
            return false;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < 3 && (c7495d = c7495dArr[i10]) != null; i10++) {
            if (c7495d.m39671e()) {
                z10 = true;
            } else {
                z11 = true;
            }
        }
        return z10 && z11;
    }

    /* JADX INFO: renamed from: w */
    private void m39359w() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "removeExcessYellowBanner localCountTime:" + this.f35750c);
        }
        for (int i10 = 0; i10 < this.f35755h.size(); i10++) {
            if (this.f35755h.get(i10) != null) {
                Iterator<C7495d> it = this.f35755h.get(i10).iterator();
                while (it.hasNext()) {
                    C7495d next = it.next();
                    int iM39654a = next.m39654a();
                    if (iM39654a == 55 && System.currentTimeMillis() - this.f35769v.mo18818f() < 604800000) {
                        it.remove();
                    } else if (iM39654a == 3) {
                        if (this.f35750c >= 3) {
                            String strM39695a = next.m39663c().m39695a();
                            String strM39720e = next.m39663c().m39720e();
                            if (strM39720e != null && strM39720e.equals(this.f35751d) && "1".equals(strM39695a)) {
                                it.remove();
                                this.f35766s = null;
                            }
                        }
                    } else if (iM39654a == 54) {
                        it.remove();
                    }
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.printList("YellowBannerManager", "removeExcessYellowBanner", "第" + i10 + "条路线过滤之后的黄条list", this.f35755h.get(i10));
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private void m39360x() {
        Iterator<ArrayList<C7495d>> it = this.f35755h.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        Iterator<ArrayList<C7495d>> it2 = this.f35754g.iterator();
        while (it2.hasNext()) {
            it2.next().clear();
        }
    }

    /* JADX INFO: renamed from: y */
    private void m39361y() {
        if (m39358v()) {
            m39341C();
        }
    }

    /* JADX INFO: renamed from: z */
    private void m39362z() {
        C7495d[] c7495dArr = this.f35756i;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "setGlobalType(), curCarBannerDataArr = " + Arrays.toString(c7495dArr));
        }
        if (c7495dArr == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f35748a; i10++) {
            try {
                if (c7495dArr[i10] == null) {
                    this.f35753f = false;
                    return;
                }
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38109a("YellowBannerManager setGlobalType exception!", (Throwable) e10, false);
                    return;
                }
                return;
            }
        }
        int iM39654a = c7495dArr[0].m39654a();
        for (int i11 = 1; i11 < this.f35748a; i11++) {
            if (iM39654a != c7495dArr[i11].m39654a()) {
                this.f35753f = false;
                return;
            }
        }
        this.f35753f = c7495dArr[0].m39671e();
    }

    /* JADX INFO: renamed from: d */
    public void m39376d(int i10) {
        this.f35749b = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m39377e(int i10) {
        this.f35750c = i10;
    }

    /* JADX INFO: renamed from: i */
    public C7473f m39382i() {
        return this.f35771x;
    }

    /* JADX INFO: renamed from: j */
    public C7495d m39383j() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "getYBannerModelForBubble --> mYBannerModelForBubble = " + this.f35766s);
        }
        return this.f35766s;
    }

    /* JADX INFO: renamed from: k */
    public boolean m39384k() {
        return this.f35762o;
    }

    /* JADX INFO: renamed from: l */
    public boolean m39385l() {
        return this.f35753f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m39386m() {
        return this.f35752e;
    }

    /* JADX INFO: renamed from: n */
    public boolean m39387n() {
        ArrayList arrayList = new ArrayList(this.f35755h);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ArrayList arrayList2 = new ArrayList((Collection) arrayList.get(i10));
            if (!arrayList2.isEmpty()) {
                C7495d c7495d = (C7495d) arrayList2.get(0);
                if (c7495d.m39654a() != 3 && c7495d.m39654a() != 4) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("YellowBannerManager", "isLocalYBannerHighestPriorityInAllRoute : false!!!");
                    }
                    return false;
                }
            }
        }
        if (!LogUtil.LOGGABLE) {
            return true;
        }
        LogUtil.m37974e("YellowBannerManager", "isLocalYBannerHighestPriorityInAllRoute : true!!!");
        return true;
    }

    /* JADX INFO: renamed from: o */
    public C7495d m39388o() {
        return m39369b(this.f35749b);
    }

    /* JADX INFO: renamed from: p */
    public synchronized void m39389p() {
        LogUtil.m37974e("YellowBannerManager", "reset()");
        m39360x();
        this.f35757j.clear();
        this.f35758k = false;
        this.f35759l = false;
        this.f35753f = false;
        this.f35756i = null;
        this.f35748a = 1;
        this.f35749b = 0;
        this.f35760m = null;
        this.f35761n = null;
        this.f35752e = false;
        this.f35768u = false;
        this.f35766s = null;
        this.f35767t = null;
    }

    /* JADX INFO: renamed from: d */
    public int m39375d() {
        return this.f35750c;
    }

    /* JADX INFO: renamed from: e */
    public boolean[] m39378e() {
        return this.f35760m;
    }

    /* JADX INFO: renamed from: f */
    public String m39379f() {
        return this.f35751d;
    }

    /* JADX INFO: renamed from: g */
    public int m39380g() {
        return this.f35773z;
    }

    /* JADX INFO: renamed from: h */
    public int m39381h() {
        return this.f35772y;
    }

    public C7467c(int i10, InterfaceC7476a interfaceC7476a) {
        this(i10, 0, interfaceC7476a);
    }

    /* JADX INFO: renamed from: b */
    public synchronized C7495d m39369b(int i10) {
        try {
            if (this.f35756i == null) {
                m39353q();
            }
            C7495d[] c7495dArr = this.f35756i;
            if (c7495dArr != null && i10 < c7495dArr.length && i10 >= 0) {
                return c7495dArr[i10];
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m39347b(int i10, C7495d c7495d) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m39370b(boolean z10) {
        this.f35752e = z10;
    }

    /* JADX INFO: renamed from: b */
    public C7495d[] m39371b() {
        return this.f35756i;
    }

    /* JADX INFO: renamed from: c */
    private boolean m39349c(int i10, C7495d c7495d) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "isShowNotifyInsteadBanner(), routeCarYBannerModel=" + c7495d + ", type=" + i10);
        }
        if (c7495d == null || c7495d.m39663c() == null) {
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "isShowNotifyInsteadBanner(), isFutureTripCal()=" + BNRoutePlaner.getInstance().m20378y());
        }
        if (BNRoutePlaner.getInstance().m20378y()) {
            return false;
        }
        if (i10 == 21) {
            this.f35767t = c7495d;
            return true;
        }
        if (i10 == 49) {
            this.f35767t = c7495d;
            return true;
        }
        if (i10 != 64) {
            return false;
        }
        if (this.f35767t == null) {
            this.f35767t = c7495d;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m39373c(int i10) {
        C7495d c7495d;
        C7495d[] c7495dArr = this.f35756i;
        if (c7495dArr == null || c7495dArr.length <= 0 || (c7495d = c7495dArr[0]) == null || c7495d.m39654a() != i10) {
            return false;
        }
        this.f35756i = new C7495d[3];
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean[] m39374c() {
        return this.f35761n;
    }

    /* JADX INFO: renamed from: c */
    public void m39372c(boolean z10) {
        this.f35763p = z10;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m39367a(ArrayList<ArrayList<C7495d>> arrayList, boolean z10, boolean z11) {
        try {
            m39389p();
            this.f35768u = z11;
            this.f35748a = arrayList == null ? 1 : arrayList.size();
            m39345a(arrayList, z10, this.f35770w);
            m39342D();
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("parseRouteYBannerData --> 筛完小黄条type --------------------------------\n第一条路线：");
                sb2.append(m39369b(0) == null ? "null" : Integer.valueOf(m39369b(0).m39654a()));
                sb2.append("\n第二条路线：");
                sb2.append(m39369b(1) == null ? "null" : Integer.valueOf(m39369b(1).m39654a()));
                sb2.append("\n第三条路线：");
                sb2.append(m39369b(2) == null ? "null" : Integer.valueOf(m39369b(2).m39654a()));
                LogUtil.m37974e("YellowBannerManager", sb2.toString());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m39365a(int i10, String str) {
        try {
            this.f35766s = null;
            C7498g c7498g = new C7498g();
            c7498g.m39717d(i10);
            c7498g.m39755q(str);
            C7495d c7495dM39679a = C7496e.m39679a(c7498g);
            if (c7495dM39679a.m39678h()) {
                m39348c(c7495dM39679a);
                this.f35762o = true;
                C7474a.m39392c().m39395b();
                m39357u();
                m39356t();
                m39362z();
            }
            if (c7495dM39679a.m39668d()) {
                m39346b(c7495dM39679a);
                m39342D();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m39345a(ArrayList<ArrayList<C7495d>> arrayList, boolean z10, InterfaceC7487a interfaceC7487a) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "parseRouteYBannerDataFromCars --> cars = " + arrayList);
        }
        if (this.f35755h.size() == 0) {
            m39354r();
        }
        if (arrayList == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int iMin = Math.min(arrayList2.size(), 3);
        for (int i10 = 0; i10 < iMin; i10++) {
            ArrayList<C7495d> arrayList3 = (ArrayList) arrayList2.get(i10);
            this.f35754g.get(i10).addAll(arrayList3);
            for (C7495d c7495d : arrayList3) {
                if (c7495d != null && (interfaceC7487a == null || !interfaceC7487a.m39501a(c7495d))) {
                    C7473f c7473f = this.f35771x;
                    if (c7473f == null) {
                        if (c7495d.m39654a() == 4) {
                            C7466b.m39336a(c7495d.m39663c(), true, z10);
                        }
                        m39343a(i10, c7495d);
                    } else {
                        c7473f.m39391a(c7495d.m39654a());
                        throw null;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7476a m39364a() {
        return this.f35769v;
    }

    /* JADX INFO: renamed from: a */
    private void m39344a(C7495d c7495d) {
        for (int i10 = 0; i10 < 3; i10++) {
            m39343a(i10, c7495d);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39366a(String str) {
        this.f35751d = str;
    }

    /* JADX INFO: renamed from: a */
    public void m39368a(boolean z10) {
        this.f35762o = z10;
    }

    /* JADX INFO: renamed from: a */
    public int m39363a(int i10) {
        ArrayList arrayList = new ArrayList(this.f35755h);
        if (arrayList.size() <= i10 || i10 < 0) {
            return -1;
        }
        ArrayList arrayList2 = new ArrayList((Collection) arrayList.get(i10));
        if (arrayList2.isEmpty()) {
            return -1;
        }
        int size = arrayList2.size();
        if (size == 1 && (((C7495d) arrayList2.get(0)).m39668d() || ((C7495d) arrayList2.get(0)).m39678h())) {
            return -1;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("YellowBannerManager", "getYellowBannerCountInOneRoute --> count = " + size);
        }
        return size;
    }
}
