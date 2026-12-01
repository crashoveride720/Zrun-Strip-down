package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback;
import com.jieli.jl_rcsp.interfaces.network.INetworkOp;
import com.jieli.jl_rcsp.interfaces.network.OnNetworkListener;
import com.jieli.jl_rcsp.interfaces.network.OnNetworkOTACallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.setting.PublicSettingsCmd;
import com.jieli.jl_rcsp.model.data.SendParams;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.settings.SettingData;
import com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkBase;
import com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkFunction;
import com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkInfo;
import com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkOTA;
import com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkOTAState;
import com.jieli.jl_rcsp.model.device.settings.p258v0.SettingFunction;
import com.jieli.jl_rcsp.model.network.OTAParam;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkOpImpl extends BasicFunction implements INetworkOp {
    public static long WAITING_END_STATE_TIMEOUT = 240000;
    public static long WAITING_START_STATE_TIMEOUT = 60000;

    /* JADX INFO: renamed from: h */
    public static volatile NetworkOpImpl f64902h = null;

    /* JADX INFO: renamed from: i */
    public static final int f64903i = 4112;

    /* JADX INFO: renamed from: a */
    public final SettingFunctionImpl f64904a;

    /* JADX INFO: renamed from: b */
    public final DataTransferOpImpl f64905b;

    /* JADX INFO: renamed from: c */
    public final CallbackManager f64906c;

    /* JADX INFO: renamed from: d */
    public Param f64907d;

    /* JADX INFO: renamed from: e */
    public final Handler f64908e;

    /* JADX INFO: renamed from: f */
    public final OnRcspCallback f64909f;

    /* JADX INFO: renamed from: g */
    public final OnSettingFunctionListener f64910g;

    public static class Param {

        /* JADX INFO: renamed from: a */
        public final BluetoothDevice f64922a;

        /* JADX INFO: renamed from: b */
        public final OnNetworkOTACallback f64923b;

        /* JADX INFO: renamed from: c */
        public byte[] f64924c;

        /* JADX INFO: renamed from: d */
        public boolean f64925d;

        public Param(BluetoothDevice bluetoothDevice, OnNetworkOTACallback onNetworkOTACallback) {
            this.f64922a = bluetoothDevice;
            this.f64923b = onNetworkOTACallback;
        }

        public OnNetworkOTACallback getCallback() {
            return this.f64923b;
        }

        public BluetoothDevice getDevice() {
            return this.f64922a;
        }

        public byte[] getOtaData() {
            return this.f64924c;
        }

        public boolean isNetworkOTA() {
            return this.f64925d;
        }

        public Param setNetworkOTA(boolean z10) {
            this.f64925d = z10;
            return this;
        }

        public Param setOtaData(byte[] bArr) {
            this.f64924c = bArr;
            return this;
        }
    }

    public NetworkOpImpl(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_rcsp.impl.d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f65043a.m62453a(message);
            }
        });
        this.f64908e = handler;
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.6
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i10) {
                if (!NetworkOpImpl.this.isNetworkOTA() || i10 == 1) {
                    return;
                }
                NetworkOpImpl.this.m62460a(8192);
            }
        };
        this.f64909f = onRcspCallback;
        OnSettingFunctionListener onSettingFunctionListener = new OnSettingFunctionListener() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.7
            @Override // com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener
            public void onSettingData(BluetoothDevice bluetoothDevice, SettingData settingData) {
            }

            @Override // com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener
            public void onSettingFunction(BluetoothDevice bluetoothDevice, SettingFunction settingFunction) {
                NetworkBase networkBase;
                if (!(settingFunction instanceof NetworkFunction) || (networkBase = ((NetworkFunction) settingFunction).getNetworkBase()) == null) {
                    return;
                }
                if (networkBase instanceof NetworkInfo) {
                    NetworkInfo networkInfo = (NetworkInfo) networkBase;
                    DeviceInfo deviceInfo = NetworkOpImpl.this.mRcspOp.getDeviceInfo(bluetoothDevice);
                    if (deviceInfo != null) {
                        deviceInfo.setNetworkInfo(networkInfo);
                    }
                    NetworkOpImpl.this.f64906c.onNetworkInfo(bluetoothDevice, networkInfo);
                    return;
                }
                if (networkBase instanceof NetworkOTAState) {
                    NetworkOTAState networkOTAState = (NetworkOTAState) networkBase;
                    NetworkOpImpl.this.f64906c.onNetworkOTAState(bluetoothDevice, networkOTAState);
                    JL_Log.m62984d(NetworkOpImpl.this.tag, "onSettingFunction", networkOTAState + ", isNetworkOTA = " + NetworkOpImpl.this.isNetworkOTA());
                    if (NetworkOpImpl.this.isNetworkOTA()) {
                        NetworkOpImpl.this.f64908e.removeMessages(4112);
                        int state = networkOTAState.getState();
                        if (state != 0) {
                            if (state != 1) {
                                return;
                            }
                            NetworkOpImpl networkOpImpl = NetworkOpImpl.this;
                            networkOpImpl.m62464a(networkOpImpl.f64907d.f64924c);
                            return;
                        }
                        int code = networkOTAState.getCode();
                        if (code == 0) {
                            NetworkOpImpl.this.f64907d.setNetworkOTA(false);
                            OnNetworkOTACallback onNetworkOTACallback = NetworkOpImpl.this.f64907d.f64923b;
                            if (onNetworkOTACallback != null) {
                                onNetworkOTACallback.onProgress(100);
                                onNetworkOTACallback.onStop();
                                return;
                            }
                            return;
                        }
                        if (code == 1) {
                            NetworkOpImpl.this.m62460a(20481);
                        } else if (code == 2) {
                            NetworkOpImpl.this.m62460a(WatchError.ERR_NETWORK_OTA_TIMEOUT);
                        } else {
                            BaseError baseErrorBuildJsonError = RcspErrorCode.buildJsonError(51, WatchError.ERR_NETWORK_OTA_UNKNOWN, networkOTAState.getCode(), RcspUtil.formatInt(networkOTAState.getCode()));
                            NetworkOpImpl.this.m62461a(baseErrorBuildJsonError.getSubCode(), baseErrorBuildJsonError.getMessage());
                        }
                    }
                }
            }
        };
        this.f64910g = onSettingFunctionListener;
        SettingFunctionImpl settingFunctionImplInstance = SettingFunctionImpl.instance(rcspOpImpl);
        this.f64904a = settingFunctionImplInstance;
        this.f64905b = DataTransferOpImpl.instance(rcspOpImpl);
        this.f64906c = new CallbackManager(handler);
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
        settingFunctionImplInstance.addOnSettingFunctionListener(onSettingFunctionListener);
    }

    private BluetoothDevice getConnectedDevice() {
        return this.mRcspOp.getConnectedDevice();
    }

    public static NetworkOpImpl instance(RcspOpImpl rcspOpImpl) {
        if (f64902h == null) {
            synchronized (NetworkOpImpl.class) {
                try {
                    if (f64902h == null) {
                        f64902h = new NetworkOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f64902h;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62463a(final String str, final OnOperationCallback onOperationCallback) {
        int i10;
        File file = new File(str);
        if (!file.exists() || !file.isFile() || file.length() == 0) {
            this.f64908e.post(new Runnable() { // from class: com.jieli.jl_rcsp.impl.g
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkOpImpl.m62451a(onOperationCallback, str);
                }
            });
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            do {
                i10 = fileInputStream.read(bArr);
                if (i10 > 0) {
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
            } while (i10 != -1);
            fileInputStream.close();
            final byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.f64908e.post(new Runnable() { // from class: com.jieli.jl_rcsp.impl.e
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkOpImpl.m62452a(onOperationCallback, byteArray);
                }
            });
            byteArrayOutputStream.close();
        } catch (IOException e10) {
            e10.printStackTrace();
            this.f64908e.post(new Runnable() { // from class: com.jieli.jl_rcsp.impl.f
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkOpImpl.m62450a(onOperationCallback, e10);
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void addOnNetworkListener(OnNetworkListener onNetworkListener) {
        this.f64906c.registerCallback(onNetworkListener);
    }

    /* JADX INFO: renamed from: b */
    public final void m62465b(int i10) {
        if (isNetworkOTA()) {
            m62462a(this.f64907d.f64922a, i10, new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.3
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    NetworkOpImpl.this.m62461a(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    if (NetworkOpImpl.this.isNetworkOTA()) {
                        NetworkInfo networkInfoM62459a = NetworkOpImpl.this.m62459a();
                        long startOtaTimeout = networkInfoM62459a == null ? NetworkOpImpl.WAITING_START_STATE_TIMEOUT : ((long) networkInfoM62459a.getStartOtaTimeout()) * 1000;
                        JL_Log.m62984d(NetworkOpImpl.this.tag, "prepareOta", "start OTA timeout = " + startOtaTimeout);
                        NetworkOpImpl.this.f64908e.removeMessages(4112);
                        NetworkOpImpl.this.f64908e.sendEmptyMessageDelayed(4112, startOtaTimeout);
                    }
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void cancelNetworkOTA(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        if (onOperationCallback != null) {
            onOperationCallback.onSuccess(Boolean.FALSE);
        }
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public void destroy() {
        cancelNetworkOTA(getConnectedDevice(), null);
        this.mRcspOp.unregisterOnRcspCallback(this.f64909f);
        this.f64904a.removeOnSettingFunctionListener(this.f64910g);
        this.f64904a.destroy();
        this.f64905b.destroy();
        this.f64906c.release();
        f64902h = null;
        super.destroy();
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public /* bridge */ /* synthetic */ RcspOpImpl getRcspOp() {
        return super.getRcspOp();
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public boolean isNetworkOTA() {
        Param param = this.f64907d;
        return param != null && param.isNetworkOTA();
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void queryNetworkInfo(final BluetoothDevice bluetoothDevice, final OnOperationCallback<Boolean> onOperationCallback) {
        this.f64904a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new NetworkFunction(0, new NetworkBase(0))), new OnOperationCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(PublicSettingsCmd.Response response) {
                if (response.getResult() == 0 && (response.getSettingData() instanceof NetworkFunction)) {
                    NetworkFunction networkFunction = (NetworkFunction) response.getSettingData();
                    if (networkFunction.getNetworkBase() instanceof NetworkInfo) {
                        NetworkInfo networkInfo = (NetworkInfo) networkFunction.getNetworkBase();
                        DeviceInfo deviceInfo = NetworkOpImpl.this.mRcspOp.getDeviceInfo(bluetoothDevice);
                        if (deviceInfo != null) {
                            deviceInfo.setNetworkInfo(networkInfo);
                        }
                        OnOperationCallback onOperationCallback2 = onOperationCallback;
                        if (onOperationCallback2 != null) {
                            onOperationCallback2.onSuccess(Boolean.TRUE);
                        }
                        NetworkOpImpl.this.f64906c.onNetworkInfo(bluetoothDevice, networkInfo);
                        return;
                    }
                }
                onFailed(RcspErrorCode.buildJsonError(51, 12293, response.getResult(), RcspUtil.formatInt(response.getResult())));
            }
        });
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void removeOnNetworkListener(OnNetworkListener onNetworkListener) {
        this.f64906c.unregisterCallback(onNetworkListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.network.INetworkOp
    public void startNetworkOTA(BluetoothDevice bluetoothDevice, OTAParam oTAParam, OnNetworkOTACallback onNetworkOTACallback) {
        if (isNetworkOTA()) {
            if (onNetworkOTACallback != null) {
                onNetworkOTACallback.onError(4352, WatchError.getErrorDesc(4352));
                return;
            }
            return;
        }
        this.f64907d = new Param(bluetoothDevice, onNetworkOTACallback).setNetworkOTA(true);
        if (onNetworkOTACallback != null) {
            onNetworkOTACallback.onStart();
        }
        if (oTAParam.getOtaData() == null || oTAParam.getOtaData().length <= 0) {
            m62466b(oTAParam.getOtaFilePath(), new OnOperationCallback<byte[]>() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    NetworkOpImpl.this.m62461a(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(byte[] bArr) {
                    NetworkOpImpl.this.f64907d.setOtaData(bArr);
                    NetworkOpImpl networkOpImpl = NetworkOpImpl.this;
                    networkOpImpl.m62465b(networkOpImpl.f64907d.getOtaData().length);
                }
            });
        } else {
            this.f64907d.setOtaData(oTAParam.getOtaData());
            m62465b(this.f64907d.getOtaData().length);
        }
    }

    public static class CallbackManager extends BaseCallbackManager<OnNetworkListener> implements OnNetworkListener {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.jl_rcsp.interfaces.network.OnNetworkListener
        public void onNetworkInfo(final BluetoothDevice bluetoothDevice, final NetworkInfo networkInfo) {
            callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.impl.i
                @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
                public final void onPost(Object obj) {
                    ((OnNetworkListener) obj).onNetworkInfo(bluetoothDevice, networkInfo);
                }
            });
        }

        @Override // com.jieli.jl_rcsp.interfaces.network.OnNetworkListener
        public void onNetworkOTAState(final BluetoothDevice bluetoothDevice, final NetworkOTAState networkOTAState) {
            callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.impl.j
                @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
                public final void onPost(Object obj) {
                    ((OnNetworkListener) obj).onNetworkOTAState(bluetoothDevice, networkOTAState);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62466b(final String str, final OnOperationCallback<byte[]> onOperationCallback) {
        new Thread(new Runnable() { // from class: com.jieli.jl_rcsp.impl.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f65050a.m62463a(str, onOperationCallback);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean m62453a(Message message) {
        if (4112 != message.what) {
            return true;
        }
        m62460a(WatchError.ERR_NETWORK_OTA_WAITING_COMMAND_TIMEOUT);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final NetworkInfo m62459a() {
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo();
        if (deviceInfo == null) {
            return null;
        }
        return deviceInfo.getNetworkInfo();
    }

    /* JADX INFO: renamed from: a */
    public final void m62460a(int i10) {
        m62461a(i10, WatchError.getErrorDesc(i10));
    }

    /* JADX INFO: renamed from: a */
    public final void m62461a(int i10, String str) {
        if (isNetworkOTA()) {
            this.f64908e.removeMessages(4112);
            this.f64907d.setNetworkOTA(false);
            OnNetworkOTACallback onNetworkOTACallback = this.f64907d.f64923b;
            if (onNetworkOTACallback != null) {
                if (i10 == 4098) {
                    onNetworkOTACallback.onCancel();
                } else {
                    onNetworkOTACallback.onError(i10, str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m62451a(OnOperationCallback onOperationCallback, String str) {
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4097, WatchError.getErrorDesc(4097) + " Error Path : " + str));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m62452a(OnOperationCallback onOperationCallback, byte[] bArr) {
        if (onOperationCallback != null) {
            onOperationCallback.onSuccess(bArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m62450a(OnOperationCallback onOperationCallback, IOException iOException) {
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(16389, WatchError.getErrorDesc(16389) + ", " + iOException.getMessage()));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62464a(byte[] bArr) {
        if (isNetworkOTA()) {
            final OnNetworkOTACallback onNetworkOTACallback = this.f64907d.f64923b;
            this.f64905b.sendLargeData(new SendParams(7, 0, 4096, 4096, bArr), new OnDataEventCallback() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.4
                @Override // com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback
                public void onBegin(int i10) {
                }

                @Override // com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback
                public void onError(BaseError baseError) {
                    NetworkOpImpl.this.m62461a(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback
                public void onProgress(float f10) {
                    int i10 = (int) f10;
                    if (i10 >= 100) {
                        i10 = 99;
                    }
                    OnNetworkOTACallback onNetworkOTACallback2 = onNetworkOTACallback;
                    if (onNetworkOTACallback2 != null) {
                        onNetworkOTACallback2.onProgress(i10);
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.data.OnDataEventCallback
                public void onStop(int i10, byte[] bArr2) {
                    NetworkInfo networkInfoM62459a = NetworkOpImpl.this.m62459a();
                    long stopOtaTimeout = networkInfoM62459a == null ? NetworkOpImpl.WAITING_END_STATE_TIMEOUT : ((long) networkInfoM62459a.getStopOtaTimeout()) * 1000;
                    JL_Log.m62984d(NetworkOpImpl.this.tag, "prepareOta", "stop OTA timeout = " + stopOtaTimeout);
                    NetworkOpImpl.this.f64908e.removeMessages(4112);
                    NetworkOpImpl.this.f64908e.sendEmptyMessageDelayed(4112, stopOtaTimeout);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62462a(BluetoothDevice bluetoothDevice, int i10, final OnOperationCallback<Boolean> onOperationCallback) {
        this.f64904a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new NetworkFunction(1, new NetworkOTA(i10))), new OnOperationCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.jl_rcsp.impl.NetworkOpImpl.5
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onFailed(RcspErrorCode.buildJsonError(51, 12293, response.getResult(), RcspUtil.formatInt(response.getResult())));
                    return;
                }
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onSuccess(Boolean.TRUE);
                }
            }
        });
    }
}
