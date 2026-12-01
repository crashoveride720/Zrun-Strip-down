package com.baidu.platform.comapi.wnplatform.walkmap;

import android.graphics.Point;
import android.os.Bundle;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.Overlay;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comjni.map.basemap.NABaseMap;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.CrashStatKey;

/* JADX INFO: loaded from: classes3.dex */
public class WNaviBaiduMap {

    /* JADX INFO: renamed from: a */
    private static long f38322a;

    /* JADX INFO: renamed from: b */
    private static WNaviBaiduMap f38323b;

    /* JADX INFO: renamed from: c */
    private NABaseMap f38324c = new NABaseMap();

    public static void clearOverlay(Overlay overlay) {
        if (overlay instanceof Marker) {
            overlay.remove();
        }
    }

    public static void clearOverlays() {
    }

    public static long getId() {
        return f38322a;
    }

    public static synchronized WNaviBaiduMap getInstance() {
        try {
            if (f38323b == null) {
                f38323b = new WNaviBaiduMap();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38323b;
    }

    public static int getScaleDis(int i10) {
        switch (i10) {
            case 1:
                return 10000000;
            case 2:
                return 5000000;
            case 3:
                return 2000000;
            case 4:
                return CrashStatKey.STATS_REPORT_FINISHED;
            case 5:
                return 500000;
            case 6:
                return 200000;
            case 7:
                return ComplexPt.TEN_THOUSAND;
            case 8:
                return 50000;
            case 9:
                return ErrorCode.ERROR_IVW_ENGINE_UNINI;
            case 10:
                return 20000;
            case 11:
                return 10000;
            case 12:
                return 5000;
            case 13:
                return 2000;
            case 14:
                return 1000;
            case 15:
                return 500;
            case 16:
                return 200;
            case 17:
                return 100;
            case 18:
                return 50;
            case 19:
                return 20;
            case 20:
                return 10;
            case 21:
                return 5;
            case 22:
                return 2;
            default:
                return 0;
        }
    }

    public static void setCompassPosition(Point point) {
    }

    public static void showMapPoi(boolean z10) {
    }

    public void SetStyleMode(int i10) {
    }

    public float getZoomLevel() {
        return 3.0f;
    }

    public float getZoomToBound(Bundle bundle, int i10, int i11) {
        bundle.putInt("hasHW", 1);
        bundle.putInt("width", i10);
        bundle.putInt("height", i11);
        return this.f38324c.getZoomToBound(f38322a, bundle, i10, i11);
    }

    public double getZoomUnitsInMeter() {
        return Math.pow(2.0d, 18.0f - getZoomLevel());
    }

    public void setId(long j10) {
        f38322a = j10;
    }

    public void setSatellite(boolean z10) {
    }
}
