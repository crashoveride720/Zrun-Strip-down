package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class CircleHoleOptions extends HoleOptions {

    /* JADX INFO: renamed from: a */
    private LatLng f18349a;

    /* JADX INFO: renamed from: b */
    private int f18350b;

    public CircleHoleOptions() {
        this.mHoleType = "circle";
    }

    public CircleHoleOptions center(LatLng latLng) {
        if (latLng == null) {
            Log.e("baidumapsdk", "CircleHole center can not be null");
            return this;
        }
        this.f18349a = latLng;
        return this;
    }

    public LatLng getHoleCenter() {
        return this.f18349a;
    }

    public int getHoleRadius() {
        return this.f18350b;
    }

    public CircleHoleOptions radius(int i10) {
        if (i10 <= 0) {
            Log.e("baidumapsdk", "CircleHole's radius can not be less than zero");
            return this;
        }
        this.f18350b = i10;
        return this;
    }
}
