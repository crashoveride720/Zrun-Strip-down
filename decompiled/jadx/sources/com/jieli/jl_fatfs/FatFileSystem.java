package com.jieli.jl_fatfs;

import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.IBluetoothCtrl;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.interfaces.OnFatFsInitListener;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.model.FatOpParam;
import com.jieli.jl_fatfs.model.FatWriteOp;
import com.jieli.jl_fatfs.model.FileExtMsg;
import com.jieli.jl_fatfs.tool.PackResFormat;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class FatFileSystem {

    /* JADX INFO: renamed from: u */
    public static final String f64796u = "FatFileSystem";

    /* JADX INFO: renamed from: v */
    public static final String[] f64797v;

    /* JADX INFO: renamed from: a */
    public volatile boolean f64798a;

    /* JADX INFO: renamed from: b */
    public volatile long f64799b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f64800c;

    /* JADX INFO: renamed from: d */
    public final IBluetoothCtrl f64801d;

    /* JADX INFO: renamed from: e */
    public final Handler f64802e;

    /* JADX INFO: renamed from: f */
    public final Map<String, ArrayList<FatFile>> f64803f;

    /* JADX INFO: renamed from: g */
    public String f64804g;

    /* JADX INFO: renamed from: h */
    public byte[] f64805h;

    /* JADX INFO: renamed from: i */
    public int f64806i;

    /* JADX INFO: renamed from: j */
    public short f64807j;

    /* JADX INFO: renamed from: k */
    public int f64808k;

    /* JADX INFO: renamed from: l */
    public byte[] f64809l;

    /* JADX INFO: renamed from: m */
    public int f64810m;

    /* JADX INFO: renamed from: n */
    public byte[] f64811n;

    /* JADX INFO: renamed from: o */
    public int f64812o;

    /* JADX INFO: renamed from: p */
    public final OnFatFsInitListener f64813p;

    /* JADX INFO: renamed from: q */
    public FatOpParam f64814q;

    /* JADX INFO: renamed from: r */
    public PackResFormat f64815r;

    /* JADX INFO: renamed from: s */
    public Gson f64816s;

    /* JADX INFO: renamed from: t */
    public final String[] f64817t;

    static {
        try {
            System.loadLibrary("jl_fatfs");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        f64797v = new String[]{"JL", "FONT", "SIDEBAR"};
    }

    public FatFileSystem(int i10, int i11, final int i12, String[] strArr, IBluetoothCtrl iBluetoothCtrl, OnFatFsInitListener onFatFsInitListener, OnFatFileProgressListener onFatFileProgressListener) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f64800c = executorServiceNewSingleThreadExecutor;
        this.f64802e = new Handler(Looper.getMainLooper());
        this.f64803f = new HashMap();
        this.f64804g = WatchConstant.FAT_FS_ROOT;
        this.f64805h = null;
        this.f64806i = 0;
        this.f64807j = (short) 0;
        this.f64811n = null;
        this.f64812o = 0;
        this.f64817t = strArr;
        this.f64801d = iBluetoothCtrl;
        this.f64813p = onFatFsInitListener;
        if (iBluetoothCtrl == null) {
            C3552j.m15396a("IBluetoothCtrl cannot be null.");
            throw null;
        }
        this.f64799b = libInit(i10 > i11 ? i11 : i10, i11);
        if (this.f64799b == 0) {
            C3552j.m15396a("init lib failed.");
            throw null;
        }
        m62359a(false);
        updateSysStatus(this.f64799b, i12);
        if (i12 != 0 && onFatFileProgressListener != null) {
            this.f64814q = new FatOpParam().setOp(255).setFilePath(WatchConstant.FAT_FS_ROOT).setTotalSize(PlaybackStateCompat.ACTION_PLAY_FROM_URI).setProgressListener(onFatFileProgressListener);
        }
        executorServiceNewSingleThreadExecutor.submit(new Runnable() { // from class: yh.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f101568a.m62377g(i12);
            }
        });
    }

    public static boolean isIgnoreFile(String str) {
        String[] strArr;
        if (str != null && (strArr = f64797v) != null && strArr.length != 0) {
            for (String str2 : strArr) {
                if (str2.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62360a(boolean z10, String str, OnFatFileProgressListener onFatFileProgressListener) throws Throwable {
        int iCreateNewFile;
        FatOpParam fatOpParam = this.f64814q;
        if (fatOpParam == null) {
            m62364b(4097);
            return;
        }
        byte[] fileData = WatchFileUtil.readFileData(fatOpParam.getFilePath());
        if (fileData == null || fileData.length == 0) {
            m62364b(4);
            return;
        }
        if (this.f64801d.getConnectedDevice() == null) {
            m62364b(8192);
            return;
        }
        this.f64814q.setTotalSize(fileData.length + 16384);
        if (!z10 && !isMatchVersion(this.f64814q.getFilePath(), fileData)) {
            m62364b(16896);
            return;
        }
        String fatFilePath = FatUtil.getFatFilePath(this.f64804g, this.f64814q.getFilePath());
        FatFile fatFileMsg = getFatFileMsg(fatFilePath);
        if (!m62371d(fileData.length)) {
            if (fatFileMsg != null) {
                long jM62370d = m62370d() + fatFileMsg.getSize();
                JL_Log.m62994w(f64796u, "createFatFile", "freeSize = " + jM62370d + ", file data size = " + fileData.length);
                if (jM62370d >= fileData.length) {
                    this.f64814q = null;
                    replaceFatFile(str, onFatFileProgressListener);
                    return;
                }
            }
            m62364b(20);
            return;
        }
        m62362b();
        if (fatFileMsg != null) {
            iCreateNewFile = deleteFile(fatFilePath);
            JL_Log.m62994w(f64796u, "createFatFile", "deleteFile ---> " + iCreateNewFile + ", fatFilePath = " + fatFilePath);
        } else {
            iCreateNewFile = 0;
        }
        if (iCreateNewFile == 0 || iCreateNewFile == 4 || iCreateNewFile == 5) {
            iCreateNewFile = createNewFile(fatFilePath, fileData);
        }
        JL_Log.m62994w(f64796u, "createFatFile", "createNewFile ---> " + iCreateNewFile);
        m62364b(iCreateNewFile);
        if (iCreateNewFile == 0) {
            listFatDir(WatchConstant.FAT_FS_ROOT, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m62366b(String str, final OnFatFsOpResultListener onFatFsOpResultListener) {
        ArrayList<FatFile> arrayListListDir = listDir(str);
        if (arrayListListDir != null) {
            if (!this.f64804g.equalsIgnoreCase(str)) {
                boolean zEqualsIgnoreCase = this.f64804g.equalsIgnoreCase(WatchConstant.FAT_FS_ROOT);
                String str2 = this.f64804g;
                if (zEqualsIgnoreCase) {
                    this.f64804g = str2 + str;
                } else {
                    this.f64804g = str2 + WatchConstant.FAT_FS_ROOT + str;
                }
            }
            JL_Log.m62990i(f64796u, "listFatDir", "put list in cache. curBrowsePath = " + this.f64804g + ", fatFiles size = " + arrayListListDir.size());
            this.f64803f.put(this.f64804g, arrayListListDir);
        }
        final ArrayList<FatFile> arrayListM62353a = m62353a(arrayListListDir);
        this.f64802e.post(new Runnable() { // from class: yh.m
            @Override // java.lang.Runnable
            public final void run() {
                FatFileSystem.m62350a(onFatFsOpResultListener, arrayListM62353a);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final float m62367c(int i10) {
        FatOpParam fatOpParam = this.f64814q;
        if (fatOpParam == null || fatOpParam.getTotalSize() == 0) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        int sumFileDataLen = this.f64814q.getSumFileDataLen() + i10;
        this.f64814q.setSumFileDataLen(sumFileDataLen);
        float totalSize = (sumFileDataLen * 100.0f) / this.f64814q.getTotalSize();
        if (totalSize > 100.0f) {
            return 100.0f;
        }
        return totalSize;
    }

    public void callbackProgress(int i10) {
        if (this.f64814q != null) {
            m62355a(m62367c(i10));
        }
        this.f64806i += i10;
        this.f64808k -= i10;
        this.f64810m += i10;
    }

    public void createFatFile(final String str, final boolean z10, final OnFatFileProgressListener onFatFileProgressListener) {
        if (!this.f64798a || this.f64800c.isShutdown()) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else {
            if (this.f64814q == null) {
                this.f64814q = new FatOpParam().setOp(2).setFilePath(str).setProgressListener(onFatFileProgressListener);
                this.f64800c.submit(new Runnable() { // from class: yh.c
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f101559a.m62360a(z10, str, onFatFileProgressListener);
                    }
                });
                return;
            }
            JL_Log.m62994w(f64796u, "createFatFile", "An operation is in progress. " + this.f64814q);
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(4352);
            }
        }
    }

    public native int createNewFile(String str, byte[] bArr);

    public void createReadBuffer(int i10) {
        this.f64811n = new byte[i10];
        this.f64812o = 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m62371d(int i10) {
        long jM62370d = m62370d();
        JL_Log.m62984d(f64796u, "hasEnoughSpace", "fatFsFreeSize = " + jM62370d + ", dataLen = " + i10);
        return jM62370d - ((long) i10) >= 0;
    }

    public void deleteFatFile(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (!this.f64798a || this.f64800c.isShutdown()) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else {
            if (this.f64814q == null) {
                this.f64814q = new FatOpParam().setOp(3).setFilePath(str).setProgressListener(onFatFileProgressListener).setTotalSize(16384L);
                this.f64800c.submit(new Runnable() { // from class: yh.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f101565a.m62376g();
                    }
                });
                return;
            }
            JL_Log.m62994w(f64796u, "deleteFatFile", "An operation is in progress. " + this.f64814q);
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(4352);
            }
        }
    }

    public native int deleteFile(String str);

    public void destroy() {
        JL_Log.m62994w(f64796u, "destroy", "");
        m62380j();
        m62379i();
        if (!this.f64800c.isShutdown()) {
            this.f64800c.shutdownNow();
        }
        this.f64803f.clear();
        PackResFormat packResFormat = this.f64815r;
        if (packResFormat != null) {
            packResFormat.destroy();
            this.f64815r = null;
        }
        this.f64801d.release();
        libDestroy(this.f64799b);
        this.f64799b = 0L;
        this.f64816s = null;
        m62359a(false);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m62372e() {
        OnFatFsInitListener onFatFsInitListener = this.f64813p;
        if (onFatFsInitListener != null) {
            onFatFsInitListener.onInitOk();
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m62375f(int i10) {
        JL_Log.m62990i(f64796u, "callbackStop", "result : " + i10 + ", " + this.f64814q);
        FatOpParam fatOpParam = this.f64814q;
        if (fatOpParam != null) {
            OnFatFileProgressListener progressListener = fatOpParam.getProgressListener();
            m62380j();
            this.f64814q = null;
            if (progressListener != null) {
                progressListener.onStop(WatchError.fatfsToWatchErr(i10));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m62377g(int i10) {
        m62362b();
        int iInitDiskOp = initDiskOp();
        if (iInitDiskOp != 0) {
            JL_Log.m62987e(f64796u, "init", "FatFs init error. ret = " + iInitDiskOp);
            m62356a(iInitDiskOp);
            return;
        }
        JL_Log.m62994w(f64796u, "init", "FatFs init ok.");
        if (i10 != 0) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            updateSysStatus(0);
        }
        int iMountDevice = mountDevice(this.f64799b);
        m62359a(iMountDevice == 0);
        if (this.f64798a) {
            JL_Log.m62994w(f64796u, "init", "FatFs mount ok.");
            m62354a();
            listFatDir(WatchConstant.FAT_FS_ROOT, null);
            this.f64815r = new PackResFormat();
            this.f64816s = new GsonBuilder().create();
            return;
        }
        JL_Log.m62987e(f64796u, "init", "FatFs mount failed. res = " + iMountDevice);
        m62356a(iMountDevice);
    }

    public short getCrc16() {
        return this.f64807j;
    }

    public String getCurBrowsePath() {
        return this.f64804g;
    }

    public FatFile getFatFileMsg(String str) {
        FatFile fatFile = null;
        if (str != null && !this.f64803f.isEmpty()) {
            String str2 = f64796u;
            JL_Log.m62984d(str2, "getFatFileMsg", "filePath = ".concat(str));
            int iLastIndexOf = str.lastIndexOf(WatchConstant.FAT_FS_ROOT);
            if (iLastIndexOf == -1) {
                return null;
            }
            int i10 = 0;
            String strSubstring = iLastIndexOf > 0 ? str.substring(0, iLastIndexOf) : WatchConstant.FAT_FS_ROOT;
            JL_Log.m62984d(str2, "getFatFileMsg", "key = ".concat(strSubstring));
            ArrayList<FatFile> arrayList = this.f64803f.get(strSubstring);
            if (arrayList == null) {
                arrayList = this.f64803f.get(strSubstring.concat(WatchConstant.FAT_FS_ROOT));
            }
            if (arrayList != null) {
                int size = arrayList.size();
                while (i10 < size) {
                    FatFile fatFile2 = arrayList.get(i10);
                    i10++;
                    FatFile fatFile3 = fatFile2;
                    JL_Log.m62984d(f64796u, "getFatFileMsg", "" + fatFile3);
                    if (str.equalsIgnoreCase(fatFile3.getPath())) {
                        fatFile = fatFile3;
                        break;
                    }
                }
            }
            JL_Log.m62984d(f64796u, "getFatFileMsg", "fatFile = " + fatFile);
        }
        return fatFile;
    }

    public void getFatFsFreeSize(final OnFatFsOpResultListener<Long> onFatFsOpResultListener) {
        if (this.f64798a && !this.f64800c.isShutdown()) {
            this.f64800c.submit(new Runnable() { // from class: yh.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f101573a.m62357a(onFatFsOpResultListener);
                }
            });
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(0L);
        }
    }

    public native byte[] getFileHead(String str);

    public void getFileHeadData(final String str, final OnFatFsOpResultListener<byte[]> onFatFsOpResultListener) {
        if (this.f64798a && !this.f64800c.isShutdown()) {
            this.f64800c.submit(new Runnable() { // from class: yh.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f101582a.m62358a(str, onFatFsOpResultListener);
                }
            });
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(null);
        }
    }

    public int getFlagStatus() {
        return getFlagStatus(this.f64799b);
    }

    public native int getFlagStatus(long j10);

    public native int getFreeSize();

    public int getLeftDevSize() {
        return this.f64808k;
    }

    public byte[] getNeedSendLeftData() {
        byte[] bArr = this.f64809l;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i10 = this.f64810m;
        int i11 = length - i10;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public byte[] getNeedWriteData() {
        byte[] bArr = this.f64809l;
        if (bArr != null) {
            return (byte[]) bArr.clone();
        }
        return null;
    }

    public byte[] getReadBuffer() {
        byte[] bArr = this.f64811n;
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public int getReadLeftSize() {
        byte[] bArr = this.f64811n;
        if (bArr == null) {
            return 0;
        }
        return bArr.length - this.f64812o;
    }

    public int getReadStatus() {
        return getReadStatus(this.f64799b);
    }

    public native int getReadStatus(long j10);

    public byte[] getWriteLeftData() {
        byte[] bArr = this.f64805h;
        int length = bArr.length;
        int i10 = this.f64806i;
        int i11 = length - i10;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public int getWriteStatus() {
        return getWriteStatus(this.f64799b);
    }

    public native int getWriteStatus(long j10);

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m62378h() throws Throwable {
        FatOpParam fatOpParam = this.f64814q;
        if (fatOpParam == null) {
            m62364b(4097);
            return;
        }
        byte[] fileData = WatchFileUtil.readFileData(fatOpParam.getFilePath());
        if (fileData == null || fileData.length == 0) {
            m62364b(4);
            return;
        }
        if (this.f64801d.getConnectedDevice() == null) {
            m62364b(8192);
            return;
        }
        this.f64814q.setTotalSize(fileData.length + 32768);
        String fatFilePath = FatUtil.getFatFilePath(this.f64804g, this.f64814q.getFilePath());
        if (m62371d(fileData.length)) {
            m62362b();
            int iReplaceFatFile = replaceFatFile(fatFilePath, fileData);
            JL_Log.m62994w(f64796u, "replaceFatFile", "replaceFatFile ---> " + iReplaceFatFile);
            m62364b(iReplaceFatFile);
            return;
        }
        m62362b();
        int iDeleteFile = deleteFile(fatFilePath);
        String str = f64796u;
        JL_Log.m62984d(str, "replaceFatFile", "deleteFile ---> " + iDeleteFile);
        if (iDeleteFile != 0) {
            m62364b(iDeleteFile);
            return;
        }
        int iCreateNewFile = createNewFile(fatFilePath, fileData);
        JL_Log.m62994w(str, "replaceFatFile", "createNewFile ---> " + iCreateNewFile);
        m62364b(iCreateNewFile);
    }

    /* JADX INFO: renamed from: i */
    public final void m62379i() {
        this.f64811n = null;
        this.f64812o = 0;
    }

    public native int initDiskOp();

    public boolean isMatchVersion(String str, byte[] bArr) {
        String jsonFileName = WatchFileUtil.getJsonFileName(str);
        if (this.f64815r != null && jsonFileName != null && bArr != null && bArr.length != 0) {
            String str2 = f64796u;
            JL_Log.m62984d(str2, "isMatchVersion", "filePath = " + str + ", jsonFileName = " + jsonFileName + ", file size = " + bArr.length);
            byte[] fileData = this.f64815r.getFileData(bArr, jsonFileName);
            StringBuilder sb2 = new StringBuilder("data = ");
            sb2.append(CHexConver.byte2HexStr(fileData));
            sb2.append(", text = ");
            sb2.append(fileData == null ? "" : new String(fileData));
            JL_Log.m62984d(str2, "isMatchVersion", sb2.toString());
            if (fileData == null) {
                return false;
            }
            try {
                FileExtMsg fileExtMsg = (FileExtMsg) m62368c().fromJson(new String(fileData).trim(), FileExtMsg.class);
                JL_Log.m62984d(str2, "isMatchVersion", "fileExtMsg = " + fileExtMsg);
                if (fileExtMsg == null) {
                    return false;
                }
                StringBuilder sb3 = new StringBuilder("matchVersions = ");
                String[] strArr = this.f64817t;
                sb3.append(strArr == null ? "null" : Arrays.toString(strArr));
                JL_Log.m62984d(str2, "isMatchVersion", sb3.toString());
                String[] strArr2 = this.f64817t;
                if (strArr2 == null || strArr2.length <= 0) {
                    return true;
                }
                for (String str3 : strArr2) {
                    JL_Log.m62984d(f64796u, "isMatchVersion", "version = " + str3);
                    if (str3.equalsIgnoreCase(fileExtMsg.getVersionID())) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m62380j() {
        this.f64805h = null;
        this.f64807j = (short) 0;
        this.f64806i = 0;
        this.f64808k = 0;
        this.f64810m = 0;
        this.f64809l = null;
    }

    public boolean judgeWriteFinish(int i10) {
        byte[] bArr = this.f64805h;
        return bArr != null && this.f64806i + i10 >= bArr.length;
    }

    public native void libDestroy(long j10);

    public native long libInit(int i10, int i11);

    public native ArrayList<FatFile> listDir(String str);

    public void listFatDir(final String str, final OnFatFsOpResultListener<ArrayList<FatFile>> onFatFsOpResultListener) {
        if (this.f64798a && !this.f64800c.isShutdown()) {
            this.f64800c.submit(new Runnable() { // from class: yh.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f101590a.m62366b(str, onFatFsOpResultListener);
                }
            });
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(null);
        }
    }

    public void mount(final OnFatFsOpResultListener<Integer> onFatFsOpResultListener) {
        if (!this.f64800c.isShutdown()) {
            this.f64800c.submit(new Runnable() { // from class: yh.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f101563a.m62365b(onFatFsOpResultListener);
                }
            });
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(8);
        }
    }

    public native int mountDevice(long j10);

    public void onReadDataNotify(int i10, int i11) {
        IBluetoothCtrl iBluetoothCtrl = this.f64801d;
        iBluetoothCtrl.readFatDataFromDevice(iBluetoothCtrl.getConnectedDevice(), i10, i11);
    }

    public void onWriteDataNotify(byte[] bArr, int i10) {
        IBluetoothCtrl iBluetoothCtrl = this.f64801d;
        iBluetoothCtrl.writeFatDataToDevice(iBluetoothCtrl.getConnectedDevice(), i10, bArr);
    }

    public void onWriteFailed(ArrayList<FatWriteOp> arrayList) {
    }

    public void onWriteFlagNotify(boolean z10) {
        IBluetoothCtrl iBluetoothCtrl = this.f64801d;
        iBluetoothCtrl.sendWriteFlag(iBluetoothCtrl.getConnectedDevice(), z10);
    }

    public void openFatFile(final String str, final OnFatFsOpResultListener<byte[]> onFatFsOpResultListener) {
        if (this.f64798a && !this.f64800c.isShutdown()) {
            this.f64800c.submit(new Runnable() { // from class: yh.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f101570a.m62369c(str, onFatFsOpResultListener);
                }
            });
        } else if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(null);
        }
    }

    public native byte[] openFile(String str);

    public void putDataInReadBuff(byte[] bArr) {
        byte[] bArr2;
        if (bArr != null && bArr.length != 0 && (bArr2 = this.f64811n) != null) {
            int length = bArr.length;
            int i10 = this.f64812o;
            if (length + i10 <= bArr2.length) {
                System.arraycopy(bArr, 0, bArr2, i10, bArr.length);
                this.f64812o += bArr.length;
                return;
            }
        }
        JL_Log.m62987e(f64796u, "putDataInReadBuff", "readBuffer no enough space.");
    }

    public boolean readBufferIsEmpty() {
        return this.f64811n == null;
    }

    public native int replaceFatFile(String str, byte[] bArr);

    public void replaceFatFile(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (!this.f64798a || this.f64800c.isShutdown()) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else {
            if (this.f64814q == null) {
                this.f64814q = new FatOpParam().setOp(4).setFilePath(str).setProgressListener(onFatFileProgressListener);
                this.f64800c.submit(new Runnable() { // from class: yh.o
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f101585a.m62378h();
                    }
                });
                return;
            }
            JL_Log.m62994w(f64796u, "replaceFatFile", "An operation is in progress. " + this.f64814q);
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(4352);
            }
        }
    }

    public void setNeedWriteData(int i10) {
        byte[] bArr = this.f64805h;
        if (bArr != null) {
            int length = bArr.length;
            int i11 = this.f64806i;
            if (length >= i11 + i10) {
                this.f64809l = new byte[i10];
            } else {
                this.f64809l = new byte[length - i11];
            }
            byte[] bArr2 = this.f64809l;
            System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
            this.f64810m = 0;
        }
        this.f64808k = i10;
    }

    public void setWriteBuffer(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            this.f64805h = null;
            this.f64806i = 0;
            return;
        }
        byte[] bArr2 = (byte[]) bArr.clone();
        this.f64805h = bArr2;
        short sCRC16 = CryptoUtil.CRC16(bArr2, (short) 0);
        this.f64807j = sCRC16;
        this.f64806i = 0;
        this.f64810m = 0;
        this.f64809l = null;
        JL_Log.m62984d(f64796u, "setWriteBuffer", RcspUtil.formatString("crc16 : %d(0x%X)", Short.valueOf(sCRC16), Short.valueOf(this.f64807j)));
    }

    public native void updateFlagStatus(long j10, int i10);

    public void updateFlagStatus(boolean z10) {
        updateFlagStatus(this.f64799b, z10 ? 1 : 0);
    }

    public native void updateReadStatus(long j10, int i10, byte[] bArr);

    public void updateReadStatus(boolean z10, byte[] bArr) {
        updateReadStatus(this.f64799b, z10 ? 1 : 0, bArr);
    }

    public void updateSysStatus(int i10) {
        updateSysStatus(this.f64799b, i10);
    }

    public native void updateSysStatus(long j10, int i10);

    public native void updateWriteStatus(long j10, int i10);

    public void updateWriteStatus(boolean z10) {
        if (!z10) {
            m62380j();
        }
        updateWriteStatus(this.f64799b, z10 ? 1 : 0);
    }

    public boolean writeBufferIsEmpty() {
        return this.f64805h == null;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m62373e(int i10) {
        OnFatFsInitListener onFatFsInitListener = this.f64813p;
        if (onFatFsInitListener != null) {
            onFatFsInitListener.onInitFailed(i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m62370d() {
        return ((long) getFreeSize()) * PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m62369c(String str, final OnFatFsOpResultListener onFatFsOpResultListener) {
        final byte[] bArrOpenFile = openFile(str);
        JL_Log.m62994w(f64796u, "openFatFile", "file data : " + CHexConver.byte2HexStr(bArrOpenFile));
        this.f64802e.post(new Runnable() { // from class: yh.p
            @Override // java.lang.Runnable
            public final void run() {
                FatFileSystem.m62352b(onFatFsOpResultListener, bArrOpenFile);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final Gson m62368c() {
        if (this.f64816s == null) {
            this.f64816s = new GsonBuilder().create();
        }
        return this.f64816s;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m62374f() {
        FatOpParam fatOpParam = this.f64814q;
        if (fatOpParam == null || fatOpParam.getProgressListener() == null) {
            return;
        }
        this.f64814q.getProgressListener().onStart(this.f64814q.getFilePath());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m62352b(OnFatFsOpResultListener onFatFsOpResultListener, byte[] bArr) {
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(bArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m62365b(final OnFatFsOpResultListener onFatFsOpResultListener) {
        final int iMountDevice = mountDevice(this.f64799b);
        if (iMountDevice == 0) {
            JL_Log.m62994w(f64796u, "mount", "FatFs mount ok.");
        }
        this.f64802e.post(new Runnable() { // from class: yh.k
            @Override // java.lang.Runnable
            public final void run() {
                FatFileSystem.m62348a(onFatFsOpResultListener, iMountDevice);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m62362b() {
        FatOpParam fatOpParam = this.f64814q;
        if (fatOpParam != null) {
            fatOpParam.setSumFileDataLen(0);
        }
        this.f64802e.post(new Runnable() { // from class: yh.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f101575a.m62374f();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m62363b(float f10) {
        FatOpParam fatOpParam = this.f64814q;
        if (fatOpParam == null || fatOpParam.getProgressListener() == null) {
            return;
        }
        this.f64814q.getProgressListener().onProgress(f10);
    }

    /* JADX INFO: renamed from: b */
    public final void m62364b(final int i10) {
        this.f64802e.post(new Runnable() { // from class: yh.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f101557a.m62375f(i10);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m62376g() {
        if (this.f64814q == null) {
            m62364b(4097);
            return;
        }
        if (this.f64801d.getConnectedDevice() == null) {
            m62364b(8192);
            return;
        }
        m62362b();
        int iDeleteFile = deleteFile(this.f64814q.getFilePath());
        JL_Log.m62994w(f64796u, "deleteFatFile", "deleteFile ---> " + iDeleteFile + ", FilePath : " + this.f64814q.getFilePath());
        m62364b(iDeleteFile);
        if (iDeleteFile == 0) {
            listFatDir(WatchConstant.FAT_FS_ROOT, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m62348a(OnFatFsOpResultListener onFatFsOpResultListener, int i10) {
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m62350a(OnFatFsOpResultListener onFatFsOpResultListener, ArrayList arrayList) {
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62357a(final OnFatFsOpResultListener onFatFsOpResultListener) {
        final long jM62370d = m62370d();
        this.f64802e.post(new Runnable() { // from class: yh.a
            @Override // java.lang.Runnable
            public final void run() {
                FatFileSystem.m62349a(onFatFsOpResultListener, jM62370d);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m62349a(OnFatFsOpResultListener onFatFsOpResultListener, long j10) {
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(Long.valueOf(j10));
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62358a(String str, final OnFatFsOpResultListener onFatFsOpResultListener) {
        final byte[] fileHead = getFileHead(str);
        if (onFatFsOpResultListener != null) {
            this.f64802e.post(new Runnable() { // from class: yh.l
                @Override // java.lang.Runnable
                public final void run() {
                    onFatFsOpResultListener.onResult(fileHead);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62355a(final float f10) {
        this.f64802e.post(new Runnable() { // from class: yh.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f101566a.m62363b(f10);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m62354a() {
        this.f64802e.post(new Runnable() { // from class: yh.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f101593a.m62372e();
            }
        });
        JL_Log.m62984d(f64796u, "callbackInitOk", "" + this.f64814q);
        if (this.f64814q != null) {
            m62364b(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62356a(final int i10) {
        JL_Log.m62987e(f64796u, "callbackInitFailed", RcspUtil.formatString("code : %d(0x%X), %s", Integer.valueOf(i10), Integer.valueOf(i10), this.f64814q));
        if (this.f64814q != null) {
            m62364b(i10);
        }
        this.f64802e.post(new Runnable() { // from class: yh.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f101588a.m62373e(i10);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m62359a(boolean z10) {
        this.f64798a = z10;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<FatFile> m62353a(ArrayList<FatFile> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList<FatFile> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            FatFile fatFile = arrayList.get(i10);
            i10++;
            FatFile fatFile2 = fatFile;
            if (!isIgnoreFile(fatFile2.getName())) {
                arrayList2.add(fatFile2);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62361a(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }
}
