package com.jieli.jl_bt_ota.impl.p255bt;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBtAssistantCallback;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.tool.callback.BtAssistantCallbackManager;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
class BluetoothBase {
    protected static final int OPERATION_TIMEOUT = 6000;

    /* JADX INFO: renamed from: a */
    private BluetoothAdapterReceiver f64521a;

    /* JADX INFO: renamed from: b */
    private BluetoothOTAConfigure f64522b;
    protected final BluetoothAdapter mBluetoothAdapter;
    protected final BtAssistantCallbackManager mCallbackManager;
    protected final Context mContext;
    protected final boolean mHasBle;
    protected String TAG = getClass().getSimpleName();
    protected final Handler mUIHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_bt_ota.impl.bt.a
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return this.f64563a.handleMessageEvent(message);
        }
    });

    public class BluetoothAdapterReceiver extends BroadcastReceiver {
        private BluetoothAdapterReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && "android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                if (intExtra2 == -1) {
                    return;
                }
                JL_Log.m62338i(BluetoothBase.this.TAG, "ACTION_STATE_CHANGED", "state : " + intExtra2 + ", prevState : " + intExtra);
                if (intExtra == intExtra2) {
                    return;
                }
                if (10 == intExtra2) {
                    BluetoothBase.this.onAdapterStatus(false);
                } else if (12 == intExtra2) {
                    BluetoothBase.this.onAdapterStatus(true);
                }
            }
        }
    }

    public BluetoothBase(Context context) {
        this.mContext = (Context) CommonUtil.checkNotNull(context, "Context can not be null.");
        CommonUtil.setMainContext(context);
        this.mHasBle = BluetoothUtil.hasBle(context);
        this.mCallbackManager = new BtAssistantCallbackManager();
        this.f64522b = BluetoothOTAConfigure.createDefault();
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        this.mBluetoothAdapter = adapter == null ? BluetoothAdapter.getDefaultAdapter() : adapter;
        m62041a();
        JL_Log.m62338i(this.TAG, "init", "clazz : " + this);
    }

    /* JADX INFO: renamed from: a */
    private void m62041a() {
        if (this.f64521a != null || this.mContext == null) {
            return;
        }
        this.f64521a = new BluetoothAdapterReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        this.mContext.registerReceiver(this.f64521a, intentFilter);
    }

    /* JADX INFO: renamed from: b */
    private void m62042b() {
        Context context;
        BluetoothAdapterReceiver bluetoothAdapterReceiver = this.f64521a;
        if (bluetoothAdapterReceiver == null || (context = this.mContext) == null) {
            return;
        }
        context.unregisterReceiver(bluetoothAdapterReceiver);
        this.f64521a = null;
    }

    public void addOnBtAssistantCallback(OnBtAssistantCallback onBtAssistantCallback) {
        this.mCallbackManager.addCallback(onBtAssistantCallback);
    }

    public void configure(BluetoothOTAConfigure bluetoothOTAConfigure) {
        if (bluetoothOTAConfigure == null) {
            return;
        }
        this.f64522b = bluetoothOTAConfigure;
    }

    public void executeTimeoutTask(int i10, BluetoothDevice bluetoothDevice, long j10) {
        removeTimeoutTask(i10);
        if (j10 < 0) {
            j10 = 0;
        }
        Handler handler = this.mUIHandler;
        if (bluetoothDevice == null) {
            handler.sendEmptyMessageDelayed(i10, j10);
        } else {
            handler.sendMessageDelayed(handler.obtainMessage(i10, bluetoothDevice), j10);
        }
    }

    public BluetoothOTAConfigure getBluetoothOption() {
        return this.f64522b;
    }

    public boolean handleMessageEvent(Message message) {
        return true;
    }

    public boolean isBluetoothEnable() {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public boolean isHasTimeoutTask(int i10) {
        return this.mUIHandler.hasMessages(i10);
    }

    public boolean isInvalidEnv(String str, BluetoothDevice bluetoothDevice) {
        if (!CommonUtil.checkHasConnectPermission(this.mContext)) {
            JL_Log.m62342w(this.TAG, str, "Missing connect permissions.");
            return true;
        }
        if (bluetoothDevice == null) {
            JL_Log.m62342w(this.TAG, str, "Device is null.");
            return true;
        }
        if (BluetoothUtil.isBluetoothEnable()) {
            return false;
        }
        JL_Log.m62342w(this.TAG, str, "Bluetooth is off.");
        return true;
    }

    public void onAdapterStatus(boolean z10) {
        this.mCallbackManager.onAdapterStatus(z10, this.mHasBle);
    }

    public String printBtDeviceInfo(BluetoothDevice bluetoothDevice, boolean z10) {
        return BluetoothUtil.printBtDeviceInfo(this.mContext, bluetoothDevice, z10);
    }

    public void release() {
        m62042b();
        this.mUIHandler.removeCallbacksAndMessages(null);
        this.mCallbackManager.release();
        JL_Log.m62338i(this.TAG, "release", "clazz : " + this);
    }

    public void removeOnBtAssistantCallback(OnBtAssistantCallback onBtAssistantCallback) {
        this.mCallbackManager.removeCallback(onBtAssistantCallback);
    }

    public void removeTimeoutTask(int i10) {
        this.mUIHandler.removeMessages(i10);
    }

    public void runOnMainThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            runnable.run();
        } else {
            this.mUIHandler.post(runnable);
        }
    }

    public String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return printBtDeviceInfo(bluetoothDevice, true);
    }
}
