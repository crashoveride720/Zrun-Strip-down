package com.jieli.bluetooth_connect.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.spp.SppConnectParam;
import com.jieli.bluetooth_connect.bean.spp.SppDevice;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr;
import com.jieli.bluetooth_connect.interfaces.IBluetoothPair;
import com.jieli.bluetooth_connect.interfaces.IBluetoothSpp;
import com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtSppListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener;
import com.jieli.bluetooth_connect.tool.callback.SppEventCbManager;
import com.jieli.bluetooth_connect.tool.spp.ConnectSppThread;
import com.jieli.bluetooth_connect.tool.spp.ReceiveSppDataThread;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothSpp extends BluetoothBase implements IBluetoothSpp {
    private static final String KEY_UUID = "uuid";
    private static final int MSG_CONNECT_SPP = 20481;
    private static final int MSG_CONNECT_SPP_TIMEOUT = 20480;
    private static final int MSG_RECONNECT_SPP = 20482;
    private static final int RECONNECT_SPP_DELAY = 1000;
    private static volatile BluetoothSpp instance;
    private final IBluetoothBrEdr bluetoothBrEdr;
    private volatile BluetoothDevice bluetoothDevice;
    private final IBluetoothPair bluetoothPair;
    private ConnectSppThread connectSppThread;
    private final OnBrEdrListener mOnBrEdrListener;
    private final OnBtDevicePairListener mOnBtDevicePairListener;
    private final Handler uiHandler;
    private final Map<String, SppDevice> sppDeviceMap = Collections.synchronizedMap(new HashMap());
    private final SppEventCbManager sppCallbackManager = new SppEventCbManager();

    private BluetoothSpp() {
        BluetoothPair bluetoothPair = BluetoothPair.getInstance();
        this.bluetoothPair = bluetoothPair;
        BluetoothBrEdr bluetoothBrEdr = BluetoothBrEdr.getInstance();
        this.bluetoothBrEdr = bluetoothBrEdr;
        this.uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.impl.j
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return BluetoothSpp.m61812b(this.f64221a, message);
            }
        });
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothSpp.3
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (z10) {
                    return;
                }
                BluetoothSpp.this.clearDevices();
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothSpp.this.handleDeviceBondState(bluetoothDevice, i10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
                BluetoothSpp.this.handleDeviceUuids(bluetoothDevice, parcelUuidArr);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, ErrorInfo errorInfo) {
                BluetoothSpp.this.handleDeviceBondState(bluetoothDevice, 10);
            }
        };
        this.mOnBtDevicePairListener = onBtDevicePairListener;
        OnBrEdrListener onBrEdrListener = new OnBrEdrListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothSpp.4
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothSpp.this.handleBrEdrConnectionState(bluetoothDevice, 2, i10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i10) {
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onEdrService(boolean z10, int i10, BluetoothProfile bluetoothProfile) {
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener
            public void onHfpStatus(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothSpp.this.handleBrEdrConnectionState(bluetoothDevice, 1, i10);
            }
        };
        this.mOnBrEdrListener = onBrEdrListener;
        bluetoothPair.addOnBtDevicePairListener(onBtDevicePairListener);
        bluetoothBrEdr.addOnBrEdrListener(onBrEdrListener);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m61812b(BluetoothSpp bluetoothSpp, Message message) {
        UUID uuid;
        bluetoothSpp.getClass();
        switch (message.what) {
            case 20480:
                Object obj = message.obj;
                if (obj instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                    uuid = message.getData() != null ? (UUID) message.getData().getSerializable(KEY_UUID) : null;
                    if (uuid == null) {
                        uuid = BluetoothConstant.UUID_SPP;
                    }
                    JL_Log.m61886d(bluetoothSpp.TAG, "MSG_CONNECT_SPP_TIMEOUT", "device : " + bluetoothSpp.printDeviceInfo(bluetoothDevice) + ", uuid = " + uuid);
                    if (bluetoothSpp.disconnectSPPDevice(bluetoothDevice, uuid)) {
                        return true;
                    }
                    bluetoothSpp.notifySppState(bluetoothDevice, uuid, 0);
                    return true;
                }
                return false;
            case 20481:
                Object obj2 = message.obj;
                if (obj2 instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) obj2;
                    uuid = message.getData() != null ? (UUID) message.getData().getSerializable(KEY_UUID) : null;
                    if (uuid == null) {
                        uuid = BluetoothConstant.UUID_SPP;
                    }
                    bluetoothSpp.startConnectSpp(bluetoothDevice2, uuid);
                    return true;
                }
                return false;
            case 20482:
                Object obj3 = message.obj;
                if (obj3 instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) obj3;
                    SppDevice sppDevice = bluetoothSpp.getSppDevice(bluetoothDevice3);
                    SppConnectParam sppConnectParam = sppDevice == null ? bluetoothSpp.getBluetoothOption().getSppConnectParam() : sppDevice.getParam();
                    JL_Log.m61886d(bluetoothSpp.TAG, "MSG_RECONNECT_SPP", "device : " + bluetoothSpp.printDeviceInfo(bluetoothDevice3));
                    if (bluetoothSpp.connectSPPDevice(bluetoothDevice3, sppConnectParam)) {
                        return true;
                    }
                    bluetoothSpp.notifySppState(bluetoothDevice3, sppConnectParam.getFirstUUID(), 0);
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDevices() {
        JL_Log.m61886d(this.TAG, "clearDevices", "");
        Iterator<BluetoothDevice> it = getConnectedSppList().iterator();
        while (it.hasNext()) {
            disconnectSPPDevice(it.next());
        }
        this.sppDeviceMap.clear();
    }

    private void executeSppTimeoutTask(int i10, BluetoothDevice bluetoothDevice, UUID uuid, long j10) {
        this.uiHandler.removeMessages(i10);
        Message messageObtainMessage = this.uiHandler.obtainMessage(i10, bluetoothDevice);
        Bundle bundle = new Bundle();
        bundle.putSerializable(KEY_UUID, uuid);
        messageObtainMessage.setData(bundle);
        this.uiHandler.sendMessageDelayed(messageObtainMessage, j10);
    }

    public static BluetoothSpp getInstance() {
        if (instance == null) {
            synchronized (BluetoothSpp.class) {
                try {
                    if (instance == null) {
                        instance = new BluetoothSpp();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private SppDevice getSppDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.sppDeviceMap.get(bluetoothDevice.getAddress());
    }

    private BluetoothSocket getSppSocket(BluetoothDevice bluetoothDevice, UUID uuid) {
        SppDevice sppDevice = getSppDevice(bluetoothDevice);
        if (sppDevice == null || uuid == null) {
            return null;
        }
        return sppDevice.getSocket(uuid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBrEdrConnectionState(BluetoothDevice bluetoothDevice, int i10, int i11) {
        SppDevice sppDevice;
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getSppConnectingDevice()) && (sppDevice = getSppDevice(bluetoothDevice)) != null && this.uiHandler.hasMessages(20481)) {
            JL_Log.m61886d(this.TAG, "handleBrEdrConnectionState", ConnectUtil.formatString("device : %s, profile : %d, state : %d", printDeviceInfo(bluetoothDevice), Integer.valueOf(i10), Integer.valueOf(i11)));
            if (i11 == 0 || i11 == 2) {
                executeSppTimeoutTask(20481, bluetoothDevice, sppDevice.getConnectingUUID(), 0L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectionState(BluetoothDevice bluetoothDevice, UUID uuid, int i10, BluetoothSocket bluetoothSocket) {
        SppDevice sppDevice = getSppDevice(bluetoothDevice);
        if (sppDevice == null) {
            return;
        }
        sppDevice.getConnectingUUIDList().remove(uuid);
        if (i10 == 2) {
            ReceiveSppDataThread receiveSppDataThread = new ReceiveSppDataThread(bluetoothDevice, uuid, bluetoothSocket, new ReceiveSppDataThread.OnRecvSppDataListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothSpp.2
                @Override // com.jieli.bluetooth_connect.tool.spp.ReceiveSppDataThread.OnRecvSppDataListener
                public void onRecvSppData(long j10, BluetoothDevice bluetoothDevice2, UUID uuid2, byte[] bArr) {
                    JL_Log.m61890i(BluetoothSpp.this.TAG, "onRecvSppData", ConnectUtil.formatString("<<< device: %s, uuid: %s, \ndata: [%s]", bluetoothDevice2, uuid2, CHexConverter.byte2HexStr(bArr)));
                    BluetoothSpp.this.sppCallbackManager.onSppDataNotify(bluetoothDevice2, uuid2, bArr);
                }

                @Override // com.jieli.bluetooth_connect.tool.spp.ReceiveSppDataThread.OnRecvSppDataListener
                public void onThreadStart(long j10, UUID uuid2) {
                }

                @Override // com.jieli.bluetooth_connect.tool.spp.ReceiveSppDataThread.OnRecvSppDataListener
                public void onThreadStop(long j10, int i11, BluetoothDevice bluetoothDevice2, UUID uuid2) {
                    BluetoothSpp bluetoothSpp = BluetoothSpp.this;
                    if (i11 == 1) {
                        bluetoothSpp.notifySppState(bluetoothDevice2, uuid2, 0);
                    } else {
                        if (bluetoothSpp.disconnectSPPDevice(bluetoothDevice2, uuid2)) {
                            return;
                        }
                        BluetoothSpp.this.notifySppState(bluetoothDevice2, uuid2, 0);
                    }
                }
            });
            receiveSppDataThread.start();
            sppDevice.setReceiveSppDataThread(receiveSppDataThread);
        }
        notifySppState(bluetoothDevice, uuid, i10);
        UUID connectingUUID = sppDevice.getConnectingUUID();
        if (connectingUUID != null) {
            startConnectSpp(bluetoothDevice, connectingUUID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDeviceBondState(BluetoothDevice bluetoothDevice, int i10) {
        SppDevice sppDevice;
        long j10;
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getSppConnectingDevice()) && (sppDevice = getSppDevice(bluetoothDevice)) != null) {
            if (!sppDevice.isWaitingBoundState()) {
                if (i10 == 10) {
                    disconnectSPPDevice(bluetoothDevice);
                    return;
                }
                return;
            }
            UUID connectingUUID = sppDevice.getConnectingUUID();
            JL_Log.m61886d(this.TAG, "handleDeviceBondState", "device = " + printDeviceInfo(bluetoothDevice) + ", state = " + i10);
            if (i10 == 10) {
                notifySppState(bluetoothDevice, connectingUUID, 0);
                return;
            }
            if (i10 == 12) {
                if (BluetoothUtil.deviceHasA2dp(getContext(), bluetoothDevice) || BluetoothUtil.deviceHasHfp(getContext(), bluetoothDevice)) {
                    JL_Log.m61886d(this.TAG, "handleDeviceBondState", "Waiting for a2dp or hfp connect.");
                    j10 = 6000;
                } else {
                    JL_Log.m61886d(this.TAG, "handleDeviceBondState", "device has not a2dp and hfp.");
                    j10 = 0;
                }
                executeSppTimeoutTask(20481, bluetoothDevice, connectingUUID, j10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        SppDevice sppDevice;
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getSppConnectingDevice()) && (sppDevice = getSppDevice(bluetoothDevice)) != null && sppDevice.isWaitingUUID()) {
            JL_Log.m61886d(this.TAG, "handleDeviceUuids", ConnectUtil.formatString("Successfully obtained the UUID list[%d] for the device[%s].", Integer.valueOf(parcelUuidArr.length), bluetoothDevice));
            executeSppTimeoutTask(20481, bluetoothDevice, sppDevice.getConnectingUUID(), 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySppState(BluetoothDevice bluetoothDevice, UUID uuid, int i10) {
        int connection;
        BluetoothSpp bluetoothSpp;
        SppDevice sppDevice = getSppDevice(bluetoothDevice);
        if (sppDevice == null || (connection = sppDevice.getConnection(uuid)) == i10) {
            return;
        }
        JL_Log.m61886d(this.TAG, "notifySppState", ConnectUtil.formatString("device : %s, uuid : %s,\n status : %s, prevState : %s", printDeviceInfo(bluetoothDevice), uuid, BluetoothUtil.printConnectionState(i10), BluetoothUtil.printConnectionState(connection)));
        if (i10 != 1) {
            if (BluetoothUtil.deviceEquals(bluetoothDevice, getSppConnectingDevice())) {
                this.uiHandler.removeMessages(20480);
                this.uiHandler.removeMessages(20481);
            }
            if (i10 == 0) {
                boolean zHasMessages = this.uiHandler.hasMessages(20482);
                if (zHasMessages) {
                    this.uiHandler.removeMessages(20482);
                }
                if (!sppDevice.isSppConnected()) {
                    removeDevice(bluetoothDevice);
                }
                if (zHasMessages) {
                    BluetoothDevice bluetoothDevice2 = this.bluetoothDevice;
                    executeTimeoutTask(this.uiHandler, 20482, bluetoothDevice2 == null ? bluetoothDevice : bluetoothDevice2, 1000L);
                    return;
                }
                bluetoothSpp = this;
            } else {
                bluetoothSpp = this;
                if (i10 == 2 && getConnectedSPPDevice() == null) {
                    setConnectedSppDevice(bluetoothDevice);
                }
            }
            if (BluetoothUtil.deviceEquals(bluetoothSpp.bluetoothDevice, bluetoothDevice)) {
                bluetoothSpp.bluetoothDevice = null;
            }
        }
        sppDevice.setConnection(uuid, i10);
        postSppConnection(bluetoothDevice, uuid, i10);
    }

    private void postSppConnection(BluetoothDevice bluetoothDevice, UUID uuid, int i10) {
        this.sppCallbackManager.onSppConnection(bluetoothDevice, uuid, i10);
    }

    private void removeDevice(BluetoothDevice bluetoothDevice) {
        this.sppDeviceMap.remove(bluetoothDevice.getAddress());
        List<BluetoothDevice> connectedSppList = getConnectedSppList();
        BluetoothDevice connectedSPPDevice = getConnectedSPPDevice();
        if (connectedSppList.isEmpty() || !BluetoothUtil.deviceEquals(bluetoothDevice, connectedSPPDevice)) {
            return;
        }
        setConnectedSppDevice(connectedSppList.get(connectedSppList.size() - 1));
    }

    private void startConnectSpp(BluetoothDevice bluetoothDevice, UUID uuid) {
        JL_Log.m61886d(this.TAG, "startConnectSpp", "device : " + printDeviceInfo(bluetoothDevice) + ", uuid : " + uuid);
        if (bluetoothDevice == null || this.connectSppThread != null) {
            return;
        }
        ConnectSppThread connectSppThread = new ConnectSppThread(getContext(), bluetoothDevice, uuid, new OnThreadStateListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothSpp.1
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener
            public void onEnd(long j10, String str) {
                if (BluetoothSpp.this.connectSppThread == null || BluetoothSpp.this.connectSppThread.getId() != j10) {
                    return;
                }
                BluetoothSpp.this.connectSppThread = null;
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener
            public void onStart(long j10, String str) {
            }
        }, new ConnectSppThread.OnSppConnectionListener() { // from class: com.jieli.bluetooth_connect.impl.k
            @Override // com.jieli.bluetooth_connect.tool.spp.ConnectSppThread.OnSppConnectionListener
            public final void onConnection(BluetoothDevice bluetoothDevice2, UUID uuid2, int i10, BluetoothSocket bluetoothSocket) {
                this.f64222a.handleConnectionState(bluetoothDevice2, uuid2, i10, bluetoothSocket);
            }
        });
        this.connectSppThread = connectSppThread;
        connectSppThread.start();
    }

    private void stopConnectSpp() {
        ConnectSppThread connectSppThread = this.connectSppThread;
        if (connectSppThread != null) {
            connectSppThread.stopThread();
            this.connectSppThread = null;
        }
    }

    @SuppressLint({"MissingPermission"})
    private boolean tryToConnectSpp(SppDevice sppDevice, UUID uuid) {
        BluetoothSpp bluetoothSpp;
        UUID uuid2;
        BluetoothDevice device = sppDevice.getDevice();
        if (!this.bluetoothPair.isPaired(device)) {
            boolean zIsPairing = this.bluetoothPair.isPairing(device);
            sppDevice.setWaitingBoundState(zIsPairing);
            if (zIsPairing) {
                JL_Log.m61886d(this.TAG, "tryToConnectSpp", "device is pairing.");
                return true;
            }
            boolean zTryToPair = this.bluetoothPair.tryToPair(device);
            sppDevice.setWaitingBoundState(zTryToPair);
            JL_Log.m61886d(this.TAG, "tryToConnectSpp", "tryToPair : " + zTryToPair);
            return zTryToPair;
        }
        if (BluetoothUtil.deviceHasProfile(getContext(), device, uuid)) {
            bluetoothSpp = this;
            uuid2 = uuid;
        } else {
            bluetoothSpp = this;
            uuid2 = uuid;
            bluetoothSpp.executeSppTimeoutTask(20481, device, uuid2, 6000L);
            boolean zFetchUuidsWithSdp = device.fetchUuidsWithSdp();
            sppDevice.setWaitingUUID(zFetchUuidsWithSdp);
            JL_Log.m61886d(bluetoothSpp.TAG, "tryToConnectSpp", "fetchUuidsWithSdp : " + zFetchUuidsWithSdp);
            if (zFetchUuidsWithSdp) {
                return true;
            }
        }
        bluetoothSpp.executeSppTimeoutTask(20481, device, uuid2, 0L);
        return true;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public void addOnBtSppListener(OnBtSppListener onBtSppListener) {
        this.sppCallbackManager.addListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean connectSPPDevice(BluetoothDevice bluetoothDevice, SppConnectParam sppConnectParam) {
        BluetoothDevice connectedSPPDevice;
        if (checkBtEnvIsInvalid("connectSPPDevice", bluetoothDevice)) {
            return false;
        }
        List<UUID> sppUUIDs = sppConnectParam.getSppUUIDs();
        if (sppUUIDs.isEmpty()) {
            sppUUIDs.add(BluetoothConstant.UUID_SPP);
        }
        ArrayList arrayList = new ArrayList();
        for (UUID uuid : sppUUIDs) {
            if (!isConnectedSppDevice(bluetoothDevice, uuid)) {
                arrayList.add(uuid);
            }
        }
        if (arrayList.isEmpty()) {
            JL_Log.m61890i(this.TAG, "connectSPPDevice", ConnectUtil.formatString("SPP[%s] is connected.", bluetoothDevice));
            postSppConnection(bluetoothDevice, sppUUIDs.get(0), 2);
            return true;
        }
        BluetoothDevice sppConnectingDevice = getSppConnectingDevice();
        if (sppConnectingDevice != null) {
            JL_Log.m61890i(this.TAG, "connectSPPDevice", ConnectUtil.formatString("SPP[%s] is connecting.", sppConnectingDevice));
            if (BluetoothUtil.deviceEquals(sppConnectingDevice, bluetoothDevice)) {
                return true;
            }
            JL_Log.m61890i(this.TAG, "connectSPPDevice", ConnectUtil.formatString("Disconnect the currently connected device(%s) and connect the new device(%s).", sppConnectingDevice, bluetoothDevice));
            this.bluetoothDevice = bluetoothDevice;
            executeTimeoutTask(this.uiHandler, 20482, bluetoothDevice, 6000L);
            if (disconnectSPPDevice(sppConnectingDevice)) {
                return true;
            }
            removeTimeoutTask(this.uiHandler, 20482);
        }
        SppDevice sppDevice = getSppDevice(bluetoothDevice);
        if (sppDevice == null) {
            sppDevice = new SppDevice(bluetoothDevice, sppConnectParam);
            this.sppDeviceMap.put(bluetoothDevice.getAddress(), sppDevice);
        }
        SppDevice sppDevice2 = sppDevice;
        JL_Log.m61890i(this.TAG, "connectSPPDevice", "device : " + printDeviceInfo(bluetoothDevice) + ", " + sppConnectParam);
        List<UUID> connectingUUIDList = sppDevice2.getConnectingUUIDList();
        connectingUUIDList.clear();
        connectingUUIDList.addAll(arrayList);
        if (!getBluetoothOption().isUseMultiDevice() && (connectedSPPDevice = getConnectedSPPDevice()) != null && !BluetoothUtil.deviceEquals(connectedSPPDevice, bluetoothDevice)) {
            JL_Log.m61890i(this.TAG, "connectSPPDevice", ConnectUtil.formatString("The device is different from the currently connected device, so disconnect the currently connected device[%s].", printDeviceInfo(connectedSPPDevice)));
            this.bluetoothDevice = bluetoothDevice;
            executeTimeoutTask(this.uiHandler, 20482, bluetoothDevice, 6000L);
            if (disconnectSPPDevice(connectedSPPDevice)) {
                return true;
            }
            removeTimeoutTask(this.uiHandler, 20482);
        }
        UUID uuid2 = connectingUUIDList.get(0);
        executeSppTimeoutTask(20480, bluetoothDevice, uuid2, sppConnectParam.getTimeout());
        notifySppState(bluetoothDevice, uuid2, 1);
        boolean zTryToConnectSpp = tryToConnectSpp(sppDevice2, uuid2);
        if (!zTryToConnectSpp) {
            notifySppState(bluetoothDevice, uuid2, 0);
        }
        return zTryToConnectSpp;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void destroy() {
        JL_Log.m61890i(this.TAG, "destroy", "");
        this.sppCallbackManager.destroy();
        this.bluetoothPair.removeOnBtDevicePairListener(this.mOnBtDevicePairListener);
        this.bluetoothBrEdr.removeOnBrEdrListener(this.mOnBrEdrListener);
        stopConnectSpp();
        clearDevices();
        this.uiHandler.removeCallbacksAndMessages(null);
        instance = null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice, UUID uuid) {
        SppDevice sppDevice;
        if (checkBtEnvIsInvalid("disconnectSPPDevice", true, bluetoothDevice) || (sppDevice = getSppDevice(bluetoothDevice)) == null) {
            return false;
        }
        BluetoothSocket socket = sppDevice.getSocket(uuid);
        if (sppDevice.getConnection(uuid) != 1) {
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException e10) {
                    JL_Log.m61888e(this.TAG, "disconnectSPPDevice", "1 IOException while closing socket. " + e10.getMessage());
                } catch (NullPointerException e11) {
                    JL_Log.m61888e(this.TAG, "disconnectSPPDevice", "1 NullPointerException while closing socket (Known Android BT bug). " + e11.getMessage());
                } catch (Exception e12) {
                    JL_Log.m61888e(this.TAG, "disconnectSPPDevice", "1 Unexpected exception while closing socket. " + e12.getMessage());
                }
            }
            notifySppState(bluetoothDevice, uuid, 0);
            return true;
        }
        stopConnectSpp();
        notifySppState(bluetoothDevice, uuid, 0);
        if (socket != null && socket.isConnected()) {
            try {
                socket.close();
            } catch (IOException e13) {
                JL_Log.m61888e(this.TAG, "disconnectSPPDevice", "IOException while closing socket. " + e13.getMessage());
            } catch (NullPointerException e14) {
                JL_Log.m61888e(this.TAG, "disconnectSPPDevice", "NullPointerException while closing socket (Known Android BT bug). " + e14.getMessage());
            } catch (Exception e15) {
                JL_Log.m61888e(this.TAG, "disconnectSPPDevice", "Unexpected exception while closing socket. " + e15.getMessage());
            }
        }
        return true;
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public BluetoothDevice getConnectedSPPDevice() {
        for (SppDevice sppDevice : this.sppDeviceMap.values()) {
            if (sppDevice.isSppConnected() && sppDevice.isUsing()) {
                return sppDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public List<BluetoothDevice> getConnectedSppList() {
        ArrayList arrayList = new ArrayList();
        for (SppDevice sppDevice : this.sppDeviceMap.values()) {
            if (sppDevice.isSppConnected()) {
                arrayList.add(sppDevice.getDevice());
            }
        }
        return arrayList;
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.SPP_FUNCTION;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public BluetoothDevice getSppConnectingDevice() {
        for (SppDevice sppDevice : this.sppDeviceMap.values()) {
            if (sppDevice.isSppConnecting()) {
                return sppDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice, UUID uuid) {
        BluetoothSocket sppSocket = getSppSocket(bluetoothDevice, uuid);
        return sppSocket != null && sppSocket.isConnected();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean isSppConnecting() {
        return getSppConnectingDevice() != null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public void removeOnBtSppListener(OnBtSppListener onBtSppListener) {
        this.sppCallbackManager.removeListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public void setConnectedSppDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice connectedSPPDevice = getConnectedSPPDevice();
        if (BluetoothUtil.deviceEquals(getConnectedSPPDevice(), bluetoothDevice) || bluetoothDevice == null) {
            return;
        }
        SppDevice sppDevice = getSppDevice(connectedSPPDevice);
        if (sppDevice != null) {
            sppDevice.setUsing(false);
        }
        SppDevice sppDevice2 = getSppDevice(bluetoothDevice);
        if (sppDevice2 != null) {
            sppDevice2.setUsing(true);
            this.sppCallbackManager.onSwitchSppDevice(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public synchronized boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
        if (bluetoothDevice != null && bArr != null) {
            if (bArr.length != 0 && uuid != null) {
                BluetoothSocket sppSocket = getSppSocket(bluetoothDevice, uuid);
                if (sppSocket == null || !sppSocket.isConnected()) {
                    JL_Log.m61894w(this.TAG, "writeDataToSppDevice", ConnectUtil.formatString("Spp[%s] is disconnect.", uuid));
                    return false;
                }
                try {
                    sppSocket.getOutputStream().write(bArr);
                    JL_Log.m61886d(this.TAG, "writeDataToSppDevice", ConnectUtil.formatString("Successfully sent data to device(%s).\n %s", printDeviceInfo(bluetoothDevice, false), CHexConverter.byte2HexStr(bArr)));
                    return true;
                } catch (IOException e10) {
                    e10.printStackTrace();
                    JL_Log.m61894w(this.TAG, "writeDataToSppDevice", "IO Exception." + e10.getMessage());
                    return false;
                }
            }
        }
        JL_Log.m61894w(this.TAG, "writeDataToSppDevice", "Invalid Parameter.");
        return false;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice) {
        SppDevice sppDevice = getSppDevice(bluetoothDevice);
        if (sppDevice == null) {
            return false;
        }
        return sppDevice.isSppConnected();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public synchronized boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return writeDataToSppDevice(bluetoothDevice, getBluetoothOption().getSppUUID(), bArr);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    public boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice) {
        JL_Log.m61886d(this.TAG, "disconnectSPPDevice", "device : " + printDeviceInfo(bluetoothDevice));
        SppDevice sppDevice = getSppDevice(bluetoothDevice);
        if (sppDevice == null) {
            return false;
        }
        Iterator<UUID> it = sppDevice.getUuidStateMap().keySet().iterator();
        while (it.hasNext()) {
            disconnectSPPDevice(bluetoothDevice, it.next());
        }
        return true;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothSpp
    @SuppressLint({"MissingPermission"})
    public boolean connectSPPDevice(BluetoothDevice bluetoothDevice) {
        return connectSPPDevice(bluetoothDevice, getBluetoothOption().getSppConnectParam());
    }
}
