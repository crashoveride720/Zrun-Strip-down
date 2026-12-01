package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.model.response.device.AIPlatform;
import com.jieli.jl_rcsp.model.response.device.BleInfo;
import com.jieli.jl_rcsp.model.response.device.ClassicBtInfo;
import com.jieli.jl_rcsp.model.response.device.ExpandFunc;
import com.jieli.jl_rcsp.model.response.device.FileConfiguration;
import com.jieli.jl_rcsp.model.response.device.FunctionConfiguration;
import com.jieli.jl_rcsp.model.response.device.OTASettings;
import com.jieli.jl_rcsp.model.response.device.OTAState;
import com.jieli.jl_rcsp.model.response.device.ProductInfo;
import com.jieli.jl_rcsp.model.response.device.ProtocolMTU;
import com.jieli.jl_rcsp.model.response.device.ProtocolVersion;
import com.jieli.jl_rcsp.model.response.device.SystemInfo;
import com.jieli.jl_rcsp.model.response.device.TransmitterInfo;
import com.jieli.jl_rcsp.model.response.device.Version;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class TargetInfoResponse extends CommonResponse implements IDataOp {
    private int allowConnectFlag;
    private String authKey;
    private String customVersionMsg;

    @Deprecated
    private String name;
    private String projectCode;
    private int sdkType;
    public final ProtocolVersion protocolVersion = new ProtocolVersion();
    public final SystemInfo systemInfo = new SystemInfo();
    public final ClassicBtInfo classicBtInfo = new ClassicBtInfo();
    public final AIPlatform aiPlatform = new AIPlatform();
    public final FunctionConfiguration functionConfiguration = new FunctionConfiguration();
    public final Version version = new Version();
    public final Version uBootVersion = new Version();
    public final OTASettings otaSettings = new OTASettings();
    public final OTAState otaState = new OTAState();
    public final ProductInfo productInfo = new ProductInfo();
    public final ProtocolMTU protocolMtu = new ProtocolMTU();
    public final BleInfo bleInfo = new BleInfo();
    public final TransmitterInfo transmitterInfo = new TransmitterInfo();
    public final ExpandFunc expandFunc = new ExpandFunc();
    public final FileConfiguration fileConfiguration = new FileConfiguration();

    private static byte[] stringToData(String str) {
        return str == null ? new byte[0] : str.getBytes();
    }

    public int getAllowConnectFlag() {
        return this.allowConnectFlag;
    }

    public String getAuthKey() {
        return this.authKey;
    }

    public String getBleAddr() {
        return this.bleInfo.getBleAddr();
    }

    public int getCurFunction() {
        return this.functionConfiguration.getCurFunction();
    }

    public String getCustomVersionMsg() {
        return this.customVersionMsg;
    }

    public String getEdrAddr() {
        return this.classicBtInfo.getEdrAddr();
    }

    public int getEdrProfile() {
        return this.classicBtInfo.getEdrProfile();
    }

    public int getEdrStatus() {
        return this.classicBtInfo.getEdrStatus();
    }

    public int getEmitterStatus() {
        return this.transmitterInfo.getEmitterStatus();
    }

    public int getExpandMode() {
        return this.otaState.getExpandMode();
    }

    public int getFunctionMask() {
        return this.functionConfiguration.getFunctionMask();
    }

    public String getLicense() {
        return this.aiPlatform.getLicense();
    }

    public int getLowPowerLimit() {
        return this.systemInfo.getLowPowerLimit();
    }

    public int getMandatoryUpgradeFlag() {
        return this.otaState.getMandatoryUpgradeFlag();
    }

    public int getMaxVol() {
        return this.systemInfo.getMaxVol();
    }

    @Deprecated
    public String getName() {
        return this.name;
    }

    public int getPid() {
        return this.productInfo.getPid();
    }

    public int getPlatform() {
        return this.aiPlatform.getPlatform();
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public String getProtocolVersion() {
        return this.protocolVersion.getVersionName();
    }

    public int getQuantity() {
        return this.systemInfo.getQuantity();
    }

    public int getReceiveMtu() {
        return this.protocolMtu.getReceiveMtu();
    }

    public int getRequestOtaFlag() {
        return this.otaState.getRequestOtaFlag();
    }

    public int getSdkType() {
        return this.sdkType;
    }

    public int getSendMtu() {
        return this.protocolMtu.getSendMtu();
    }

    public int getSingleBackupOtaWay() {
        return this.otaSettings.getSingleBackupOtaWay();
    }

    public int getUbootVersionCode() {
        return this.uBootVersion.getVersionCode();
    }

    public String getUbootVersionName() {
        return this.uBootVersion.getVersionName();
    }

    public int getUid() {
        return this.productInfo.getUid();
    }

    public int getVersionCode() {
        return this.version.getVersionCode();
    }

    public String getVersionName() {
        return this.version.getVersionName();
    }

    public int getVid() {
        return this.productInfo.getVid();
    }

    public int getVolume() {
        return this.systemInfo.getVolume();
    }

    public boolean isBLEToSppWay() {
        return this.bleInfo.isBLEToSppWay();
    }

    public boolean isBanEq() {
        return this.expandFunc.isBanEq();
    }

    public boolean isBleOnly() {
        return this.bleInfo.isBleOnly();
    }

    public boolean isContactsTransferBySmallFile() {
        return this.fileConfiguration.isSupportSmallFileTransfer();
    }

    public boolean isEmitterSupport() {
        return this.transmitterInfo.isEmitterSupport();
    }

    public boolean isGameMode() {
        return this.expandFunc.isGameMode();
    }

    public boolean isGetFileByNameWithDev() {
        return this.fileConfiguration.isGetFileByNameWithDev();
    }

    public boolean isHideNetRadio() {
        return this.functionConfiguration.isHideNetRadio();
    }

    public boolean isMandatoryUpgrade() {
        return getMandatoryUpgradeFlag() == 1;
    }

    public boolean isNeedBootLoader() {
        return this.otaSettings.isNeedBootLoader();
    }

    public boolean isSupportAdaptiveANC() {
        return this.expandFunc.isSupportAdaptiveANC();
    }

    public boolean isSupportAnc() {
        return this.expandFunc.isSupportAnc();
    }

    public boolean isSupportDevConfigure() {
        return this.expandFunc.isSupportDevConfigure();
    }

    public boolean isSupportDoubleBackup() {
        return this.otaSettings.isSupportDoubleBackup();
    }

    public boolean isSupportDoubleConnection() {
        return this.expandFunc.isSupportDoubleConnection();
    }

    public boolean isSupportExternalFlashTransfer() {
        return this.expandFunc.isSupportExternalFlashTransfer();
    }

    public boolean isSupportHearingAssist() {
        return this.expandFunc.isSupportHearingAssist();
    }

    public boolean isSupportMD5() {
        return this.expandFunc.isSupportMD5();
    }

    public boolean isSupportOfflineShow() {
        return this.functionConfiguration.isSupportOfflineShow();
    }

    public boolean isSupportPackageCrc16() {
        return this.fileConfiguration.isSupportPackageCrc16();
    }

    public boolean isSupportReadErrorMSg() {
        return this.expandFunc.isSupportReadErrorMSg();
    }

    public boolean isSupportReuseSpaceOTA() {
        return this.otaSettings.isSupportReuseSpaceOTA();
    }

    public boolean isSupportSceneDenoising() {
        return this.expandFunc.isSupportSceneDenoising();
    }

    public boolean isSupportSd0() {
        return this.functionConfiguration.isSupportSd0();
    }

    public boolean isSupportSd1() {
        return this.functionConfiguration.isSupportSd1();
    }

    public boolean isSupportSearchDevice() {
        return this.expandFunc.isSupportSearchDevice();
    }

    public boolean isSupportSmartNoPick() {
        return this.expandFunc.isSupportSmartNoPick();
    }

    public boolean isSupportSoundCard() {
        return this.expandFunc.isSupportSoundCard();
    }

    public boolean isSupportUsb() {
        return this.functionConfiguration.isSupportUsb();
    }

    public boolean isSupportVocalBooster() {
        return this.expandFunc.isSupportVocalBooster();
    }

    public boolean isSupportVolumeSync() {
        return this.systemInfo.isSupportVolumeSync();
    }

    public boolean isSupportWindNoiseDetection() {
        return this.expandFunc.isSupportWindNoiseDetection();
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        for (LtvBean ltvBean : LtvBean.parseLTVData(bArr)) {
            byte[] data = ltvBean.getData();
            int type = ltvBean.getType();
            if (type == 21) {
                this.fileConfiguration.parse(data);
            } else if (type != 31) {
                switch (type) {
                    case 0:
                        this.protocolVersion.parse(data);
                        break;
                    case 1:
                        this.systemInfo.parse(data);
                        break;
                    case 2:
                        this.classicBtInfo.parse(data);
                        break;
                    case 3:
                        this.aiPlatform.parse(data);
                        break;
                    case 4:
                        this.functionConfiguration.parse(data);
                        break;
                    case 5:
                        this.version.parse(data);
                        break;
                    case 6:
                        if (data != null && data.length != 0) {
                            setSdkType(CHexConver.byteToInt(data[0]));
                            if (!isSupportVolumeSync()) {
                                this.systemInfo.setSupportVolumeSync(getSdkType() == 2 || getSdkType() == 4);
                            }
                        }
                        break;
                    case 7:
                        this.uBootVersion.parse(data);
                        break;
                    case 8:
                        this.otaSettings.parse(data);
                        break;
                    case 9:
                        this.otaState.parse(data);
                        break;
                    case 10:
                        this.productInfo.parse(data);
                        break;
                    case 11:
                        if (data != null) {
                            try {
                                setAuthKey(new String(data));
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        break;
                    case 12:
                        if (data != null) {
                            try {
                                setProjectCode(new String(data));
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                        break;
                    case 13:
                        this.protocolMtu.parse(data);
                        break;
                    case 14:
                        if (data != null && data.length != 0) {
                            setAllowConnectFlag(CHexConver.byteToInt(data[0]));
                        }
                        break;
                    default:
                        switch (type) {
                            case 16:
                                if (data != null) {
                                    try {
                                        setName(new String(data));
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                break;
                            case 17:
                                this.bleInfo.parse(data);
                                break;
                            case 18:
                                this.transmitterInfo.parse(data);
                                break;
                            case 19:
                                this.expandFunc.parse(data);
                                break;
                        }
                        break;
                }
            } else if (data != null) {
                try {
                    setCustomVersionMsg(new String(data));
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
        return bArr.length;
    }

    public TargetInfoResponse setAllowConnectFlag(int i10) {
        this.allowConnectFlag = i10;
        return this;
    }

    public TargetInfoResponse setAuthKey(String str) {
        this.authKey = str;
        return this;
    }

    public TargetInfoResponse setCurFunction(int i10) {
        this.functionConfiguration.setCurFunction(i10);
        return this;
    }

    public TargetInfoResponse setCustomVersionMsg(String str) {
        this.customVersionMsg = str;
        return this;
    }

    @Deprecated
    public TargetInfoResponse setName(String str) {
        this.name = str;
        return this;
    }

    public TargetInfoResponse setProjectCode(String str) {
        this.projectCode = str;
        return this;
    }

    public TargetInfoResponse setSdkType(int i10) {
        this.sdkType = i10;
        return this;
    }

    public TargetInfoResponse setVolume(int i10) {
        this.systemInfo.setVolume(i10);
        return this;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (this.protocolVersion.getVersionName() != null && !this.protocolVersion.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new LtvBean(0, this.protocolVersion.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvBean(1, this.systemInfo.toData()).toData());
            if (CHexConver.checkBluetoothAddress(this.classicBtInfo.getEdrAddr())) {
                byteArrayOutputStream.write(new LtvBean(2, this.classicBtInfo.toData()).toData());
            }
            if (this.aiPlatform.getLicense() != null && !this.aiPlatform.getLicense().isEmpty()) {
                byteArrayOutputStream.write(new LtvBean(3, this.aiPlatform.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvBean(4, this.functionConfiguration.toData()).toData());
            if (this.version.getVersionName() != null && !this.version.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new LtvBean(5, this.version.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvBean(6, new byte[]{CHexConver.intToByte(this.sdkType)}).toData());
            if (this.uBootVersion.getVersionName() != null && !this.uBootVersion.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new LtvBean(7, this.uBootVersion.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvBean(8, this.otaSettings.toData()).toData());
            byteArrayOutputStream.write(new LtvBean(9, this.otaState.toData()).toData());
            byteArrayOutputStream.write(new LtvBean(10, this.productInfo.toData()).toData());
            String str = this.authKey;
            if (str != null && !str.isEmpty()) {
                byteArrayOutputStream.write(new LtvBean(11, stringToData(this.authKey)).toData());
            }
            String str2 = this.projectCode;
            if (str2 != null && !str2.isEmpty()) {
                byteArrayOutputStream.write(new LtvBean(12, stringToData(this.projectCode)).toData());
            }
            byteArrayOutputStream.write(new LtvBean(13, this.protocolMtu.toData()).toData());
            byteArrayOutputStream.write(new LtvBean(14, new byte[]{CHexConver.intToByte(this.allowConnectFlag)}).toData());
            String str3 = this.name;
            if (str3 != null && !str3.isEmpty()) {
                byteArrayOutputStream.write(new LtvBean(16, stringToData(this.name)).toData());
            }
            if (CHexConver.checkBluetoothAddress(this.bleInfo.getBleAddr())) {
                byteArrayOutputStream.write(new LtvBean(17, this.bleInfo.toData()).toData());
            }
            byteArrayOutputStream.write(new LtvBean(18, this.transmitterInfo.toData()).toData());
            byteArrayOutputStream.write(new LtvBean(19, this.expandFunc.toData()).toData());
            byteArrayOutputStream.write(new LtvBean(21, this.fileConfiguration.toData()).toData());
            String str4 = this.customVersionMsg;
            if (str4 != null && !str4.isEmpty()) {
                byteArrayOutputStream.write(new LtvBean(31, stringToData(this.customVersionMsg)).toData());
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "TargetInfoResponse{protocolVersion=" + this.protocolVersion + ", \nsystemInfo=" + this.systemInfo + ", \nclassicBtInfo=" + this.classicBtInfo + ", \naiPlatform=" + this.aiPlatform + ", \nfunctionConfiguration=" + this.functionConfiguration + ", \nversion=" + this.version + ", \nsdkType=" + this.sdkType + ", \nuBootVersion=" + this.uBootVersion + ", \notaSettings=" + this.otaSettings + ", \notaState=" + this.otaState + ", \nproductInfo=" + this.productInfo + ", \nauthKey='" + this.authKey + "', \nprojectCode='" + this.projectCode + "', \nprotocolMtu=" + this.protocolMtu + ", \nallowConnectFlag=" + this.allowConnectFlag + ", \nname='" + this.name + "', \nbleInfo=" + this.bleInfo + ", \ntransmitterInfo=" + this.transmitterInfo + ", \nexpandFunc=" + this.expandFunc + ", \nfileConfiguration=" + this.fileConfiguration + ", \ncustomVersionMsg='" + this.customVersionMsg + "'}";
    }
}
