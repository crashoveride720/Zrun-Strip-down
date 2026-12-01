package com.jieli.jl_rcsp.model.device;

import com.jieli.jl_rcsp.model.device.health.HealthSettingInfo;
import com.jieli.jl_rcsp.model.device.health.SportsInfo;
import com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkInfo;
import com.jieli.jl_rcsp.model.response.TargetInfoResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceInfo extends TargetInfoResponse {
    private List<DefaultAlarmBell> alarmDefaultBells;
    private byte alarmExpandFlag = 0;
    private AlarmListInfo alarmListInfo;
    private int alarmVersion;
    private List<ChannelInfo> channelInfos;
    private int cluster;
    private byte currentDevIndex;
    private VoiceMode currentVoiceMode;
    private DevStorageInfo devStorageInfo;
    private EqInfo eqInfo;
    private EqPresetInfo eqPresetInfo;
    private ExpandFunction expandFunction;
    private FmStatusInfo fmStatusInfo;
    private float frequency;
    private HealthSettingInfo healthSettingInfo;
    private ID3MusicInfo iD3MusicInfo;
    private IrkMessage irkMessage;
    private boolean isAuxPlay;
    private LightControlInfo lightControlInfo;
    private MusicNameInfo musicNameInfo;
    private MusicStatusInfo musicStatusInfo;
    private NetworkInfo networkInfo;
    private int phoneStatus;
    private String playFileFormat;
    private PlayModeInfo playModeInfo;
    private EqInfo soundCardEqInfo;
    private SportsInfo sportsInfo;
    private List<VoiceMode> voiceModeList;

    public static DeviceInfo convertFromTargetInfo(TargetInfoResponse targetInfoResponse) {
        if (targetInfoResponse == null) {
            return null;
        }
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.parse(targetInfoResponse.toData());
        return deviceInfo;
    }

    public static DeviceInfo mergeTargetInfos(DeviceInfo deviceInfo, DeviceInfo deviceInfo2) {
        if (deviceInfo == null) {
            return deviceInfo2;
        }
        deviceInfo2.setVoiceModeList(deviceInfo.getVoiceModeList()).setCurrentVoiceMode(deviceInfo.getCurrentVoiceMode()).setAlarmVersion(deviceInfo.getAlarmVersion()).setAlarmDefaultBells(deviceInfo.getAlarmDefaultBells()).setAlarmExpandFlag(deviceInfo.getAlarmExpandFlag()).setAlarmListInfo(deviceInfo.getAlarmListInfo()).setMusicNameInfo(deviceInfo.getMusicNameInfo()).setMusicStatusInfo(deviceInfo.getMusicStatusInfo()).setPlayModeInfo(deviceInfo.getPlayModeInfo()).setPlayFileFormat(deviceInfo.getPlayFileFormat()).setPhoneStatus(deviceInfo.getPhoneStatus()).setEqInfo(deviceInfo.getEqInfo()).setEqPresetInfo(deviceInfo.getEqPresetInfo()).setSoundCardEqInfo(deviceInfo.getSoundCardEqInfo()).setLightControlInfo(deviceInfo.getLightControlInfo()).setCluster(deviceInfo.getCluster()).setCurrentDevIndex(deviceInfo.getCurrentDevIndex()).setFrequency(deviceInfo.getFrequency()).setFmStatusInfo(deviceInfo.getFmStatusInfo()).setAuxPlay(deviceInfo.isAuxPlay()).setiD3MusicInfo(deviceInfo.getiD3MusicInfo()).setHealthSettingInfo(deviceInfo.getHealthSettingInfo()).setSportsInfo(deviceInfo.getSportsInfo()).setNetworkInfo(deviceInfo.getNetworkInfo()).setIrkMessage(deviceInfo.getIrkMessage());
        return deviceInfo2;
    }

    public boolean checkDevModeExist(byte b10) {
        if (b10 > 32) {
            return false;
        }
        byte bIntToByte = CHexConver.intToByte((int) Math.pow(2.0d, CHexConver.byteToInt(b10)));
        return (getFunctionMask() & bIntToByte) == bIntToByte;
    }

    public List<DefaultAlarmBell> getAlarmDefaultBells() {
        return this.alarmDefaultBells;
    }

    public byte getAlarmExpandFlag() {
        return this.alarmExpandFlag;
    }

    public AlarmListInfo getAlarmListInfo() {
        return this.alarmListInfo;
    }

    public int getAlarmVersion() {
        return this.alarmVersion;
    }

    public List<ChannelInfo> getChannelInfos() {
        return this.channelInfos;
    }

    public int getCluster() {
        return this.cluster;
    }

    public byte getCurrentDevIndex() {
        return this.currentDevIndex;
    }

    public VoiceMode getCurrentVoiceMode() {
        return this.currentVoiceMode;
    }

    public DevStorageInfo getDevStorageInfo() {
        return this.devStorageInfo;
    }

    public EqInfo getEqInfo() {
        return this.eqInfo;
    }

    public EqPresetInfo getEqPresetInfo() {
        return this.eqPresetInfo;
    }

    public ExpandFunction getExpandFunction() {
        return this.expandFunction;
    }

    public FmStatusInfo getFmStatusInfo() {
        return this.fmStatusInfo;
    }

    public float getFrequency() {
        return this.frequency;
    }

    public HealthSettingInfo getHealthSettingInfo() {
        return this.healthSettingInfo;
    }

    public IrkMessage getIrkMessage() {
        return this.irkMessage;
    }

    public LightControlInfo getLightControlInfo() {
        return this.lightControlInfo;
    }

    public MusicNameInfo getMusicNameInfo() {
        return this.musicNameInfo;
    }

    public MusicStatusInfo getMusicStatusInfo() {
        return this.musicStatusInfo;
    }

    public NetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    public int getPhoneStatus() {
        return this.phoneStatus;
    }

    public String getPlayFileFormat() {
        return this.playFileFormat;
    }

    public PlayModeInfo getPlayModeInfo() {
        return this.playModeInfo;
    }

    public EqInfo getSoundCardEqInfo() {
        return this.soundCardEqInfo;
    }

    public SportsInfo getSportsInfo() {
        return this.sportsInfo;
    }

    public List<VoiceMode> getVoiceModeList() {
        return this.voiceModeList;
    }

    public ID3MusicInfo getiD3MusicInfo() {
        return this.iD3MusicInfo;
    }

    public boolean isAuxEnable() {
        return checkDevModeExist((byte) 3);
    }

    public boolean isAuxPlay() {
        return this.isAuxPlay;
    }

    public boolean isBtEnable() {
        return getFunctionMask() == 0 || checkDevModeExist((byte) 0);
    }

    public boolean isDevMusicEnable() {
        return checkDevModeExist((byte) 1);
    }

    public boolean isFmEnable() {
        return checkDevModeExist((byte) 4);
    }

    public boolean isFmTxEnable() {
        return checkDevModeExist((byte) 6);
    }

    public boolean isLightEnable() {
        return checkDevModeExist((byte) 5);
    }

    @Override // com.jieli.jl_rcsp.model.response.TargetInfoResponse
    public boolean isMandatoryUpgrade() {
        return getMandatoryUpgradeFlag() == 1 || (isSupportReuseSpaceOTA() && getExpandMode() == 3);
    }

    public boolean isRTCEnable() {
        return checkDevModeExist((byte) 2);
    }

    public DeviceInfo setAlarmDefaultBells(List<DefaultAlarmBell> list) {
        this.alarmDefaultBells = list;
        return this;
    }

    public DeviceInfo setAlarmExpandFlag(byte b10) {
        this.alarmExpandFlag = b10;
        return this;
    }

    public DeviceInfo setAlarmListInfo(AlarmListInfo alarmListInfo) {
        this.alarmListInfo = alarmListInfo;
        return this;
    }

    public DeviceInfo setAlarmVersion(int i10) {
        this.alarmVersion = i10;
        return this;
    }

    public DeviceInfo setAuxPlay(boolean z10) {
        this.isAuxPlay = z10;
        return this;
    }

    public DeviceInfo setChannelInfos(List<ChannelInfo> list) {
        this.channelInfos = list;
        return this;
    }

    public DeviceInfo setCluster(int i10) {
        this.cluster = i10;
        return this;
    }

    public DeviceInfo setCurrentDevIndex(byte b10) {
        this.currentDevIndex = b10;
        return this;
    }

    public DeviceInfo setCurrentVoiceMode(VoiceMode voiceMode) {
        this.currentVoiceMode = voiceMode;
        return this;
    }

    public DeviceInfo setDevStorageInfo(DevStorageInfo devStorageInfo) {
        this.devStorageInfo = devStorageInfo;
        return this;
    }

    public DeviceInfo setEqInfo(EqInfo eqInfo) {
        this.eqInfo = eqInfo;
        return this;
    }

    public DeviceInfo setEqPresetInfo(EqPresetInfo eqPresetInfo) {
        this.eqPresetInfo = eqPresetInfo;
        return this;
    }

    public DeviceInfo setExpandFunction(ExpandFunction expandFunction) {
        this.expandFunction = expandFunction;
        return this;
    }

    public DeviceInfo setFmStatusInfo(FmStatusInfo fmStatusInfo) {
        this.fmStatusInfo = fmStatusInfo;
        return this;
    }

    public DeviceInfo setFrequency(float f10) {
        this.frequency = f10;
        return this;
    }

    public DeviceInfo setHealthSettingInfo(HealthSettingInfo healthSettingInfo) {
        this.healthSettingInfo = healthSettingInfo;
        return this;
    }

    public DeviceInfo setIrkMessage(IrkMessage irkMessage) {
        this.irkMessage = irkMessage;
        return this;
    }

    public DeviceInfo setLightControlInfo(LightControlInfo lightControlInfo) {
        this.lightControlInfo = lightControlInfo;
        return this;
    }

    public DeviceInfo setMusicNameInfo(MusicNameInfo musicNameInfo) {
        this.musicNameInfo = musicNameInfo;
        return this;
    }

    public DeviceInfo setMusicStatusInfo(MusicStatusInfo musicStatusInfo) {
        this.musicStatusInfo = musicStatusInfo;
        return this;
    }

    public DeviceInfo setNetworkInfo(NetworkInfo networkInfo) {
        this.networkInfo = networkInfo;
        return this;
    }

    public DeviceInfo setPhoneStatus(int i10) {
        this.phoneStatus = i10;
        return this;
    }

    public DeviceInfo setPlayFileFormat(String str) {
        this.playFileFormat = str;
        return this;
    }

    public DeviceInfo setPlayModeInfo(PlayModeInfo playModeInfo) {
        this.playModeInfo = playModeInfo;
        return this;
    }

    public DeviceInfo setSoundCardEqInfo(EqInfo eqInfo) {
        this.soundCardEqInfo = eqInfo;
        return this;
    }

    public DeviceInfo setSportsInfo(SportsInfo sportsInfo) {
        this.sportsInfo = sportsInfo;
        return this;
    }

    public DeviceInfo setVoiceModeList(List<VoiceMode> list) {
        this.voiceModeList = list;
        return this;
    }

    public DeviceInfo setiD3MusicInfo(ID3MusicInfo iD3MusicInfo) {
        this.iD3MusicInfo = iD3MusicInfo;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.response.TargetInfoResponse, com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "DeviceInfo{alarmListInfo=" + this.alarmListInfo + ", alarmDefaultBells=" + this.alarmDefaultBells + ", alarmVersion=" + this.alarmVersion + ", alarmExpandFlag=" + ((int) this.alarmExpandFlag) + ",\n musicNameInfo=" + this.musicNameInfo + ", musicStatusInfo=" + this.musicStatusInfo + ", playModeInfo=" + this.playModeInfo + ", isAuxPlay=" + this.isAuxPlay + ", playFileFormat='" + this.playFileFormat + "', cluster=" + this.cluster + ", currentDevIndex=" + ((int) this.currentDevIndex) + ",\n eqPresetInfo=" + this.eqPresetInfo + ", eqInfo=" + this.eqInfo + ", devStorageInfo=" + this.devStorageInfo + ",\n lightControlInfo=" + this.lightControlInfo + ",\n soundCardEqInfo=" + this.soundCardEqInfo + ",\n channelInfos=" + this.channelInfos + ", fmStatusInfo=" + this.fmStatusInfo + ", frequency=" + this.frequency + ",\n iD3MusicInfo=" + this.iD3MusicInfo + ",\n currentVoiceMode=" + this.currentVoiceMode + ", voiceModeList=" + this.voiceModeList + ",\n phoneStatus=" + this.phoneStatus + ", expandFunction=" + this.expandFunction + ",\n healthSettingInfo=" + this.healthSettingInfo + ",\n sportsInfo=" + this.sportsInfo + ",\n networkInfo=" + this.networkInfo + ",\n irkMessage=" + this.irkMessage + "} \n" + super.toString();
    }
}
