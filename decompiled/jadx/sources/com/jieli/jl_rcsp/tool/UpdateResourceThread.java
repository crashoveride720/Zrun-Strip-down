package com.jieli.jl_rcsp.tool;

import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.baidu.p057b.C3582i;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_fatfs.utils.ZipUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.jieli.jl_rcsp.watch.fatfs.FatFsWatch;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateResourceThread extends Thread {

    /* JADX INFO: renamed from: n */
    public static final String f65352n = "UpdateResourceThread";

    /* JADX INFO: renamed from: b */
    public boolean f65354b;

    /* JADX INFO: renamed from: c */
    public int f65355c;

    /* JADX INFO: renamed from: d */
    public final FatFsWatch f65356d;

    /* JADX INFO: renamed from: e */
    public final FatFileSystem f65357e;

    /* JADX INFO: renamed from: f */
    public final String f65358f;

    /* JADX INFO: renamed from: g */
    public String f65359g;

    /* JADX INFO: renamed from: h */
    public String f65360h;

    /* JADX INFO: renamed from: i */
    public final OnUpdateResourceCallback f65361i;

    /* JADX INFO: renamed from: j */
    public final ThreadStateListener f65362j;

    /* JADX INFO: renamed from: l */
    public boolean f65364l;

    /* JADX INFO: renamed from: m */
    public BaseError f65365m;

    /* JADX INFO: renamed from: a */
    public final Object f65353a = new Object();

    /* JADX INFO: renamed from: k */
    public final Handler f65363k = new Handler(Looper.getMainLooper());

    public static class UpdateTask {
        public static final int OP_CREATE_FILE = 1;
        public static final int OP_REPLACE_FILE = 2;
        public String filePath;
        public long fileSize;

        /* JADX INFO: renamed from: op */
        public int f65379op;

        public UpdateTask() {
        }
    }

    public UpdateResourceThread(FatFsWatch fatFsWatch, String str, OnUpdateResourceCallback onUpdateResourceCallback, ThreadStateListener threadStateListener) {
        if (fatFsWatch == null) {
            C3582i.m15514a("FatFsWatch can not be null.");
            throw null;
        }
        this.f65356d = fatFsWatch;
        this.f65357e = fatFsWatch.getWatchSystem();
        this.f65358f = str;
        this.f65361i = onUpdateResourceCallback;
        this.f65362j = threadStateListener;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62815a(List<UpdateTask> list) {
        if (this.f65357e == null) {
            return false;
        }
        if (list == null || list.isEmpty()) {
            return true;
        }
        long jM62822d = m62822d();
        JL_Log.m62984d(f65352n, "hasEnoughSpace", "leftSize = " + jM62822d);
        for (UpdateTask updateTask : list) {
            JL_Log.m62984d(f65352n, "hasEnoughSpace", "task = " + updateTask.filePath + ", size = " + updateTask.fileSize + ", op = " + updateTask.f65379op);
            int i10 = updateTask.f65379op;
            if (i10 == 1) {
                jM62822d -= updateTask.fileSize;
            } else if (i10 == 2) {
                FatFileSystem fatFileSystem = this.f65357e;
                jM62822d -= updateTask.fileSize - fatFileSystem.getFatFileMsg(FatUtil.getFatFilePath(fatFileSystem.getCurBrowsePath(), updateTask.filePath)).getSize();
            }
            if (jM62822d < 0) {
                break;
            }
        }
        boolean z10 = jM62822d >= 0;
        JL_Log.m62987e(f65352n, "hasEnoughSpace", z10 + ", leftSize = " + jM62822d);
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m62817b(final int i10, final String str) {
        JL_Log.m62994w(f65352n, "notifyError", RcspUtil.formatString("code : %d(0x%X), %s.", Integer.valueOf(i10), Integer.valueOf(i10), str));
        WatchFileUtil.deleteFile(WatchFileUtil.obtainUpdateFilePath(this.f65359g, ".ufw"));
        WatchFileUtil.deleteFile(this.f65359g + File.separator + WatchConstant.RES_DIR_NAME);
        if (this.f65361i != null) {
            this.f65363k.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65595a.m62809a(i10, str);
                }
            });
        }
        ThreadStateListener threadStateListener = this.f65362j;
        if (threadStateListener != null) {
            threadStateListener.onFinish(getId());
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m62821c() {
        BaseError baseError = this.f65365m;
        return baseError == null ? "" : baseError.getMessage();
    }

    /* JADX INFO: renamed from: d */
    public final long m62822d() {
        FatFileSystem fatFileSystem = this.f65357e;
        if (fatFileSystem == null) {
            return 0L;
        }
        return ((long) fatFileSystem.getFreeSize()) * PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
    }

    /* JADX INFO: renamed from: e */
    public final void m62823e() {
        synchronized (this.f65353a) {
            try {
                if (!this.f65354b) {
                    this.f65354b = true;
                    this.f65353a.wait();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.f65354b = false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m62824f() {
        String strObtainUpdateFilePath = WatchFileUtil.obtainUpdateFilePath(this.f65359g, ".ufw");
        if (strObtainUpdateFilePath == null) {
            if (this.f65356d.getOTAResourceFlag() == 1) {
                this.f65356d.writeResourceOTAFlag(0, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.5
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        UpdateResourceThread.this.m62811a(baseError.getSubCode(), baseError.getMessage(), false);
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        DeviceInfo deviceInfo = UpdateResourceThread.this.f65356d.getRcspOp().getDeviceInfo();
                        if (deviceInfo != null && deviceInfo.getExpandMode() != 0) {
                            deviceInfo.otaState.setExpandMode(0);
                        }
                        UpdateResourceThread.this.m62824f();
                    }
                });
                return;
            } else {
                if (this.f65364l) {
                    this.f65356d.jumpToUpdateResource(true, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.6
                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onFailed(BaseError baseError) {
                            UpdateResourceThread.this.f65364l = false;
                            UpdateResourceThread.this.m62811a(baseError.getSubCode(), baseError.getMessage(), false);
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onSuccess(Boolean bool) {
                            UpdateResourceThread.this.f65364l = false;
                            UpdateResourceThread.this.m62824f();
                        }
                    });
                    return;
                }
                WatchFileUtil.deleteFile(this.f65358f);
            }
        }
        WatchFileUtil.deleteFile(this.f65359g + "/res.ori");
        m62819b(strObtainUpdateFilePath);
    }

    /* JADX INFO: renamed from: g */
    public final void m62825g() {
        synchronized (this.f65353a) {
            try {
                if (this.f65354b) {
                    this.f65353a.notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m62826h() throws Throwable {
        File file = new File(this.f65360h);
        ArrayList<UpdateTask> arrayList = new ArrayList<>();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    UpdateTask updateTaskM62806a = m62806a(file2);
                    if (updateTaskM62806a != null) {
                        arrayList.add(updateTaskM62806a);
                    }
                } catch (RuntimeException e10) {
                    m62812a(m62805a(e10), true);
                    return;
                }
            }
        }
        ArrayList<UpdateTask> arrayListM62807a = m62807a(arrayList);
        if (!m62815a((List<UpdateTask>) arrayListM62807a)) {
            m62812a(16897, true);
            return;
        }
        synchronized (this.f65353a) {
            try {
                String str = f65352n;
                JL_Log.m62990i(str, "updateResource", "isOTAResource = " + this.f65356d.isOTAResource());
                if (!this.f65356d.isOTAResource()) {
                    this.f65356d.writeResourceOTAFlag(1, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.1
                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onFailed(BaseError baseError) {
                            UpdateResourceThread.this.f65365m = baseError;
                            UpdateResourceThread.this.m62825g();
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onSuccess(Boolean bool) {
                            UpdateResourceThread.this.m62825g();
                        }
                    });
                    m62823e();
                    if (!this.f65356d.isOTAResource()) {
                        m62811a(m62816b(), m62821c(), false);
                        return;
                    }
                }
                this.f65356d.jumpToUpdateResource(false, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.2
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        UpdateResourceThread.this.f65364l = false;
                        UpdateResourceThread.this.f65365m = baseError;
                        UpdateResourceThread.this.m62825g();
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        UpdateResourceThread.this.f65364l = bool.booleanValue();
                        UpdateResourceThread.this.m62825g();
                    }
                });
                m62823e();
                if (!this.f65364l) {
                    m62811a(m62816b(), m62821c(), false);
                    return;
                }
                JL_Log.m62990i(str, "updateResource", "task size : " + arrayListM62807a.size());
                if (arrayListM62807a.isEmpty()) {
                    m62824f();
                    return;
                }
                m62820b(this.f65360h, arrayListM62807a.size());
                for (final int i10 = 0; i10 < arrayListM62807a.size(); i10++) {
                    final UpdateTask updateTask = arrayListM62807a.get(i10);
                    if (this.f65355c != 0) {
                        break;
                    }
                    int i11 = updateTask.f65379op;
                    if (i11 != 1) {
                        if (i11 != 2) {
                            continue;
                        } else {
                            FatFileSystem fatFileSystem = this.f65357e;
                            if (fatFileSystem == null) {
                                this.f65355c = 22;
                                JL_Log.m62990i(f65352n, "updateResource", "replaceFatFile ---> updateResult : 2");
                                break;
                            }
                            fatFileSystem.replaceFatFile(updateTask.filePath, new OnFatFileProgressListener() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.4
                                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                                public void onProgress(float f10) {
                                    JL_Log.m62990i(UpdateResourceThread.f65352n, "updateResource", "replaceFatFile ---> onProgress : " + f10);
                                    UpdateResourceThread.this.m62818b(i10, updateTask.filePath, f10);
                                }

                                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                                public void onStart(String str2) {
                                    JL_Log.m62990i(UpdateResourceThread.f65352n, "updateResource", "replaceFatFile ---> onStart : " + str2);
                                    UpdateResourceThread.this.m62818b(i10, updateTask.filePath, LlmConfig.TEMPERATURE_MIN);
                                }

                                @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                                public void onStop(int i12) {
                                    JL_Log.m62987e(UpdateResourceThread.f65352n, "updateResource", "replaceFatFile ---> onStop : " + i12);
                                    UpdateResourceThread.this.f65355c = i12;
                                    if (UpdateResourceThread.this.f65355c == 0) {
                                        UpdateResourceThread.this.m62818b(i10, updateTask.filePath, 100.0f);
                                    }
                                    UpdateResourceThread.this.m62825g();
                                }
                            });
                            if (this.f65355c != 0) {
                                break;
                            }
                            String str2 = f65352n;
                            JL_Log.m62987e(str2, "updateResource", "replaceFatFile ---> lock >> ");
                            m62823e();
                            JL_Log.m62987e(str2, "updateResource", "replaceFatFile ---> unlock >> ");
                        }
                    } else {
                        if (this.f65357e == null) {
                            this.f65355c = 22;
                            JL_Log.m62990i(f65352n, "updateResource", "createFatFile ---> updateResult : 2");
                            break;
                        }
                        String str3 = f65352n;
                        JL_Log.m62990i(str3, "updateResource", "createFatFile ---> filePath : " + updateTask.filePath);
                        this.f65357e.createFatFile(updateTask.filePath, true, new OnFatFileProgressListener() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.3
                            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                            public void onProgress(float f10) {
                                JL_Log.m62990i(UpdateResourceThread.f65352n, "updateResource", "createFatFile ---> onProgress : " + f10);
                                UpdateResourceThread.this.m62818b(i10, updateTask.filePath, f10);
                            }

                            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                            public void onStart(String str4) {
                                JL_Log.m62990i(UpdateResourceThread.f65352n, "updateResource", "createFatFile ---> onStart : " + str4);
                                UpdateResourceThread.this.m62818b(i10, str4, LlmConfig.TEMPERATURE_MIN);
                            }

                            @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
                            public void onStop(int i12) {
                                JL_Log.m62987e(UpdateResourceThread.f65352n, "updateResource", "createFatFile ---> onStop : " + i12);
                                UpdateResourceThread.this.f65355c = i12;
                                if (i12 == 0) {
                                    UpdateResourceThread.this.m62818b(i10, updateTask.filePath, 100.0f);
                                }
                                UpdateResourceThread.this.m62825g();
                            }
                        });
                        if (this.f65355c != 0) {
                            break;
                        }
                        JL_Log.m62994w(str3, "updateResource", "createFatFile ---> lock... >> ");
                        m62823e();
                        JL_Log.m62994w(str3, "updateResource", "createFatFile ---> unlock... >> ");
                    }
                }
                JL_Log.m62987e(f65352n, "updateResource", "end >> " + this.f65355c);
                int i12 = this.f65355c;
                if (i12 == 0) {
                    m62824f();
                } else {
                    m62812a(i12, true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        ThreadStateListener threadStateListener = this.f65362j;
        if (threadStateListener != null) {
            threadStateListener.onStart(getId());
        }
        if (this.f65358f == null) {
            m62808a(5);
            return;
        }
        File file = new File(this.f65358f);
        if (!file.exists()) {
            m62808a(5);
            return;
        }
        this.f65359g = WatchFileUtil.getDirPath(this.f65358f);
        String fileName = WatchFileUtil.getFileName(this.f65358f);
        String str = f65352n;
        JL_Log.m62990i(str, str, "dirPath = " + this.f65359g + ", fileName = " + fileName);
        if (fileName.endsWith(OTAManager.OTA_ZIP_SUFFIX)) {
            try {
                ZipUtil.unZipFolder(this.f65358f, this.f65359g);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f65360h = UpdateResourceTask.findFolder(this.f65359g, WatchConstant.RES_DIR_NAME);
        } else if (file.isDirectory() && WatchConstant.RES_DIR_NAME.equalsIgnoreCase(fileName)) {
            this.f65360h = this.f65358f;
        }
        String str2 = f65352n;
        JL_Log.m62990i(str2, str2, "targetPath = " + this.f65360h);
        if (this.f65360h != null) {
            m62826h();
            return;
        }
        String strObtainUpdateFilePath = WatchFileUtil.obtainUpdateFilePath(this.f65359g, ".ufw");
        JL_Log.m62990i(str2, str2, "otaFilePath = " + strObtainUpdateFilePath);
        if (strObtainUpdateFilePath == null) {
            m62808a(4);
        } else {
            m62819b(strObtainUpdateFilePath);
        }
    }

    public void stopThread() {
        this.f65355c = 28;
        m62825g();
    }

    /* JADX INFO: renamed from: b */
    public final void m62820b(final String str, final int i10) {
        if (this.f65361i != null) {
            this.f65363k.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65592a.m62814a(str, i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62819b(final String str) {
        if (this.f65361i != null) {
            this.f65363k.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65598a.m62813a(str);
                }
            });
        }
        ThreadStateListener threadStateListener = this.f65362j;
        if (threadStateListener != null) {
            threadStateListener.onFinish(getId());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62818b(final int i10, final String str, final float f10) {
        if (this.f65361i != null) {
            this.f65363k.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65600a.m62810a(i10, str, f10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m62816b() {
        BaseError baseError = this.f65365m;
        if (baseError == null) {
            return 12288;
        }
        return baseError.getSubCode();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62814a(String str, int i10) {
        this.f65361i.onStart(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62813a(String str) {
        this.f65361i.onStop(str);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62809a(int i10, String str) {
        this.f65361i.onError(i10, str);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62810a(int i10, String str, float f10) {
        this.f65361i.onProgress(i10, str, f10);
    }

    /* JADX INFO: renamed from: a */
    public final void m62808a(int i10) {
        m62812a(i10, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m62812a(int i10, boolean z10) {
        m62811a(i10, FatUtil.getFatFsErrorCodeMsg(i10), z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m62811a(final int i10, final String str, boolean z10) {
        if (z10 && this.f65364l) {
            this.f65356d.jumpToUpdateResource(true, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.UpdateResourceThread.7
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    UpdateResourceThread.this.m62817b(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    onFailed(new BaseError(i10, str));
                }
            });
        } else {
            m62817b(i10, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final UpdateTask m62806a(File file) throws Throwable {
        byte[] fileData = WatchFileUtil.readFileData(file.getPath());
        if (fileData == null || fileData.length < 512) {
            return null;
        }
        String fatFilePath = FatUtil.getFatFilePath(this.f65357e.getCurBrowsePath(), file.getPath());
        FatFile fatFileMsg = this.f65357e.getFatFileMsg(fatFilePath);
        if (fatFileMsg != null) {
            byte[] fileHead = this.f65357e.getFileHead(fatFilePath);
            if (fileHead != null) {
                byte[] bArr = new byte[512];
                System.arraycopy(fileData, 0, bArr, 0, 512);
                if (Arrays.equals(bArr, fileHead) && file.length() == fatFileMsg.getSize()) {
                    JL_Log.m62994w(f65352n, "convertUpdateTask", "head same, file size : " + file.length() + ", fat File size = " + fatFileMsg.getSize());
                    return null;
                }
                UpdateTask updateTask = new UpdateTask();
                updateTask.filePath = file.getPath();
                updateTask.fileSize = fileData.length;
                updateTask.f65379op = 2;
                return updateTask;
            }
            C3552j.m15396a(String.valueOf(24));
            return null;
        }
        UpdateTask updateTask2 = new UpdateTask();
        updateTask2.filePath = file.getPath();
        updateTask2.fileSize = fileData.length;
        updateTask2.f65379op = 1;
        return updateTask2;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<UpdateTask> m62807a(ArrayList<UpdateTask> arrayList) {
        if (arrayList == null || arrayList.size() <= 1) {
            return arrayList;
        }
        ArrayList<UpdateTask> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            UpdateTask updateTask = arrayList.get(i10);
            i10++;
            UpdateTask updateTask2 = updateTask;
            if (updateTask2.f65379op == 2) {
                arrayList2.add(updateTask2);
            } else {
                arrayList3.add(updateTask2);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public final int m62805a(RuntimeException runtimeException) {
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
}
