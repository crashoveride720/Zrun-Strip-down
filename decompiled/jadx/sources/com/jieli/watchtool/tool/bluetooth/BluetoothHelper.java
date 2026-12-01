package com.jieli.watchtool.tool.bluetooth;

import android.annotation.SuppressLint;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.impl.BluetoothCore;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.jl_rcsp.impl.RcspAuth;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.watchtool.JLBluetoothHelper;
import com.jieli.watchtool.tool.config.ConfigHelper;
import com.jieli.watchtool.util.AppUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothHelper {
    private static final long DELAY_WAITING_TIME = 6000;
    private static final boolean IS_CHANGE_BLE_MTU = true;
    private static final String TAG = "BluetoothHelper";
    private static volatile BluetoothHelper instance;
    private final ConfigHelper configHelper;
    private final BluetoothManager mBluetoothOp;
    private final BluetoothEventCallback mBtEventCallback;
    private final BtEventCbManager mBtEventCbManager;
    private ChangeBleMtuTimeoutTask mChangeBleMtuTimeoutTask;
    private final RcspAuth mRcspAuth;
    private final RcspAuth.OnRcspAuthListener mRcspAuthListener;
    private final Map<String, Boolean> mAuthDeviceMap = new HashMap();
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.watchtool.tool.bluetooth.a
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return BluetoothHelper.m63143a(message);
        }
    });

    public class ChangeBleMtuTimeoutTask implements Runnable {
        private final BluetoothDevice mDevice;

        public ChangeBleMtuTimeoutTask(BluetoothDevice bluetoothDevice) {
            this.mDevice = bluetoothDevice;
        }

        public BluetoothDevice getDevice() {
            return this.mDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsConnectedDevice = BluetoothHelper.this.mBluetoothOp.isConnectedDevice(this.mDevice);
            BluetoothHelper bluetoothHelper = BluetoothHelper.this;
            if (zIsConnectedDevice) {
                bluetoothHelper.callbackDeviceConnected(this.mDevice);
            } else {
                bluetoothHelper.publishDeviceConnectionStatus(this.mDevice, 0);
            }
        }
    }

    private BluetoothHelper() {
        BluetoothEventCallback bluetoothEventCallback = new BluetoothEventCallback() { // from class: com.jieli.watchtool.tool.bluetooth.BluetoothHelper.1
            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onAdapterStatus(boolean z10, boolean z11) {
                BluetoothHelper.this.mBtEventCbManager.onAdapterStatus(z10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i10, int i11) {
                BluetoothHelper.this.mBtEventCbManager.onBleMtuChange(BluetoothHelper.this.getConnectedBluetoothGatt(bluetoothDevice), i10, i11);
                if (i11 == 0 && BluetoothHelper.this.mChangeBleMtuTimeoutTask != null && BluetoothUtil.deviceEquals(bluetoothDevice, BluetoothHelper.this.mChangeBleMtuTimeoutTask.getDevice())) {
                    BluetoothHelper.this.stopChangeBleMtu();
                    BluetoothHelper.this.callbackDeviceConnected(bluetoothDevice);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
                if (uuid.equals(BluetoothHelper.this.mBluetoothOp.getBluetoothOption().getBleServiceUUID()) && uuid2.equals(BluetoothHelper.this.mBluetoothOp.getBluetoothOption().getBleNotificationUUID())) {
                    BluetoothHelper.this.handleReceiveRawData(bluetoothDevice, bArr);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
                JL_Log.m62993w(BluetoothHelper.TAG, "onConnection >>> status = " + i10);
                BluetoothHelper bluetoothHelper = BluetoothHelper.this;
                if (i10 == 2) {
                    bluetoothHelper.handleDeviceConnectedEvent(bluetoothDevice);
                } else {
                    bluetoothHelper.publishDeviceConnectionStatus(bluetoothDevice, i10);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                BluetoothHelper.this.mBtEventCbManager.onBtDiscovery(bluetoothDevice, bleScanMessage);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onDiscoveryStatus(boolean z10, boolean z11) {
                BluetoothHelper.this.mBtEventCbManager.onBtDiscoveryStatus(z10, z11);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onError(ErrorInfo errorInfo) {
                BluetoothHelper.this.mBtEventCbManager.onError(errorInfo);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                BluetoothHelper.this.mBtEventCbManager.onShowDialog(bluetoothDevice, bleScanMessage);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onSppDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
                if (uuid.equals(BluetoothHelper.this.mBluetoothOp.getBluetoothOption().getSppUUID())) {
                    BluetoothHelper.this.handleReceiveRawData(bluetoothDevice, bArr);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
            public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
                BluetoothHelper.this.mBtEventCbManager.onSwitchConnectedDevice(bluetoothDevice);
            }
        };
        this.mBtEventCallback = bluetoothEventCallback;
        RcspAuth.OnRcspAuthListener onRcspAuthListener = new RcspAuth.OnRcspAuthListener() { // from class: com.jieli.watchtool.tool.bluetooth.BluetoothHelper.2
            @Override // com.jieli.jl_rcsp.impl.RcspAuth.OnRcspAuthListener
            public void onAuthFailed(BluetoothDevice bluetoothDevice, int i10, String str) {
                JL_Log.m62986e(BluetoothHelper.TAG, "-onAuthFailed- device : " + AppUtil.printBtDeviceInfo(bluetoothDevice) + ", code = " + i10 + ", message = " + str);
                BluetoothHelper.this.setDevAuth(bluetoothDevice, false);
                BluetoothHelper.this.disconnectDevice(bluetoothDevice);
            }

            @Override // com.jieli.jl_rcsp.impl.RcspAuth.OnRcspAuthListener
            public void onAuthSuccess(BluetoothDevice bluetoothDevice) {
                JL_Log.m62993w(BluetoothHelper.TAG, "-onAuthSuccess- device : " + AppUtil.printBtDeviceInfo(bluetoothDevice));
                BluetoothHelper.this.setDevAuth(bluetoothDevice, true);
                BluetoothHelper.this.handleDeviceConnectedEvent(bluetoothDevice);
            }

            @Override // com.jieli.jl_rcsp.impl.RcspAuth.OnRcspAuthListener
            public void onInitResult(boolean z10) {
            }
        };
        this.mRcspAuthListener = onRcspAuthListener;
        Application watchApplication = JLBluetoothHelper.getInstance().getWatchApplication();
        ConfigHelper configHelper = ConfigHelper.getInstance();
        this.configHelper = configHelper;
        BluetoothOption useDeviceAuth = BluetoothOption.createDefaultOption().setPriority(0).setScanFilterData("").setMtu(configHelper.getBleMtu()).setNeedChangeBleMtu(true).setAutoConnectBle(false).setBleScanStrategy(configHelper.isFilterDevice() ? -1 : 0).setUseMultiDevice(false).setUseDeviceAuth(configHelper.isUseDeviceAuth());
        if (!BluetoothCore.isInit()) {
            BluetoothCore.init(watchApplication, useDeviceAuth);
        }
        BluetoothManager bluetoothManager = BluetoothManager.getInstance();
        this.mBluetoothOp = bluetoothManager;
        bluetoothManager.setBluetoothOption(useDeviceAuth);
        bluetoothManager.registerBluetoothCallback(bluetoothEventCallback);
        this.mRcspAuth = new RcspAuth(new RcspAuth.IRcspAuthOp() { // from class: com.jieli.watchtool.tool.bluetooth.b
            @Override // com.jieli.jl_rcsp.impl.RcspAuth.IRcspAuthOp
            public final boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
                return this.f65799a.sendDataToDevice(bluetoothDevice, bArr);
            }
        }, onRcspAuthListener);
        RcspAuth.setAuthTimeout(5000L);
        this.mBtEventCbManager = new BtEventCbManager();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63143a(Message message) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackDeviceConnected(BluetoothDevice bluetoothDevice) {
        publishDeviceConnectionStatus(bluetoothDevice, 2);
    }

    public static BluetoothHelper getInstance() {
        if (instance == null) {
            synchronized (BluetoothHelper.class) {
                try {
                    if (instance == null) {
                        instance = new BluetoothHelper();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDeviceConnectedEvent(BluetoothDevice bluetoothDevice) {
        int bleMtu;
        int mtu;
        boolean zIsConnectedSppDevice = this.mBluetoothOp.isConnectedSppDevice(bluetoothDevice);
        String str = TAG;
        JL_Log.m62989i(str, "-handleDeviceConnectedEvent- device = " + AppUtil.printBtDeviceInfo(bluetoothDevice) + ", connectWay = " + (zIsConnectedSppDevice ? 1 : 0));
        if (!isAuthDevice(bluetoothDevice)) {
            this.mRcspAuth.stopAuth(bluetoothDevice, false);
            boolean zStartAuth = this.mRcspAuth.startAuth(bluetoothDevice);
            JL_Log.m62993w(str, "-handleDeviceConnectedEvent- startAuth = " + zStartAuth);
            if (zStartAuth) {
                return;
            }
            disconnectDevice(bluetoothDevice);
            return;
        }
        if (!zIsConnectedSppDevice && (bleMtu = this.mBluetoothOp.getBleMtu(bluetoothDevice)) != (mtu = this.mBluetoothOp.getBluetoothOption().getMtu())) {
            boolean zStartChangeMtu = startChangeMtu(bluetoothDevice, mtu);
            JL_Log.m62993w(str, "-handleDeviceConnectedEvent- startChangeMtu = " + zStartChangeMtu + ", mtu = " + bleMtu + ", change mtu = " + mtu);
            if (zStartChangeMtu) {
                return;
            }
        }
        callbackDeviceConnected(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReceiveRawData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        JL_Log.m62993w(TAG, "-handleReceiveRawData- device = " + AppUtil.printBtDeviceInfo(bluetoothDevice) + ", rawData = " + CHexConverter.byte2HexStr(bArr));
        if (isAuthDevice(bluetoothDevice)) {
            this.mBtEventCbManager.onReceiveData(bluetoothDevice, bArr);
        } else {
            this.mRcspAuth.handleAuthData(bluetoothDevice, bArr);
        }
    }

    private boolean isDevAuth(String str) {
        if (!this.mBluetoothOp.getBluetoothOption().isUseDeviceAuth()) {
            return true;
        }
        Boolean bool = this.mAuthDeviceMap.get(str);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void publishDeviceConnectionStatus(BluetoothDevice bluetoothDevice, int i10) {
        this.mBtEventCbManager.onConnection(bluetoothDevice, i10);
        if (2 == i10 || i10 == 0) {
            ChangeBleMtuTimeoutTask changeBleMtuTimeoutTask = this.mChangeBleMtuTimeoutTask;
            if (changeBleMtuTimeoutTask != null && BluetoothUtil.deviceEquals(bluetoothDevice, changeBleMtuTimeoutTask.getDevice())) {
                stopChangeBleMtu();
            }
            if (i10 != 0 || bluetoothDevice == null) {
                return;
            }
            removeDevAuth(bluetoothDevice.getAddress());
        }
    }

    private void removeDevAuth(String str) {
        this.mAuthDeviceMap.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDevAuth(BluetoothDevice bluetoothDevice, boolean z10) {
        if (bluetoothDevice == null) {
            return;
        }
        this.mAuthDeviceMap.put(bluetoothDevice.getAddress(), Boolean.valueOf(z10));
    }

    private boolean startChangeMtu(BluetoothDevice bluetoothDevice, int i10) {
        if (this.mChangeBleMtuTimeoutTask != null) {
            JL_Log.m62993w(TAG, "-startChangeMtu- Adjusting the MTU for BLE");
            return true;
        }
        boolean zRequestBleMtu = this.mBluetoothOp.requestBleMtu(bluetoothDevice, i10);
        JL_Log.m62989i(TAG, "-startChangeMtu- requestBleMtu = " + zRequestBleMtu + ", change mtu = " + i10);
        if (zRequestBleMtu) {
            ChangeBleMtuTimeoutTask changeBleMtuTimeoutTask = new ChangeBleMtuTimeoutTask(bluetoothDevice);
            this.mChangeBleMtuTimeoutTask = changeBleMtuTimeoutTask;
            this.mHandler.postDelayed(changeBleMtuTimeoutTask, DELAY_WAITING_TIME);
        }
        return zRequestBleMtu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopChangeBleMtu() {
        JL_Log.m62989i(TAG, "-stopChangeBleMtu- >>>>");
        ChangeBleMtuTimeoutTask changeBleMtuTimeoutTask = this.mChangeBleMtuTimeoutTask;
        if (changeBleMtuTimeoutTask != null) {
            this.mHandler.removeCallbacks(changeBleMtuTimeoutTask);
            this.mChangeBleMtuTimeoutTask = null;
        }
    }

    public void addBluetoothEventListener(BluetoothEventListener bluetoothEventListener) {
        this.mBtEventCbManager.addBluetoothEventListener(bluetoothEventListener);
    }

    @SuppressLint({"MissingPermission"})
    public void connectDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice remoteDevice;
        if (bluetoothDevice == null || !ConnectUtil.isHasConnectPermission(JLBluetoothHelper.getInstance().getWatchApplication())) {
            return;
        }
        int type = bluetoothDevice.getType();
        if (type == 0 || type == 3) {
            int cacheConnectWay = getCacheConnectWay(bluetoothDevice);
            if (this.configHelper.isSPPConnectWay() && cacheConnectWay == 1) {
                String mappedDeviceAddress = this.mBluetoothOp.getMappedDeviceAddress(bluetoothDevice.getAddress());
                if (BluetoothAdapter.checkBluetoothAddress(mappedDeviceAddress) && (remoteDevice = AppUtil.getRemoteDevice(mappedDeviceAddress)) != null && remoteDevice.getType() != 2 && remoteDevice.getType() != 3) {
                    bluetoothDevice = remoteDevice;
                }
            }
        }
        this.mBluetoothOp.connectBtDevice(bluetoothDevice, 0);
    }

    public boolean connectDeviceWithoutRecord(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        return this.mBluetoothOp.connectBtDeviceWithoutRecord(bluetoothDevice, 0);
    }

    public void connectHistoryRecord(HistoryRecord historyRecord) {
        if (historyRecord == null) {
            return;
        }
        this.mBluetoothOp.connectHistoryRecord(historyRecord, null);
    }

    public void destroy() {
        this.mBluetoothOp.unregisterBluetoothCallback(this.mBtEventCallback);
        this.mRcspAuth.removeListener(this.mRcspAuthListener);
        this.mRcspAuth.destroy();
        this.mAuthDeviceMap.clear();
        this.mHandler.removeCallbacksAndMessages(null);
        this.mBtEventCbManager.destroy();
        instance = null;
    }

    public void disconnectDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        if (isConnectedBtDevice(bluetoothDevice)) {
            this.mBluetoothOp.disconnectBtDevice(bluetoothDevice);
        } else {
            publishDeviceConnectionStatus(bluetoothDevice, 0);
        }
    }

    public BluetoothManager getBluetoothOp() {
        return this.mBluetoothOp;
    }

    public int getCacheConnectWay(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return 0;
        }
        boolean zIsConnectedDevice = this.mBluetoothOp.isConnectedDevice(bluetoothDevice);
        BluetoothManager bluetoothManager = this.mBluetoothOp;
        if (zIsConnectedDevice) {
            return bluetoothManager.isConnectedSppDevice(bluetoothDevice) ? 1 : 0;
        }
        HistoryRecord historyRecord = bluetoothManager.getHistoryRecord(bluetoothDevice.getAddress());
        if (historyRecord != null) {
            return historyRecord.getConnectType();
        }
        return 0;
    }

    public BluetoothGatt getConnectedBluetoothGatt(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothOp.getDeviceGatt(bluetoothDevice);
    }

    public BluetoothDevice getConnectedBtDevice() {
        return this.mBluetoothOp.getConnectedDevice();
    }

    public int getConnectionStatus(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return 0;
        }
        if (isConnectedBtDevice(bluetoothDevice)) {
            return 1;
        }
        return BluetoothUtil.deviceEquals(bluetoothDevice, getBluetoothOp().getConnectingDevice()) ? 3 : 0;
    }

    public boolean isAuthDevice(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && isDevAuth(bluetoothDevice.getAddress());
    }

    public boolean isConnected() {
        BluetoothDevice connectedBtDevice = getConnectedBtDevice();
        if (connectedBtDevice != null) {
            return this.mBluetoothOp.isConnectedDevice(connectedBtDevice);
        }
        return false;
    }

    public boolean isConnectedBtDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothOp.isConnectedDevice(bluetoothDevice);
    }

    public boolean isConnectedDevice() {
        return getConnectedBtDevice() != null && isDevAuth(getConnectedBtDevice().getAddress());
    }

    public boolean isUsedBtDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothOp.isConnectedDevice(bluetoothDevice) && BluetoothUtil.deviceEquals(getConnectedBtDevice(), bluetoothDevice);
    }

    public void removeBluetoothEventListener(BluetoothEventListener bluetoothEventListener) {
        this.mBtEventCbManager.removeBluetoothEventListener(bluetoothEventListener);
    }

    public void removeHistoryRecord(String str, OnHistoryRecordCallback onHistoryRecordCallback) {
        if (BluetoothAdapter.checkBluetoothAddress(str)) {
            this.mBluetoothOp.removeHistoryRecord(str, onHistoryRecordCallback);
        }
    }

    public boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return this.mBluetoothOp.sendDataToDevice(bluetoothDevice, bArr);
    }

    public void setConnectedDevice(BluetoothDevice bluetoothDevice) {
        this.mBluetoothOp.setConnectedDevice(bluetoothDevice);
    }

    public void connectDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        int i10;
        BluetoothDevice remoteDevice;
        if (bluetoothDevice == null) {
            return;
        }
        if (bleScanMessage != null) {
            if (!this.configHelper.isSPPConnectWay() || (remoteDevice = AppUtil.getRemoteDevice(bleScanMessage.getEdrAddr())) == null) {
                i10 = 0;
            } else {
                i10 = 1;
                bluetoothDevice = remoteDevice;
            }
            this.mBluetoothOp.connectBtDevice(bluetoothDevice, i10);
            return;
        }
        connectDevice(bluetoothDevice);
    }
}
