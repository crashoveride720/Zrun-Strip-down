package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmArc;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import java.util.ArrayList;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class Arc extends Overlay {

    /* JADX INFO: renamed from: g */
    int f18070g;

    /* JADX INFO: renamed from: h */
    int f18071h;

    /* JADX INFO: renamed from: i */
    LatLng f18072i;

    /* JADX INFO: renamed from: j */
    LatLng f18073j;

    /* JADX INFO: renamed from: k */
    LatLng f18074k;

    /* JADX INFO: renamed from: l */
    boolean f18075l = true;

    /* JADX INFO: renamed from: m */
    double f18076m;

    /* JADX INFO: renamed from: n */
    double f18077n;

    /* JADX INFO: renamed from: o */
    double f18078o;

    /* JADX INFO: renamed from: p */
    boolean f18079p;

    /* JADX INFO: renamed from: q */
    C7591b f18080q;

    /* JADX INFO: renamed from: r */
    LatLng f18081r;

    /* JADX INFO: renamed from: s */
    private BmArc f18082s;

    /* JADX INFO: renamed from: t */
    BmLineStyle f18083t;

    public Arc() {
        this.type = EnumC4085d.arc;
    }

    /* JADX INFO: renamed from: a */
    private void m16598a(double d10, double d11, double d12) {
        if (d10 < d11) {
            if (d10 >= d12) {
                if (d10 <= d12 || d11 < d12 || d11 <= d12) {
                    return;
                }
                this.f18077n = d10;
                this.f18078o = d12 + 6.283185307179586d;
                this.f18079p = false;
                return;
            }
            if (d11 < d12) {
                this.f18077n = d10;
                this.f18078o = d12;
                this.f18079p = false;
                return;
            } else {
                if (d11 > d12) {
                    this.f18077n = d12;
                    this.f18078o = d10 + 6.283185307179586d;
                    this.f18079p = false;
                    return;
                }
                return;
            }
        }
        if (d10 > d11) {
            if (d10 < d12) {
                if (d11 < d12) {
                    this.f18077n = d12;
                    this.f18078o = d10 + 6.283185307179586d;
                    this.f18079p = false;
                    return;
                }
                return;
            }
            if (d10 > d12) {
                if (d11 < d12) {
                    this.f18077n = d10;
                    this.f18078o = d12 + 6.283185307179586d;
                    this.f18079p = false;
                } else if (d11 > d12) {
                    this.f18077n = d12;
                    this.f18078o = d10;
                    this.f18079p = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private double m16599b(GeoPoint geoPoint, GeoPoint geoPoint2) {
        double longitudeE6 = geoPoint.getLongitudeE6();
        double latitudeE6 = geoPoint.getLatitudeE6();
        double longitudeE7 = longitudeE6 - geoPoint2.getLongitudeE6();
        double latitudeE7 = latitudeE6 - geoPoint2.getLatitudeE6();
        return Math.sqrt((longitudeE7 * longitudeE7) + (latitudeE7 * latitudeE7));
    }

    /* JADX INFO: renamed from: c */
    private void m16600c() {
        LatLng latLng = this.f18072i;
        if (latLng == null && this.f18073j == null && this.f18074k == null) {
            return;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f18073j);
        GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(this.f18074k);
        GeoPoint geoPointM16597a = m16597a(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6(), geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6(), geoPointLl2mc3.getLongitudeE6(), geoPointLl2mc3.getLatitudeE6());
        this.f18080q = new C7591b(geoPointM16597a.getLongitudeE6(), geoPointM16597a.getLatitudeE6());
        this.f18076m = m16599b(geoPointLl2mc, geoPointM16597a);
        m16598a(m16596a(geoPointLl2mc, geoPointM16597a), m16596a(geoPointLl2mc2, geoPointM16597a), m16596a(geoPointLl2mc3, geoPointM16597a));
    }

    public BmArc getBmArc() {
        return this.f18082s;
    }

    public int getColor() {
        return this.f18070g;
    }

    public LatLng getEndPoint() {
        return this.f18074k;
    }

    public LatLng getMiddlePoint() {
        return this.f18073j;
    }

    public LatLng getStartPoint() {
        return this.f18072i;
    }

    public int getWidth() {
        return this.f18071h;
    }

    public boolean isClickable() {
        return this.f18075l;
    }

    public void setClickable(boolean z10) {
        this.f18075l = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmArc bmArc = this.f18082s;
        if (bmArc == null || this.f18760f == null || this.f18083t == null) {
            return;
        }
        bmArc.m40447a(z10);
        this.f18760f.m40484b();
    }

    public void setColor(int i10) {
        BmLineStyle bmLineStyle;
        this.f18070g = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18082s == null || this.f18760f == null || (bmLineStyle = this.f18083t) == null) {
            return;
        }
        bmLineStyle.m40551a(this.f18070g);
        this.f18082s.m40373a(this.f18083t);
        this.f18760f.m40484b();
    }

    public void setPoints(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        BmLineStyle bmLineStyle;
        if (latLng == null || latLng2 == null || latLng3 == null) {
            C16412h0.m82600a("BDMapSDKException:start and middle and end points can not be null");
            return;
        }
        if (latLng == latLng2 || latLng == latLng3 || latLng2 == latLng3) {
            C16412h0.m82600a("BDMapSDKException: start and middle and end points can not be same");
            return;
        }
        this.f18072i = latLng;
        this.f18073j = latLng2;
        this.f18074k = latLng3;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18082s == null || this.f18760f == null || (bmLineStyle = this.f18083t) == null) {
            return;
        }
        bmLineStyle.m40551a(this.f18070g);
        m16600c();
        this.f18082s.m40375a(this.f18080q);
        this.f18082s.m40379c(this.f18079p);
        this.f18082s.m40374a(this.f18078o);
        this.f18082s.m40378c(this.f18077n);
        this.f18082s.m40376b(this.f18076m);
        this.f18760f.m40484b();
    }

    public void setWidth(int i10) {
        BmLineStyle bmLineStyle;
        if (i10 > 0) {
            this.f18071h = i10;
            if (!OverlayUtil.isOverlayUpgrade()) {
                this.listener.mo16699c(this);
                return;
            }
            if (this.f18082s == null || this.f18760f == null || (bmLineStyle = this.f18083t) == null) {
                return;
            }
            bmLineStyle.m40555d(i10);
            this.f18082s.m40373a(this.f18083t);
            this.f18760f.m40484b();
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmArc bmArc = new BmArc();
        this.f18082s = bmArc;
        bmArc.m40372a(this);
        setDrawItem(this.f18082s);
        super.toDrawItem();
        BmLineStyle bmLineStyle = new BmLineStyle();
        this.f18083t = bmLineStyle;
        bmLineStyle.m40555d(this.f18071h);
        this.f18083t.m40551a(this.f18070g);
        this.f18082s.m40373a(this.f18083t);
        if (this.f18072i == null || this.f18073j == null || this.f18074k == null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18081r);
            if (geoPointLl2mc != null) {
                this.f18080q = new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6());
            }
        } else {
            m16600c();
        }
        this.f18082s.m40375a(this.f18080q);
        this.f18082s.m40379c(this.f18079p);
        this.f18082s.m40374a(this.f18078o);
        this.f18082s.m40378c(this.f18077n);
        this.f18082s.m40376b(this.f18076m);
        this.f18082s.m40447a(this.f18075l);
        return this.f18082s;
    }

    /* JADX INFO: renamed from: a */
    private double m16596a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        double latitudeE6 = geoPoint.getLatitudeE6() - geoPoint2.getLatitudeE6();
        double longitudeE6 = geoPoint.getLongitudeE6() - geoPoint2.getLongitudeE6();
        if (longitudeE6 == 0.0d) {
            longitudeE6 = 1.0E-5d;
        }
        if (latitudeE6 == 0.0d) {
            latitudeE6 = 1.0E-5d;
        }
        double dAtan = Math.atan(latitudeE6 / longitudeE6);
        if (longitudeE6 <= 0.0d || latitudeE6 <= 0.0d) {
            return ((longitudeE6 >= 0.0d || latitudeE6 <= 0.0d) && (longitudeE6 >= 0.0d || latitudeE6 >= 0.0d)) ? dAtan + 6.283185307179586d : dAtan + 3.141592653589793d;
        }
        return dAtan * 1.0d;
    }

    /* JADX INFO: renamed from: a */
    private GeoPoint m16597a(double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16;
        double d17 = (d10 + d12) / 2.0d;
        double d18 = (d11 + d13) / 2.0d;
        double d19 = (d12 + d14) / 2.0d;
        double d20 = (d13 + d15) / 2.0d;
        double d21 = d13 - d11;
        if (d21 == 0.0d) {
            double d22 = d15 - d13;
            if (d22 == 0.0d) {
                return null;
            }
            d16 = ((((d14 - d12) * (-1.0d)) / d22) * (d17 - d19)) + d20;
        } else {
            double d23 = ((d12 - d10) * (-1.0d)) / d21;
            double d24 = d15 - d13;
            if (d24 == 0.0d) {
                d16 = d18 + (d23 * (d19 - d17));
                d17 = d19;
            } else {
                double d25 = ((d14 - d12) * (-1.0d)) / d24;
                if (d23 == d25) {
                    return null;
                }
                double d26 = (((d20 - d18) + (d23 * d17)) - (d19 * d25)) / (d23 - d25);
                d16 = d18 + (d23 * (d26 - d17));
                d17 = d26;
            }
        }
        return new GeoPoint(d16, d17);
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.add(this.f18072i);
        arrayList.add(this.f18073j);
        arrayList.add(this.f18074k);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc((LatLng) arrayList.get(0));
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("width", this.f18071h);
        Overlay.m16853c(arrayList, bundle);
        Overlay.m16854d(this.f18070g, bundle);
        bundle.putInt("isClickable", this.f18075l ? 1 : 0);
        return bundle;
    }
}
