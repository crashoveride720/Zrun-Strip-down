package com.baidu.platform.comapi.wnplatform.model;

import android.os.Bundle;
import com.baidu.entity.p068pb.IndoorNavi;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p210e.C7802c;
import com.baidu.platform.comapi.wnplatform.p210e.InterfaceC7800a;
import com.google.protobuf.micro.MessageMicro;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7839g extends AbstractC7832a {

    /* JADX INFO: renamed from: a */
    private int f38196a = 0;

    /* JADX INFO: renamed from: b */
    private int f38197b = 0;

    /* JADX INFO: renamed from: c */
    private int f38198c = 1;

    /* JADX INFO: renamed from: d */
    private ArrayList<LatLng> f38199d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private ArrayList<LatLng> f38200e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    private WalkPlan f38201f = null;

    /* JADX INFO: renamed from: a */
    public void m42222a(Bundle bundle, int i10) {
        WalkPlan walkPlan;
        WalkPlan walkPlan2;
        m42221a();
        if (bundle == null) {
            return;
        }
        this.f38198c = i10;
        this.f38196a = bundle.getInt("totaldistance");
        this.f38197b = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
        if (this.f38196a <= 0 && (walkPlan2 = this.f38201f) != null) {
            this.f38196a = m42220a(walkPlan2, C7699b.m41013m().m41124z());
        }
        if (this.f38197b <= 0 && (walkPlan = this.f38201f) != null) {
            this.f38197b = m42224b(walkPlan, C7699b.m41013m().m41124z());
        }
        double[] doubleArray = bundle.getDoubleArray("ptShapeX");
        double[] doubleArray2 = bundle.getDoubleArray("ptShapeY");
        if (doubleArray == null || doubleArray2 == null) {
            return;
        }
        LatLng latLng = new LatLng(0.0d, 0.0d);
        for (int i11 = 0; i11 < doubleArray.length; i11++) {
            LatLng latLngGcjToBaidu = CoordTrans.gcjToBaidu(new LatLng(doubleArray2[i11], doubleArray[i11]));
            this.f38200e.add(latLngGcjToBaidu);
            if (Math.abs(latLng.longitude - latLngGcjToBaidu.longitude) >= 1.0E-6d || Math.abs(latLng.latitude - latLngGcjToBaidu.latitude) >= 1.0E-6d) {
                this.f38199d.add(latLngGcjToBaidu);
                latLng = latLngGcjToBaidu;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m42224b(WalkPlan walkPlan, int i10) {
        int duration = 0;
        if (walkPlan == null) {
            return 0;
        }
        WalkPlan.Routes routes = i10 < walkPlan.getRoutesCount() ? walkPlan.getRoutes(i10) : null;
        if (routes != null) {
            Iterator<WalkPlan.Routes.Legs> it = routes.getLegsList().iterator();
            while (it.hasNext()) {
                duration += it.next().getDuration();
            }
        }
        Iterator<IndoorNavi> it2 = walkPlan.getIndoorNavisList().iterator();
        while (it2.hasNext()) {
            Iterator<IndoorNavi.Routes> it3 = it2.next().getRoutesList().iterator();
            while (it3.hasNext()) {
                Iterator<IndoorNavi.Routes.Legs> it4 = it3.next().getLegsList().iterator();
                while (it4.hasNext()) {
                    duration += it4.next().getDuration();
                }
            }
        }
        return duration;
    }

    /* JADX INFO: renamed from: c */
    public int m42226c() {
        return this.f38196a;
    }

    /* JADX INFO: renamed from: d */
    public int m42227d() {
        return this.f38197b;
    }

    /* JADX INFO: renamed from: e */
    public WalkPlan m42228e() {
        return this.f38201f;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<LatLng> m42225b() {
        return this.f38200e;
    }

    /* JADX INFO: renamed from: a */
    public void m42221a() {
        this.f38196a = 0;
        this.f38197b = 0;
        ArrayList<LatLng> arrayList = this.f38199d;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<LatLng> arrayList2 = this.f38200e;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m42223a(InterfaceC7800a interfaceC7800a) {
        MessageMicro messageMicro;
        C7802c c7802c = interfaceC7800a instanceof C7802c ? (C7802c) interfaceC7800a : null;
        if (c7802c == null || (messageMicro = c7802c.m42020a().get(0)) == null) {
            return false;
        }
        try {
            this.f38201f = (WalkPlan) messageMicro;
            C7699b.m41013m().m41054a(this.f38201f);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m42220a(WalkPlan walkPlan, int i10) {
        int distance = 0;
        if (walkPlan == null) {
            return 0;
        }
        WalkPlan.Routes routes = i10 < walkPlan.getRoutesCount() ? walkPlan.getRoutes(i10) : null;
        if (routes != null) {
            Iterator<WalkPlan.Routes.Legs> it = routes.getLegsList().iterator();
            while (it.hasNext()) {
                distance += it.next().getDistance();
            }
        }
        Iterator<IndoorNavi> it2 = walkPlan.getIndoorNavisList().iterator();
        while (it2.hasNext()) {
            Iterator<IndoorNavi.Routes> it3 = it2.next().getRoutesList().iterator();
            while (it3.hasNext()) {
                Iterator<IndoorNavi.Routes.Legs> it4 = it3.next().getLegsList().iterator();
                while (it4.hasNext()) {
                    distance += it4.next().getDistance();
                }
            }
        }
        return distance;
    }
}
