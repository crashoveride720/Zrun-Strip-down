package com.baidu.navisdk.pronavi.logic.service.roadcondition;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.pronavi.data.model.C5477r;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.roadcondition.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5872c {

    /* JADX INFO: renamed from: a */
    private final C5477r f27996a;

    /* JADX INFO: renamed from: b */
    private final C5870a f27997b;

    static {
        new a(null);
    }

    public C5872c(C5477r c5477r, C5870a c5870a) {
        c5477r.getClass();
        c5870a.getClass();
        this.f27996a = c5477r;
        this.f27997b = c5870a;
    }

    /* JADX INFO: renamed from: a */
    private final C5248d m28576a(Bundle bundle) {
        C5248d c5248d = new C5248d();
        c5248d.f25604l = bundle.getInt("startShapeIdx", 0);
        c5248d.f25605m = bundle.getInt("endShapeIdx", 0);
        c5248d.f25596d = bundle.getInt("startAddDist", 0);
        c5248d.f25597e = bundle.getInt("endAddDist", 0);
        c5248d.f25599g = bundle.getInt("travelTime", 0);
        c5248d.f25598f = bundle.getInt("showAddDist", 0);
        c5248d.f25600h = bundle.getInt("jamIdx", 0);
        c5248d.f25603k = bundle.getInt("priority", 0);
        c5248d.f25595c = bundle.getInt("iconType", 0);
        c5248d.f25594b = bundle.getInt("eventType", 0);
        c5248d.f25593a = bundle.getString("eventId", null);
        c5248d.f25606n = bundle.getBoolean("isAvoidJam", false);
        if (c5248d.m24844c()) {
            return c5248d;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private final void m28579b() {
        Bundle bundle = new Bundle();
        boolean roadConditionAndJamInfo = BNRouteGuider.getInstance().getRoadConditionAndJamInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionRepository", "getRoadConditionAndJamInfo1: " + roadConditionAndJamInfo + ", " + bundle);
        }
        List<? extends C5248d> list = null;
        if (!roadConditionAndJamInfo || bundle.isEmpty()) {
            m28577a(null, null);
            return;
        }
        Bundle[] bundleArr = (Bundle[]) bundle.getParcelableArray("road_condition_array");
        Bundle[] bundleArr2 = (Bundle[]) bundle.getParcelableArray("bar_icon_array");
        if (!C5044f.f1.f24206a) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionRepository", "getRoadConditionAndJamInfo 云端控制不展示拥堵标签");
            }
            bundleArr2 = null;
        }
        if (bundleArr == null || bundleArr.length == 0) {
            m28577a(null, null);
            return;
        }
        ArrayList arrayList = new ArrayList(bundleArr.length);
        int i10 = 0;
        for (Bundle bundle2 : bundleArr) {
            C4912r c4912rM28578b = m28578b(bundle2);
            if (c4912rM28578b != null && c4912rM28578b.f23441c > 0) {
                arrayList.add(c4912rM28578b);
                i10 = c4912rM28578b.f23441c;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGRoadConditionRepository", "getRoadCondition: " + c4912rM28578b);
            }
        }
        if (bundleArr2 != null) {
            ArrayList arrayList2 = new ArrayList(bundleArr2.length);
            int i11 = bundle.getInt("jamVersion", -1);
            String string = bundle.getString("routeMD5", null);
            boolean zMo28572a = this.f27997b.mo28572a();
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGRoadConditionRepository", "getRoadConditionAndJamInfo: isSupportAvoid " + zMo28572a);
            }
            for (Bundle bundle3 : bundleArr2) {
                C5248d c5248dM28576a = m28576a(bundle3);
                EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
                if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e("RGRoadConditionRepository", "getRoadConditionJam: " + c5248dM28576a);
                }
                if (c5248dM28576a != null && c5248dM28576a.m24844c() && c5248dM28576a.f25597e <= i10) {
                    if (!zMo28572a) {
                        c5248dM28576a.f25606n = false;
                    }
                    c5248dM28576a.f25601i = i11;
                    c5248dM28576a.f25602j = string;
                    C5871b c5871b = C5871b.f27995a;
                    c5248dM28576a.f25607o = c5871b.m28575b(c5248dM28576a);
                    c5248dM28576a.f25608p = c5871b.m28574a(c5248dM28576a);
                    if (c5248dM28576a.f25595c != 3) {
                        c5248dM28576a.f25594b = 3101;
                    }
                    if (c5248dM28576a.f25598f <= 0) {
                        int i12 = c5248dM28576a.f25596d;
                        c5248dM28576a.f25598f = i12 + ((c5248dM28576a.f25597e - i12) / 2);
                    }
                    if (c5248dM28576a.f25596d <= 0 && c5248dM28576a.f25597e <= 0) {
                        int i13 = c5248dM28576a.f25598f;
                        c5248dM28576a.f25596d = i13;
                        c5248dM28576a.f25597e = i13;
                    }
                    arrayList2.add(c5248dM28576a);
                } else if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e("RGRoadConditionRepository", "getRoadConditionJam: jammode 无效");
                }
            }
            list = arrayList2;
        }
        m28577a(arrayList, list);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.roadcondition.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    private final synchronized void m28577a(List<? extends C4912r> list, List<? extends C5248d> list2) {
        try {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionRepository", "handlerLoadDone roadList= " + list + " ; jamList = " + list2 + ' ');
            }
            synchronized (this) {
                this.f27996a.m26590a(list);
                this.f27996a.m26593b(list2);
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28580a() {
        m28579b();
    }

    /* JADX INFO: renamed from: b */
    private final C4912r m28578b(Bundle bundle) {
        if (!bundle.containsKey("unEndShapeIdx") || !bundle.containsKey("enRoadCondition")) {
            return null;
        }
        C4912r c4912r = new C4912r();
        c4912r.f23439a = bundle.getInt("unEndShapeIdx", -1);
        c4912r.f23441c = bundle.getInt("unEndAddDist");
        c4912r.f23442d = bundle.getInt("unEndTravelTime");
        int i10 = bundle.getInt("enRoadCondition");
        if (i10 < 0 || i10 > 4) {
            i10 = 0;
        }
        c4912r.f23440b = i10;
        return c4912r;
    }
}
