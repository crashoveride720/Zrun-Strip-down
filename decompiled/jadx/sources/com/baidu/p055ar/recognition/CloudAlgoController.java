package com.baidu.p055ar.recognition;

/* JADX INFO: loaded from: classes.dex */
public class CloudAlgoController {
    public void setRecognitionAssembleCallback(RecognitionAssembleCallback recognitionAssembleCallback) {
        RecognitionCall.setCallback(recognitionAssembleCallback);
    }
}
