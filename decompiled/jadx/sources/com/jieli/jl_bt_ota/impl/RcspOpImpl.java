package com.jieli.jl_bt_ota.impl;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.interfaces.command.OnDataHandlerListener;
import com.jieli.jl_bt_ota.interfaces.p256bt.IBtProxy;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBtListener;
import com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator;
import com.jieli.jl_bt_ota.interfaces.rcsp.IHandleResult;
import com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp;
import com.jieli.jl_bt_ota.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BaseParameter;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.base.CommonResponse;
import com.jieli.jl_bt_ota.model.command.GetDevMD5Cmd;
import com.jieli.jl_bt_ota.model.command.GetTargetInfoCmd;
import com.jieli.jl_bt_ota.model.data.ReceivedDataInfo;
import com.jieli.jl_bt_ota.model.data.SendDataInfo;
import com.jieli.jl_bt_ota.model.response.GetDevMD5Response;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;
import com.jieli.jl_bt_ota.tool.DeviceStatusCache;
import com.jieli.jl_bt_ota.tool.SnGenerator;
import com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper;
import com.jieli.jl_bt_ota.tool.callback.CmdResultCallback;
import com.jieli.jl_bt_ota.tool.data_handler.IDataHandler;
import com.jieli.jl_bt_ota.tool.data_handler.RcspDataHandler;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CommandBuilder;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class RcspOpImpl implements IRcspOp {

    /* JADX INFO: renamed from: a */
    private final String f64497a;

    /* JADX INFO: renamed from: b */
    private final Context f64498b;

    /* JADX INFO: renamed from: c */
    private final IBtProxy f64499c;

    /* JADX INFO: renamed from: d */
    private final RcspAuth f64500d;

    /* JADX INFO: renamed from: e */
    private final DeviceStatusCache f64501e;

    /* JADX INFO: renamed from: f */
    private final CallbackManager f64502f;

    /* JADX INFO: renamed from: g */
    private BluetoothOTAConfigure f64503g;

    /* JADX INFO: renamed from: h */
    private volatile BluetoothDevice f64504h;

    /* JADX INFO: renamed from: i */
    private volatile IDataHandler f64505i;

    /* JADX INFO: renamed from: j */
    private ICmdSnGenerator f64506j;

    public RcspOpImpl(Context context, IBtProxy iBtProxy, BluetoothOTAConfigure bluetoothOTAConfigure) {
        this.f64497a = getClass().getSimpleName();
        this.f64498b = (Context) CommonUtil.checkNotNull(context);
        final IBtProxy iBtProxy2 = (IBtProxy) CommonUtil.checkNotNull(iBtProxy);
        this.f64499c = iBtProxy2;
        configure(bluetoothOTAConfigure);
        Objects.requireNonNull(iBtProxy2);
        this.f64500d = new RcspAuth(context, new RcspAuth.IRcspAuthOp() { // from class: com.jieli.jl_bt_ota.impl.j
            @Override // com.jieli.jl_bt_ota.impl.RcspAuth.IRcspAuthOp
            public final boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
                return iBtProxy2.writeData(bluetoothDevice, bArr);
            }
        }, new RcspAuth.OnRcspAuthListener() { // from class: com.jieli.jl_bt_ota.impl.RcspOpImpl.1
            @Override // com.jieli.jl_bt_ota.impl.RcspAuth.OnRcspAuthListener
            public void onAuthFailed(BluetoothDevice bluetoothDevice, int i10, String str) {
                if (i10 == 40977) {
                    onAuthSuccess(bluetoothDevice);
                    return;
                }
                RcspOpImpl.this.f64501e.updateDeviceIsAuth(bluetoothDevice, false);
                RcspOpImpl.this.f64502f.onRcspError(bluetoothDevice, OTAError.buildError(20481, i10, str));
                RcspOpImpl.this.f64502f.onRcspInit(bluetoothDevice, false);
            }

            @Override // com.jieli.jl_bt_ota.impl.RcspAuth.OnRcspAuthListener
            public void onAuthSuccess(BluetoothDevice bluetoothDevice) {
                RcspOpImpl.this.f64501e.updateDeviceIsAuth(bluetoothDevice, true);
                RcspOpImpl.this.m62014a(bluetoothDevice);
            }

            @Override // com.jieli.jl_bt_ota.impl.RcspAuth.OnRcspAuthListener
            public void onInitResult(boolean z10) {
                JL_Log.m62334d(RcspOpImpl.this.f64497a, "onInitResult", "" + z10);
            }
        });
        this.f64501e = new DeviceStatusCache();
        this.f64502f = new CallbackManager();
        iBtProxy2.setOnBtListener(new OnBtListener() { // from class: com.jieli.jl_bt_ota.impl.RcspOpImpl.2
            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
                RcspOpImpl.this.m62015a(bluetoothDevice, i10);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.p256bt.OnBtListener
            public void onReceivedData(BluetoothDevice bluetoothDevice, byte[] bArr) {
                RcspOpImpl.this.m62018a(bluetoothDevice, bArr);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private <T extends CommandBase<? extends BaseParameter, ? extends CommonResponse>> void m62016a(BluetoothDevice bluetoothDevice, T t10, int i10, int i11, CommandCallback<T> commandCallback) {
        if (bluetoothDevice == null) {
            bluetoothDevice = getTargetDevice();
        }
        BluetoothDevice bluetoothDevice2 = bluetoothDevice;
        if (bluetoothDevice2 == null) {
            m62025a(OTAError.buildError(4114), (CommandCallback<?>) commandCallback);
            return;
        }
        if (t10 == null) {
            m62025a(OTAError.buildError(4097), (CommandCallback<?>) commandCallback);
            return;
        }
        if (!isDeviceAuthPass(bluetoothDevice2)) {
            m62025a(OTAError.buildError(20481), (CommandCallback<?>) commandCallback);
            return;
        }
        IDataHandler iDataHandler = this.f64505i;
        if (iDataHandler == null) {
            m62025a(OTAError.buildError(4114, "No data processor."), (CommandCallback<?>) commandCallback);
            return;
        }
        if (i10 == 1) {
            t10.setOpCodeSn(m62028c(bluetoothDevice2));
        }
        SendDataInfo<?> sendDataInfo = new SendDataInfo<>(bluetoothDevice2, i10, t10, i11, commandCallback);
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice2);
        if (deviceInfo != null && deviceInfo.getReceiveMtu() > 0) {
            sendDataInfo.setDeviceReceiveMtu(deviceInfo.getReceiveMtu());
        }
        iDataHandler.addSendData(sendDataInfo);
    }

    /* JADX INFO: renamed from: b */
    private void m62027b(BluetoothDevice bluetoothDevice) {
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getTargetDevice())) {
            m62030d(null);
        }
        this.f64501e.removeDeviceStatus(bluetoothDevice);
        m62013a();
    }

    /* JADX INFO: renamed from: c */
    private int m62028c(BluetoothDevice bluetoothDevice) {
        if (this.f64506j == null) {
            this.f64506j = new SnGenerator();
        }
        return this.f64506j.getRcspCmdSeq(bluetoothDevice);
    }

    /* JADX INFO: renamed from: d */
    private void m62030d(BluetoothDevice bluetoothDevice) {
        this.f64504h = bluetoothDevice;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public void configure(BluetoothOTAConfigure bluetoothOTAConfigure) {
        if (bluetoothOTAConfigure == null) {
            return;
        }
        this.f64503g = bluetoothOTAConfigure;
        this.f64506j = bluetoothOTAConfigure.getSnGenerator();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public BluetoothOTAConfigure getBluetoothOption() {
        return this.f64503g;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public TargetInfoResponse getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.f64501e.getDeviceInfo(bluetoothDevice);
    }

    public DeviceStatusCache getDeviceStatusCache() {
        return this.f64501e;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public BluetoothDevice getTargetDevice() {
        return this.f64504h;
    }

    public boolean isDeviceAuthPass(BluetoothDevice bluetoothDevice) {
        return !this.f64503g.isUseAuthDevice() || this.f64501e.isAuthBtDevice(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public void registerOnRcspCallback(OnRcspCallback onRcspCallback) {
        this.f64502f.addCallback(onRcspCallback);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public void release() {
        this.f64500d.destroy();
        this.f64501e.clear();
        this.f64502f.release();
        ICmdSnGenerator iCmdSnGenerator = this.f64506j;
        if (iCmdSnGenerator != null) {
            if (iCmdSnGenerator instanceof SnGenerator) {
                ((SnGenerator) iCmdSnGenerator).destroy();
            }
            this.f64506j = null;
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public <T extends CommandBase<? extends BaseParameter, ? extends CommonResponse>> void sendCommandAsync(BluetoothDevice bluetoothDevice, T t10, int i10, CommandCallback<T> commandCallback) {
        m62016a(bluetoothDevice, t10, 1, i10, commandCallback);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public <T extends CommandBase<? extends BaseParameter, ? extends CommonResponse>> void sendCommandResponse(BluetoothDevice bluetoothDevice, T t10, CommandCallback<T> commandCallback) {
        m62016a(bluetoothDevice, t10, 0, getBluetoothOption().getTimeoutMs(), commandCallback);
    }

    public <T extends CommandBase<? extends BaseParameter, ? extends CommonResponse>> void sendRcspCommand(T t10, CommandCallback<T> commandCallback) {
        sendCommandAsync(getTargetDevice(), t10, getBluetoothOption().getTimeoutMs(), commandCallback);
    }

    public void syncDeviceInfo(final IActionCallback<TargetInfoResponse> iActionCallback) {
        sendRcspCommand(CommandBuilder.buildGetTargetInfoCmdForAll(), new CmdResultCallback("getDeviceInfo", new IActionCallback<TargetInfoResponse>() { // from class: com.jieli.jl_bt_ota.impl.RcspOpImpl.3
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                IActionCallback iActionCallback2 = iActionCallback;
                if (iActionCallback2 != null) {
                    iActionCallback2.onError(baseError);
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(final TargetInfoResponse targetInfoResponse) {
                if (targetInfoResponse.isSupportMD5()) {
                    RcspOpImpl.this.m62024a(new IActionCallback<String>() { // from class: com.jieli.jl_bt_ota.impl.RcspOpImpl.3.1
                        @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                        public void onError(BaseError baseError) {
                            IActionCallback iActionCallback2 = iActionCallback;
                            if (iActionCallback2 != null) {
                                iActionCallback2.onSuccess(targetInfoResponse);
                            }
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                        public void onSuccess(String str) {
                            IActionCallback iActionCallback2 = iActionCallback;
                            if (iActionCallback2 != null) {
                                iActionCallback2.onSuccess(targetInfoResponse);
                            }
                        }
                    });
                    return;
                }
                IActionCallback iActionCallback2 = iActionCallback;
                if (iActionCallback2 != null) {
                    iActionCallback2.onSuccess(targetInfoResponse);
                }
            }
        }, new IHandleResult<TargetInfoResponse, GetTargetInfoCmd>() { // from class: com.jieli.jl_bt_ota.impl.RcspOpImpl.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IHandleResult
            public TargetInfoResponse handleResult(GetTargetInfoCmd getTargetInfoCmd) {
                if (getTargetInfoCmd == null) {
                    return null;
                }
                TargetInfoResponse targetInfoResponse = (TargetInfoResponse) getTargetInfoCmd.getResponse();
                RcspOpImpl.this.f64501e.updateDeviceTargetInfo(RcspOpImpl.this.getTargetDevice(), targetInfoResponse);
                return targetInfoResponse;
            }

            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IHandleResult
            public int hasResult(GetTargetInfoCmd getTargetInfoCmd) {
                return 0;
            }
        }));
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IRcspOp
    public void unregisterOnRcspCallback(OnRcspCallback onRcspCallback) {
        this.f64502f.removeCallback(onRcspCallback);
    }

    public static final class CallbackManager extends BaseCallbackHelper<OnRcspCallback> {
        private CallbackManager() {
        }

        public void onConnectStateChange(final BluetoothDevice bluetoothDevice, final int i10) {
            callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.impl.k
                @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
                public final void onHandle(Object obj) {
                    ((OnRcspCallback) obj).onConnectStateChange(bluetoothDevice, i10);
                }
            });
        }

        public void onMandatoryUpgrade(final BluetoothDevice bluetoothDevice) {
            callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.impl.m
                @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
                public final void onHandle(Object obj) {
                    ((OnRcspCallback) obj).onMandatoryUpgrade(bluetoothDevice);
                }
            });
        }

        public void onRcspCommand(final BluetoothDevice bluetoothDevice, final CommandBase commandBase) {
            callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.impl.n
                @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
                public final void onHandle(Object obj) {
                    ((OnRcspCallback) obj).onRcspCommand(bluetoothDevice, commandBase);
                }
            });
        }

        public void onRcspError(final BluetoothDevice bluetoothDevice, final BaseError baseError) {
            callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.impl.l
                @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
                public final void onHandle(Object obj) {
                    ((OnRcspCallback) obj).onRcspError(bluetoothDevice, baseError);
                }
            });
        }

        public void onRcspInit(final BluetoothDevice bluetoothDevice, final boolean z10) {
            callbackEvent(new BaseCallbackHelper.ICallbackHandler() { // from class: com.jieli.jl_bt_ota.impl.o
                @Override // com.jieli.jl_bt_ota.tool.callback.BaseCallbackHelper.ICallbackHandler
                public final void onHandle(Object obj) {
                    ((OnRcspCallback) obj).onRcspInit(bluetoothDevice, z10);
                }
            });
        }
    }

    public RcspOpImpl(Context context, IBtProxy iBtProxy) {
        this(context, iBtProxy, BluetoothOTAConfigure.createDefault());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62015a(BluetoothDevice bluetoothDevice, int i10) {
        this.f64502f.onConnectStateChange(bluetoothDevice, i10);
        if (i10 != 0) {
            if (i10 == 1) {
                m62014a(bluetoothDevice);
                return;
            } else if (i10 != 2) {
                return;
            }
        }
        m62027b(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62018a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (!isDeviceAuthPass(bluetoothDevice)) {
            this.f64500d.handleAuthData(bluetoothDevice, bArr);
            return;
        }
        if (this.f64505i == null) {
            JL_Log.m62338i(this.f64497a, "onReceiveDeviceData", "No data processor.");
            return;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        ReceivedDataInfo receivedDataInfo = new ReceivedDataInfo(bluetoothDevice, bArr);
        if (deviceInfo != null && deviceInfo.getSendMtu() > 0) {
            receivedDataInfo.setDeviceSendMtu(deviceInfo.getSendMtu());
        }
        this.f64505i.addRecvData(receivedDataInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62014a(final BluetoothDevice bluetoothDevice) {
        m62030d(bluetoothDevice);
        if (!isDeviceAuthPass(bluetoothDevice)) {
            this.f64500d.stopAuth(bluetoothDevice, false);
            if (this.f64500d.startAuth(bluetoothDevice)) {
                return;
            }
            this.f64502f.onRcspError(bluetoothDevice, OTAError.buildError(20481));
            return;
        }
        if (this.f64505i == null) {
            this.f64505i = new RcspDataHandler(this.f64499c, new OnDataHandlerListener() { // from class: com.jieli.jl_bt_ota.impl.RcspOpImpl.5
                @Override // com.jieli.jl_bt_ota.interfaces.command.OnDataHandlerListener
                public void onRCSPError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    RcspOpImpl.this.f64502f.onRcspError(bluetoothDevice2, baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.command.OnDataHandlerListener
                public void onReceivedCmd(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    RcspOpImpl.this.f64502f.onRcspCommand(bluetoothDevice2, commandBase);
                }
            });
        }
        syncDeviceInfo(new IActionCallback<TargetInfoResponse>() { // from class: com.jieli.jl_bt_ota.impl.RcspOpImpl.6
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                RcspOpImpl.this.f64502f.onRcspError(bluetoothDevice, baseError);
                RcspOpImpl.this.f64502f.onRcspInit(bluetoothDevice, false);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(TargetInfoResponse targetInfoResponse) {
                RcspOpImpl.this.m62017a(bluetoothDevice, targetInfoResponse);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m62013a() {
        JL_Log.m62338i(this.f64497a, "releaseDataHandler", "dataHandler : " + this.f64505i);
        if (this.f64505i == null) {
            return;
        }
        this.f64505i.release();
        this.f64505i = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62024a(IActionCallback<String> iActionCallback) {
        sendRcspCommand(new GetDevMD5Cmd(), new CmdResultCallback("getMD5", iActionCallback, new IHandleResult<String, GetDevMD5Cmd>() { // from class: com.jieli.jl_bt_ota.impl.RcspOpImpl.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IHandleResult
            public String handleResult(GetDevMD5Cmd getDevMD5Cmd) {
                if (getDevMD5Cmd == null || getDevMD5Cmd.getResponse() == 0) {
                    return "";
                }
                String md5 = ((GetDevMD5Response) getDevMD5Cmd.getResponse()).getMd5();
                RcspOpImpl.this.f64501e.updateDeviceMD5(RcspOpImpl.this.getTargetDevice(), md5);
                return md5;
            }

            @Override // com.jieli.jl_bt_ota.interfaces.rcsp.IHandleResult
            public int hasResult(GetDevMD5Cmd getDevMD5Cmd) {
                return 0;
            }
        }));
    }

    /* JADX INFO: renamed from: a */
    private void m62025a(BaseError baseError, CommandCallback<?> commandCallback) {
        if (baseError == null) {
            return;
        }
        JL_Log.m62342w(this.f64497a, "cbCommandError", "callback : " + commandCallback + ", " + baseError);
        if (commandCallback != null) {
            commandCallback.onErrCode(baseError);
        } else {
            this.f64502f.onRcspError(getTargetDevice(), baseError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62017a(BluetoothDevice bluetoothDevice, TargetInfoResponse targetInfoResponse) {
        if (bluetoothDevice == null || targetInfoResponse == null) {
            return;
        }
        if (!targetInfoResponse.isMandatoryUpgrade() && (!targetInfoResponse.isSupportReuseSpaceOTA() || targetInfoResponse.getExpandMode() != 3)) {
            this.f64502f.onRcspInit(bluetoothDevice, true);
        } else {
            this.f64502f.onRcspInit(bluetoothDevice, true);
            this.f64502f.onMandatoryUpgrade(bluetoothDevice);
        }
    }
}
