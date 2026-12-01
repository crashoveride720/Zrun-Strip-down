package com.jieli.jl_rcsp.util;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mapapi.UIMsg;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspActionCallback;
import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.AttrBean;
import java.nio.ByteBuffer;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class RcspUtil {
    public static byte[] addressCovertToByteArray(String str) {
        if (!TextUtils.isEmpty(str) && str.contains(SystemInfoUtil.COLON)) {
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
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            return null;
                        }
                    }
                }
                return bArr;
            }
        }
        return null;
    }

    public static byte[] attrs2Bytes(List<AttrBean> list) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(list.size() * 128);
        for (AttrBean attrBean : list) {
            byteBufferAllocate.put((byte) (attrBean.getAttrData().length + 1)).put(attrBean.getType()).put(attrBean.getAttrData());
        }
        byte[] bArr = new byte[byteBufferAllocate.position()];
        byteBufferAllocate.flip();
        byteBufferAllocate.get(bArr);
        return bArr;
    }

    public static <T> void callbackRcspError(String str, String str2, OnRcspActionCallback<T> onRcspActionCallback, BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (bluetoothDevice == null || baseError == null) {
            return;
        }
        JL_Log.m62987e(str, str2, formatString("device(%s) ---> %s.", bluetoothDevice, baseError));
        if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, baseError);
        }
    }

    public static int changeConnectStatus(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : 1;
        }
        return 3;
    }

    public static boolean checkMaskHasBit(int i10, byte b10) {
        if (b10 > 32) {
            return false;
        }
        byte bIntToByte = CHexConver.intToByte((int) Math.pow(2.0d, CHexConver.byteToInt(b10)));
        return (i10 & bIntToByte) == bIntToByte;
    }

    public static boolean deviceEquals(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        return (bluetoothDevice == null || bluetoothDevice2 == null || !bluetoothDevice.getAddress().equals(bluetoothDevice2.getAddress())) ? false : true;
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

    public static String formatInt(int i10) {
        return formatString("%d(0x%X)", Integer.valueOf(i10), Integer.valueOf(i10));
    }

    public static String formatString(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static byte[] getData(byte[] bArr, int i10) {
        if (bArr == null || i10 <= 0) {
            return null;
        }
        if (bArr.length <= i10) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    public static BluetoothDevice getRemoteDevice(String str) {
        BluetoothAdapter defaultAdapter;
        if (!CHexConver.checkBluetoothAddress(str) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return null;
        }
        try {
            return defaultAdapter.getRemoteDevice(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static long intToTime(int i10) {
        int i11 = ((i10 >> 26) & 63) + UIMsg.m_AppUI.V_WM_PERMCHECK;
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i11);
        calendar.set(2, ((i10 >> 22) & 15) - 1);
        calendar.set(5, (i10 >> 17) & 31);
        calendar.set(11, (i10 >> 12) & 31);
        calendar.set(12, (i10 >> 6) & 63);
        calendar.set(13, i10 & 63);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static byte[] packLTVPacket(int i10, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i11 = length + 1;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = CHexConver.intToByte(i11);
        bArr2[1] = CHexConver.intToByte(i10);
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        return bArr2;
    }

    public static byte[] packLTVPacket2(int i10, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i11 = length + 1;
        byte[] bArr2 = new byte[length + 3];
        byte[] bArrInt2byte2 = CHexConver.int2byte2(i11);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 0, bArrInt2byte2.length);
        bArr2[2] = CHexConver.intToByte(i10);
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        return bArr2;
    }

    public static List<LtvBean> parseLTVData(byte[] bArr) {
        return LtvBean.parseLTVData(bArr);
    }

    @SuppressLint({"MissingPermission"})
    public static String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            return Build.VERSION.SDK_INT > 30 ? bluetoothDevice.toString() : formatString("device:{ name : %s,type : %d, address : %s }", bluetoothDevice.getName(), Integer.valueOf(bluetoothDevice.getType()), bluetoothDevice.getAddress());
        }
        return "null";
    }

    public static int time2Int(long j10) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        int i10 = calendar.get(1) - 2010;
        int i11 = calendar.get(2) + 1;
        return (calendar.get(5) << 17) | (i10 << 26) | (i11 << 22) | (calendar.get(11) << 12) | (calendar.get(12) << 6) | calendar.get(13);
    }

    public static byte[] getData(String str, int i10) {
        if (str == null || i10 <= 0) {
            return null;
        }
        return getData(str.getBytes(), i10);
    }
}
