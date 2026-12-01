package com.baidu.navisdk.adapter.struct;

import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: loaded from: classes2.dex */
public class BNSearchPoi {
    public String mAddress;
    public int mDistrictId;
    public GeoPoint mGuidePoint;
    public String mName;
    public String mPhone;
    public GeoPoint mViewPoint;
    public int unCurPosDistance;
    public String mUid = null;
    public String mPoiTag = null;
    public String mRouteCost = null;

    public BNSearchPoi(BNSearchPoi bNSearchPoi) {
        copy(bNSearchPoi);
    }

    public void copy(BNSearchPoi bNSearchPoi) {
        if (bNSearchPoi == null) {
            return;
        }
        String str = bNSearchPoi.mName;
        if (str != null) {
            this.mName = new String(str);
        } else {
            this.mName = "";
        }
        String str2 = bNSearchPoi.mAddress;
        if (str2 != null) {
            this.mAddress = new String(str2);
        } else {
            this.mAddress = "";
        }
        int i10 = bNSearchPoi.unCurPosDistance;
        if (i10 > 0) {
            this.unCurPosDistance = i10;
        } else {
            this.unCurPosDistance = 0;
        }
        String str3 = bNSearchPoi.mPhone;
        if (str3 != null) {
            this.mPhone = new String(str3);
        } else {
            this.mPhone = "";
        }
        if (bNSearchPoi.mGuidePoint != null) {
            this.mGuidePoint = new GeoPoint(bNSearchPoi.mGuidePoint.getLongitudeE6(), bNSearchPoi.mGuidePoint.getLatitudeE6());
        } else {
            this.mGuidePoint = new GeoPoint();
        }
        if (bNSearchPoi.mViewPoint != null) {
            this.mViewPoint = new GeoPoint(bNSearchPoi.mViewPoint.getLongitudeE6(), bNSearchPoi.mViewPoint.getLatitudeE6());
        } else {
            this.mViewPoint = new GeoPoint();
        }
        this.mDistrictId = bNSearchPoi.mDistrictId;
        String str4 = bNSearchPoi.mUid;
        if (str4 != null) {
            this.mUid = new String(str4);
        } else {
            this.mUid = null;
        }
        this.mPoiTag = bNSearchPoi.mPoiTag;
        this.mRouteCost = bNSearchPoi.mRouteCost;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("a: ");
        sb2.append(this.mAddress);
        sb2.append("n: ");
        sb2.append(this.mName);
        sb2.append("p: ");
        GeoPoint geoPoint = this.mViewPoint;
        sb2.append(geoPoint == null ? "null" : geoPoint.toString());
        return sb2.toString();
    }

    public BNSearchPoi() {
    }
}
