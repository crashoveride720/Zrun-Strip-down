package com.baidu.p055ar.digital;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IDigital {
    void initDigital(HashMap<String, Object> map);

    void playAudio(byte[] bArr);

    void sendChatMessage(String str);

    void sendReadingMessage(String str);

    void setBlendShape(HashMap<String, Double> map);

    void setDigitalListener(IDigitalListener iDigitalListener);

    void setSkeletonData(HashMap<String, List<Double>> map);

    void startRecord();

    void stop();

    void stopRecord();
}
