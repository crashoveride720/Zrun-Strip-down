package com.baidu.datahub.protocol;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShareLocationInfoProtocol {
    public List<? extends OrderInfoProtocol> orderInfos = null;
    public String cuid = null;
    public double gpsLongitude = 0.0d;
    public double gpsLatitude = 0.0d;
    public long gpsTime = 0;
    public float gpsSpeed = LlmConfig.TEMPERATURE_MIN;
    public float gpsDirection = LlmConfig.TEMPERATURE_MIN;
    public double postLongitude = 0.0d;
    public double postLatitude = 0.0d;
    public float postDirection = LlmConfig.TEMPERATURE_MIN;

    public String toString() {
        return "ShareLocationInfoProtocol{, cuid='" + this.cuid + "', gpsLongitude=" + this.gpsLongitude + ", gpsLatitude=" + this.gpsLatitude + ", gpsTime=" + this.gpsTime + ", gpsSpeed=" + this.gpsSpeed + ", gpsDirection=" + this.gpsDirection + ", postLongitude=" + this.postLongitude + ", postLatitude=" + this.postLatitude + ", postDirection=" + this.postDirection + '}';
    }
}
