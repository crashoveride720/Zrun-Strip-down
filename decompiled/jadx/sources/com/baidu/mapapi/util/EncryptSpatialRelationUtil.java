package com.baidu.mapapi.util;

import android.text.TextUtils;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.util.C7694g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class EncryptSpatialRelationUtil {
    /* JADX INFO: renamed from: a */
    private static boolean m17129a(LatLng latLng, String str, EncodePointType encodePointType) {
        boolean z10;
        ArrayList<LatLng> arrayList;
        boolean z11 = false;
        if (encodePointType == null) {
            return false;
        }
        ArrayList<LatLng> arrayListM40989a = C7694g.m40986a().m40989a(str, encodePointType.ordinal());
        if (arrayListM40989a == null || arrayListM40989a.size() == 0 || latLng == null) {
            return false;
        }
        for (int i10 = 0; i10 < arrayListM40989a.size(); i10++) {
            if (latLng.longitude == arrayListM40989a.get(i10).longitude && latLng.latitude == arrayListM40989a.get(i10).latitude) {
                return true;
            }
        }
        int size = arrayListM40989a.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            LatLng latLng2 = arrayListM40989a.get(i11);
            i11++;
            LatLng latLng3 = arrayListM40989a.get(i11 % size);
            double d10 = latLng2.latitude;
            double d11 = latLng3.latitude;
            if (d10 != d11 && latLng.latitude >= Math.min(d10, d11) && latLng.latitude < Math.max(latLng2.latitude, latLng3.latitude)) {
                double d12 = latLng.latitude;
                double d13 = latLng2.latitude;
                double d14 = latLng3.longitude;
                z10 = z11;
                arrayList = arrayListM40989a;
                double d15 = latLng2.longitude;
                double d16 = (((d12 - d13) * (d14 - d15)) / (latLng3.latitude - d13)) + d15;
                double d17 = latLng.longitude;
                if (d16 == d17) {
                    return true;
                }
                if (d16 < d17) {
                    i12++;
                }
            } else {
                z10 = z11;
                arrayList = arrayListM40989a;
            }
            arrayListM40989a = arrayList;
            z11 = z10;
        }
        boolean z12 = z11;
        if (i12 % 2 == 1) {
            return true;
        }
        return z12;
    }

    public static boolean isEncodedGeoPointsContainsPoint(LatLng latLng, String str, EncodePointType encodePointType) {
        if (latLng == null || TextUtils.isEmpty(str) || encodePointType == null) {
            return false;
        }
        return m17129a(latLng, str, encodePointType);
    }
}
