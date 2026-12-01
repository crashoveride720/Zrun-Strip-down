package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ParticleOptions {

    /* JADX INFO: renamed from: a */
    private List<BitmapDescriptor> f18764a;

    /* JADX INFO: renamed from: b */
    private LatLng f18765b;

    public List<BitmapDescriptor> getParticleImgs() {
        return this.f18764a;
    }

    public LatLng getParticlePos() {
        return this.f18765b;
    }

    public void setParticleImgs(List<BitmapDescriptor> list) {
        this.f18764a = list;
    }

    public void setParticlePos(LatLng latLng) {
        this.f18765b = latLng;
    }
}
