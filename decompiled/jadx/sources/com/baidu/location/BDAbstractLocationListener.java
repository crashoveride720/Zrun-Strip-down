package com.baidu.location;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BDAbstractLocationListener {
    public void onConnectHotSpotMessage(String str, int i10) {
    }

    public void onLocDiagnosticMessage(int i10, int i11, String str) {
    }

    public void onReceiveLocString(String str) {
    }

    public abstract void onReceiveLocation(BDLocation bDLocation);

    public void onReceiveVdrLocation(BDLocation bDLocation) {
    }
}
