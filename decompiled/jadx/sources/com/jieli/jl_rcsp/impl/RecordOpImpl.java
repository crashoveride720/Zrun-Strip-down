package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.StateCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.interfaces.record.IRecordOp;
import com.jieli.jl_rcsp.interfaces.record.OnRecordStateCallback;
import com.jieli.jl_rcsp.model.RecordParam;
import com.jieli.jl_rcsp.model.RecordState;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.speech.StartSpeechCmd;
import com.jieli.jl_rcsp.model.command.speech.StopSpeechCmd;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.model.parameter.StartSpeechParam;
import com.jieli.jl_rcsp.model.parameter.StopSpeechParam;
import com.jieli.jl_rcsp.model.response.StopSpeechResponse;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class RecordOpImpl extends BasicFunction implements IRecordOp {

    /* JADX INFO: renamed from: a */
    public final RecordState f65001a;

    /* JADX INFO: renamed from: b */
    public final CallbackManager f65002b;

    /* JADX INFO: renamed from: c */
    public final ByteArrayOutputStream f65003c;

    /* JADX INFO: renamed from: d */
    public boolean f65004d;

    /* JADX INFO: renamed from: e */
    public boolean f65005e;

    /* JADX INFO: renamed from: f */
    public boolean f65006f;

    /* JADX INFO: renamed from: g */
    public final RcspCommandCallback<CommandBase> f65007g;

    /* JADX INFO: renamed from: h */
    public final OnRcspCallback f65008h;

    public static class CallbackManager extends BaseCallbackManager<OnRecordStateCallback> implements OnRecordStateCallback {
        public CallbackManager() {
        }

        @Override // com.jieli.jl_rcsp.interfaces.record.OnRecordStateCallback
        public void onStateChange(final BluetoothDevice bluetoothDevice, final RecordState recordState) {
            callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.impl.p
                @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
                public final void onPost(Object obj) {
                    ((OnRecordStateCallback) obj).onStateChange(bluetoothDevice, recordState);
                }
            });
        }
    }

    public RecordOpImpl(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        this.f65003c = new ByteArrayOutputStream();
        this.f65004d = false;
        this.f65005e = false;
        this.f65006f = false;
        this.f65007g = new RcspCommandCallback<CommandBase>() { // from class: com.jieli.jl_rcsp.impl.RecordOpImpl.3
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                if (baseError == null) {
                    return;
                }
                RecordOpImpl.this.m62518a(bluetoothDevice, baseError.getSubCode(), baseError.getMessage());
            }
        };
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.RecordOpImpl.4
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i10) {
                if (RecordOpImpl.this.m62524a(bluetoothDevice) && RcspUtil.deviceEquals(bluetoothDevice, RecordOpImpl.this.f65001a.getDevice()) && i10 != 1) {
                    RecordOpImpl.this.m62518a(bluetoothDevice, 8192, WatchError.getErrorDesc(8192));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase == null) {
                    return;
                }
                int id2 = commandBase.getId();
                if (id2 == 4) {
                    if (RecordOpImpl.this.m62524a(bluetoothDevice)) {
                        return;
                    }
                    StartSpeechCmd startSpeechCmd = (StartSpeechCmd) commandBase;
                    StartSpeechParam startSpeechParam = (StartSpeechParam) startSpeechCmd.getParam();
                    if (startSpeechParam == null) {
                        return;
                    }
                    RecordOpImpl.this.m62520a(bluetoothDevice, new RecordParam(startSpeechParam.getType(), startSpeechParam.getFreq(), startSpeechParam.getWay()));
                    startSpeechCmd.setParam(null);
                    startSpeechCmd.setStatus(0);
                    RecordOpImpl recordOpImpl = RecordOpImpl.this;
                    recordOpImpl.mRcspOp.sendCommandResponse(bluetoothDevice, startSpeechCmd, recordOpImpl.f65007g);
                    return;
                }
                if (id2 == 5 && RecordOpImpl.this.m62524a(bluetoothDevice) && RcspUtil.deviceEquals(bluetoothDevice, RecordOpImpl.this.f65001a.getDevice())) {
                    StopSpeechCmd stopSpeechCmd = (StopSpeechCmd) commandBase;
                    StopSpeechParam stopSpeechParam = (StopSpeechParam) stopSpeechCmd.getParam();
                    if (stopSpeechParam == null) {
                        return;
                    }
                    boolean z10 = stopSpeechParam.isPlayTTS() || RecordOpImpl.this.f65006f;
                    boolean z11 = stopSpeechParam.isSyncIatText() || RecordOpImpl.this.f65004d;
                    boolean z12 = stopSpeechParam.isSyncNlpText() || RecordOpImpl.this.f65005e;
                    RecordOpImpl.this.m62519a(bluetoothDevice, stopSpeechParam.getReason(), z11, z12, z10);
                    stopSpeechCmd.setParam(new StopSpeechCmd.ReplyParam(z11, z12, z10));
                    stopSpeechCmd.setStatus(0);
                    RecordOpImpl recordOpImpl2 = RecordOpImpl.this;
                    recordOpImpl2.mRcspOp.sendCommandResponse(bluetoothDevice, stopSpeechCmd, recordOpImpl2.f65007g);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase != null) {
                    if (commandBase.getId() == 1 && RecordOpImpl.this.m62524a(bluetoothDevice) && RcspUtil.deviceEquals(bluetoothDevice, RecordOpImpl.this.f65001a.getDevice()) && (commandBase instanceof DataCmd)) {
                        DataCmd dataCmd = (DataCmd) commandBase;
                        boolean z10 = commandBase.getType() == 2;
                        DataParam param = dataCmd.getParam();
                        if (param == null || param.getXmOpCode() != 4) {
                            return;
                        }
                        RecordOpImpl.this.m62523a(bluetoothDevice, param.getData());
                        if (z10) {
                            dataCmd.setParam(null);
                            dataCmd.setStatus(0);
                            RecordOpImpl recordOpImpl = RecordOpImpl.this;
                            recordOpImpl.mRcspOp.sendCommandResponse(bluetoothDevice, commandBase, recordOpImpl.f65007g);
                        }
                    }
                }
            }
        };
        this.f65008h = onRcspCallback;
        this.f65001a = new RecordState();
        this.f65002b = new CallbackManager();
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    /* JADX INFO: renamed from: a */
    public final void m62519a(BluetoothDevice bluetoothDevice, int i10, boolean z10, boolean z11, boolean z12) {
        if (m62524a(bluetoothDevice)) {
            this.f65001a.setState(0).setVoiceDataBlock(new byte[0]).setSyncIatText(z10).setSyncNlpText(z11).setPlayTTS(z12).setReason(i10).setVoiceData(this.f65003c.toByteArray());
            this.f65003c.reset();
            m62522a(bluetoothDevice, false);
            m62521a(bluetoothDevice, this.f65001a);
            return;
        }
        JL_Log.m62994w(this.tag, "cbRecordStop", "state error. " + m62517a() + ", reason = " + i10);
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void addOnRecordStateCallback(OnRecordStateCallback onRecordStateCallback) {
        this.f65002b.registerCallback(onRecordStateCallback);
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public void destroy() {
        stopRecord(this.mRcspOp.getConnectedDevice(), 1, null);
        this.mRcspOp.unregisterOnRcspCallback(this.f65008h);
        this.f65002b.release();
        super.destroy();
    }

    public BluetoothDevice getConnectedDevice() {
        return this.mRcspOp.getConnectedDevice();
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public /* bridge */ /* synthetic */ RcspOpImpl getRcspOp() {
        return super.getRcspOp();
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public RecordState getRecordState() {
        return this.f65001a;
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void release() {
        destroy();
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void removeOnRecordStateCallback(OnRecordStateCallback onRecordStateCallback) {
        this.f65002b.unregisterCallback(onRecordStateCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void setSupportPlayTTS(boolean z10) {
        this.f65006f = z10;
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void setSupportSyncIatText(boolean z10) {
        this.f65004d = z10;
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void setSupportSyncNlpText(boolean z10) {
        this.f65005e = z10;
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void startRecord(final BluetoothDevice bluetoothDevice, RecordParam recordParam, final OnOperationCallback<Boolean> onOperationCallback) {
        if (recordParam == null) {
            if (onOperationCallback != null) {
                onOperationCallback.onFailed(new BaseError(4097, "startRecord : RecordParam is null."));
            }
        } else if (!m62524a(bluetoothDevice)) {
            m62520a(bluetoothDevice, recordParam);
            this.mRcspOp.sendRcspCommand(bluetoothDevice, new StartSpeechCmd(new StartSpeechParam(CHexConver.intToByte(recordParam.getVoiceType()), CHexConver.intToByte(recordParam.getSampleRate()), CHexConver.intToByte(recordParam.getVadWay()))), new BooleanRcspActionCallback("startRecord", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.RecordOpImpl.1
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    OnOperationCallback onOperationCallback2 = onOperationCallback;
                    if (onOperationCallback2 != null) {
                        onOperationCallback2.onFailed(baseError);
                    }
                    RecordOpImpl.this.m62518a(bluetoothDevice, baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    OnOperationCallback onOperationCallback2 = onOperationCallback;
                    if (onOperationCallback2 != null) {
                        onOperationCallback2.onSuccess(bool);
                    }
                }
            }));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(12291, "startRecord : Recording"));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void stopRecord(BluetoothDevice bluetoothDevice, final int i10, boolean z10, boolean z11, boolean z12, final OnOperationCallback<Boolean> onOperationCallback) {
        if (!m62524a(bluetoothDevice)) {
            if (onOperationCallback != null) {
                onOperationCallback.onFailed(new BaseError(4097, "Recording is not started."));
                return;
            }
            return;
        }
        this.f65004d = z10;
        this.f65005e = z11;
        this.f65006f = z12;
        StopSpeechParam stopSpeechParam = new StopSpeechParam();
        stopSpeechParam.setReason(CHexConver.intToByte(i10));
        stopSpeechParam.setSyncIatText(z10);
        stopSpeechParam.setSyncNlpText(z11);
        stopSpeechParam.setPlayTTS(z12);
        this.mRcspOp.sendRcspCommand(bluetoothDevice, new StopSpeechCmd(stopSpeechParam), new RcspCommandCallback<StopSpeechCmd>() { // from class: com.jieli.jl_rcsp.impl.RecordOpImpl.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, StopSpeechCmd stopSpeechCmd) {
                int status = stopSpeechCmd.getStatus();
                if (status != 0) {
                    if (status == 2) {
                        onErrCode(bluetoothDevice2, new BaseError(4353).setOpCode(stopSpeechCmd.getId()).setSn(stopSpeechCmd.getOpCodeSn()));
                        return;
                    } else {
                        onErrCode(bluetoothDevice2, RcspErrorCode.buildJsonError(stopSpeechCmd.getId(), stopSpeechCmd.getOpCodeSn(), 12292, status, StateCode.printResponseStatus(status)));
                        return;
                    }
                }
                StopSpeechResponse stopSpeechResponse = (StopSpeechResponse) stopSpeechCmd.getResponse();
                if (stopSpeechResponse == null) {
                    onErrCode(bluetoothDevice2, new BaseError(12289).setOpCode(stopSpeechCmd.getId()).setSn(stopSpeechCmd.getOpCodeSn()));
                } else {
                    RecordOpImpl.this.m62519a(bluetoothDevice2, i10, stopSpeechResponse.isSyncIatText() || RecordOpImpl.this.f65004d, stopSpeechResponse.isSyncNlpText() || RecordOpImpl.this.f65005e, stopSpeechResponse.isPlayTTS() || RecordOpImpl.this.f65006f);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
                RecordOpImpl.this.m62518a(bluetoothDevice2, baseError.getSubCode(), baseError.getMessage());
            }
        });
    }

    @Override // com.jieli.jl_rcsp.interfaces.record.IRecordOp
    public void stopRecord(BluetoothDevice bluetoothDevice, int i10, OnOperationCallback<Boolean> onOperationCallback) {
        stopRecord(bluetoothDevice, i10, false, false, false, onOperationCallback);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62524a(BluetoothDevice bluetoothDevice) {
        return isFunctionWorking(bluetoothDevice, 3) || m62517a() != 0;
    }

    /* JADX INFO: renamed from: a */
    public final int m62517a() {
        return this.f65001a.getState();
    }

    /* JADX INFO: renamed from: a */
    public final void m62522a(BluetoothDevice bluetoothDevice, boolean z10) {
        updateFunctionState(bluetoothDevice, 3, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m62521a(BluetoothDevice bluetoothDevice, RecordState recordState) {
        if (bluetoothDevice == null || recordState == null) {
            return;
        }
        JL_Log.m62984d(this.tag, "cbRecordState", "device : " + bluetoothDevice + ", " + recordState);
        this.f65002b.onStateChange(bluetoothDevice, recordState);
    }

    /* JADX INFO: renamed from: a */
    public final void m62520a(BluetoothDevice bluetoothDevice, RecordParam recordParam) {
        if (recordParam != null && !m62524a(bluetoothDevice)) {
            this.f65001a.setDevice(bluetoothDevice).setState(1).setRecordParam(recordParam).setVoiceData(new byte[0]);
            this.f65003c.reset();
            m62522a(bluetoothDevice, true);
            m62521a(bluetoothDevice, this.f65001a);
            return;
        }
        JL_Log.m62994w(this.tag, "cbRecordStart", "RecordParam is null or state error. " + m62517a());
    }

    /* JADX INFO: renamed from: a */
    public final void m62523a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bArr != null && bArr.length != 0 && m62524a(bluetoothDevice)) {
            try {
                this.f65003c.write(bArr);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            this.f65001a.setState(2).setVoiceDataBlock(bArr);
            m62521a(bluetoothDevice, this.f65001a);
            return;
        }
        JL_Log.m62994w(this.tag, "cbRecordWorking", "data is null or state error. " + m62517a());
    }

    /* JADX INFO: renamed from: a */
    public final void m62518a(BluetoothDevice bluetoothDevice, int i10, String str) {
        if (!m62524a(bluetoothDevice)) {
            JL_Log.m62994w(this.tag, "cbRecordError", "state error. " + m62517a() + ", code = " + i10 + ", explain = " + str);
            return;
        }
        this.f65001a.setState(0).setVoiceDataBlock(new byte[0]).setVoiceData(new byte[0]).setReason(i10).setMessage(str);
        this.f65003c.reset();
        m62522a(bluetoothDevice, false);
        m62521a(bluetoothDevice, this.f65001a);
    }
}
