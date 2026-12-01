package com.jieli.bluetooth_connect.util;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.jl_rcsp.util.CHexConver;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BluetoothUtil {
    private static final String DEEP_NESTED_LAST_PREFIX = "│   │   └── ";
    private static final String DEEP_NESTED_PREFIX = "│   │   ├── ";
    private static final String ITEM_PREFIX = "├── ";
    private static final String LAST_ITEM_PREFIX = "└── ";
    private static final String NESTED_ITEM_PREFIX = "│   ├── ";
    private static final String NESTED_LAST_ITEM_PREFIX = "│   └── ";
    private static final String TAG = "BluetoothUtil";
    private static final char[] mChars = CHexConver.f65630a.toCharArray();
    private static final String SEPARATOR = repeatString("═", 50);
    private static final String SUB_SEPARATOR = repeatString("─", 40);

    public static byte[] addressCovertToByteArray(String str) {
        if (str != null && str.contains(SystemInfoUtil.COLON)) {
            String strReplace = str.replace(SystemInfoUtil.COLON, "");
            int length = strReplace.length() / 2;
            byte[] bArr = new byte[length];
            if (length == 6) {
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 * 2;
                    int i12 = i11 + 2;
                    if (i12 <= strReplace.length()) {
                        try {
                            bArr[i10] = (byte) Integer.valueOf(strReplace.substring(i11, i12), 16).intValue();
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                }
                return bArr;
            }
        }
        return null;
    }

    private static boolean checkExistProperty(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean connectDeviceA2dp(Context context, BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        if (bluetoothA2dp != null && bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = bluetoothA2dp.getClass().getMethod("connect", BluetoothDevice.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothA2dp, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "connectDeviceA2dp", "Exception: " + e10);
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean connectDeviceHfp(Context context, BluetoothHeadset bluetoothHeadset, BluetoothDevice bluetoothDevice) {
        if (bluetoothHeadset != null && bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = bluetoothHeadset.getClass().getMethod("connect", BluetoothDevice.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothHeadset, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "connectDeviceHfp", "Exception : " + e10.getMessage());
            }
        }
        return false;
    }

    public static int convertToConnection(int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                return 0;
            }
        }
        return i11;
    }

    @SuppressLint({"DiscouragedPrivateApi"})
    public static boolean createBond(Context context, BluetoothDevice bluetoothDevice, int i10) {
        if (bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = BluetoothDevice.class.getMethod("createBond", Integer.TYPE);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothDevice, Integer.valueOf(i10));
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "createBond", "transport : " + i10 + ", Exception : " + e10);
            }
        }
        return false;
    }

    public static boolean deviceEquals(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        return (bluetoothDevice == null || bluetoothDevice2 == null || !bluetoothDevice.getAddress().equals(bluetoothDevice2.getAddress())) ? false : true;
    }

    public static boolean deviceHasA2dp(Context context, BluetoothDevice bluetoothDevice) {
        return deviceHasProfile(context, bluetoothDevice, BluetoothConstant.UUID_A2DP);
    }

    public static boolean deviceHasHfp(Context context, BluetoothDevice bluetoothDevice) {
        return deviceHasProfile(context, bluetoothDevice, BluetoothConstant.UUID_HFP);
    }

    @SuppressLint({"MissingPermission"})
    public static boolean deviceHasProfile(Context context, BluetoothDevice bluetoothDevice, UUID uuid) {
        ParcelUuid[] uuids;
        if (bluetoothDevice == null || uuid == null || TextUtils.isEmpty(uuid.toString()) || !ConnectUtil.isHasConnectPermission(context) || !isBluetoothEnable() || (uuids = bluetoothDevice.getUuids()) == null) {
            return false;
        }
        for (ParcelUuid parcelUuid : uuids) {
            if (parcelUuid != null && uuid.toString().equalsIgnoreCase(parcelUuid.toString())) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean disableBluetooth(Context context) {
        BluetoothAdapter defaultAdapter;
        if (!ConnectUtil.isHasConnectPermission(context) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return false;
        }
        if (defaultAdapter.isEnabled()) {
            return defaultAdapter.disable();
        }
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean disconnectDeviceA2dp(Context context, BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        if (bluetoothA2dp != null && bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = bluetoothA2dp.getClass().getMethod("disconnect", BluetoothDevice.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothA2dp, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "disconnectDeviceA2dp", "Exception : " + e10);
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean disconnectDeviceHfp(Context context, BluetoothHeadset bluetoothHeadset, BluetoothDevice bluetoothDevice) {
        if (bluetoothHeadset != null && bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = bluetoothHeadset.getClass().getMethod("disconnect", BluetoothDevice.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothHeadset, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "disconnectDeviceHfp", "Exception : " + e10);
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean enableBluetooth(Context context) {
        BluetoothAdapter defaultAdapter;
        if (!ConnectUtil.isHasConnectPermission(context) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return false;
        }
        if (defaultAdapter.isEnabled()) {
            return true;
        }
        return defaultAdapter.enable();
    }

    public static int formatBleMtu(int i10) {
        if (i10 < 20) {
            i10 = 20;
        }
        if (i10 > 509) {
            return 509;
        }
        return i10;
    }

    private static String formatDescriptorValue(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? "<empty>" : ConnectUtil.formatString("0x%s", CHexConverter.byte2HexStr(bArr));
    }

    private static String formatProperties(int i10) {
        ArrayList arrayList = new ArrayList();
        if (checkExistProperty(i10, 1)) {
            arrayList.add("BROADCAST");
        }
        if (checkExistProperty(i10, 2)) {
            arrayList.add("READ");
        }
        if (checkExistProperty(i10, 4)) {
            arrayList.add("WRITE NO RESPONSE");
        }
        if (checkExistProperty(i10, 8)) {
            arrayList.add("WRITE");
        }
        if (checkExistProperty(i10, 16)) {
            arrayList.add("NOTIFY");
        }
        if (checkExistProperty(i10, 32)) {
            arrayList.add("INDICATE");
        }
        if (checkExistProperty(i10, 64)) {
            arrayList.add("SIGNED WRITE");
        }
        if (checkExistProperty(i10, 128)) {
            arrayList.add("EXTENDED PROPS");
        }
        return arrayList.isEmpty() ? "NONE" : String.join(", ", arrayList);
    }

    @SuppressLint({"DiscouragedPrivateApi", "MissingPermission"})
    public static BluetoothDevice getActivityDevice(Context context, BluetoothA2dp bluetoothA2dp) {
        if (bluetoothA2dp != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = bluetoothA2dp.getClass().getMethod("getActiveDevice", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothA2dp, null);
                if (objInvoke instanceof BluetoothDevice) {
                    return (BluetoothDevice) objInvoke;
                }
                return null;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "getActivityDevice", "Exception: " + e10);
            }
        }
        return null;
    }

    @SuppressLint({"DiscouragedPrivateApi", "MissingPermission"})
    public static int getBtAdapterConnectionState(Context context, BluetoothAdapter bluetoothAdapter) {
        if (!ConnectUtil.isHasConnectPermission(context) || bluetoothAdapter == null) {
            return 0;
        }
        try {
            Method method = BluetoothAdapter.class.getMethod("getConnectionState", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(bluetoothAdapter, null);
            if (objInvoke instanceof Integer) {
                return ((Integer) objInvoke).intValue();
            }
            return 0;
        } catch (Exception e10) {
            JL_Log.m61888e(TAG, "getBtAdapterConnectionState", "Exception: " + e10);
            return 0;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static List<BluetoothDevice> getConnectedBleDeviceList(Context context) {
        return (ConnectUtil.isHasConnectPermission(context) && isBluetoothEnable()) ? new ArrayList() : new ArrayList();
    }

    public static Method getDeclaredMethod() throws Exception {
        return Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
    }

    @SuppressLint({"MissingPermission"})
    public static String getDeviceName(Context context, BluetoothDevice bluetoothDevice) {
        String name;
        return (bluetoothDevice == null || !ConnectUtil.isHasConnectPermission(context) || (name = bluetoothDevice.getName()) == null || name.isEmpty()) ? SystemInfoUtil.f16166NA : name;
    }

    @SuppressLint({"MissingPermission"})
    public static List<BluetoothDevice> getPairedBLEDevices(Context context) {
        if (!ConnectUtil.isHasConnectPermission(context)) {
            return new ArrayList();
        }
        List<BluetoothDevice> pairedDevices = getPairedDevices(context);
        ArrayList arrayList = new ArrayList();
        for (BluetoothDevice bluetoothDevice : pairedDevices) {
            int type = bluetoothDevice.getType();
            if (type == 2 || type == 3) {
                arrayList.add(bluetoothDevice);
            }
        }
        return arrayList;
    }

    @SuppressLint({"MissingPermission"})
    public static List<BluetoothDevice> getPairedDevices(Context context) {
        if (!ConnectUtil.isHasConnectPermission(context)) {
            return new ArrayList();
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
        if (bondedDevices != null) {
            arrayList.addAll(bondedDevices);
        }
        return arrayList;
    }

    public static BluetoothDevice getRemoteDevice(Context context, String str) {
        BluetoothAdapter defaultAdapter;
        if (!CHexConverter.checkBluetoothAddress(str) || !ConnectUtil.isHasConnectPermission(context) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return null;
        }
        try {
            return defaultAdapter.getRemoteDevice(str);
        } catch (Exception e10) {
            JL_Log.m61888e(TAG, "getRemoteDevice", "Exception : " + e10);
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static List<BluetoothDevice> getSystemConnectedBtDeviceList(Context context) {
        if (!ConnectUtil.isHasConnectPermission(context)) {
            return new ArrayList();
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            int btAdapterConnectionState = getBtAdapterConnectionState(context, defaultAdapter);
            if (btAdapterConnectionState == 2 || btAdapterConnectionState == 0) {
                for (BluetoothDevice bluetoothDevice : defaultAdapter.getBondedDevices()) {
                    if (isBTConnected(context, bluetoothDevice)) {
                        arrayList.add(bluetoothDevice);
                    }
                }
            }
            return arrayList;
        } catch (Exception e10) {
            JL_Log.m61888e(TAG, "getSystemConnectedBtDeviceList", "Exception: " + e10);
            return arrayList;
        }
    }

    public static boolean hasBle(Context context) {
        return context != null && context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                char[] cArr = mChars;
                sb2.append(cArr[(bArr[i10] & 255) >> 4]);
                sb2.append(cArr[bArr[i10] & 15]);
                if (i10 != bArr.length - 1) {
                    sb2.append(SystemInfoUtil.COLON);
                }
            }
        }
        return sb2.toString();
    }

    public static byte[] hexStringCovertToByteArray(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            int i12 = i11 + 2;
            if (i12 <= str.length()) {
                try {
                    bArr[i10] = (byte) Integer.valueOf(str.substring(i11, i12), 16).intValue();
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        return bArr;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isBTConnected(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = BluetoothDevice.class.getMethod("isConnected", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothDevice, null);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "isBTConnected", "Exception: " + e10);
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    @Deprecated
    public static boolean isBleConnected(Context context, BluetoothDevice bluetoothDevice) {
        List<BluetoothDevice> connectedBleDeviceList;
        if (bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context) && (connectedBleDeviceList = getConnectedBleDeviceList(context)) != null && !connectedBleDeviceList.isEmpty()) {
            Iterator<BluetoothDevice> it = connectedBleDeviceList.iterator();
            while (it.hasNext()) {
                if (deviceEquals(bluetoothDevice, it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isBluetoothEnable() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    @SuppressLint({"MissingPermission"})
    public static void printBleGattServices(Context context, BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, int i10) {
        int i11;
        if (bluetoothDevice == null || bluetoothGatt == null || !ConnectUtil.isHasConnectPermission(context)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("\n");
        String name = bluetoothDevice.getName();
        String address = bluetoothDevice.getAddress();
        List<BluetoothGattService> services = bluetoothGatt.getServices();
        String str = SEPARATOR;
        sb2.append(str);
        sb2.append("\n  BLE Device Information\n");
        sb2.append(str);
        sb2.append("\n  Name:    ");
        if (name == null) {
            name = "Unknown";
        }
        sb2.append(name);
        sb2.append("\n  Address: ");
        if (address == null) {
            address = "Unknown";
        }
        sb2.append(address);
        sb2.append("\n  Services Count: ");
        sb2.append(services != null ? services.size() : 0);
        sb2.append("\n  Status:  ");
        sb2.append(ConnectUtil.formatInt(i10));
        sb2.append("\n");
        sb2.append(str);
        sb2.append("\n");
        if (services != null) {
            int i12 = 0;
            while (i12 < services.size()) {
                BluetoothGattService bluetoothGattService = services.get(i12);
                if (bluetoothGattService != null) {
                    int i13 = 1;
                    boolean z10 = i12 == services.size() - 1;
                    sb2.append(z10 ? LAST_ITEM_PREFIX : ITEM_PREFIX);
                    sb2.append("Service [");
                    sb2.append(UuidUtil.read16BitUUID(bluetoothGattService.getUuid()));
                    sb2.append("]\n");
                    String str2 = z10 ? "    " : "│   ";
                    sb2.append(str2);
                    sb2.append(SUB_SEPARATOR);
                    sb2.append("\n");
                    List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
                    sb2.append(str2);
                    sb2.append("  Characteristics Count: ");
                    sb2.append(characteristics == null ? 0 : characteristics.size());
                    sb2.append("\n");
                    if (characteristics != null && !characteristics.isEmpty()) {
                        int i14 = 0;
                        while (i14 < characteristics.size()) {
                            BluetoothGattCharacteristic bluetoothGattCharacteristic = characteristics.get(i14);
                            if (bluetoothGattCharacteristic != null) {
                                int i15 = i14 == characteristics.size() - i13 ? i13 : 0;
                                String strConcat = str2.concat(i15 != 0 ? NESTED_LAST_ITEM_PREFIX : NESTED_ITEM_PREFIX);
                                String strConcat2 = str2.concat("│   │   ");
                                String properties = formatProperties(bluetoothGattCharacteristic.getProperties());
                                sb2.append(strConcat);
                                sb2.append("Characteristic [");
                                sb2.append(UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getUuid()));
                                sb2.append("]\n");
                                sb2.append(strConcat2);
                                sb2.append("   Properties: ");
                                sb2.append(properties);
                                sb2.append("\n");
                                List<BluetoothGattDescriptor> descriptors = bluetoothGattCharacteristic.getDescriptors();
                                sb2.append(strConcat2);
                                sb2.append("   Descriptors Count: ");
                                sb2.append(descriptors == null ? 0 : descriptors.size());
                                sb2.append("\n");
                                if (descriptors == null || descriptors.isEmpty()) {
                                    i11 = i12;
                                } else {
                                    int i16 = 0;
                                    while (i16 < descriptors.size()) {
                                        BluetoothGattDescriptor bluetoothGattDescriptor = descriptors.get(i16);
                                        if (bluetoothGattDescriptor != null) {
                                            String strConcat3 = str2.concat(i16 == descriptors.size() + (-1) ? DEEP_NESTED_LAST_PREFIX : DEEP_NESTED_PREFIX);
                                            String strConcat4 = strConcat2.concat("│   ");
                                            String descriptorValue = formatDescriptorValue(bluetoothGattDescriptor.getValue());
                                            sb2.append(strConcat3);
                                            sb2.append("Descriptor [");
                                            sb2.append(UuidUtil.read16BitUUID(bluetoothGattDescriptor.getUuid()));
                                            sb2.append("]\n");
                                            sb2.append(strConcat4);
                                            sb2.append("   Value: ");
                                            sb2.append(descriptorValue);
                                            sb2.append("\n");
                                        }
                                        i16++;
                                        i12 = i12;
                                    }
                                    i11 = i12;
                                    if (i15 == 0) {
                                        sb2.append(str2);
                                        sb2.append("\n");
                                    }
                                }
                            } else {
                                i11 = i12;
                            }
                            i14++;
                            i12 = i11;
                            i13 = 1;
                        }
                    }
                }
                i12++;
            }
        }
        sb2.append("\n");
        String str3 = SEPARATOR;
        sb2.append(str3);
        sb2.append("\nEnd of BLE Services\n");
        sb2.append(str3);
        sb2.append("\n");
        JL_Log.m61886d(TAG, "printBleGattServices", sb2.toString());
    }

    public static String printBoundState(int i10) {
        switch (i10) {
            case 10:
                return "BOND_NONE(10)";
            case 11:
                return "BOND_BONDING(11)";
            case 12:
                return "BOND_BONDED(12)";
            default:
                return ConnectUtil.formatString("UNKNOWN_BOUND_STATE(%d)", Integer.valueOf(i10));
        }
    }

    @SuppressLint({"MissingPermission"})
    public static String printBtDeviceInfo(Context context, BluetoothDevice bluetoothDevice, boolean z10) {
        if (bluetoothDevice == null) {
            return "null";
        }
        if (z10 && ConnectUtil.isHasConnectPermission(context)) {
            return "name : " + bluetoothDevice.getName() + ", type : " + bluetoothDevice.getType() + ", address : " + bluetoothDevice.getAddress();
        }
        return bluetoothDevice.getAddress();
    }

    public static String printConnectWay(int i10) {
        if (i10 == 0) {
            return "PROTOCOL_TYPE_BLE(0)";
        }
        if (i10 == 1) {
            return "PROTOCOL_TYPE_SPP(1)";
        }
        if (i10 != 2) {
            return i10 != 3 ? ConnectUtil.formatString("UNKNOWN_CONNECT_WAY(%d)", Integer.valueOf(i10)) : "PROTOCOL_TYPE_GATT_OVER_BR_EDR(3)";
        }
        return "PROTOCOL_TYPE_CLASSIC(2)";
    }

    public static String printConnectionState(int i10) {
        if (i10 == 0) {
            return "CONNECT_STATE_DISCONNECT(0)";
        }
        if (i10 != 1) {
            return i10 != 2 ? ConnectUtil.formatString("UNKNOWN_CONNECTION(%d)", Integer.valueOf(i10)) : "CONNECT_STATE_CONNECTED(2)";
        }
        return "CONNECT_STATE_CONNECTING(1)";
    }

    public static String printDeviceType(int i10) {
        if (i10 == 0) {
            return "DEVICE_TYPE_UNKNOWN(0)";
        }
        if (i10 == 1) {
            return "DEVICE_TYPE_CLASSIC(1)";
        }
        if (i10 != 2) {
            return i10 != 3 ? ConnectUtil.formatString("UNKNOWN_DEVICE_TYPE(%d)", Integer.valueOf(i10)) : "DEVICE_TYPE_DUAL(3)";
        }
        return "DEVICE_TYPE_LE(2)";
    }

    public static String printPhy(int i10) {
        if (i10 == 1) {
            return "PHY_LE_1M_MASK(1)";
        }
        if (i10 == 2) {
            return "PHY_LE_2M_MASK(2)";
        }
        if (i10 == 4) {
            return "PHY_LE_CODED_MASK(4)";
        }
        return "UNKNOWN_PHY(" + i10 + ")";
    }

    public static String printProfileState(int i10) {
        if (i10 == 0) {
            return "STATE_DISCONNECTED(0)";
        }
        if (i10 == 1) {
            return "STATE_CONNECTING(1)";
        }
        if (i10 != 2) {
            return i10 != 3 ? ConnectUtil.formatString("UNKNOWN_PROFILE_CONNECTION(%d)", Integer.valueOf(i10)) : "STATE_DISCONNECTING(3)";
        }
        return "STATE_CONNECTED(2)";
    }

    public static String printTransport(int i10) {
        if (i10 == 0) {
            return "TRANSPORT_AUTO(0)";
        }
        if (i10 == 1) {
            return "TRANSPORT_BREDR(1)";
        }
        if (i10 == 2) {
            return "TRANSPORT_LE(2)";
        }
        return "UNKNOWN_TRANSPORT = " + i10;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean refreshBleDeviceCache(Context context, BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = bluetoothGatt.getClass().getMethod("refresh", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothGatt, null);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "refreshBleDeviceCache", "Exception : " + e10);
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean removeBond(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Object objInvoke = bluetoothDevice.getClass().getMethod("removeBond", null).invoke(bluetoothDevice, null);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "removeBond", "Exception: " + e10);
            }
        }
        return false;
    }

    private static String repeatString(String str, int i10) {
        if (str == null || i10 <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length() * i10);
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static boolean requestLeConnectionUpdate(Context context, BluetoothGatt bluetoothGatt, int i10, int i11, int i12, int i13, int i14, int i15) {
        if (bluetoothGatt != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Class<?> cls = bluetoothGatt.getClass();
                Class cls2 = Integer.TYPE;
                Method method = cls.getMethod("requestLeConnectionUpdate", cls2, cls2, cls2, cls2, cls2, cls2);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothGatt, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15));
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "requestLeConnectionUpdate", "Exception : " + e10);
            }
        }
        return false;
    }

    public static String reverseAddressString(String str) {
        if (!CHexConverter.checkBluetoothAddress(str)) {
            return str;
        }
        if (str.contains(SystemInfoUtil.COLON)) {
            str = str.replaceAll(SystemInfoUtil.COLON, "");
        }
        byte[] bArrHexStringCovertToByteArray = hexStringCovertToByteArray(str);
        if (bArrHexStringCovertToByteArray == null) {
            return str;
        }
        byte[] bArr = new byte[6];
        int length = bArrHexStringCovertToByteArray.length - 1;
        int i10 = 0;
        while (true) {
            if (!(i10 < bArrHexStringCovertToByteArray.length) || !(length >= 0)) {
                return hexDataCovetToAddress(bArr);
            }
            bArr[i10] = bArrHexStringCovertToByteArray[length];
            i10++;
            length--;
        }
    }

    @SuppressLint({"DiscouragedPrivateApi", "MissingPermission"})
    public static boolean setActivityDevice(Context context, BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        if (bluetoothA2dp != null && bluetoothDevice != null && ConnectUtil.isHasConnectPermission(context)) {
            try {
                Method method = bluetoothA2dp.getClass().getMethod("setActiveDevice", bluetoothDevice.getClass());
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothA2dp, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e10) {
                JL_Log.m61888e(TAG, "setActivityDevice", "Exception: " + e10);
            }
        }
        return false;
    }

    @Deprecated
    public static BluetoothDevice getRemoteDevice(String str) {
        return getRemoteDevice(ConnectUtil.getContext(), str);
    }

    public static String printBtDeviceInfo(Context context, BluetoothDevice bluetoothDevice) {
        return printBtDeviceInfo(context, bluetoothDevice, true);
    }

    @Deprecated
    public static String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return printBtDeviceInfo(ConnectUtil.getContext(), bluetoothDevice, true);
    }

    @SuppressLint({"MissingPermission"})
    public static boolean createBond(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !ConnectUtil.isHasConnectPermission(context)) {
            return false;
        }
        return bluetoothDevice.createBond();
    }
}
