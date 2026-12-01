package com.artillery.ctc.uitls;

import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.format.Formatter;
import androidx.annotation.Keep;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p278d8.AbstractC13032i;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class SDCardUtils {

    /* JADX INFO: renamed from: com.artillery.ctc.uitls.SDCardUtils$a */
    public static class C2724a {

        /* JADX INFO: renamed from: a */
        public String f12970a;

        /* JADX INFO: renamed from: b */
        public String f12971b;

        /* JADX INFO: renamed from: c */
        public boolean f12972c;

        /* JADX INFO: renamed from: d */
        public long f12973d;

        /* JADX INFO: renamed from: e */
        public long f12974e;

        public C2724a(String str, String str2, boolean z10) {
            this.f12970a = str;
            this.f12971b = str2;
            this.f12972c = z10;
            this.f12973d = FileUtils.getFsTotalSize(str);
            this.f12974e = FileUtils.getFsAvailableSize(str);
        }

        public String toString() {
            return "SDCardInfo {path = " + this.f12970a + ", state = " + this.f12971b + ", isRemovable = " + this.f12972c + ", totalSize = " + Formatter.formatFileSize(AbstractC13032i.m70189a(), this.f12973d) + ", availableSize = " + Formatter.formatFileSize(AbstractC13032i.m70189a(), this.f12974e) + '}';
        }
    }

    private SDCardUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static long getExternalAvailableSize() {
        return FileUtils.getFsAvailableSize(getSDCardPathByEnvironment());
    }

    public static long getExternalTotalSize() {
        return FileUtils.getFsTotalSize(getSDCardPathByEnvironment());
    }

    public static long getInternalAvailableSize() {
        return FileUtils.getFsAvailableSize(Environment.getDataDirectory().getAbsolutePath());
    }

    public static long getInternalTotalSize() {
        return FileUtils.getFsTotalSize(Environment.getDataDirectory().getAbsolutePath());
    }

    public static List<String> getMountedSDCardPath() {
        ArrayList arrayList = new ArrayList();
        List<C2724a> sDCardInfo = getSDCardInfo();
        if (sDCardInfo != null && !sDCardInfo.isEmpty()) {
            for (C2724a c2724a : sDCardInfo) {
                String str = c2724a.f12971b;
                if (str != null && "mounted".equals(str.toLowerCase())) {
                    arrayList.add(c2724a.f12970a);
                }
            }
        }
        return arrayList;
    }

    public static List<C2724a> getSDCardInfo() {
        ArrayList arrayList = new ArrayList();
        StorageManager storageManager = (StorageManager) AbstractC13032i.m70189a().getSystemService("storage");
        if (storageManager != null) {
            List<StorageVolume> storageVolumes = storageManager.getStorageVolumes();
            try {
                Method method = StorageVolume.class.getMethod("getPath", null);
                for (StorageVolume storageVolume : storageVolumes) {
                    boolean zIsRemovable = storageVolume.isRemovable();
                    arrayList.add(new C2724a((String) method.invoke(storageVolume, null), storageVolume.getState(), zIsRemovable));
                }
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
            }
        }
        return arrayList;
    }

    public static String getSDCardPathByEnvironment() {
        return isSDCardEnableByEnvironment() ? Environment.getExternalStorageDirectory().getAbsolutePath() : "";
    }

    public static boolean isSDCardEnableByEnvironment() {
        return "mounted".equals(Environment.getExternalStorageState());
    }
}
