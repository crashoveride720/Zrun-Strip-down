package com.baidu.navisdk.module.nearbysearch.model;

import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.module.nearbysearch.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5119a extends RoutePlanNode {

    /* JADX INFO: renamed from: a */
    private String f24666a;

    /* JADX INFO: renamed from: b */
    private String f24667b;

    public C5119a(String str, String str2, GeoPoint geoPoint) {
        this.mName = str == null ? "" : str;
        this.mUID = str2 == null ? "" : str2;
        this.mGeoPoint = new GeoPoint(geoPoint);
    }

    /* JADX INFO: renamed from: a */
    public boolean m23645a(Object obj) {
        GeoPoint geoPoint;
        if (this == obj) {
            return true;
        }
        if (obj != null && C5119a.class == obj.getClass()) {
            C5119a c5119a = (C5119a) obj;
            if (!(TextUtils.isEmpty(this.mUID) && TextUtils.isEmpty(c5119a.mUID)) && TextUtils.equals(this.mUID, c5119a.mUID)) {
                return true;
            }
            String str = this.mName;
            String str2 = c5119a.mName;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            GeoPoint geoPoint2 = this.mGeoPoint;
            if (geoPoint2 != null && (geoPoint = c5119a.mGeoPoint) != null) {
                return geoPoint2.approximate(geoPoint);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public String m23646b() {
        return this.f24666a;
    }

    /* JADX INFO: renamed from: c */
    public void m23648c(String str) {
        this.f24666a = str;
    }

    @Override // com.baidu.navisdk.model.datastruct.RoutePlanNode
    /* JADX INFO: renamed from: clone */
    public C5119a mo99640clone() {
        C5119a c5119a = new C5119a(this);
        c5119a.mId = this.mId;
        String str = this.mName;
        if (str == null) {
            str = "";
        }
        c5119a.mName = str;
        String str2 = this.f24666a;
        if (str2 == null) {
            str2 = "";
        }
        c5119a.f24666a = str2;
        String str3 = this.f24667b;
        c5119a.f24667b = str3 != null ? str3 : "";
        c5119a.mGeoPoint = this.mGeoPoint == null ? null : new GeoPoint(this.mGeoPoint.getLongitudeE6(), this.mGeoPoint.getLatitudeE6());
        return c5119a;
    }

    public boolean equals(Object obj) {
        GeoPoint geoPoint;
        GeoPoint geoPoint2;
        if (this == obj) {
            return true;
        }
        if (obj != null && C5119a.class == obj.getClass()) {
            C5119a c5119a = (C5119a) obj;
            String str = this.mName;
            String str2 = c5119a.mName;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.mUID;
            String str4 = c5119a.mUID;
            if (str3 == null ? str4 != null : !str3.equals(str4)) {
                return false;
            }
            boolean zM21710e = C4820j.m21710e();
            GeoPoint geoPoint3 = this.mGeoPoint;
            if (zM21710e) {
                return (geoPoint3 == null || (geoPoint2 = c5119a.mGeoPoint) == null || !geoPoint3.equals(geoPoint2)) ? false : true;
            }
            if (geoPoint3 != null && (geoPoint = c5119a.mGeoPoint) != null && geoPoint3.equals(geoPoint) && this.mId == c5119a.mId) {
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.navisdk.model.datastruct.RoutePlanNode
    public String toString() {
        return "ApproachPoi{" + super.toString() + "， mCategoryName='" + this.f24666a + "', mBrandName='" + this.f24667b + "'}";
    }

    /* JADX INFO: renamed from: b */
    public void m23647b(String str) {
        this.f24667b = str;
    }

    public C5119a(RoutePlanNode routePlanNode) {
        super(routePlanNode);
    }

    public C5119a(GeoPoint geoPoint) {
        this.mGeoPoint = new GeoPoint(geoPoint);
    }

    public C5119a(GeoPoint geoPoint, String str) {
        this.mGeoPoint = new GeoPoint(geoPoint);
        this.mUID = str == null ? "" : str;
    }

    public C5119a(GeoPoint geoPoint, String str, int i10) {
        this.mGeoPoint = new GeoPoint(geoPoint);
        this.mUID = str == null ? "" : str;
        this.mId = i10;
    }

    public C5119a(String str, GeoPoint geoPoint) {
        this.mName = str == null ? "" : str;
        this.mGeoPoint = new GeoPoint(geoPoint);
    }

    public C5119a() {
    }

    /* JADX INFO: renamed from: a */
    public String m23644a() {
        return this.f24667b;
    }
}
