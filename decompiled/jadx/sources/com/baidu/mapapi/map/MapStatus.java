package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* JADX INFO: loaded from: classes2.dex */
public final class MapStatus implements Parcelable {
    public static final Parcelable.Creator<MapStatus> CREATOR = new C3805a();

    /* JADX INFO: renamed from: a */
    private double f18551a;

    /* JADX INFO: renamed from: b */
    private double f18552b;
    public final LatLngBounds bound;

    /* JADX INFO: renamed from: c */
    C4100s f18553c;
    public final float overlook;
    public final float rotate;
    public final LatLng target;
    public final Point targetScreen;
    public WinRound winRound;
    public final float zoom;

    public MapStatus(Parcel parcel) {
        this.rotate = parcel.readFloat();
        this.target = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.overlook = parcel.readFloat();
        this.zoom = parcel.readFloat();
        this.targetScreen = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.bound = (LatLngBounds) parcel.readParcelable(LatLngBounds.class.getClassLoader());
        this.f18551a = parcel.readDouble();
        this.f18552b = parcel.readDouble();
    }

    /* JADX INFO: renamed from: a */
    public static MapStatus m16800a(C4100s c4100s) {
        if (c4100s == null) {
            return null;
        }
        float f10 = c4100s.f20497b;
        double d10 = c4100s.f20500e;
        double d11 = c4100s.f20499d;
        LatLng latLngMc2ll = CoordUtil.mc2ll(new GeoPoint(d10, d11));
        float f11 = c4100s.f20498c;
        float f12 = c4100s.f20496a;
        Point point = new Point(c4100s.f20501f, c4100s.f20502g);
        LatLng latLngMc2ll2 = CoordUtil.mc2ll(new GeoPoint(c4100s.f20506k.f20519e.getDoubleY(), c4100s.f20506k.f20519e.getDoubleX()));
        LatLng latLngMc2ll3 = CoordUtil.mc2ll(new GeoPoint(c4100s.f20506k.f20520f.getDoubleY(), c4100s.f20506k.f20520f.getDoubleX()));
        LatLng latLngMc2ll4 = CoordUtil.mc2ll(new GeoPoint(c4100s.f20506k.f20522h.getDoubleY(), c4100s.f20506k.f20522h.getDoubleX()));
        LatLng latLngMc2ll5 = CoordUtil.mc2ll(new GeoPoint(c4100s.f20506k.f20521g.getDoubleY(), c4100s.f20506k.f20521g.getDoubleX()));
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLngMc2ll2);
        builder.include(latLngMc2ll3);
        builder.include(latLngMc2ll4);
        builder.include(latLngMc2ll5);
        WinRound winRound = c4100s.f20505j;
        LatLngBounds latLngBoundsBuild = builder.build();
        latLngBoundsBuild.setCenter(CoordUtil.mc2ll(new GeoPoint(((c4100s.f20506k.f20521g.getDoubleY() - c4100s.f20506k.f20519e.getDoubleY()) / 2.0d) + c4100s.f20506k.f20519e.getDoubleY(), ((c4100s.f20506k.f20521g.getDoubleX() - c4100s.f20506k.f20519e.getDoubleX()) / 2.0d) + c4100s.f20506k.f20519e.getDoubleX())));
        return new MapStatus(f10, latLngMc2ll, f11, f12, point, c4100s, d11, d10, latLngBoundsBuild, winRound);
    }

    /* JADX INFO: renamed from: b */
    public C4100s m16803b(C4100s c4100s) {
        if (c4100s == null) {
            return null;
        }
        float f10 = this.rotate;
        if (f10 != -2.14748365E9f) {
            c4100s.f20497b = (int) f10;
        }
        float f11 = this.zoom;
        if (f11 != -2.14748365E9f) {
            c4100s.f20496a = f11;
        }
        float f12 = this.overlook;
        if (f12 != -2.14748365E9f) {
            c4100s.f20498c = (int) f12;
        }
        if (this.target != null) {
            c4100s.f20499d = this.f18551a;
            c4100s.f20500e = this.f18552b;
        }
        Point point = this.targetScreen;
        if (point != null) {
            c4100s.f20501f = point.x;
            c4100s.f20502g = point.y;
        }
        return c4100s;
    }

    /* JADX INFO: renamed from: c */
    public double m16804c() {
        return this.f18552b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.target != null) {
            sb2.append("target lat: " + this.target.latitude + "\n");
            sb2.append("target lng: " + this.target.longitude + "\n");
        }
        if (this.targetScreen != null) {
            sb2.append("target screen x: " + this.targetScreen.x + "\n");
            sb2.append("target screen y: " + this.targetScreen.y + "\n");
        }
        sb2.append("zoom: " + this.zoom + "\n");
        sb2.append("rotate: " + this.rotate + "\n");
        sb2.append("overlook: " + this.overlook + "\n");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.rotate);
        parcel.writeParcelable(this.target, i10);
        parcel.writeFloat(this.overlook);
        parcel.writeFloat(this.zoom);
        parcel.writeParcelable(this.targetScreen, i10);
        parcel.writeParcelable(this.bound, i10);
        parcel.writeDouble(this.f18551a);
        parcel.writeDouble(this.f18552b);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.MapStatus$a */
    public static class C3805a implements Parcelable.Creator<MapStatus> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MapStatus createFromParcel(Parcel parcel) {
            return new MapStatus(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MapStatus[] newArray(int i10) {
            return new MapStatus[i10];
        }
    }

    /* JADX INFO: renamed from: b */
    public double m16802b() {
        return this.f18551a;
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private float f18554a;

        /* JADX INFO: renamed from: b */
        private LatLng f18555b;

        /* JADX INFO: renamed from: c */
        private float f18556c;

        /* JADX INFO: renamed from: d */
        private float f18557d;

        /* JADX INFO: renamed from: e */
        private Point f18558e;

        /* JADX INFO: renamed from: f */
        private LatLngBounds f18559f;

        /* JADX INFO: renamed from: g */
        private double f18560g;

        /* JADX INFO: renamed from: h */
        private double f18561h;

        /* JADX INFO: renamed from: i */
        private final float f18562i;

        public Builder(MapStatus mapStatus) {
            this.f18554a = -2.14748365E9f;
            this.f18555b = null;
            this.f18556c = -2.14748365E9f;
            this.f18557d = -2.14748365E9f;
            this.f18558e = null;
            this.f18559f = null;
            this.f18560g = 0.0d;
            this.f18561h = 0.0d;
            this.f18562i = 15.0f;
            this.f18554a = mapStatus.rotate;
            this.f18555b = mapStatus.target;
            this.f18556c = mapStatus.overlook;
            this.f18557d = mapStatus.zoom;
            this.f18558e = mapStatus.targetScreen;
            this.f18560g = mapStatus.m16802b();
            this.f18561h = mapStatus.m16804c();
        }

        /* JADX INFO: renamed from: a */
        private float m16805a(float f10) {
            if (15.0f == f10) {
                return 15.5f;
            }
            return f10;
        }

        public MapStatus build() {
            return new MapStatus(this.f18554a, this.f18555b, this.f18556c, this.f18557d, this.f18558e, this.f18559f);
        }

        public Builder overlook(float f10) {
            this.f18556c = f10;
            return this;
        }

        public Builder rotate(float f10) {
            this.f18554a = f10;
            return this;
        }

        public Builder target(LatLng latLng) {
            this.f18555b = latLng;
            return this;
        }

        public Builder targetScreen(Point point) {
            this.f18558e = point;
            return this;
        }

        public Builder zoom(float f10) {
            this.f18557d = m16805a(f10);
            return this;
        }

        public Builder() {
            this.f18554a = -2.14748365E9f;
            this.f18555b = null;
            this.f18556c = -2.14748365E9f;
            this.f18557d = -2.14748365E9f;
            this.f18558e = null;
            this.f18559f = null;
            this.f18560g = 0.0d;
            this.f18561h = 0.0d;
            this.f18562i = 15.0f;
        }
    }

    public MapStatus(float f10, LatLng latLng, float f11, float f12, Point point, double d10, double d11, LatLngBounds latLngBounds) {
        this.rotate = f10;
        this.target = latLng;
        this.overlook = f11;
        this.zoom = f12;
        this.targetScreen = point;
        this.f18551a = d10;
        this.f18552b = d11;
        this.bound = latLngBounds;
    }

    public MapStatus(float f10, LatLng latLng, float f11, float f12, Point point, C4100s c4100s, double d10, double d11, LatLngBounds latLngBounds, WinRound winRound) {
        this.rotate = f10;
        this.target = latLng;
        this.overlook = f11;
        this.zoom = f12;
        this.targetScreen = point;
        this.f18553c = c4100s;
        this.f18551a = d10;
        this.f18552b = d11;
        this.bound = latLngBounds;
        this.winRound = winRound;
    }

    public MapStatus(float f10, LatLng latLng, float f11, float f12, Point point, LatLngBounds latLngBounds) {
        this.rotate = f10;
        this.target = latLng;
        this.overlook = f11;
        this.zoom = f12;
        this.targetScreen = point;
        if (latLng != null) {
            this.f18551a = CoordUtil.ll2mc(latLng).getLongitudeE6();
            this.f18552b = CoordUtil.ll2mc(latLng).getLatitudeE6();
        }
        this.bound = latLngBounds;
    }

    /* JADX INFO: renamed from: a */
    public C4100s m16801a() {
        return m16803b(new C4100s());
    }
}
