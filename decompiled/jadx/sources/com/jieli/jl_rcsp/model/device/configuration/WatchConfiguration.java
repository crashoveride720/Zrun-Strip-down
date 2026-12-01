package com.jieli.jl_rcsp.model.device.configuration;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.device.DeviceConfiguration;
import com.jieli.jl_rcsp.model.device.configuration.health.HealthSettings;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class WatchConfiguration extends DeviceConfiguration {
    public static final int TYPE_BASIC = 1;
    public static final int TYPE_EXPAND = 3;
    public static final int TYPE_HEALTH = 4;
    public static final int TYPE_SYSTEM = 2;
    private final BasicFunction basicFunction;
    private final ExpandFunction expandFunction;
    private final HealthSettings healthSettings;
    private final SystemFunction systemFunction;

    public WatchConfiguration(int i10, byte[] bArr) {
        super(0, i10, bArr);
        this.basicFunction = new BasicFunction(i10);
        this.systemFunction = new SystemFunction(i10);
        this.expandFunction = new ExpandFunction(i10);
        this.healthSettings = new HealthSettings(i10);
        parsePayload(bArr);
    }

    public BasicFunction getBasicFunction() {
        return this.basicFunction;
    }

    public ExpandFunction getExpandFunction() {
        return this.expandFunction;
    }

    public HealthSettings getHealthSettings() {
        return this.healthSettings;
    }

    public SystemFunction getSystemFunction() {
        return this.systemFunction;
    }

    @Override // com.jieli.jl_rcsp.model.device.DeviceConfiguration
    public int parsePayload(byte[] bArr) {
        if (getVersion() != 0 || bArr == null || bArr.length < 2) {
            return 0;
        }
        int i10 = 0;
        for (int i11 = 1; i11 <= 3; i11++) {
            CfgData cfgData = new CfgData(getVersion());
            int i12 = cfgData.parse(Arrays.copyOfRange(bArr, i10, bArr.length - i10));
            if (i12 < 2) {
                return 0;
            }
            i10 += i12;
            if (i11 == 1) {
                this.basicFunction.parse(cfgData.toData());
            } else if (i11 == 2) {
                this.systemFunction.parse(cfgData.toData());
            } else if (i11 == 3) {
                this.expandFunction.parse(cfgData.toData());
            }
        }
        return i10 + this.healthSettings.parse(Arrays.copyOfRange(bArr, i10, bArr.length - i10));
    }

    public String toString() {
        return "WatchConfiguration{basicFunction=" + this.basicFunction + ", systemFunction=" + this.systemFunction + ", expandFunction=" + this.expandFunction + ", healthSettings=" + this.healthSettings + '}';
    }

    public static class BasicFunction extends CfgData {
        private boolean isSupportDialBrowse;
        private boolean isSupportDialOp;
        private boolean isSupportDialSwitch;
        private boolean isSupportOTA;
        private boolean isSupportResourceUpdate;

        public BasicFunction() {
            this(0);
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData
        public int getType() {
            return 1;
        }

        public boolean isSupportDialBrowse() {
            return this.isSupportDialBrowse;
        }

        public boolean isSupportDialOp() {
            return this.isSupportDialOp;
        }

        public boolean isSupportDialSwitch() {
            return this.isSupportDialSwitch;
        }

        public boolean isSupportOTA() {
            return this.isSupportOTA;
        }

        public boolean isSupportResourceUpdate() {
            return this.isSupportResourceUpdate;
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            int i10 = super.parse(bArr);
            if (i10 >= 2 && (data = getData()) != null && data.length >= 2) {
                byte b10 = data[0];
                this.isSupportOTA = CHexConver.checkBitValue(b10, 0);
                this.isSupportResourceUpdate = CHexConver.checkBitValue(b10, 1);
                this.isSupportDialOp = CHexConver.checkBitValue(b10, 2);
                this.isSupportDialSwitch = CHexConver.checkBitValue(b10, 3);
                this.isSupportDialBrowse = CHexConver.checkBitValue(b10, 4);
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData
        public String toString() {
            return "BasicFunction{version=" + getVersion() + ", isSupportOTA=" + this.isSupportOTA + ", isSupportResourceUpdate=" + this.isSupportResourceUpdate + ", isSupportDialOp=" + this.isSupportDialOp + ", isSupportDialSwitch=" + this.isSupportDialSwitch + ", isSupportDialBrowse=" + this.isSupportDialBrowse + '}';
        }

        public BasicFunction(int i10) {
            super(i10);
        }
    }

    public static class ExpandFunction extends CfgData {
        private boolean isSupportAICloud;
        private boolean isSupportAIDial;
        private boolean isSupportAlarmSetting;
        private boolean isSupportContacts;
        private boolean isSupportDialExpandInfo;
        private boolean isSupportFileBrowse;
        private boolean isSupportMessageSync;
        private boolean isSupportMusicTransfer;
        private boolean isSupportNetworkModule;
        private boolean isSupportPlatformInfo;
        private boolean isSupportSearchDevice;
        private boolean isSupportWeatherSync;

        public ExpandFunction() {
            this(0);
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData
        public int getType() {
            return 3;
        }

        public boolean isSupportAICloud() {
            return this.isSupportAICloud;
        }

        public boolean isSupportAIDial() {
            return this.isSupportAIDial;
        }

        public boolean isSupportAlarmSetting() {
            return this.isSupportAlarmSetting;
        }

        public boolean isSupportContacts() {
            return this.isSupportContacts;
        }

        public boolean isSupportDialExpandInfo() {
            return this.isSupportDialExpandInfo;
        }

        public boolean isSupportFileBrowse() {
            return this.isSupportFileBrowse;
        }

        public boolean isSupportMessageSync() {
            return this.isSupportMessageSync;
        }

        public boolean isSupportMusicTransfer() {
            return this.isSupportMusicTransfer;
        }

        public boolean isSupportNetworkModule() {
            return this.isSupportNetworkModule;
        }

        public boolean isSupportPlatformInfo() {
            return this.isSupportPlatformInfo;
        }

        public boolean isSupportSearchDevice() {
            return this.isSupportSearchDevice;
        }

        public boolean isSupportWeatherSync() {
            return this.isSupportWeatherSync;
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            int i10 = super.parse(bArr);
            if (i10 >= 2 && (data = getData()) != null && data.length >= 2) {
                byte b10 = data[0];
                this.isSupportContacts = CHexConver.checkBitValue(b10, 0);
                this.isSupportFileBrowse = CHexConver.checkBitValue(b10, 1);
                this.isSupportMusicTransfer = CHexConver.checkBitValue(b10, 2);
                this.isSupportAlarmSetting = CHexConver.checkBitValue(b10, 3);
                this.isSupportMessageSync = CHexConver.checkBitValue(b10, 4);
                this.isSupportWeatherSync = CHexConver.checkBitValue(b10, 5);
                this.isSupportSearchDevice = CHexConver.checkBitValue(b10, 6);
                this.isSupportAICloud = CHexConver.checkBitValue(b10, 7);
                byte b11 = data[1];
                this.isSupportAIDial = CHexConver.checkBitValue(b11, 0);
                this.isSupportPlatformInfo = CHexConver.checkBitValue(b11, 1);
                this.isSupportNetworkModule = CHexConver.checkBitValue(b11, 2);
                this.isSupportDialExpandInfo = CHexConver.checkBitValue(b11, 3);
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData
        public String toString() {
            return "ExpandFunction{version=" + getVersion() + ", isSupportContacts=" + this.isSupportContacts + ", isSupportFileBrowse=" + this.isSupportFileBrowse + ", isSupportMusicTransfer=" + this.isSupportMusicTransfer + ", isSupportAlarmSetting=" + this.isSupportAlarmSetting + ",\nisSupportMessageSync=" + this.isSupportMessageSync + ", isSupportWeatherSync=" + this.isSupportWeatherSync + ", isSupportSearchDevice=" + this.isSupportSearchDevice + ", isSupportAICloud=" + this.isSupportAICloud + ", isSupportAIDial=" + this.isSupportAIDial + ",\nisSupportPlatformInfo=" + this.isSupportPlatformInfo + ", isSupportNetworkModule=" + this.isSupportNetworkModule + ", isSupportDialExpandInfo=" + this.isSupportDialExpandInfo + '}';
        }

        public ExpandFunction(int i10) {
            super(i10);
        }
    }

    public static class SystemFunction extends CfgData {
        private boolean isSupportBtDisconnectSetting;
        private boolean isSupportDNDMode;
        private boolean isSupportExerciseSetting;
        private boolean isSupportScreenSetting;
        private boolean isSupportVibrationSetting;

        public SystemFunction() {
            this(0);
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData
        public int getType() {
            return 2;
        }

        public boolean isSupportBtDisconnectSetting() {
            return this.isSupportBtDisconnectSetting;
        }

        public boolean isSupportDNDMode() {
            return this.isSupportDNDMode;
        }

        public boolean isSupportExerciseSetting() {
            return this.isSupportExerciseSetting;
        }

        public boolean isSupportScreenSetting() {
            return this.isSupportScreenSetting;
        }

        public boolean isSupportVibrationSetting() {
            return this.isSupportVibrationSetting;
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            int i10 = super.parse(bArr);
            if (i10 >= 2 && (data = getData()) != null && data.length >= 2) {
                byte b10 = data[0];
                this.isSupportScreenSetting = CHexConver.checkBitValue(b10, 0);
                this.isSupportVibrationSetting = CHexConver.checkBitValue(b10, 1);
                this.isSupportDNDMode = CHexConver.checkBitValue(b10, 2);
                this.isSupportExerciseSetting = CHexConver.checkBitValue(b10, 3);
                this.isSupportBtDisconnectSetting = CHexConver.checkBitValue(b10, 4);
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.device.configuration.WatchConfiguration.CfgData
        public String toString() {
            return "SystemFunction{version=" + getVersion() + ", isSupportScreenSetting=" + this.isSupportScreenSetting + ", isSupportVibrationSetting=" + this.isSupportVibrationSetting + ", isSupportDNDMode=" + this.isSupportDNDMode + ", isSupportExerciseSetting=" + this.isSupportExerciseSetting + ", isSupportBtDisconnectSetting=" + this.isSupportBtDisconnectSetting + '}';
        }

        public SystemFunction(int i10) {
            super(i10);
        }
    }

    public static class CfgData implements IDataOp {
        private byte[] data;
        private final int version;

        public CfgData(int i10, byte[] bArr) {
            this.version = i10;
            this.data = bArr;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getType() {
            return 0;
        }

        public int getVersion() {
            return this.version;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            boolean zCheckBitValue;
            if (this.data == null) {
                this.data = new byte[0];
            }
            if (bArr == null || bArr.length < 2) {
                return 0;
            }
            if (this.version != 0) {
                JL_Log.m62994w(CfgData.class.getSimpleName(), "parse", "Unknown version : " + this.version);
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[2];
            do {
                try {
                    byteBufferWrap.get(bArr2);
                    byteArrayOutputStream.write(bArr2);
                    zCheckBitValue = CHexConver.checkBitValue(bArr2[1], 7);
                    if (byteBufferWrap.remaining() < 2) {
                        break;
                    }
                } catch (IOException unused) {
                }
            } while (zCheckBitValue);
            this.data = byteArrayOutputStream.toByteArray();
            return byteBufferWrap.position();
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            byte[] bArr = this.data;
            return bArr == null ? new byte[0] : bArr;
        }

        public String toString() {
            return "CfgData{version=" + this.version + ", type=" + getType() + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
        }

        public CfgData(int i10) {
            this(i10, new byte[0]);
        }

        public CfgData() {
            this(0);
        }
    }

    public WatchConfiguration() {
        this(0, new byte[0]);
    }
}
