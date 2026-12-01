package com.jieli.bluetooth_connect.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.ParcelUuid;
import android.os.Parcelable;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.interfaces.IBluetoothPair;
import com.jieli.bluetooth_connect.interfaces.callback.ResultCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener;
import com.jieli.bluetooth_connect.tool.bound.BoundTask;
import com.jieli.bluetooth_connect.tool.bound.DeviceBoundThread;
import com.jieli.bluetooth_connect.tool.callback.BtPairEventCbManager;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothPair extends BluetoothBase implements IBluetoothPair {
    public static volatile BluetoothPair instance;
    private BluetoothPairReceiver mBluetoothPairReceiver;
    private DeviceBoundThread mBoundThread;
    private final BtPairEventCbManager mBtPairEventCbManager = new BtPairEventCbManager();

    public class BluetoothPairReceiver extends BroadcastReceiver {
        private BluetoothPairReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            ParcelUuid[] parcelUuidArr;
            if (context == null || intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            action.getClass();
            switch (action) {
                case "android.bluetooth.adapter.action.STATE_CHANGED":
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                    int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                    if (intExtra != -1) {
                        JL_Log.m61886d(BluetoothPair.this.TAG, "ACTION_STATE_CHANGED", "prevState : " + intExtra2 + ", state : " + intExtra);
                        if (intExtra2 == -1 || intExtra2 != intExtra) {
                            if (intExtra == 10) {
                                if (BluetoothPair.this.mBoundThread != null) {
                                    BluetoothDevice taskDevice = BluetoothPair.this.mBoundThread.getTaskDevice();
                                    if (taskDevice != null) {
                                        BluetoothPair.this.mBtPairEventCbManager.onPairError(taskDevice, ErrorInfo.buildError(2));
                                    }
                                    BluetoothPair.this.stopPairTaskThread();
                                }
                                BluetoothPair.this.mBtPairEventCbManager.onAdapterStatus(false, BluetoothUtil.hasBle(context));
                            } else if (intExtra == 12) {
                                BluetoothPair.this.mBtPairEventCbManager.onAdapterStatus(true, BluetoothUtil.hasBle(context));
                            }
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.UUID":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (!BluetoothPair.this.checkBtEnvIsInvalid("ACTION_UUID", bluetoothDevice)) {
                        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("android.bluetooth.device.extra.UUID");
                        if (parcelableArrayExtra == null) {
                            parcelUuidArr = new ParcelUuid[0];
                            JL_Log.m61886d(BluetoothPair.this.TAG, "ACTION_UUID", "no uuids");
                        } else {
                            ParcelUuid[] parcelUuidArr2 = new ParcelUuid[parcelableArrayExtra.length];
                            StringBuilder sb2 = new StringBuilder("\n┌--------------------------\n");
                            for (int i10 = 0; i10 < parcelableArrayExtra.length; i10++) {
                                ParcelUuid parcelUuidFromString = ParcelUuid.fromString(parcelableArrayExtra[i10].toString());
                                parcelUuidArr2[i10] = parcelUuidFromString;
                                sb2.append(ConnectUtil.formatString("├ uuid[%s] \n", parcelUuidFromString.toString()));
                            }
                            sb2.append("└--------------------------\n");
                            JL_Log.m61886d(BluetoothPair.this.TAG, "ACTION_UUID", sb2.toString());
                            parcelUuidArr = parcelUuidArr2;
                        }
                        BluetoothPair.this.mBtPairEventCbManager.onDeviceUuids(bluetoothDevice, parcelUuidArr);
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.BOND_STATE_CHANGED":
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (!BluetoothPair.this.checkBtEnvIsInvalid("ACTION_BOND_STATE_CHANGED", bluetoothDevice2)) {
                        int bondState = bluetoothDevice2.getBondState();
                        JL_Log.m61886d(BluetoothPair.this.TAG, "ACTION_BOND_STATE_CHANGED", "device : " + BluetoothPair.this.printDeviceInfo(bluetoothDevice2) + ", bound : " + BluetoothUtil.printBoundState(bondState));
                        if (bondState == 10 || bondState == 12) {
                            BluetoothPair.this.wakeupPairTaskThread(bluetoothDevice2, bondState);
                        }
                        BluetoothPair.this.mBtPairEventCbManager.onBtDeviceBond(bluetoothDevice2, bondState);
                        break;
                    }
                    break;
            }
        }
    }

    private BluetoothPair() {
        registerReceiver();
    }

    private boolean addPairTask(BoundTask boundTask) {
        if (boundTask == null) {
            return false;
        }
        startPairTaskThread();
        return this.mBoundThread.addTask(boundTask);
    }

    @SuppressLint({"MissingPermission"})
    private int getDeviceBoundWay(BluetoothDevice bluetoothDevice) {
        int i10 = 0;
        if (checkBtEnvIsInvalid("getDeviceBoundWay", bluetoothDevice)) {
            return 0;
        }
        if (getBluetoothOption().isSupportCTKD() && bluetoothDevice.getType() == 3) {
            JL_Log.m61886d(this.TAG, "getDeviceBoundWay", "support CTKD. isSupportLEA : false");
            i10 = 1;
        }
        JL_Log.m61886d(this.TAG, "getDeviceBoundWay", "pairWay : " + BluetoothUtil.printTransport(i10));
        return i10;
    }

    public static BluetoothPair getInstance() {
        if (instance == null) {
            synchronized (BluetoothPair.class) {
                try {
                    if (instance == null) {
                        instance = new BluetoothPair();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private void registerReceiver() {
        if (this.mBluetoothPairReceiver == null) {
            this.mBluetoothPairReceiver = new BluetoothPairReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.UUID");
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            getContext().registerReceiver(this.mBluetoothPairReceiver, intentFilter);
        }
    }

    private void startPairTaskThread() {
        if (this.mBoundThread == null) {
            DeviceBoundThread deviceBoundThread = new DeviceBoundThread(this, new OnThreadStateListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothPair.3
                @Override // com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener
                public void onEnd(long j10, String str) {
                    if (BluetoothPair.this.mBoundThread == null || BluetoothPair.this.mBoundThread.getId() != j10) {
                        return;
                    }
                    BluetoothPair.this.mBoundThread = null;
                }

                @Override // com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener
                public void onStart(long j10, String str) {
                }
            });
            this.mBoundThread = deviceBoundThread;
            deviceBoundThread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopPairTaskThread() {
        DeviceBoundThread deviceBoundThread = this.mBoundThread;
        if (deviceBoundThread == null) {
            return;
        }
        deviceBoundThread.stopThread();
        this.mBoundThread = null;
    }

    private void unregisterReceiver() {
        if (this.mBluetoothPairReceiver != null) {
            getContext().unregisterReceiver(this.mBluetoothPairReceiver);
            this.mBluetoothPairReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wakeupPairTaskThread(BluetoothDevice bluetoothDevice, int i10) {
        DeviceBoundThread deviceBoundThread = this.mBoundThread;
        if (deviceBoundThread == null) {
            return;
        }
        deviceBoundThread.wakeup(bluetoothDevice, i10);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public void addOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener) {
        this.mBtPairEventCbManager.addListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void destroy() {
        JL_Log.m61890i(this.TAG, "destroy", "");
        unregisterReceiver();
        stopPairTaskThread();
        this.mBtPairEventCbManager.destroy();
        instance = null;
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth_connect.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.BOUND_FUNCTION;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public List<BluetoothDevice> getPairedDevices() {
        return BluetoothUtil.getPairedDevices(getContext());
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    @SuppressLint({"MissingPermission"})
    public boolean isPaired(BluetoothDevice bluetoothDevice) {
        return !checkBtEnvIsInvalid("isPaired", bluetoothDevice) && 12 == bluetoothDevice.getBondState();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    @SuppressLint({"MissingPermission"})
    public boolean isPairing(BluetoothDevice bluetoothDevice) {
        return !checkBtEnvIsInvalid("isPaired", bluetoothDevice) && 11 == bluetoothDevice.getBondState();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    @SuppressLint({"MissingPermission"})
    public boolean pair(BluetoothDevice bluetoothDevice, int i10) {
        if (checkBtEnvIsInvalid("pair", bluetoothDevice)) {
            return false;
        }
        if (i10 < 0 || i10 > 2) {
            i10 = 0;
        }
        if (i10 == 0) {
            boolean zCreateBond = BluetoothUtil.createBond(getContext(), bluetoothDevice);
            JL_Log.m61886d(this.TAG, "pair", "createBond ---> " + zCreateBond);
            return zCreateBond;
        }
        boolean zCreateBond2 = BluetoothUtil.createBond(getContext(), bluetoothDevice, i10);
        JL_Log.m61886d(this.TAG, "pair", "createBond pairWay = " + BluetoothUtil.printTransport(i10) + ", result : " + zCreateBond2);
        if (zCreateBond2) {
            return zCreateBond2;
        }
        boolean zCreateBond3 = BluetoothUtil.createBond(getContext(), bluetoothDevice);
        JL_Log.m61890i(this.TAG, "pair", "Failed to pair with way, so createBond result : " + zCreateBond3);
        return zCreateBond3;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public void removeOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener) {
        this.mBtPairEventCbManager.removeListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean tryToPair(final BluetoothDevice bluetoothDevice, int i10) {
        if (checkBtEnvIsInvalid("tryToPair", bluetoothDevice)) {
            return false;
        }
        return addPairTask(new BoundTask(bluetoothDevice, 0).setPairWay(i10).setCallback(new ResultCallback<BluetoothDevice>() { // from class: com.jieli.bluetooth_connect.impl.BluetoothPair.1
            @Override // com.jieli.bluetooth_connect.interfaces.callback.ResultCallback
            public void onFail(int i11, String str) {
                BluetoothPair.this.mBtPairEventCbManager.onPairError(bluetoothDevice, ErrorInfo.buildError(i11, 0, str));
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.ResultCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2) {
            }
        }));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean tryToUnPair(final BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("tryToUnPair", bluetoothDevice)) {
            return false;
        }
        return addPairTask(new BoundTask(bluetoothDevice, 1).setCallback(new ResultCallback<BluetoothDevice>() { // from class: com.jieli.bluetooth_connect.impl.BluetoothPair.2
            @Override // com.jieli.bluetooth_connect.interfaces.callback.ResultCallback
            public void onFail(int i10, String str) {
                BluetoothPair.this.mBtPairEventCbManager.onPairError(bluetoothDevice, ErrorInfo.buildError(i10, 0, str));
            }

            @Override // com.jieli.bluetooth_connect.interfaces.callback.ResultCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2) {
            }
        }));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    @SuppressLint({"MissingPermission"})
    public boolean unPair(BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("unPair", bluetoothDevice)) {
            return false;
        }
        boolean zRemoveBond = BluetoothUtil.removeBond(getContext(), bluetoothDevice);
        JL_Log.m61886d(this.TAG, "unPair", "result : " + zRemoveBond);
        return zRemoveBond;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    public boolean tryToPair(BluetoothDevice bluetoothDevice) {
        return tryToPair(bluetoothDevice, getDeviceBoundWay(bluetoothDevice));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothPair
    @SuppressLint({"MissingPermission"})
    public boolean pair(BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("pair", bluetoothDevice)) {
            return false;
        }
        return pair(bluetoothDevice, getDeviceBoundWay(bluetoothDevice));
    }
}
