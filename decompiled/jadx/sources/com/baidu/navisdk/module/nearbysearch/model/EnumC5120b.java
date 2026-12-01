package com.baidu.navisdk.module.nearbysearch.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.module.nearbysearch.model.b */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5120b {
    INSTANCE;


    /* JADX INFO: renamed from: a */
    private ArrayList<C5119a> f24670a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C5119a> f24671b;

    /* JADX INFO: renamed from: c */
    private C5119a f24672c;

    /* JADX INFO: renamed from: d */
    private C5119a f24673d = null;

    /* JADX INFO: renamed from: e */
    private int f24674e = -1;

    EnumC5120b() {
    }

    /* JADX INFO: renamed from: d */
    private ArrayList<C5119a> m23653d(ArrayList<C5119a> arrayList) {
        return m23656f(arrayList) ? new ArrayList<>() : new ArrayList<>(arrayList);
    }

    /* JADX INFO: renamed from: f */
    private void m23655f(C5119a c5119a) {
        if (this.f24671b == null) {
            this.f24671b = new ArrayList<>();
        }
        ArrayList<C5119a> arrayList = new ArrayList(this.f24671b);
        C5119a c5119a2 = this.f24672c;
        if (c5119a2 != null) {
            arrayList.add(c5119a2);
        }
        for (C5119a c5119a3 : arrayList) {
            if (m23652a(c5119a.getUID(), c5119a3.getUID())) {
                m23651a(c5119a, c5119a3);
                return;
            }
        }
        for (C5119a c5119a4 : arrayList) {
            if (c5119a.getGeoPoint().approximate(c5119a4.getGeoPoint()) && m23652a(c5119a.getName(), c5119a4.getName())) {
                m23651a(c5119a, c5119a4);
                return;
            }
        }
        for (C5119a c5119a5 : arrayList) {
            if (c5119a.getGeoPoint().approximate(c5119a5.getGeoPoint())) {
                if (C4820j.m21710e()) {
                    m23651a(c5119a, c5119a5);
                    return;
                } else if (c5119a.mId == c5119a5.mId) {
                    m23651a(c5119a, c5119a5);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private ArrayList<C5119a> m23657g(C5119a c5119a) {
        if (m23656f(this.f24670a)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return null;
            }
            enumC7268i.m38122e("BNApproachPoiManager", "getApproachPoiList mUnPassedApproachPoiList null");
            return null;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNApproachPoiManager", "getApproachPoiList " + c5119a);
        }
        GeoPoint geoPoint = c5119a.getGeoPoint();
        ArrayList<C5119a> arrayList = new ArrayList<>();
        long j10 = Long.MAX_VALUE;
        for (C5119a c5119a2 : this.f24670a) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("BNApproachPoiManager", "getApproachPoiList " + c5119a2);
            }
            if (!TextUtils.isEmpty(c5119a.mUID) && TextUtils.equals(c5119a2.mUID, c5119a.mUID)) {
                arrayList.add(c5119a2);
                j10 = Long.MIN_VALUE;
            } else if (c5119a2.getGeoPoint().approximate(geoPoint)) {
                long jM23649a = m23649a(c5119a2.getGeoPoint(), geoPoint);
                if (jM23649a < j10) {
                    arrayList.clear();
                    arrayList.add(c5119a2);
                    j10 = jM23649a;
                } else if (jM23649a == j10) {
                    arrayList.add(c5119a2);
                }
            } else if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("BNApproachPoiManager", "getApproachPoiList approximate false");
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private void m23658h() {
        if (((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")) == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNApproachPoiManager", "updateRoutePlanList --> routePlanModel is null!!!");
                return;
            }
            return;
        }
        ArrayList<RoutePlanNode> arrayList = new ArrayList<>();
        ArrayList<Bundle> arrayList2 = new ArrayList<>();
        BNRoutePlaner.getInstance().m20355c(arrayList2);
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("BNApproachPoiManager", "updateRoutePlanList", "routePlanNodeBundleList", arrayList2);
        }
        if (arrayList2.size() >= 2) {
            for (int i10 = 1; i10 < arrayList2.size() - 1; i10++) {
                Bundle bundle = arrayList2.get(i10);
                double d10 = bundle.getDouble("x", 0.0d);
                double d11 = bundle.getDouble("y", 0.0d);
                String string = bundle.getString("uid", "");
                int i11 = bundle.getInt("nodeId", 0);
                int i12 = bundle.getInt("iconType", 0);
                int i13 = (int) (d10 * 100000.0d);
                int i14 = (int) (d11 * 100000.0d);
                C5119a c5119aM23663a = m23663a(new GeoPoint(i13, i14), string, i11);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNApproachPoiManager", "updateRoutePlanList --> i = " + i10 + ", bundle = " + bundle + ", routePlanNode = " + c5119aM23663a);
                }
                if (c5119aM23663a != null) {
                    boolean z10 = bundle.getBoolean("isPassed", false);
                    c5119aM23663a.setGeoPoint(new GeoPoint(i13, i14));
                    c5119aM23663a.setFrom(1);
                    c5119aM23663a.setPassed(z10);
                    c5119aM23663a.setUID(string);
                    c5119aM23663a.setIconType(i12);
                    arrayList.add(c5119aM23663a);
                }
            }
        }
        m23665a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public synchronized C5119a m23660a(C5119a c5119a) {
        LogUtil.m37974e("BNApproachPoiManager", "deleteApproachPoi --> start delete!!!");
        if (m23656f(this.f24670a)) {
            return null;
        }
        if (c5119a != null && c5119a.getGeoPoint() != null) {
            Iterator<C5119a> it = this.f24670a.iterator();
            while (it.hasNext()) {
                C5119a next = it.next();
                if (m23652a(next.getUID(), c5119a.getUID())) {
                    it.remove();
                    if (LogUtil.LOGGABLE) {
                        m23650a("deleteApproachPoi by uid", "mUnPassedApproachPoiList", this.f24670a);
                    }
                    return next;
                }
            }
            Iterator<C5119a> it2 = this.f24670a.iterator();
            while (it2.hasNext()) {
                C5119a next2 = it2.next();
                if (next2.getGeoPoint().approximate(c5119a.getGeoPoint()) && m23652a(next2.getName(), c5119a.getName())) {
                    it2.remove();
                    if (LogUtil.LOGGABLE) {
                        m23650a("deleteApproachPoi by name", "mUnPassedApproachPoiList", this.f24670a);
                    }
                    return next2;
                }
            }
            Iterator<C5119a> it3 = this.f24670a.iterator();
            while (it3.hasNext()) {
                C5119a next3 = it3.next();
                if (next3.getGeoPoint().approximate(c5119a.getGeoPoint())) {
                    it3.remove();
                    if (LogUtil.LOGGABLE) {
                        m23650a("deleteApproachPoi by point", "mUnPassedApproachPoiList", this.f24670a);
                    }
                    return next3;
                }
            }
            LogUtil.m37974e("BNApproachPoiManager", "deleteApproachPoi --> deleteApproachPoi is false!!!");
            return null;
        }
        LogUtil.m37974e("BNApproachPoiManager", "deleteApproachPoi --> approachPoi or geoPoint is null, deleteApproachPoi is false!!!");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m23672b(ArrayList<RoutePlanNode> arrayList) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNApproachPoiManager", "updateApproachListByRoutePlanNodes --> routePlanNodes = " + arrayList);
        }
        if (arrayList == null || arrayList.size() < 3) {
            m23675c((ArrayList<C5119a>) null);
            return;
        }
        ArrayList<C5119a> arrayList2 = new ArrayList<>();
        for (int i10 = 1; i10 < arrayList.size() - 1; i10++) {
            arrayList2.add(new C5119a(arrayList.get(i10)));
        }
        m23675c(arrayList2);
    }

    /* JADX INFO: renamed from: c */
    public C5119a m23674c(C5119a c5119a) {
        if (c5119a == null || c5119a.getGeoPoint() == null) {
            LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> approachPoi or geoPoint is null!!!");
            return null;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNApproachPoiManager", "getUnPassedApproachPoi --> approachPoi using for search is " + c5119a);
        }
        ArrayList<C5119a> arrayListM23657g = m23657g(c5119a);
        if (m23656f(arrayListM23657g)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> nearApproachList is null!!!");
            }
            return null;
        }
        for (C5119a c5119a2 : arrayListM23657g) {
            if (m23652a(c5119a2.getUID(), c5119a.getUID())) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> approachPoi is " + c5119a2);
                }
                return c5119a2;
            }
        }
        for (C5119a c5119a3 : arrayListM23657g) {
            if (m23652a(c5119a3.getName(), c5119a.getName())) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> approachPoi is " + c5119a3);
                }
                return c5119a3;
            }
        }
        if (!C4820j.m21710e()) {
            for (C5119a c5119a4 : arrayListM23657g) {
                int i10 = c5119a4.mId;
                if (i10 != 0 || c5119a.mId != 0) {
                    if (i10 == c5119a.mId) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi by id --> approachPoi is " + c5119a4);
                        }
                        return c5119a4;
                    }
                }
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> approachPoi is " + arrayListM23657g.get(0));
        }
        return arrayListM23657g.get(0);
    }

    /* JADX INFO: renamed from: e */
    public synchronized ArrayList<C5119a> m23679e() {
        m23658h();
        if (m23656f(this.f24670a)) {
            LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoiList --> mUnPassedApproachPoiList is null!!!");
            return new ArrayList<>();
        }
        if (LogUtil.LOGGABLE) {
            m23650a("getUnPassedApproachPoiList", "mUnPassedApproachPoiList", this.f24670a);
        }
        return m23653d(this.f24670a);
    }

    /* JADX INFO: renamed from: d */
    public boolean m23678d(C5119a c5119a) {
        return m23674c(c5119a) != null;
    }

    /* JADX INFO: renamed from: d */
    public int m23677d() {
        return this.f24674e;
    }

    /* JADX INFO: renamed from: e */
    private ArrayList<C5119a> m23654e(ArrayList<C5119a> arrayList) {
        if (m23656f(arrayList)) {
            return null;
        }
        ArrayList<C5119a> arrayList2 = new ArrayList<>();
        Iterator<C5119a> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().mo99640clone());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: e */
    public void m23680e(C5119a c5119a) {
        this.f24673d = c5119a;
        if (c5119a != null) {
            this.f24674e = m23669b(c5119a);
        } else {
            this.f24674e = -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized ArrayList<C5119a> m23671b() {
        m23658h();
        if (m23656f(this.f24671b)) {
            LogUtil.m37974e("BNApproachPoiManager", "getAllApproachPoiList --> mAllApproachPoiList is null!!!");
            return new ArrayList<>();
        }
        if (LogUtil.LOGGABLE) {
            m23650a("getAllApproachPoiList", "mAllApproachPoiList", this.f24671b);
        }
        return m23653d(this.f24671b);
    }

    /* JADX INFO: renamed from: b */
    public C5119a m23670b(GeoPoint geoPoint) {
        if (m23656f(this.f24670a)) {
            LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> getUnPassedApproachPoi is null!!!");
            return null;
        }
        return m23674c(new C5119a(geoPoint));
    }

    /* JADX INFO: renamed from: b */
    public int m23669b(C5119a c5119a) {
        C5119a c5119aM23674c;
        if (m23656f(this.f24670a) || (c5119aM23674c = m23674c(c5119a)) == null) {
            return -1;
        }
        for (int i10 = 0; i10 < this.f24670a.size(); i10++) {
            if (this.f24670a.get(i10).equals(c5119aM23674c)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public int m23681f() {
        ArrayList<C5119a> arrayList = this.f24670a;
        if (arrayList == null) {
            return -1;
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: f */
    private boolean m23656f(ArrayList<C5119a> arrayList) {
        return arrayList == null || arrayList.isEmpty();
    }

    /* JADX INFO: renamed from: g */
    public void m23682g() {
        this.f24674e = -1;
        this.f24673d = null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m23667a(C5119a c5119a, boolean z10) {
        if (c5119a != null) {
            if (c5119a.getGeoPoint() != null) {
                ArrayList<C5119a> arrayList = this.f24670a;
                if (arrayList != null && arrayList.size() >= 3) {
                    LogUtil.m37974e("BNApproachPoiManager", "addApproachPoi --> mApproachPoiList size is more than 3!!!");
                    return false;
                }
                LogUtil.m37974e("BNApproachPoiManager", "addApproachPoi --> approachPoi = " + c5119a + ", isEndOfTheList = " + z10);
                this.f24672c = c5119a.mo99640clone();
                if (LogUtil.LOGGABLE) {
                    m23650a("addApproachPoi", "mUnPassedApproachPoiList", this.f24670a);
                }
                return true;
            }
        }
        LogUtil.m37974e("BNApproachPoiManager", "addApproachPoi --> addApproachPoi is false!!!");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C5119a m23662a(GeoPoint geoPoint, String str) {
        if (m23656f(this.f24670a)) {
            LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> approachPoi is null!!! uid = " + str);
            return null;
        }
        return m23674c(new C5119a(geoPoint, str));
    }

    /* JADX INFO: renamed from: a */
    public C5119a m23663a(GeoPoint geoPoint, String str, int i10) {
        if (m23656f(this.f24670a)) {
            LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> approachPoi is null!!!");
            return null;
        }
        return m23674c(new C5119a(geoPoint, str, i10));
    }

    /* JADX INFO: renamed from: a */
    public C5119a m23664a(String str, GeoPoint geoPoint) {
        if (m23656f(this.f24670a)) {
            LogUtil.m37974e("BNApproachPoiManager", "getUnPassedApproachPoi --> approachPoi is null!!! name = " + str);
            return null;
        }
        return m23674c(new C5119a(str, geoPoint));
    }

    /* JADX INFO: renamed from: a */
    public C5119a m23659a(RoutePlanNode routePlanNode) {
        if (routePlanNode == null || routePlanNode.getGeoPoint() == null) {
            return null;
        }
        return m23674c(new C5119a(routePlanNode));
    }

    /* JADX INFO: renamed from: a */
    public boolean m23668a(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNApproachPoiManager", "isContainInUnPassedApproachPoiList uid: " + str);
        }
        if (TextUtils.isEmpty(str) || m23656f(this.f24670a)) {
            return false;
        }
        Iterator<C5119a> it = this.f24670a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().mUID, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m23652a(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str.equals(str2)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private long m23649a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        long longitudeE6 = geoPoint.getLongitudeE6() - geoPoint2.getLongitudeE6();
        long latitudeE6 = geoPoint.getLatitudeE6() - geoPoint2.getLatitudeE6();
        return (longitudeE6 * longitudeE6) + (latitudeE6 * latitudeE6);
    }

    /* JADX INFO: renamed from: a */
    public synchronized C5119a m23661a(GeoPoint geoPoint) {
        return m23660a(new C5119a(geoPoint));
    }

    /* JADX INFO: renamed from: a */
    public void m23665a(ArrayList<RoutePlanNode> arrayList) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNApproachPoiManager", "updateApproachListByApproachNodes --> routePlanNodes = " + arrayList);
        }
        if (arrayList != null && arrayList.size() >= 1) {
            ArrayList<C5119a> arrayList2 = new ArrayList<>();
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                arrayList2.add(new C5119a(arrayList.get(i10)));
            }
            m23675c(arrayList2);
            return;
        }
        m23675c((ArrayList<C5119a>) null);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m23675c(ArrayList<C5119a> arrayList) {
        try {
            if (LogUtil.LOGGABLE) {
                m23650a("updateApproachPoiList", "newApproachList", arrayList);
                m23650a("updateApproachPoiList", "mUnPassedApproachPoiList", this.f24670a);
                m23650a("updateApproachPoiList", "mAllApproachPoiList", this.f24671b);
            }
            if (m23656f(arrayList)) {
                this.f24670a = null;
                this.f24671b = null;
                return;
            }
            ArrayList<C5119a> arrayListM23654e = m23654e(arrayList);
            if (m23656f(arrayListM23654e)) {
                return;
            }
            Iterator<C5119a> it = arrayListM23654e.iterator();
            while (it.hasNext()) {
                m23655f(it.next());
            }
            if (LogUtil.LOGGABLE) {
                m23650a("updateApproachPoiList", "mApproachPoiList after update", arrayListM23654e);
            }
            this.f24671b = arrayListM23654e;
            ArrayList<C5119a> arrayListM23653d = m23653d(arrayListM23654e);
            this.f24670a = arrayListM23653d;
            if (arrayListM23653d != null) {
                Iterator<C5119a> it2 = arrayListM23653d.iterator();
                while (it2.hasNext()) {
                    C5119a next = it2.next();
                    if (next != null && next.isPassed) {
                        it2.remove();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m23666a() {
        C5119a c5119a;
        boolean z10 = false;
        if (!m23656f(this.f24670a) && !m23656f(this.f24671b) && (c5119a = this.f24672c) != null) {
            if (this.f24670a.remove(c5119a) && this.f24671b.remove(this.f24672c)) {
                z10 = true;
            }
            LogUtil.m37974e("BNApproachPoiManager", "deleteLatestAddedApproachPoi --> ret is " + z10);
            return z10;
        }
        LogUtil.m37974e("BNApproachPoiManager", "deleteLatestAddedApproachPoi --> delete latest added approach poi failed!!!");
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m23651a(C5119a c5119a, C5119a c5119a2) {
        if (c5119a == null || c5119a2 == null || !c5119a.m23645a(c5119a2)) {
            return false;
        }
        if (!TextUtils.isEmpty(c5119a.m23646b())) {
            c5119a2.m23648c(c5119a.m23646b());
        }
        if (!TextUtils.isEmpty(c5119a2.m23646b())) {
            c5119a.m23648c(c5119a2.m23646b());
        }
        if (!TextUtils.isEmpty(c5119a.m23644a())) {
            c5119a2.m23647b(c5119a.m23644a());
        }
        if (TextUtils.isEmpty(c5119a2.m23644a())) {
            return true;
        }
        c5119a.m23647b(c5119a2.m23644a());
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m23650a(String str, String str2, ArrayList<C5119a> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(" --> logList --> ");
            sb2.append(str2);
            sb2.append(" is : \n");
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                sb2.append("第");
                sb2.append(i10);
                sb2.append("个 = ");
                sb2.append(arrayList.get(i10).toString());
                sb2.append("\n");
            }
            LogUtil.m37974e("BNApproachPoiManager", sb2.toString());
            return;
        }
        LogUtil.m37974e("BNApproachPoiManager", str2 + " is empty");
    }

    /* JADX INFO: renamed from: c */
    public boolean m23676c(GeoPoint geoPoint) {
        boolean z10 = m23674c(new C5119a(geoPoint)) != null;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNApproachPoiManager", "isContainInUnPassedApproachPoiList --> ret is " + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public RoutePlanNode m23673c() {
        return this.f24673d;
    }
}
