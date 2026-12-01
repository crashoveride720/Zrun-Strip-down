package com.baidu.nplatform.comapi.basestruct;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class GeoPoint implements Serializable {
    public static final int INVALID_VALUE = 0;
    public static final Double INVALID_VALUE_D = Double.valueOf(0.0d);
    private static final long serialVersionUID = 8310223307513791423L;
    private int mLatitudeE6;
    private int mLongitudeE6;

    public GeoPoint(GeoPoint geoPoint) {
        this.mLongitudeE6 = geoPoint.mLongitudeE6;
        this.mLatitudeE6 = geoPoint.mLatitudeE6;
    }

    public boolean approximate(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GeoPoint.class == obj.getClass()) {
            GeoPoint geoPoint = (GeoPoint) obj;
            if (Math.abs(this.mLatitudeE6 - geoPoint.mLatitudeE6) <= 3 && Math.abs(this.mLongitudeE6 - geoPoint.mLongitudeE6) <= 3) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GeoPoint.class == obj.getClass()) {
            GeoPoint geoPoint = (GeoPoint) obj;
            if (this.mLatitudeE6 == geoPoint.mLatitudeE6 && this.mLongitudeE6 == geoPoint.mLongitudeE6) {
                return true;
            }
        }
        return false;
    }

    public int getLatitudeE6() {
        return this.mLatitudeE6;
    }

    public int getLongitudeE6() {
        return this.mLongitudeE6;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public boolean isValid() {
        int i10;
        int i11 = this.mLongitudeE6;
        if (i11 == Integer.MIN_VALUE || (i10 = this.mLatitudeE6) == Integer.MIN_VALUE) {
            return false;
        }
        return (i11 == 0 && i10 == 0) ? false : true;
    }

    public void setLatitudeE6(int i10) {
        this.mLatitudeE6 = i10;
    }

    public void setLongitudeE6(int i10) {
        this.mLongitudeE6 = i10;
    }

    public String toString() {
        return "GeoPoint(" + this.mLongitudeE6 + SystemInfoUtil.COMMA + this.mLatitudeE6 + ") ";
    }

    public String toStringForAutoCheck() {
        return "{\"mLatitudeE6\":" + this.mLatitudeE6 + ", \"mLongitudeE6\":" + this.mLongitudeE6 + '}';
    }

    public GeoPoint() {
        this.mLongitudeE6 = 0;
        this.mLatitudeE6 = 0;
    }

    public GeoPoint(int i10, int i11) {
        this.mLongitudeE6 = i10;
        this.mLatitudeE6 = i11;
    }
}
