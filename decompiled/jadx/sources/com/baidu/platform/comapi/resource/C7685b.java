package com.baidu.platform.comapi.resource;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.MD5;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.platform.comapi.resource.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7685b {

    /* JADX INFO: renamed from: a */
    public static final C7685b f37227a = new C7685b();

    /* JADX INFO: renamed from: b */
    private final SharedPreferences f37228b = JNIInitializer.getCachedContext().getSharedPreferences("engine_resource_sp", 0);

    private C7685b() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m40952a(AssetManager assetManager, byte[] bArr, String str, String str2) {
        InputStream inputStreamOpen = null;
        try {
            if (TextUtils.isEmpty(str) || !str.endsWith(".dir")) {
                inputStreamOpen = assetManager.open(str);
                File file = new File(str2);
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.isDirectory()) {
                    parentFile.mkdirs();
                }
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                C7684a.m40948a(inputStreamOpen, new FileOutputStream(file), bArr);
            } else {
                String strSubstring = str.substring(0, str.indexOf(".dir"));
                String strSubstring2 = str2.substring(0, str2.indexOf(".dir"));
                String[] list = assetManager.list(strSubstring);
                if (list != null && list.length > 0) {
                    File file2 = new File(strSubstring2);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    file2.mkdirs();
                    for (String str3 : list) {
                        if (!TextUtils.isEmpty(str3)) {
                            m40952a(assetManager, bArr, strSubstring + WatchConstant.FAT_FS_ROOT + str3, strSubstring2 + WatchConstant.FAT_FS_ROOT + str3);
                        }
                    }
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        } finally {
            C7684a.m40947a(null);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m40954b(File file, byte[] bArr) throws Throwable {
        if (file != null && file.exists() && bArr != null) {
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr2 = new byte[fileInputStream2.available()];
                    fileInputStream2.read(bArr2);
                    if (Arrays.equals(bArr2, bArr)) {
                        C7684a.m40947a(fileInputStream2);
                        return false;
                    }
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    C7684a.m40947a(fileInputStream);
                    throw th;
                }
                fileInputStream = fileInputStream2;
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
            C7684a.m40947a(fileInputStream);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private String m40949a() {
        String outputDirPath = SysOSUtil.getInstance().getOutputDirPath();
        File file = new File(outputDirPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return outputDirPath;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m40955a(ResourceList resourceList) {
        File file;
        boolean zM40954b;
        try {
            Context cachedContext = JNIInitializer.getCachedContext();
            boolean zM40953a = false;
            byte[] bArrResVer = null;
            boolean zM40952a = true;
            try {
                String strM40949a = m40949a();
                file = new File(strM40949a, "/ver.dat");
                try {
                    bArrResVer = resourceList.resVer();
                    zM40954b = m40954b(file, bArrResVer);
                    if (zM40954b) {
                        try {
                            AssetManager assets = cachedContext.getAssets();
                            byte[] bArr = new byte[65536];
                            for (String str : resourceList.resList()) {
                                zM40952a = m40952a(assets, bArr, str, strM40949a + WatchConstant.FAT_FS_ROOT + str);
                            }
                        } catch (RuntimeException | Exception unused) {
                            zM40952a = zM40954b;
                            zM40954b = zM40952a;
                        }
                    }
                    m40951a(strM40949a);
                    zM40953a = zM40952a;
                } catch (RuntimeException | Exception unused2) {
                }
            } catch (RuntimeException | Exception unused3) {
                file = null;
            }
            if (zM40954b && zM40953a) {
                zM40953a = m40953a(file, bArrResVer);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("initEngineRes firstInit = " + zM40954b + "; isInitSucceed = " + zM40953a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m40953a(File file, byte[] bArr) throws Throwable {
        if (file != null && bArr != null) {
            FileOutputStream fileOutputStream = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    C7684a.m40947a(fileOutputStream2);
                    return true;
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                    C7684a.m40947a(fileOutputStream);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    C7684a.m40947a(fileOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m40951a(String str) {
        if (this.f37228b == null) {
            return;
        }
        File file = new File(str, "shader/");
        String mD5String = MD5.getMD5String(Build.FINGERPRINT);
        boolean zExists = file.exists();
        SharedPreferences sharedPreferences = this.f37228b;
        if (!zExists) {
            sharedPreferences.edit().putString("fingerprint", mD5String).commit();
            return;
        }
        String string = sharedPreferences.getString("fingerprint", "");
        if (TextUtils.isEmpty(string) || !(string.equals(mD5String) || MD5.getMD5String(string).equals(mD5String))) {
            m40950a(file);
            if (file.exists()) {
                return;
            }
            this.f37228b.edit().putString("fingerprint", mD5String).commit();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m40950a(File file) {
        if (file == null) {
            return;
        }
        if (!file.isFile() && (!file.exists() || file.list() == null || file.list().length != 0)) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
                    m40950a(fileArrListFiles[i10]);
                    fileArrListFiles[i10].delete();
                }
            }
            if (file.exists()) {
                file.delete();
                return;
            }
            return;
        }
        file.delete();
    }
}
