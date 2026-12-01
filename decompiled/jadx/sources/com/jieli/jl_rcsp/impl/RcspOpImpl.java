package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.baidu.p057b.C3582i;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.constant.RcspConstant;
import com.jieli.jl_rcsp.exception.ParseDataException;
import com.jieli.jl_rcsp.interfaces.bluetooth.CmdSnGenerator;
import com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy;
import com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.Option;
import com.jieli.jl_rcsp.model.ReceivedDataInfo;
import com.jieli.jl_rcsp.model.SendDataInfo;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.GetDevConfigureCmd;
import com.jieli.jl_rcsp.model.command.SettingsMtuCmd;
import com.jieli.jl_rcsp.model.command.status.GetTargetInfoCmd;
import com.jieli.jl_rcsp.model.command.sys.GetSysInfoCmd;
import com.jieli.jl_rcsp.model.command.sys.SetSysInfoCmd;
import com.jieli.jl_rcsp.model.command.sys.UpdateSysInfoCmd;
import com.jieli.jl_rcsp.model.command.watch.HealthSettingCmd;
import com.jieli.jl_rcsp.model.device.DeviceConfiguration;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.DeviceStatus;
import com.jieli.jl_rcsp.model.parameter.GetTargetInfoParam;
import com.jieli.jl_rcsp.model.parameter.SettingsMtuParam;
import com.jieli.jl_rcsp.model.parameter.UpdateSysInfoParam;
import com.jieli.jl_rcsp.model.response.SettingsMtuResponse;
import com.jieli.jl_rcsp.model.response.SysInfoResponse;
import com.jieli.jl_rcsp.model.response.TargetInfoResponse;
import com.jieli.jl_rcsp.tool.CommandHelper;
import com.jieli.jl_rcsp.tool.DataHandlerCache;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.tool.HealthDataParseHelper;
import com.jieli.jl_rcsp.tool.RcspEventHandler;
import com.jieli.jl_rcsp.tool.SnGenerator;
import com.jieli.jl_rcsp.tool.callback.RcspActionCallbackHandler;
import com.jieli.jl_rcsp.tool.callback.RcspCallbackManager;
import com.jieli.jl_rcsp.tool.callback.RcspEventListenerManager;
import com.jieli.jl_rcsp.tool.datahandles.DataHandler;
import com.jieli.jl_rcsp.tool.datahandles.OnRcspHandlerListener;
import com.jieli.jl_rcsp.tool.datahandles.ParseHelper;
import com.jieli.jl_rcsp.tool.datahandles.RcspDataHandler;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RcspOpImpl implements IBluetoothProxy, IRcspOp {
    private static final String TAG = "jl_rcsp";
    protected CmdSnGenerator mCmdSnGenerator;
    protected final Handler mHandler;
    private final HealthDataParseHelper mHealthDataParseHelper;
    protected final Option mOption;
    protected final RcspCallbackManager mRcspCallbackManager;
    protected final RcspEventHandler mRcspEventHandler;
    protected final RcspEventListenerManager mRcspEventListenerManager;
    protected final DeviceStatusManager mStatusManager;
    private BluetoothDevice mTargetDevice;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.jieli.jl_rcsp.impl.RcspOpImpl$1 */
    public class C110801<T> implements RcspCommandCallback<T> {

        /* JADX INFO: renamed from: a */
        public int f64987a = 0;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f64988b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RcspCommandCallback f64989c;

        public C110801(int i10, RcspCommandCallback rcspCommandCallback) {
            this.f64988b = i10;
            this.f64989c = rcspCommandCallback;
        }

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void m62506a(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i10, RcspCommandCallback rcspCommandCallback) {
            RcspOpImpl.this.sendCommandAsync(bluetoothDevice, commandBase, i10, rcspCommandCallback);
        }

        /* JADX WARN: Incorrect types in method signature: (Landroid/bluetooth/BluetoothDevice;TT;)V */
        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onCommandResponse(final BluetoothDevice bluetoothDevice, final CommandBase commandBase) {
            if (3 == commandBase.getStatus()) {
                int i10 = this.f64987a + 1;
                this.f64987a = i10;
                if (i10 < 3) {
                    Handler handler = RcspOpImpl.this.mHandler;
                    final int i11 = this.f64988b;
                    handler.postDelayed(new Runnable() { // from class: com.jieli.jl_rcsp.impl.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f65063a.m62506a(bluetoothDevice, commandBase, i11, this);
                        }
                    }, 500L);
                    return;
                }
            }
            this.f64987a = 0;
            RcspCommandCallback rcspCommandCallback = this.f64989c;
            if (rcspCommandCallback != null) {
                rcspCommandCallback.onCommandResponse(bluetoothDevice, commandBase);
            }
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            this.f64987a = 0;
            RcspCommandCallback rcspCommandCallback = this.f64989c;
            if (rcspCommandCallback != null) {
                rcspCommandCallback.onErrCode(bluetoothDevice, baseError);
            }
        }
    }

    public RcspOpImpl(Option option) {
        this.mHandler = new Handler(Looper.getMainLooper());
        if (option == null) {
            C3582i.m15514a("Option can not be null.");
            throw null;
        }
        this.mOption = option;
        JL_Log.m62984d("jl_rcsp", "init", RcspUtil.formatString("Lib Name : %s(%d), Option : %s. \nclazz: %s", RcspConstant.getLibVersionName(), Integer.valueOf(RcspConstant.getLibVersionCode()), option, this));
        this.mStatusManager = DeviceStatusManager.getInstance();
        this.mRcspCallbackManager = new RcspCallbackManager();
        RcspEventListenerManager rcspEventListenerManager = new RcspEventListenerManager();
        this.mRcspEventListenerManager = rcspEventListenerManager;
        this.mRcspEventHandler = new RcspEventHandler(this, rcspEventListenerManager);
        this.mHealthDataParseHelper = new HealthDataParseHelper(this, rcspEventListenerManager);
    }

    private void addDataHandlerInCache(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null && DataHandlerCache.getInstance().getDataHandler(bluetoothDevice) == null) {
            try {
                DataHandlerCache.getInstance().addDataHandler(bluetoothDevice, new RcspDataHandler(this, new OnRcspHandlerListener() { // from class: com.jieli.jl_rcsp.impl.RcspOpImpl.2
                    @Override // com.jieli.jl_rcsp.tool.datahandles.OnRcspHandlerListener
                    public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                        RcspOpImpl.this.mRcspCallbackManager.onRcspError(bluetoothDevice2, baseError);
                    }

                    @Override // com.jieli.jl_rcsp.tool.datahandles.OnRcspHandlerListener
                    public void onReceivedCommand(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                        if (bluetoothDevice2 == null || commandBase == null) {
                            RcspOpImpl.this.notifyRcspError(bluetoothDevice2, new BaseError(4097));
                            return;
                        }
                        JL_Log.m62992v("jl_rcsp", "onReceivedCommand", RcspUtil.formatString("device = %s, %s", RcspUtil.printBtDeviceInfo(bluetoothDevice2), commandBase));
                        if (RcspOpImpl.this.mOption.isMultiDevice() || RcspUtil.deviceEquals(bluetoothDevice2, RcspOpImpl.this.getTargetDevice()) || (!commandBase.isResponseCmd() && commandBase.getId() == 194 && commandBase.getId() == 162)) {
                            RcspOpImpl.this.handleReceiveDevRcspCmd(bluetoothDevice2, commandBase);
                        }
                    }
                }));
            } catch (NullPointerException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackRcspInit(BluetoothDevice bluetoothDevice, boolean z10) {
        JL_Log.m62990i("jl_rcsp", "callbackRcspInit", RcspUtil.formatString("device : %s ---> %s", RcspUtil.printBtDeviceInfo(bluetoothDevice), Boolean.valueOf(z10)));
        this.mRcspCallbackManager.onRcspInit(bluetoothDevice, z10);
    }

    private void checkDeviceConfigure(BluetoothDevice bluetoothDevice, final DeviceInfo deviceInfo) {
        if (bluetoothDevice == null || deviceInfo == null) {
            notifyRcspError(bluetoothDevice, new BaseError(8192));
            callbackRcspInit(bluetoothDevice, false);
        } else if (deviceInfo.isSupportDevConfigure()) {
            readDeviceConfiguration(bluetoothDevice, new OnRcspActionCallback<DeviceConfiguration>() { // from class: com.jieli.jl_rcsp.impl.RcspOpImpl.6
                @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    RcspOpImpl.this.updateSysTime(bluetoothDevice2, deviceInfo);
                }

                @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, DeviceConfiguration deviceConfiguration) {
                    JL_Log.m62984d("jl_rcsp", "checkDeviceConfigure", "onSuccess ---> device : " + bluetoothDevice2 + ", " + deviceConfiguration);
                    onError(bluetoothDevice2, new BaseError(0));
                }
            });
        } else {
            updateSysTime(bluetoothDevice, deviceInfo);
        }
    }

    private int getCmdSn(BluetoothDevice bluetoothDevice) {
        if (this.mCmdSnGenerator == null) {
            this.mCmdSnGenerator = new SnGenerator();
        }
        return this.mCmdSnGenerator.getRcspCmdSeq(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDeviceConnectedEvent(BluetoothDevice bluetoothDevice) {
        DeviceStatus deviceStatus = this.mStatusManager.getDeviceStatus(bluetoothDevice);
        DeviceInfo deviceInfo = deviceStatus == null ? null : deviceStatus.getDeviceInfo();
        if (deviceInfo == null) {
            syncDeviceInfoByConnected(bluetoothDevice);
            return;
        }
        if (!deviceInfo.isMandatoryUpgrade()) {
            checkDeviceConfigure(bluetoothDevice, deviceInfo);
            return;
        }
        deviceInfo.protocolMtu.setReceiveMtu(530);
        this.mStatusManager.updateDeviceMaxReceiveMtu(bluetoothDevice, 530);
        callbackRcspInit(bluetoothDevice, true);
        this.mRcspCallbackManager.onMandatoryUpgrade(bluetoothDevice);
    }

    private void handleDeviceConnection(BluetoothDevice bluetoothDevice, int i10) {
        this.mRcspCallbackManager.onConnectStateChange(bluetoothDevice, i10);
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            if (this.mTargetDevice == null) {
                setTargetDevice(bluetoothDevice);
            } else {
                addDataHandlerInCache(bluetoothDevice);
            }
            handleDeviceConnectedEvent(bluetoothDevice);
            return;
        }
        this.mStatusManager.removeDeviceStatus(bluetoothDevice);
        DataHandlerCache.getInstance().removeDataHandler(bluetoothDevice);
        if (RcspUtil.deviceEquals(this.mTargetDevice, bluetoothDevice)) {
            List<BluetoothDevice> deviceList = DataHandlerCache.getInstance().getDeviceList();
            if (deviceList.isEmpty()) {
                setTargetDevice(null);
            } else {
                setTargetDevice(deviceList.get(deviceList.size() - 1));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        int id2 = commandBase.getId();
        boolean z10 = commandBase.getType() == 2 || commandBase.getType() == 3;
        if (!Command.isValidCmd(id2)) {
            if (z10) {
                CommandBase commandBase2 = new CommandBase(id2, "unknownCommand");
                commandBase2.setOpCodeSn(commandBase.getOpCodeSn());
                commandBase2.setStatus(2);
                sendCommandResponse(bluetoothDevice, commandBase2, null);
                return;
            }
            return;
        }
        if (id2 == 9) {
            UpdateSysInfoParam updateSysInfoParam = (UpdateSysInfoParam) ((UpdateSysInfoCmd) commandBase).getParam();
            if (updateSysInfoParam == null) {
                return;
            } else {
                this.mRcspEventHandler.parseAttrMessage(bluetoothDevice, updateSysInfoParam.getFunction(), updateSysInfoParam.getAttrBeanList());
            }
        } else if (id2 == 165) {
            HealthSettingCmd.Param param = ((HealthSettingCmd) commandBase).getParam();
            if (param instanceof HealthSettingCmd.UpdateParam) {
                this.mRcspEventHandler.parseHealthSetting(bluetoothDevice, ((HealthSettingCmd.UpdateParam) param).getList());
            }
        } else if (id2 == 209) {
            SettingsMtuCmd settingsMtuCmd = (SettingsMtuCmd) commandBase;
            SettingsMtuParam settingsMtuParam = (SettingsMtuParam) settingsMtuCmd.getParam();
            if (settingsMtuParam != null) {
                int mtu = settingsMtuParam.getMtu();
                DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
                if (deviceInfo != null) {
                    deviceInfo.protocolMtu.setReceiveMtu(mtu);
                }
                this.mStatusManager.updateDeviceMaxReceiveMtu(bluetoothDevice, mtu);
                settingsMtuCmd.setResponse(new SettingsMtuResponse(mtu));
            }
            settingsMtuCmd.setStatus(0);
            sendCommandResponse(bluetoothDevice, settingsMtuCmd, null);
        }
        this.mRcspCallbackManager.onRcspCommand(bluetoothDevice, commandBase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReceiveDevRcspCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (bluetoothDevice == null || commandBase == null) {
            return;
        }
        if (1 == commandBase.getId()) {
            this.mRcspCallbackManager.onRcspDataCmd(bluetoothDevice, commandBase);
            return;
        }
        if (commandBase.isResponseCmd()) {
            handleRcspResponse(bluetoothDevice, commandBase);
        } else {
            handleRcspCommand(bluetoothDevice, commandBase);
        }
        this.mHealthDataParseHelper.receiveCmdFromDevice(bluetoothDevice, commandBase);
    }

    private <T extends CommandBase> void notifyErrorEvent(final BluetoothDevice bluetoothDevice, final RcspCommandCallback<T> rcspCommandCallback, final BaseError baseError) {
        if (baseError == null) {
            return;
        }
        if (rcspCommandCallback == null) {
            notifyRcspError(bluetoothDevice, baseError);
        } else {
            JL_Log.m62987e("jl_rcsp", "notifyErrorEvent", RcspUtil.formatString("device : %s ---> %s", RcspUtil.printBtDeviceInfo(bluetoothDevice), baseError));
            this.mHandler.post(new Runnable() { // from class: com.jieli.jl_rcsp.impl.n
                @Override // java.lang.Runnable
                public final void run() {
                    rcspCommandCallback.onErrCode(bluetoothDevice, baseError);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRcspError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        JL_Log.m62987e("jl_rcsp", "notifyRcspError", RcspUtil.formatString("device : %s ---> %s", RcspUtil.printBtDeviceInfo(bluetoothDevice), baseError));
        this.mRcspCallbackManager.onRcspError(bluetoothDevice, baseError);
    }

    private void readDeviceConfiguration(final BluetoothDevice bluetoothDevice, OnRcspActionCallback<DeviceConfiguration> onRcspActionCallback) {
        DeviceConfiguration deviceConfigure = this.mStatusManager.getDeviceConfigure(bluetoothDevice);
        if (deviceConfigure != null) {
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onSuccess(bluetoothDevice, deviceConfigure);
                return;
            }
            return;
        }
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            RcspUtil.callbackRcspError("jl_rcsp", "readDeviceConfiguration", onRcspActionCallback, bluetoothDevice, new BaseError(8192));
        } else if (deviceInfo.isSupportDevConfigure()) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetDevConfigureCmd(), new RcspActionCallbackHandler("jl_rcsp", "readDeviceConfiguration", onRcspActionCallback, new RcspActionCallbackHandler.IResultParser<DeviceConfiguration, GetDevConfigureCmd>() { // from class: com.jieli.jl_rcsp.impl.RcspOpImpl.4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.tool.callback.RcspActionCallbackHandler.IResultParser
                public DeviceConfiguration parseResult(GetDevConfigureCmd getDevConfigureCmd) throws ParseDataException {
                    GetDevConfigureCmd.Response response = (GetDevConfigureCmd.Response) getDevConfigureCmd.getResponse();
                    if (response == null) {
                        throw new ParseDataException(3, "Response is null.");
                    }
                    DeviceConfiguration deviceConfiguration = response.getDeviceConfiguration();
                    RcspOpImpl.this.mStatusManager.updateDeviceConfigure(bluetoothDevice, deviceConfiguration);
                    return deviceConfiguration;
                }

                @Override // com.jieli.jl_rcsp.tool.callback.RcspActionCallbackHandler.IResultParser
                public int hasResultCode(GetDevConfigureCmd getDevConfigureCmd) {
                    return 0;
                }
            }));
        } else {
            RcspUtil.callbackRcspError("jl_rcsp", "readDeviceConfiguration", onRcspActionCallback, bluetoothDevice, new BaseError(4353));
        }
    }

    private void setTargetDevice(BluetoothDevice bluetoothDevice) {
        if (!RcspUtil.deviceEquals(this.mTargetDevice, bluetoothDevice)) {
            boolean z10 = this.mTargetDevice != null;
            this.mTargetDevice = bluetoothDevice;
            if (z10 && bluetoothDevice != null) {
                this.mRcspCallbackManager.onSwitchConnectedDevice(bluetoothDevice);
            }
        }
        addDataHandlerInCache(bluetoothDevice);
    }

    private void syncDeviceInfo(final BluetoothDevice bluetoothDevice, OnRcspActionCallback<TargetInfoResponse> onRcspActionCallback) {
        JL_Log.m62984d("jl_rcsp", "syncDeviceInfo", "device : " + RcspUtil.printBtDeviceInfo(bluetoothDevice));
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetDeviceInfoCmdForAll(), new RcspActionCallbackHandler("jl_rcsp", "syncDeviceInfo", onRcspActionCallback, new RcspActionCallbackHandler.IResultParser<TargetInfoResponse, GetTargetInfoCmd>() { // from class: com.jieli.jl_rcsp.impl.RcspOpImpl.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.tool.callback.RcspActionCallbackHandler.IResultParser
            public TargetInfoResponse parseResult(GetTargetInfoCmd getTargetInfoCmd) throws ParseDataException {
                TargetInfoResponse targetInfoResponse = (TargetInfoResponse) getTargetInfoCmd.getResponse();
                if (targetInfoResponse == null) {
                    throw new ParseDataException(3, "Response is null.");
                }
                RcspOpImpl.this.mStatusManager.updateDeviceTargetInfo(bluetoothDevice, targetInfoResponse);
                return targetInfoResponse;
            }

            @Override // com.jieli.jl_rcsp.tool.callback.RcspActionCallbackHandler.IResultParser
            public int hasResultCode(GetTargetInfoCmd getTargetInfoCmd) {
                return 0;
            }
        }));
    }

    private void syncDeviceInfoByConnected(BluetoothDevice bluetoothDevice) {
        syncDeviceInfo(bluetoothDevice, new OnRcspActionCallback<TargetInfoResponse>() { // from class: com.jieli.jl_rcsp.impl.RcspOpImpl.5
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                RcspOpImpl.this.notifyRcspError(bluetoothDevice2, baseError);
                RcspOpImpl.this.callbackRcspInit(bluetoothDevice2, false);
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, TargetInfoResponse targetInfoResponse) {
                RcspOpImpl.this.handleDeviceConnectedEvent(bluetoothDevice2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSysTime(BluetoothDevice bluetoothDevice, DeviceInfo deviceInfo) {
        if (bluetoothDevice == null || deviceInfo == null) {
            notifyRcspError(bluetoothDevice, new BaseError(8192));
            callbackRcspInit(bluetoothDevice, false);
        } else if (deviceInfo.isRTCEnable()) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSyncTimeCmd(Calendar.getInstance()), new RcspActionCallbackHandler("jl_rcsp", "updateSysTime", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.RcspOpImpl.7
                @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    RcspOpImpl.this.callbackRcspInit(bluetoothDevice2, true);
                }

                @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                    JL_Log.m62984d("jl_rcsp", "updateSysTime", "onSuccess ---> device : " + bluetoothDevice2);
                    onError(bluetoothDevice2, new BaseError(0));
                }
            }, new RcspActionCallbackHandler.IResultParser<Boolean, SetSysInfoCmd>() { // from class: com.jieli.jl_rcsp.impl.RcspOpImpl.8
                @Override // com.jieli.jl_rcsp.tool.callback.RcspActionCallbackHandler.IResultParser
                public int hasResultCode(SetSysInfoCmd setSysInfoCmd) {
                    return 0;
                }

                @Override // com.jieli.jl_rcsp.tool.callback.RcspActionCallbackHandler.IResultParser
                public Boolean parseResult(SetSysInfoCmd setSysInfoCmd) throws ParseDataException {
                    return Boolean.TRUE;
                }
            }));
        } else {
            callbackRcspInit(bluetoothDevice, true);
        }
    }

    public DeviceInfo getDeviceInfo() {
        return getDeviceInfo(this.mTargetDevice);
    }

    public BluetoothDevice getTargetDevice() {
        return this.mTargetDevice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handleRcspResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        TargetInfoResponse targetInfoResponse;
        SettingsMtuResponse settingsMtuResponse;
        if (commandBase.getStatus() != 0) {
            return;
        }
        int id2 = commandBase.getId();
        if (id2 == 3) {
            GetTargetInfoCmd getTargetInfoCmd = (GetTargetInfoCmd) commandBase;
            GetTargetInfoParam getTargetInfoParam = (GetTargetInfoParam) getTargetInfoCmd.getParam();
            if (getTargetInfoParam == null || getTargetInfoParam.getMask() != -1 || (targetInfoResponse = (TargetInfoResponse) getTargetInfoCmd.getResponse()) == null) {
                return;
            }
            this.mStatusManager.updateDeviceTargetInfo(bluetoothDevice, targetInfoResponse);
            return;
        }
        if (id2 == 7) {
            SysInfoResponse sysInfoResponse = (SysInfoResponse) ((GetSysInfoCmd) commandBase).getResponse();
            this.mRcspEventHandler.parseAttrMessage(bluetoothDevice, sysInfoResponse.getFunction(), sysInfoResponse.getAttrs());
            return;
        }
        if (id2 == 165) {
            HealthSettingCmd.Response response = ((HealthSettingCmd) commandBase).getResponse();
            if (response instanceof HealthSettingCmd.GetResponse) {
                this.mRcspEventHandler.parseHealthSetting(bluetoothDevice, ((HealthSettingCmd.GetResponse) response).getList());
                return;
            }
            return;
        }
        if (id2 == 209 && (settingsMtuResponse = (SettingsMtuResponse) ((SettingsMtuCmd) commandBase).getResponse()) != null) {
            DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
            if (deviceInfo != null) {
                deviceInfo.protocolMtu.setReceiveMtu(settingsMtuResponse.getRealMtu());
            }
            this.mStatusManager.updateDeviceMaxReceiveMtu(bluetoothDevice, settingsMtuResponse.getRealMtu());
        }
    }

    public boolean isRcspInit() {
        return getDeviceInfo() != null;
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy
    public void notifyBtDeviceConnection(BluetoothDevice bluetoothDevice, int i10) {
        JL_Log.m62984d("jl_rcsp", "notifyBtDeviceConnection", RcspUtil.formatString("device = %s, status = %d", RcspUtil.printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i10)));
        handleDeviceConnection(bluetoothDevice, i10);
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy
    public void notifyReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        JL_Log.m62984d("jl_rcsp", "notifyReceiveDeviceData", RcspUtil.formatString("device = %s, data = [%s]", RcspUtil.printBtDeviceInfo(bluetoothDevice), CHexConver.byte2HexStr(bArr)));
        if (bluetoothDevice == null || bArr == null) {
            notifyRcspError(bluetoothDevice, new BaseError(4097));
            return;
        }
        if (!this.mOption.isMultiDevice() && !RcspUtil.deviceEquals(bluetoothDevice, getTargetDevice())) {
            notifyRcspError(bluetoothDevice, new BaseError(8193));
            return;
        }
        DataHandler dataHandler = DataHandlerCache.getInstance().getDataHandler(bluetoothDevice);
        if (dataHandler != null) {
            dataHandler.addRecvData(new ReceivedDataInfo(bluetoothDevice, bArr));
        } else {
            JL_Log.m62994w("jl_rcsp", "notifyReceiveDeviceData", "No Data Handler.");
            notifyRcspError(bluetoothDevice, new BaseError(8192));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public void registerOnRcspCallback(OnRcspCallback onRcspCallback) {
        DeviceInfo deviceInfo;
        this.mRcspCallbackManager.registerCallback(onRcspCallback);
        BluetoothDevice targetDevice = getTargetDevice();
        if (targetDevice == null || (deviceInfo = this.mStatusManager.getDeviceInfo(targetDevice)) == null || !deviceInfo.isMandatoryUpgrade()) {
            return;
        }
        onRcspCallback.onRcspInit(targetDevice, true);
        onRcspCallback.onMandatoryUpgrade(targetDevice);
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public void registerOnRcspEventListener(OnRcspEventListener onRcspEventListener) {
        this.mRcspEventListenerManager.registerCallback(onRcspEventListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public void release() {
        JL_Log.m62990i("jl_rcsp", "release", "clazz : " + this);
        setTargetDevice(null);
        CmdSnGenerator cmdSnGenerator = this.mCmdSnGenerator;
        if (cmdSnGenerator != null) {
            if (cmdSnGenerator instanceof SnGenerator) {
                ((SnGenerator) cmdSnGenerator).destroy();
            }
            this.mCmdSnGenerator = null;
        }
        this.mRcspCallbackManager.release();
        this.mRcspEventListenerManager.release();
        this.mStatusManager.release();
        DataHandlerCache.getInstance().destroy();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public <T extends CommandBase> void sendCommandAsync(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i10, RcspCommandCallback<T> rcspCommandCallback) {
        if (bluetoothDevice == null || commandBase == null) {
            notifyErrorEvent(bluetoothDevice, rcspCommandCallback, new BaseError(4097));
            return;
        }
        DataHandler dataHandler = DataHandlerCache.getInstance().getDataHandler(bluetoothDevice);
        if (!isDeviceConnected(bluetoothDevice) || dataHandler == null) {
            notifyErrorEvent(bluetoothDevice, rcspCommandCallback, new BaseError(8192).setOpCode(commandBase.getId()).setSn(commandBase.getOpCodeSn()));
            return;
        }
        commandBase.setOpCodeSn(getCmdSn(bluetoothDevice));
        if (ParseHelper.convert2BasePacket(commandBase, 1) == null) {
            notifyErrorEvent(bluetoothDevice, rcspCommandCallback, new BaseError(12289).setOpCode(commandBase.getId()).setSn(commandBase.getOpCodeSn()));
            return;
        }
        CommandHelper.getInstance().putCommandBase(bluetoothDevice, commandBase);
        SendDataInfo sendDataInfo = new SendDataInfo(bluetoothDevice, 1, commandBase, i10, rcspCommandCallback);
        this.mRcspCallbackManager.onPutDataToDataHandler(bluetoothDevice, sendDataInfo.getSendData());
        dataHandler.addSendData(sendDataInfo);
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public <T extends CommandBase> void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback<T> rcspCommandCallback) {
        if (commandBase == null) {
            notifyErrorEvent(bluetoothDevice, rcspCommandCallback, new BaseError(4097));
            return;
        }
        DataHandler dataHandler = DataHandlerCache.getInstance().getDataHandler(bluetoothDevice);
        if (!isDeviceConnected(bluetoothDevice) || dataHandler == null) {
            notifyErrorEvent(bluetoothDevice, rcspCommandCallback, new BaseError(8192).setOpCode(commandBase.getId()).setSn(commandBase.getOpCodeSn()));
        } else if (ParseHelper.convert2BasePacket(commandBase, 0) == null) {
            notifyErrorEvent(bluetoothDevice, rcspCommandCallback, new BaseError(12289).setOpCode(commandBase.getId()).setSn(commandBase.getOpCodeSn()));
        } else {
            dataHandler.addSendData(new SendDataInfo(bluetoothDevice, 0, commandBase, this.mOption.getCmdTimeout(), rcspCommandCallback));
        }
    }

    public <T extends CommandBase> void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback<T> rcspCommandCallback) {
        sendRcspCommand(bluetoothDevice, commandBase, this.mOption.getCmdTimeout(), rcspCommandCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy
    public void setCmdSnGenerator(CmdSnGenerator cmdSnGenerator) {
        this.mCmdSnGenerator = cmdSnGenerator;
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public void switchConnectedDevice(BluetoothDevice bluetoothDevice) {
        List<BluetoothDevice> deviceList = DataHandlerCache.getInstance().getDeviceList();
        if (bluetoothDevice == null || !deviceList.contains(bluetoothDevice) || RcspUtil.deviceEquals(this.mTargetDevice, bluetoothDevice)) {
            return;
        }
        setTargetDevice(bluetoothDevice);
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public void unregisterOnRcspCallback(OnRcspCallback onRcspCallback) {
        this.mRcspCallbackManager.unregisterCallback(onRcspCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public void unregisterOnRcspEventListener(OnRcspEventListener onRcspEventListener) {
        this.mRcspEventListenerManager.unregisterCallback(onRcspEventListener);
    }

    public DeviceInfo getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.mStatusManager.getDeviceInfo(bluetoothDevice);
    }

    public <T extends CommandBase> void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i10, RcspCommandCallback<T> rcspCommandCallback) {
        sendCommandAsync(bluetoothDevice, commandBase, i10, new C110801(i10, rcspCommandCallback));
    }

    public RcspOpImpl() {
        this(Option.createOption());
    }
}
