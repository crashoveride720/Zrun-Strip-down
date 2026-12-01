package com.baidu.p055ar;

import com.baidu.p055ar.track2d.ITrack2DState;

/* JADX INFO: renamed from: com.baidu.ar.jl */
/* JADX INFO: loaded from: classes.dex */
class C3243jl implements ITrack2DState {

    /* JADX INFO: renamed from: AA */
    boolean f15375AA;

    /* JADX INFO: renamed from: AE */
    boolean f15376AE;

    /* JADX INFO: renamed from: AF */
    boolean f15377AF;

    /* JADX INFO: renamed from: AG */
    ITrack2DState.DistanceState f15378AG;

    @Override // com.baidu.p055ar.track2d.ITrack2DState
    public ITrack2DState.DistanceState distanceState() {
        return this.f15378AG;
    }

    @Override // com.baidu.p055ar.track2d.ITrack2DState
    public boolean isModelAppear() {
        return this.f15376AE;
    }

    @Override // com.baidu.p055ar.track2d.ITrack2DState
    public boolean isShowImmediately() {
        return this.f15375AA;
    }

    @Override // com.baidu.p055ar.track2d.ITrack2DState
    public boolean isTrackFound() {
        return this.f15377AF;
    }
}
