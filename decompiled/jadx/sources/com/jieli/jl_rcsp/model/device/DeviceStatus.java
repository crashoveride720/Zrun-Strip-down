package com.jieli.jl_rcsp.model.device;

import com.jieli.jl_rcsp.model.response.ADVInfoResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.model.response.GetLowLatencySettingsResponse;
import com.jieli.jl_rcsp.model.response.TargetInfoResponse;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceStatus {
    public static final int STATE_DATA_TRANSFER = 2;
    public static final int STATE_FILE_OP = 1;
    public static final int STATE_NORMAL = 0;
    public static final int STATE_OTA = 0;
    public static final int STATE_RECORD = 3;
    public static final int STATE_SCAN_AURACAST_BROADCAST = 5;
    public static final int STATE_TRANSLATION = 4;
    private DeviceConfiguration deviceConfigure;
    private boolean isAuthDevice;
    private boolean isEnableLatencyMode;
    private boolean isTwsConnected;
    private ADVInfoResponse mADVInfo;
    private String mDevMD5;
    private DeviceInfo mDeviceInfo;
    private ExternalFlashMsgResponse mExtFlashMSg;
    private GetLowLatencySettingsResponse mLatencySettings;
    private VoiceData mVoiceData;
    private int status;
    private int maxCommunicationMtu = 530;
    private int maxReceiveMtu = 530;
    private int workState = 0;

    public ADVInfoResponse getADVInfo() {
        return this.mADVInfo;
    }

    public String getDevMD5() {
        return this.mDevMD5;
    }

    public DeviceConfiguration getDeviceConfigure() {
        return this.deviceConfigure;
    }

    public DeviceInfo getDeviceInfo() {
        return this.mDeviceInfo;
    }

    public ExternalFlashMsgResponse getExtFlashMSg() {
        return this.mExtFlashMSg;
    }

    public GetLowLatencySettingsResponse getLatencySettings() {
        return this.mLatencySettings;
    }

    public int getMaxCommunicationMtu() {
        return this.maxCommunicationMtu;
    }

    public int getMaxReceiveMtu() {
        return this.maxReceiveMtu;
    }

    public int getStatus() {
        return this.status;
    }

    public VoiceData getVoiceData() {
        return this.mVoiceData;
    }

    public int getWorkState() {
        return this.workState;
    }

    public boolean isAuthDevice() {
        return this.isAuthDevice;
    }

    public boolean isEnableLatencyMode() {
        return this.isEnableLatencyMode;
    }

    public boolean isEnterLowPowerMode() {
        DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo == null) {
            return false;
        }
        return deviceInfo.getCurFunction() == 22 || this.mDeviceInfo.isBleOnly();
    }

    public boolean isFunctionWorking(int i10) {
        return ((this.workState >> i10) & 1) == 1;
    }

    public boolean isMandatoryUpgrade() {
        DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo == null) {
            return false;
        }
        return deviceInfo.isMandatoryUpgrade();
    }

    public boolean isTwsConnected() {
        return this.isTwsConnected;
    }

    public DeviceStatus setADVInfo(ADVInfoResponse aDVInfoResponse) {
        this.mADVInfo = aDVInfoResponse;
        setTwsConnected(aDVInfoResponse != null && aDVInfoResponse.getLeftDeviceQuantity() > 0 && aDVInfoResponse.getRightDeviceQuantity() > 0);
        return this;
    }

    public DeviceStatus setAuthDevice(boolean z10) {
        this.isAuthDevice = z10;
        return this;
    }

    public DeviceStatus setDevMD5(String str) {
        this.mDevMD5 = str;
        return this;
    }

    public DeviceStatus setDeviceConfigure(DeviceConfiguration deviceConfiguration) {
        this.deviceConfigure = deviceConfiguration;
        return this;
    }

    public DeviceStatus setDeviceInfo(TargetInfoResponse targetInfoResponse) {
        if (targetInfoResponse instanceof DeviceInfo) {
            this.mDeviceInfo = (DeviceInfo) targetInfoResponse;
            return this;
        }
        this.mDeviceInfo = DeviceInfo.convertFromTargetInfo(targetInfoResponse);
        return this;
    }

    public DeviceStatus setEnableLatencyMode(boolean z10) {
        this.isEnableLatencyMode = z10;
        return this;
    }

    public DeviceStatus setExtFlashMSg(ExternalFlashMsgResponse externalFlashMsgResponse) {
        this.mExtFlashMSg = externalFlashMsgResponse;
        return this;
    }

    public DeviceStatus setLatencySettings(GetLowLatencySettingsResponse getLowLatencySettingsResponse) {
        this.mLatencySettings = getLowLatencySettingsResponse;
        return this;
    }

    public DeviceStatus setMaxCommunicationMtu(int i10) {
        this.maxCommunicationMtu = i10;
        return this;
    }

    public DeviceStatus setMaxReceiveMtu(int i10) {
        this.maxReceiveMtu = i10;
        return this;
    }

    public DeviceStatus setStatus(int i10) {
        this.status = i10;
        return this;
    }

    public DeviceStatus setTwsConnected(boolean z10) {
        this.isTwsConnected = z10;
        return this;
    }

    public DeviceStatus setVoiceData(VoiceData voiceData) {
        this.mVoiceData = voiceData;
        return this;
    }

    public void setWorkState(int i10) {
        this.workState = i10;
    }

    public String toString() {
        return "DeviceStatus{status=" + this.status + ", workState=" + this.workState + ", isAuthDevice=" + this.isAuthDevice + ", isEnterLowPowerMode=" + isEnterLowPowerMode() + ", isMandatoryUpgrade=" + isMandatoryUpgrade() + ", isEnableLatencyMode=" + this.isEnableLatencyMode + ", isTwsConnected=" + this.isTwsConnected + ", maxCommunicationMtu=" + this.maxCommunicationMtu + ", maxReceiveMtu=" + this.maxReceiveMtu + ", \nDeviceInfo=" + this.mDeviceInfo + ", \nADVInfo=" + this.mADVInfo + ", \nDevMD5='" + this.mDevMD5 + "', \nLatencySettings=" + this.mLatencySettings + ", \nVoiceData=" + this.mVoiceData + ", \nExtFlashMSg=" + this.mExtFlashMSg + ", \nConfiguration=" + this.deviceConfigure + '}';
    }
}
