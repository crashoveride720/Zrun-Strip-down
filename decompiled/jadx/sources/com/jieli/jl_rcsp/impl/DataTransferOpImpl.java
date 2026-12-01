package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.data.IDataTransferOp;
import com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback;
import com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataTransferCmd;
import com.jieli.jl_rcsp.model.data.DataParams;
import com.jieli.jl_rcsp.model.data.ReadDataCache;
import com.jieli.jl_rcsp.model.data.ReadParams;
import com.jieli.jl_rcsp.model.data.SendDataCache;
import com.jieli.jl_rcsp.model.data.SendParams;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: loaded from: classes4.dex */
public class DataTransferOpImpl extends BasicFunction implements IDataTransferOp {
    public static int WAITING_FOR_DATA_TIMEOUT = 20000;

    /* JADX INFO: renamed from: f */
    public static volatile DataTransferOpImpl f64883f = null;

    /* JADX INFO: renamed from: g */
    public static final int f64884g = 5237;

    /* JADX INFO: renamed from: a */
    public final CallbackManager f64885a;

    /* JADX INFO: renamed from: b */
    public volatile SendDataCache f64886b;

    /* JADX INFO: renamed from: c */
    public volatile ReadDataCache f64887c;

    /* JADX INFO: renamed from: d */
    public final Handler f64888d;

    /* JADX INFO: renamed from: e */
    public final OnRcspCallback f64889e;

