package com.baidu.tts.tools;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.C8011e3;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class Utility {

    /* JADX INFO: renamed from: a */
    public static final Pattern f39270a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* JADX INFO: renamed from: b */
    public static final Pattern f39271b = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");

    /* JADX INFO: renamed from: c */
    public static final Pattern f39272c = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");

    /* JADX INFO: renamed from: a */
    public static String m43039a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    public static boolean checkPermission(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    public static byte[] decrypt2BASE64(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes(DataUtil.UTF8);
            return Base64.decode(bytes, 0, bytes.length, 0);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return new byte[0];
        }
    }

    public static String decryptBASE64(String str) {
        if (str != null && str.length() != 0) {
            try {
                byte[] bytes = str.getBytes(DataUtil.UTF8);
                return new String(Base64.decode(bytes, 0, bytes.length, 0), DataUtil.UTF8);
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static String decryptGZIP(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
                byte[] bArr2 = new byte[1024];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i10 = gZIPInputStream.read(bArr2, 0, 1024);
                    if (i10 == -1) {
                        gZIPInputStream.close();
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        return new String(byteArray, DataUtil.UTF8);
                    }
                    byteArrayOutputStream.write(bArr2, 0, i10);
                }
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    public static String encryptBASE64(String str) {
        if (str != null && str.length() != 0) {
            try {
                byte[] bytes = str.getBytes(DataUtil.UTF8);
                return new String(Base64.encode(bytes, 0, bytes.length, 0), DataUtil.UTF8);
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static byte[] encryptGZIP(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(DataUtil.UTF8));
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return new byte[0];
        } catch (IOException e11) {
            e11.printStackTrace();
            return new byte[0];
        }
    }

    public static String findWakeUpWord(String str, List<String> list) {
        if (str == null || list == null) {
            return null;
        }
        String strReplace = str.replace(" ", "");
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str2 = list.get(i10);
            int iIndexOf = strReplace.indexOf(str2);
            if (iIndexOf != -1 && iIndexOf + 2 + str2.length() <= strReplace.length()) {
                return str2;
            }
        }
        return null;
    }

    public static String getApkLibPath(Context context) {
        String parent = context.getDir("asr", 0).getParent();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(parent);
        String str = File.separator;
        sb2.append(str);
        sb2.append("lib");
        sb2.append(str);
        return sb2.toString();
    }

    public static String getAppName(Context context) {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = context.getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return packageManager != null ? (String) packageManager.getApplicationLabel(applicationInfo) : "";
    }

    public static Context getContext() {
        return C8011e3.m42903e().m42905c();
    }

    public static String getCpuModel() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return null;
                }
            } while (!line.contains("Hardware"));
            return line.split(SystemInfoUtil.COLON)[1];
        } catch (IOException unused) {
            return null;
        }
    }

    public static int getLastDownloadStatPeriod(Context context) {
        return context.getSharedPreferences("tts", 0).getInt("last_download_stat_period", 0);
    }

    public static long getLastUploadStatTime(Context context) {
        return context.getSharedPreferences("tts", 0).getLong("last_upload_stat_time", 0L);
    }

    public static byte[] getLicenseData(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStreamOpenFileInput = null;
        try {
            try {
                try {
                    fileInputStreamOpenFileInput = context.openFileInput("baidu_tts_licence.dat");
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = fileInputStreamOpenFileInput.read(bArr);
                        if (i10 != -1) {
                            byteArrayOutputStream.write(bArr, 0, i10);
                        } else {
                            try {
                                break;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    byteArrayOutputStream.close();
                    fileInputStreamOpenFileInput.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (Exception unused) {
                LoggerProxy.m42870d("Utility", "license not found by default");
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            if (fileInputStreamOpenFileInput == null) {
                throw th2;
            }
            try {
                fileInputStreamOpenFileInput.close();
                throw th2;
            } catch (IOException e14) {
                e14.printStackTrace();
                throw th2;
            }
        }
    }

    public static byte[] getLicenseDataFromAsset(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = context.getResources().getAssets().open("baidu_tts_licence.dat");
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = inputStreamOpen.read(bArr);
                        if (i10 != -1) {
                            byteArrayOutputStream.write(bArr, 0, i10);
                        } else {
                            try {
                                break;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    byteArrayOutputStream.close();
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    if (inputStreamOpen == null) {
                        throw th2;
                    }
                    try {
                        inputStreamOpen.close();
                        throw th2;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        throw th2;
                    }
                }
            } catch (Exception unused) {
                LoggerProxy.m42870d("Utility", "license not found in assets");
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return byteArrayOutputStream.toByteArray();
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] getLicenseDataFromFile(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = fileInputStream2.read(bArr);
                        if (i10 != -1) {
                            byteArrayOutputStream.write(bArr, 0, i10);
                        } else {
                            try {
                                break;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    byteArrayOutputStream.close();
                    fileInputStream2.close();
                } catch (Exception unused) {
                    fileInputStream = fileInputStream2;
                    LoggerProxy.m42870d("Utility", "license not found at file: " + str);
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return byteArrayOutputStream.toByteArray();
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    if (fileInputStream == null) {
                        throw th;
                    }
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @SuppressLint({"DefaultLocale"})
    public static int getNetType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return (activeNetworkInfo == null || !NetworkUtil.NETWORK_TYPE_WIFI.equals(activeNetworkInfo.getTypeName().toLowerCase())) ? 3 : 1;
    }

    public static NetworkInfo getNetworkInfo(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static String getOS() {
        return AnalyticsConstants.SDK_TYPE;
    }

    public static String getPackageName(Context context) {
        return context.getPackageName();
    }

    public static String getPlatform(Context context) {
        return getOS() + "&" + Build.MODEL + "&" + Build.VERSION.RELEASE + "&" + Build.VERSION.SDK_INT + "&" + getNetType(context);
    }

    public static String getScreen(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "*" + displayMetrics.heightPixels;
    }

    public static String getSdkName() {
        return "离在线融合TTS SDK";
    }

    public static String getSignatureMD5(Context context) {
        try {
            try {
                try {
                    X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray()));
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(x509Certificate.getEncoded());
                    return m43039a(messageDigest.digest());
                } catch (CertificateException e10) {
                    e10.printStackTrace();
                    return null;
                }
            } catch (NoSuchAlgorithmException e11) {
                e11.printStackTrace();
                return null;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public static String getSystemModel() {
        return Build.MODEL;
    }

    public static List<String> getWakeUpWordFromFile(Context context) {
        InputStream inputStreamOpen;
        ArrayList arrayList = new ArrayList();
        try {
            inputStreamOpen = context.getResources().getAssets().open("wakeup.cfg");
        } catch (IOException e10) {
            e10.printStackTrace();
            inputStreamOpen = null;
        }
        if (inputStreamOpen != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
            try {
                try {
                    try {
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            String strTrim = line.trim();
                            if (!strTrim.equals("")) {
                                arrayList.add(strTrim);
                            }
                        }
                        bufferedReader.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                    bufferedReader.close();
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
                throw th2;
            }
        }
        return arrayList;
    }

    public static boolean isIPv4Address(String str) {
        return f39270a.matcher(str).matches();
    }

    public static boolean isIPv6Address(String str) {
        return isIPv6StdAddress(str) || isIPv6HexCompressedAddress(str);
    }

    public static boolean isIPv6HexCompressedAddress(String str) {
        return f39272c.matcher(str).matches();
    }

    public static boolean isIPv6StdAddress(String str) {
        return f39271b.matcher(str).matches();
    }

    public static boolean isNetworkConnected(Context context) {
        NetworkInfo networkInfo = getNetworkInfo(context);
        return networkInfo != null && networkInfo.isConnected() && networkInfo.isAvailable();
    }

    public static boolean isWifiConnected(Context context) {
        NetworkInfo networkInfo = getNetworkInfo(context);
        return networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1;
    }

    public static void saveLicenseData(Context context, byte[] bArr, int i10) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                try {
                    fileOutputStreamOpenFileOutput = context.openFileOutput("baidu_tts_licence.dat", 0);
                    fileOutputStreamOpenFileOutput.write(bArr, 0, i10);
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th2) {
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
            throw th2;
        }
    }

    public static void setLastDownloadStatPeriod(Context context, int i10) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("tts", 0).edit();
        editorEdit.putInt("last_download_stat_period", i10);
        editorEdit.commit();
    }

    public static void setLastUploadStatTime(Context context, long j10) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("tts", 0).edit();
        editorEdit.putLong("last_upload_stat_time", j10);
        editorEdit.commit();
    }

    public static String stringToMd5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i10 = 0; i10 < bArrDigest.length; i10++) {
                if (Integer.toHexString(bArrDigest[i10] & 255).length() == 1) {
                    stringBuffer.append("0");
                    stringBuffer.append(Integer.toHexString(bArrDigest[i10] & 255));
                } else {
                    stringBuffer.append(Integer.toHexString(bArrDigest[i10] & 255));
                }
            }
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static short[] swapShort(byte[] bArr, int i10) {
        Short shValueOf;
        if (bArr == null || i10 < 2) {
            return null;
        }
        int i11 = i10 / 2;
        short[] sArr = new short[i11];
        ByteOrder byteOrderNativeOrder = ByteOrder.nativeOrder();
        for (int i12 = 0; i12 < i11; i12++) {
            if (byteOrderNativeOrder.equals(ByteOrder.BIG_ENDIAN)) {
                int i13 = i12 * 2;
                shValueOf = Short.valueOf((short) ((bArr[i13 + 1] & 255) | ((bArr[i13] << 8) & 255)));
            } else {
                int i14 = i12 * 2;
                shValueOf = Short.valueOf((short) ((bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8)));
            }
            sArr[i12] = shValueOf.shortValue();
        }
        return sArr;
    }

    public static String encryptBASE64(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return new String(Base64.encode(bArr, 0, bArr.length, 0), DataUtil.UTF8);
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }
}
