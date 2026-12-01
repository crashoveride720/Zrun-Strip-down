package com.jieli.jl_bt_ota.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.constant.JL_Constant;
import com.jieli.jl_bt_ota.constant.StateCode;
import com.jieli.jl_bt_ota.impl.p255bt.BluetoothAssistant;
import com.jieli.jl_bt_ota.interfaces.BtEventCallback;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.interfaces.IUpgradeManager;
import com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager;
import com.jieli.jl_bt_ota.interfaces.p256bt.IBtProxy;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBleSendDataCallback;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBtBleListener;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBtListener;
import com.jieli.jl_bt_ota.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.FileOffset;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.ReConnectDevMsg;
import com.jieli.jl_bt_ota.model.ReconnectParam;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.ble.BleCharacteristic;
import com.jieli.jl_bt_ota.model.ble.BleSendParam;
import com.jieli.jl_bt_ota.model.command.EnterUpdateModeCmd;
import com.jieli.jl_bt_ota.model.command.ExitUpdateModeCmd;
import com.jieli.jl_bt_ota.model.command.FirmwareUpdateBlockCmd;
import com.jieli.jl_bt_ota.model.command.NotifyUpdateContentSizeCmd;
import com.jieli.jl_bt_ota.model.command.SettingsMtuCmd;
import com.jieli.jl_bt_ota.model.parameter.FirmwareUpdateBlockParam;
import com.jieli.jl_bt_ota.model.parameter.FirmwareUpdateBlockResponseParam;
import com.jieli.jl_bt_ota.model.parameter.NotifyUpdateContentSizeParam;
import com.jieli.jl_bt_ota.model.parameter.SettingsMtuParam;
import com.jieli.jl_bt_ota.model.response.EnterUpdateModeResponse;
import com.jieli.jl_bt_ota.model.response.SettingsMtuResponse;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;
import com.jieli.jl_bt_ota.thread.OtaDataCache;
import com.jieli.jl_bt_ota.tool.DeviceReConnectManager;
import com.jieli.jl_bt_ota.tool.RcspOTA;
import com.jieli.jl_bt_ota.tool.callback.BtEventCallbackHelper;
import com.jieli.jl_bt_ota.tool.configure.OtaConfigureHelper;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_bt_ota.util.UuidUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BluetoothOTAManager implements IBluetoothManager, IUpgradeManager {
    public static long FILE_CACHE_DATA_LIMIT = 2097152;
    public static boolean IS_SUPPORT_NEW_RECONNECT_WAY = true;

    /* JADX INFO: renamed from: a */
    private static final long f64426a = 6000;

    /* JADX INFO: renamed from: b */
    private static final long f64427b = 1000;

    /* JADX INFO: renamed from: c */
    private static final long f64428c = 5000;

    /* JADX INFO: renamed from: d */
    private static final int f64429d = 4660;

    /* JADX INFO: renamed from: e */
    private static final int f64430e = 4661;

    /* JADX INFO: renamed from: f */
    private static final int f64431f = 4662;

    /* JADX INFO: renamed from: g */
    private static final int f64432g = 4663;

    /* JADX INFO: renamed from: h */
    private static final int f64433h = 4664;

    /* JADX INFO: renamed from: i */
    private static final int f64434i = 4665;

    /* JADX INFO: renamed from: j */
    private static final int f64435j = 4672;

    /* JADX INFO: renamed from: k */
    private static final int f64436k = 4673;

    /* JADX INFO: renamed from: l */
    private static final int f64437l = 4674;

    /* JADX INFO: renamed from: m */
    private static final int f64438m = 1;

    /* JADX INFO: renamed from: n */
    private static final int f64439n = 2;

    /* JADX INFO: renamed from: A */
    private long f64440A;

    /* JADX INFO: renamed from: B */
    private int f64441B;

    /* JADX INFO: renamed from: C */
    private int f64442C;

    /* JADX INFO: renamed from: D */
    private final OtaConfigureHelper f64443D;

    /* JADX INFO: renamed from: E */
    private ReconnectParam f64444E;

    /* JADX INFO: renamed from: F */
    private final Handler f64445F;

    /* JADX INFO: renamed from: G */
    private final OnBtBleListener f64446G;

    /* JADX INFO: renamed from: H */
    private final OnBtAssistantCallback f64447H;

    /* JADX INFO: renamed from: I */
    private final OnRcspCallback f64448I;
    protected final String TAG;
    protected final Context context;

    /* JADX INFO: renamed from: o */
    private final RcspOpImpl f64449o;

    /* JADX INFO: renamed from: p */
    private final RcspOTA f64450p;

    /* JADX INFO: renamed from: q */
    private final BluetoothAssistant f64451q;

    /* JADX INFO: renamed from: r */
    private final DeviceReConnectManager f64452r;

    /* JADX INFO: renamed from: s */
    private final BtEventCallbackHelper f64453s;

    /* JADX INFO: renamed from: t */
    private final Map<String, Integer> f64454t;

    /* JADX INFO: renamed from: u */
    private final OtaDataCache f64455u;

    /* JADX INFO: renamed from: v */
    private OnBtListener f64456v;

    /* JADX INFO: renamed from: w */
    private IUpgradeCallback f64457w;

    /* JADX INFO: renamed from: x */
    private volatile boolean f64458x;

    /* JADX INFO: renamed from: y */
    private long f64459y;

    /* JADX INFO: renamed from: z */
    private long f64460z;

    public BluetoothOTAManager(Context context) {
        String simpleName = getClass().getSimpleName();
        this.TAG = simpleName;
        this.f64454t = new HashMap();
        this.f64458x = false;
        this.f64459y = 20000L;
        this.f64460z = 0L;
        this.f64440A = 0L;
        this.f64441B = 0;
        this.f64442C = 0;
        this.f64445F = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i10 = message.what;
                if (i10 == BluetoothOTAManager.f64433h) {
                    Object obj = message.obj;
                    if (!(obj instanceof BluetoothDevice)) {
                        return false;
                    }
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                    JL_Log.m62338i(BluetoothOTAManager.this.TAG, "WAIT_EDR_DISCONNECT", "sppDevice :" + BluetoothOTAManager.this.printBtDeviceInfo(bluetoothDevice));
                    BluetoothOTAManager.this.m61978d(bluetoothDevice);
                } else if (i10 != BluetoothOTAManager.f64434i) {
                    switch (i10) {
                        case BluetoothOTAManager.f64429d /* 4660 */:
                            BluetoothOTAManager.this.m61947a("RECEIVE_CMD_TIMEOUT", OTAError.buildError(ErrorCode.SUB_ERR_WAITING_COMMAND_TIMEOUT));
                            break;
                        case BluetoothOTAManager.f64430e /* 4661 */:
                            Object obj2 = message.obj;
                            if (!(obj2 instanceof BluetoothDevice)) {
                                return false;
                            }
                            BluetoothDevice bluetoothDevice2 = (BluetoothDevice) obj2;
                            JL_Log.m62338i(BluetoothOTAManager.this.TAG, "CHANGE_BLE_MTU_TIMEOUT", "device : " + BluetoothOTAManager.this.printBtDeviceInfo(bluetoothDevice2));
                            BluetoothOTAManager.this.m61992g(bluetoothDevice2);
                            break;
                            break;
                        case BluetoothOTAManager.f64431f /* 4662 */:
                            boolean zIsOTA = BluetoothOTAManager.this.isOTA();
                            BluetoothDevice targetDevice = BluetoothOTAManager.this.getTargetDevice();
                            boolean zM61990f = BluetoothOTAManager.this.m61990f(targetDevice);
                            boolean zIsWaitingForUpdate = BluetoothOTAManager.this.f64452r.isWaitingForUpdate();
                            ReconnectParam reconnectParam = BluetoothOTAManager.this.f64444E;
                            BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                            JL_Log.m62338i(bluetoothOTAManager.TAG, "OTA_RECONNECT_DEVICE", CommonUtil.formatString("device : %s, isOTA = %s, isWaitingForUpdate = %s, isConnectedDevice = %s\n %s", bluetoothOTAManager.printBtDeviceInfo(targetDevice), Boolean.valueOf(zIsOTA), Boolean.valueOf(zIsWaitingForUpdate), Boolean.valueOf(zM61990f), reconnectParam));
                            if (zIsOTA && zIsWaitingForUpdate) {
                                if (zM61990f || reconnectParam == null) {
                                    JL_Log.m62342w(BluetoothOTAManager.this.TAG, "OTA_RECONNECT_DEVICE", "Is the implementation of getConnectedDevice() incorrect?");
                                } else {
                                    BluetoothOTAManager bluetoothOTAManager2 = BluetoothOTAManager.this;
                                    bluetoothOTAManager2.m61949a(bluetoothOTAManager2.f64452r.getReconnectAddress(), reconnectParam.getFlag() == 1);
                                    boolean zIsUseReconnect = BluetoothOTAManager.this.getBluetoothOption().isUseReconnect();
                                    BluetoothOTAManager bluetoothOTAManager3 = BluetoothOTAManager.this;
                                    if (zIsUseReconnect) {
                                        bluetoothOTAManager3.f64445F.removeMessages(BluetoothOTAManager.f64436k);
                                        BluetoothOTAManager.this.f64445F.sendEmptyMessageDelayed(BluetoothOTAManager.f64436k, DeviceReConnectManager.RECONNECT_TIMEOUT);
                                    } else {
                                        bluetoothOTAManager3.f64452r.startReconnectTask();
                                    }
                                    BluetoothOTAManager.this.m61945a((ReconnectParam) null);
                                }
                            }
                            break;
                        default:
                            switch (i10) {
                                case BluetoothOTAManager.f64435j /* 4672 */:
                                    JL_Log.m62334d(BluetoothOTAManager.this.TAG, "CALLBACK_OTA_FINISH", "---->");
                                    BluetoothOTAManager.this.m61970c();
                                    break;
                                case BluetoothOTAManager.f64436k /* 4673 */:
                                    BluetoothOTAManager.this.m61947a("OTA_RECONNECT_DEVICE_TIMEOUT", OTAError.buildError(ErrorCode.SUB_ERR_RECONNECT_TIMEOUT));
                                    break;
                                case BluetoothOTAManager.f64437l /* 4674 */:
                                    Object obj3 = message.obj;
                                    if (!(obj3 instanceof BluetoothDevice)) {
                                        return false;
                                    }
                                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) obj3;
                                    JL_Log.m62334d(BluetoothOTAManager.this.TAG, "DISCONNECT_DEVICE_TIMEOUT", "device : " + bluetoothDevice3);
                                    BluetoothOTAManager.this.onBtDeviceConnection(bluetoothDevice3, 0);
                                    break;
                                    break;
                            }
                            break;
                    }
                } else {
                    JL_Log.m62338i(BluetoothOTAManager.this.TAG, "WAIT_DEVICE_DISCONNECT", "----> " + BluetoothOTAManager.this.f64444E);
                    BluetoothOTAManager bluetoothOTAManager4 = BluetoothOTAManager.this;
                    bluetoothOTAManager4.m61926a(bluetoothOTAManager4.getTargetDevice(), BluetoothOTAManager.this.f64444E);
                }
                return true;
            }
        });
        OnBtBleListener onBtBleListener = new OnBtBleListener() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.15
            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtBleListener
            public void onBleConnection(BluetoothDevice bluetoothDevice, int i10) {
                if (BluetoothOTAManager.this.getBluetoothOption().isAutoConnectBle()) {
                    BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                    bluetoothOTAManager.onBtDeviceConnection(bluetoothDevice, bluetoothOTAManager.m61915a(i10));
                }
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                byte[] value;
                if (!BluetoothOTAManager.this.getBluetoothOption().isAutoConnectBle() || bluetoothGatt == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                if (!BluetoothUtil.deviceEquals(device, BluetoothOTAManager.this.getTargetDevice()) || (value = bluetoothGattCharacteristic.getValue()) == null || value.length == 0) {
                    return;
                }
                BluetoothOTAManager.this.onReceiveDeviceData(device, value);
            }
        };
        this.f64446G = onBtBleListener;
        OnBtAssistantCallback onBtAssistantCallback = new OnBtAssistantCallback() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.16
            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothOTAManager.this.f64453s.onA2dpStatus(bluetoothDevice, i10);
                BluetoothOTAManager.this.m61925a(bluetoothDevice, 2, i10);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onAdapterStatus(boolean z10, boolean z11) {
                BluetoothOTAManager.this.f64453s.onAdapterStatus(z10, z11);
                if (z10) {
                    return;
                }
                BluetoothOTAManager.this.m61947a("onAdapterStatus", OTAError.buildError(4099));
                BluetoothDevice targetDevice = BluetoothOTAManager.this.getTargetDevice();
                if (targetDevice != null) {
                    BluetoothOTAManager.this.m61956b(targetDevice, 0);
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                BluetoothOTAManager.this.f64453s.onDiscovery(bluetoothDevice, bleScanMessage);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onDiscoveryStatus(boolean z10, boolean z11) {
                BluetoothOTAManager.this.f64453s.onDiscoveryStatus(z10, z11);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onHfpStatus(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothOTAManager.this.f64453s.onHfpStatus(bluetoothDevice, i10);
                BluetoothOTAManager.this.m61925a(bluetoothDevice, 1, i10);
            }
        };
        this.f64447H = onBtAssistantCallback;
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.17
            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i10) {
                if (i10 != 1) {
                    BluetoothOTAManager.this.m61956b(bluetoothDevice, i10);
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.OnRcspCallback
            public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
                BluetoothOTAManager.this.f64453s.onMandatoryUpgrade(bluetoothDevice);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                BluetoothOTAManager.this.f64453s.onReceiveCommand(bluetoothDevice, commandBase);
                if (bluetoothDevice == null || commandBase == null) {
                    return;
                }
                boolean zIsResponseCmd = commandBase.isResponseCmd();
                BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                if (zIsResponseCmd) {
                    bluetoothOTAManager.m61958b(bluetoothDevice, commandBase);
                } else {
                    bluetoothOTAManager.m61927a(bluetoothDevice, commandBase);
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.OnRcspCallback
            public void onRcspError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                BluetoothOTAManager.this.f64453s.onError(baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.OnRcspCallback
            public void onRcspInit(BluetoothDevice bluetoothDevice, boolean z10) {
                BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                if (z10) {
                    bluetoothOTAManager.m61956b(bluetoothDevice, 1);
                } else {
                    bluetoothOTAManager.m62000i(bluetoothDevice);
                }
            }
        };
        this.f64448I = onRcspCallback;
        this.context = (Context) CommonUtil.checkNotNull(context, "Context can not be null.");
        this.f64443D = new OtaConfigureHelper(context);
        if (!BluetoothAssistant.isInit()) {
            BluetoothAssistant.init(context);
        }
        BluetoothAssistant bluetoothAssistant = BluetoothAssistant.getInstance();
        this.f64451q = bluetoothAssistant;
        RcspOpImpl rcspOpImpl = new RcspOpImpl(context, new IBtProxy() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.2
            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtProxy
            public void setOnBtListener(OnBtListener onBtListener) {
                BluetoothOTAManager.this.f64456v = onBtListener;
            }

            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBtProxy
            public boolean writeData(BluetoothDevice bluetoothDevice, byte[] bArr) {
                return BluetoothOTAManager.this.m61967b(bluetoothDevice, bArr);
            }
        });
        this.f64449o = rcspOpImpl;
        JL_Log.m62338i(simpleName, "init", CommonUtil.formatString("Lib version name = %s(%d)", JL_Constant.getLibVersionName(), Integer.valueOf(JL_Constant.getLibVersionCode())));
        this.f64450p = new RcspOTA(rcspOpImpl);
        this.f64453s = new BtEventCallbackHelper();
        this.f64455u = new OtaDataCache();
        this.f64452r = new DeviceReConnectManager(context, this);
        bluetoothAssistant.addOnBtAssistantCallback(onBtAssistantCallback);
        bluetoothAssistant.addOnBtBleListener(onBtBleListener);
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m61927a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        BaseError baseErrorBuildError;
        if (bluetoothDevice == null || commandBase == null) {
            return;
        }
        int i10 = 0;
        boolean z10 = commandBase.getType() == 2 || commandBase.getType() == 3;
        int id2 = commandBase.getId();
        if (id2 == 194) {
            boolean zIsOTA = isOTA();
            boolean zHasMessages = this.f64445F.hasMessages(f64432g);
            JL_Log.m62334d(this.TAG, "Receive C2 Command", "0xC2 : isOTA = " + zIsOTA + ", hasStopAdvNotify = " + zHasMessages);
            if (!zIsOTA || zHasMessages) {
                return;
            }
            this.f64445F.sendEmptyMessageDelayed(f64432g, f64428c);
            this.f64450p.stopADVInfo(null);
            return;
        }
        if (id2 == 209) {
            SettingsMtuCmd settingsMtuCmd = (SettingsMtuCmd) commandBase;
            SettingsMtuParam settingsMtuParam = (SettingsMtuParam) settingsMtuCmd.getParam();
            if (settingsMtuParam == null) {
                JL_Log.m62334d(this.TAG, "Receive D1 command", "0xD1 : command is error.");
                if (z10) {
                    settingsMtuCmd.setStatus(1);
                    this.f64450p.sendCommandResponse(settingsMtuCmd);
                    return;
                }
                return;
            }
            int mtu = settingsMtuParam.getMtu();
            int maxReceiveMtu = this.f64449o.getDeviceStatusCache().getMaxReceiveMtu(bluetoothDevice);
            if (mtu >= 530) {
                this.f64449o.getDeviceStatusCache().updateDeviceMaxReceiveMtu(bluetoothDevice, mtu);
            } else {
                mtu = maxReceiveMtu;
            }
            if (z10) {
                settingsMtuParam.setMtu(mtu);
                settingsMtuCmd.setStatus(0);
                this.f64450p.sendCommandResponse(settingsMtuCmd);
                return;
            }
            return;
        }
        if (id2 != 232) {
            if (id2 == 228) {
                ExitUpdateModeCmd exitUpdateModeCmd = (ExitUpdateModeCmd) commandBase;
                if (isOTA()) {
                    m61921a();
                }
                exitUpdateModeCmd.setParam(null);
                exitUpdateModeCmd.setStatus(0);
                this.f64450p.sendCommandResponse(exitUpdateModeCmd);
                return;
            }
            if (id2 != 229) {
                return;
            }
            m62005k();
            FirmwareUpdateBlockCmd firmwareUpdateBlockCmd = (FirmwareUpdateBlockCmd) commandBase;
            if (m61952a("Receive E5 command")) {
                firmwareUpdateBlockCmd.setParam(null);
                firmwareUpdateBlockCmd.setStatus(1);
                this.f64450p.sendCommandResponse(firmwareUpdateBlockCmd);
                return;
            }
            FirmwareUpdateBlockParam firmwareUpdateBlockParam = (FirmwareUpdateBlockParam) firmwareUpdateBlockCmd.getParam();
            if (firmwareUpdateBlockParam == null) {
                JL_Log.m62334d(this.TAG, "Receive E5 Command", "0xE5 : command is error.");
                firmwareUpdateBlockCmd.setStatus(1);
                this.f64450p.sendCommandResponse(firmwareUpdateBlockCmd);
                m61947a("Receive E5 command", OTAError.buildError(12293, "E5 command"));
                return;
            }
            int nextUpdateBlockOffsetAddr = firmwareUpdateBlockParam.getNextUpdateBlockOffsetAddr();
            int nextUpdateBlockLen = firmwareUpdateBlockParam.getNextUpdateBlockLen();
            if (this.f64441B > 0) {
                int i11 = this.f64442C + nextUpdateBlockLen;
                this.f64442C = i11;
                m61924a(bluetoothDevice, m61953b(i11));
            }
            m61946a(firmwareUpdateBlockCmd, nextUpdateBlockOffsetAddr, nextUpdateBlockLen);
            return;
        }
        NotifyUpdateContentSizeCmd notifyUpdateContentSizeCmd = (NotifyUpdateContentSizeCmd) commandBase;
        if (!m61952a("Receive E8 command ")) {
            NotifyUpdateContentSizeParam notifyUpdateContentSizeParam = (NotifyUpdateContentSizeParam) notifyUpdateContentSizeCmd.getParam();
            String str = this.TAG;
            if (notifyUpdateContentSizeParam == null) {
                JL_Log.m62342w(str, "Receive E8 Command", "0xE8 : command is error.");
                baseErrorBuildError = OTAError.buildError(12293, "E8 command");
            } else {
                JL_Log.m62342w(str, "Receive E8 Command", "0xE8 : " + notifyUpdateContentSizeParam);
                int contentSize = notifyUpdateContentSizeParam.getContentSize();
                if (contentSize < 0) {
                    JL_Log.m62342w(this.TAG, "Receive E8 Command", "0xE8 : length = " + contentSize);
                    baseErrorBuildError = OTAError.buildError(4097, "Update content size : " + contentSize);
                } else {
                    this.f64460z = CommonUtil.getCurrentTime();
                    int currentProgress = notifyUpdateContentSizeParam.getCurrentProgress();
                    this.f64442C = currentProgress;
                    this.f64441B = contentSize;
                    m61924a(bluetoothDevice, m61953b(currentProgress));
                }
            }
            i10 = 1;
            notifyUpdateContentSizeCmd.setStatus(i10);
            notifyUpdateContentSizeCmd.setParam(null);
            this.f64450p.sendCommandResponse(notifyUpdateContentSizeCmd);
            if (baseErrorBuildError != null) {
                m61947a("Receive E8 command", baseErrorBuildError);
            }
        }
        i10 = 1;
        baseErrorBuildError = null;
        notifyUpdateContentSizeCmd.setStatus(i10);
        notifyUpdateContentSizeCmd.setParam(null);
        this.f64450p.sendCommandResponse(notifyUpdateContentSizeCmd);
        if (baseErrorBuildError != null) {
            m61947a("Receive E8 command", baseErrorBuildError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:35:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:38:0x0127  */
    /* JADX WARN: Code duplicated, block: B:40:0x0132  */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0038, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x00b0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0102, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public void m61956b(BluetoothDevice bluetoothDevice, int i10) {
        ReconnectParam reconnectParam;
        boolean zIsMandatoryUpgrade;
        boolean zIsOTA = isOTA();
        boolean zIsWaitingForUpdate = this.f64452r.isWaitingForUpdate();
        JL_Log.m62338i(this.TAG, "notifyConnectionStatus", CommonUtil.formatString("device : %s, state: %s\n isOTA : %s, isWaitingForUpdate : %s.", printBtDeviceInfo(bluetoothDevice), StateCode.printConnectionState(i10), Boolean.valueOf(zIsOTA), Boolean.valueOf(zIsWaitingForUpdate)));
        if (i10 != 0) {
            boolean z10 = true;
            if (i10 == 1) {
                TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
                JL_Log.m62338i(this.TAG, "notifyConnectionStatus", "handle connected event. " + deviceInfo);
                zIsMandatoryUpgrade = deviceInfo.isMandatoryUpgrade();
                boolean zIsSupportReuseSpaceOTA = deviceInfo.isSupportReuseSpaceOTA();
                int expandMode = deviceInfo.getExpandMode();
                if (!zIsMandatoryUpgrade && (!zIsSupportReuseSpaceOTA || expandMode != 3)) {
                    z10 = false;
                }
                m62008l();
                JL_Log.m62338i(this.TAG, "notifyConnectionStatus", "isForceOTA : " + z10 + ", isMandatoryUpgrade : " + zIsMandatoryUpgrade + ", isSupportReuseSpaceOTA : " + zIsSupportReuseSpaceOTA + ", expandMode : " + expandMode);
                if (z10) {
                    m61923a(bluetoothDevice);
                    if (zIsOTA && zIsWaitingForUpdate) {
                        m61924a(bluetoothDevice, LlmConfig.TEMPERATURE_MIN);
                        JL_Log.m62334d(this.TAG, "notifyConnectionStatus", "Reconnect device successfully, continue ...");
                        if (getBluetoothOption().isAutoConnectBle()) {
                            JL_Log.m62334d(this.TAG, "notifyConnectionStatus", "onConnection : " + StateCode.printConnectionState(i10));
                            this.f64453s.onConnection(bluetoothDevice, i10);
                        }
                        if (zIsMandatoryUpgrade) {
                            m62009m();
                            return;
                        } else {
                            m62006k(bluetoothDevice);
                            return;
                        }
                    }
                } else if (zIsOTA) {
                    JL_Log.m62334d(this.TAG, "notifyConnectionStatus", "The device is functioning properly. However, the cache status is currently being upgraded, so the upgrade call is complete.");
                    m61970c();
                }
            } else if (i10 == 2) {
                JL_Log.m62342w(this.TAG, "notifyConnectionStatus", "handle disconnect event.");
                this.f64445F.removeMessages(f64432g);
                this.f64445F.removeMessages(f64437l);
                m62005k();
                m61991g();
                if (zIsOTA) {
                    if (zIsWaitingForUpdate) {
                        reconnectParam = this.f64444E;
                        JL_Log.m62338i(this.TAG, "notifyConnectionStatus", " " + reconnectParam);
                        this.f64445F.removeMessages(f64433h);
                        this.f64445F.removeMessages(f64434i);
                        if (reconnectParam != null) {
                            JL_Log.m62338i(this.TAG, "notifyConnectionStatus", "device communication channel is disconnect. ready reconnect task. ");
                            m61977d();
                            return;
                        }
                    } else {
                        m61947a("notifyConnectionStatus", OTAError.buildError(4114));
                    }
                }
            } else if (i10 == 4) {
                TargetInfoResponse deviceInfo2 = getDeviceInfo(bluetoothDevice);
                JL_Log.m62338i(this.TAG, "notifyConnectionStatus", "handle connected event. " + deviceInfo2);
                zIsMandatoryUpgrade = deviceInfo2.isMandatoryUpgrade();
                boolean zIsSupportReuseSpaceOTA2 = deviceInfo2.isSupportReuseSpaceOTA();
                int expandMode2 = deviceInfo2.getExpandMode();
                if (!zIsMandatoryUpgrade) {
                    z10 = false;
                }
                m62008l();
                JL_Log.m62338i(this.TAG, "notifyConnectionStatus", "isForceOTA : " + z10 + ", isMandatoryUpgrade : " + zIsMandatoryUpgrade + ", isSupportReuseSpaceOTA : " + zIsSupportReuseSpaceOTA2 + ", expandMode : " + expandMode2);
                if (z10) {
                    m61923a(bluetoothDevice);
                    if (zIsOTA) {
                        m61924a(bluetoothDevice, LlmConfig.TEMPERATURE_MIN);
                        JL_Log.m62334d(this.TAG, "notifyConnectionStatus", "Reconnect device successfully, continue ...");
                        if (getBluetoothOption().isAutoConnectBle()) {
                            JL_Log.m62334d(this.TAG, "notifyConnectionStatus", "onConnection : " + StateCode.printConnectionState(i10));
                            this.f64453s.onConnection(bluetoothDevice, i10);
                        }
                        if (zIsMandatoryUpgrade) {
                            m62009m();
                            return;
                        } else {
                            m62006k(bluetoothDevice);
                            return;
                        }
                    }
                } else if (zIsOTA) {
                    JL_Log.m62334d(this.TAG, "notifyConnectionStatus", "The device is functioning properly. However, the cache status is currently being upgraded, so the upgrade call is complete.");
                    m61970c();
                }
            }
        } else {
            JL_Log.m62342w(this.TAG, "notifyConnectionStatus", "handle disconnect event.");
            this.f64445F.removeMessages(f64432g);
            this.f64445F.removeMessages(f64437l);
            m62005k();
            m61991g();
            if (zIsOTA) {
                if (zIsWaitingForUpdate) {
                    reconnectParam = this.f64444E;
                    JL_Log.m62338i(this.TAG, "notifyConnectionStatus", " " + reconnectParam);
                    this.f64445F.removeMessages(f64433h);
                    this.f64445F.removeMessages(f64434i);
                    if (reconnectParam != null) {
                        JL_Log.m62338i(this.TAG, "notifyConnectionStatus", "device communication channel is disconnect. ready reconnect task. ");
                        m61977d();
                        return;
                    }
                } else {
                    m61947a("notifyConnectionStatus", OTAError.buildError(4114));
                }
            }
        }
        JL_Log.m62338i(this.TAG, "notifyConnectionStatus", CommonUtil.formatString("onConnection :: device : %s, state: %s", printBtDeviceInfo(bluetoothDevice), StateCode.printConnectionState(i10)));
        this.f64453s.onConnection(bluetoothDevice, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m61971c(final BluetoothDevice bluetoothDevice, int i10) {
        TargetInfoResponse deviceInfo;
        if (m61952a("readyToReconnectDevice") || (deviceInfo = getDeviceInfo()) == null) {
            return;
        }
        int iM61968c = m61968c(bluetoothDevice);
        int i11 = (IS_SUPPORT_NEW_RECONNECT_WAY && i10 == 1) ? 1 : 0;
        String strM61918a = m61918a(bluetoothDevice, iM61968c);
        String strM61919a = m61919a(bluetoothDevice, deviceInfo.isMandatoryUpgrade());
        if (i10 == 2 && CHexConver.checkBluetoothAddress(strM61919a)) {
            strM61918a = strM61919a;
        }
        m61945a(new ReconnectParam(bluetoothDevice.getAddress(), iM61968c, strM61918a).setFlag(i11));
        ReConnectDevMsg reConnectDevMsg = new ReConnectDevMsg(iM61968c, strM61918a, i11 == 1);
        this.f64452r.setReConnectDevMsg(reConnectDevMsg);
        JL_Log.m62334d(this.TAG, "readyToReconnectDevice", "flag = " + i11 + ", way = " + i10 + ", " + reConnectDevMsg);
        this.f64445F.removeMessages(f64434i);
        this.f64445F.sendEmptyMessageDelayed(f64434i, f64426a);
        if (i10 == 1) {
            this.f64450p.changeCommunicationWay(iM61968c, i11, new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.9
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    BluetoothOTAManager.this.m61947a("readyToReconnectDevice", baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(Integer num) {
                    JL_Log.m62334d(BluetoothOTAManager.this.TAG, "changeCommunicationWay", "onSuccess : " + num);
                    BluetoothOTAManager.this.f64445F.removeMessages(BluetoothOTAManager.f64434i);
                    if (BluetoothOTAManager.this.f64452r.isWaitingForUpdate()) {
                        BluetoothOTAManager.this.f64452r.setReconnectUseADV(num.intValue() == 1);
                    }
                    if (BluetoothOTAManager.this.f64444E != null) {
                        BluetoothOTAManager.this.f64444E.setFlag(num.intValue());
                        BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                        bluetoothOTAManager.m61926a(bluetoothDevice, bluetoothOTAManager.f64444E);
                    }
                }
            });
        } else if (i10 == 2) {
            if (deviceInfo.isMandatoryUpgrade() && getBluetoothOption().getPriority() != 0) {
                getBluetoothOption().setPriority(0);
            }
            this.f64450p.rebootDevice(new IActionCallback<Boolean>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.10
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    BluetoothOTAManager.this.m61947a("readyToReconnectDevice", baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(Boolean bool) {
                    BluetoothOTAManager.this.f64445F.removeMessages(BluetoothOTAManager.f64434i);
                    BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                    bluetoothOTAManager.m61926a(bluetoothDevice, bluetoothOTAManager.f64444E);
                }
            });
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: d */
    private boolean m61981d(BluetoothDevice bluetoothDevice, int i10) {
        if (!CommonUtil.checkHasConnectPermission(this.context)) {
            JL_Log.m62338i(this.TAG, "requestBleMtu", "Missing connect permission");
            return false;
        }
        BluetoothGatt connectedBluetoothGatt = getConnectedBluetoothGatt();
        if (connectedBluetoothGatt == null) {
            JL_Log.m62338i(this.TAG, "requestBleMtu", "getConnectedBluetoothGatt is null.");
            return false;
        }
        boolean zDeviceEquals = BluetoothUtil.deviceEquals(connectedBluetoothGatt.getDevice(), bluetoothDevice);
        String str = this.TAG;
        if (!zDeviceEquals) {
            JL_Log.m62338i(str, "requestBleMtu", "Device is not match.");
            return false;
        }
        JL_Log.m62334d(str, "requestBleMtu", "requestMtu is started. mtu : " + i10);
        if (connectedBluetoothGatt.requestMtu(i10 + 3)) {
            return true;
        }
        JL_Log.m62338i(this.TAG, "requestBleMtu", "Failed to request BLE MTU. callback old mtu.");
        m61957b(bluetoothDevice, 20, 4115);
        return false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m61985e(BluetoothDevice bluetoothDevice) {
        if (!m61990f(bluetoothDevice)) {
            return false;
        }
        BluetoothGatt connectedBluetoothGatt = getConnectedBluetoothGatt();
        return (connectedBluetoothGatt != null && BluetoothUtil.deviceEquals(connectedBluetoothGatt.getDevice(), bluetoothDevice)) || getBluetoothOption().getPriority() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m61990f(BluetoothDevice bluetoothDevice) {
        Integer num;
        return (bluetoothDevice == null || (num = this.f64454t.get(bluetoothDevice.getAddress())) == null || num.intValue() != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m61991g() {
        if (this.f64445F.hasMessages(f64435j)) {
            this.f64445F.removeMessages(f64435j);
            this.f64445F.sendEmptyMessage(f64435j);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m61996h(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        if (this.f64445F.hasMessages(f64430e)) {
            JL_Log.m62342w(this.TAG, "startChangeMtu", "Adjusting the MTU for BLE");
            return;
        }
        BluetoothOTAConfigure bluetoothOption = getBluetoothOption();
        boolean zM61981d = (!bluetoothOption.isNeedChangeMtu() || bluetoothOption.getMtu() <= 20) ? false : m61981d(bluetoothDevice, bluetoothOption.getMtu());
        JL_Log.m62334d(this.TAG, "startChangeMtu", "requestBleMtu : " + zM61981d);
        if (!zM61981d) {
            m61992g(bluetoothDevice);
            return;
        }
        this.f64445F.removeMessages(f64430e);
        Handler handler = this.f64445F;
        handler.sendMessageDelayed(handler.obtainMessage(f64430e, bluetoothDevice), f64428c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m62000i(BluetoothDevice bluetoothDevice) {
        this.f64445F.removeMessages(f64437l);
        Handler handler = this.f64445F;
        handler.sendMessageDelayed(handler.obtainMessage(f64437l, bluetoothDevice), f64426a);
        disconnectBluetoothDevice(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m62003j(final BluetoothDevice bluetoothDevice) {
        if (m61952a("upgradePrepare")) {
            return;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            this.f64449o.syncDeviceInfo(new IActionCallback<TargetInfoResponse>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.5
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    BluetoothOTAManager.this.m61947a("upgradePrepare", baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(TargetInfoResponse targetInfoResponse) {
                    BluetoothOTAManager.this.m62006k(bluetoothDevice);
                }
            });
            return;
        }
        if (deviceInfo.isMandatoryUpgrade()) {
            this.f64443D.saveAddress(deviceInfo.getUid(), deviceInfo.getPid(), 1, 0, bluetoothDevice.getAddress());
        } else {
            String bleAddr = deviceInfo.getBleAddr();
            if (!CHexConver.checkBluetoothAddress(bleAddr) && m61985e(bluetoothDevice)) {
                bleAddr = bluetoothDevice.getAddress();
            }
            this.f64443D.saveAddress(deviceInfo.getUid(), deviceInfo.getPid(), 0, 0, bleAddr);
            String edrAddr = deviceInfo.getEdrAddr();
            if (!CHexConver.checkBluetoothAddress(edrAddr) && !m61985e(bluetoothDevice)) {
                edrAddr = bluetoothDevice.getAddress();
            }
            this.f64443D.saveAddress(deviceInfo.getUid(), deviceInfo.getPid(), 0, 1, edrAddr);
        }
        m62006k(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m62006k(final BluetoothDevice bluetoothDevice) {
        if (m61952a("upgradeStep01")) {
            return;
        }
        this.f64450p.readUpgradeFileFlag(new IActionCallback<FileOffset>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.6
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.m61947a("upgradeStep01", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(FileOffset fileOffset) {
                JL_Log.m62338i(BluetoothOTAManager.this.TAG, "upgradeStep01", CommonUtil.formatString("Step01. Query upgrade file information, %s", fileOffset));
                BluetoothOTAManager.this.m61924a(bluetoothDevice, LlmConfig.TEMPERATURE_MIN);
                BluetoothOTAManager.this.m61972c(bluetoothDevice, fileOffset.getOffset(), fileOffset.getLen());
            }
        });
    }

    /* JADX INFO: renamed from: l */
    private void m62008l() {
        if (this.f64452r.isWaitingForUpdate()) {
            this.f64452r.stopReconnectTask();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m62009m() {
        if (m61952a("upgradeStep03")) {
            return;
        }
        this.f64450p.enterUpdateMode(new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.11
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.m61947a("upgradeStep03", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(Integer num) {
                JL_Log.m62338i(BluetoothOTAManager.this.TAG, "upgradeStep03", "Step3. Request to enter upgrade mode. Result : " + num);
                if (num.intValue() == 0) {
                    BluetoothOTAManager.this.m62002j();
                    return;
                }
                onError(OTAError.buildError(16385, "Device is not allowed to enter the upgrade mode : " + num));
            }
        });
    }

    /* JADX INFO: renamed from: n */
    private void m62010n() {
        if (m61952a("upgradeStep05")) {
            return;
        }
        this.f64450p.queryUpdateResult(new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.13
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.m61947a("upgradeStep05", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(Integer num) {
                JL_Log.m62338i(BluetoothOTAManager.this.TAG, "upgradeStep05", "Step05. Check upgrade status. Result : " + CommonUtil.formatInt(num.intValue()));
                BluetoothDevice targetDevice = BluetoothOTAManager.this.getTargetDevice();
                TargetInfoResponse deviceInfo = BluetoothOTAManager.this.getDeviceInfo();
                boolean z10 = false;
                if (num.intValue() == 0) {
                    BluetoothOTAManager.this.m61966b(false);
                    if (deviceInfo != null) {
                        BluetoothOTAManager.this.f64443D.removeAddress(deviceInfo.getUid(), deviceInfo.getPid());
                    }
                    boolean zIsPriorityCallbackOtaFinish = BluetoothOTAManager.this.getBluetoothOption().isPriorityCallbackOtaFinish();
                    BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                    if (zIsPriorityCallbackOtaFinish) {
                        bluetoothOTAManager.m61970c();
                    } else {
                        bluetoothOTAManager.f64445F.removeMessages(BluetoothOTAManager.f64435j);
                        BluetoothOTAManager.this.f64445F.sendEmptyMessageDelayed(BluetoothOTAManager.f64435j, 500L);
                    }
                    BluetoothOTAManager.this.f64450p.rebootDevice(new IActionCallback<Boolean>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.13.1
                        @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                        public void onError(BaseError baseError) {
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                        public void onSuccess(Boolean bool) {
                            BluetoothOTAManager.this.m61991g();
                        }
                    });
                    return;
                }
                if (num.intValue() != 128) {
                    if (num.intValue() != 254) {
                        onError(RcspOTA.convertCmdE6Error(num.intValue()));
                        return;
                    }
                    BluetoothOTAManager.this.m61999i();
                    if (deviceInfo == null || !deviceInfo.isSupportReuseSpaceOTA() || deviceInfo.getExpandMode() != 2) {
                        BluetoothOTAManager.this.m61971c(targetDevice, 2);
                        return;
                    } else {
                        final String strM61919a = BluetoothOTAManager.this.m61919a(targetDevice, deviceInfo.isMandatoryUpgrade());
                        BluetoothOTAManager.this.f64450p.rebootDevice(new IActionCallback<Boolean>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.13.2
                            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                            public void onError(BaseError baseError) {
                                BluetoothOTAManager.this.m61948a("upgradeStep05", new BaseError(ErrorCode.SUB_ERR_NEED_UPDATE_RESOURCE, strM61919a), true);
                            }

                            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                            public void onSuccess(Boolean bool) {
                                onError(OTAError.buildError(0));
                            }
                        });
                        return;
                    }
                }
                BluetoothOTAManager.this.m61999i();
                if (deviceInfo != null && deviceInfo.isSupportDoubleBackup()) {
                    z10 = true;
                }
                JL_Log.m62338i(BluetoothOTAManager.this.TAG, "upgradeStep05", "download resource finish. isSupportDoubleBackup : " + z10);
                BluetoothOTAManager bluetoothOTAManager2 = BluetoothOTAManager.this;
                if (z10) {
                    bluetoothOTAManager2.m62009m();
                } else {
                    bluetoothOTAManager2.m61971c(targetDevice, 1);
                }
            }
        });
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void addOnRcspCallback(OnRcspCallback onRcspCallback) {
        this.f64449o.registerOnRcspCallback(onRcspCallback);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void cancelOTA() {
        m61950a(false);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void configure(BluetoothOTAConfigure bluetoothOTAConfigure) {
        JL_Log.m62334d(this.TAG, "configure", "" + bluetoothOTAConfigure);
        this.f64451q.configure(bluetoothOTAConfigure);
        this.f64449o.configure(bluetoothOTAConfigure);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public BluetoothOTAConfigure getBluetoothOption() {
        return this.f64449o.getBluetoothOption();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public TargetInfoResponse getDeviceInfo() {
        return getDeviceInfo(getTargetDevice());
    }

    public BluetoothDevice getTargetDevice() {
        return this.f64449o.getTargetDevice();
    }

    public long getTimeout_ms() {
        return this.f64459y;
    }

    public long getTotalTime() {
        return this.f64440A;
    }

    public int getUpdateContentSize() {
        return this.f64441B;
    }

    public boolean isOTA() {
        return this.f64458x;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i10) {
        if (bluetoothDevice == null) {
            JL_Log.m62338i(this.TAG, "onBtDeviceConnection", "BluetoothDevice is null.");
            return;
        }
        Integer num = this.f64454t.get(bluetoothDevice.getAddress());
        if (num != null && num.intValue() == i10) {
            JL_Log.m62338i(this.TAG, "onBtDeviceConnection", "Same status : " + StateCode.printConnectionState(i10));
            return;
        }
        Map<String, Integer> map = this.f64454t;
        if (i10 == 0) {
            map.remove(bluetoothDevice.getAddress());
        } else {
            map.put(bluetoothDevice.getAddress(), Integer.valueOf(i10));
        }
        this.f64453s.onBtDeviceConnection(bluetoothDevice, i10);
        JL_Log.m62338i(this.TAG, "onBtDeviceConnection", "device : " + printBtDeviceInfo(bluetoothDevice) + ", " + StateCode.printConnectionState(i10));
        if (i10 != 3) {
            this.f64445F.removeMessages(f64436k);
        }
        if (i10 == 1) {
            boolean zM61985e = m61985e(bluetoothDevice);
            JL_Log.m62334d(this.TAG, "onBtDeviceConnection", "isConnectedBLE : " + zM61985e);
            if (zM61985e) {
                m61996h(bluetoothDevice);
                return;
            }
        }
        OnBtListener onBtListener = this.f64456v;
        if (onBtListener != null) {
            onBtListener.onConnection(bluetoothDevice, i10);
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void onError(BaseError baseError) {
        this.f64453s.onError(baseError);
        m61947a("errorEventCallback", baseError);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
        if (bluetoothGatt == null) {
            return;
        }
        int i12 = i11 == 0 ? i10 - 3 : 20;
        JL_Log.m62338i(this.TAG, "onMtuChanged", "bleMtu : " + i12);
        m61957b(bluetoothGatt.getDevice(), i12, i11);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void onReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bluetoothDevice == null || bArr == null) {
            return;
        }
        JL_Log.m62334d(this.TAG, "onReceiveDeviceData", "device : " + bluetoothDevice + ", recv data : " + CHexConver.byte2HexStr(bArr));
        OnBtListener onBtListener = this.f64456v;
        if (onBtListener != null) {
            onBtListener.onReceivedData(bluetoothDevice, bArr);
        }
    }

    public String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.context, bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void queryMandatoryUpdate(final IActionCallback<TargetInfoResponse> iActionCallback) {
        BluetoothDevice targetDevice = getTargetDevice();
        if (targetDevice == null) {
            CommonUtil.callbackError(this.TAG, "queryMandatoryUpdate", iActionCallback, OTAError.buildError(4114));
            return;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo(targetDevice);
        JL_Log.m62338i(this.TAG, "queryMandatoryUpdate", "cache deviceInfo : " + deviceInfo);
        if (deviceInfo == null) {
            this.f64449o.syncDeviceInfo(new IActionCallback<TargetInfoResponse>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.3
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    CommonUtil.callbackError(BluetoothOTAManager.this.TAG, "queryMandatoryUpdate", iActionCallback, baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(TargetInfoResponse targetInfoResponse) {
                    BluetoothOTAManager.this.queryMandatoryUpdate(iActionCallback);
                }
            });
            return;
        }
        if (!deviceInfo.isMandatoryUpgrade() && deviceInfo.getRequestOtaFlag() != 1) {
            CommonUtil.callbackError(this.TAG, "queryMandatoryUpdate", iActionCallback, OTAError.buildError(0, "Device is connected."));
            return;
        }
        if (iActionCallback != null) {
            iActionCallback.onSuccess(deviceInfo);
        }
        this.f64453s.onMandatoryUpgrade(targetDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void registerBluetoothCallback(BtEventCallback btEventCallback) {
        this.f64453s.addCallback(btEventCallback);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void release() {
        JL_Log.m62338i(this.TAG, "release", "clazz : " + this);
        m61950a(true);
        m61995h();
        this.f64454t.clear();
        this.f64452r.release();
        this.f64453s.release();
        this.f64445F.removeCallbacksAndMessages(null);
        this.f64449o.unregisterOnRcspCallback(this.f64448I);
        this.f64449o.release();
        this.f64451q.removeOnBtBleListener(this.f64446G);
        this.f64451q.removeOnBtAssistantCallback(this.f64447H);
        this.f64451q.release();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void removeRcspCallback(OnRcspCallback onRcspCallback) {
        this.f64449o.unregisterOnRcspCallback(onRcspCallback);
    }

    public void resetTotalTime() {
        this.f64440A = 0L;
    }

    public void runOnMainThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            runnable.run();
        } else {
            this.f64445F.post(runnable);
        }
    }

    public void setReconnectAddress(String str) {
        if (this.f64452r.isWaitingForUpdate() && CHexConver.checkBluetoothAddress(str)) {
            this.f64452r.setReconnectAddress(str);
        }
    }

    public void setTimeout_ms(long j10) {
        this.f64459y = j10;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void startOTA(IUpgradeCallback iUpgradeCallback) {
        final BluetoothDevice targetDevice = getTargetDevice();
        if (targetDevice == null) {
            JL_Log.m62342w(this.TAG, "startOTA", "Bluetooth device is disconnected.");
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onError(OTAError.buildError(4114));
                return;
            }
            return;
        }
        if (isOTA()) {
            JL_Log.m62342w(this.TAG, "startOTA", "OTA in progress.");
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onError(OTAError.buildError(ErrorCode.SUB_ERR_OTA_IN_HANDLE));
                return;
            }
            return;
        }
        m61966b(true);
        this.f64457w = iUpgradeCallback;
        BluetoothOTAConfigure bluetoothOption = getBluetoothOption();
        JL_Log.m62334d(this.TAG, "startOTA", "device : " + printBtDeviceInfo(targetDevice) + ", " + bluetoothOption);
        m61954b();
        this.f64455u.init(getBluetoothOption(), new IActionCallback<Boolean>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.4
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.m61947a("startOTA", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(Boolean bool) {
                BluetoothOTAManager.this.m62003j(targetDevice);
            }
        });
    }

    @Override // com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothManager
    public void unregisterBluetoothCallback(BtEventCallback btEventCallback) {
        this.f64453s.removeCallback(btEventCallback);
    }

    public TargetInfoResponse getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.f64449o.getDeviceInfo(bluetoothDevice);
    }

    /* JADX INFO: renamed from: k */
    private void m62005k() {
        this.f64445F.removeMessages(f64429d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m61992g(BluetoothDevice bluetoothDevice) {
        OnBtListener onBtListener = this.f64456v;
        if (onBtListener != null) {
            onBtListener.onConnection(bluetoothDevice, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m61999i() {
        this.f64442C = 0;
        this.f64441B = 0;
    }

    /* JADX INFO: renamed from: f */
    private boolean m61989f() {
        TargetInfoResponse deviceInfo = getDeviceInfo();
        return deviceInfo != null && deviceInfo.isSupportDoubleBackup();
    }

    /* JADX INFO: renamed from: e */
    private boolean m61984e() {
        return m61990f(getTargetDevice());
    }

    /* JADX INFO: renamed from: h */
    private void m61995h() {
        m61966b(false);
        this.f64457w = null;
        m62005k();
        m61999i();
        m61975c(true);
        m61945a((ReconnectParam) null);
        this.f64455u.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m61978d(BluetoothDevice bluetoothDevice) {
        this.f64445F.removeMessages(f64433h);
        boolean zIsWaitingForUpdate = this.f64452r.isWaitingForUpdate();
        JL_Log.m62338i(this.TAG, "handleBrEdrDisconnect", "isWaitingForUpdate : " + zIsWaitingForUpdate);
        if (zIsWaitingForUpdate) {
            if (m61990f(bluetoothDevice)) {
                m62000i(bluetoothDevice);
            } else {
                m61977d();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m61977d() {
        this.f64445F.removeMessages(f64431f);
        this.f64445F.sendEmptyMessageDelayed(f64431f, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m62002j() {
        if (m61952a("startReceiveCmdTimeout")) {
            return;
        }
        long timeout_ms = getTimeout_ms();
        if (timeout_ms <= 0) {
            return;
        }
        this.f64445F.removeMessages(f64429d);
        this.f64445F.sendEmptyMessageDelayed(f64429d, timeout_ms);
    }

    /* JADX INFO: renamed from: c */
    private int m61968c(BluetoothDevice bluetoothDevice) {
        int singleBackupOtaWay;
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null && !deviceInfo.isSupportDoubleBackup()) {
            if (deviceInfo.isMandatoryUpgrade() || (singleBackupOtaWay = deviceInfo.getSingleBackupOtaWay()) == 1) {
                return 0;
            }
            if (singleBackupOtaWay == 2) {
                return 1;
            }
            if (deviceInfo.getSdkType() >= 2) {
                return 0;
            }
            return getBluetoothOption().getPriority();
        }
        return getBluetoothOption().getPriority();
    }

    /* JADX INFO: renamed from: c */
    private void m61975c(boolean z10) {
        if (this.f64460z > 0) {
            this.f64440A = CommonUtil.getCurrentTime() - this.f64460z;
            if (z10) {
                this.f64460z = 0L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m61970c() {
        final IUpgradeCallback iUpgradeCallback = this.f64457w;
        JL_Log.m62338i(this.TAG, "callbackStopOTA", "callback : " + iUpgradeCallback);
        m61995h();
        if (iUpgradeCallback != null) {
            runOnMainThread(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.b
                @Override // java.lang.Runnable
                public final void run() {
                    iUpgradeCallback.onStopOTA();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m61972c(final BluetoothDevice bluetoothDevice, int i10, int i11) {
        if (m61952a("upgradeStep02")) {
            return;
        }
        if (i11 < 0 || i10 < 0) {
            m61947a("upgradeStep02", OTAError.buildError(4097, CommonUtil.formatString("upgradeStep02: offset = %d, len = %d", Integer.valueOf(i10), Integer.valueOf(i11))));
        } else if (i10 == 0 && i11 == 0) {
            m61929a(bluetoothDevice, new byte[]{CHexConver.intToByte(getBluetoothOption().getPriority())});
        } else {
            this.f64455u.readOtaData(i10, i11, new IActionCallback<byte[]>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.7
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    BluetoothOTAManager.this.m61947a("upgradeStep02", baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(byte[] bArr) {
                    BluetoothOTAManager.this.m61929a(bluetoothDevice, bArr);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m61966b(boolean z10) {
        this.f64458x = z10;
    }

    /* JADX INFO: renamed from: b */
    private void m61957b(BluetoothDevice bluetoothDevice, int i10, int i11) {
        this.f64453s.onBleDataBlockChanged(bluetoothDevice, i10, i11);
        JL_Log.m62338i(this.TAG, "onBleDataBlockChanged", CommonUtil.formatString("device : %s, block : %d, status : %d", printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i10), Integer.valueOf(i11)));
        if (this.f64445F.hasMessages(f64430e)) {
            this.f64445F.removeMessages(f64430e);
            m61992g(bluetoothDevice);
        }
    }

    /* JADX INFO: renamed from: b */
    private float m61953b(int i10) {
        int i11 = this.f64441B;
        if (i11 <= 0) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f10 = (i10 * 100.0f) / i11;
        if (f10 >= 100.0f) {
            return 99.9f;
        }
        return f10;
    }

    /* JADX INFO: renamed from: b */
    private void m61954b() {
        JL_Log.m62338i(this.TAG, "callbackStartOTA", "");
        resetTotalTime();
        final IUpgradeCallback iUpgradeCallback = this.f64457w;
        if (iUpgradeCallback != null) {
            runOnMainThread(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.a
                @Override // java.lang.Runnable
                public final void run() {
                    iUpgradeCallback.onStartOTA();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m61955b(BluetoothDevice bluetoothDevice) {
        if (m61952a("checkUpgradeEnvironment")) {
            return;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        JL_Log.m62334d(this.TAG, "checkUpgradeEnvironment", CommonUtil.formatString("device : %s, %s", printBtDeviceInfo(bluetoothDevice), deviceInfo));
        if (deviceInfo == null) {
            m61947a("checkUpgradeEnvironment", OTAError.buildError(4114));
            return;
        }
        m62008l();
        if (deviceInfo.isSupportDoubleBackup()) {
            m62009m();
            return;
        }
        if (deviceInfo.isNeedBootLoader()) {
            m61923a(bluetoothDevice);
            m62002j();
        } else if (deviceInfo.isMandatoryUpgrade()) {
            m62009m();
        } else {
            m61971c(bluetoothDevice, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public void m61958b(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (bluetoothDevice == null || commandBase == null || commandBase.getStatus() != 0) {
            return;
        }
        int id2 = commandBase.getId();
        if (id2 == 209) {
            SettingsMtuResponse settingsMtuResponse = (SettingsMtuResponse) ((SettingsMtuCmd) commandBase).getResponse();
            if (settingsMtuResponse != null) {
                this.f64449o.getDeviceStatusCache().updateDeviceMaxReceiveMtu(bluetoothDevice, settingsMtuResponse.getRealMtu());
                return;
            }
            return;
        }
        if (id2 != 227) {
            if (id2 != 231) {
                return;
            }
            JL_Log.m62338i(this.TAG, "handleResponseCommand", "reboot >>> ");
            disconnectBluetoothDevice(bluetoothDevice);
            return;
        }
        EnterUpdateModeResponse enterUpdateModeResponse = (EnterUpdateModeResponse) ((EnterUpdateModeCmd) commandBase).getResponse();
        if (enterUpdateModeResponse == null || enterUpdateModeResponse.getCanUpdateFlag() != 0) {
            return;
        }
        m61923a(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m61967b(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (getBluetoothOption().isAutoConnectBle() && this.f64451q.isConnectedBLEDevice(bluetoothDevice)) {
            BleCharacteristic bleCharacteristic = getBluetoothOption().getBleConnectParam().getBleWriteCharacteristicList().get(0);
            this.f64451q.sendBleData(new BleSendParam(bluetoothDevice, bleCharacteristic.getServiceUUID(), bleCharacteristic.getCharacteristicUUID(), bArr, new OnBleSendDataCallback() { // from class: com.jieli.jl_bt_ota.impl.f
                @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBleSendDataCallback
                public final void onResult(BluetoothDevice bluetoothDevice2, UUID uuid, UUID uuid2, boolean z10, byte[] bArr2) {
                    this.f64579a.m61928a(bluetoothDevice2, uuid, uuid2, z10, bArr2);
                }
            }));
            return true;
        }
        return sendDataToDevice(bluetoothDevice, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61945a(ReconnectParam reconnectParam) {
        this.f64444E = reconnectParam;
    }

    /* JADX INFO: renamed from: a */
    private String m61918a(BluetoothDevice bluetoothDevice, int i10) {
        String bleAddr;
        String address = bluetoothDevice.getAddress();
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null && !deviceInfo.isSupportDoubleBackup()) {
            if (!deviceInfo.isMandatoryUpgrade() && i10 != 0) {
                bleAddr = deviceInfo.getEdrAddr();
            } else {
                bleAddr = deviceInfo.getBleAddr();
            }
            if (CHexConver.checkBluetoothAddress(bleAddr) && !bleAddr.equals(address)) {
                return bleAddr;
            }
        }
        return address;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61926a(BluetoothDevice bluetoothDevice, ReconnectParam reconnectParam) {
        JL_Log.m62334d(this.TAG, "startReConnectTask", CommonUtil.formatString("device : %s, ReconnectParam = %s", printBtDeviceInfo(bluetoothDevice), reconnectParam));
        if (bluetoothDevice == null || reconnectParam == null) {
            return;
        }
        boolean zM61990f = m61990f(bluetoothDevice);
        JL_Log.m62338i(this.TAG, "startReConnectTask", "isConnectedDevice = " + zM61990f);
        if (!zM61990f) {
            m61977d();
            return;
        }
        boolean zM61985e = m61985e(bluetoothDevice);
        JL_Log.m62338i(this.TAG, "startReConnectTask", "isBLEConnected = " + zM61985e);
        if (zM61985e) {
            JL_Log.m62334d(this.TAG, "startReConnectTask", "Waiting for ble disconnect... ");
            m61977d();
            return;
        }
        boolean z10 = this.f64451q.isConnectedByProfile(bluetoothDevice) == 2;
        JL_Log.m62334d(this.TAG, "startReConnectTask", "isEDRConnected : " + z10);
        if (!z10) {
            JL_Log.m62334d(this.TAG, "startReConnectTask", "handleBrEdrDisconnect >>> ");
            m61978d(bluetoothDevice);
            return;
        }
        this.f64445F.removeMessages(f64433h);
        Handler handler = this.f64445F;
        handler.sendMessageDelayed(handler.obtainMessage(f64433h, bluetoothDevice), f64426a);
        boolean zDisconnectByProfiles = this.f64451q.disconnectByProfiles(bluetoothDevice);
        JL_Log.m62338i(this.TAG, "startReConnectTask", "disconnectEdrRet : " + zDisconnectByProfiles);
        if (zDisconnectByProfiles) {
            return;
        }
        JL_Log.m62338i(this.TAG, "startReConnectTask", "Failed to disconnect Classic device.");
        boolean zRemoveBond = BluetoothUtil.removeBond(this.context, bluetoothDevice);
        JL_Log.m62338i(this.TAG, "startReConnectTask", "removeBond >>> " + zRemoveBond);
        if (zRemoveBond) {
            return;
        }
        m61978d(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m61919a(BluetoothDevice bluetoothDevice, boolean z10) {
        byte[] bArrAddressCovertToByteArray;
        if (bluetoothDevice == null) {
            return null;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null) {
            String address = this.f64443D.getAddress(deviceInfo.getUid(), deviceInfo.getPid(), 0, 0);
            if (CHexConver.checkBluetoothAddress(address)) {
                return address;
            }
            String address2 = this.f64443D.getAddress(deviceInfo.getUid(), deviceInfo.getPid(), 0, 1);
            if (CHexConver.checkBluetoothAddress(address2)) {
                return address2;
            }
        }
        String address3 = bluetoothDevice.getAddress();
        if (!z10 || (bArrAddressCovertToByteArray = BluetoothUtil.addressCovertToByteArray(address3)) == null) {
            return address3;
        }
        int iByteToInt = CHexConver.byteToInt(bArrAddressCovertToByteArray[bArrAddressCovertToByteArray.length - 1]) - 1;
        if (iByteToInt < 0) {
            iByteToInt = 255;
        }
        bArrAddressCovertToByteArray[bArrAddressCovertToByteArray.length - 1] = CHexConver.intToByte(iByteToInt);
        return BluetoothUtil.hexDataCovetToAddress(bArrAddressCovertToByteArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61949a(final String str, final boolean z10) {
        if (m61952a("callbackReconnectEvent")) {
            return;
        }
        JL_Log.m62338i(this.TAG, "callbackReconnectEvent", "address : " + str + ", " + z10);
        final IUpgradeCallback iUpgradeCallback = this.f64457w;
        if (iUpgradeCallback != null) {
            runOnMainThread(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.g
                @Override // java.lang.Runnable
                public final void run() {
                    iUpgradeCallback.onNeedReconnect(str, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61924a(BluetoothDevice bluetoothDevice, float f10) {
        TargetInfoResponse deviceInfo;
        if (m61952a("callbackProgress") || (deviceInfo = getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        m61922a((deviceInfo.isSupportReuseSpaceOTA() && deviceInfo.getExpandMode() == 3) ? 1 : !deviceInfo.isNeedBootLoader(), f10);
    }

    /* JADX INFO: renamed from: a */
    private void m61922a(final int i10, final float f10) {
        if (m61952a("callbackProgress")) {
            return;
        }
        JL_Log.m62334d(this.TAG, "callbackProgress", "type = " + i10 + ", progress = " + f10);
        m61975c(false);
        final IUpgradeCallback iUpgradeCallback = this.f64457w;
        if (iUpgradeCallback != null) {
            runOnMainThread(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.d
                @Override // java.lang.Runnable
                public final void run() {
                    iUpgradeCallback.onProgress(i10, f10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61921a() {
        final IUpgradeCallback iUpgradeCallback = this.f64457w;
        JL_Log.m62342w(this.TAG, "callbackCancelOTA", "callback : " + iUpgradeCallback);
        m61995h();
        if (iUpgradeCallback != null) {
            runOnMainThread(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.c
                @Override // java.lang.Runnable
                public final void run() {
                    iUpgradeCallback.onCancelOTA();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61947a(String str, BaseError baseError) {
        m61948a(str, baseError, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61948a(String str, final BaseError baseError, boolean z10) {
        if (baseError == null) {
            return;
        }
        if (z10 || !m61952a("callbackError")) {
            final IUpgradeCallback iUpgradeCallback = this.f64457w;
            JL_Log.m62336e(this.TAG, "callbackError", CommonUtil.formatString("(%s) ---> %s", str, baseError));
            m61995h();
            if (iUpgradeCallback != null) {
                runOnMainThread(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        iUpgradeCallback.onError(baseError);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61925a(BluetoothDevice bluetoothDevice, int i10, int i11) {
        if (bluetoothDevice == null || i11 != 0) {
            return;
        }
        boolean z10 = true;
        if (i10 != 1 ? !(i10 != 2 || this.f64451q.isConnectedByHfp(bluetoothDevice) == 0) : this.f64451q.isConnectedByA2dp(bluetoothDevice) != 0) {
            z10 = false;
        }
        boolean zHasMessages = this.f64445F.hasMessages(f64433h);
        JL_Log.m62334d(this.TAG, "handleBrEdrProfileStatus", "isBrEdrDisconnect : " + z10 + ", isWaitingEdrDisconnectTask : " + zHasMessages);
        if (z10 && zHasMessages) {
            m61978d(bluetoothDevice);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m61923a(BluetoothDevice bluetoothDevice) {
        if (this.f64449o.getDeviceStatusCache().getMaxReceiveMtu(bluetoothDevice) < 530) {
            this.f64449o.getDeviceStatusCache().updateDeviceMaxReceiveMtu(bluetoothDevice, 530);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m61929a(final BluetoothDevice bluetoothDevice, byte[] bArr) {
        this.f64450p.inquiryDeviceCanOTA(bArr, new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.8
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.m61947a("upgradeStep02", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(Integer num) {
                JL_Log.m62338i(BluetoothOTAManager.this.TAG, "inquiryDeviceCanOTA", CommonUtil.formatString("Step2.Check if the device can be upgraded. Result : %d", num));
                if (num.intValue() == 0) {
                    BluetoothOTAManager.this.m61955b(bluetoothDevice);
                } else {
                    onError(RcspOTA.convertCmdE2Error(num.intValue()));
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m61946a(final FirmwareUpdateBlockCmd firmwareUpdateBlockCmd, final int i10, int i11) {
        if (m61952a("upgradeStep04")) {
            return;
        }
        m62005k();
        if (i10 == 0 && i11 == 0) {
            JL_Log.m62338i(this.TAG, "upgradeStep04", "Read data completed.");
            firmwareUpdateBlockCmd.setParam(null);
            firmwareUpdateBlockCmd.setStatus(0);
            this.f64450p.sendCommandResponse(firmwareUpdateBlockCmd);
            m62010n();
            return;
        }
        this.f64455u.readOtaData(i10, i11, new IActionCallback<byte[]>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.12
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                baseError.setCmdSn(firmwareUpdateBlockCmd.getId()).setCmdSn(firmwareUpdateBlockCmd.getOpCodeSn());
                BluetoothOTAManager.this.m61947a("upgradeStep04", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(byte[] bArr) {
                int length = bArr != null ? bArr.length : 0;
                String string = CommonUtil.formatString("read data, offset : %s, data len : %s.", CommonUtil.formatInt(i10), CommonUtil.formatInt(length));
                JL_Log.m62338i(BluetoothOTAManager.this.TAG, "upgradeStep04", string);
                if (length <= 0) {
                    onError(OTAError.buildError(16388, string));
                    return;
                }
                firmwareUpdateBlockCmd.setParam(new FirmwareUpdateBlockResponseParam(bArr));
                firmwareUpdateBlockCmd.setStatus(0);
                BluetoothOTAManager.this.f64450p.sendCommandResponse(firmwareUpdateBlockCmd);
                BluetoothOTAManager.this.m62002j();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m61950a(boolean z10) {
        if (m61952a("exitUpdateMode")) {
            return;
        }
        boolean zM61989f = m61989f();
        JL_Log.m62334d(this.TAG, "exitUpdateMode", "isRelease : " + z10 + ", isSupportDoubleBackup : " + zM61989f);
        if (!zM61989f) {
            JL_Log.m62338i(this.TAG, "exitUpdateMode", CommonUtil.formatString("device[%s] is single flash ota, so ota progress cannot be interrupted.", getTargetDevice()));
        } else {
            m61966b(false);
            this.f64450p.exitUpdateMode(new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.14
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    BluetoothOTAManager.this.m61948a("exitUpdateMode", baseError, true);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(Integer num) {
                    JL_Log.m62334d(BluetoothOTAManager.this.TAG, "exitUpdateMode", "onSuccess >>> " + num);
                    if (num.intValue() == 0) {
                        BluetoothOTAManager.this.m61921a();
                        return;
                    }
                    onError(OTAError.buildError(16385, num.intValue(), "Device return a bad code : " + num));
                }
            });
        }
        if (z10) {
            m61947a("exitUpdateMode", OTAError.buildError(ErrorCode.SUB_ERR_SDK_RELEASE));
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m61952a(String str) {
        if (isOTA()) {
            return false;
        }
        JL_Log.m62342w(this.TAG, str, "OTA process has exited.");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m61915a(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m61928a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10, byte[] bArr) {
        JL_Log.m62334d(this.TAG, "writeBleData", CommonUtil.formatString("(%s) | UUID(%s : %s) | (%s) ---> \n %s", bluetoothDevice, UuidUtil.read16BitUUID(uuid), UuidUtil.read16BitUUID(uuid2), Boolean.valueOf(z10), CHexConver.byte2HexStr(bArr)));
    }
}
