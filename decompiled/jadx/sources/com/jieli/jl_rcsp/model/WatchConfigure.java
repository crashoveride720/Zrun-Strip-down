package com.jieli.jl_rcsp.model;

import com.baidu.navisdk.util.jar.C7347a;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.model.device.DeviceConfiguration;
import com.jieli.jl_rcsp.model.device.settings.p258v0.DialExpandInfo;
import com.jieli.jl_rcsp.util.CHexConver;
import com.p259uc.crashsdk.p260a.C11738i;

/* JADX INFO: loaded from: classes4.dex */
public class WatchConfigure extends DeviceConfiguration {
    private DialExpandInfo dialExpandInfo;
    private FunctionOption functionOption;
    private NecessaryFunc necessaryFunc;
    private SportHealthConfigure sportHealthConfigure;
    private SystemSetup systemSetup;

    public static class DataBlock {
        public byte[] data;
        public int offset;

        private DataBlock() {
        }
    }

    public static class FunctionOption {
        private final byte[] data;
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
        private final int version;

        public FunctionOption(int i10, byte[] bArr) throws RuntimeException {
            this.version = i10;
            this.data = bArr;
            parseData(i10, bArr);
        }

        private void parseData(int i10, byte[] bArr) throws RuntimeException {
            if (i10 != 0) {
                C11738i.m64094a("Unsupported version :  ", i10);
                return;
            }
            if (bArr == null || bArr.length < 1) {
                C11120a.m62547a(getClass().getSimpleName(), CHexConver.byte2HexStr(bArr));
                return;
            }
            byte b10 = bArr[0];
            this.isSupportContacts = CHexConver.checkBitValue(b10, 0);
            this.isSupportFileBrowse = CHexConver.checkBitValue(b10, 1);
            this.isSupportMusicTransfer = CHexConver.checkBitValue(b10, 2);
            this.isSupportAlarmSetting = CHexConver.checkBitValue(b10, 3);
            this.isSupportMessageSync = CHexConver.checkBitValue(b10, 4);
            this.isSupportWeatherSync = CHexConver.checkBitValue(b10, 5);
            this.isSupportSearchDevice = CHexConver.checkBitValue(b10, 6);
            this.isSupportAICloud = CHexConver.checkBitValue(b10, 7);
            if (bArr.length <= 1) {
                return;
            }
            byte b11 = bArr[1];
            this.isSupportAIDial = CHexConver.checkBitValue(b11, 0);
            this.isSupportPlatformInfo = CHexConver.checkBitValue(b11, 1);
            this.isSupportNetworkModule = CHexConver.checkBitValue(b11, 2);
            this.isSupportDialExpandInfo = CHexConver.checkBitValue(b11, 3);
        }

        public byte[] getData() {
            return this.data;
        }

        public int getVersion() {
            return this.version;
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

        public String toString() {
            return "FunctionOption{isSupportContacts=" + this.isSupportContacts + ", isSupportFileBrowse=" + this.isSupportFileBrowse + ", isSupportMusicTransfer=" + this.isSupportMusicTransfer + ", isSupportAlarmSetting=" + this.isSupportAlarmSetting + ", isSupportMessageSync=" + this.isSupportMessageSync + ", isSupportWeatherSync=" + this.isSupportWeatherSync + ", isSupportSearchDevice=" + this.isSupportSearchDevice + ", isSupportAICloud=" + this.isSupportAICloud + ", isSupportAIDial=" + this.isSupportAIDial + ", isSupportPlatformInfo=" + this.isSupportPlatformInfo + ", isSupportNetworkModule=" + this.isSupportNetworkModule + ", isSupportDialExpandInfo=" + this.isSupportDialExpandInfo + '}';
        }
    }

    public static class NecessaryFunc {
        private final byte[] data;
        private boolean isSupportDialBrowse;
        private boolean isSupportDialOp;
        private boolean isSupportDialSwitch;
        private boolean isSupportOTA;
        private boolean isSupportResourceUpdate;
        private final int version;

        public NecessaryFunc(int i10, byte[] bArr) throws RuntimeException {
            this.version = i10;
            this.data = bArr;
            parseData(i10, bArr);
        }

        private void parseData(int i10, byte[] bArr) throws RuntimeException {
            if (i10 != 0) {
                C11738i.m64094a("Unsupported version :  ", i10);
                return;
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    byte b10 = bArr[0];
                    this.isSupportOTA = (b10 & 1) == 1;
                    this.isSupportResourceUpdate = ((b10 >> 1) & 1) == 1;
                    this.isSupportDialOp = ((b10 >> 2) & 1) == 1;
                    this.isSupportDialSwitch = ((b10 >> 3) & 1) == 1;
                    this.isSupportDialBrowse = ((b10 >> 4) & 1) == 1;
                    return;
                }
            }
            C11120a.m62547a(getClass().getSimpleName(), CHexConver.byte2HexStr(bArr));
        }

        public byte[] getData() {
            return this.data;
        }

        public int getVersion() {
            return this.version;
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

        public String toString() {
            return "NecessaryFunc{isSupportOTA=" + this.isSupportOTA + ", isSupportResourceUpdate=" + this.isSupportResourceUpdate + ", isSupportDialOp=" + this.isSupportDialOp + ", isSupportDialSwitch=" + this.isSupportDialSwitch + ", isSupportDialBrowse=" + this.isSupportDialBrowse + '}';
        }
    }

