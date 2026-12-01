package com.baidu.p055ar.marker;

import com.baidu.p055ar.marker.model.TranslationPrior;

/* JADX INFO: loaded from: classes.dex */
public interface IMarkerTracker {
    void chooseMap(int i10);

    boolean getAlgoState();

    int init(TrackerType trackerType);

    void loadAlgoSo(MarkerARAlgoJniClient.InterfaceC3318a interfaceC3318a);

    void onTrack(byte[] bArr, int i10, int i11, float[] fArr, float[] fArr2);

    void onTrackPause();

    void onTrackRelease();

    void onTrackReset();

    void onTrackResume();

    void setCameraParams(float[] fArr, float[] fArr2, int i10, double[] dArr);

    void setDataProvider(IMarkerDataProvider iMarkerDataProvider);

    void transProtoDataJNIFromServer(byte[] bArr);

    void updateTranslationPrior(TranslationPrior translationPrior);
}
