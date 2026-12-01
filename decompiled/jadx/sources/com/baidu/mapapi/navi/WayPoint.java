package com.baidu.mapapi.navi;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WayPoint {

    /* JADX INFO: renamed from: a */
    private List<WayPointInfo> f19300a;

    public WayPoint(List<WayPointInfo> list) {
        if (list == null) {
            return;
        }
        this.f19300a = list;
    }

    public List<WayPointInfo> getViaPoints() {
        return this.f19300a;
    }
}