    public static class SystemSetup {
        private final byte[] data;
        private boolean isSupportBtDisconnectSetting;
        private boolean isSupportDNDMode;
        private boolean isSupportExerciseSetting;
        private boolean isSupportScreenSetting;
        private boolean isSupportVibrationSetting;
        private final int version;

        public SystemSetup(int i10, byte[] bArr) throws RuntimeException {
            this.version = i10;
            this.data = bArr;
            parseData(i10, bArr);
        }

        private void parseData(int i10, byte[] bArr) throws RuntimeException {
            if (i10 != 0) {
                C11738i.m64094a("Unsupported version :  ", i10);
                return;
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    byte b10 = bArr[0];
                    this.isSupportScreenSetting = (b10 & 1) == 1;
                    this.isSupportVibrationSetting = ((b10 >> 1) & 1) == 1;
                    this.isSupportDNDMode = ((b10 >> 2) & 1) == 1;
                    this.isSupportExerciseSetting = ((b10 >> 3) & 1) == 1;
                    this.isSupportBtDisconnectSetting = ((b10 >> 4) & 1) == 1;
                    return;
                }
            }
            C11120a.m62547a(getClass().getSimpleName(), CHexConver.byte2HexStr(bArr));
        }

        public byte[] getData() {
            return this.data;
        }

        public int getVersion() {
            return this.version;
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

        public String toString() {
            return "SystemSetup{isSupportScreenSetting=" + this.isSupportScreenSetting + ", isSupportVibrationSetting=" + this.isSupportVibrationSetting + ", isSupportDNDMode=" + this.isSupportDNDMode + ", isSupportExerciseSetting=" + this.isSupportExerciseSetting + ", isSupportBtDisconnectSetting=" + this.isSupportBtDisconnectSetting + '}';
        }
    }

    public WatchConfigure(int i10, byte[] bArr) throws RuntimeException {
        super(0, i10, bArr);
        parsePayload(bArr);
    }

    private void getDataBlock(byte[] bArr, DataBlock dataBlock) {
        if (bArr == null || dataBlock == null) {
            return;
        }
        int i10 = dataBlock.offset;
        byte[] bArr2 = new byte[2];
        int i11 = 0;
        while (true) {
            int i12 = i10 + 2;
            if (i12 > bArr.length) {
                i11 = 0;
                break;
            }
            System.arraycopy(bArr, i10, bArr2, 0, 2);
            byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(bArr2[1]);
            i11 += 2;
            if (CHexConver.byteToInt(booleanArrayBig[booleanArrayBig.length - 1]) == 0) {
                break;
            } else {
                i10 = i12;
            }
        }
        if (i11 <= 0) {
            dataBlock.data = new byte[0];
            return;
        }
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArr, dataBlock.offset, bArr3, 0, i11);
        dataBlock.data = bArr3;
    }

    private int parseData(int i10, byte[] bArr) throws RuntimeException {
        if (i10 != 0) {
            C11738i.m64094a("Unsupported version :  ", i10);
            return 0;
        }
        if (bArr == null || bArr.length < 8) {
            C7347a.m38592a("Data exception : ", CHexConver.byte2HexStr(bArr));
            return 0;
        }
        DataBlock dataBlock = new DataBlock();
        int length = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            dataBlock.offset = length;
            getDataBlock(bArr, dataBlock);
            byte[] bArr2 = dataBlock.data;
            if (bArr2.length == 0) {
                C3552j.m15396a("Data exception : not found block");
                return 0;
            }
            if (i11 == 0) {
                this.necessaryFunc = new NecessaryFunc(i10, bArr2);
            } else if (i11 == 1) {
                this.systemSetup = new SystemSetup(i10, bArr2);
            } else if (i11 == 2) {
                this.functionOption = new FunctionOption(i10, bArr2);
            }
            length = dataBlock.offset + dataBlock.data.length;
            dataBlock.offset = length;
        }
        if (length + 2 >= bArr.length) {
            return length;
        }
        int length2 = bArr.length - length;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, length, bArr3, 0, length2);
        int i12 = length + length2;
        this.sportHealthConfigure = new SportHealthConfigure(i10, bArr3);
        return i12;
    }

    public DialExpandInfo getDialExpandInfo() {
        return this.dialExpandInfo;
    }

    public FunctionOption getFunctionOption() {
        return this.functionOption;
    }

    public NecessaryFunc getNecessaryFunc() {
        return this.necessaryFunc;
    }

    public SportHealthConfigure getSportHealthConfigure() {
        return this.sportHealthConfigure;
    }

    public SystemSetup getSystemSetup() {
        return this.systemSetup;
    }

    @Override // com.jieli.jl_rcsp.model.device.DeviceConfiguration
    public int parsePayload(byte[] bArr) throws RuntimeException {
        return parseData(getVersion(), bArr);
    }

    public WatchConfigure setDialExpandInfo(DialExpandInfo dialExpandInfo) {
        this.dialExpandInfo = dialExpandInfo;
        return this;
    }

    public String toString() {
        return "WatchConfigure{version=" + getVersion() + ", data=" + CHexConver.byte2HexStr(getData()) + ", necessaryFunc=" + this.necessaryFunc + ", systemSetup=" + this.systemSetup + ", functionOption=" + this.functionOption + ", sportHealthConfigure=" + this.sportHealthConfigure + ", dialExpandInfo=" + this.dialExpandInfo + '}';
    }
}
