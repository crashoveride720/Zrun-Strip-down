package com.jieli.bluetooth_connect.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.spp.BrEdrConnectParam;
import com.jieli.bluetooth_connect.bean.spp.ClassicDevice;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr;
import com.jieli.bluetooth_connect.interfaces.IBluetoothPair;
import com.jieli.bluetooth_connect.interfaces.listener.OnBrEdrListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.tool.callback.BrEdrEventCbManager;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class BluetoothBrEdr extends BluetoothBase implements IBluetoothBrEdr {
    private static final int MSG_CONNECT_A2DP_TIMEOUT = 16384;
    private static final int MSG_CONNECT_EDR_TIMEOUT = 16386;
    private static final int MSG_CONNECT_HFP_TIMEOUT = 16385;
    private static volatile BluetoothBrEdr instance;
    private volatile BluetoothDevice connectingA2dp;
    private volatile BluetoothDevice connectingHfp;
    private volatile boolean isInitA2dp;
    private volatile boolean isInitHfp;
    private BluetoothA2dp mBluetoothA2dp;
    private final BluetoothAdapter mBluetoothAdapter;
    private BluetoothHeadset mBluetoothHfp;
    private final IBluetoothPair mBluetoothPair;
    private final BrEdrEventCbManager mBrEdrEventCbManager;
    private final OnBtDevicePairListener mOnBtDevicePairListener;
    private BluetoothHandFreeReceiver mReceiver;
    private final Map<String, ClassicDevice> classicDeviceMap = Collections.synchronizedMap(new HashMap());
    private final Handler uiHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.impl.d
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return BluetoothBrEdr.m61805a(this.f64214a, message);
        }
    });
    private final BluetoothProfile.ServiceListener mBTServiceListener = new BluetoothProfile.ServiceListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBrEdr.1
        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i10, BluetoothProfile bluetoothProfile) {
            JL_Log.m61890i(BluetoothBrEdr.this.TAG, "onServiceConnected", "profile = " + i10);
            if (2 == i10) {
                BluetoothBrEdr.this.mBluetoothA2dp = (BluetoothA2dp) bluetoothProfile;
                BluetoothBrEdr.this.isInitA2dp = false;
            } else if (1 == i10) {
                BluetoothBrEdr.this.mBluetoothHfp = (BluetoothHeadset) bluetoothProfile;
                BluetoothBrEdr.this.isInitHfp = false;
            }
            BluetoothBrEdr.this.mBrEdrEventCbManager.onEdrService(true, i10, bluetoothProfile);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i10) {
            JL_Log.m61890i(BluetoothBrEdr.this.TAG, "onServiceDisconnected", "profile = " + i10);
            if (2 == i10) {
                BluetoothBrEdr.this.mBluetoothA2dp = null;
                BluetoothBrEdr.this.isInitA2dp = false;
            } else if (1 == i10) {
                BluetoothBrEdr.this.mBluetoothHfp = null;
                BluetoothBrEdr.this.isInitHfp = false;
            }
            BluetoothBrEdr.this.mBrEdrEventCbManager.onEdrService(false, i10, null);
        }
    };

    public class BluetoothHandFreeReceiver extends BroadcastReceiver {
        private BluetoothHandFreeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice;
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action) || (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) == null) {
                return;
            }
            action.getClass();
            switch (action) {
                case "android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED":
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 11);
                    JL_Log.m61886d(BluetoothBrEdr.this.TAG, "a2dp#ACTION_PLAYING_STATE_CHANGED", "state : " + intExtra);
                    break;
                case "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED":
                    int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    if (intExtra2 != -1) {
                        JL_Log.m61886d(BluetoothBrEdr.this.TAG, "hfp#ACTION_CONNECTION_STATE_CHANGED", "device : " + BluetoothBrEdr.this.printDeviceInfo(bluetoothDevice) + ", state : " + BluetoothUtil.printProfileState(intExtra2));
                        BluetoothBrEdr.this.onHfpStatus(bluetoothDevice, intExtra2);
                        break;
                    }
                    break;
                case "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED":
                    int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    if (intExtra3 != -1) {
                        JL_Log.m61886d(BluetoothBrEdr.this.TAG, "a2dp#ACTION_CONNECTION_STATE_CHANGED", "device : " + BluetoothBrEdr.this.printDeviceInfo(bluetoothDevice) + ", state : " + BluetoothUtil.printProfileState(intExtra3));
                        BluetoothBrEdr.this.onA2dpStatus(bluetoothDevice, BluetoothUtil.convertToConnection(intExtra3));
                        break;
                    }
                    break;
            }
        }
    }

    private BluetoothBrEdr() {
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBrEdr.2
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (z10) {
                    return;
                }
                BluetoothDevice connectingBrEdrDevice = BluetoothBrEdr.this.getConnectingBrEdrDevice();
                if (connectingBrEdrDevice != null) {
                    BluetoothBrEdr.this.onBrEdrConnection(connectingBrEdrDevice, 0);
                }
                BluetoothBrEdr.this.clearDevice(true);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i10) {
                BluetoothBrEdr.this.onBoundState(bluetoothDevice, i10);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
                BluetoothBrEdr.this.onDeviceUuids(bluetoothDevice, parcelUuidArr);
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, ErrorInfo errorInfo) {
                BluetoothBrEdr.this.onBoundState(bluetoothDevice, 10);
            }
        };
        this.mOnBtDevicePairListener = onBtDevicePairListener;
        BluetoothPair bluetoothPair = BluetoothPair.getInstance();
        this.mBluetoothPair = bluetoothPair;
        bluetoothPair.addOnBtDevicePairListener(onBtDevicePairListener);
        this.mBrEdrEventCbManager = new BrEdrEventCbManager();
        android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) getContext().getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        if (bluetoothManager != null) {
            this.mBluetoothAdapter = bluetoothManager.getAdapter();
        } else {
            this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        }
        initBrEdrService(getContext());
        registerReceiver();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m61805a(BluetoothBrEdr bluetoothBrEdr, Message message) {
        bluetoothBrEdr.getClass();
        switch (message.what) {
            case 16384:
                Object obj = message.obj;
                if (obj instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                    JL_Log.m61886d(bluetoothBrEdr.TAG, "MSG_CONNECT_A2DP_TIMEOUT", "device : " + bluetoothBrEdr.printDeviceInfo(bluetoothDevice));
                    bluetoothBrEdr.onA2dpStatus(bluetoothDevice, 0);
                    return true;
                }
                return false;
            case 16385:
                Object obj2 = message.obj;
                if (obj2 instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) obj2;
                    JL_Log.m61886d(bluetoothBrEdr.TAG, "MSG_CONNECT_HFP_TIMEOUT", "device : " + bluetoothBrEdr.printDeviceInfo(bluetoothDevice2));
                    bluetoothBrEdr.onHfpStatus(bluetoothDevice2, 0);
                    return true;
                }
                return false;
            case 16386:
                Object obj3 = message.obj;
                if (obj3 instanceof BluetoothDevice) {
                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) obj3;
                    JL_Log.m61886d(bluetoothBrEdr.TAG, "MSG_CONNECT_EDR_TIMEOUT", "device : " + bluetoothBrEdr.printDeviceInfo(bluetoothDevice3));
                    bluetoothBrEdr.onBrEdrConnection(bluetoothDevice3, 0);
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    private ClassicDevice addClassicDevice(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        ClassicDevice classicDevice = getClassicDevice(bluetoothDevice);
        if (classicDevice != null) {
            return classicDevice;
        }
        ClassicDevice connection = new ClassicDevice(bluetoothDevice, brEdrConnectParam).setConnection(isConnectedByProfile(bluetoothDevice));
        this.classicDeviceMap.put(bluetoothDevice.getAddress(), connection);
        return connection;
    }

    private boolean checkA2dpEnvIsInvalid(String str, BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid(str, bluetoothDevice)) {
            return true;
        }
        if (this.mBluetoothA2dp != null) {
            return false;
        }
        JL_Log.m61894w(this.TAG, str, "The A2DP service has not been initialized yet");
        return true;
    }

    private boolean checkHfpEnvIsInvalid(String str, BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid(str, bluetoothDevice)) {
            return true;
        }
        if (this.mBluetoothHfp != null) {
            return false;
        }
        JL_Log.m61894w(this.TAG, str, "The HFP service has not been initialized yet");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDevice(boolean z10) {
        if (z10) {
            for (ClassicDevice classicDevice : this.classicDeviceMap.values()) {
                if (classicDevice.getConnection() == 2) {
                    postBrEdrConnection(classicDevice.getDevice(), 0);
                }
            }
        }
        this.classicDeviceMap.clear();
    }

    private ClassicDevice getClassicDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.classicDeviceMap.get(bluetoothDevice.getAddress());
    }

    public static BluetoothBrEdr getInstance() {
        if (instance == null) {
            synchronized (BluetoothBrEdr.class) {
                try {
                    if (instance == null) {
                        instance = new BluetoothBrEdr();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private void initBrEdrService(Context context) {
        if (context == null || this.mBluetoothAdapter == null) {
            return;
        }
        if (this.mBluetoothA2dp == null && !this.isInitA2dp) {
            try {
                this.isInitA2dp = this.mBluetoothAdapter.getProfileProxy(context, this.mBTServiceListener, 2);
            } catch (Exception e10) {
                e10.printStackTrace();
                this.isInitA2dp = false;
            }
            if (!this.isInitA2dp) {
                JL_Log.m61894w(this.TAG, "initBrEdrService", "Failed to initialize A2DP management.");
            }
        }
        if (this.mBluetoothHfp != null || this.isInitHfp) {
            return;
        }
        try {
            this.isInitHfp = this.mBluetoothAdapter.getProfileProxy(context, this.mBTServiceListener, 1);
        } catch (Exception e11) {
            e11.printStackTrace();
            this.isInitHfp = false;
        }
        if (this.isInitHfp) {
            return;
        }
        JL_Log.m61894w(this.TAG, "initBrEdrService", "Failed to initialize HFP management.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i10) {
        JL_Log.m61886d(this.TAG, "onA2dpStatus", ConnectUtil.formatString("device : %s, status : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printConnectionState(i10)));
        this.mBrEdrEventCbManager.onA2dpStatus(bluetoothDevice, i10);
        if (i10 != 1 && BluetoothUtil.deviceEquals(bluetoothDevice, this.connectingA2dp)) {
            removeTimeoutTask(this.uiHandler, 16384);
            this.connectingA2dp = null;
        }
        onBtProfileConnectionState(bluetoothDevice, 2, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void onBoundState(BluetoothDevice bluetoothDevice, int i10) {
        ClassicDevice classicDevice;
        if (BluetoothUtil.deviceEquals(getConnectingBrEdrDevice(), bluetoothDevice) && (classicDevice = getClassicDevice(bluetoothDevice)) != null && classicDevice.isWaitingBoundState()) {
            JL_Log.m61886d(this.TAG, "onBoundState", ConnectUtil.formatString("device : %s, status : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printBoundState(i10)));
            if (i10 != 11) {
                classicDevice.setWaitingBoundState(false);
                if (i10 == 12) {
                    if (bluetoothDevice.getType() != 1) {
                        tryToConnectBrEdr(classicDevice);
                    }
                    executeTimeoutTask(this.uiHandler, 16386, bluetoothDevice, 6000L);
                } else if (i10 == 10) {
                    onBrEdrConnection(bluetoothDevice, 0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i10) {
        ClassicDevice classicDevice = getClassicDevice(bluetoothDevice);
        int connection = classicDevice == null ? -1 : classicDevice.getConnection();
        if (connection == i10) {
            return;
        }
        JL_Log.m61886d(this.TAG, "onBrEdrConnection", ConnectUtil.formatString("device : %s, prevStatus : %s, status : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printConnectionState(connection), BluetoothUtil.printConnectionState(i10)));
        if (classicDevice != null) {
            classicDevice.setConnection(i10);
        }
        if (i10 != 1) {
            removeTimeoutTask(this.uiHandler, 16386);
            if (i10 == 0) {
                this.classicDeviceMap.remove(bluetoothDevice.getAddress());
            }
        }
        postBrEdrConnection(bluetoothDevice, i10);
    }

    private void onBtProfileConnectionState(BluetoothDevice bluetoothDevice, int i10, int i11) {
        ClassicDevice classicDevice = getClassicDevice(bluetoothDevice);
        if (i11 == 0) {
            onBrEdrConnection(bluetoothDevice, 0);
            return;
        }
        if (i11 == 2) {
            if (i10 != 2) {
                removeTimeoutTask(this.uiHandler, 16386);
                if (classicDevice != null) {
                    classicDevice.setConnection(2);
                }
                if (connectByProfiles(bluetoothDevice)) {
                    return;
                }
                onBrEdrConnection(bluetoothDevice, 0);
                return;
            }
            onBrEdrConnection(bluetoothDevice, 2);
            int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
            JL_Log.m61886d(this.TAG, "onBtProfileConnectionState", "a2dp is connected, hfp status = " + BluetoothUtil.printConnectionState(iIsConnectedByHfp));
            if (iIsConnectedByHfp == 0) {
                connectByProfiles(bluetoothDevice);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        ClassicDevice classicDevice;
        this.mBrEdrEventCbManager.onDeviceUuids(bluetoothDevice, parcelUuidArr);
        if (BluetoothUtil.deviceEquals(getConnectingBrEdrDevice(), bluetoothDevice) && (classicDevice = getClassicDevice(bluetoothDevice)) != null && classicDevice.isWaitingUUID()) {
            classicDevice.setWaitingUUID(false);
            if (connectByProfiles(bluetoothDevice)) {
                return;
            }
            onBrEdrConnection(bluetoothDevice, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i10) {
        JL_Log.m61886d(this.TAG, "onHfpStatus", ConnectUtil.formatString("device : %s, status : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printConnectionState(i10)));
        this.mBrEdrEventCbManager.onHfpStatus(bluetoothDevice, i10);
        if (i10 != 1 && BluetoothUtil.deviceEquals(bluetoothDevice, this.connectingHfp)) {
            removeTimeoutTask(this.uiHandler, 16385);
            this.connectingHfp = null;
        }
        onBtProfileConnectionState(bluetoothDevice, 1, i10);
    }

    private void postBrEdrConnection(BluetoothDevice bluetoothDevice, int i10) {
        this.mBrEdrEventCbManager.onBrEdrConnection(bluetoothDevice, i10);
    }

    private void registerReceiver() {
        if (this.mReceiver == null) {
            this.mReceiver = new BluetoothHandFreeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            getContext().registerReceiver(this.mReceiver, intentFilter);
        }
    }

    @SuppressLint({"MissingPermission"})
    private boolean tryToConnectBrEdr(ClassicDevice classicDevice) {
        String str;
        boolean zConnectByProfiles;
        BluetoothDevice device = classicDevice.getDevice();
        if (device.getUuids() == null || device.getUuids().length == 0 || !(BluetoothUtil.deviceHasA2dp(getContext(), device) || BluetoothUtil.deviceHasHfp(getContext(), device))) {
            boolean zFetchUuidsWithSdp = device.fetchUuidsWithSdp();
            classicDevice.setWaitingUUID(zFetchUuidsWithSdp);
            if (!zFetchUuidsWithSdp) {
                onBrEdrConnection(device, 0);
            }
            str = "fetchUuidsWithSdp";
            zConnectByProfiles = zFetchUuidsWithSdp;
        } else {
            zConnectByProfiles = connectByProfiles(device);
            str = "connectByProfiles";
        }
        JL_Log.m61886d(this.TAG, "tryToConnectBrEdr", ConnectUtil.formatString("%s%s.", str, zConnectByProfiles ? "success" : "fail"));
        return zConnectByProfiles;
    }

    private void unregisterReceiver() {
        if (this.mReceiver != null) {
            getContext().unregisterReceiver(this.mReceiver);
            this.mReceiver = null;
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public void addOnBrEdrListener(OnBrEdrListener onBrEdrListener) {
        this.mBrEdrEventCbManager.addListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectBrEdrDevice(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        if (checkBtEnvIsInvalid("connectBrEdrDevice", bluetoothDevice) || brEdrConnectParam == null) {
            return false;
        }
        JL_Log.m61886d(this.TAG, "connectBrEdrDevice", "device : " + printDeviceInfo(bluetoothDevice) + ", " + brEdrConnectParam);
        if (isConnectedByProfile(bluetoothDevice) == 2) {
            postBrEdrConnection(bluetoothDevice, 2);
            return true;
        }
        BluetoothDevice connectingBrEdrDevice = getConnectingBrEdrDevice();
        if (connectingBrEdrDevice != null) {
            JL_Log.m61890i(this.TAG, "connectBrEdrDevice", "BR/EDR is connecting. device : " + printDeviceInfo(connectingBrEdrDevice));
            return false;
        }
        ClassicDevice classicDevice = getClassicDevice(bluetoothDevice);
        if (classicDevice == null) {
            classicDevice = new ClassicDevice(bluetoothDevice, brEdrConnectParam);
            this.classicDeviceMap.put(bluetoothDevice.getAddress(), classicDevice);
        }
        executeTimeoutTask(this.uiHandler, 16386, bluetoothDevice, 40000L);
        onBrEdrConnection(bluetoothDevice, 1);
        if (this.mBluetoothPair.isPaired(bluetoothDevice)) {
            return tryToConnectBrEdr(classicDevice);
        }
        boolean zIsPairing = this.mBluetoothPair.isPairing(bluetoothDevice);
        classicDevice.setWaitingBoundState(zIsPairing);
        if (zIsPairing) {
            JL_Log.m61886d(this.TAG, "connectBrEdrDevice", "Device is pairing.");
            return true;
        }
        boolean zTryToPair = this.mBluetoothPair.tryToPair(bluetoothDevice);
        classicDevice.setWaitingBoundState(zTryToPair);
        JL_Log.m61886d(this.TAG, "connectBrEdrDevice", "tryToPair : " + zTryToPair);
        if (!zTryToPair) {
            onBrEdrConnection(bluetoothDevice, 0);
        }
        return zTryToPair;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByA2dp(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        if (checkA2dpEnvIsInvalid("connectByA2Dp", bluetoothDevice)) {
            return false;
        }
        if (brEdrConnectParam == null || !brEdrConnectParam.isSupportA2DP()) {
            JL_Log.m61894w(this.TAG, "connectByA2dp", "A2DP service not supported.");
            return false;
        }
        if (!this.mBluetoothPair.isPaired(bluetoothDevice)) {
            JL_Log.m61890i(this.TAG, "connectByA2dp", ConnectUtil.formatString("Device[%s] not paired.", printDeviceInfo(bluetoothDevice)));
            return false;
        }
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        JL_Log.m61886d(this.TAG, "connectByA2dp", "a2dpState : " + BluetoothUtil.printConnectionState(iIsConnectedByA2dp));
        if (iIsConnectedByA2dp == 2) {
            onA2dpStatus(bluetoothDevice, 2);
            return true;
        }
        BluetoothDevice bluetoothDevice2 = this.connectingA2dp;
        if (bluetoothDevice2 != null) {
            JL_Log.m61886d(this.TAG, "connectByA2dp", ConnectUtil.formatString("A2DP is connecting. device : %s", printDeviceInfo(bluetoothDevice2)));
            return false;
        }
        boolean zConnectDeviceA2dp = iIsConnectedByA2dp == 1;
        this.connectingA2dp = bluetoothDevice;
        executeTimeoutTask(this.uiHandler, 16384, bluetoothDevice, 30000L);
        if (!zConnectDeviceA2dp) {
            zConnectDeviceA2dp = BluetoothUtil.connectDeviceA2dp(getContext(), this.mBluetoothA2dp, bluetoothDevice);
            JL_Log.m61886d(this.TAG, "connectByA2dp", "connectDeviceA2dp : " + zConnectDeviceA2dp);
        }
        if (!zConnectDeviceA2dp) {
            removeTimeoutTask(this.uiHandler, 16384);
        }
        return zConnectDeviceA2dp;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByHfp(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        if (checkHfpEnvIsInvalid("connectByHfp", bluetoothDevice)) {
            return false;
        }
        if (brEdrConnectParam == null || !brEdrConnectParam.isSupportHFP()) {
            JL_Log.m61894w(this.TAG, "connectByHfp", "HFP service not supported.");
            return false;
        }
        if (!this.mBluetoothPair.isPaired(bluetoothDevice)) {
            JL_Log.m61890i(this.TAG, "connectByHfp", ConnectUtil.formatString("Device[%s] not paired.", printDeviceInfo(bluetoothDevice)));
            return false;
        }
        int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
        JL_Log.m61886d(this.TAG, "connectByHfp", "hfpState : " + BluetoothUtil.printConnectionState(iIsConnectedByHfp));
        if (iIsConnectedByHfp == 2) {
            onHfpStatus(bluetoothDevice, 2);
            return true;
        }
        BluetoothDevice bluetoothDevice2 = this.connectingHfp;
        if (bluetoothDevice2 != null) {
            JL_Log.m61890i(this.TAG, "connectByHfp", ConnectUtil.formatString("HFP is connecting. device : %s ", printDeviceInfo(bluetoothDevice2)));
            return false;
        }
        boolean zConnectDeviceHfp = iIsConnectedByHfp == 1;
        this.connectingHfp = bluetoothDevice;
        executeTimeoutTask(this.uiHandler, 16385, bluetoothDevice, 30000L);
        if (!zConnectDeviceHfp) {
            zConnectDeviceHfp = BluetoothUtil.connectDeviceHfp(getContext(), this.mBluetoothHfp, bluetoothDevice);
            JL_Log.m61886d(this.TAG, "connectByHfp", "connectDeviceHfp : " + zConnectDeviceHfp);
        }
        if (!zConnectDeviceHfp) {
            removeTimeoutTask(this.uiHandler, 16385);
        }
        return zConnectDeviceHfp;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByProfiles(BluetoothDevice bluetoothDevice, BrEdrConnectParam brEdrConnectParam) {
        int iIsConnectedByA2dp;
        if (!checkBtEnvIsInvalid("connectByProfiles", bluetoothDevice) && brEdrConnectParam != null) {
            JL_Log.m61886d(this.TAG, "connectByProfiles", "device : " + printDeviceInfo(bluetoothDevice) + ", " + brEdrConnectParam);
            if (isConnectedByProfile(bluetoothDevice) == 2) {
                postBrEdrConnection(bluetoothDevice, 2);
                return true;
            }
            if (!this.mBluetoothPair.isPaired(bluetoothDevice)) {
                JL_Log.m61890i(this.TAG, "connectByProfiles", "Device not paired.");
                return false;
            }
            ClassicDevice classicDeviceAddClassicDevice = addClassicDevice(bluetoothDevice, brEdrConnectParam);
            executeTimeoutTask(this.uiHandler, 16386, bluetoothDevice, 30000L);
            onBrEdrConnection(bluetoothDevice, 1);
            boolean zIsSupportA2DP = brEdrConnectParam.isSupportA2DP();
            boolean z10 = zIsSupportA2DP && BluetoothUtil.deviceHasA2dp(getContext(), bluetoothDevice);
            JL_Log.m61886d(this.TAG, "connectByProfiles", "supportA2dp : " + zIsSupportA2DP + ", devHasA2dp : " + z10 + ", " + classicDeviceAddClassicDevice);
            if (z10) {
                iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
                if (iIsConnectedByA2dp == 0) {
                    boolean zConnectByA2dp = connectByA2dp(bluetoothDevice, brEdrConnectParam);
                    JL_Log.m61886d(this.TAG, "connectByProfiles", "connectByA2dp : " + zConnectByA2dp);
                    if (zConnectByA2dp) {
                        return true;
                    }
                } else if (iIsConnectedByA2dp == 1) {
                    return true;
                }
            } else {
                iIsConnectedByA2dp = 0;
            }
            boolean zIsSupportHFP = brEdrConnectParam.isSupportHFP();
            boolean z11 = zIsSupportHFP && BluetoothUtil.deviceHasHfp(getContext(), bluetoothDevice);
            JL_Log.m61886d(this.TAG, "connectByProfiles", "supportHfp : " + zIsSupportHFP + ", devHasHfp : " + z11);
            if (z11) {
                int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
                if (iIsConnectedByHfp != 1) {
                    if (iIsConnectedByHfp != 2) {
                        boolean zConnectByHfp = connectByHfp(bluetoothDevice, brEdrConnectParam);
                        JL_Log.m61886d(this.TAG, "connectByProfiles", "connectByHfp : " + zConnectByHfp);
                        if (!zConnectByHfp) {
                            onBrEdrConnection(bluetoothDevice, 0);
                        }
                        return zConnectByHfp;
                    }
                    onBrEdrConnection(bluetoothDevice, 2);
                }
                return true;
            }
            if (iIsConnectedByA2dp == 2) {
                onBrEdrConnection(bluetoothDevice, 2);
                return true;
            }
            onBrEdrConnection(bluetoothDevice, 0);
        }
        return false;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void destroy() {
        JL_Log.m61890i(this.TAG, "destroy", "");
        clearDevice(false);
        this.uiHandler.removeCallbacksAndMessages(null);
        this.mBluetoothPair.removeOnBtDevicePairListener(this.mOnBtDevicePairListener);
        this.mBrEdrEventCbManager.destroy();
        unregisterReceiver();
        instance = null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public boolean disconnectByProfiles(BluetoothDevice bluetoothDevice) {
        boolean zDisconnectFromHfp;
        if (checkBtEnvIsInvalid("disconnectByProfiles", bluetoothDevice)) {
            return false;
        }
        JL_Log.m61886d(this.TAG, "disconnectByProfiles", "device : " + printDeviceInfo(bluetoothDevice));
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        if (iIsConnectedByA2dp == 2) {
            if (getClassicDevice(bluetoothDevice) == null) {
                addClassicDevice(bluetoothDevice);
            }
            zDisconnectFromHfp = disconnectFromA2dp(bluetoothDevice);
            JL_Log.m61886d(this.TAG, "disconnectByProfiles", "disconnectFromA2dp : " + zDisconnectFromHfp);
        } else {
            zDisconnectFromHfp = false;
        }
        int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
        if (iIsConnectedByHfp == 2) {
            if (getClassicDevice(bluetoothDevice) == null) {
                addClassicDevice(bluetoothDevice);
            }
            zDisconnectFromHfp = disconnectFromHfp(bluetoothDevice);
            JL_Log.m61886d(this.TAG, "disconnectByProfiles", "disconnectFromHfp : " + zDisconnectFromHfp);
        }
        if (iIsConnectedByA2dp != 0 || iIsConnectedByHfp != 0) {
            return zDisconnectFromHfp;
        }
        postBrEdrConnection(bluetoothDevice, 0);
        return true;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean disconnectFromA2dp(BluetoothDevice bluetoothDevice) {
        if (checkA2dpEnvIsInvalid("disconnectFromA2dp", bluetoothDevice)) {
            return false;
        }
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        JL_Log.m61886d(this.TAG, "disconnectFromA2dp", "a2dpState : " + BluetoothUtil.printConnectionState(iIsConnectedByA2dp));
        if (iIsConnectedByA2dp == 1) {
            return false;
        }
        if (iIsConnectedByA2dp != 2) {
            onA2dpStatus(bluetoothDevice, 0);
            return true;
        }
        boolean zDisconnectDeviceA2dp = BluetoothUtil.disconnectDeviceA2dp(getContext(), this.mBluetoothA2dp, bluetoothDevice);
        JL_Log.m61886d(this.TAG, "disconnectFromA2dp", "disconnectDeviceA2dp : " + zDisconnectDeviceA2dp);
        return zDisconnectDeviceA2dp;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean disconnectFromHfp(BluetoothDevice bluetoothDevice) {
        if (checkHfpEnvIsInvalid("disconnectFromHfp", bluetoothDevice)) {
            return false;
        }
        int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
        JL_Log.m61886d(this.TAG, "disconnectFromHfp", "hfpState : " + BluetoothUtil.printConnectionState(iIsConnectedByHfp));
        if (iIsConnectedByHfp == 1) {
            return false;
        }
        if (iIsConnectedByHfp != 2) {
            onHfpStatus(bluetoothDevice, 0);
            return true;
        }
        boolean zDisconnectDeviceHfp = BluetoothUtil.disconnectDeviceHfp(getContext(), this.mBluetoothHfp, bluetoothDevice);
        JL_Log.m61886d(this.TAG, "disconnectFromHfp", "disconnectDeviceHfp : " + zDisconnectDeviceHfp);
        return zDisconnectDeviceHfp;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public BluetoothDevice getActivityBluetoothDevice() {
        return BluetoothUtil.getActivityDevice(getContext(), this.mBluetoothA2dp);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public BluetoothA2dp getBluetoothA2dp() {
        return this.mBluetoothA2dp;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public BluetoothHeadset getBluetoothHfp() {
        return this.mBluetoothHfp;
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public BluetoothDevice getConnectingBrEdrDevice() {
        for (ClassicDevice classicDevice : this.classicDeviceMap.values()) {
            if (classicDevice.getConnection() == 1) {
                return classicDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.CLASSIC_FUNCTION;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean isBrEdrConnecting() {
        return getConnectingBrEdrDevice() != null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public int isConnectedByA2dp(BluetoothDevice bluetoothDevice) {
        if (checkA2dpEnvIsInvalid("isConnectedByA2dp", bluetoothDevice)) {
            return 0;
        }
        List<BluetoothDevice> connectedDevices = this.mBluetoothA2dp.getConnectedDevices();
        if (connectedDevices != null) {
            Iterator<BluetoothDevice> it = connectedDevices.iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(bluetoothDevice.getAddress())) {
                    return 2;
                }
            }
        }
        return BluetoothUtil.convertToConnection(this.mBluetoothA2dp.getConnectionState(bluetoothDevice));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public int isConnectedByHfp(BluetoothDevice bluetoothDevice) {
        if (checkHfpEnvIsInvalid("isConnectedByHfp", bluetoothDevice)) {
            return 0;
        }
        List<BluetoothDevice> connectedDevices = this.mBluetoothHfp.getConnectedDevices();
        if (connectedDevices != null) {
            Iterator<BluetoothDevice> it = connectedDevices.iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(bluetoothDevice.getAddress())) {
                    return 2;
                }
            }
        }
        return BluetoothUtil.convertToConnection(this.mBluetoothHfp.getConnectionState(bluetoothDevice));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public int isConnectedByProfile(BluetoothDevice bluetoothDevice) {
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        return iIsConnectedByA2dp != 2 ? isConnectedByHfp(bluetoothDevice) : iIsConnectedByA2dp;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public void removeOnBrEdrListener(OnBrEdrListener onBrEdrListener) {
        this.mBrEdrEventCbManager.removeListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public boolean setActivityBluetoothDevice(BluetoothDevice bluetoothDevice) {
        List<BluetoothDevice> connectedDevices;
        if (checkA2dpEnvIsInvalid("setActivityBluetoothDevice", bluetoothDevice) || (connectedDevices = this.mBluetoothA2dp.getConnectedDevices()) == null || !connectedDevices.contains(bluetoothDevice)) {
            return false;
        }
        return BluetoothUtil.setActivityDevice(getContext(), this.mBluetoothA2dp, bluetoothDevice);
    }

    private ClassicDevice addClassicDevice(BluetoothDevice bluetoothDevice) {
        return addClassicDevice(bluetoothDevice, getBluetoothOption().getBrEdrConnectParam());
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByHfp(BluetoothDevice bluetoothDevice) {
        return connectByHfp(bluetoothDevice, getBluetoothOption().getBrEdrConnectParam());
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    public boolean connectByA2dp(BluetoothDevice bluetoothDevice) {
        return connectByA2dp(bluetoothDevice, getBluetoothOption().getBrEdrConnectParam());
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public boolean connectBrEdrDevice(BluetoothDevice bluetoothDevice) {
        return connectBrEdrDevice(bluetoothDevice, getBluetoothOption().getBrEdrConnectParam());
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public boolean connectByProfiles(BluetoothDevice bluetoothDevice) {
        return connectByProfiles(bluetoothDevice, getBluetoothOption().getBrEdrConnectParam());
    }
}
