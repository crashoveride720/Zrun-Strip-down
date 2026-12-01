package com.baidu.mapapi.map;

import android.os.Bundle;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class HexagonMapData {

    /* JADX INFO: renamed from: a */
    private double[] f18508a;

    /* JADX INFO: renamed from: b */
    private double[] f18509b;

    /* JADX INFO: renamed from: c */
    private double[] f18510c;

    /* JADX INFO: renamed from: d */
    private float f18511d;

    public HexagonMapData(Collection<WeightedLatLng> collection, float f10) {
        int size = collection.size();
        this.f18508a = new double[size];
        this.f18509b = new double[size];
        this.f18510c = new double[size];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (WeightedLatLng weightedLatLng : collection) {
            this.f18508a[i10] = weightedLatLng.getPoint().x;
            this.f18509b[i11] = weightedLatLng.getPoint().y;
            this.f18510c[i12] = weightedLatLng.getIntensity();
            i12++;
            i11++;
            i10++;
        }
        this.f18511d = f10;
    }

    public void toBundle(Bundle bundle) {
        bundle.putDoubleArray("x_array", this.f18508a);
        bundle.putDoubleArray("y_array", this.f18509b);
        bundle.putDoubleArray("z_array", this.f18510c);
    }
}
