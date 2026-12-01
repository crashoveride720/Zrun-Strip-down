package com.qix.library.ota;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_bt_ota.constant.JL_Constant;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.tool.DeviceReConnectManager;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_bt_ota.util.ParseDataUtil;
import com.qix.library.ota.interfaces.BleEventCallback;
import com.qix.library.ota.model.BleScanInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public final class ReConnectHelper {
    private static final long FAILED_DELAY = 3000;
    private static final int MSG_PROCESS_TASK = 2;
    private static final int MSG_RECONNECT_TIMEOUT = 1;
    private static final long SCAN_TIMEOUT = 20000;
    private final BleEventCallback bleEventCallback;
    private final Map<String, BleScanMessage> mBleAdvCache;
    private final BleManager mBtManager;
    private final Context mContext;
    private final List<ReconnectParam> mParams;
    private final Handler mUIHandler;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = ReConnectHelper.class.getSimpleName();
    private static final long RECONNECT_TIMEOUT = DeviceReConnectManager.RECONNECT_TIMEOUT;

    public static final class ReconnectParam {
        private String connectAddress;
        private final String deviceAddress;
        private final boolean isUseNewADV;

        public ReconnectParam(String str, boolean z10) {
            str.getClass();
            this.deviceAddress = str;
            this.isUseNewADV = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C15526s.m79938b(ReconnectParam.class, obj.getClass())) {
                ReconnectParam reconnectParam = (ReconnectParam) obj;
                if (this.isUseNewADV == reconnectParam.isUseNewADV && C15526s.m79938b(this.deviceAddress, reconnectParam.deviceAddress)) {
                    return true;
                }
            }
            return false;
        }

        public final String getConnectAddress() {
            return this.connectAddress;
        }

        public final String getDeviceAddress() {
            return this.deviceAddress;
        }

        public int hashCode() {
            return Objects.hash(this.deviceAddress, Boolean.valueOf(this.isUseNewADV));
        }

        public final boolean isUseNewADV() {
            return this.isUseNewADV;
        }

        public final void setConnectAddress(String str) {
            this.connectAddress = str;
        }

        public String toString() {
            return "ReconnectParam{deviceAddress='" + this.deviceAddress + "', isUseNewADV=" + this.isUseNewADV + ", connectAddress='" + this.connectAddress + "'}";
        }
    }

    public ReConnectHelper(Context context, BleManager bleManager) {
        context.getClass();
        bleManager.getClass();
        this.mContext = context;
        this.mBtManager = bleManager;
        this.mParams = new ArrayList();
        this.mBleAdvCache = new HashMap();
        this.mUIHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.qix.library.ota.e
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return ReConnectHelper.m63844a(this.f66282a, message);
            }
        });
        BleEventCallback bleEventCallback = new BleEventCallback() { // from class: com.qix.library.ota.ReConnectHelper$bleEventCallback$1
            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onAdapterChange(boolean z10) {
                if (this.this$0.isReconnecting() && z10) {
                    JL_Log.m62337i(ReConnectHelper.TAG, "onAdapterChange : bluetooth is on, try to start le scan.");
                    this.this$0.mUIHandler.sendEmptyMessage(2);
                }
            }

            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onBleConnection(BluetoothDevice bluetoothDevice, int i10) {
                if (!this.this$0.isReconnecting() || bluetoothDevice == null) {
                    return;
                }
                BleScanMessage bleScanMessage = (BleScanMessage) this.this$0.mBleAdvCache.get(bluetoothDevice.getAddress());
                if (this.this$0.isReconnectDevice(bluetoothDevice, bleScanMessage)) {
                    JL_Log.m62337i(ReConnectHelper.TAG, "onBleConnection : " + bluetoothDevice + ", status = " + i10 + ", " + bleScanMessage);
                    if (i10 == 0) {
                        JL_Log.m62337i(ReConnectHelper.TAG, "-onConnection- resume reconnect task.");
                        this.this$0.mUIHandler.sendEmptyMessage(2);
                        return;
                    }
                    if (i10 != 2) {
                        return;
                    }
                    JL_Log.m62341w(ReConnectHelper.TAG, "onBleConnection : removeParam >>> " + bluetoothDevice.getAddress());
                    ReConnectHelper reConnectHelper = this.this$0;
                    String address = bluetoothDevice.getAddress();
                    address.getClass();
                    reConnectHelper.removeParam(address);
                }
            }

            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onDiscoveryBle(BluetoothDevice bluetoothDevice, BleScanInfo bleScanInfo) {
                bleScanInfo.getClass();
                if (!this.this$0.isReconnecting() || bluetoothDevice == null) {
                    return;
                }
                BleScanMessage oTAFlagFilterWithBroad = ParseDataUtil.parseOTAFlagFilterWithBroad(bleScanInfo.getRawData(), JL_Constant.OTA_IDENTIFY);
                if (oTAFlagFilterWithBroad != null) {
                    this.this$0.mBleAdvCache.put(bluetoothDevice.getAddress(), oTAFlagFilterWithBroad);
                    JL_Log.m62333d(ReConnectHelper.TAG, "onDiscoveryBle : put data in map.");
                }
                boolean zIsReconnectDevice = this.this$0.isReconnectDevice(bluetoothDevice, oTAFlagFilterWithBroad);
                JL_Log.m62333d(ReConnectHelper.TAG, "onDiscoveryBle : " + bluetoothDevice + ", isReconnectDevice = " + zIsReconnectDevice + ", " + oTAFlagFilterWithBroad);
                if (zIsReconnectDevice) {
                    this.this$0.stopBtScan();
                    ReConnectHelper reConnectHelper = this.this$0;
                    String address = bluetoothDevice.getAddress();
                    address.getClass();
                    ReConnectHelper.ReconnectParam cacheParam = reConnectHelper.getCacheParam(address);
                    if (cacheParam != null) {
                        cacheParam.setConnectAddress(bluetoothDevice.getAddress());
                    }
                    JL_Log.m62333d(ReConnectHelper.TAG, "onDiscoveryBle : " + bluetoothDevice + ", param = " + cacheParam);
                    this.this$0.mBtManager.connectBleDevice(bluetoothDevice);
                }
            }

            @Override // com.qix.library.ota.interfaces.BleEventCallback, com.qix.library.ota.interfaces.IBleEventCallback
            public void onDiscoveryBleChange(boolean z10) {
                if (this.this$0.isReconnecting()) {
                    boolean zIsConnecting = this.this$0.mBtManager.isConnecting();
                    JL_Log.m62337i(ReConnectHelper.TAG, "onDiscoveryBleChange : " + z10 + ", isConnecting = " + zIsConnecting);
                    if (z10 || zIsConnecting) {
                        return;
                    }
                    this.this$0.mUIHandler.sendEmptyMessage(2);
                }
            }
        };
        this.bleEventCallback = bleEventCallback;
        bleManager.registerBleEventCallback(bleEventCallback);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m63844a(ReConnectHelper reConnectHelper, Message message) {
        message.getClass();
        int i10 = message.what;
        if (i10 == 1) {
            reConnectHelper.stopBtScan();
            reConnectHelper.mParams.clear();
            return true;
        }
        if (i10 == 2) {
            reConnectHelper.processReconnectTask();
            return true;
        }
        Object obj = message.obj;
        if (obj instanceof String) {
            reConnectHelper.removeParam((String) obj);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReconnectParam getCacheParam(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            return null;
        }
        BleScanMessage bleScanMessage = this.mBleAdvCache.get(str);
        Iterator it = new ArrayList(this.mParams).iterator();
        it.getClass();
        while (it.hasNext()) {
            ReconnectParam reconnectParam = (ReconnectParam) it.next();
            if (C15526s.m79938b(str, reconnectParam.getDeviceAddress()) || (bleScanMessage != null && C15526s.m79938b(reconnectParam.getDeviceAddress(), bleScanMessage.getOldBleAddress()))) {
                return reconnectParam;
            }
        }
        return null;
    }

    private final BluetoothDevice getSystemConnectedDevice() {
        List<BluetoothDevice> systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(this.mContext);
        if (systemConnectedBtDeviceList != null && !systemConnectedBtDeviceList.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
                if (isReconnectDevice(bluetoothDevice, null)) {
                    return bluetoothDevice;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isReconnectDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        boolean zM79938b = false;
        if (bluetoothDevice != null && !this.mParams.isEmpty()) {
            Iterator it = new ArrayList(this.mParams).iterator();
            it.getClass();
            while (it.hasNext()) {
                ReconnectParam reconnectParam = (ReconnectParam) it.next();
                zM79938b = (reconnectParam.isUseNewADV() && bleScanMessage != null && bleScanMessage.isOTA()) ? C15526s.m79938b(reconnectParam.getDeviceAddress(), bleScanMessage.getOldBleAddress()) : C15526s.m79938b(reconnectParam.getDeviceAddress(), bluetoothDevice.getAddress());
                if (zM79938b) {
                    break;
                }
            }
        }
        return zM79938b;
    }

    private final void processReconnectTask() {
        if (this.mBtManager.isBleScanning()) {
            this.mUIHandler.sendEmptyMessageDelayed(2, FAILED_DELAY);
            return;
        }
        BluetoothDevice systemConnectedDevice = getSystemConnectedDevice();
        if (systemConnectedDevice == null) {
            if (this.mBtManager.startLeScan(SCAN_TIMEOUT)) {
                return;
            }
            JL_Log.m62337i(TAG, "processReconnectTask : start Le scan failed.");
            this.mUIHandler.sendEmptyMessageDelayed(2, FAILED_DELAY);
            return;
        }
        String address = systemConnectedDevice.getAddress();
        address.getClass();
        ReconnectParam cacheParam = getCacheParam(address);
        if (cacheParam != null) {
            cacheParam.setConnectAddress(systemConnectedDevice.getAddress());
        }
        this.mBtManager.connectBleDevice(systemConnectedDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeParam(String str) {
        ReconnectParam cacheParam = getCacheParam(str);
        if (cacheParam == null) {
            return;
        }
        if (this.mParams.remove(cacheParam)) {
            this.mUIHandler.removeMessages(cacheParam.hashCode());
            if (this.mParams.isEmpty()) {
                this.mUIHandler.removeMessages(1);
                return;
            }
        }
        this.mUIHandler.sendEmptyMessage(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopBtScan() {
        this.mBtManager.stopLeScan();
    }

    public final boolean isMatchAddress(String str, String str2) {
        str.getClass();
        str2.getClass();
        ReconnectParam cacheParam = getCacheParam(str);
        if (cacheParam == null || !BluetoothAdapter.checkBluetoothAddress(str2)) {
            return false;
        }
        return C15526s.m79938b(str2, cacheParam.getDeviceAddress()) || C15526s.m79938b(str2, cacheParam.getConnectAddress());
    }

    public final boolean isReconnecting() {
        return this.mUIHandler.hasMessages(1);
    }

    public final boolean putParam(ReconnectParam reconnectParam) {
        if (reconnectParam == null) {
            return false;
        }
        if (this.mParams.contains(reconnectParam)) {
            return true;
        }
        if (!this.mParams.add(reconnectParam)) {
            return false;
        }
        Handler handler = this.mUIHandler;
        int iHashCode = this.mParams.hashCode();
        long j10 = RECONNECT_TIMEOUT;
        handler.sendEmptyMessageDelayed(iHashCode, j10);
        if (!isReconnecting()) {
            Handler handler2 = this.mUIHandler;
            handler2.sendMessageDelayed(handler2.obtainMessage(1, reconnectParam.getDeviceAddress()), j10 + ((long) 10000));
            this.mUIHandler.sendEmptyMessage(2);
        }
        return true;
    }

    public final void release() {
        this.mParams.clear();
        this.mBleAdvCache.clear();
        this.mUIHandler.removeCallbacksAndMessages(null);
        this.mBtManager.unregisterBleEventCallback(this.bleEventCallback);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
