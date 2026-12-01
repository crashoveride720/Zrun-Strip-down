package com.jieli.jl_rcsp.model.device.configuration;

import com.jieli.jl_rcsp.model.device.DeviceConfiguration;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class TwsHeadsetConfiguration extends DeviceConfiguration {
    private boolean isSupportAuracast;
    private boolean isSupportAuracastReceiver;
    private boolean isSupportAuracastTransmitter;
    private boolean isSupportHealthData;
    private boolean isSupportReplaceTone;
    private boolean isSupportTranslation;
    private boolean isUseA2dpPlay;

    public TwsHeadsetConfiguration(int i10, byte[] bArr) {
        super(1, i10, bArr);
        parsePayload(bArr);
    }

    public boolean isSupportAuracast() {
        return this.isSupportAuracast;
    }

    public boolean isSupportAuracastReceiver() {
        return this.isSupportAuracastReceiver;
    }

    public boolean isSupportAuracastTransmitter() {
        return this.isSupportAuracastTransmitter;
    }

    public boolean isSupportHealthData() {
        return this.isSupportHealthData;
    }

    public boolean isSupportReplaceTone() {
        return this.isSupportReplaceTone;
    }

    public boolean isSupportTranslation() {
        return this.isSupportTranslation;
    }

    public boolean isUseA2dpPlay() {
        return this.isUseA2dpPlay;
    }

    @Override // com.jieli.jl_rcsp.model.device.DeviceConfiguration
    public int parsePayload(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        byte b10 = bArr[0];
        this.isSupportReplaceTone = CHexConver.checkBitValue(b10, 0);
        this.isSupportTranslation = CHexConver.checkBitValue(b10, 1);
        this.isUseA2dpPlay = CHexConver.checkBitValue(b10, 2);
        this.isSupportHealthData = CHexConver.checkBitValue(b10, 3);
        this.isSupportAuracast = CHexConver.checkBitValue(b10, 4);
        this.isSupportAuracastReceiver = CHexConver.checkBitValue(b10, 5);
        this.isSupportAuracastTransmitter = CHexConver.checkBitValue(b10, 6);
        return 1;
    }

    public String toString() {
        return "TwsHeadsetConfiguration{version=" + getVersion() + ", isSupportReplaceTone=" + this.isSupportReplaceTone + ", isSupportTranslation=" + this.isSupportTranslation + ", isUseA2dpPlay=" + this.isUseA2dpPlay + ", isSupportHealthData=" + this.isSupportHealthData + ", isSupportAuracast=" + this.isSupportAuracast + ", isSupportAuracastReceiver=" + this.isSupportAuracastReceiver + ", isSupportAuracastTransmitter=" + this.isSupportAuracastTransmitter + '}';
    }

    public TwsHeadsetConfiguration() {
        this(0, new byte[0]);
    }
}
