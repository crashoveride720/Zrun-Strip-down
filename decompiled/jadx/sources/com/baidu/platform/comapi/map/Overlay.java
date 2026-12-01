package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Overlay {

    /* JADX INFO: renamed from: id */
    public String f36969id = System.currentTimeMillis() + JNISearchConst.LAYER_ID_DIVIDER + hashCode();
    public long mLayerID;
    public int mType;

    public static void putColorInfoIntoBundle(int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i10 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i10 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i10 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i10 >>> 24) / 255.0f);
        bundle.putBundle("color", bundle2);
    }

    public static void putPointsInfoIntoBundle(List<GeoPoint> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            GeoPoint geoPointM40910a = C7667l.m40910a(list.get(i10));
            dArr[i10] = geoPointM40910a.getLongitude();
            dArr2[i10] = geoPointM40910a.getLatitude();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }
}
