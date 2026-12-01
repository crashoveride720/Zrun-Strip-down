package com.baidu.navisdk.module.routeresultbase.logic.longdistance.route;

import android.content.Context;
import android.util.SparseArray;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.C3590g;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.AbstractC5288b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.InterfaceC5287a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5310c;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.route.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5296b extends AbstractC5288b {

    /* JADX INFO: renamed from: b */
    public SparseArray<ArrayList<C5295a>> f25864b;

    /* JADX INFO: renamed from: c */
    public SparseArray<ArrayList<C5295a>> f25865c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.route.b$a */
    public class a implements Comparator {

        /* JADX INFO: renamed from: a */
        C5295a f25866a;

        /* JADX INFO: renamed from: b */
        C5295a f25867b;

        public a(C5296b c5296b) {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            C5295a c5295a = (C5295a) obj;
            this.f25866a = c5295a;
            C5295a c5295a2 = (C5295a) obj2;
            this.f25867b = c5295a2;
            int i10 = c5295a.f25862i;
            int i11 = c5295a2.f25862i;
            if (i10 < i11) {
                return -1;
            }
            return i10 > i11 ? 1 : 0;
        }
    }

    public C5296b(C5294d c5294d) {
        super(c5294d);
        this.f25864b = new SparseArray<>();
        this.f25865c = new SparseArray<>();
    }

    /* JADX INFO: renamed from: a */
    public void m25221a(int i10) {
        int iRint = (int) Math.rint(this.f25797a.f25836o / 2.0d);
        ArrayList<C5295a> arrayList = new ArrayList<>();
        ArrayList<C5295a> arrayList2 = this.f25864b.get(i10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updatePassRouteByLevel --> routeIndex = " + i10 + ", totalList = " + arrayList2);
            StringBuilder sb2 = new StringBuilder("updatePassRouteByLevel count is ");
            sb2.append(iRint);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(arrayList2 == null ? 0 : arrayList2.size());
            LogUtil.m37974e("LongDistanceNaviModel", sb2.toString());
        }
        if (arrayList2 == null || arrayList2.size() <= 0) {
            this.f25865c.append(i10, arrayList);
            return;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            if (arrayList2.get(i12) != null) {
                C5295a c5295a = new C5295a();
                c5295a.m25218a((InterfaceC5287a) arrayList2.get(i12));
                arrayList.add(c5295a);
                i11++;
                if (i11 >= iRint) {
                    break;
                }
            }
        }
        Collections.sort(arrayList, new a(this));
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updatePassRouteByLevel --> routeIndex = " + i10 + ", showList = " + arrayList);
        }
        this.f25865c.append(i10, arrayList);
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C5295a> m25223b() {
        if (this.f25797a.f25838q < this.f25865c.size()) {
            return this.f25865c.get(this.f25797a.f25838q);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m25224c() {
        ArrayList<C5295a> arrayList;
        SparseArray<ArrayList<C5295a>> sparseArray = this.f25864b;
        if (sparseArray != null) {
            int size = sparseArray.size();
            int i10 = this.f25797a.f25838q;
            if (size > i10 && (arrayList = this.f25864b.get(i10)) != null && arrayList.size() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C5295a m25219a(C7505c c7505c) {
        SparseArray<ArrayList<C5295a>> sparseArray;
        ArrayList<C5295a> arrayList;
        if (c7505c != null && (sparseArray = this.f25865c) != null && this.f25797a.f25838q < sparseArray.size() && (arrayList = this.f25865c.get(this.f25797a.f25838q)) != null && arrayList.size() > 0) {
            for (C5295a c5295a : arrayList) {
                if (c5295a != null && c7505c.equals(c5295a.f25859f)) {
                    return c5295a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m25220a() {
        ArrayList<C5295a> arrayList;
        SparseArray<ArrayList<C5295a>> sparseArray = this.f25864b;
        if (sparseArray == null || sparseArray.size() <= 0 || this.f25797a.f25838q >= this.f25864b.size() || (arrayList = this.f25864b.get(this.f25797a.f25838q)) == null || arrayList.size() <= 0) {
            return null;
        }
        int i10 = 0;
        for (C5295a c5295a : arrayList) {
            if (c5295a != null && c5295a.f25858e) {
                i10 += c5295a.f25857d;
            }
        }
        C5294d c5294d = this.f25797a;
        int i11 = c5294d.f25838q;
        int i12 = i11 < 5 ? c5294d.f25840s[i11] - i10 : 0;
        if (i10 < 1000 && i12 < 1000) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer("途经");
        if (i10 >= 1000) {
            stringBuffer.append("高速路段" + (i10 / 1000) + "公里");
            if (i12 >= 1000) {
                stringBuffer.append("，");
            }
        }
        if (i12 >= 1000) {
            stringBuffer.append("非高速路段" + (i12 / 1000) + "公里");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m25222a(Context context, C7505c c7505c) {
        boolean z10;
        C7505c c7505c2;
        float fM25148c;
        float fM25151d;
        ArrayList<C5295a> arrayListM25223b = m25223b();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handlePassRouteShow --> weatherList = " + arrayListM25223b + ", point = " + c7505c);
        }
        if (arrayListM25223b != null && arrayListM25223b.size() > 0) {
            ArrayList<C3590g> arrayList = new ArrayList<>();
            C3590g c3590g = null;
            C5295a c5295aM25219a = c7505c != null ? m25219a(c7505c) : null;
            for (int i10 = 0; i10 < arrayListM25223b.size(); i10++) {
                C5310c c5310c = new C5310c(context);
                C5295a c5295a = arrayListM25223b.get(i10);
                if (c5295a != null) {
                    if ((i10 == 0 && c7505c == null) || ((c7505c != null && c5295aM25219a != null && (c7505c2 = c5295a.f25859f) != null && c7505c2.equals(c5295aM25219a.f25859f)) || (c5295aM25219a == null && i10 == 0 && c7505c != null))) {
                        this.f25797a.m25198a(c5295a.f25859f);
                        z10 = true;
                        c5310c.m25330a(true, c5295a, i10);
                    } else {
                        c5310c.m25330a(false, c5295a, i10);
                        z10 = false;
                    }
                    if (i10 % 2 == 0) {
                        fM25148c = C5289c.m25133a(2, z10);
                        fM25151d = C5289c.m25143b(2, z10);
                    } else {
                        fM25148c = C5289c.m25148c(2, z10);
                        fM25151d = C5289c.m25151d(2, z10);
                    }
                    C3590g c3590gM25136a = C5289c.m25136a(c5310c, c5295a.f25859f, z10, fM25148c, fM25151d);
                    if (c3590gM25136a != null) {
                        if (z10) {
                            c3590g = c3590gM25136a;
                        } else {
                            arrayList.add(c3590gM25136a);
                        }
                    }
                }
            }
            if (c3590g != null) {
                arrayList.add(c3590g);
            }
            m25132a(arrayList);
            return;
        }
        C3588e.m15545k().m15564f();
    }
}
