package com.baidu.navisdk.module.routeresultbase.logic.longdistance.weather;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.C3590g;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.AbstractC5288b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.C5292a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5303a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5306d;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5307e;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.CarPassWeatherView;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.platform.comapi.map.NodeType;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.weather.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5299a extends AbstractC5288b {

    /* JADX INFO: renamed from: b */
    public SparseArray<ArrayList<C5292a>> f25877b;

    /* JADX INFO: renamed from: c */
    public SparseArray<ArrayList<C4907m>> f25878c;

    /* JADX INFO: renamed from: d */
    public SparseArray<ArrayList<C4907m>> f25879d;

    /* JADX INFO: renamed from: e */
    public SparseArray<ArrayList<C4907m>> f25880e;

    /* JADX INFO: renamed from: f */
    public SparseArray<ArrayList<C4907m>> f25881f;

    public C5299a(C5294d c5294d) {
        super(c5294d);
        this.f25877b = new SparseArray<>();
        this.f25878c = new SparseArray<>();
        this.f25879d = new SparseArray<>();
        this.f25880e = new SparseArray<>();
        this.f25881f = new SparseArray<>();
    }

    /* JADX INFO: renamed from: a */
    public void m25244a(Context context, C7505c c7505c, SparseArray<ArrayList<C5292a>> sparseArray) {
        long j10;
        boolean z10;
        float fM25148c;
        float fM25151d;
        C3590g c3590gM25135a;
        C5292a c5292a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<C5292a> arrayListM25241a = m25241a();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handlePassWeatherShow --> weatherList = " + arrayListM25241a + ", point = " + c7505c);
        }
        if (arrayListM25241a == null || arrayListM25241a.size() == 0) {
            C3588e.m15545k().m15564f();
            return;
        }
        ArrayList<C3590g> arrayList = new ArrayList<>();
        C5292a c5292aM25239a = m25239a(c7505c, sparseArray);
        C5292a c5292aM25249b = m25249b(sparseArray);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handlePassWeatherShow --> detailWeather = " + c5292aM25239a + ", worstWeather = " + c5292aM25249b);
        }
        boolean z11 = c7505c != null ? !(c5292aM25249b == null || !c5292aM25249b.f25809e.m39797a(c7505c)) : !(c5292aM25249b == null || !c5292aM25249b.equals(c5292aM25239a));
        boolean z12 = false;
        for (int i10 = 0; i10 < arrayListM25241a.size(); i10++) {
            if (arrayListM25241a.get(i10).equals(c5292aM25239a) && (c5292a = arrayListM25241a.get(i10)) != null && C5307e.m25294a(c5292a.f25811g)) {
                C3590g c3590gM25135a2 = C5289c.m25135a(1, c5292a.f25809e);
                if (c3590gM25135a2 != null) {
                    arrayList.add(c3590gM25135a2);
                }
                if (z11) {
                    z12 = true;
                }
            }
        }
        boolean z13 = z11 && !z12;
        if (z13 && c5292aM25249b != null && C5307e.m25294a(c5292aM25249b.f25811g) && (c3590gM25135a = C5289c.m25135a(1, c5292aM25249b.f25809e)) != null) {
            arrayList.add(c3590gM25135a);
        }
        C3590g c3590g = null;
        int i11 = 0;
        int i12 = 0;
        while (i11 < arrayListM25241a.size()) {
            CarPassWeatherView carPassWeatherView = new CarPassWeatherView(context);
            C5292a c5292a2 = arrayListM25241a.get(i11);
            if (c5292a2 == null || !C5307e.m25294a(c5292a2.f25811g)) {
                z13 = z13;
                j10 = jCurrentTimeMillis;
            } else {
                if (arrayListM25241a.get(i11).equals(c5292aM25239a)) {
                    carPassWeatherView.m25305a(c5292a2, true, i11);
                    this.f25797a.m25198a(c5292a2.f25809e);
                    z10 = true;
                } else {
                    i12++;
                    carPassWeatherView.m25305a(c5292a2, false, i12);
                    z10 = false;
                }
                int i13 = this.f25797a.f25843v;
                if (i12 % 2 != 0) {
                    fM25148c = C5289c.m25133a(i13, z10);
                    fM25151d = C5289c.m25143b(i13, z10);
                } else {
                    fM25148c = C5289c.m25148c(i13, z10);
                    fM25151d = C5289c.m25151d(i13, z10);
                }
                long j11 = jCurrentTimeMillis;
                float f10 = fM25148c;
                j10 = j11;
                C3590g c3590gM25136a = C5289c.m25136a(carPassWeatherView, c5292a2.f25809e, z10, f10, fM25151d);
                if (c3590gM25136a != null) {
                    if (z10) {
                        c3590g = c3590gM25136a;
                    } else {
                        arrayList.add(c3590gM25136a);
                    }
                }
            }
            i11++;
            z13 = z13;
            jCurrentTimeMillis = j10;
        }
        long j12 = jCurrentTimeMillis;
        if (z13 && c5292aM25249b != null && C5307e.m25294a(c5292aM25249b.f25811g)) {
            CarPassWeatherView carPassWeatherView2 = new CarPassWeatherView(context);
            carPassWeatherView2.m25305a(c5292aM25249b, true, -1);
            this.f25797a.m25198a(c5292aM25249b.f25809e);
            int i14 = this.f25797a.f25843v;
            C3590g c3590gM25136a2 = C5289c.m25136a(carPassWeatherView2, c5292aM25249b.f25809e, true, C5289c.m25133a(i14, true), C5289c.m25143b(i14, true));
            if (c3590gM25136a2 != null) {
                c3590g = c3590gM25136a2;
            }
        }
        if (c3590g != null) {
            arrayList.add(c3590g);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        LogUtil.m37974e("LongDistanceNaviModel", "time 2 is " + (jCurrentTimeMillis2 - j12));
        m25132a(arrayList);
        LogUtil.m37974e("LongDistanceNaviModel", "time 3 is " + (System.currentTimeMillis() - jCurrentTimeMillis2));
    }

    /* JADX INFO: renamed from: b */
    public void m25252b(Context context, C7505c c7505c) {
        ArrayList<C4907m> arrayListM25253c = m25253c();
        C5294d c5294d = this.f25797a;
        boolean z10 = c5294d != null && c5294d.f25845x;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handlePavementMeteorShow --> ctx = " + context + ", point = " + c7505c + ", isShowPavementMeteorLayer = " + z10);
            LogUtil.printList("LongDistanceNaviModel", "handlePavementMeteorShow", "pavementMeteorList", arrayListM25253c);
        }
        if (!z10 || arrayListM25253c == null || arrayListM25253c.isEmpty()) {
            C3588e.m15545k().m15564f();
        } else if (C4820j.m21710e()) {
            C5303a c5303aM25264c = C5303a.m25264c();
            C5294d c5294d2 = this.f25797a;
            c5303aM25264c.m25267a(context, arrayListM25253c, c7505c, c5294d2, c5294d2.m25211k(), false);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m25254c(SparseArray<ArrayList<C5292a>> sparseArray) {
        if (sparseArray == null || sparseArray.size() <= 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("LongDistanceNaviModel", "isWeatherDataAvailable --> mPassCityArr is empty!!!");
            }
            return false;
        }
        ArrayList<C5292a> arrayList = sparseArray.get(this.f25797a.f25838q);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "isWeatherDataAvailable --> cityList = " + arrayList);
        }
        if (arrayList != null && arrayList.size() > 0) {
            for (C5292a c5292a : arrayList) {
                if (c5292a != null && C5307e.m25294a(c5292a.f25811g)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public C4907m m25255d() {
        SparseArray<ArrayList<C4907m>> sparseArray = this.f25878c;
        if (sparseArray == null || sparseArray.size() == 0 || this.f25797a.f25838q >= this.f25878c.size()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("LongDistanceNaviModel", "getSeriousMeteor --> mPassMeteorArr is empty, return null!!!");
            }
            return null;
        }
        SparseArray<ArrayList<C4907m>> sparseArray2 = this.f25880e;
        if (sparseArray2 != null && sparseArray2.size() > 0) {
            int size = this.f25880e.size();
            int i10 = this.f25797a.f25838q;
            if (size > i10) {
                ArrayList<C4907m> arrayList = this.f25880e.get(i10);
                if (arrayList == null || arrayList.isEmpty()) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("LongDistanceNaviModel", "getSeriousMeteor --> seriousMeteorList is empty, return null!!!");
                    }
                    return null;
                }
                for (C4907m c4907m : arrayList) {
                    if (c4907m != null && c4907m.m22389e()) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("LongDistanceNaviModel", "getSeriousMeteor --> info = " + c4907m);
                        }
                        return c4907m;
                    }
                }
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "getSeriousMeteor --> no serious meteor, return null!!!");
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private C5292a m25236c(C7505c c7505c) {
        ArrayList<C5292a> arrayList = this.f25877b.get(this.f25797a.f25838q);
        if (c7505c == null || arrayList == null || arrayList.size() == 0) {
            return null;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10) != null && arrayList.get(i10).f25809e != null && arrayList.get(i10) != null && arrayList.get(i10).f25809e.m39797a(c7505c)) {
                return arrayList.get(i10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C4907m> m25253c() {
        if (this.f25797a.f25838q < this.f25881f.size()) {
            return this.f25881f.get(this.f25797a.f25838q);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private C5292a m25235b(ArrayList<C5292a> arrayList) {
        if (arrayList == null) {
            return null;
        }
        int i10 = -1;
        if (arrayList.size() != 0) {
            int iM25237a = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                C5292a c5292a = arrayList.get(i11);
                if (c5292a != null && c5292a.f25814j && C5307e.m25294a(c5292a.f25811g) && m25237a(c5292a.f25811g) < iM25237a) {
                    iM25237a = m25237a(c5292a.f25811g);
                    i10 = i11;
                }
            }
        }
        if (i10 < 0 || i10 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m25251b(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updatePavementMeteorByLevel --> routeIndex = " + i10);
        }
        if (i10 < 0 || i10 >= this.f25880e.size()) {
            return;
        }
        this.f25881f.put(i10, C5307e.m25296b(this.f25880e.get(i10), i11, this.f25797a.f25836o));
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C4907m> m25250b() {
        if (this.f25797a.f25838q < this.f25879d.size()) {
            return this.f25879d.get(this.f25797a.f25838q);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public C4907m m25248b(C7505c c7505c) {
        if (c7505c != null && this.f25797a.f25838q < this.f25880e.size()) {
            for (C4907m c4907m : this.f25880e.get(this.f25797a.f25838q)) {
                if (c7505c.m39797a(c4907m.f23378c.f23389d)) {
                    return c4907m;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public C5292a m25249b(SparseArray<ArrayList<C5292a>> sparseArray) {
        ArrayList<C5292a> arrayList = sparseArray.get(this.f25797a.f25838q);
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        return m25235b(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public int m25237a(String str) {
        if (TextUtils.equals("暴雨", str)) {
            return 1000;
        }
        if (TextUtils.equals("大雪", str)) {
            return 2000;
        }
        if (TextUtils.equals("大雨", str)) {
            return 3000;
        }
        if (TextUtils.equals("雷阵雨", str)) {
            return 4000;
        }
        if (TextUtils.equals("冰雹", str)) {
            return 5000;
        }
        if (TextUtils.equals("雨夹雪", str)) {
            return 6000;
        }
        if (TextUtils.equals("雾", str)) {
            return NodeType.E_PARTICLE;
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: a */
    public void m25245a(C5306d.f fVar, SparseArray<ArrayList<C5292a>> sparseArray, SparseArray<ArrayList<C5292a>> sparseArray2) {
        SparseArray<C5306d.c> sparseArray3;
        ArrayList<C5292a> arrayList;
        C5306d.c cVar;
        C5306d.c cVar2;
        if (sparseArray == null || sparseArray.size() <= 0 || (sparseArray3 = fVar.f25920d) == null || sparseArray3.size() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < this.f25797a.f25837p; i10++) {
            ArrayList<C5292a> arrayList2 = sparseArray.get(i10);
            if (arrayList2 != null && arrayList2.size() > 0) {
                for (C5292a c5292a : arrayList2) {
                    if (c5292a != null && (cVar2 = sparseArray3.get(c5292a.f25806b)) != null) {
                        c5292a.f25814j = cVar2.f25915f;
                        c5292a.f25811g = cVar2.f25912c;
                        c5292a.f25812h = cVar2.f25913d;
                        c5292a.f25813i = cVar2.f25914e;
                        c5292a.f25815k = true;
                    }
                }
                if (sparseArray2 != null && i10 < sparseArray2.size() && (arrayList = sparseArray2.get(i10)) != null) {
                    for (C5292a c5292a2 : arrayList) {
                        if (c5292a2 != null && (cVar = sparseArray3.get(c5292a2.f25806b)) != null) {
                            c5292a2.f25814j = cVar.f25915f;
                            c5292a2.f25811g = cVar.f25912c;
                            c5292a2.f25812h = cVar.f25913d;
                            c5292a2.f25813i = cVar.f25914e;
                            c5292a2.f25815k = true;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25246a(boolean z10, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updateMeteorDataByRP --> mRouteNumber = " + this.f25797a.f25837p);
        }
        if (!z10) {
            return;
        }
        this.f25879d.clear();
        this.f25881f.clear();
        double dM15562d = C3588e.m15545k().m15562d();
        if (dM15562d == 0.0d) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updateMeteorDataByRP --> units is " + dM15562d);
        }
        int i11 = 0;
        while (true) {
            C5294d c5294d = this.f25797a;
            if (i11 >= c5294d.f25837p) {
                return;
            }
            c5294d.f25836o = ((double) c5294d.f25840s[i11]) / dM15562d;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("LongDistanceNaviModel", "updateMeteorDataByRP --> routeIndex = " + i11 + ", routeDistance = " + this.f25797a.f25840s[i11] + ", units = " + dM15562d + ", mCurrentLevelLength = " + this.f25797a.f25836o);
            }
            m25242a(i11, i10);
            m25251b(i11, i10);
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25242a(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updatePassMeteorByLevel --> routeIndex = " + i10);
        }
        if (i10 < 0 || i10 >= this.f25878c.size()) {
            return;
        }
        this.f25879d.put(i10, C5307e.m25288a(this.f25878c.get(i10), i11, this.f25797a.f25836o));
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C5292a> m25241a() {
        if (this.f25797a.f25838q < this.f25877b.size()) {
            return this.f25877b.get(this.f25797a.f25838q);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C4907m m25238a(C7505c c7505c) {
        if (c7505c != null && this.f25797a.f25838q < this.f25878c.size()) {
            for (C4907m c4907m : this.f25878c.get(this.f25797a.f25838q)) {
                if (c7505c.m39797a(c4907m.f23378c.f23389d)) {
                    return c4907m;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m25240a(SparseArray<ArrayList<C5292a>> sparseArray) {
        ArrayList<C5292a> arrayList;
        C5292a c5292aM25235b;
        if (sparseArray == null || sparseArray.size() <= 0 || this.f25797a.f25838q >= sparseArray.size() || (arrayList = sparseArray.get(this.f25797a.f25838q)) == null || arrayList.size() <= 0 || (c5292aM25235b = m25235b(arrayList)) == null || !C5307e.m25294a(c5292aM25235b.f25811g)) {
            return null;
        }
        return "途经" + c5292aM25235b.f25805a + "时有" + c5292aM25235b.f25811g + "，请小心驾驶";
    }

    /* JADX INFO: renamed from: a */
    public boolean m25247a(int i10) {
        ArrayList<C4907m> arrayList;
        try {
            SparseArray<ArrayList<C4907m>> sparseArray = this.f25878c;
            return (sparseArray == null || sparseArray.size() == 0 || i10 < 0 || i10 >= sparseArray.size() || (arrayList = sparseArray.get(i10)) == null || arrayList.isEmpty()) ? false : true;
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("LongDistanceNaviModel", "isHasMeteorData --> e = " + e10);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public C5292a m25239a(C7505c c7505c, SparseArray<ArrayList<C5292a>> sparseArray) {
        ArrayList<C5292a> arrayList = sparseArray.get(this.f25797a.f25838q);
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        return c7505c != null ? m25236c(c7505c) : m25235b(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m25243a(Context context, C7505c c7505c) {
        ArrayList<C4907m> arrayListM25250b = m25250b();
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("LongDistanceNaviModel", "handleMeteorShow", "meteorList", arrayListM25250b);
        }
        if (arrayListM25250b != null && !arrayListM25250b.isEmpty()) {
            C4907m c4907mM25238a = m25238a(c7505c);
            if (c4907mM25238a != null && !arrayListM25250b.contains(c4907mM25238a)) {
                int i10 = 0;
                for (int i11 = 0; i11 < arrayListM25250b.size(); i11++) {
                    C4907m c4907m = arrayListM25250b.get(i11);
                    if (c4907m != null && c4907m.f23379d.f23382a - c4907mM25238a.f23379d.f23382a > 0) {
                        i10 = i11;
                        break;
                    }
                }
                if (i10 <= 0) {
                    arrayListM25250b.add(c4907mM25238a);
                } else {
                    arrayListM25250b.add(i10, c4907mM25238a);
                }
            }
            C5303a c5303aM25264c = C5303a.m25264c();
            C5294d c5294d = this.f25797a;
            c5303aM25264c.m25267a(context, arrayListM25250b, c7505c, c5294d, c5294d.m25211k(), false);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handleMeteorShow --> meteor is empty!!!");
        }
        TipTool.onCreateToastDialog(context, "沿途天气获取异常");
        C3588e.m15545k().m15564f();
    }
}
