package com.baidu.navisdk.module.routeresultbase.logic.longdistance.city;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.C3590g;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.AbstractC5288b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.InterfaceC5287a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5309b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5293b extends AbstractC5288b {

    /* JADX INFO: renamed from: b */
    public SparseArray<ArrayList<C5292a>> f25816b;

    /* JADX INFO: renamed from: c */
    public SparseArray<ArrayList<C5292a>> f25817c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.b$a */
    public class a {

        /* JADX INFO: renamed from: a */
        int f25818a = 99;

        /* JADX INFO: renamed from: b */
        int f25819b;

        /* JADX INFO: renamed from: c */
        int f25820c;

        public a(C5293b c5293b) {
        }
    }

    public C5293b(C5294d c5294d) {
        super(c5294d);
        this.f25816b = new SparseArray<>();
        this.f25817c = new SparseArray<>();
    }

    /* JADX INFO: renamed from: a */
    public void m25165a(int i10, SparseArray<ArrayList<C5292a>> sparseArray) {
        int i11;
        String str;
        int i12;
        String str2;
        int iRint = (int) Math.rint(this.f25797a.f25836o / 1.3d);
        LogUtil.m37974e("LongDistanceNaviModel", "updatePassCityByLevel showsize is " + iRint);
        ArrayList<C5292a> arrayList = new ArrayList<>();
        ArrayList<C5292a> arrayList2 = new ArrayList<>();
        ArrayList<C5292a> arrayList3 = this.f25816b.get(i10);
        boolean z10 = LogUtil.LOGGABLE;
        String str3 = SystemInfoUtil.COMMA;
        String str4 = "updatePassCityByLevel --> routeIndex = ";
        int i13 = 0;
        if (z10) {
            LogUtil.m37974e("LongDistanceNaviModel", "updatePassCityByLevel --> routeIndex = " + i10 + ", totalList = " + arrayList3);
            StringBuilder sb2 = new StringBuilder("updatePassCityByLevel showSize is ");
            sb2.append(iRint);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(arrayList3 == null ? 0 : arrayList3.size());
            LogUtil.m37974e("LongDistanceNaviModel", sb2.toString());
        }
        if (arrayList3 == null || arrayList3.size() <= 0) {
            this.f25817c.append(i10, arrayList);
            sparseArray.append(i10, arrayList2);
            return;
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        int size = arrayList4.size();
        if (size > 0) {
            arrayList4.remove(0);
            size--;
        }
        a aVar = new a(this);
        int i14 = 0;
        int i15 = -1;
        while (true) {
            i11 = size - 1;
            if (i13 >= i11 || size < 1) {
                str = str4;
                break;
            }
            C5292a c5292a = (C5292a) arrayList4.get(i13);
            if (c5292a == null) {
                str = str4;
                str2 = str3;
            } else {
                String str5 = str3;
                str = str4;
                int iM25131a = m25131a(c5292a.f25807c, 1.3d);
                LogUtil.m37974e("LongDistanceNaviModel", "updatePassCityByLevel segment is " + iM25131a);
                if (i15 == iM25131a || i13 == 0) {
                    StringBuilder sb3 = new StringBuilder("updatePassCityByLevel info is ");
                    sb3.append(c5292a.f25810f);
                    str2 = str5;
                    sb3.append(str2);
                    sb3.append(aVar.f25818a);
                    LogUtil.m37974e("LongDistanceNaviModel", sb3.toString());
                    if (c5292a.f25810f < aVar.f25818a) {
                        m25161a(c5292a, i13, aVar, iM25131a);
                    }
                } else {
                    if (i15 != -1 || i13 == size - 2) {
                        C5292a c5292a2 = new C5292a();
                        c5292a2.m25160a((InterfaceC5287a) arrayList4.get(aVar.f25819b));
                        arrayList.add(c5292a2);
                        arrayList2.add(c5292a2);
                        m25161a(c5292a, i13, aVar, iM25131a);
                        i14++;
                    }
                    str2 = str5;
                }
                int i16 = i14;
                LogUtil.m37974e("LongDistanceNaviModel", "updatePassCityByLevel tempSegment is " + iM25131a);
                if (i16 >= iRint) {
                    break;
                }
                i15 = iM25131a;
                i14 = i16;
            }
            i13++;
            str3 = str2;
            str4 = str;
        }
        C5292a c5292a3 = (arrayList4.size() <= i11 || i11 < 0) ? null : (C5292a) arrayList4.get(i11);
        if (aVar.f25819b == size - 2 && c5292a3 != null) {
            C5292a c5292a4 = new C5292a();
            c5292a4.m25160a((InterfaceC5287a) arrayList4.get(aVar.f25819b));
            int iM25131a2 = m25131a(c5292a4.f25807c, 1.3d);
            int iM25131a3 = m25131a(c5292a3.f25807c, 1.3d);
            if (!arrayList.contains(c5292a4) && iM25131a2 != iM25131a3) {
                arrayList.add(c5292a4);
                arrayList2.add(c5292a4);
            }
        }
        if (c5292a3 != null) {
            arrayList.add(c5292a3);
            arrayList2.add(c5292a3);
        }
        if (LogUtil.LOGGABLE) {
            String str6 = str;
            StringBuilder sb4 = new StringBuilder(str6);
            i12 = i10;
            sb4.append(i12);
            sb4.append(", showCityList = ");
            sb4.append(arrayList);
            LogUtil.m37974e("LongDistanceNaviModel", sb4.toString());
            LogUtil.m37974e("LongDistanceNaviModel", str6 + i12 + ", showWeatherList = " + arrayList2);
        } else {
            i12 = i10;
        }
        this.f25817c.append(i12, arrayList);
        sparseArray.append(i12, arrayList2);
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C5292a> m25167b() {
        if (this.f25797a.f25838q < this.f25817c.size()) {
            return this.f25817c.get(this.f25797a.f25838q);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m25168c() {
        ArrayList<C5292a> arrayList;
        SparseArray<ArrayList<C5292a>> sparseArray = this.f25816b;
        if (sparseArray != null) {
            int size = sparseArray.size();
            int i10 = this.f25797a.f25838q;
            if (size > i10 && (arrayList = this.f25816b.get(i10)) != null && arrayList.size() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m25163a() {
        SparseArray<ArrayList<C5292a>> sparseArray = this.f25816b;
        if (sparseArray == null || sparseArray.size() <= 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        ArrayList<C5292a> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < this.f25816b.size(); i10++) {
            ArrayList<C5292a> arrayList2 = this.f25816b.get(i10);
            if (arrayList2 != null && arrayList2.size() > 0) {
                for (C5292a c5292a : arrayList2) {
                    if (c5292a != null && !m25162a(c5292a.f25806b, arrayList)) {
                        arrayList.add(c5292a);
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            if (arrayList.size() == 1) {
                sb2.append(arrayList.get(0).f25806b);
                sb3.append(arrayList.get(0).f25808d);
            } else {
                for (int i11 = 0; i11 < arrayList.size() - 1; i11++) {
                    C5292a c5292a2 = arrayList.get(i11);
                    if (c5292a2 != null) {
                        sb2.append(c5292a2.f25806b);
                        sb2.append("|");
                        sb3.append(c5292a2.f25808d);
                        sb3.append("|");
                    }
                }
                C5292a c5292a3 = arrayList.get(arrayList.size() - 1);
                if (c5292a3 != null) {
                    sb2.append(c5292a3.f25806b);
                    sb3.append(c5292a3.f25808d);
                }
            }
        }
        LogUtil.m37974e("LongDistanceNaviModel", "getCityIdString ".concat(sb2.toString()));
        LogUtil.m37974e("LongDistanceNaviModel", "getCityEtaString ".concat(sb3.toString()));
        bundle.putString("cityId", sb2.toString());
        bundle.putString("cityEta", sb3.toString());
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    private boolean m25162a(int i10, ArrayList<C5292a> arrayList) {
        Iterator<C5292a> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().f25806b == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C5292a m25164a(C7505c c7505c) {
        SparseArray<ArrayList<C5292a>> sparseArray;
        ArrayList<C5292a> arrayList;
        if (c7505c != null && (sparseArray = this.f25817c) != null && this.f25797a.f25838q < sparseArray.size() && (arrayList = this.f25817c.get(this.f25797a.f25838q)) != null && arrayList.size() > 0) {
            for (C5292a c5292a : arrayList) {
                if (c5292a != null && c7505c.m39797a(c5292a.f25809e)) {
                    return c5292a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m25161a(C5292a c5292a, int i10, a aVar, int i11) {
        aVar.f25820c = i11;
        aVar.f25818a = c5292a.f25810f;
        aVar.f25819b = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m25166a(Context context, C7505c c7505c) {
        boolean z10;
        boolean z11;
        float fM25148c;
        float fM25151d;
        C3590g c3590gM25135a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<C5292a> arrayListM25167b = m25167b();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handlePassCityShow --> weatherList = " + arrayListM25167b + ", point = " + c7505c);
        }
        if (arrayListM25167b != null && arrayListM25167b.size() != 0) {
            ArrayList<C3590g> arrayList = new ArrayList<>();
            int i10 = 0;
            while (true) {
                z10 = true;
                if (i10 >= arrayListM25167b.size()) {
                    break;
                }
                C5292a c5292a = arrayListM25167b.get(i10);
                if (c5292a != null && (c3590gM25135a = C5289c.m25135a(1, c5292a.f25809e)) != null) {
                    arrayList.add(c3590gM25135a);
                }
                i10++;
            }
            C3590g c3590g = null;
            C5292a c5292aM25164a = c7505c != null ? m25164a(c7505c) : null;
            int i11 = 0;
            while (i11 < arrayListM25167b.size()) {
                C5309b c5309b = new C5309b(context);
                C5292a c5292a2 = arrayListM25167b.get(i11);
                if (c5292a2 != null) {
                    if ((c7505c == null && i11 == 0) || ((c7505c != null && c5292aM25164a != null && c5292a2.f25806b == c5292aM25164a.f25806b) || (c5292aM25164a == null && i11 == 0))) {
                        c5309b.m25319a(z10, c5292a2, i11);
                        this.f25797a.m25198a(c5292a2.f25809e);
                        z11 = z10;
                    } else {
                        c5309b.m25319a(false, c5292a2, i11);
                        z11 = false;
                    }
                    int i12 = this.f25797a.f25843v;
                    if (i11 % 2 == 0) {
                        fM25148c = C5289c.m25133a(i12, z11);
                        fM25151d = C5289c.m25143b(i12, z11);
                    } else {
                        fM25148c = C5289c.m25148c(i12, z11);
                        fM25151d = C5289c.m25151d(i12, z11);
                    }
                    C3590g c3590gM25136a = C5289c.m25136a(c5309b, c5292a2.f25809e, z11, fM25148c, fM25151d);
                    if (c3590gM25136a != null) {
                        if (z11) {
                            c3590g = c3590gM25136a;
                        } else {
                            arrayList.add(c3590gM25136a);
                        }
                    }
                }
                i11++;
                z10 = true;
            }
            if (c3590g != null) {
                arrayList.add(c3590g);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            LogUtil.m37974e("LongDistanceNaviModel", "time 2 is " + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            m25132a(arrayList);
            LogUtil.m37974e("LongDistanceNaviModel", "time 3 is " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            return;
        }
        C3588e.m15545k().m15564f();
    }
}
