package com.jieli.jl_rcsp.tool;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.p057b.C3582i;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_fatfs.utils.ZipUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.WatchFileContent;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.jieli.jl_rcsp.watch.rcsp.RcspWatch;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateResourceTask extends Thread {

    /* JADX INFO: renamed from: o */
    public static final String f65324o = "UpdateResourceTask";

    /* JADX INFO: renamed from: a */
    public final RcspWatch f65325a;

    /* JADX INFO: renamed from: b */
    public final OnUpdateResourceCallback f65326b;

    /* JADX INFO: renamed from: c */
    public final ThreadStateListener f65327c;

    /* JADX INFO: renamed from: e */
    public boolean f65329e;

    /* JADX INFO: renamed from: g */
    public final ResourceInfo f65331g;

    /* JADX INFO: renamed from: h */
    public int f65332h;

    /* JADX INFO: renamed from: i */
    public boolean f65333i;

    /* JADX INFO: renamed from: j */
    public int f65334j;

    /* JADX INFO: renamed from: k */
    public WatchFileContent f65335k;

    /* JADX INFO: renamed from: n */
    public BaseError f65338n;

    /* JADX INFO: renamed from: d */
    public final Object f65328d = new Object();

    /* JADX INFO: renamed from: f */
    public final Handler f65330f = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: l */
    public long f65336l = -1;

    /* JADX INFO: renamed from: m */
    public long f65337m = -1;

    public class MyProgressListener implements OnFatFileProgressListener {

        /* JADX INFO: renamed from: a */
        public final String f65349a;
        public String funcName;
        public int index;
        public String taskPath;

        public MyProgressListener() {
            this.f65349a = MyProgressListener.class.getSimpleName();
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onProgress(float f10) {
            JL_Log.m62984d(UpdateResourceTask.f65324o, this.f65349a, RcspUtil.formatString("(%s) onProgress ---> %.1f.", this.funcName, Float.valueOf(f10)));
            UpdateResourceTask.this.m62784b(this.index, this.taskPath, f10);
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onStart(String str) {
            JL_Log.m62984d(UpdateResourceTask.f65324o, this.f65349a, RcspUtil.formatString("(%s) onStart ---> %s.", this.funcName, str));
            UpdateResourceTask.this.m62784b(this.index, this.taskPath, LlmConfig.TEMPERATURE_MIN);
        }

        @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
        public void onStop(int i10) {
            JL_Log.m62987e(UpdateResourceTask.f65324o, this.f65349a, RcspUtil.formatString("(%s) onStop ---> %d.", this.funcName, Integer.valueOf(i10)));
            UpdateResourceTask.this.f65332h = i10;
            if (UpdateResourceTask.this.f65332h == 0) {
                UpdateResourceTask.this.m62784b(this.index, this.taskPath, 100.0f);
            }
            UpdateResourceTask.this.m62792g();
        }
    }

    public static final class ResourceInfo {
        public String otaFilePath;
        public String resFolderPath;
        public final String resourcePath;
        public String unzipPath;

        public ResourceInfo(String str) {
            this.resourcePath = str;
        }

        public String toString() {
            return "ResourceInfo{resourcePath='" + this.resourcePath + "',\n unzipPath='" + this.unzipPath + "',\n resFolderPath='" + this.resFolderPath + "',\n otaFilePath='" + this.otaFilePath + "'}";
        }
    }

    public static class Task {
        public static final int OP_CREATE_FILE = 1;
        public static final int OP_REPLACE_FILE = 2;
        public String filePath;
        public long needSize;

        /* JADX INFO: renamed from: op */
        public int f65351op;

        public Task() {
        }
    }

    public UpdateResourceTask(RcspWatch rcspWatch, String str, OnUpdateResourceCallback onUpdateResourceCallback, ThreadStateListener threadStateListener) {
        if (rcspWatch == null) {
            C3582i.m15514a("RcspWatch can not be null.");
            throw null;
        }
        this.f65325a = rcspWatch;
        this.f65326b = onUpdateResourceCallback;
        this.f65327c = threadStateListener;
        this.f65331g = new ResourceInfo(str);
    }

    public static String findFolder(String str, String str2) {
        File[] fileArrListFiles;
        if (str != null && str2 != null) {
            File file = new File(str);
            if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
                return null;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory() && str2.equalsIgnoreCase(file2.getName())) {
                    return file2.getPath();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m62780a(final boolean z10) {
        final String str = this.f65331g.otaFilePath;
        int oTAResourceFlag = this.f65325a.getOTAResourceFlag();
        int expandMode = this.f65325a.getRcspOp().getDeviceInfo().getExpandMode();
        String str2 = f65324o;
        JL_Log.m62990i(str2, "onCbSuccess", "isReloadRes : " + z10 + ", OTAResourceFlag : " + oTAResourceFlag + ", isSupportReuseSpaceOTA : " + this.f65333i + ", expandMode : " + expandMode + ", " + this.f65331g);
        if (this.f65333i && expandMode == 2) {
            if (str != null && !str.isEmpty()) {
                WatchFileUtil.deleteFile(str);
            }
            this.f65331g.otaFilePath = null;
            str = null;
        }
        if (str != null && !str.isEmpty()) {
            String str3 = this.f65331g.resFolderPath;
            if (str3 != null && !str3.isEmpty()) {
                WatchFileUtil.deleteFile(str3);
                this.f65331g.resFolderPath = null;
            }
        } else {
            if (oTAResourceFlag == 1 || (this.f65333i && expandMode == 2)) {
                JL_Log.m62984d(str2, "onCbSuccess", "set resource flag : 0");
                this.f65325a.writeResourceOTAFlag(0, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.6
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        UpdateResourceTask.this.m62774a(baseError.getSubCode());
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        DeviceInfo deviceInfo = UpdateResourceTask.this.f65325a.getRcspOp().getDeviceInfo();
                        if (deviceInfo != null && deviceInfo.getExpandMode() != 0) {
                            deviceInfo.otaState.setExpandMode(0);
                        }
                        UpdateResourceTask.this.m62780a(z10);
                    }
                });
                return;
            }
            String str4 = this.f65331g.unzipPath;
            if (str4 != null && !str4.isEmpty()) {
                WatchFileUtil.deleteFile(str4);
                ResourceInfo resourceInfo = this.f65331g;
                resourceInfo.unzipPath = null;
                resourceInfo.resFolderPath = null;
                resourceInfo.otaFilePath = null;
            }
        }
        if (z10) {
            this.f65325a.reLoadFolder(new OnWatchOpCallback<ArrayList<FatFile>>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.7
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    UpdateResourceTask.this.m62774a(baseError.getSubCode());
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(ArrayList<FatFile> arrayList) {
                    UpdateResourceTask.this.m62785b(str);
                }
            });
        } else {
            m62785b(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62783b(final int i10, final String str) {
        JL_Log.m62994w(f65324o, "notifyError", RcspUtil.formatString("code : %d(0x%X), %s.", Integer.valueOf(i10), Integer.valueOf(i10), str));
        String str2 = this.f65331g.unzipPath;
        if (str2 != null && !str2.isEmpty()) {
            WatchFileUtil.deleteFile(str2);
            ResourceInfo resourceInfo = this.f65331g;
            resourceInfo.unzipPath = null;
            resourceInfo.resFolderPath = null;
            resourceInfo.otaFilePath = null;
        }
        if (this.f65326b != null) {
            this.f65330f.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65563a.m62775a(i10, str);
                }
            });
        }
        ThreadStateListener threadStateListener = this.f65327c;
        if (threadStateListener != null) {
            threadStateListener.onFinish(getId());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m62788c(int i10, String str) {
        if (str == null || str.isEmpty()) {
            str = FatUtil.getFatFsErrorCodeMsg(i10);
        }
        m62783b(i10, str);
    }

    /* JADX INFO: renamed from: d */
    public final String m62789d() {
        BaseError baseError = this.f65338n;
        return baseError == null ? "" : baseError.getMessage();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m62790e() {
        StringBuilder sb2;
        String str = this.f65331g.resourcePath;
        if (str == null || str.isEmpty()) {
            m62774a(5);
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            m62774a(4);
            return false;
        }
        String name = file.getName();
        if (file.isDirectory()) {
            boolean zEqualsIgnoreCase = WatchConstant.RES_DIR_NAME.equalsIgnoreCase(name);
            ResourceInfo resourceInfo = this.f65331g;
            if (zEqualsIgnoreCase) {
                resourceInfo.resFolderPath = str;
            } else {
                resourceInfo.otaFilePath = WatchFileUtil.obtainUpdateFilePath(str, ".ufw");
            }
        } else if (name.endsWith(OTAManager.OTA_ZIP_SUFFIX) || name.endsWith(".ZIP")) {
            String dirPath = WatchFileUtil.getDirPath(str);
            if (dirPath == null) {
                m62774a(19);
                return false;
            }
            try {
                String str2 = WatchConstant.UNZIP_PREFIX + WatchFileUtil.getNameNoSuffix(name);
                ZipUtil.unZipFolder(str, dirPath, str2);
                String str3 = File.separator;
                if (dirPath.endsWith(str3)) {
                    sb2 = new StringBuilder();
                    sb2.append(dirPath);
                    sb2.append(str2);
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(dirPath);
                    sb3.append(str3);
                    sb3.append(str2);
                    sb2 = sb3;
                }
                String string = sb2.toString();
                ResourceInfo resourceInfo2 = this.f65331g;
                resourceInfo2.unzipPath = string;
                resourceInfo2.resFolderPath = findFolder(string, WatchConstant.RES_DIR_NAME);
                this.f65331g.otaFilePath = WatchFileUtil.obtainUpdateFilePath(string, ".ufw");
            } catch (Exception e10) {
                JL_Log.m62994w(f65324o, "loadResource", "Exception : " + e10);
                e10.printStackTrace();
                m62774a(1);
                return false;
            }
        } else if (name.endsWith(".ufw") || name.endsWith(".UFW")) {
            this.f65331g.otaFilePath = file.getPath();
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m62791f() {
        synchronized (this.f65328d) {
            if (this.f65329e) {
                return;
            }
            try {
                this.f65329e = true;
                this.f65328d.wait();
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.f65329e = false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m62792g() {
        synchronized (this.f65328d) {
            try {
                if (this.f65329e) {
                    this.f65328d.notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m62793h() throws Throwable {
        String str = this.f65331g.resFolderPath;
        if (str == null || str.isEmpty()) {
            m62774a(4);
            return;
        }
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            m62780a(false);
            return;
        }
        ArrayList<Task> arrayList = new ArrayList<>();
        for (File file : fileArrListFiles) {
            try {
                Task taskM62773a = m62773a(file);
                if (taskM62773a != null) {
                    arrayList.add(taskM62773a);
                }
            } catch (RuntimeException e10) {
                m62774a(m62771a(e10));
                return;
            }
        }
        String str2 = f65324o;
        JL_Log.m62984d(str2, "updateResource", "taskList size : " + arrayList.size());
        if (arrayList.isEmpty()) {
            m62780a(false);
            return;
        }
        ArrayList<Task> arrayListM62781b = m62781b(arrayList);
        if (!this.f65333i || this.f65334j != 2) {
            try {
                CheckSpaceResult checkSpaceResultM62772a = m62772a(arrayListM62781b);
                if (!checkSpaceResultM62772a.isEnoughSpace()) {
                    if (this.f65333i) {
                        m62777a(checkSpaceResultM62772a);
                        return;
                    } else {
                        m62774a(16897);
                        return;
                    }
                }
            } catch (RuntimeException e11) {
                m62774a(m62771a(e11));
                return;
            }
        }
        int oTAResourceFlag = this.f65325a.getOTAResourceFlag();
        JL_Log.m62984d(str2, "updateResource", "OTAResourceFlag : " + oTAResourceFlag);
        if (oTAResourceFlag == 0 || oTAResourceFlag == 2) {
            JL_Log.m62984d(str2, "updateResource", "set resource flag : 1");
            this.f65325a.writeResourceOTAFlag(1, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.1
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    UpdateResourceTask.this.f65338n = baseError;
                    UpdateResourceTask.this.m62792g();
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    JL_Log.m62984d(UpdateResourceTask.f65324o, "updateResource", "set resource flag ok");
                    UpdateResourceTask.this.m62792g();
                }
            });
            m62791f();
            if (this.f65325a.getOTAResourceFlag() != 1) {
                m62788c(m62787c(), m62789d());
                return;
            }
        }
        JL_Log.m62984d(str2, "updateResource", "size : " + arrayListM62781b.size());
        m62786b(str, arrayListM62781b.size());
        this.f65332h = 0;
        for (int i10 = 0; i10 < arrayListM62781b.size(); i10++) {
            Task task = arrayListM62781b.get(i10);
            if (this.f65332h != 0) {
                break;
            }
            JL_Log.m62984d(f65324o, "updateResource", "task >> op = " + task.f65351op + ", filePath = " + task.filePath);
            if (task.f65351op == 2) {
                MyProgressListener myProgressListener = new MyProgressListener();
                myProgressListener.index = i10;
                String str3 = task.filePath;
                myProgressListener.taskPath = str3;
                myProgressListener.funcName = "replaceWatchFile";
                this.f65325a.replaceWatchFile(str3, myProgressListener);
                if (this.f65332h != 0) {
                    break;
                }
                m62791f();
            } else {
                MyProgressListener myProgressListener2 = new MyProgressListener();
                myProgressListener2.index = i10;
                String str4 = task.filePath;
                myProgressListener2.taskPath = str4;
                myProgressListener2.funcName = "createWatchFile";
                this.f65325a.createWatchFile(str4, true, myProgressListener2);
                if (this.f65332h != 0) {
                    break;
                }
                m62791f();
            }
        }
        JL_Log.m62990i(f65324o, "updateResource", "end ---> " + this.f65332h);
        int i11 = this.f65332h;
        if (i11 == 0) {
            m62780a(true);
        } else {
            m62774a(i11);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        ThreadStateListener threadStateListener = this.f65327c;
        if (threadStateListener != null) {
            threadStateListener.onStart(getId());
        }
        DeviceInfo deviceInfo = this.f65325a.getRcspOp().getDeviceInfo();
        if (deviceInfo == null) {
            m62774a(8192);
            return;
        }
        if (m62790e()) {
            this.f65333i = deviceInfo.isSupportReuseSpaceOTA();
            this.f65334j = deviceInfo.getExpandMode();
            JL_Log.m62984d(f65324o, "start", this.f65331g + ",\n isSupportReuseSpaceOTA : " + this.f65333i + ", expandMode : " + this.f65334j);
            if (this.f65333i) {
                int i10 = this.f65334j;
                if (i10 == 2) {
                    m62793h();
                    return;
                } else if (i10 == 3) {
                    m62782b();
                    return;
                }
            }
            String str = this.f65331g.resFolderPath;
            if (str == null || str.isEmpty()) {
                m62782b();
            } else {
                m62793h();
            }
        }
    }

    public void stopThread() {
        this.f65332h = 4098;
        m62792g();
    }

    public static final class CheckSpaceResult {
        public final long leftSize;
        public final long updateSize;

        public CheckSpaceResult(long j10, long j11) {
            this.updateSize = j10;
            this.leftSize = j11;
        }

        public boolean isEnoughSpace() {
            long j10 = this.updateSize;
            return j10 > 0 && j10 <= this.leftSize;
        }

        public String toString() {
            return "CheckSpaceResult{updateSize=" + this.updateSize + ", leftSize=" + this.leftSize + '}';
        }

        public CheckSpaceResult() {
            this(0L, 0L);
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m62787c() {
        BaseError baseError = this.f65338n;
        if (baseError == null) {
            return 12288;
        }
        return baseError.getSubCode();
    }

    /* JADX INFO: renamed from: b */
    public final void m62782b() {
        String str = this.f65331g.otaFilePath;
        JL_Log.m62984d(f65324o, "checkOtaFile", "otaFilePath : " + str);
        if (str != null && !str.isEmpty()) {
            m62785b(str);
        } else {
            m62774a(4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<Task> m62781b(ArrayList<Task> arrayList) {
        if (arrayList == null || arrayList.size() <= 1) {
            return arrayList;
        }
        ArrayList<Task> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Task task = arrayList.get(i10);
            i10++;
            Task task2 = task;
            if (task2.f65351op == 2) {
                arrayList2.add(task2);
            } else {
                arrayList3.add(task2);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public final void m62786b(final String str, final int i10) {
        if (this.f65326b != null) {
            this.f65330f.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65585a.m62779a(str, i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62785b(final String str) {
        JL_Log.m62990i(f65324o, "notifyStop", "otaFilePath : " + str);
        if (this.f65326b != null) {
            this.f65330f.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65566a.m62778a(str);
                }
            });
        }
        ThreadStateListener threadStateListener = this.f65327c;
        if (threadStateListener != null) {
            threadStateListener.onFinish(getId());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62784b(final int i10, final String str, final float f10) {
        if (this.f65326b != null) {
            this.f65330f.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65588a.m62776a(i10, str, f10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final Task m62773a(File file) throws Throwable {
        byte[] fileData = WatchFileUtil.readFileData(file.getPath());
        if (fileData != null && fileData.length >= 512) {
            FatFile watchFileByPath = this.f65325a.getWatchFileByPath(file.getPath());
            if (watchFileByPath == null) {
                Task task = new Task();
                task.filePath = file.getPath();
                task.needSize = file.length();
                task.f65351op = 1;
                return task;
            }
            this.f65335k = null;
            String str = f65324o;
            JL_Log.m62984d(str, "convertTask", "file path : " + watchFileByPath.getPath());
            this.f65325a.getWatchFileSize(watchFileByPath.getPath(), new OnWatchOpCallback<WatchFileContent>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.2
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.m62987e(UpdateResourceTask.f65324o, "convertTask", "onFailed ---> " + baseError);
                    UpdateResourceTask.this.f65338n = baseError;
                    UpdateResourceTask.this.m62792g();
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(WatchFileContent watchFileContent) {
                    UpdateResourceTask.this.f65335k = watchFileContent;
                    JL_Log.m62984d(UpdateResourceTask.f65324o, "convertTask", "onSuccess ---> " + watchFileContent);
                    UpdateResourceTask.this.m62792g();
                }
            });
            m62791f();
            WatchFileContent watchFileContent = this.f65335k;
            if (watchFileContent != null) {
                short crc = watchFileContent.getCrc();
                long fileSize = this.f65335k.getFileSize();
                short sCRC16 = CryptoUtil.CRC16(fileData, (short) 0);
                JL_Log.m62990i(str, "convertTask", RcspUtil.formatString("SDK calc file crc : %d(0x%X), Device returned file crc : %d(0x%X).", Short.valueOf(sCRC16), Short.valueOf(sCRC16), Short.valueOf(crc), Short.valueOf(crc)));
                if (sCRC16 == crc) {
                    return null;
                }
                Task task2 = new Task();
                task2.filePath = file.getPath();
                task2.needSize = file.length() - fileSize;
                task2.f65351op = 2;
                return task2;
            }
            C3552j.m15396a(String.valueOf(m62787c()));
            return null;
        }
        JL_Log.m62994w(f65324o, "convertTask", "Invalid File.");
        C3552j.m15396a(String.valueOf(16387));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final CheckSpaceResult m62772a(ArrayList<Task> arrayList) throws RuntimeException {
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f65336l = -1L;
            JL_Log.m62984d(f65324o, "hasEnoughSpace", "task size : " + arrayList.size());
            this.f65325a.getWatchSysLeftSize(new OnWatchOpCallback<Long>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.3
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.m62987e(UpdateResourceTask.f65324o, "hasEnoughSpace", "onFailed ---> " + baseError);
                    UpdateResourceTask.this.f65338n = baseError;
                    UpdateResourceTask.this.m62792g();
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Long l10) {
                    UpdateResourceTask.this.f65336l = l10.longValue();
                    JL_Log.m62984d(UpdateResourceTask.f65324o, "hasEnoughSpace", "onSuccess ---> " + UpdateResourceTask.this.f65336l);
                    UpdateResourceTask.this.m62792g();
                }
            });
            m62791f();
            if (this.f65336l != -1) {
                int size = arrayList.size();
                long j10 = 0;
                int i10 = 0;
                while (i10 < size) {
                    Task task = arrayList.get(i10);
                    i10++;
                    j10 += task.needSize;
                }
                CheckSpaceResult checkSpaceResult = new CheckSpaceResult(j10, this.f65336l);
                JL_Log.m62990i(f65324o, "hasEnoughSpace", checkSpaceResult.toString());
                return checkSpaceResult;
            }
            C3552j.m15396a(String.valueOf(m62787c()));
            return null;
        }
        return new CheckSpaceResult();
    }

    /* JADX INFO: renamed from: a */
    public final void m62777a(CheckSpaceResult checkSpaceResult) {
        if (checkSpaceResult == null) {
            return;
        }
        this.f65337m = -1L;
        this.f65325a.getResourceSpace(new OnWatchOpCallback<Long>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.4
            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onFailed(BaseError baseError) {
                UpdateResourceTask.this.f65338n = baseError;
                UpdateResourceTask.this.m62792g();
            }

            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onSuccess(Long l10) {
                UpdateResourceTask.this.f65337m = l10.longValue();
                UpdateResourceTask.this.m62792g();
            }
        });
        m62791f();
        if (this.f65337m == -1) {
            m62788c(m62787c(), m62789d());
            return;
        }
        JL_Log.m62984d(f65324o, "handleReUseSpaceOTAFlow", "maxResourceSpace : " + this.f65337m + ", updateSize : " + checkSpaceResult.updateSize);
        if (checkSpaceResult.updateSize > this.f65337m) {
            m62774a(16897);
            return;
        }
        final String str = this.f65331g.otaFilePath;
        if (str != null && !str.isEmpty()) {
            this.f65325a.writeResourceOTAFlag(2, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceTask.5
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    UpdateResourceTask.this.m62788c(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    UpdateResourceTask.this.m62785b(str);
                }
            });
        } else {
            m62774a(4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m62771a(RuntimeException runtimeException) {
        if (runtimeException == null) {
            return 12288;
        }
        try {
            if (TextUtils.isEmpty(runtimeException.getMessage()) || !TextUtils.isDigitsOnly(runtimeException.getMessage())) {
                return 12288;
            }
            return Integer.parseInt(runtimeException.getMessage());
        } catch (Exception e10) {
            e10.printStackTrace();
            return 12288;
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62779a(String str, int i10) {
        this.f65326b.onStart(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62778a(String str) {
        this.f65326b.onStop(str);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62775a(int i10, String str) {
        this.f65326b.onError(i10, str);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62776a(int i10, String str, float f10) {
        this.f65326b.onProgress(i10, str, f10);
    }

    /* JADX INFO: renamed from: a */
    public final void m62774a(int i10) {
        m62788c(i10, FatUtil.getFatFsErrorCodeMsg(i10));
    }
}
