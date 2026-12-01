package com.baidu.platform.comapi.basestruct;

/* JADX INFO: loaded from: classes3.dex */
public class GeoPoint {

    /* JADX INFO: renamed from: a */
    private double f36415a;

    /* JADX INFO: renamed from: b */
    private double f36416b;

    public GeoPoint(int i10, int i11) {
        this.f36415a = i10;
        this.f36416b = i11;
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            GeoPoint geoPoint = (GeoPoint) obj;
            if (Math.abs(this.f36415a - geoPoint.f36415a) <= 1.0E-6d && Math.abs(this.f36416b - geoPoint.f36416b) <= 1.0E-6d) {
                return true;
            }
        }
        return false;
    }

    public double getLatitude() {
        return this.f36415a;
    }

    public double getLatitudeE6() {
        return this.f36415a;
    }

    public double getLongitude() {
        return this.f36416b;
    }

    public double getLongitudeE6() {
        return this.f36416b;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public void setLatitude(int i10) {
        this.f36415a = i10;
    }

    public void setLatitudeE6(double d10) {
        this.f36415a = d10;
    }

    public void setLongitude(int i10) {
        this.f36416b = i10;
    }

    public void setLongitudeE6(double d10) {
        this.f36416b = d10;
    }

    public String toString() {
        return "GeoPoint: Latitude: " + this.f36415a + ", Longitude: " + this.f36416b;
    }

    public void setLatitude(double d10) {
        this.f36415a = d10;
    }

    public void setLongitude(double d10) {
        this.f36416b = d10;
    }

    public GeoPoint(double d10, double d11) {
        this.f36415a = d10;
        this.f36416b = d11;
    }
}