    public DataTransferOpImpl(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_rcsp.impl.a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f65037a.m62442a(message);
            }
        });
        this.f64888d = handler;
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.7
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i10) {
                if (i10 != 1) {
                    BaseError baseError = new BaseError(8192, "Device is not connected.");
                    DataTransferOpImpl.this.m62435a(baseError);
                    DataTransferOpImpl.this.m62432a(bluetoothDevice, baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase == null || commandBase.getId() != 48) {
                    return;
                }
                DataTransferCmd dataTransferCmd = (DataTransferCmd) commandBase;
                JL_Log.m62984d(DataTransferOpImpl.this.tag, "onRcspCommand", "" + dataTransferCmd);
                if (dataTransferCmd.getParam() instanceof DataTransferCmd.SendDataParam) {
                    DataTransferOpImpl.this.m62434a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.SendDataParam) dataTransferCmd.getParam());
                } else if (dataTransferCmd.getParam() instanceof DataTransferCmd.ReadDataParam) {
                    DataTransferOpImpl.this.m62433a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.DataTransferParam) dataTransferCmd.getParam());
                } else if (dataTransferCmd.getParam() instanceof DataTransferCmd.DataTransferParam) {
                    DataTransferOpImpl.this.m62433a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.DataTransferParam) dataTransferCmd.getParam());
                }
            }
        };
        this.f64889e = onRcspCallback;
        this.f64885a = new CallbackManager(handler);
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    private BluetoothDevice getConnectedDevice() {
        return this.mRcspOp.getConnectedDevice();
    }

    public static DataTransferOpImpl instance(RcspOpImpl rcspOpImpl) {
        if (f64883f == null) {
            synchronized (DataTransferOpImpl.class) {
                try {
                    if (f64883f == null) {
                        f64883f = new DataTransferOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f64883f;
    }

    /* JADX INFO: renamed from: a */
    public final void m62433a(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd, DataTransferCmd.DataTransferParam dataTransferParam) {
        int i10;
        if (dataTransferCmd == null || dataTransferParam == null) {
            return;
        }
        if (!m62441a()) {
            dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(new DataTransferCmd.DataTransferResponse(dataTransferParam.getType(), true, dataTransferParam.getSeq(), 7, m62420a(7).getBytes()).getParamData()));
            dataTransferCmd.setStatus(0);
            this.mRcspOp.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
            return;
        }
        this.f64888d.removeMessages(f64884g);
        byte[] data = dataTransferParam.getData();
        short sCRC16 = CryptoUtil.CRC16(data, (short) 0);
        JL_Log.m62984d(this.tag, "handleDataEvent", RcspUtil.formatString("device give crc = %d, hex --> %s, app count crc = %d, hex --> %s", Short.valueOf(dataTransferParam.getCrc()), Integer.toHexString(dataTransferParam.getCrc()), Short.valueOf(sCRC16), Integer.toHexString(sCRC16)));
        int i11 = 1;
        if (sCRC16 == dataTransferParam.getCrc()) {
            JL_Log.m62984d(this.tag, "handleDataEvent", RcspUtil.formatString("device give seq = %d, app count seq = %d", Integer.valueOf(dataTransferParam.getSeq()), Integer.valueOf(this.f64887c.getSeq() + 1)));
            if (this.f64887c.getSeq() + 1 == dataTransferParam.getSeq()) {
                boolean zPutData = this.f64887c.putData(data);
                JL_Log.m62984d(this.tag, "handleDataEvent", "write data result : " + zPutData + ", data size = " + data.length);
                if (zPutData) {
                    this.f64887c.setOffset(dataTransferParam.getOffset());
                    this.f64887c.setSeq(dataTransferParam.getSeq());
                    if (dataTransferParam.isEnd()) {
                        short sCRC17 = CryptoUtil.CRC16(this.f64887c.getOutputData(), (short) 0);
                        JL_Log.m62990i(this.tag, "handleDataEvent", RcspUtil.formatString("Checking Data Integrity. totalCrc : %d, hex --> %s, device give data crc = %d, hex --> %s.", Short.valueOf(sCRC17), Integer.toHexString(sCRC17), Short.valueOf(this.f64887c.getCrc()), Integer.toHexString(this.f64887c.getCrc())));
                        if (sCRC17 != this.f64887c.getCrc()) {
                        }
                    }
                    i10 = 0;
                } else {
                    i11 = 6;
                }
            } else {
                i11 = 2;
            }
            i10 = i11;
        } else {
            i10 = i11;
        }
        DataTransferCmd.DataTransferResponse dataTransferResponse = new DataTransferCmd.DataTransferResponse(dataTransferParam.getType(), dataTransferParam.isEnd(), dataTransferParam.getSeq(), i10, m62420a(i10).getBytes());
        JL_Log.m62984d(this.tag, "handleDataEvent", "result = " + i10);
        dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(dataTransferResponse.getParamData()));
        dataTransferCmd.setStatus(0);
        this.mRcspOp.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
        if (i10 != 0) {
            m62432a(bluetoothDevice, RcspErrorCode.buildJsonError(48, dataTransferCmd.getOpCodeSn(), 12293, i10, RcspUtil.formatInt(i10)));
            return;
        }
        OnDataEventCallback callback = this.f64887c.getCallback();
        boolean zIsEnd = dataTransferParam.isEnd();
        ReadDataCache readDataCache = this.f64887c;
        if (!zIsEnd) {
            if (readDataCache.getDataLen() > 0) {
                float offset = ((this.f64887c.getOffset() + data.length) * 100.0f) / this.f64887c.getDataLen();
                if (callback != null) {
                    callback.onProgress(offset);
                }
            }
            Handler handler = this.f64888d;
            handler.sendMessageDelayed(handler.obtainMessage(f64884g, bluetoothDevice), WAITING_FOR_DATA_TIMEOUT);
            return;
        }
        byte[] bArr = (byte[]) readDataCache.getOutputData().clone();
        this.f64887c.release();
        this.f64887c = null;
        m62440a(false);
        if (callback != null) {
            callback.onProgress(100.0f);
            callback.onStop(dataTransferParam.getType(), bArr);
        }
        this.f64885a.onReceiveData(bluetoothDevice, dataTransferParam.getType(), bArr);
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void addListener(OnDataTransferListener onDataTransferListener) {
        this.f64885a.registerCallback(onDataTransferListener);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m62443b() {
        return this.f64886b != null;
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void cancelDataTransfer(OnOperationCallback<Boolean> onOperationCallback) {
        if (onOperationCallback != null) {
            onOperationCallback.onSuccess(Boolean.FALSE);
        }
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public void destroy() {
        this.f64888d.removeMessages(f64884g);
        this.f64888d.removeCallbacksAndMessages(null);
        this.mRcspOp.unregisterOnRcspCallback(this.f64889e);
        m62435a(new BaseError(4098, "Cancel send data task."));
        this.f64885a.release();
        f64883f = null;
        super.destroy();
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public /* bridge */ /* synthetic */ RcspOpImpl getRcspOp() {
        return super.getRcspOp();
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public boolean isDataTransfer() {
        return isFunctionWorking(getConnectedDevice(), 2);
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void readLargeData(DataParams dataParams, final OnDataEventCallback onDataEventCallback) {
        if (dataParams == null) {
            if (onDataEventCallback != null) {
                onDataEventCallback.onError(new BaseError(4097, "ReadParams can not be null."));
            }
        } else if (isDataTransfer() || m62443b() || m62441a()) {
            if (onDataEventCallback != null) {
                onDataEventCallback.onError(new BaseError(4352, "Data task is in progress."));
            }
        } else {
            DataTransferCmd.ReadDataParam readDataParam = new DataTransferCmd.ReadDataParam(dataParams.getDataType(), dataParams.getVersion(), dataParams.getSendLimit(), dataParams.getReceiveLimit());
            final BluetoothDevice connectedDevice = this.mRcspOp.getConnectedDevice();
            m62437a(readDataParam, new OnOperationCallback<DataTransferCmd.ReadDataResponse>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    OnDataEventCallback onDataEventCallback2 = onDataEventCallback;
                    if (onDataEventCallback2 != null) {
                        onDataEventCallback2.onError(baseError);
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(DataTransferCmd.ReadDataResponse readDataResponse) {
                    if (readDataResponse.getResult() != 0) {
                        onFailed(RcspErrorCode.buildJsonError(48, 12293, readDataResponse.getResult(), RcspUtil.formatInt(readDataResponse.getResult())));
                        return;
                    }
                    int maxCommunicationMtu = DeviceStatusManager.getInstance().getMaxCommunicationMtu(DataTransferOpImpl.this.mRcspOp.getConnectedDevice());
                    if (readDataResponse.getSendDataLimit() >= maxCommunicationMtu) {
                        onFailed(new BaseError(4097, RcspUtil.formatString("Data sending limit exceeded the protocol MTU[%d] range.", Integer.valueOf(maxCommunicationMtu))));
                        return;
                    }
                    DataTransferOpImpl.this.f64887c = new ReadDataCache(new ReadParams(readDataResponse.getType(), readDataResponse.getVersion(), readDataResponse.getSendDataLimit(), readDataResponse.getReceiveDataLimit(), readDataResponse.getDataLen(), readDataResponse.getCrc()));
                    DataTransferOpImpl.this.f64887c.setCallback(onDataEventCallback);
                    DataTransferOpImpl.this.m62440a(true);
                    if (DataTransferOpImpl.this.f64887c.getCallback() != null) {
                        DataTransferOpImpl.this.f64887c.getCallback().onBegin(0);
                    }
                    DataTransferOpImpl.this.f64888d.sendMessageDelayed(DataTransferOpImpl.this.f64888d.obtainMessage(DataTransferOpImpl.f64884g, connectedDevice), DataTransferOpImpl.WAITING_FOR_DATA_TIMEOUT);
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void removeListener(OnDataTransferListener onDataTransferListener) {
        this.f64885a.unregisterCallback(onDataTransferListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.data.IDataTransferOp
    public void sendLargeData(SendParams sendParams, OnDataEventCallback onDataEventCallback) {
        if (sendParams == null) {
            if (onDataEventCallback != null) {
                onDataEventCallback.onError(new BaseError(4097, "SendDataParam can not be null."));
            }
        } else if (isDataTransfer() || m62443b()) {
            if (onDataEventCallback != null) {
                onDataEventCallback.onError(new BaseError(4352, WatchError.getErrorDesc(4352)));
            }
        } else {
            this.f64886b = new SendDataCache(sendParams, onDataEventCallback);
            m62440a(true);
            m62438a(new DataTransferCmd.SendDataParam(sendParams.getDataType(), sendParams.getVersion(), sendParams.getDataLen(), sendParams.getDataCrc(), sendParams.getSendLimit(), sendParams.getReceiveLimit()), new OnOperationCallback<DataTransferCmd.SendDataResponse>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.1
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    DataTransferOpImpl.this.m62435a(baseError);
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(DataTransferCmd.SendDataResponse sendDataResponse) {
                    if (sendDataResponse.getResult() != 0) {
                        onFailed(RcspErrorCode.buildJsonError(48, 12293, sendDataResponse.getResult(), RcspUtil.formatInt(sendDataResponse.getResult())));
                        return;
                    }
                    if (DataTransferOpImpl.this.isDataTransfer() && DataTransferOpImpl.this.m62443b()) {
                        int maxReceiveMtu = DeviceStatusManager.getInstance().getMaxReceiveMtu(DataTransferOpImpl.this.mRcspOp.getConnectedDevice());
                        if (sendDataResponse.getReceiveDataLimit() >= maxReceiveMtu) {
                            onFailed(new BaseError(4097, RcspUtil.formatString("Data Receiving limit exceeded the protocol MTU[%d] range.", Integer.valueOf(maxReceiveMtu))));
                            return;
                        }
                        DataTransferOpImpl.this.f64886b.setSendLimit(sendDataResponse.getSendDataLimit());
                        DataTransferOpImpl.this.f64886b.setReceiveLimit(sendDataResponse.getReceiveDataLimit());
                        DataTransferOpImpl.this.f64886b.setOffset(0);
                        DataTransferOpImpl.this.f64886b.setSeq(-1);
                        if (DataTransferOpImpl.this.f64886b.getCallback() != null) {
                            DataTransferOpImpl.this.f64886b.getCallback().onBegin(1);
                        }
                        DataTransferOpImpl dataTransferOpImpl = DataTransferOpImpl.this;
                        dataTransferOpImpl.m62439a(dataTransferOpImpl.f64886b);
                    }
                }
            });
        }
    }

    public static class CallbackManager extends BaseCallbackManager<OnDataTransferListener> implements OnDataTransferListener {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
        public void onError(final BluetoothDevice bluetoothDevice, final BaseError baseError) {
            callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.impl.b
                @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
                public final void onPost(Object obj) {
                    ((OnDataTransferListener) obj).onError(bluetoothDevice, baseError);
                }
            });
        }

        @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
        public void onReceiveData(final BluetoothDevice bluetoothDevice, final int i10, final byte[] bArr) {
            callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.impl.c
                @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
                public final void onPost(Object obj) {
                    ((OnDataTransferListener) obj).onReceiveData(bluetoothDevice, i10, bArr);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean m62442a(Message message) {
        if (message == null) {
            return false;
        }
        if (5237 != message.what) {
            return true;
        }
        Object obj = message.obj;
        if (!(obj instanceof BluetoothDevice)) {
            return true;
        }
        m62432a((BluetoothDevice) obj, new BaseError(12290, "Waiting for data timeout."));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62441a() {
        return this.f64887c != null;
    }

    /* JADX INFO: renamed from: a */
    public final void m62440a(boolean z10) {
        updateFunctionState(getConnectedDevice(), 2, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m62435a(BaseError baseError) {
        if (baseError != null && m62443b()) {
            OnDataEventCallback callback = this.f64886b.getCallback();
            this.f64886b.release();
            this.f64886b = null;
            m62440a(false);
            JL_Log.m62994w(this.tag, "onSendError", "device : " + getConnectedDevice() + ", " + baseError);
            if (callback != null) {
                callback.onError(baseError);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62432a(BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (baseError != null && m62441a()) {
            OnDataEventCallback callback = this.f64887c.getCallback();
            this.f64888d.removeMessages(f64884g);
            this.f64887c.release();
            this.f64887c = null;
            m62440a(false);
            JL_Log.m62994w(this.tag, "onReadError", "device : " + bluetoothDevice + ", " + baseError);
            if (callback != null) {
                callback.onError(baseError);
            }
            this.f64885a.onError(bluetoothDevice, baseError);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62439a(SendDataCache sendDataCache) {
        if (sendDataCache == null || !isDataTransfer()) {
            return;
        }
        int receiveLimit = sendDataCache.getReceiveLimit();
        boolean z10 = sendDataCache.getOffset() + receiveLimit >= sendDataCache.getDataLen();
        int iMin = Math.min(sendDataCache.getDataLen() - sendDataCache.getOffset(), receiveLimit);
        byte[] bArr = new byte[iMin];
        System.arraycopy(sendDataCache.getData(), sendDataCache.getOffset(), bArr, 0, iMin);
        short sCRC16 = CryptoUtil.CRC16(bArr, (short) 0);
        sendDataCache.setSeq(sendDataCache.getSeq() + 1);
        DataTransferCmd.DataTransferParam dataTransferParam = new DataTransferCmd.DataTransferParam(sendDataCache.getDataType(), z10, sendDataCache.getSeq(), sCRC16, sendDataCache.getOffset(), bArr);
        sendDataCache.setOffset(sendDataCache.getOffset() + iMin);
        m62436a(dataTransferParam, new OnOperationCallback<DataTransferCmd.DataTransferResponse>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.3
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                DataTransferOpImpl.this.m62435a(baseError);
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(DataTransferCmd.DataTransferResponse dataTransferResponse) {
                String str;
                if (dataTransferResponse.getResult() != 0) {
                    try {
                        str = (dataTransferResponse.getMessage() == null || dataTransferResponse.getMessage().length <= 0) ? "" : new String(dataTransferResponse.getMessage());
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    onFailed(RcspErrorCode.buildJsonError(48, 12293, dataTransferResponse.getResult(), str));
                    return;
                }
                if (DataTransferOpImpl.this.isDataTransfer() && DataTransferOpImpl.this.m62443b()) {
                    boolean zIsEnd = dataTransferResponse.isEnd();
                    DataTransferOpImpl dataTransferOpImpl = DataTransferOpImpl.this;
                    if (!zIsEnd) {
                        if (dataTransferOpImpl.f64886b.getDataLen() > 0) {
                            float offset = (DataTransferOpImpl.this.f64886b.getOffset() * 100.0f) / DataTransferOpImpl.this.f64886b.getDataLen();
                            if (DataTransferOpImpl.this.f64886b.getCallback() != null) {
                                DataTransferOpImpl.this.f64886b.getCallback().onProgress(offset);
                            }
                        }
                        DataTransferOpImpl dataTransferOpImpl2 = DataTransferOpImpl.this;
                        dataTransferOpImpl2.m62439a(dataTransferOpImpl2.f64886b);
                        return;
                    }
                    OnDataEventCallback callback = dataTransferOpImpl.f64886b.getCallback();
                    int dataType = DataTransferOpImpl.this.f64886b.getDataType();
                    byte[] data = DataTransferOpImpl.this.f64886b.getData();
                    DataTransferOpImpl.this.f64886b.release();
                    DataTransferOpImpl.this.f64886b = null;
                    DataTransferOpImpl.this.m62440a(false);
                    if (callback != null) {
                        callback.onProgress(100.0f);
                        callback.onStop(dataType, data);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m62434a(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd, DataTransferCmd.SendDataParam sendDataParam) {
        if (dataTransferCmd == null || sendDataParam == null) {
            return;
        }
        if (m62441a()) {
            dataTransferCmd.setParam(null);
            dataTransferCmd.setStatus(3);
            this.mRcspOp.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
            return;
        }
        JL_Log.m62984d(this.tag, "handleDataParam", "" + sendDataParam);
        DataTransferCmd.SendDataResponse sendDataResponse = new DataTransferCmd.SendDataResponse(sendDataParam.getWay(), sendDataParam.getType(), sendDataParam.getVersion(), 0, sendDataParam.getSendDataLimit(), sendDataParam.getReceiveDataLimit());
        JL_Log.m62984d(this.tag, "handleDataParam", sendDataResponse + "\n data = " + CHexConver.byte2HexStr(sendDataResponse.getParamData()));
        dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(sendDataResponse.getParamData()));
        dataTransferCmd.setStatus(0);
        this.mRcspOp.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
        this.f64887c = new ReadDataCache(new ReadParams(sendDataParam.getType(), sendDataParam.getVersion(), sendDataParam.getSendDataLimit(), sendDataParam.getReceiveDataLimit(), sendDataParam.getDataLen(), sendDataParam.getCrc()));
        m62440a(true);
        Handler handler = this.f64888d;
        handler.sendMessageDelayed(handler.obtainMessage(f64884g, bluetoothDevice), WAITING_FOR_DATA_TIMEOUT);
    }

    /* JADX INFO: renamed from: a */
    public final void m62438a(DataTransferCmd.SendDataParam sendDataParam, OnOperationCallback<DataTransferCmd.SendDataResponse> onOperationCallback) {
        if (sendDataParam != null) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DataTransferCmd(sendDataParam), new CustomRcspActionCallback("sendDataParam", onOperationCallback, new IHandleResult<DataTransferCmd.SendDataResponse, DataTransferCmd>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.4
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public DataTransferCmd.SendDataResponse handleResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    if (dataTransferCmd != null && dataTransferCmd.getStatus() == 0 && (dataTransferCmd.getResponse() instanceof DataTransferCmd.SendDataResponse)) {
                        return (DataTransferCmd.SendDataResponse) dataTransferCmd.getResponse();
                    }
                    return null;
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    return 0;
                }
            }));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4097, "SendDataParam can not be null."));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62437a(DataTransferCmd.ReadDataParam readDataParam, OnOperationCallback<DataTransferCmd.ReadDataResponse> onOperationCallback) {
        if (readDataParam != null) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DataTransferCmd(readDataParam), new CustomRcspActionCallback("readDataParam", onOperationCallback, new IHandleResult<DataTransferCmd.ReadDataResponse, DataTransferCmd>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.5
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public DataTransferCmd.ReadDataResponse handleResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    if (dataTransferCmd != null && dataTransferCmd.getStatus() == 0 && (dataTransferCmd.getResponse() instanceof DataTransferCmd.ReadDataResponse)) {
                        return (DataTransferCmd.ReadDataResponse) dataTransferCmd.getResponse();
                    }
                    return null;
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    return 0;
                }
            }));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4097, "ReadDataParam can not be null."));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62436a(DataTransferCmd.DataTransferParam dataTransferParam, OnOperationCallback<DataTransferCmd.DataTransferResponse> onOperationCallback) {
        if (dataTransferParam != null) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DataTransferCmd(dataTransferParam), new CustomRcspActionCallback("sendDataBlock", onOperationCallback, new IHandleResult<DataTransferCmd.DataTransferResponse, DataTransferCmd>() { // from class: com.jieli.jl_rcsp.impl.DataTransferOpImpl.6
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public DataTransferCmd.DataTransferResponse handleResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    if (dataTransferCmd != null && dataTransferCmd.getStatus() == 0 && (dataTransferCmd.getResponse() instanceof DataTransferCmd.DataTransferResponse)) {
                        return (DataTransferCmd.DataTransferResponse) dataTransferCmd.getResponse();
                    }
                    return null;
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd) {
                    return 0;
                }
            }));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4097, "DataTransferParam can not be null."));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62431a(int i10, OnOperationCallback<Boolean> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DataTransferCmd(new DataTransferCmd.CancelTransferParam(i10)), new BooleanRcspActionCallback("cancelTransfer", onOperationCallback));
    }

    /* JADX INFO: renamed from: a */
    public static String m62420a(int i10) {
        switch (i10) {
            case 0:
                return "Successful.";
            case 1:
                return "CRC error.";
            case 2:
                return "Sequence error.";
            case 3:
                return "Data type is not supported.";
            case 4:
                return "Transfer way is not supported.";
            case 5:
                return "Data length is out of bounds.";
            case 6:
                return "Read/write Data Exception.";
            case 7:
                return "Missing parameter configuration.";
            default:
                return "";
        }
    }
}
