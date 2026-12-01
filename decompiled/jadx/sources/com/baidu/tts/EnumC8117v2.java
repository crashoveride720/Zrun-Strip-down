package com.baidu.tts;

import com.baidu.navisdk.jni.nativeif.JNICloudDataInterface;

/* JADX INFO: renamed from: com.baidu.tts.v2 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8117v2 {
    DEFAULT(6, 6000),
    TWO_SECOND(2, 2000),
    THREE_SECOND(3, 3000),
    FOUR_SECOND(4, 4000),
    ONE_SECOND(1, JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI);


    /* JADX INFO: renamed from: a */
    public final long f39300a;

    EnumC8117v2(long j10, long j11) {
        this.f39300a = j11;
    }

    /* JADX INFO: renamed from: a */
    public int m43046a() {
        return (int) this.f39300a;
    }
}
