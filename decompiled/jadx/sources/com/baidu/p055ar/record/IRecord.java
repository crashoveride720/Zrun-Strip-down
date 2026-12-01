package com.baidu.p055ar.record;

import com.baidu.p055ar.bean.Watermark;

/* JADX INFO: loaded from: classes.dex */
public interface IRecord {
    void pauseRecord();

    void resumeRecord();

    void setRecordWatermark(Watermark watermark);

    void startRecord(String str, long j10, RecordCallback recordCallback);

    void stopRecord();
}
