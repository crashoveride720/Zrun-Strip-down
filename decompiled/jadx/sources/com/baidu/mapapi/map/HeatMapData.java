package com.baidu.mapapi.map;

import android.os.Bundle;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class HeatMapData {

    /* JADX INFO: renamed from: a */
    private double[] f18478a;

    /* JADX INFO: renamed from: b */
    private double[] f18479b;

    /* JADX INFO: renamed from: c */
    private double[] f18480c;

    /* JADX INFO: renamed from: d */
    private float f18481d;

    public HeatMapData(Collection<WeightedLatLng> collection, float f10) {
        int size = collection.size();
        this.f18478a = new double[size];
        this.f18479b = new double[size];
        this.f18480c = new double[size];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (WeightedLatLng weightedLatLng : collection) {
            this.f18478a[i10] = weightedLatLng.getPoint().x;
            this.f18479b[i11] = weightedLatLng.getPoint().y;
            this.f18480c[i12] = weightedLatLng.getIntensity();
            i12++;
            i11++;
            i10++;
        }
        this.f18481d = f10;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putDoubleArray("x_array", this.f18478a);
        bundle.putDoubleArray("y_array", this.f18479b);
        bundle.putDoubleArray("z_array", this.f18480c);
        bundle.putFloat("max_intentity", this.f18481d);
        return bundle;
    }
}
