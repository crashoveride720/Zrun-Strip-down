package com.baidu.navisdk.comapi.trajectory;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4599c {

    /* JADX INFO: renamed from: a */
    private NaviTrajectory f21982a = new NaviTrajectory();

    /* JADX INFO: renamed from: b */
    private ArrayList<NaviTrajectoryGPSData> f21983b = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m20638a(NaviTrajectory naviTrajectory) {
        this.f21982a = naviTrajectory;
    }

    /* JADX INFO: renamed from: b */
    public final NaviTrajectory m20640b() {
        return this.f21982a;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<NaviTrajectoryGPSData> m20637a() {
        return this.f21983b;
    }

    /* JADX INFO: renamed from: a */
    public final void m20639a(ArrayList<NaviTrajectoryGPSData> arrayList) {
        this.f21983b = arrayList;
    }
}
