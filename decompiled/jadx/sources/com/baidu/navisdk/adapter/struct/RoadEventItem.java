package com.baidu.navisdk.adapter.struct;

/* JADX INFO: loaded from: classes2.dex */
public class RoadEventItem {
    public double latitude;
    public double longitude;
    public int roadEventType;
    public String roadEventTypeStr;

    public RoadEventItem(int i10, String str, double d10, double d11) {
        this.roadEventType = i10;
        this.roadEventTypeStr = str;
        this.longitude = d10;
        this.latitude = d11;
    }

    public RoadEventItem() {
    }
}
