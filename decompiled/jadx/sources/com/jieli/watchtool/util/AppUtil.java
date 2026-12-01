package com.jieli.watchtool.util;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.widget.EditText;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.watchtool.JLBluetoothHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class AppUtil {
    public static int convertOtaConnectStatus(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : 1;
        }
        return 3;
    }

    public static int convertWatchConnectStatus(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : 1;
        }
        return 3;
    }

    public static void copyAssets(Context context, String str, String str2) {
        try {
            String[] list = context.getAssets().list(str);
            if (list.length > 0) {
                File file = new File(str2);
                if (file.exists() || file.mkdirs()) {
                    for (String str3 : list) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        String str4 = File.separator;
                        sb2.append(str4);
                        sb2.append(str3);
                        copyAssets(context, sb2.toString(), str2 + str4 + str3);
                    }
                    return;
                }
                return;
            }
            InputStream inputStreamOpen = context.getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStreamOpen.read(bArr);
                if (i10 == -1) {
                    fileOutputStream.flush();
                    inputStreamOpen.close();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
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
                Log.w("jieli", "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }

    public static String formatOTATime(int i10) {
        return String.format(Locale.getDefault(), "%s:%s", formatTime(i10 / 60), formatTime(i10 % 60));
    }

    public static String formatTime(int i10) {
        if (i10 <= 0) {
            return "00";
        }
        if (i10 >= 10) {
            return String.valueOf(i10);
        }
        return "0" + i10;
    }

    @SuppressLint({"MissingPermission"})
    public static String getDeviceName(BluetoothDevice bluetoothDevice) {
        String name;
        if (bluetoothDevice == null) {
            return null;
        }
        return (ConnectUtil.isHasConnectPermission(JLBluetoothHelper.getInstance().getWatchApplication()) && (name = bluetoothDevice.getName()) != null) ? name : bluetoothDevice.getAddress();
    }

    public static String getFileNameByPath(String str) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(WatchConstant.FAT_FS_ROOT);
        return iLastIndexOf > -1 ? str.substring(iLastIndexOf + 1) : str;
    }

    public static String getFileSizeDesc(long j10) {
        return j10 >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED ? String.format(Locale.getDefault(), "%.1f MB", Double.valueOf(j10 / 1048576.0d)) : String.format(Locale.getDefault(), "%.1f KB", Double.valueOf(j10 / 1024.0d));
    }

    public static BluetoothDevice getRemoteDevice(String str) {
        return BluetoothUtil.getRemoteDevice(JLBluetoothHelper.getInstance().getWatchApplication(), str);
    }

    public static int getTextValue(EditText editText, int i10) {
        String strTrim = editText.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return i10;
        }
        try {
            return Integer.parseInt(strTrim);
        } catch (Exception e10) {
            e10.printStackTrace();
            return i10;
        }
    }

    public static String obtainUpdateFilePath(String str, String str2) {
        File[] fileArrListFiles;
        String strObtainUpdateFilePath = null;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        if (file.isFile()) {
            if (str.endsWith(str2)) {
                return str;
            }
            return null;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                strObtainUpdateFilePath = obtainUpdateFilePath(file2.getPath(), str2);
                if (strObtainUpdateFilePath != null) {
                    return strObtainUpdateFilePath;
                }
            }
        }
        return strObtainUpdateFilePath;
    }

    public static String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(JLBluetoothHelper.getInstance().getWatchApplication(), bluetoothDevice);
    }

    public static int getTextValue(EditText editText) {
        return getTextValue(editText, 0);
    }
}
