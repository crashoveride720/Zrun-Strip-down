package com.baidu.mapsdkplatform.comapi;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class NativeLoader {

    /* JADX INFO: renamed from: a */
    private static final String f20219a = "NativeLoader";

    /* JADX INFO: renamed from: b */
    private static Context f20220b;

    /* JADX INFO: renamed from: e */
    private static NativeLoader f20223e;

    /* JADX INFO: renamed from: c */
    private static final Set<String> f20221c = new HashSet();

    /* JADX INFO: renamed from: d */
    private static final Set<String> f20222d = new HashSet();

    /* JADX INFO: renamed from: f */
    private static EnumC4067c f20224f = EnumC4067c.ARMEABI;

    /* JADX INFO: renamed from: g */
    private static boolean f20225g = false;

    /* JADX INFO: renamed from: h */
    private static String f20226h = null;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.NativeLoader$a */
    public class C4065a implements FilenameFilter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f20227a;

        public C4065a(String str) {
            this.f20227a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return (str == null || !str.contains("libBaiduMapSDK_") || str.contains(this.f20227a)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.NativeLoader$b */
    public static /* synthetic */ class C4066b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20229a;

        static {
            int[] iArr = new int[EnumC4067c.values().length];
            f20229a = iArr;
            try {
                iArr[EnumC4067c.ARM64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20229a[EnumC4067c.ARMV7.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20229a[EnumC4067c.ARMEABI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20229a[EnumC4067c.X86_64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20229a[EnumC4067c.X86.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.NativeLoader$c */
    public enum EnumC4067c {
        ARMEABI("armeabi"),
        ARMV7("armeabi-v7a"),
        ARM64("arm64-v8a"),
        X86("x86"),
        X86_64("x86_64");


        /* JADX INFO: renamed from: g */
        private String f20236g;

        EnumC4067c(String str) {
            this.f20236g = str;
        }

        /* JADX INFO: renamed from: a */
        public String m17469a() {
            return this.f20236g;
        }
    }

    private NativeLoader() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m17458a(String str, EnumC4067c enumC4067c) throws Throwable {
        File file = new File(m17459b(), str);
        if (file.exists() && file.length() > 0) {
            return true;
        }
        String str2 = m17452a(enumC4067c) + str;
        String strM17451a = !f20225g ? m17451a() : f20226h;
        if (strM17451a == null || strM17451a.isEmpty()) {
            return false;
        }
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(strM17451a);
                try {
                    ZipEntry entry = zipFile2.getEntry(str2);
                    if (entry == null) {
                        try {
                            zipFile2.close();
                            return false;
                        } catch (IOException e10) {
                            Log.e(f20219a, "Release file failed", e10);
                            return false;
                        }
                    }
                    m17453a(zipFile2.getInputStream(entry), new FileOutputStream(new File(m17459b(), str)));
                    try {
                        zipFile2.close();
                        return true;
                    } catch (IOException e11) {
                        Log.e(f20219a, "Release file failed", e11);
                        return true;
                    }
                } catch (Exception e12) {
                    e = e12;
                    zipFile = zipFile2;
                    Log.e(f20219a, "Copy library file error", e);
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e13) {
                            Log.e(f20219a, "Release file failed", e13);
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e14) {
                            Log.e(f20219a, "Release file failed", e14);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e15) {
            e = e15;
        }
    }

    /* JADX INFO: renamed from: b */
    private String m17459b() {
        if (f20220b == null) {
            return "";
        }
        File file = new File(f20220b.getFilesDir(), "libs" + File.separator + f20224f.m17469a());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: c */
    private static EnumC4067c m17462c() {
        String str = Build.SUPPORTED_ABIS[0];
        if (str == null) {
            return EnumC4067c.ARMEABI;
        }
        if (str.contains("arm") && str.contains("v7")) {
            f20224f = EnumC4067c.ARMV7;
        }
        if (str.contains("arm") && str.contains("64") && m17464d()) {
            f20224f = EnumC4067c.ARM64;
        }
        if (str.contains("x86")) {
            if (str.contains("64")) {
                f20224f = EnumC4067c.X86_64;
            } else {
                f20224f = EnumC4067c.X86;
            }
        }
        return f20224f;
    }

    /* JADX INFO: renamed from: d */
    private boolean m17465d(String str, String str2) {
        return !m17458a(str2, EnumC4067c.ARMV7) ? m17463c(str, str2) : m17468g(str2, str);
    }

    /* JADX INFO: renamed from: e */
    private boolean m17466e(String str, String str2) {
        return !m17458a(str2, EnumC4067c.X86_64) ? m17467f(str, str2) : m17468g(str2, str);
    }

    /* JADX INFO: renamed from: f */
    private boolean m17467f(String str, String str2) {
        return !m17458a(str2, EnumC4067c.X86) ? m17465d(str, str2) : m17468g(str2, str);
    }

    /* JADX INFO: renamed from: g */
    private boolean m17468g(String str, String str2) {
        try {
            System.loadLibrary(new File(m17459b(), str).getAbsolutePath());
            Set<String> set = f20221c;
            synchronized (set) {
                set.add(str2);
            }
            m17454a(str, str2);
            return true;
        } catch (Throwable th2) {
            Set<String> set2 = f20222d;
            synchronized (set2) {
                set2.add(str2);
                m17455a(th2);
                return false;
            }
        }
    }

    public static synchronized NativeLoader getInstance() {
        try {
            if (f20223e == null) {
                f20223e = new NativeLoader();
                f20224f = m17462c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20223e;
    }

    public static void setContext(Context context) {
        f20220b = context;
    }

    public synchronized boolean loadLibrary(String str) {
        if (!f20225g) {
            return m17460b(str);
        }
        String str2 = f20226h;
        if (str2 == null || str2.isEmpty()) {
            Log.e(f20219a, "Given custom so file path is null, please check!");
            return false;
        }
        return m17457a(str);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m17464d() {
        return Process.is64Bit();
    }

    /* JADX INFO: renamed from: b */
    private boolean m17461b(String str, String str2) {
        if (!m17458a(str2, EnumC4067c.ARM64)) {
            return m17465d(str, str2);
        }
        return m17468g(str2, str);
    }

    /* JADX INFO: renamed from: b */
    private boolean m17460b(String str) {
        try {
            Set<String> set = f20221c;
            synchronized (set) {
                try {
                    if (set.contains(str)) {
                        return true;
                    }
                    System.loadLibrary(str);
                    synchronized (set) {
                        set.add(str);
                    }
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
            return m17457a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m17463c(String str, String str2) {
        EnumC4067c enumC4067c = EnumC4067c.ARMEABI;
        if (m17458a(str2, enumC4067c)) {
            return m17468g(str2, str);
        }
        Log.e(f20219a, "found lib " + enumC4067c.m17469a() + WatchConstant.FAT_FS_ROOT + str + ".so error");
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m17457a(String str) {
        boolean zM17461b;
        String strMapLibraryName = System.mapLibraryName(str);
        Set<String> set = f20221c;
        synchronized (set) {
            try {
                if (set.contains(str)) {
                    return true;
                }
                int i10 = C4066b.f20229a[f20224f.ordinal()];
                if (i10 == 1) {
                    zM17461b = m17461b(str, strMapLibraryName);
                } else if (i10 == 2) {
                    zM17461b = m17465d(str, strMapLibraryName);
                } else if (i10 == 3) {
                    zM17461b = m17463c(str, strMapLibraryName);
                } else if (i10 != 4) {
                    zM17461b = i10 != 5 ? false : m17467f(str, strMapLibraryName);
                } else {
                    zM17461b = m17466e(str, strMapLibraryName);
                }
                synchronized (set) {
                    set.add(str);
                }
                return zM17461b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17456a(boolean z10, String str) {
        f20225g = z10;
        f20226h = str;
    }

    /* JADX INFO: renamed from: a */
    private void m17454a(String str, String str2) {
        if (str == null || str.isEmpty() || !str.contains("libBaiduMapSDK_")) {
            return;
        }
        try {
            String[] strArrSplit = str.split("_v");
            if (strArrSplit.length <= 1) {
                return;
            }
            File[] fileArrListFiles = new File(m17459b()).listFiles(new C4065a(strArrSplit[1]));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    @TargetApi(8)
    /* JADX INFO: renamed from: a */
    private String m17451a() {
        Context context = f20220b;
        return context == null ? "" : context.getPackageCodePath();
    }

    /* JADX INFO: renamed from: a */
    private void m17455a(Throwable th2) {
        Log.e(f20219a, "loadException", th2);
        for (String str : f20222d) {
            Log.e(f20219a, str + " Failed to load.");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17453a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    Log.e(f20219a, "Close InputStream error", e10);
                }
                try {
                    fileOutputStream.close();
                    throw th2;
                } catch (IOException e11) {
                    Log.e(f20219a, "Close OutputStream error", e11);
                    throw th2;
                }
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e12) {
            Log.e(f20219a, "Close InputStream error", e12);
        }
        try {
            fileOutputStream.close();
        } catch (IOException e13) {
            Log.e(f20219a, "Close OutputStream error", e13);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m17452a(EnumC4067c enumC4067c) {
        return "lib/" + enumC4067c.m17469a() + WatchConstant.FAT_FS_ROOT;
    }
}
