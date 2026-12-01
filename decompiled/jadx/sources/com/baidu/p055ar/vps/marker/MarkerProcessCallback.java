package com.baidu.p055ar.vps.marker;

import com.baidu.p055ar.marker.model.LocationMarkerData;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface MarkerProcessCallback {
    void onAlgoEnd(boolean z10);

    void onAlgoStartUp();

    void onCoordinateResult(int i10, double[] dArr);

    void onCreateSessionEnd(boolean z10, String str);

    void onCreateSessionStart();

    void onDownloadAlgoStart();

    void onDownloadSoResult(boolean z10);

    void onFrameQueryResult(int i10, String str);

    void onLocationResult(boolean z10, List<LocationMarkerData> list);
}
