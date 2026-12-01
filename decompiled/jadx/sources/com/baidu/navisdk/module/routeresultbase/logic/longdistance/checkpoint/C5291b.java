package com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint;

import android.content.Context;
import android.util.SparseArray;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.C3590g;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.AbstractC5288b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5308a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5291b extends AbstractC5288b {

    /* JADX INFO: renamed from: b */
    public SparseArray<ArrayList<C5290a>> f25803b;

    /* JADX INFO: renamed from: c */
    public SparseArray<ArrayList<C5290a>> f25804c;

    public C5291b(C5294d c5294d) {
        super(c5294d);
        this.f25803b = new SparseArray<>();
        this.f25804c = new SparseArray<>();
    }

    /* JADX INFO: renamed from: a */
    public void m25157a(int i10) {
        ArrayList<C5290a> arrayList;
        double d10;
        double d11 = 1.3d;
        int iRint = (int) Math.rint(this.f25797a.f25836o / 1.3d);
        ArrayList arrayList2 = new ArrayList();
        ArrayList<C5290a> arrayList3 = this.f25803b.get(i10);
        int i11 = 0;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "updatePassCheckpointByLevel --> routeIndex = " + i10 + ", totalList = " + arrayList3);
            StringBuilder sb2 = new StringBuilder("updatePassCheckpointByLevel count is ");
            sb2.append(iRint);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(arrayList3 == null ? 0 : arrayList3.size());
            LogUtil.m37974e("LongDistanceNaviModel", sb2.toString());
        }
        if (arrayList3 == null || arrayList3.size() <= 0) {
            this.f25804c.append(i10, (ArrayList<C5290a>) arrayList2);
            return;
        }
        double dM15562d = C3588e.m15545k().m15562d() * 1.3d;
        int i12 = -1;
        int i13 = 0;
        while (i11 < arrayList3.size()) {
            C5290a c5290a = arrayList3.get(i11);
            if (c5290a == null) {
                arrayList = arrayList3;
                d10 = dM15562d;
            } else {
                arrayList = arrayList3;
                d10 = dM15562d;
                int iM25131a = m25131a(c5290a.f25799b, d11);
                LogUtil.m37974e("LongDistanceNaviModel", "updatePassCheckpointByLevel tempSegment is " + iM25131a + SystemInfoUtil.COMMA + i12);
                if (iM25131a != i12) {
                    double dM15562d2 = C3588e.m15545k().m15562d() * d11;
                    if (dM15562d2 != 0.0d) {
                        double d12 = c5290a.f25799b;
                        if (d12 - (dM15562d2 * ((double) ((int) (d12 / dM15562d2)))) < d10) {
                            i13++;
                            C5290a c5290a2 = new C5290a();
                            c5290a2.m25154a(c5290a);
                            arrayList2.add(c5290a2);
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
            LogUtil.m37974e("LongDistanceNaviModel", "updatePassCheckpointByLevel --> routeIndex = " + i10 + ", showList = " + arrayList2);
        }
        this.f25804c.append(i10, (ArrayList<C5290a>) arrayList2);
    }

    /* JADX INFO: renamed from: b */
    public boolean m25159b() {
        ArrayList<C5290a> arrayList;
        SparseArray<ArrayList<C5290a>> sparseArray = this.f25803b;
        if (sparseArray != null) {
            int size = sparseArray.size();
            int i10 = this.f25797a.f25838q;
            if (size > i10 && (arrayList = this.f25803b.get(i10)) != null && arrayList.size() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C5290a m25155a(C7505c c7505c) {
        SparseArray<ArrayList<C5290a>> sparseArray;
        ArrayList<C5290a> arrayList;
        if (c7505c != null && (sparseArray = this.f25804c) != null && this.f25797a.f25838q < sparseArray.size() && (arrayList = this.f25804c.get(this.f25797a.f25838q)) != null && arrayList.size() > 0) {
            for (C5290a c5290a : arrayList) {
                if (c5290a != null && c7505c.equals(c5290a.f25801d)) {
                    return c5290a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C5290a> m25156a() {
        if (this.f25797a.f25838q < this.f25804c.size()) {
            return this.f25804c.get(this.f25797a.f25838q);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m25158a(Context context, C7505c c7505c) {
        C3590g c3590gM25135a;
        ArrayList<C5290a> arrayListM25156a = m25156a();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "handlePassServiceShow --> weatherList = " + arrayListM25156a + ", point = " + c7505c);
        }
        if (arrayListM25156a != null && arrayListM25156a.size() > 0) {
            ArrayList<C3590g> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < arrayListM25156a.size(); i10++) {
                C5290a c5290a = arrayListM25156a.get(i10);
                if (c5290a != null && (c3590gM25135a = C5289c.m25135a(5, c5290a.f25801d)) != null) {
                    arrayList.add(c3590gM25135a);
                }
            }
            C5290a c5290aM25155a = m25155a(c7505c);
            C5308a c5308a = new C5308a(context);
            if (c5290aM25155a != null) {
                c5308a.m25310a(c5290aM25155a);
                this.f25797a.m25198a(c5290aM25155a.f25801d);
                C3590g c3590gM25136a = C5289c.m25136a(c5308a, c5290aM25155a.f25801d, false, 0.52f, 1.6f);
                if (c3590gM25136a != null) {
                    arrayList.add(c3590gM25136a);
                }
            }
            m25132a(arrayList);
            return;
        }
        C3588e.m15545k().m15564f();
    }
}
