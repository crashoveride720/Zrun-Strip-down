package com.qix.library.sdk;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.text.TextUtils;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.qix.library.utils.ALog;
import com.qix.library.utils.AppUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class HIDBondUtils {
    private static final String TAG = "HIDBondUtils";

    @SuppressLint({"MissingPermission"})
    public static boolean createBond(Context context, BluetoothDevice bluetoothDevice, int i10) {
        if (context != null && bluetoothDevice != null) {
            if (!AppUtil.checkHasConnectPermission(context)) {
                ALog.m63854w(TAG, "createBond: missing BLUETOOTH_CONNECT permission");
                return false;
            }
            try {
                Method method = BluetoothDevice.class.getMethod("createBond", Integer.TYPE);
                method.setAccessible(true);
                return Boolean.TRUE.equals((Boolean) method.invoke(bluetoothDevice, Integer.valueOf(i10)));
            } catch (Exception e10) {
                ALog.m63851e(TAG, "createBond failed: " + e10.getMessage());
            }
        }
        return false;
    }

    private static BluetoothAdapter getAdapter(Context context) {
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        if (bluetoothManager != null) {
            return bluetoothManager.getAdapter();
        }
        return null;
    }

    @SuppressLint({"MissingPermission"})
    public static int pairConnectedState(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        if (!AppUtil.checkHasConnectPermission(context)) {
            ALog.m63854w(TAG, "pairConnectedState: missing BLUETOOTH_CONNECT permission");
            return 0;
        }
        BluetoothAdapter adapter = getAdapter(context);
        if (adapter == null) {
            return 0;
        }
        BluetoothDevice remoteDevice = adapter.getRemoteDevice(str);
        ALog.m63854w(TAG, "bt绑定状态" + remoteDevice.getBondState());
        if (remoteDevice.getBondState() != 12) {
            return 0;
        }
        try {
            Method method = BluetoothDevice.class.getMethod("isConnected", null);
            method.setAccessible(true);
            return Boolean.TRUE.equals((Boolean) method.invoke(remoteDevice, null)) ? 2 : 1;
        } catch (Exception unused) {
            ALog.m63854w(TAG, "isConnected reflection failed, fallback to bond state only");
            return 1;
        }
    }

    private static boolean removeBond(BluetoothDevice bluetoothDevice) {
        try {
            return Boolean.TRUE.equals((Boolean) BluetoothDevice.class.getMethod("removeBond", null).invoke(bluetoothDevice, null));
        } catch (Exception e10) {
            ALog.m63851e(TAG, "removeBond failed: " + e10.getMessage());
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void removePairDevice(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!AppUtil.checkHasConnectPermission(context)) {
            ALog.m63854w(TAG, "removePairDevice: missing BLUETOOTH_CONNECT permission");
            return;
        }
        BluetoothAdapter adapter = getAdapter(context);
        if (adapter == null) {
            return;
        }
        BluetoothDevice remoteDevice = adapter.getRemoteDevice(str);
        if (remoteDevice.getBondState() == 12) {
            String str2 = TAG;
            ALog.m63850d(str2, "removePairDevice: " + remoteDevice.getAddress() + "  name  " + remoteDevice.getName());
            boolean zRemoveBond = removeBond(remoteDevice);
            StringBuilder sb2 = new StringBuilder("removePairDevice: remove = ");
            sb2.append(zRemoveBond);
            ALog.m63850d(str2, sb2.toString());
        }
    }
}
