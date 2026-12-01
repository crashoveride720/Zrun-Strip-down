package com.baidu.android.common.util;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.system.ErrnoException;
import android.system.Os;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.android.common.security.AESUtil;
import com.baidu.android.common.security.Base64;
import com.baidu.android.common.security.MD5Util;
import com.baidu.android.common.security.SHA1Util;
import com.hjq.permissions.Permission;
import com.iflytek.sparkchain.utils.DataUtil;
import com.qix.library.command.CommandCode;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceId {
    private static final String ACTION_GLAXY_CUID = "com.baidu.intent.action.GALAXY";
    private static final String AES_KEY = new String(Base64.decode(new byte[]{77, 122, CommandCode.COMMAND_SEND_NOTIFY, 121, 77, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 120, 77, 68, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 61})).concat(new String(Base64.decode(new byte[]{90, CommandCode.COMMAND_QUERY_QR_CODE, 108, 106, 100, 87, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 89, 87, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 61})));
    private static final boolean CONFIG_WRITE_V1_STORAGE = false;
    private static final boolean DEBUG = false;
    private static final String DEFAULT_TM_DEVICEID = "";
    private static final String EXT_DIR = "backups/.SystemConfig";
    private static final String EXT_FILE = ".cuid";
    private static final String EXT_FILE_V2 = ".cuid2";
    private static final String KEY_DEVICE_ID = "com.baidu.deviceid";
    private static final String KEY_DEVICE_ID_V2 = "com.baidu.deviceid.v2";
    private static final String KEY_FLAG = "bd_setting_i";
    private static final String META_KEY_GALAXY_SF = "galaxy_sf";
    private static final String META_KEY_GLAXY_DATA = "galaxy_data";
    private static final String OLD_EXT_DIR = "baidu";
    private static final String RSA_ALGORITHM = "RSA/ECB/PKCS1Padding";
    private static final int SDK_ANDROID_M = 23;
    private static final String SELF_CUID_FILE = "libcuid.so";
    private static final int STORAGE_SDCARD_V1 = 4;
    private static final int STORAGE_SDCARD_V2 = 8;
    private static final int STORAGE_SELF_FILE = 16;
    private static final int STORAGE_SYSTEM_SETTING_V1 = 1;
    private static final int STORAGE_SYSTEM_SETTING_V2 = 2;
    private static final int S_IRGRP = 32;
    private static final int S_IROTH = 4;
    private static final int S_IRUSR = 256;
    private static final int S_IRWXG = 56;
    private static final int S_IRWXO = 7;
    private static final int S_IRWXU = 448;
    private static final int S_IWGRP = 16;
    private static final int S_IWOTH = 2;
    private static final int S_IWUSR = 128;
    private static final int S_IXGRP = 8;
    private static final int S_IXOTH = 1;
    private static final int S_IXUSR = 64;
    private static final String TAG = "DeviceId";
    private static CUIDInfo sCachedCuidInfo = null;
    private static final String sDEncoded = "ZGV2aWNlaWQ=";
    private static boolean sDataCuidInfoShable = true;
    private static final String sIEncoded = "aW1laQ==";
    private static final String sVEncoded = "dmVy";
    private final Context mContext;
    private PublicKey mPublicKey;
    private int mSaveMask = 0;

    public static class CUIDBuddyInfo {
        public ApplicationInfo appInfo;
        public boolean isSelf;
        public int priority;
        public boolean sigMatched;

        private CUIDBuddyInfo() {
            this.priority = 0;
            this.sigMatched = false;
            this.isSelf = false;
        }
    }

    public static class TargetApiSupport {
        public static boolean doChmodSafely(String str, int i10) {
            try {
                Os.chmod(str, i10);
                return true;
            } catch (ErrnoException e10) {
                DeviceId.handleThrowable(e10);
                return false;
            } catch (Exception e11) {
                DeviceId.handleThrowable(e11);
                return false;
            }
        }
    }

    private DeviceId(Context context) throws Throwable {
        this.mContext = context.getApplicationContext();
        initPublicKey();
    }

    private static String byte2hex(byte[] bArr) {
        if (bArr == null) {
            C16412h0.m82600a("Argument b ( byte array ) is null! ");
            return null;
        }
        String strConcat = "";
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            strConcat = hexString.length() == 1 ? strConcat + "0" + hexString : strConcat.concat(hexString);
        }
        return strConcat.toLowerCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkSelfPermission(String str) {
        return this.mContext.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    private List<CUIDBuddyInfo> collectBuddyInfos(Intent intent, boolean z10) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.mContext.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString(META_KEY_GLAXY_DATA);
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrDecode = Base64.decode(string.getBytes(DataUtil.UTF8));
                                JSONObject jSONObject = new JSONObject(new String(bArrDecode));
                                CUIDBuddyInfo cUIDBuddyInfo = new CUIDBuddyInfo();
                                cUIDBuddyInfo.priority = jSONObject.getInt("priority");
                                cUIDBuddyInfo.appInfo = resolveInfo.activityInfo.applicationInfo;
                                if (this.mContext.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cUIDBuddyInfo.isSelf = true;
                                }
                                if (z10) {
                                    String string2 = bundle.getString(META_KEY_GALAXY_SF);
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i10 = 0; i10 < length; i10++) {
                                            strArr[i10] = jSONArray.getString(i10);
                                        }
                                        if (isSigsEqual(strArr, formatAndroidSigArray(packageInfo.signatures))) {
                                            byte[] bArrDecryptByPublicKey = decryptByPublicKey(Base64.decode(string2.getBytes()), this.mPublicKey);
                                            byte[] bArrSha1 = SHA1Util.sha1(bArrDecode);
                                            if (bArrDecryptByPublicKey != null && Arrays.equals(bArrDecryptByPublicKey, bArrSha1)) {
                                                cUIDBuddyInfo.sigMatched = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(cUIDBuddyInfo);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        Collections.sort(arrayList, new Comparator<CUIDBuddyInfo>() { // from class: com.baidu.android.common.util.DeviceId.1
            @Override // java.util.Comparator
            public int compare(CUIDBuddyInfo cUIDBuddyInfo2, CUIDBuddyInfo cUIDBuddyInfo3) {
                int i11 = cUIDBuddyInfo3.priority - cUIDBuddyInfo2.priority;
                if (i11 == 0) {
                    boolean z11 = cUIDBuddyInfo2.isSelf;
                    if (z11 && cUIDBuddyInfo3.isSelf) {
                        return 0;
                    }
                    if (z11) {
                        return -1;
                    }
                    if (cUIDBuddyInfo3.isSelf) {
                        return 1;
                    }
                }
                return i11;
            }
        });
        return arrayList;
    }

    private static byte[] decryptByPublicKey(byte[] bArr, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance(RSA_ALGORITHM);
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String decryptCUIDInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str2 = AES_KEY;
            return new String(AESUtil.decrypt(str2, str2, Base64.decode(str.getBytes())));
        } catch (Exception e10) {
            handleThrowable(e10);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String encryptCUIDInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str2 = AES_KEY;
            return Base64.encode(AESUtil.encrypt(str2, str2, str.getBytes()), DataUtil.UTF8);
        } catch (UnsupportedEncodingException e10) {
            handleThrowable(e10);
            return "";
        } catch (Exception e11) {
            handleThrowable(e11);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fixCUIDInfoByIE(CUIDInfo cUIDInfo) {
        if (cUIDInfo.isIENormal()) {
            cUIDInfo.flag = CUIDInfo.I_FIXED;
            return true;
        }
        if (!cUIDInfo.isIENull()) {
            return false;
        }
        cUIDInfo.flag = "0";
        return true;
    }

    private String[] formatAndroidSigArray(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = byte2hex(SHA1Util.sha1(signatureArr[i10].toByteArray()));
        }
        return strArr;
    }

    private static String getAndroidId(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        return TextUtils.isEmpty(string) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getBase64DecodeStr(String str) {
        return new String(Base64.decode(str.getBytes()));
    }

    public static String getCUID(Context context) {
        return getOrCreateCUIDInfo(context).getFinalCUID();
    }

    private CUIDInfo getCUIDInfo() throws Throwable {
        boolean z10;
        String defaultFlag;
        List<CUIDBuddyInfo> listCollectBuddyInfos = collectBuddyInfos(new Intent(ACTION_GLAXY_CUID).setPackage(this.mContext.getPackageName()), true);
        boolean z11 = false;
        if (listCollectBuddyInfos == null || listCollectBuddyInfos.size() == 0) {
            for (int i10 = 0; i10 < 3; i10++) {
                Log.w(TAG, "galaxy lib host missing meta-data,make sure you know the right way to integrate galaxy");
            }
            z10 = false;
        } else {
            z10 = listCollectBuddyInfos.get(0).sigMatched;
            if (!z10) {
                for (int i11 = 0; i11 < 3; i11++) {
                    Log.w(TAG, "galaxy config err, In the release version of the signature should be matched");
                }
            }
        }
        File file = new File(this.mContext.getFilesDir(), SELF_CUID_FILE);
        CUIDInfo cUIDInfoCreateFromJson = file.exists() ? CUIDInfo.createFromJson(decryptCUIDInfo(getFileContent(file))) : null;
        if (cUIDInfoCreateFromJson == null) {
            this.mSaveMask |= 16;
            List<CUIDBuddyInfo> listCollectBuddyInfos2 = collectBuddyInfos(new Intent(ACTION_GLAXY_CUID), z10);
            if (listCollectBuddyInfos2 != null) {
                File filesDir = this.mContext.getFilesDir();
                String name = "files";
                if (!"files".equals(filesDir.getName())) {
                    Log.e(TAG, "fetal error:: app files dir name is unexpectedly :: " + filesDir.getAbsolutePath());
                    name = filesDir.getName();
                }
                for (CUIDBuddyInfo cUIDBuddyInfo : listCollectBuddyInfos2) {
                    if (!cUIDBuddyInfo.isSelf) {
                        File file2 = new File(new File(cUIDBuddyInfo.appInfo.dataDir, name), SELF_CUID_FILE);
                        if (file2.exists() && (cUIDInfoCreateFromJson = CUIDInfo.createFromJson(decryptCUIDInfo(getFileContent(file2)))) != null) {
                            break;
                        }
                    }
                }
            }
        }
        if (cUIDInfoCreateFromJson == null) {
            cUIDInfoCreateFromJson = CUIDInfo.createFromJson(decryptCUIDInfo(getSystemSettingValue(KEY_DEVICE_ID_V2)));
        }
        boolean zCheckSelfPermission = checkSelfPermission(Permission.READ_EXTERNAL_STORAGE);
        if (cUIDInfoCreateFromJson == null && zCheckSelfPermission) {
            this.mSaveMask |= 2;
            cUIDInfoCreateFromJson = getCuidInfoFromExternalV2();
        }
        if (cUIDInfoCreateFromJson == null) {
            this.mSaveMask |= 8;
            cUIDInfoCreateFromJson = getCUidInfoFromSystemSettingV1();
        }
        if (cUIDInfoCreateFromJson == null && zCheckSelfPermission) {
            this.mSaveMask |= 1;
            defaultFlag = getDefaultFlag("");
            cUIDInfoCreateFromJson = getExternalV1DeviceId(defaultFlag);
            z11 = true;
        } else {
            defaultFlag = null;
        }
        if (cUIDInfoCreateFromJson == null) {
            this.mSaveMask |= 4;
            if (!z11) {
                defaultFlag = getDefaultFlag("");
            }
            cUIDInfoCreateFromJson = new CUIDInfo();
            cUIDInfoCreateFromJson.deviceId = MD5Util.toMd5(("com.baidu" + getAndroidId(this.mContext)).getBytes(), true);
            cUIDInfoCreateFromJson.flag = defaultFlag;
        }
        fixCUIDInfoByIE(cUIDInfoCreateFromJson);
        writeJobThread(cUIDInfoCreateFromJson);
        return cUIDInfoCreateFromJson;
    }

    private CUIDInfo getCUidInfoFromSystemSettingV1() {
        return CUIDInfo.createCuidInfoFromV1Cache(getSystemSettingValue(KEY_DEVICE_ID), getSystemSettingValue(KEY_FLAG));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CUIDInfo getCuidInfoFromExternalV2() throws Throwable {
        File file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2");
        if (!file.exists()) {
            return null;
        }
        String fileContent = getFileContent(file);
        if (TextUtils.isEmpty(fileContent)) {
            return null;
        }
        try {
            String str = AES_KEY;
            return CUIDInfo.createFromJson(new String(AESUtil.decrypt(str, str, Base64.decode(fileContent.getBytes()))));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDefaultFlag(String str) {
        return "0";
    }

    public static String getDeviceID(Context context) {
        return getOrCreateCUIDInfo(context).deviceId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CUIDInfo getExternalV1DeviceId(String str) {
        String str2;
        String str3 = "";
        File file = new File(Environment.getExternalStorageDirectory(), "baidu/.cuid");
        if (!file.exists()) {
            file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid");
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("\r\n");
            }
            bufferedReader.close();
            String str4 = AES_KEY;
            String[] strArrSplit = new String(AESUtil.decrypt(str4, str4, Base64.decode(sb2.toString().getBytes()))).split("=");
            if (strArrSplit == null || strArrSplit.length != 2) {
                str2 = "";
            } else {
                str2 = strArrSplit[0];
                try {
                    str3 = strArrSplit[1];
                } catch (FileNotFoundException | IOException | Exception unused) {
                }
            }
        } catch (FileNotFoundException | IOException | Exception unused2) {
        }
        return CUIDInfo.createCuidInfoFromV1Cache(str3, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFileContent(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i10 = fileReader.read(cArr);
                        if (i10 <= 0) {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e10) {
                                handleThrowable(e10);
                                return string;
                            }
                        }
                        charArrayWriter.write(cArr, 0, i10);
                        th = th;
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (Exception e11) {
                                handleThrowable(e11);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    handleThrowable(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e13) {
                            handleThrowable(e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileReader2 = fileReader;
            }
        } catch (Exception e14) {
            e = e14;
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static CUIDInfo getOrCreateCUIDInfo(Context context) {
        if (sCachedCuidInfo == null) {
            synchronized (CUIDInfo.class) {
                try {
                    if (sCachedCuidInfo == null) {
                        SystemClock.uptimeMillis();
                        sCachedCuidInfo = new DeviceId(context).getCUIDInfo();
                        SystemClock.uptimeMillis();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sCachedCuidInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSystemSettingValue(String str) {
        try {
            return Settings.System.getString(this.mContext.getContentResolver(), str);
        } catch (Exception e10) {
            handleThrowable(e10);
            return null;
        }
    }

    private Runnable getWriteRunnable(final CUIDInfo cUIDInfo) {
        return new Runnable() { // from class: com.baidu.android.common.util.DeviceId.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                CUIDInfo cUIDInfo2 = new CUIDInfo();
                CUIDInfo cUIDInfo3 = cUIDInfo;
                cUIDInfo2.flag = cUIDInfo3.flag;
                cUIDInfo2.deviceId = cUIDInfo3.deviceId;
                File file = new File(DeviceId.this.mContext.getFilesDir(), DeviceId.SELF_CUID_FILE);
                String strEncryptCUIDInfo = DeviceId.encryptCUIDInfo(cUIDInfo2.toPersitString());
                if (file.exists()) {
                    CUIDInfo cUIDInfoCreateFromJson = CUIDInfo.createFromJson(DeviceId.decryptCUIDInfo(DeviceId.getFileContent(file)));
                    if (cUIDInfoCreateFromJson != null) {
                        if (DeviceId.this.fixCUIDInfoByIE(cUIDInfoCreateFromJson)) {
                            DeviceId.this.writeToCuidFile(DeviceId.encryptCUIDInfo(cUIDInfoCreateFromJson.toPersitString()));
                        }
                    } else if (cUIDInfoCreateFromJson == null) {
                        DeviceId.this.writeToCuidFile(strEncryptCUIDInfo);
                    }
                } else {
                    DeviceId.this.writeToCuidFile(strEncryptCUIDInfo);
                }
                boolean zHasWriteSettingsPermission = DeviceId.this.hasWriteSettingsPermission();
                if (zHasWriteSettingsPermission) {
                    String systemSettingValue = DeviceId.this.getSystemSettingValue(DeviceId.KEY_DEVICE_ID_V2);
                    if (TextUtils.isEmpty(systemSettingValue)) {
                        DeviceId.this.tryPutSystemSettingValue(DeviceId.KEY_DEVICE_ID_V2, strEncryptCUIDInfo);
                    } else {
                        CUIDInfo cUIDInfoCreateFromJson2 = CUIDInfo.createFromJson(DeviceId.decryptCUIDInfo(systemSettingValue));
                        if (cUIDInfoCreateFromJson2 != null) {
                            if (DeviceId.this.fixCUIDInfoByIE(cUIDInfoCreateFromJson2)) {
                                DeviceId.this.tryPutSystemSettingValue(DeviceId.KEY_DEVICE_ID_V2, DeviceId.encryptCUIDInfo(cUIDInfoCreateFromJson2.toPersitString()));
                            }
                        } else if (cUIDInfoCreateFromJson2 == null) {
                            DeviceId.this.tryPutSystemSettingValue(DeviceId.KEY_DEVICE_ID_V2, strEncryptCUIDInfo);
                        }
                    }
                }
                boolean zCheckSelfPermission = DeviceId.this.checkSelfPermission(Permission.WRITE_EXTERNAL_STORAGE);
                if (zCheckSelfPermission) {
                    if (new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2").exists()) {
                        CUIDInfo cuidInfoFromExternalV2 = DeviceId.this.getCuidInfoFromExternalV2();
                        if (cuidInfoFromExternalV2 != null) {
                            if (DeviceId.this.fixCUIDInfoByIE(cuidInfoFromExternalV2)) {
                                DeviceId.setExternalV2DeviceId(DeviceId.encryptCUIDInfo(cuidInfoFromExternalV2.toPersitString()));
                            }
                        } else if (cuidInfoFromExternalV2 == null) {
                            DeviceId.setExternalV2DeviceId(strEncryptCUIDInfo);
                        }
                    } else {
                        DeviceId.setExternalV2DeviceId(strEncryptCUIDInfo);
                    }
                }
                if (zHasWriteSettingsPermission) {
                    String systemSettingValue2 = DeviceId.this.getSystemSettingValue(DeviceId.KEY_FLAG);
                    if (CUIDInfo.isIENormal(TextUtils.isEmpty(systemSettingValue2) ? 0 : systemSettingValue2.length())) {
                        DeviceId.this.tryPutSystemSettingValue(DeviceId.KEY_FLAG, CUIDInfo.I_FIXED);
                    } else if (CUIDInfo.isIENull(systemSettingValue2)) {
                        DeviceId.this.tryPutSystemSettingValue(DeviceId.KEY_FLAG, "0");
                    }
                }
                if (zCheckSelfPermission && new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid").exists()) {
                    CUIDInfo externalV1DeviceId = DeviceId.this.getExternalV1DeviceId(DeviceId.this.getDefaultFlag(""));
                    if (externalV1DeviceId == null || !DeviceId.this.fixCUIDInfoByIE(externalV1DeviceId)) {
                        return;
                    }
                    DeviceId.setExternalDeviceId(externalV1DeviceId.flag, externalV1DeviceId.deviceId);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleThrowable(Throwable th2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasWriteSettingsPermission() {
        return checkSelfPermission(Permission.WRITE_SETTINGS);
    }

    private void initPublicKey() throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th2;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(CuidCertStore.getCertBytes());
                try {
                    this.mPublicKey = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream).getPublicKey();
                    byteArrayInputStream.close();
                } catch (Exception unused) {
                    byteArrayInputStream2 = byteArrayInputStream;
                    if (byteArrayInputStream2 != null) {
                        byteArrayInputStream2.close();
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception e10) {
                            handleThrowable(e10);
                        }
                    }
                    throw th2;
                }
            } catch (Exception e11) {
                handleThrowable(e11);
            }
        } catch (Exception unused2) {
        } catch (Throwable th4) {
            byteArrayInputStream = null;
            th2 = th4;
        }
    }

    private boolean isSigsEqual(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    public static void setCuidDataShable(Context context, boolean z10) {
        File file = new File(context.getApplicationContext().getFilesDir(), SELF_CUID_FILE);
        Context applicationContext = context.getApplicationContext();
        if (file.exists() && (sCachedCuidInfo == null || sDataCuidInfoShable != z10)) {
            tryToModifyChmodForSelfFile(applicationContext, z10);
        }
        sDataCuidInfoShable = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setExternalDeviceId(String str, String str2) {
        File file;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file2 = new File(Environment.getExternalStorageDirectory(), EXT_DIR);
        File file3 = new File(file2, EXT_FILE);
        try {
            if (file2.exists() && !file2.isDirectory()) {
                Random random = new Random();
                File parentFile = file2.getParentFile();
                String name = file2.getName();
                do {
                    file = new File(parentFile, name + random.nextInt() + ".tmp");
                } while (file.exists());
                file2.renameTo(file);
                file.delete();
            }
            file2.mkdirs();
            FileWriter fileWriter = new FileWriter(file3, false);
            String str3 = AES_KEY;
            fileWriter.write(Base64.encode(AESUtil.encrypt(str3, str3, (str + "=" + str2).getBytes()), DataUtil.UTF8));
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException | Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setExternalV2DeviceId(String str) {
        File file;
        File file2 = new File(Environment.getExternalStorageDirectory(), EXT_DIR);
        File file3 = new File(file2, EXT_FILE_V2);
        try {
            if (file2.exists() && !file2.isDirectory()) {
                Random random = new Random();
                File parentFile = file2.getParentFile();
                String name = file2.getName();
                do {
                    file = new File(parentFile, name + random.nextInt() + ".tmp");
                } while (file.exists());
                file2.renameTo(file);
                file.delete();
            }
            file2.mkdirs();
            FileWriter fileWriter = new FileWriter(file3, false);
            fileWriter.write(str);
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException | Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tryPutSystemSettingValue(String str, String str2) {
        try {
            return Settings.System.putString(this.mContext.getContentResolver(), str, str2);
        } catch (Exception e10) {
            handleThrowable(e10);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    private static boolean tryToModifyChmodForSelfFile(Context context, boolean z10) {
        File file = new File(context.getApplicationContext().getFilesDir(), SELF_CUID_FILE);
        if (file.exists()) {
            return TargetApiSupport.doChmodSafely(file.getAbsolutePath(), z10 ? 436 : 432);
        }
        return false;
    }

    private synchronized void writeJobThread(CUIDInfo cUIDInfo) {
        new Thread(getWriteRunnable(cUIDInfo)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public boolean writeToCuidFile(String str) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                fileOutputStreamOpenFileOutput = this.mContext.openFileOutput(SELF_CUID_FILE, 0);
                fileOutputStreamOpenFileOutput.write(str.getBytes());
                fileOutputStreamOpenFileOutput.flush();
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception e10) {
                    handleThrowable(e10);
                }
                boolean z10 = sDataCuidInfoShable;
                if (z10) {
                    return TargetApiSupport.doChmodSafely(new File(this.mContext.getFilesDir(), SELF_CUID_FILE).getAbsolutePath(), 436);
                }
                if (z10) {
                    return true;
                }
                return TargetApiSupport.doChmodSafely(new File(this.mContext.getFilesDir(), SELF_CUID_FILE).getAbsolutePath(), 432);
            } catch (Throwable th2) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e11) {
                        handleThrowable(e11);
                    }
                }
                throw th2;
            }
        } catch (Exception e12) {
            handleThrowable(e12);
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception e13) {
                    handleThrowable(e13);
                }
            }
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0029 A[Catch: IOException -> 0x0010, PHI: r0
      0x0029: PHI (r0v5 java.io.FileOutputStream) = (r0v3 java.io.FileOutputStream), (r0v6 java.io.FileOutputStream) binds: [B:22:0x0027, B:26:0x0030] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0010, blocks: (B:5:0x000c, B:23:0x0029), top: B:37:0x0001 }] */
    private static void writeToFile(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(bArr);
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    } catch (IOException e10) {
                        e = e10;
                        fileOutputStream = fileOutputStream2;
                        handleThrowable(e);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (SecurityException e11) {
                        e = e11;
                        fileOutputStream = fileOutputStream2;
                        handleThrowable(e);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e12) {
                                handleThrowable(e12);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e13) {
                    handleThrowable(e13);
                }
            } catch (IOException e14) {
                e = e14;
            } catch (SecurityException e15) {
                e = e15;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static class CUIDInfo {
        public static final String I_EMPTY = "0";
        public static final String I_FIXED = "O";
        public static final int PROTOCAL_MAX_LENGTH = 14;
        private static final int VERSION_DEF = 2;
        public String deviceId;
        public String flag;
        public int oldValueLength;
        public int version;

        private CUIDInfo() {
            this.version = 2;
            this.oldValueLength = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static CUIDInfo createCuidInfoFromV1Cache(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            CUIDInfo cUIDInfo = new CUIDInfo();
            cUIDInfo.deviceId = str;
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            cUIDInfo.oldValueLength = length;
            if (length < 14) {
                if (TextUtils.isEmpty(str2)) {
                    str2 = "0";
                }
                cUIDInfo.flag = str2;
            }
            return cUIDInfo;
        }

        public static CUIDInfo createFromJson(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                String str2 = "0";
                String strOptString = "0";
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!DeviceId.getBase64DecodeStr(DeviceId.sDEncoded).equals(next) && !DeviceId.getBase64DecodeStr(DeviceId.sVEncoded).equals(next)) {
                        strOptString = jSONObject.optString(next, "0");
                    }
                }
                String string = jSONObject.getString(DeviceId.getBase64DecodeStr(DeviceId.sDEncoded));
                int i10 = jSONObject.getInt(DeviceId.getBase64DecodeStr(DeviceId.sVEncoded));
                int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
                if (!TextUtils.isEmpty(string)) {
                    CUIDInfo cUIDInfo = new CUIDInfo();
                    cUIDInfo.deviceId = string;
                    cUIDInfo.version = i10;
                    cUIDInfo.oldValueLength = length;
                    if (length < 14) {
                        if (!TextUtils.isEmpty(strOptString)) {
                            str2 = strOptString;
                        }
                        cUIDInfo.flag = str2;
                    }
                    return cUIDInfo;
                }
            } catch (JSONException e10) {
                DeviceId.handleThrowable(e10);
            }
            return null;
        }

        public static boolean isIENormal(int i10) {
            return i10 >= 14;
        }

        public String getFinalCUID() {
            String str = this.flag;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.deviceId + "|" + str;
        }

        public boolean isIENull() {
            return isIENull(this.flag);
        }

        public String toPersitString() {
            try {
                return new JSONObject().put(DeviceId.getBase64DecodeStr(DeviceId.sDEncoded), this.deviceId).put(DeviceId.getBase64DecodeStr(DeviceId.sIEncoded), this.flag).put(DeviceId.getBase64DecodeStr(DeviceId.sVEncoded), this.version).toString();
            } catch (JSONException e10) {
                DeviceId.handleThrowable(e10);
                return null;
            }
        }

        public static boolean isIENull(String str) {
            return TextUtils.isEmpty(str);
        }

        public boolean isIENormal() {
            return isIENormal(this.oldValueLength);
        }
    }
}
