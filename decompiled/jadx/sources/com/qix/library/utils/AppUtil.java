package com.qix.library.utils;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelUuid;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.hjq.permissions.Permission;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes3.dex */
public class AppUtil {
    private static final long DOUBLE_CLICK_INTERVAL = 2000;
    private static int clickCount;
    private static long lastClickTime;
    private static int theClickCount;
    private static long theLastClickTime;

    public static int changeConnectStatus(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : 1;
        }
        return 3;
    }

    public static boolean checkHasConnectPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return isHasPermission(context, Permission.BLUETOOTH_CONNECT);
        }
        return true;
    }

    public static boolean checkHasScanPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return isHasPermission(context, Permission.BLUETOOTH_SCAN);
        }
        return true;
    }

    public static String createDownloadFolderFilePath(Context context, String... strArr) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(externalStorageDirectory.getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(Environment.DIRECTORY_DOWNLOADS);
        sb2.append(str);
        sb2.append(OtaConstant.DIR_ROOT);
        sb2.append(str);
        sb2.append("upgrade");
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists() && !file.mkdirs()) {
            JL_Log.m62341w("jieli", "create dir failed. filePath = ".concat(string));
        }
        return string.toString();
    }

    public static String createFilePath(Context context, String... strArr) {
        File externalFilesDir;
        if (context == null || strArr == null || strArr.length == 0 || (externalFilesDir = context.getExternalFilesDir(null)) == null || !externalFilesDir.exists()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(externalFilesDir.getPath());
        if (sb2.toString().endsWith(WatchConstant.FAT_FS_ROOT)) {
            sb2 = new StringBuilder(sb2.substring(0, sb2.lastIndexOf(WatchConstant.FAT_FS_ROOT)));
        }
        for (String str : strArr) {
            sb2.append(WatchConstant.FAT_FS_ROOT);
            sb2.append(str);
            File file = new File(sb2.toString());
            if ((!file.exists() || file.isFile()) && !file.mkdir()) {
                JL_Log.m62341w("jieli", "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }

    @SuppressLint({"MissingPermission"})
    public static boolean deviceHasProfile(Context context, BluetoothDevice bluetoothDevice, UUID uuid) {
        ParcelUuid[] uuids;
        if (BluetoothUtil.isBluetoothEnable() && bluetoothDevice != null && uuid != null && !TextUtils.isEmpty(uuid.toString()) && checkHasConnectPermission(context) && (uuids = bluetoothDevice.getUuids()) != null && uuids.length != 0) {
            for (ParcelUuid parcelUuid : uuids) {
                if (uuid.toString().toLowerCase(Locale.getDefault()).equalsIgnoreCase(parcelUuid.toString())) {
                    return true;
                }
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean enableBluetooth(Context context) {
        BluetoothAdapter defaultAdapter;
        if (!checkHasConnectPermission(context) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return false;
        }
        boolean zIsEnabled = defaultAdapter.isEnabled();
        return !zIsEnabled ? defaultAdapter.enable() : zIsEnabled;
    }

    @SuppressLint({"MissingPermission"})
    public static String getDeviceName(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !checkHasConnectPermission(context)) {
            return SystemInfoUtil.f16166NA;
        }
        String name = bluetoothDevice.getName();
        return TextUtils.isEmpty(name) ? SystemInfoUtil.f16166NA : name;
    }

    @SuppressLint({"MissingPermission"})
    public static int getDeviceType(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !checkHasConnectPermission(context)) {
            return 0;
        }
        return bluetoothDevice.getType();
    }

    public static String getFileNameByPath(String str) {
        return (!TextUtils.isEmpty(str) && str.contains(WatchConstant.FAT_FS_ROOT)) ? str.substring(str.lastIndexOf(WatchConstant.FAT_FS_ROOT) + 1) : str;
    }

    public static int isFastContinuousClick(long j10) {
        Log.d("ZHM", "isFastContinuousClick: " + clickCount);
        long time = new Date().getTime();
        if (time - lastClickTime <= j10) {
            clickCount++;
        } else {
            clickCount = 1;
        }
        lastClickTime = time;
        return clickCount;
    }

    public static boolean isFastDoubleClick(long j10) {
        long time = new Date().getTime();
        boolean z10 = time - lastClickTime <= j10;
        lastClickTime = time;
        return z10;
    }

    public static boolean isHasLocationPermission(Context context) {
        return isHasPermission(context, Permission.ACCESS_COARSE_LOCATION);
    }

    public static boolean isHasPermission(Context context, String str) {
        return context != null && C14715a.m76420a(context, str) == 0;
    }

    public static boolean isHasStoragePermission(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return isHasPermission(context, Permission.READ_EXTERNAL_STORAGE);
        }
        return isHasPermission(context, Permission.WRITE_EXTERNAL_STORAGE) && isHasPermission(context, Permission.READ_EXTERNAL_STORAGE);
    }

    @SuppressLint({"MissingPermission"})
    public static void printBleGattServices(Context context, BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, int i10) {
        if (bluetoothDevice == null || bluetoothGatt == null || !checkHasConnectPermission(context) || !JL_Log.isIsLog()) {
            return;
        }
        JL_Log.m62333d(BluetoothConstant.BLE_FUNCTION, String.format(Locale.getDefault(), "[[============================Bluetooth[%s], Discovery Services status[%d]=================================]]\n", BluetoothUtil.printBtDeviceInfo(context, bluetoothDevice), Integer.valueOf(i10)));
        List<BluetoothGattService> services = bluetoothGatt.getServices();
        if (services != null) {
            JL_Log.m62333d(BluetoothConstant.BLE_FUNCTION, "[[======Service Size:" + services.size() + "======================\n");
            for (BluetoothGattService bluetoothGattService : services) {
                if (bluetoothGattService != null) {
                    JL_Log.m62333d(BluetoothConstant.BLE_FUNCTION, "[[======Service:" + bluetoothGattService.getUuid() + "======================\n");
                    List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
                    if (characteristics != null) {
                        JL_Log.m62333d(BluetoothConstant.BLE_FUNCTION, "[[[[=============characteristics Size:" + characteristics.size() + "======================\n");
                        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : characteristics) {
                            if (bluetoothGattCharacteristic != null) {
                                JL_Log.m62333d(BluetoothConstant.BLE_FUNCTION, "[[[[=============characteristic:" + bluetoothGattCharacteristic.getUuid() + ",write type : " + bluetoothGattCharacteristic.getWriteType() + "======================\n");
                                List<BluetoothGattDescriptor> descriptors = bluetoothGattCharacteristic.getDescriptors();
                                if (descriptors != null) {
                                    JL_Log.m62333d(BluetoothConstant.BLE_FUNCTION, "[[[[[[=============descriptors Size:" + descriptors.size() + "======================\n");
                                    for (BluetoothGattDescriptor bluetoothGattDescriptor : descriptors) {
                                        if (bluetoothGattDescriptor != null) {
                                            JL_Log.m62333d(BluetoothConstant.BLE_FUNCTION, "[[[[[[=============descriptor:" + bluetoothGattDescriptor.getUuid() + ",permission:" + bluetoothGattDescriptor.getPermissions() + "\nvalue : " + CHexConver.byte2HexStr(bluetoothGattDescriptor.getValue()) + "======================\n");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        JL_Log.m62333d(BluetoothConstant.BLE_FUNCTION, "[[============================Bluetooth[" + BluetoothUtil.printBtDeviceInfo(context, bluetoothDevice) + "] Services show End=================================]]\n");
    }

    @SuppressLint({"MissingPermission"})
    public static boolean refreshBleDeviceCache(Context context, BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt != null && checkHasConnectPermission(context)) {
            try {
                return bluetoothGatt.getClass().getMethod("refresh", null).invoke(bluetoothGatt, null) == Boolean.TRUE;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static boolean isFastDoubleClick() {
        return isFastDoubleClick(DOUBLE_CLICK_INTERVAL);
    }

    public static int isFastContinuousClick() {
        return isFastContinuousClick(DOUBLE_CLICK_INTERVAL);
    }

    public static boolean isFastContinuousClick(long j10, int i10) {
        long time = new Date().getTime();
        if (time - theLastClickTime <= j10) {
            theClickCount++;
        } else {
            theClickCount = 1;
        }
        theLastClickTime = time;
        boolean z10 = theClickCount == i10;
        if (z10) {
            theLastClickTime = 0L;
            theClickCount = 0;
        }
        return z10;
    }
}
