package com.baidu.platform.comapi.wnplatform.model;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7838f {

    /* JADX INFO: renamed from: a */
    private final Bundle f38195a;

    public C7838f(Bundle bundle) {
        this.f38195a = bundle;
    }

    /* JADX INFO: renamed from: a */
    public int m42207a() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("nCurRouteShapeIdx")) {
            return this.f38195a.getInt("nCurRouteShapeIdx", -1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public int m42208b() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("mapLevel")) {
            return this.f38195a.getInt("mapLevel", -1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public int m42209c() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("naviScene")) {
            return this.f38195a.getInt("naviScene", -1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public int m42210d() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("naviType")) {
            return this.f38195a.getInt("naviType", -1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public int m42211e() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("rotateAngle")) {
            return this.f38195a.getInt("rotateAngle", -1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public int m42212f() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("routeAngle")) {
            return this.f38195a.getInt("routeAngle", -1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public LatLng m42213g() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("stCurRouteProjectPosX") && this.f38195a.containsKey("stCurRouteProjectPosY")) {
            return new LatLng(this.f38195a.getDouble("stCurRouteProjectPosY", 0.0d), this.f38195a.getDouble("stCurRouteProjectPosX", 0.0d));
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public LatLng m42214h() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("stCurStartPosX") && this.f38195a.containsKey("stCurStartPosY")) {
            return new LatLng(this.f38195a.getDouble("stCurStartPosY", 0.0d), this.f38195a.getDouble("stCurStartPosX", 0.0d));
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public LatLng m42215i() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("stPosX") && this.f38195a.containsKey("stPosY")) {
            return new LatLng(this.f38195a.getDouble("stPosY", 0.0d), this.f38195a.getDouble("stPosX", 0.0d));
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m42216j() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("bGuide")) {
            return this.f38195a.getBoolean("bGuide", false);
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m42217k() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("bMatchPosLinkIsUnverified")) {
            return this.f38195a.getBoolean("bMatchPosLinkIsUnverified", false);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean m42218l() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("bIsNearOrFarawayStatus")) {
            return this.f38195a.getBoolean("bIsNearOrFarawayStatus", false);
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m42219m() {
        Bundle bundle = this.f38195a;
        if (bundle != null && bundle.containsKey("bRedLine")) {
            return this.f38195a.getBoolean("bRedLine", false);
        }
        return false;
    }
}
