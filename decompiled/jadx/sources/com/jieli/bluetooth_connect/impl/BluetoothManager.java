package com.jieli.bluetooth_connect.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.base.ConnectParam;
import com.jieli.bluetooth_connect.bean.ble.BleCharacteristic;
import com.jieli.bluetooth_connect.bean.ble.BleConnectParam;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.ble.BleSendParam;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.bean.scan.ScanParam;
import com.jieli.bluetooth_connect.bean.spp.BrEdrConnectParam;
import com.jieli.bluetooth_connect.bean.spp.SppConnectParam;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.data.HistoryRecordDbHelper;
import com.jieli.bluetooth_connect.data.OnHistoryRecordObserver;
import com.jieli.bluetooth_connect.interfaces.IBluetoothBle;
import com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr;
import com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery;
import com.jieli.bluetooth_connect.interfaces.IBluetoothOperation;
import com.jieli.bluetooth_connect.interfaces.IBluetoothPair;
import com.jieli.bluetooth_connect.interfaces.IBluetoothSpp;
import com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp;
import com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnWriteDataCallback;
import com.jieli.bluetooth_connect.tool.callback.BluetoothEventCbManager;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothManager extends BluetoothBase implements IBluetoothOperation, IBluetoothDiscovery, IBluetoothPair, IBluetoothBrEdr, IBluetoothBle, IBluetoothSpp, IHistoryRecordOp {
    private static final int MSG_RECONNECT_DEVICE = 28673;
    private static volatile BluetoothManager instance;
    private volatile ConnectDeviceParam connectDeviceParam;
    private final IBluetoothBle mBluetoothBle;
    private final IBluetoothBrEdr mBluetoothBrEdr;
    private final IBluetoothDiscovery mBluetoothDiscovery;
    private final IBluetoothPair mBluetoothPair;
    private final IBluetoothSpp mBluetoothSpp;
    private final BluetoothEventCbManager mEventCbManager;
    private final IHistoryRecordOp mHistoryRecordDbHelper;
    private final OnHistoryRecordObserver mHistoryRecordObserver;
    private final OnBrEdrListener mOnBrEdrListener;
    private final OnBtBleListener mOnBtBleListener;
    private final OnBtDevicePairListener mOnBtDevicePairListener;
    private final OnBtDiscoveryListener mOnBtDiscoveryListener;
    private final OnBtSppListener mOnBtSppListener;
    private final Set<String> mSkipRecordSet;
    private final Handler uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.impl.i
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return BluetoothManager.m61810a(this.f64220a, message);
        }
    });

    public static final class ConnectDeviceParam {
        private final ConnectParam connectParam;
        private final BluetoothDevice device;
        private final BluetoothDevice disconnectDevice;

        public ConnectDeviceParam(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2, ConnectParam connectParam) {
            this.disconnectDevice = bluetoothDevice;
            this.device = bluetoothDevice2;
            this.connectParam = connectParam;
        }

        public ConnectParam getConnectParam() {
            return this.connectParam;
        }

        public BluetoothDevice getDevice() {
            return this.device;
        }

        public BluetoothDevice getDisconnectDevice() {
            return this.disconnectDevice;
        }
    }

    private BluetoothManager() {
        OnBtDiscoveryListener onBtDiscoveryListener = new OnBtDiscoveryListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothManager.1
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener
            public void onDiscoveryDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                BluetoothManager.this.mEventCbManager.onDiscovery(bluetoothDevice, bleScanMessage);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener
            public void onDiscoveryError(ErrorInfo errorInfo) {
                BluetoothManager.this.mEventCbManager.onDiscoveryStatus(true, errorInfo != null && errorInfo.getCode() == 7);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener
            public void onDiscoveryStatusChange(boolean z10, boolean z11) {
                BluetoothManager.this.mEventCbManager.onDiscoveryStatus(z10, z11);
                if (z11) {
                    BluetoothManager.this.syncSystemBtDeviceList(z10);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDiscoveryListener
            public void onShowProductDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                BluetoothManager.this.mEventCbManager.onShowDialog(bluetoothDevice, bleScanMessage);
            }
        };
        this.mOnBtDiscoveryListener = onBtDiscoveryListener;
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothManager.2
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onAdapterStatus(boolean z10, boolean z11) {
                BluetoothManager.this.mEventCbManager.onAdapterStatus(z10, z11);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothManager.this.mEventCbManager.onBondStatus(bluetoothDevice, i10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, ErrorInfo errorInfo) {
                if (errorInfo != null) {
                    errorInfo.setDevice(bluetoothDevice);
                }
                BluetoothManager.this.mEventCbManager.onError(errorInfo);
                BluetoothManager.this.mEventCbManager.onBondStatus(bluetoothDevice, 10);
            }
        };
        this.mOnBtDevicePairListener = onBtDevicePairListener;
        OnBrEdrListener onBrEdrListener = new OnBrEdrListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothManager.3
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothManager.this.mEventCbManager.onA2dpStatus(bluetoothDevice, i10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i10) {
                HistoryRecord historyRecordByDevice;
                BluetoothDevice remoteDevice;
                BluetoothManager.this.mEventCbManager.onBtDeviceConnectStatus(bluetoothDevice, i10);
                if (i10 == 2 && BluetoothManager.this.getBluetoothOption().isReconnect()) {
                    BluetoothDevice connectedDevice = BluetoothManager.this.getConnectedDevice();
                    if ((connectedDevice != null && !BluetoothManager.this.isMatchDevice(connectedDevice, bluetoothDevice) && !BluetoothManager.this.getBluetoothOption().isUseMultiDevice()) || (historyRecordByDevice = BluetoothManager.this.getHistoryRecordByDevice(bluetoothDevice)) == null || (remoteDevice = BluetoothManager.this.getRemoteDevice(historyRecordByDevice.getAddress())) == null) {
                        return;
                    }
                    BluetoothDevice remoteDevice2 = BluetoothManager.this.getRemoteDevice(historyRecordByDevice.getMappedAddress());
                    if (BluetoothManager.this.isConnectedDevice(remoteDevice) || BluetoothManager.this.isConnectedDevice(remoteDevice2)) {
                        return;
                    }
                    JL_Log.m61886d(BluetoothManager.this.TAG, "onBrEdrConnection", "Classic device is connected. try to reconnect history.\n" + historyRecordByDevice);
                    BluetoothManager.this.uiHandler.removeMessages(BluetoothManager.MSG_RECONNECT_DEVICE);
                    BluetoothManager.this.uiHandler.sendMessageDelayed(BluetoothManager.this.uiHandler.obtainMessage(BluetoothManager.MSG_RECONNECT_DEVICE, historyRecordByDevice.getConnectType(), 0, remoteDevice), 800L);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
                BluetoothManager.this.mEventCbManager.onDeviceUuidsDiscovery(bluetoothDevice, parcelUuidArr);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onEdrService(boolean z10, int i10, BluetoothProfile bluetoothProfile) {
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onHfpStatus(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothManager.this.mEventCbManager.onHfpStatus(bluetoothDevice, i10);
            }
        };
        this.mOnBrEdrListener = onBrEdrListener;
        OnBtSppListener onBtSppListener = new OnBtSppListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothManager.4
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener
            public void onSppConnection(BluetoothDevice bluetoothDevice, UUID uuid, int i10) {
                BluetoothManager.this.mEventCbManager.onSppStatus(bluetoothDevice, i10);
                BluetoothManager.this.notifyConnectionStatus(bluetoothDevice, i10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener
            public void onSppDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
                BluetoothManager.this.mEventCbManager.onSppDataNotification(bluetoothDevice, uuid, bArr);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener
            public void onSwitchSppDevice(BluetoothDevice bluetoothDevice) {
                BluetoothManager.this.changeConnectedDevice(bluetoothDevice);
            }
        };
        this.mOnBtSppListener = onBtSppListener;
        OnBtBleListener onBtBleListener = new OnBtBleListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothManager.5
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener
            public void onBleBond(BluetoothDevice bluetoothDevice, int i10) {
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener
            public void onBleConnection(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothManager.this.mEventCbManager.onBleConnection(bluetoothDevice, i10);
                BluetoothManager.this.notifyConnectionStatus(bluetoothDevice, i10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener
            public void onBleDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
                BluetoothManager.this.mEventCbManager.onBleDataNotification(bluetoothDevice, uuid, uuid2, bArr);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener
            public void onBleMtuChanged(BluetoothDevice bluetoothDevice, int i10, int i11) {
                BluetoothManager.this.mEventCbManager.onBleDataBlockChanged(bluetoothDevice, i10, i11);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener
            public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10) {
                BluetoothManager.this.mEventCbManager.onBleNotificationStatus(bluetoothDevice, uuid, uuid2, z10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener
            public void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i10) {
                BluetoothManager.this.mEventCbManager.onBleWriteStatus(bluetoothDevice, uuid, uuid2, bArr, i10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener
            public void onConnectionUpdatedCallback(BluetoothGatt bluetoothGatt, int i10, int i11, int i12, int i13) {
                BluetoothManager.this.mEventCbManager.onConnectionUpdated(bluetoothGatt, i10, i11, i12, i13);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener
            public void onSwitchBleDevice(BluetoothDevice bluetoothDevice) {
                BluetoothManager.this.changeConnectedDevice(bluetoothDevice);
            }
        };
        this.mOnBtBleListener = onBtBleListener;
        OnHistoryRecordObserver onHistoryRecordObserver = new OnHistoryRecordObserver() { // from class: com.jieli.bluetooth_connect.impl.BluetoothManager.6
            @Override // com.jieli.bluetooth_connect.data.OnHistoryRecordObserver
            public void onDelete(HistoryRecord historyRecord) {
                BluetoothManager.this.mEventCbManager.onHistoryRecordChange(1, historyRecord);
            }

            @Override // com.jieli.bluetooth_connect.data.OnHistoryRecordObserver
            public void onInsert(HistoryRecord historyRecord) {
                BluetoothManager.this.mEventCbManager.onHistoryRecordChange(0, historyRecord);
            }

            @Override // com.jieli.bluetooth_connect.data.OnHistoryRecordObserver
            public void onModify(HistoryRecord historyRecord) {
                BluetoothManager.this.mEventCbManager.onHistoryRecordChange(2, historyRecord);
            }
        };
        this.mHistoryRecordObserver = onHistoryRecordObserver;
        BluetoothDiscovery bluetoothDiscovery = BluetoothDiscovery.getInstance();
        this.mBluetoothDiscovery = bluetoothDiscovery;
        bluetoothDiscovery.addOnBtDiscoveryListener(onBtDiscoveryListener);
        BluetoothPair bluetoothPair = BluetoothPair.getInstance();
        this.mBluetoothPair = bluetoothPair;
        bluetoothPair.addOnBtDevicePairListener(onBtDevicePairListener);
        BluetoothBrEdr bluetoothBrEdr = BluetoothBrEdr.getInstance();
        this.mBluetoothBrEdr = bluetoothBrEdr;
        bluetoothBrEdr.addOnBrEdrListener(onBrEdrListener);
        BluetoothSpp bluetoothSpp = BluetoothSpp.getInstance();
        this.mBluetoothSpp = bluetoothSpp;
        bluetoothSpp.addOnBtSppListener(onBtSppListener);
        BluetoothBle bluetoothBle = BluetoothBle.getInstance();
        this.mBluetoothBle = bluetoothBle;
        bluetoothBle.addOnBtBleListener(onBtBleListener);
        HistoryRecordDbHelper historyRecordDbHelper = HistoryRecordDbHelper.getInstance();
        this.mHistoryRecordDbHelper = historyRecordDbHelper;
        historyRecordDbHelper.addOnHistoryRecordObserver(onHistoryRecordObserver);
        this.mEventCbManager = new BluetoothEventCbManager();
        this.mSkipRecordSet = new HashSet();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m61810a(BluetoothManager bluetoothManager, Message message) {
        bluetoothManager.getClass();
        if (message.what == MSG_RECONNECT_DEVICE) {
            Object obj = message.obj;
            if (!(obj instanceof BluetoothDevice)) {
                return false;
            }
            BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
            int i10 = message.arg1;
            JL_Log.m61886d(bluetoothManager.TAG, "MSG_RECONNECT_DEVICE", "device : " + bluetoothManager.printDeviceInfo(bluetoothDevice) + ", connectWay = " + i10);
            BluetoothDevice remoteDevice = bluetoothManager.getRemoteDevice(bluetoothManager.getMappedDeviceAddress(bluetoothDevice.getAddress()));
            boolean zIsConnectedDevice = bluetoothManager.isConnectedDevice(bluetoothDevice);
            boolean zIsConnectedDevice2 = bluetoothManager.isConnectedDevice(remoteDevice);
            if (!zIsConnectedDevice && !zIsConnectedDevice2) {
                bluetoothManager.connectBtDevice(bluetoothDevice, i10);
                return true;
            }
            JL_Log.m61886d(bluetoothManager.TAG, "MSG_RECONNECT_DEVICE", ConnectUtil.formatString("device(%s) result : %s. mappedDevice(%s) result : %s.", bluetoothDevice, Boolean.valueOf(zIsConnectedDevice), remoteDevice, Boolean.valueOf(zIsConnectedDevice2)));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeConnectedDevice(BluetoothDevice bluetoothDevice) {
        HistoryRecord historyRecordByDevice = getHistoryRecordByDevice(bluetoothDevice);
        if (historyRecordByDevice != null) {
            historyRecordByDevice.setOnlineTime(System.currentTimeMillis() + 200);
            this.mHistoryRecordDbHelper.updateHistoryRecord(historyRecordByDevice);
        }
        this.mEventCbManager.onSwitchConnectedDevice(bluetoothDevice);
    }

    private boolean disconnectBluetoothDevice(BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("disconnectBluetoothDevice", bluetoothDevice)) {
            return false;
        }
        if (isConnectedGattDevice(bluetoothDevice) || BluetoothUtil.deviceEquals(bluetoothDevice, getConnectingBleDevice())) {
            return disconnectBLEDevice(bluetoothDevice);
        }
        if (isConnectedSppDevice(bluetoothDevice) || BluetoothUtil.deviceEquals(bluetoothDevice, getSppConnectingDevice())) {
            return disconnectSPPDevice(bluetoothDevice);
        }
        notifyConnectionStatus(bluetoothDevice, 0);
        return true;
    }

    public static BluetoothManager getInstance() {
        if (instance == null) {
            synchronized (BluetoothManager.class) {
                try {
                    if (instance == null) {
                        instance = new BluetoothManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionStatus(BluetoothDevice bluetoothDevice, int i10) {
        HistoryRecord historyRecordByDevice;
        JL_Log.m61890i(this.TAG, "notifyConnectionStatus", ConnectUtil.formatString("device : %s, status : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printConnectionState(i10)));
        int i11 = 1;
        if (i10 != 1) {
            if (this.connectDeviceParam != null && BluetoothUtil.deviceEquals(this.connectDeviceParam.getDisconnectDevice(), bluetoothDevice)) {
                removeTimeoutTask(this.uiHandler, MSG_RECONNECT_DEVICE);
                BluetoothDevice device = this.connectDeviceParam.getDevice();
                ConnectParam connectParam = this.connectDeviceParam.getConnectParam();
                this.connectDeviceParam = null;
                if (i10 == 0 && !connectBtDevice(device, connectParam)) {
                    notifyConnectionStatus(device, 0);
                }
            }
            if (i10 == 2) {
                if (isUsingDevice(bluetoothDevice)) {
                    changeConnectedDevice(bluetoothDevice);
                }
                if (!isConnectedSppDevice(bluetoothDevice)) {
                    i11 = isConnectedGattOverBrEdrDevice(bluetoothDevice) ? 3 : 0;
                }
                JL_Log.m61886d(this.TAG, "notifyConnectionStatus", "connectWay : " + BluetoothUtil.printConnectWay(i11));
                if (this.mSkipRecordSet.contains(bluetoothDevice.getAddress())) {
                    this.mSkipRecordSet.remove(bluetoothDevice.getAddress());
                } else {
                    saveHistoryRecord(bluetoothDevice, i11);
                    if (!isUsingDevice(bluetoothDevice) && (historyRecordByDevice = getHistoryRecordByDevice(getConnectedDevice())) != null) {
                        historyRecordByDevice.setOnlineTime(System.currentTimeMillis() + 200);
                        updateHistoryRecord(historyRecordByDevice);
                    }
                }
            }
        }
        postConnectionEvent(bluetoothDevice, i10);
    }

    private void postConnectionEvent(BluetoothDevice bluetoothDevice, int i10) {
        this.mEventCbManager.onConnection(bluetoothDevice, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void syncSystemBtDeviceList(boolean z10) {
        BluetoothDevice remoteDevice;
        if (ConnectUtil.isHasConnectPermission(getContext())) {
            List<BluetoothDevice> systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(getContext());
            if (systemConnectedBtDeviceList.isEmpty()) {
                return;
            }
            for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
                int type = bluetoothDevice.getType();
                if (type != 0 && (!z10 || type != 1)) {
                    if (z10 || type != 2) {
                        HistoryRecord historyRecordByDevice = getHistoryRecordByDevice(bluetoothDevice);
                        if (historyRecordByDevice != null && !BluetoothAdapter.checkBluetoothAddress(historyRecordByDevice.getUpdateAddress())) {
                            String bleAddress = z10 ? historyRecordByDevice.getBleAddress() : historyRecordByDevice.getClassicAddress();
                            if (TextUtils.equals(bluetoothDevice.getAddress(), bleAddress) && !isConnectedDevice(BluetoothUtil.getRemoteDevice(getContext(), historyRecordByDevice.getAddress())) && (remoteDevice = BluetoothUtil.getRemoteDevice(getContext(), bleAddress)) != null && !isConnectedDevice(remoteDevice) && !getDiscoveredBluetoothDevices().contains(remoteDevice)) {
                                this.mEventCbManager.onDiscovery(remoteDevice, new BleScanMessage(historyRecordByDevice.getBleAddress()).setEnableConnect(true).setEdrAddr(historyRecordByDevice.getClassicAddress()).setDeviceType(historyRecordByDevice.getDevType()).setConnectWay(historyRecordByDevice.getConnectType()).setVid(historyRecordByDevice.getVid()).setUid(historyRecordByDevice.getUid()).setPid(historyRecordByDevice.getPid()));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public void addOnBrEdrListener(OnBrEdrListener onBrEdrListener) {
        this.mBluetoothBrEdr.addOnBrEdrListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void addOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.mBluetoothBle.addOnBtBleListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public void addOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener) {
        this.mBluetoothPair.addOnBtDevicePairListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public void addOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        this.mBluetoothDiscovery.addOnBtDiscoveryListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public void addOnBtSppListener(OnBtSppListener onBtSppListener) {
        this.mBluetoothSpp.addOnBtSppListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void addOnHistoryRecordObserver(OnHistoryRecordObserver onHistoryRecordObserver) {
        this.mHistoryRecordDbHelper.addOnHistoryRecordObserver(onHistoryRecordObserver);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void clearHistoryRecords() {
        this.mHistoryRecordDbHelper.clearHistoryRecords();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean connectBLEDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBle.connectBLEDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectBrEdrDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.connectBrEdrDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean connectBtDevice(BluetoothDevice bluetoothDevice, ConnectParam connectParam) {
        boolean zConnectSPPDevice;
        BluetoothDevice connectedDevice;
        if (checkBtEnvIsInvalid("connectBtDevice", bluetoothDevice)) {
            return false;
        }
        if (connectParam == null) {
            JL_Log.m61894w(this.TAG, "connectBtDevice", "ConnectParam can not be empty.");
            return false;
        }
        if (isConnectedDevice(bluetoothDevice)) {
            postConnectionEvent(bluetoothDevice, 2);
            return true;
        }
        BluetoothDevice connectingDevice = getConnectingDevice();
        if (connectingDevice != null) {
            JL_Log.m61890i(this.TAG, "connectBtDevice", ConnectUtil.formatString("Device[%s] is connecting.", printDeviceInfo(connectingDevice)));
            if (BluetoothUtil.deviceEquals(connectingDevice, bluetoothDevice)) {
                return true;
            }
            JL_Log.m61890i(this.TAG, "connectBtDevice", ConnectUtil.formatString("Disconnect the currently connected device(%s) and connect the new device(%s).", connectingDevice, bluetoothDevice));
            this.connectDeviceParam = new ConnectDeviceParam(connectingDevice, bluetoothDevice, connectParam);
            executeTimeoutTask(this.uiHandler, MSG_RECONNECT_DEVICE, bluetoothDevice, 6000L);
            if (disconnectBluetoothDevice(connectingDevice)) {
                return true;
            }
            removeTimeoutTask(this.uiHandler, MSG_RECONNECT_DEVICE);
        }
        JL_Log.m61886d(this.TAG, "connectBtDevice", ConnectUtil.formatString("device : %s, %s.", printDeviceInfo(bluetoothDevice), connectParam));
        if (!getBluetoothOption().isUseMultiDevice() && (connectedDevice = getConnectedDevice()) != null && !BluetoothUtil.deviceEquals(connectedDevice, bluetoothDevice)) {
            JL_Log.m61890i(this.TAG, "connectBtDevice", ConnectUtil.formatString("The device is different from the currently connected device, so disconnect the currently connected device[%s].", printDeviceInfo(connectedDevice)));
            this.connectDeviceParam = new ConnectDeviceParam(connectedDevice, bluetoothDevice, connectParam);
            executeTimeoutTask(this.uiHandler, MSG_RECONNECT_DEVICE, bluetoothDevice, 6000L);
            if (disconnectBluetoothDevice(connectedDevice)) {
                return true;
            }
            removeTimeoutTask(this.uiHandler, MSG_RECONNECT_DEVICE);
        }
        if (connectParam instanceof BleConnectParam) {
            zConnectSPPDevice = connectBLEDevice(bluetoothDevice, (BleConnectParam) connectParam);
        } else if (connectParam instanceof SppConnectParam) {
            zConnectSPPDevice = connectSPPDevice(bluetoothDevice, (SppConnectParam) connectParam);
        } else {
            JL_Log.m61890i(this.TAG, "connectBtDevice", "Unknown Type : " + connectParam.getType());
            zConnectSPPDevice = false;
        }
        if (!zConnectSPPDevice) {
            notifyConnectionStatus(bluetoothDevice, 0);
        }
        return zConnectSPPDevice;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean connectBtDeviceWithoutRecord(BluetoothDevice bluetoothDevice, int i10) {
        if (bluetoothDevice != null) {
            this.mSkipRecordSet.add(bluetoothDevice.getAddress());
        }
        return connectBtDevice(bluetoothDevice, i10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByA2dp(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.connectByA2dp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByHfp(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.connectByHfp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByProfiles(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.connectByProfiles(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void connectHistoryRecord(HistoryRecord historyRecord, OnHistoryRecordCallback onHistoryRecordCallback) {
        this.mHistoryRecordDbHelper.connectHistoryRecord(historyRecord, onHistoryRecordCallback);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean connectSPPDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothSpp.connectSPPDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void deleteHistoryRecord(HistoryRecord historyRecord) {
        this.mHistoryRecordDbHelper.deleteHistoryRecord(historyRecord);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void destroy() {
        JL_Log.m61890i(this.TAG, "destroy", "");
        this.mSkipRecordSet.clear();
        this.mEventCbManager.destroy();
        this.uiHandler.removeCallbacksAndMessages(null);
        this.mBluetoothDiscovery.removeOnBtDiscoveryListener(this.mOnBtDiscoveryListener);
        this.mBluetoothPair.removeOnBtDevicePairListener(this.mOnBtDevicePairListener);
        this.mBluetoothBle.removeOnBtBleListener(this.mOnBtBleListener);
        this.mBluetoothBrEdr.removeOnBrEdrListener(this.mOnBrEdrListener);
        this.mBluetoothSpp.removeOnBtSppListener(this.mOnBtSppListener);
        this.mHistoryRecordDbHelper.removeOnHistoryRecordObserver(this.mHistoryRecordObserver);
        instance = null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBle.disconnectBLEDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public void disconnectBtDevice(BluetoothDevice bluetoothDevice) {
        disconnectBluetoothDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean disconnectByProfiles(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.disconnectByProfiles(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean disconnectFromA2dp(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.disconnectFromA2dp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean disconnectFromHfp(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.disconnectFromHfp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothSpp.disconnectSPPDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void fastConnect() {
        this.mHistoryRecordDbHelper.fastConnect();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public BluetoothDevice getActivityBluetoothDevice() {
        return this.mBluetoothBrEdr.getActivityBluetoothDevice();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public int getBleMtu(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBle.getBleMtu(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public BluetoothA2dp getBluetoothA2dp() {
        return this.mBluetoothBrEdr.getBluetoothA2dp();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public BluetoothHeadset getBluetoothHfp() {
        return this.mBluetoothBrEdr.getBluetoothHfp();
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothDevice getConnectedBleDevice() {
        return this.mBluetoothBle.getConnectedBleDevice();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public List<BluetoothDevice> getConnectedBleDevices() {
        return this.mBluetoothBle.getConnectedBleDevices();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothGatt getConnectedBluetoothGatt() {
        return this.mBluetoothBle.getConnectedBluetoothGatt();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public BluetoothDevice getConnectedDevice() {
        BluetoothDevice connectedBleDevice = getConnectedBleDevice();
        return connectedBleDevice == null ? getConnectedSPPDevice() : connectedBleDevice;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public List<BluetoothDevice> getConnectedDeviceList() {
        ArrayList arrayList = new ArrayList();
        List<BluetoothDevice> connectedBleDevices = getConnectedBleDevices();
        if (!connectedBleDevices.isEmpty()) {
            arrayList.addAll(connectedBleDevices);
        }
        List<BluetoothDevice> connectedSppList = getConnectedSppList();
        if (!connectedSppList.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : connectedSppList) {
                if (!arrayList.contains(bluetoothDevice)) {
                    arrayList.add(bluetoothDevice);
                }
            }
        }
        return arrayList;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public BluetoothDevice getConnectedSPPDevice() {
        return this.mBluetoothSpp.getConnectedSPPDevice();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public List<BluetoothDevice> getConnectedSppList() {
        return this.mBluetoothSpp.getConnectedSppList();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothDevice getConnectingBleDevice() {
        return this.mBluetoothBle.getConnectingBleDevice();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public BluetoothDevice getConnectingBrEdrDevice() {
        return this.mBluetoothBrEdr.getConnectingBrEdrDevice();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public BluetoothDevice getConnectingDevice() {
        BluetoothDevice connectingBleDevice = getConnectingBleDevice();
        return connectingBleDevice == null ? getSppConnectingDevice() : connectingBleDevice;
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBle.getDeviceGatt(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices() {
        return this.mBluetoothDiscovery.getDiscoveredBluetoothDevices();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public ArrayList<BleScanMessage> getDiscoveredDevices() {
        return this.mBluetoothDiscovery.getDiscoveredDevices();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.BLUETOOTH_MANAGER;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public HistoryRecord getHistoryRecord(String str) {
        return this.mHistoryRecordDbHelper.getHistoryRecord(str);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public HistoryRecord getHistoryRecordByDevice(BluetoothDevice bluetoothDevice) {
        return this.mHistoryRecordDbHelper.getHistoryRecordByDevice(bluetoothDevice);
    }

    public IHistoryRecordOp getHistoryRecordHelper() {
        return this.mHistoryRecordDbHelper;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public List<HistoryRecord> getHistoryRecordList() {
        return this.mHistoryRecordDbHelper.getHistoryRecordList();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public String getMappedDeviceAddress(String str) {
        return this.mHistoryRecordDbHelper.getMappedDeviceAddress(str);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public List<BluetoothDevice> getPairedDevices() {
        return this.mBluetoothPair.getPairedDevices();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public int getScanType() {
        return this.mBluetoothDiscovery.getScanType();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public BluetoothDevice getSppConnectingDevice() {
        return this.mBluetoothSpp.getSppConnectingDevice();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isBleConnecting() {
        return this.mBluetoothBle.isBleConnecting();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean isBleScanning() {
        return this.mBluetoothDiscovery.isBleScanning();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean isBrEdrConnecting() {
        return this.mBluetoothBrEdr.isBrEdrConnecting();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isConnectedBLEDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBle.isConnectedBLEDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public int isConnectedByA2dp(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.isConnectedByA2dp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public int isConnectedByHfp(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.isConnectedByHfp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public int isConnectedByProfile(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.isConnectedByProfile(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean isConnectedDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        if (isConnectedGattDevice(bluetoothDevice)) {
            return true;
        }
        return isConnectedSppDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isConnectedGattDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBle.isConnectedGattDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isConnectedGattOverBrEdrDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBle.isConnectedGattOverBrEdrDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothSpp.isConnectedSppDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean isConnecting() {
        if (isBleConnecting()) {
            return true;
        }
        return isSppConnecting();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean isDeviceScanning() {
        return this.mBluetoothDiscovery.isDeviceScanning();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public boolean isMatchDevice(String str, String str2) {
        return this.mHistoryRecordDbHelper.isMatchDevice(str, str2);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean isPaired(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothPair.isPaired(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean isPairing(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothPair.isPairing(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public boolean isReconnectDevice() {
        return this.mHistoryRecordDbHelper.isReconnectDevice();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean isScanning() {
        return this.mBluetoothDiscovery.isScanning();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean isSppConnecting() {
        return this.mBluetoothSpp.isSppConnecting();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean isUsingDevice(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceEquals(getConnectedDevice(), bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean pair(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothPair.pair(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean readData(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2) {
        return this.mBluetoothBle.readData(bluetoothDevice, uuid, uuid2);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean registerBluetoothCallback(BluetoothEventCallback bluetoothEventCallback) {
        return this.mEventCbManager.addListener(bluetoothEventCallback);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void removeHistoryRecord(String str, OnHistoryRecordCallback onHistoryRecordCallback) {
        this.mHistoryRecordDbHelper.removeHistoryRecord(str, onHistoryRecordCallback);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public void removeOnBrEdrListener(OnBrEdrListener onBrEdrListener) {
        this.mBluetoothBrEdr.removeOnBrEdrListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void removeOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.mBluetoothBle.removeOnBtBleListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public void removeOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener) {
        this.mBluetoothPair.removeOnBtDevicePairListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public void removeOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        this.mBluetoothDiscovery.removeOnBtDiscoveryListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public void removeOnBtSppListener(OnBtSppListener onBtSppListener) {
        this.mBluetoothSpp.removeOnBtSppListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void removeOnHistoryRecordObserver(OnHistoryRecordObserver onHistoryRecordObserver) {
        this.mHistoryRecordDbHelper.removeOnHistoryRecordObserver(onHistoryRecordObserver);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean requestBleMtu(BluetoothDevice bluetoothDevice, int i10) {
        return this.mBluetoothBle.requestBleMtu(bluetoothDevice, i10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void saveHistoryRecord(BluetoothDevice bluetoothDevice, int i10) {
        this.mHistoryRecordDbHelper.saveHistoryRecord(bluetoothDevice, i10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (isConnectedDevice(bluetoothDevice) && bArr != null && bArr.length != 0) {
            if (isConnectedGattDevice(bluetoothDevice)) {
                writeDataByBleAsync(new BleSendParam(bluetoothDevice, getBluetoothOption().getBleServiceUUID(), getBluetoothOption().getBleWriteUUID(), bArr));
                return true;
            }
            if (isConnectedSppDevice(bluetoothDevice)) {
                return writeDataToSppDevice(bluetoothDevice, getBluetoothOption().getSppUUID(), bArr);
            }
        }
        return false;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean setActivityBluetoothDevice(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothBrEdr.setActivityBluetoothDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public void setBluetoothOption(BluetoothOption bluetoothOption) {
        BluetoothCore.setOption(bluetoothOption);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void setConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        this.mBluetoothBle.setConnectedBleDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public void setConnectedDevice(BluetoothDevice bluetoothDevice) {
        if (isConnectedDevice(bluetoothDevice)) {
            if (isConnectedGattDevice(bluetoothDevice)) {
                setConnectedBleDevice(bluetoothDevice);
            } else if (isConnectedSppDevice(bluetoothDevice)) {
                setConnectedSppDevice(bluetoothDevice);
            }
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public void setConnectedSppDevice(BluetoothDevice bluetoothDevice) {
        this.mBluetoothSpp.setConnectedSppDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean startBLEScan(long j10) {
        return this.mBluetoothDiscovery.startBLEScan(j10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean startConnectByBreProfiles(BluetoothDevice bluetoothDevice) {
        return connectBrEdrDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean startDeviceScan(long j10) {
        return this.mBluetoothDiscovery.startDeviceScan(j10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean startScan(ScanParam scanParam) {
        return this.mBluetoothDiscovery.startScan(scanParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean stopBLEScan() {
        return this.mBluetoothDiscovery.stopBLEScan();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean stopDeviceScan() {
        return this.mBluetoothDiscovery.stopDeviceScan();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void stopReconnect() {
        this.mHistoryRecordDbHelper.stopReconnect();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean stopScan() {
        return this.mBluetoothDiscovery.stopScan();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean switchBleCharacteristic(BluetoothGatt bluetoothGatt, BleCharacteristic bleCharacteristic) {
        return this.mBluetoothBle.switchBleCharacteristic(bluetoothGatt, bleCharacteristic);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean tryToPair(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothPair.tryToPair(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean tryToUnPair(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothPair.tryToUnPair(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean unPair(BluetoothDevice bluetoothDevice) {
        return this.mBluetoothPair.unPair(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean unregisterBluetoothCallback(BluetoothEventCallback bluetoothEventCallback) {
        return this.mEventCbManager.removeListener(bluetoothEventCallback);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void updateHistoryRecord(HistoryRecord historyRecord) {
        this.mHistoryRecordDbHelper.updateHistoryRecord(historyRecord);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void writeDataByBleAsync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        this.mBluetoothBle.writeDataByBleAsync(bluetoothDevice, uuid, uuid2, bArr, onWriteDataCallback);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean writeDataByBleSync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        return this.mBluetoothBle.writeDataByBleSync(bluetoothDevice, uuid, uuid2, bArr);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return this.mBluetoothSpp.writeDataToSppDevice(bluetoothDevice, bArr);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public void saveHistoryRecord(HistoryRecord historyRecord) {
        this.mHistoryRecordDbHelper.saveHistoryRecord(historyRecord);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean connectBLEDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        return this.mBluetoothBle.connectBLEDevice(bluetoothDevice, bleConnectParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectBrEdrDevice(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        return this.mBluetoothBrEdr.connectBrEdrDevice(bluetoothDevice, brEdrConnectParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByA2dp(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        return this.mBluetoothBrEdr.connectByA2dp(bluetoothDevice, brEdrConnectParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByHfp(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        return this.mBluetoothBrEdr.connectByHfp(bluetoothDevice, brEdrConnectParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByProfiles(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        return this.mBluetoothBrEdr.connectByProfiles(bluetoothDevice, brEdrConnectParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean connectSPPDevice(BluetoothDevice bluetoothDevice, SppConnectParam sppConnectParam) {
        return this.mBluetoothSpp.connectSPPDevice(bluetoothDevice, sppConnectParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice, UUID uuid) {
        return this.mBluetoothSpp.disconnectSPPDevice(bluetoothDevice, uuid);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice, UUID uuid) {
        return this.mBluetoothSpp.isConnectedSppDevice(bluetoothDevice, uuid);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IHistoryRecordOp
    public boolean isMatchDevice(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        return this.mHistoryRecordDbHelper.isMatchDevice(bluetoothDevice, bluetoothDevice2);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean pair(BluetoothDevice bluetoothDevice, int i10) {
        return this.mBluetoothPair.pair(bluetoothDevice, i10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothDiscovery
    public boolean startDeviceScan(int i10, long j10) {
        return this.mBluetoothDiscovery.startDeviceScan(i10, j10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean tryToPair(BluetoothDevice bluetoothDevice, int i10) {
        return this.mBluetoothPair.tryToPair(bluetoothDevice, i10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean writeDataByBleSync(BleSendParam bleSendParam) {
        return this.mBluetoothBle.writeDataByBleSync(bleSendParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
        return this.mBluetoothSpp.writeDataToSppDevice(bluetoothDevice, uuid, bArr);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void writeDataByBleAsync(BleSendParam bleSendParam) {
        this.mBluetoothBle.writeDataByBleAsync(bleSendParam);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothOperation
    public boolean connectBtDevice(BluetoothDevice bluetoothDevice, int i10) {
        ConnectParam transport;
        if (i10 == 1) {
            transport = getBluetoothOption().getSppConnectParam().cloneObj();
        } else if (i10 == 3) {
            transport = getBluetoothOption().getBleConnectParam().cloneObj().setTransport(1);
        } else {
            transport = getBluetoothOption().getBleConnectParam().cloneObj().setTransport(2);
        }
        return connectBtDevice(bluetoothDevice, transport);
    }
}
