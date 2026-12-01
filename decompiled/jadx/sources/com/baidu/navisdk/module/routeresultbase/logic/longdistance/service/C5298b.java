package com.baidu.navisdk.module.routeresultbase.logic.longdistance.service;

import android.content.Context;
import android.util.SparseArray;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.C3590g;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.AbstractC5288b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5311d;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5312e;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.service.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5298b extends AbstractC5288b {

    /* JADX INFO: renamed from: b */
    public SparseArray<ArrayList<C5297a>> f25875b;

    /* JADX INFO: renamed from: c */
    public SparseArray<ArrayList<C5297a>> f25876c;

    public C5298b(C5294d c5294d) {
        super(c5294d);
        this.f25875b = new SparseArray<>();
        this.f25876c = new SparseArray<>();
    }

    /* JADX INFO: renamed from: a */
    public void m25229a(int i10) {
        ArrayList<C5297a> arrayList;
        double d10;
        double d11 = 1.3d;
        int iRint = (int) Math.rint(this.f25797a.f25836o / 1.3d);
        ArrayList arrayList2 = new ArrayList();
        ArrayList<C5297a> arrayList3 = this.f25875b.get(i10);
        int i11 = 0;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updatePassServiceByLevel --> routeIndex = " + i10 + ", totalList = " + arrayList3);
            StringBuilder sb2 = new StringBuilder("updatePassServiceByLevel count is ");
            sb2.append(iRint);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(arrayList3 == null ? 0 : arrayList3.size());
            LogUtil.m37974e("LongDistanceNaviModel", sb2.toString());
        }
        if (arrayList3 == null || arrayList3.size() <= 0) {
            this.f25876c.append(i10, (ArrayList<C5297a>) arrayList2);
            return;
        }
        double dM15562d = C3588e.m15545k().m15562d() * 1.3d;
        int i12 = -1;
        int i13 = 0;
        while (i11 < arrayList3.size()) {
            C5297a c5297a = arrayList3.get(i11);
            if (c5297a == null) {
                arrayList = arrayList3;
                d10 = dM15562d;
            } else {
                arrayList = arrayList3;
                d10 = dM15562d;
                int iM25131a = m25131a(c5297a.f25869b, d11);
                LogUtil.m37974e("LongDistanceNaviModel", "updatePassServiceByLevel tempSegment is " + iM25131a + SystemInfoUtil.COMMA + i12);
                if (iM25131a != i12) {
                    double dM15562d2 = C3588e.m15545k().m15562d() * d11;
                    if (dM15562d2 != 0.0d) {
                        double d12 = c5297a.f25869b;
                        if (d12 - (dM15562d2 * ((double) ((int) (d12 / dM15562d2)))) < d10) {
                            i13++;
                            C5297a c5297a2 = new C5297a();
                            c5297a2.m25225a(c5297a);
                            arrayList2.add(c5297a2);
                        }
                        if (i13 >= iRint) {
                            break;
                        }
                    }
                    i12 = iM25131a;
                } else {
                    continue;
                }
            }
            i11++;
            arrayList3 = arrayList;
            dM15562d = d10;
            d11 = 1.3d;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updatePassServiceByLevel --> routeIndex = " + i10 + ", showList = " + arrayList2);
        }
        this.f25876c.append(i10, (ArrayList<C5297a>) arrayList2);
    }

    /* JADX INFO: renamed from: b */
    public void m25232b(Context context, C7505c c7505c) {
        ArrayList<C5297a> arrayListM25231b = m25231b();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handlePassServiceShow --> weatherList = " + arrayListM25231b + ", point = " + c7505c);
        }
        if (arrayListM25231b == null || arrayListM25231b.size() <= 0) {
            C3588e.m15545k().m15564f();
            return;
        }
        C5297a c5297aM25226b = m25226b(c7505c);
        ArrayList<C3590g> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < arrayListM25231b.size(); i10++) {
            C5297a c5297a = arrayListM25231b.get(i10);
            if (c5297a != null) {
                C5311d c5311d = new C5311d(context);
                c5311d.m25346b(c5297a);
                C3590g c3590gM25138a = C5289c.m25138a(c5311d, c5297a.f25871d, c5297a.equals(c5297aM25226b));
                if (c3590gM25138a != null) {
                    arrayList.add(c3590gM25138a);
                }
            }
        }
        if (c5297aM25226b != null) {
            C5311d c5311d2 = new C5311d(context);
            c5311d2.m25345a(c5297aM25226b);
            this.f25797a.m25197a(c5297aM25226b);
            this.f25797a.m25198a(c5297aM25226b.f25871d);
            C3590g c3590gM25137a = C5289c.m25137a(c5311d2, c5297aM25226b.f25871d);
            if (c3590gM25137a != null) {
                arrayList.add(c3590gM25137a);
            }
        } else {
            this.f25797a.m25197a((C5297a) null);
        }
        m25132a(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public void m25233c(Context context, C7505c c7505c) {
        C3590g c3590gM25135a;
        ArrayList<C5297a> arrayListM25231b = m25231b();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handlePassServiceShow --> weatherList = " + arrayListM25231b + ", point = " + c7505c);
        }
        if (arrayListM25231b == null || arrayListM25231b.size() <= 0) {
            C3588e.m15545k().m15564f();
            return;
        }
        ArrayList<C3590g> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < arrayListM25231b.size(); i10++) {
            C5297a c5297a = arrayListM25231b.get(i10);
            if (c5297a != null && (c3590gM25135a = C5289c.m25135a(3, c5297a.f25871d)) != null) {
                arrayList.add(c3590gM25135a);
            }
        }
        C5297a c5297aM25227a = m25227a(c7505c);
        C5312e c5312e = new C5312e(context);
        if (c5297aM25227a != null) {
            c5312e.m25351a(c5297aM25227a);
            this.f25797a.m25198a(c5297aM25227a.f25871d);
            C3590g c3590gM25136a = C5289c.m25136a(c5312e, c5297aM25227a.f25871d, false, 0.52f, 1.6f);
            if (c3590gM25136a != null) {
                arrayList.add(c3590gM25136a);
            }
        }
        m25132a(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public boolean m25234c() {
        ArrayList<C5297a> arrayList;
        SparseArray<ArrayList<C5297a>> sparseArray = this.f25875b;
        if (sparseArray != null) {
            int size = sparseArray.size();
            int i10 = this.f25797a.f25838q;
            if (size > i10 && (arrayList = this.f25875b.get(i10)) != null && arrayList.size() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C5297a> m25231b() {
        if (this.f25797a.f25838q < this.f25876c.size()) {
            return this.f25876c.get(this.f25797a.f25838q);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private C5297a m25226b(C7505c c7505c) {
        SparseArray<ArrayList<C5297a>> sparseArray;
        ArrayList<C5297a> arrayList;
        if (c7505c != null && (sparseArray = this.f25875b) != null && sparseArray.size() > 0 && this.f25797a.f25838q < this.f25875b.size() && (arrayList = this.f25875b.get(this.f25797a.f25838q)) != null && arrayList.size() > 0) {
            for (C5297a c5297a : arrayList) {
                if (c5297a != null && c7505c.equals(c5297a.f25871d)) {
                    return c5297a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C5297a m25227a(C7505c c7505c) {
        SparseArray<ArrayList<C5297a>> sparseArray;
        ArrayList<C5297a> arrayList;
        if (c7505c != null && (sparseArray = this.f25876c) != null && this.f25797a.f25838q < sparseArray.size() && (arrayList = this.f25876c.get(this.f25797a.f25838q)) != null && arrayList.size() > 0) {
            for (C5297a c5297a : arrayList) {
                if (c5297a != null && c7505c.equals(c5297a.f25871d)) {
                    return c5297a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m25228a() {
        ArrayList<C5297a> arrayList;
        SparseArray<ArrayList<C5297a>> sparseArray = this.f25875b;
        if (sparseArray == null || sparseArray.size() <= 0 || this.f25797a.f25838q >= this.f25875b.size() || (arrayList = this.f25875b.get(this.f25797a.f25838q)) == null || arrayList.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer("沿途经过");
        stringBuffer.append(arrayList.size());
        stringBuffer.append("个服务区，请合理安排休息");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m25230a(Context context, C7505c c7505c) {
        if (C4820j.m21710e()) {
            m25232b(context, c7505c);
        } else {
            m25233c(context, c7505c);
        }
    }
}
