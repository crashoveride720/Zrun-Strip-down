package com.jieli.jl_rcsp.model.device.configuration;

import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.model.device.DeviceConfiguration;
import com.jieli.jl_rcsp.util.CHexConver;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SoundBoxConfiguration extends DeviceConfiguration {
    private static final int TYPE_AURCAST = 1;
    private boolean isSupportAuracast;
    private boolean isSupportAuracastReceiver;
    private boolean isSupportAuracastTransmitter;

    public SoundBoxConfiguration(int i10, byte[] bArr) {
        super(2, i10, bArr);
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

    @Override // com.jieli.jl_rcsp.model.device.DeviceConfiguration
    public int parsePayload(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        List<LtvBean> lTVData = LtvBean.parseLTVData(bArr);
        if (lTVData.isEmpty()) {
            return 0;
        }
        for (LtvBean ltvBean : lTVData) {
            if (ltvBean.getType() == 1) {
                byte[] data = ltvBean.getData();
                if (data != null && data.length != 0) {
                    byte b10 = data[0];
                    this.isSupportAuracast = CHexConver.checkBitValue(b10, 0);
                    this.isSupportAuracastReceiver = CHexConver.checkBitValue(b10, 1);
                    this.isSupportAuracastTransmitter = CHexConver.checkBitValue(b10, 2);
                    break;
                }
                break;
                break;
            }
        }
        return bArr.length;
    }

    public String toString() {
        return "SoundBoxConfiguration{isSupportAuracast=" + this.isSupportAuracast + ", isSupportAuracastReceiver=" + this.isSupportAuracastReceiver + ", isSupportAuracastTransmitter=" + this.isSupportAuracastTransmitter + '}';
    }

    public SoundBoxConfiguration() {
        this(0, new byte[0]);
    }
}
