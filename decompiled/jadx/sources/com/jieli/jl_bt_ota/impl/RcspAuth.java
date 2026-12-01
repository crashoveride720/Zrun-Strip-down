package com.jieli.jl_bt_ota.impl;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Keep;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.jieli.jl_bt_ota.interfaces.JieLiLibLoader;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.qix.library.command.CommandCode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class RcspAuth {
    public static int AUTH_RETRY_COUNT = 2;
    private static final long DEFAULT_AUTH_TIMEOUT = 3000;
    private static long DELAY_AUTH_WAITING_TIME = 3000;
    public static final int ERR_AUTH_DATA_CHECK = 40980;
    public static final int ERR_AUTH_DATA_SEND = 40979;
    public static final int ERR_AUTH_DEVICE_TIMEOUT = 40977;
    public static final int ERR_AUTH_USER_STOP = 40978;
    public static final int ERR_NONE = 0;
    private static final long MIN_AUTH_INTERVAL = 500;
    private static final int MSG_AUTH_DEVICE_TIMEOUT = 18;
    private static final int MSG_SEND_AUTH_DATA_TIMEOUT = 17;
    private static final long OP_DELAY = 50;
    private static final String TAG = "RcspAuth";
    private static volatile boolean mIsLibLoaded = false;
    public static final JieLiLibLoader sLocalLibLoader = new JieLiLibLoader() { // from class: com.jieli.jl_bt_ota.impl.h
        @Override // com.jieli.jl_bt_ota.interfaces.JieLiLibLoader
        public final void loadLibrary(String str) {
            System.loadLibrary(str);
        }
    };
    private boolean isLibInit;
    private final Map<String, AuthTask> mAuthTaskMap = Collections.synchronizedMap(new HashMap());
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_bt_ota.impl.RcspAuth.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 17) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) message.obj;
                AuthTask authTask = (AuthTask) RcspAuth.this.mAuthTaskMap.get(bluetoothDevice.getAddress());
                if (authTask == null) {
                    return false;
                }
                if (authTask.getRetryNum() < RcspAuth.AUTH_RETRY_COUNT) {
                    authTask.setRetryNum(authTask.getRetryNum() + 1);
                    RcspAuth.this.sendAuthDataToDevice(authTask.getDevice(), authTask.getRandomData());
                    RcspAuth.this.mHandler.removeMessages(18);
                    RcspAuth.this.mHandler.sendMessageDelayed(RcspAuth.this.mHandler.obtainMessage(17, bluetoothDevice), RcspAuth.DELAY_AUTH_WAITING_TIME);
                } else {
                    RcspAuth.this.onAuthFailed(bluetoothDevice, 40977);
                }
            } else if (i10 == 18) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) message.obj;
                AuthTask authTask2 = (AuthTask) RcspAuth.this.mAuthTaskMap.get(bluetoothDevice2.getAddress());
                if (authTask2 != null && !authTask2.isAuthDevice()) {
                    RcspAuth.this.onAuthFailed(bluetoothDevice2, 40977);
                }
            }
            return true;
        }
    });
    private final OnRcspAuthListener mListener;
    private final IRcspAuthOp mRcspAuthOp;

    public static class AuthTask {

        /* JADX INFO: renamed from: a */
        private BluetoothDevice f64492a;

        /* JADX INFO: renamed from: b */
        private boolean f64493b;

        /* JADX INFO: renamed from: c */
        private boolean f64494c;

        /* JADX INFO: renamed from: d */
        private byte[] f64495d;

        /* JADX INFO: renamed from: e */
        private int f64496e;

        private AuthTask() {
        }

        public BluetoothDevice getDevice() {
            return this.f64492a;
        }

        public byte[] getRandomData() {
            return this.f64495d;
        }

        public int getRetryNum() {
            return this.f64496e;
        }

        public boolean isAuthDevice() {
            return this.f64494c;
        }

        public boolean isAuthProgressResult() {
            return this.f64493b;
        }

        public void setAuthDevice(boolean z10) {
            this.f64494c = z10;
        }

        public void setAuthProgressResult(boolean z10) {
            this.f64493b = z10;
        }

        public AuthTask setDevice(BluetoothDevice bluetoothDevice) {
            this.f64492a = bluetoothDevice;
            return this;
        }

        public AuthTask setRandomData(byte[] bArr) {
            this.f64495d = bArr;
            return this;
        }

        public void setRetryNum(int i10) {
            this.f64496e = i10;
        }

        public String toString() {
            return "AuthTask{device=" + this.f64492a + ", isAuthProgressResult=" + this.f64493b + ", isAuthDevice=" + this.f64494c + ", randomData=" + CHexConver.byte2HexStr(this.f64495d) + ", retryNum=" + this.f64496e + '}';
        }
    }

    public interface IRcspAuthOp {
        boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr);
    }

    public interface OnRcspAuthListener {
        void onAuthFailed(BluetoothDevice bluetoothDevice, int i10, String str);

        void onAuthSuccess(BluetoothDevice bluetoothDevice);

        void onInitResult(boolean z10);
    }

    public RcspAuth(Context context, IRcspAuthOp iRcspAuthOp, OnRcspAuthListener onRcspAuthListener) {
        if (iRcspAuthOp == null) {
            C16412h0.m82600a("IRcspAuthOp can not be null.");
            throw null;
        }
        this.mRcspAuthOp = iRcspAuthOp;
        this.mListener = onRcspAuthListener;
        loadLibrariesOnce(null);
        boolean zNativeInit = nativeInit();
        this.isLibInit = zNativeInit;
        onInitResult(zNativeInit);
    }

    private String getErrorMsg(int i10) {
        switch (i10) {
            case 40977:
                return "Auth device timeout.";
            case 40978:
                return "User stop auth device.";
            case 40979:
                return "Failed to send data.";
            case 40980:
                return "Check auth data error.";
            default:
                return "";
        }
    }

    private byte[] getResetAuthFlagCmdData() {
        return CHexConver.hexStr2Bytes("FEDCBAC00600020001EF");
    }

    private boolean isValidAuthData(byte[] bArr) {
        byte b10;
        return (bArr == null || bArr.length == 0 || ((bArr.length != 5 || bArr[0] != 2) && (bArr.length != 17 || ((b10 = bArr[0]) != 0 && b10 != 1)))) ? false : true;
    }

    public static void loadLibrariesOnce(JieLiLibLoader jieLiLibLoader) {
        synchronized (RcspAuth.class) {
            try {
                if (!mIsLibLoaded) {
                    if (jieLiLibLoader == null) {
                        jieLiLibLoader = sLocalLibLoader;
                    }
                    jieLiLibLoader.loadLibrary(BluetoothConstant.JL_AUTH);
                    mIsLibLoaded = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void onAuthFailed(BluetoothDevice bluetoothDevice, int i10, String str) {
        JL_Log.m62336e(TAG, "onAuthFailed", CommonUtil.formatString("Device = %s,  code = %d, message = %s.", bluetoothDevice, Integer.valueOf(i10), str));
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(18);
        if (bluetoothDevice != null) {
            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        }
        OnRcspAuthListener onRcspAuthListener = this.mListener;
        if (onRcspAuthListener != null) {
            onRcspAuthListener.onAuthFailed(bluetoothDevice, i10, str);
        }
    }

    private void onAuthSuccess(BluetoothDevice bluetoothDevice) {
        JL_Log.m62342w(TAG, "onAuthSuccess", CommonUtil.formatString("Device = %s,  auth ok.", bluetoothDevice));
        if (bluetoothDevice != null) {
            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        }
        OnRcspAuthListener onRcspAuthListener = this.mListener;
        if (onRcspAuthListener != null) {
            onRcspAuthListener.onAuthSuccess(bluetoothDevice);
        }
    }

    private void onInitResult(final boolean z10) {
        if (this.mListener != null) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f64583a.mListener.onInitResult(z10);
                }
            }, OP_DELAY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bluetoothDevice == null || bArr == null) {
            return false;
        }
        boolean zSendAuthDataToDevice = this.mRcspAuthOp.sendAuthDataToDevice(bluetoothDevice, bArr);
        JL_Log.m62338i(TAG, "sendAuthDataToDevice", CommonUtil.formatString("device : %s, send ---> %s, authData : %s", bluetoothDevice, Boolean.valueOf(zSendAuthDataToDevice), CHexConver.byte2HexStr(bArr)));
        return zSendAuthDataToDevice;
    }

    public static boolean setAuthTimeout(long j10) {
        if (j10 < MIN_AUTH_INTERVAL) {
            JL_Log.m62334d(TAG, "setAuthTimeout", CommonUtil.formatString("The set time[%d] cannot be less than the minimum time[%d].", Long.valueOf(j10), Long.valueOf(MIN_AUTH_INTERVAL)));
            return false;
        }
        DELAY_AUTH_WAITING_TIME = j10;
        return true;
    }

    @Deprecated
    public void addListener(OnRcspAuthListener onRcspAuthListener) {
    }

    public void destroy() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mAuthTaskMap.clear();
        this.isLibInit = false;
        mIsLibLoaded = false;
    }

    public byte[] getAuthData(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return getEncryptedAuthData(bArr);
    }

    public byte[] getAuthOkData() {
        return new byte[]{2, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO};
    }

    public native byte[] getEncryptedAuthData(byte[] bArr);

    public native byte[] getRandomAuthData();

    public byte[] getRandomData() {
        return getRandomAuthData();
    }

    public void handleAuthData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        AuthTask authTask;
        if (bluetoothDevice == null || !this.isLibInit || !isValidAuthData(bArr) || (authTask = this.mAuthTaskMap.get(bluetoothDevice.getAddress())) == null || authTask.isAuthDevice()) {
            return;
        }
        String str = TAG;
        JL_Log.m62334d(str, "handleAuthData", CommonUtil.formatString("Device : %s, data : %s", bluetoothDevice, CHexConver.byte2HexStr(bArr)));
        int i10 = 40979;
        if (authTask.isAuthProgressResult()) {
            if (bArr.length == 17 && bArr[0] == 0) {
                byte[] authData = getAuthData(bArr);
                i10 = sendAuthDataToDevice(bluetoothDevice, authData) ? 0 : 40979;
                JL_Log.m62338i(str, "handleAuthData", "send ret : " + i10 + ", devAuthData : " + CHexConver.byte2HexStr(authData));
            } else {
                byte[] authOkData = getAuthOkData();
                if (bArr.length < authOkData.length) {
                    return;
                }
                int length = authOkData.length;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 0, bArr2, 0, length);
                if (!Arrays.equals(bArr2, authOkData)) {
                    return;
                }
                authTask.setAuthDevice(true);
                onAuthSuccess(bluetoothDevice);
                i10 = 0;
            }
        } else {
            if (bArr.length != 17 || bArr[0] != 1) {
                return;
            }
            byte[] authData2 = getAuthData(authTask.getRandomData());
            if (authData2 == null || !Arrays.equals(authData2, bArr)) {
                JL_Log.m62342w(str, "handleAuthData", "Data not match. authData : " + CHexConver.byte2HexStr(authData2));
                i10 = 40980;
            } else if (sendAuthDataToDevice(bluetoothDevice, getAuthOkData())) {
                i10 = 0;
            }
        }
        authTask.setAuthProgressResult(i10 == 0);
        if (i10 != 0) {
            authTask.setAuthDevice(false);
            onAuthFailed(bluetoothDevice, i10);
            return;
        }
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(18);
        if (authTask.isAuthDevice()) {
            return;
        }
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(handler.obtainMessage(18, bluetoothDevice), DELAY_AUTH_WAITING_TIME);
    }

    public native boolean nativeInit();

    @Deprecated
    public void removeListener(OnRcspAuthListener onRcspAuthListener) {
    }

    public int setDeviceConnectionLinkKey(byte[] bArr) {
        return setLinkKey(bArr);
    }

    public native int setLinkKey(byte[] bArr);

    public boolean startAuth(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !this.isLibInit) {
            return false;
        }
        if (this.mAuthTaskMap.containsKey(bluetoothDevice.getAddress())) {
            AuthTask authTask = this.mAuthTaskMap.get(bluetoothDevice.getAddress());
            if (authTask != null && (authTask.isAuthDevice() || this.mHandler.hasMessages(18))) {
                JL_Log.m62338i(TAG, "startAuth", "The device has been certified or certification of device is in progress.");
                return true;
            }
            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        }
        JL_Log.m62334d(TAG, "startAuth", "device : " + bluetoothDevice);
        AuthTask randomData = new AuthTask().setDevice(bluetoothDevice).setRandomData(getRandomData());
        this.mAuthTaskMap.put(bluetoothDevice.getAddress(), randomData);
        boolean zSendAuthDataToDevice = sendAuthDataToDevice(bluetoothDevice, getResetAuthFlagCmdData());
        if (zSendAuthDataToDevice) {
            this.mHandler.removeMessages(17);
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(17, bluetoothDevice), DELAY_AUTH_WAITING_TIME);
            SystemClock.sleep(OP_DELAY);
            zSendAuthDataToDevice = sendAuthDataToDevice(bluetoothDevice, randomData.getRandomData());
        }
        if (!zSendAuthDataToDevice) {
            onAuthFailed(bluetoothDevice, 40979);
        }
        return zSendAuthDataToDevice;
    }

    public void stopAuth(BluetoothDevice bluetoothDevice, boolean z10) {
        if (bluetoothDevice == null || !this.isLibInit) {
            return;
        }
        AuthTask authTaskRemove = this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        if (z10) {
            if (authTaskRemove != null) {
                onAuthFailed(bluetoothDevice, 40978);
            }
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(18);
        }
    }

    public void stopAuth(BluetoothDevice bluetoothDevice) {
        stopAuth(bluetoothDevice, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAuthFailed(BluetoothDevice bluetoothDevice, int i10) {
        onAuthFailed(bluetoothDevice, i10, getErrorMsg(i10));
    }
}
