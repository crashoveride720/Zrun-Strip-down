package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.List;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class GradientLine extends Overlay {

    /* JADX INFO: renamed from: g */
    List<LatLng> f18394g;

    /* JADX INFO: renamed from: h */
    int[] f18395h;

    /* JADX INFO: renamed from: i */
    int[] f18396i;

    /* JADX INFO: renamed from: j */
    int f18397j = 5;

    /* JADX INFO: renamed from: k */
    GradientLineOptions.LineDirectionCross180 f18398k = GradientLineOptions.LineDirectionCross180.NONE;

    public GradientLine() {
        this.type = EnumC4085d.gradientLine;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    /* JADX INFO: renamed from: a */
    private static void m16753a(List<LatLng> list, GradientLineOptions.LineDirectionCross180 lineDirectionCross180, Bundle bundle) {
        GradientLineOptions.LineDirectionCross180 lineDirectionCross181;
        double d10;
        LatLng latLng;
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            LatLng latLng2 = list.get(i10);
            GradientLineOptions.LineDirectionCross180 lineDirectionCross182 = GradientLineOptions.LineDirectionCross180.FROM_EAST_TO_WEST;
            if (lineDirectionCross180 == lineDirectionCross182) {
                double d11 = latLng2.longitude;
                if (d11 < 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d11 + 360.0d);
                    bundle.putInt("lineDirectionCross180", lineDirectionCross182.ordinal());
                } else {
                    lineDirectionCross181 = GradientLineOptions.LineDirectionCross180.FROM_WEST_TO_EAST;
                    if (lineDirectionCross180 == lineDirectionCross181) {
                        d10 = latLng2.longitude;
                        if (d10 > 0.0d) {
                            latLng = new LatLng(latLng2.latitude, d10 - 360.0d);
                            bundle.putInt("lineDirectionCross180", lineDirectionCross181.ordinal());
                        }
                    }
                    bundle.putInt("lineDirectionCross180", GradientLineOptions.LineDirectionCross180.NONE.ordinal());
                }
                latLng2 = latLng;
            } else {
                lineDirectionCross181 = GradientLineOptions.LineDirectionCross180.FROM_WEST_TO_EAST;
                if (lineDirectionCross180 == lineDirectionCross181) {
                    d10 = latLng2.longitude;
                    if (d10 > 0.0d) {
                        latLng = new LatLng(latLng2.latitude, d10 - 360.0d);
                        bundle.putInt("lineDirectionCross180", lineDirectionCross181.ordinal());
                        latLng2 = latLng;
                    }
                }
                bundle.putInt("lineDirectionCross180", GradientLineOptions.LineDirectionCross180.NONE.ordinal());
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng2);
            dArr[i10] = geoPointLl2mc.getLongitudeE6();
            dArr2[i10] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }

    /* JADX INFO: renamed from: b */
    private static void m16755b(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
    }

    public int[] getColors() {
        return this.f18396i;
    }

    public int[] getIndexs() {
        return this.f18395h;
    }

    public GradientLineOptions.LineDirectionCross180 getLineDirectionCross180() {
        return this.f18398k;
    }

    public List<LatLng> getPoints() {
        return this.f18394g;
    }

    public float getWidth() {
        return this.f18397j;
    }

    public void lineDirectionCross180(GradientLineOptions.LineDirectionCross180 lineDirectionCross180) {
        this.f18398k = lineDirectionCross180;
    }

    public void setColorIndex(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            C16412h0.m82600a("BDMapSDKException: indexList can not empty");
        } else {
            this.f18395h = iArr;
            this.listener.mo16699c(this);
        }
    }

    public void setColorList(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            C16412h0.m82600a("BDMapSDKException: colorList can not empty");
        } else {
            this.f18396i = iArr;
            this.listener.mo16699c(this);
        }
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: points list can not be null");
            return;
        }
        if (list.size() < 2) {
            C16412h0.m82600a("BDMapSDKException: points count can not less than 2");
        } else if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: points list can not contains null");
        } else {
            this.f18394g = list;
            this.listener.mo16699c(this);
        }
    }

    public void setWidth(int i10) {
        if (i10 > 0) {
            this.f18397j = i10;
            this.listener.mo16699c(this);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        List<LatLng> list = this.f18394g;
        if (list != null && list.size() >= 2) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18394g.get(0));
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            bundle.putInt("width", this.f18397j);
            int[] iArr = this.f18395h;
            if (iArr != null) {
                if (iArr.length != 0) {
                    m16753a(this.f18394g, this.f18398k, bundle);
                    m16754a(this.f18395h, bundle);
                    int[] iArr2 = this.f18396i;
                    if (iArr2 != null) {
                        if (iArr2.length != 0) {
                            m16755b(iArr2, bundle);
                            return bundle;
                        }
                        C18248r0.m88772a("BDMapSDKException: colors array size can not be Equal to zero");
                        return null;
                    }
                    C18248r0.m88772a("BDMapSDKException: colors array can not be null");
                    return null;
                }
                C18248r0.m88772a("BDMapSDKException: Indexs array size can not be Equal to zero");
                return null;
            }
            C18248r0.m88772a("BDMapSDKException: Indexs array can not be null");
            return null;
        }
        C18248r0.m88772a("BDMapSDKException: when you add GradientLine, you must at least supply 2 points");
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static void m16754a(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_indexs", iArr);
    }
}
