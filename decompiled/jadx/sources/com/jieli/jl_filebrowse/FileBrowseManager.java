package com.jieli.jl_filebrowse;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_filebrowse.bean.File;
import com.jieli.jl_filebrowse.bean.FileChangeInfo;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.PathData;
import com.jieli.jl_filebrowse.bean.RegFile;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.DeleteCallback;
import com.jieli.jl_filebrowse.interfaces.FileBrowseOperator;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_filebrowse.interfaces.LrcDecoder;
import com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback;
import com.jieli.jl_filebrowse.interfaces.OperatCallback;
import com.jieli.jl_filebrowse.interfaces.lrc.LrcReadObserver;
import com.jieli.jl_filebrowse.interfaces.lrc.LrcReadOperator;
import com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback;
import com.jieli.jl_filebrowse.tool.FileObserverHelper;
import com.jieli.jl_filebrowse.tool.LrcReadObserverHelper;
import com.jieli.jl_rcsp.impl.OnFileBrowseCallbackImpl;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.tool.filebrowse.FileBrowseOperatorImpl;
import com.jieli.jl_rcsp.tool.filebrowse.LrcReadOperatorImpl;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FileBrowseManager implements OnFileBrowseCallback, OnLrcCallback {
    public static int MAX_FOLDER_LEVEL = 8;
    public static long WAITING_CMD_TIMEOUT = 20000;

    /* JADX INFO: renamed from: v */
    public static final String f64826v = "FileBrowseManager";

    /* JADX INFO: renamed from: w */
    public static final int f64827w = 4112;

    /* JADX INFO: renamed from: x */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile FileBrowseManager f64828x = null;

    /* JADX INFO: renamed from: y */
    public static final int f64829y = 3072;

    /* JADX INFO: renamed from: z */
    public static String f64830z;

    /* JADX INFO: renamed from: a */
    public FileBrowseOperator f64831a;

    /* JADX INFO: renamed from: b */
    public LrcReadOperator f64832b;

    /* JADX INFO: renamed from: c */
    public final FileObserverHelper f64833c;

    /* JADX INFO: renamed from: d */
    public final LrcReadObserverHelper f64834d;

    /* JADX INFO: renamed from: i */
    public volatile RcspOpImpl f64839i;

    /* JADX INFO: renamed from: k */
    public volatile SDCardBean f64841k;

    /* JADX INFO: renamed from: l */
    public volatile PathData f64842l;

    /* JADX INFO: renamed from: m */
    public Context f64843m;

    /* JADX INFO: renamed from: o */
    public OnRcspCallback f64845o;

    /* JADX INFO: renamed from: p */
    public final Handler f64846p;

    /* JADX INFO: renamed from: q */
    public byte[] f64847q;

    /* JADX INFO: renamed from: r */
    public int f64848r;

    /* JADX INFO: renamed from: s */
    public FileStruct f64849s;

    /* JADX INFO: renamed from: t */
    public LrcDecoder f64850t;

    /* JADX INFO: renamed from: u */
    public boolean f64851u;

    /* JADX INFO: renamed from: e */
    public final Map<String, Folder> f64835e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final ByteArrayOutputStream f64836f = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: g */
    public final List<SDCardBean> f64837g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public int f64838h = 10;

    /* JADX INFO: renamed from: j */
    public volatile boolean f64840j = false;

    /* JADX INFO: renamed from: n */
    public volatile boolean f64844n = false;

    public FileBrowseManager() {
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message == null) {
                    return false;
                }
                if (message.what == 4112) {
                    int i10 = message.arg1;
                    JL_Log.m62990i(FileBrowseManager.f64826v, "MSG_WAITING_FOR_DATA_TIMEOUT", "type = " + i10 + ", " + FileBrowseManager.this.f64841k);
                    FileBrowseManager fileBrowseManager = FileBrowseManager.this;
                    if (i10 == 1) {
                        fileBrowseManager.m62409c();
                        FileBrowseManager.this.f64833c.OnFlayCallback(false);
                    } else {
                        fileBrowseManager.onFileReadFailed(4099);
                    }
                }
                return true;
            }
        });
        this.f64846p = handler;
        this.f64848r = 0;
        this.f64851u = true;
        this.f64833c = new FileObserverHelper(handler);
        this.f64834d = new LrcReadObserverHelper(handler);
    }

    public static FileBrowseManager getInstance() {
        if (f64828x == null) {
            synchronized (FileBrowseManager.class) {
                f64828x = new FileBrowseManager();
            }
        }
        return f64828x;
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void OnFlayCallback(boolean z10) {
        JL_Log.m62984d(f64826v, "OnFlayCallback", "isSuccess : " + z10);
        m62409c();
        this.f64833c.OnFlayCallback(z10);
    }

    /* JADX INFO: renamed from: a */
    public final List<FileStruct> m62398a(Folder folder, int i10) {
        Folder currentReadFile;
        SDCardBean onlineStorage = getOnlineStorage(folder);
        if (onlineStorage != null && (currentReadFile = getCurrentReadFile(onlineStorage)) != null) {
            int childCount = currentReadFile.getChildCount();
            boolean zIsLoadFinished = currentReadFile.isLoadFinished(false);
            JL_Log.m62984d(f64826v, "readCacheFiles", childCount + ", offset = " + i10 + ", isLoadFinished = " + zIsLoadFinished);
            if (zIsLoadFinished && childCount >= i10) {
                int i11 = i10 - 1;
                return currentReadFile.getChildFileStructs().subList(i11, childCount + i11);
            }
            if (childCount < (this.f64838h + i10) - 1) {
                return new ArrayList();
            }
            int i12 = i10 - 1;
            return currentReadFile.getChildFileStructs().subList(i12, this.f64838h + i12);
        }
        return new ArrayList();
    }

    public void addFileObserver(FileObserver fileObserver) {
        this.f64833c.registerCallback(fileObserver);
    }

    public void addLrcReadObserver(LrcReadObserver lrcReadObserver) {
        this.f64834d.registerCallback(lrcReadObserver);
    }

    public int appenBrowse(FileStruct fileStruct, SDCardBean sDCardBean) {
        int iListFiles = 4097;
        if (fileStruct != null && sDCardBean != null) {
            if (m62408b(sDCardBean)) {
                return 16384;
            }
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                JL_Log.m62994w(f64826v, "appenBrowse", "No file found. " + fileStruct);
                return 16387;
            }
            File childFile = currentReadFile.getChildFile(fileStruct.getCluster());
            if (childFile == null) {
                childFile = new Folder(currentReadFile, fileStruct);
            }
            if (childFile.isFile()) {
                JL_Log.m62994w(f64826v, "appenBrowse", "Target is not folder. " + fileStruct);
                return 4097;
            }
            Folder folder = (Folder) childFile;
            if (folder.getLevel() > MAX_FOLDER_LEVEL) {
                JL_Log.m62994w(f64826v, "appenBrowse", "Folders are too deep. limit level = " + MAX_FOLDER_LEVEL);
                return 16388;
            }
            if (isReading()) {
                JL_Log.m62994w(f64826v, "appenBrowse", "Reading file data.");
                return 16385;
            }
            String str = f64826v;
            JL_Log.m62984d(str, "appenBrowse", "" + folder);
            this.f64835e.put(m62397a(sDCardBean), folder);
            iListFiles = listFiles(folder, 1);
            if (iListFiles != 0) {
                this.f64835e.put(m62397a(sDCardBean), currentReadFile);
                JL_Log.m62990i(str, "appenBrowse", "result = " + iListFiles + ", target = " + folder + ",\n cacheFolder = " + currentReadFile);
            }
        }
        return iListFiles;
    }

    /* JADX INFO: renamed from: b */
    public final void m62407b(final PathData pathData, final SDCardBean sDCardBean) {
        if (pathData == null || sDCardBean == null) {
            return;
        }
        this.f64841k = sDCardBean;
        this.f64842l = pathData;
        JL_Log.m62984d(f64826v, "sendPathDataToDevice", pathData + ",\n" + sDCardBean);
        this.f64831a.sendPathDataCmd(pathData, FileBrowseUtil.coverPathDataToCmd(pathData), new OperatCallback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.4
            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onError(int i10) {
                JL_Log.m62984d(FileBrowseManager.f64826v, "sendPathDataToDevice", "onError :: code = " + i10 + ", data = " + pathData + ", " + sDCardBean);
                byte type = pathData.getType();
                FileBrowseManager fileBrowseManager = FileBrowseManager.this;
                if (type == 0) {
                    fileBrowseManager.onFileReadFailed(i10);
                } else {
                    fileBrowseManager.OnFlayCallback(false);
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.m62406b(pathData.getType());
                if (pathData.getType() != 0) {
                    JL_Log.m62984d(FileBrowseManager.f64826v, "sendPathDataToDevice", "Ready to play music.");
                } else {
                    JL_Log.m62984d(FileBrowseManager.f64826v, "sendPathDataToDevice", "Ready to receive file data.");
                    FileBrowseManager.this.onFileReadStart();
                }
            }
        });
    }

    public int backBrowse(SDCardBean sDCardBean, boolean z10) {
        if (sDCardBean == null) {
            return 4097;
        }
        if (m62408b(sDCardBean)) {
            return 16384;
        }
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        if (currentReadFile == null) {
            return 16387;
        }
        if (isReading()) {
            JL_Log.m62994w(f64826v, "backBrowse", "Reading file data.");
            return 16385;
        }
        Folder parent = currentReadFile.getParent();
        if (parent == null) {
            parent = currentReadFile;
        }
        String str = f64826v;
        JL_Log.m62984d(str, "backBrowse", "" + parent);
        this.f64835e.put(m62397a(sDCardBean), parent);
        int iListFiles = listFiles(parent, 1, z10);
        if (iListFiles != 0) {
            this.f64835e.put(m62397a(sDCardBean), currentReadFile);
            JL_Log.m62984d(str, "backBrowse", "result = " + iListFiles + ", target = " + parent + ",\n currentFolder = " + currentReadFile);
        }
        return iListFiles;
    }

    /* JADX INFO: renamed from: c */
    public final void m62409c() {
        m62403a(false);
        this.f64836f.reset();
        m62405b();
        this.f64846p.removeCallbacksAndMessages(null);
        this.f64841k = null;
        this.f64842l = null;
    }

    public void cleanCache(BluetoothDevice bluetoothDevice) {
        Folder value;
        if (bluetoothDevice == null) {
            return;
        }
        JL_Log.m62990i(f64826v, "cleanCache", "device : " + bluetoothDevice);
        for (Map.Entry<String, Folder> entry : this.f64835e.entrySet()) {
            if (entry.getKey().endsWith(bluetoothDevice.getAddress()) && (value = entry.getValue()) != null) {
                entry.setValue(m62392a(value));
            }
        }
    }

    public int deleteFile(SDCardBean sDCardBean, List<FileStruct> list, boolean z10, DeleteCallback deleteCallback) {
        if (sDCardBean == null || list == null || list.isEmpty()) {
            return 4097;
        }
        if (m62408b(sDCardBean)) {
            return 16384;
        }
        if (isReading()) {
            return 16385;
        }
        return m62391a(sDCardBean, new ArrayList(list), z10, deleteCallback);
    }

    public int formatDevice(final SDCardBean sDCardBean, final OperatCallback operatCallback) {
        if (sDCardBean == null) {
            return 4097;
        }
        if (m62408b(sDCardBean)) {
            return 16384;
        }
        if (isReading()) {
            return 16385;
        }
        m62403a(true);
        this.f64831a.formatDevice(sDCardBean.getDevHandler(), new OperatCallback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.2
            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onError(int i10) {
                FileBrowseManager.this.m62409c();
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(i10);
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.cleanCache(sDCardBean);
                FileBrowseManager.this.m62409c();
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onSuccess();
                }
            }
        });
        return 0;
    }

    public List<FileStruct> getCurrentFileStructs(SDCardBean sDCardBean) {
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        return currentReadFile == null ? new ArrayList() : currentReadFile.getChildFileStructs();
    }

    public Folder getCurrentReadFile(SDCardBean sDCardBean) {
        if (m62408b(sDCardBean)) {
            return null;
        }
        return this.f64835e.get(m62397a(sDCardBean));
    }

    public List<SDCardBean> getOnlineDev() {
        ArrayList arrayList = new ArrayList();
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (sDCardBean.isOnline()) {
                arrayList.add(sDCardBean);
            }
        }
        return arrayList;
    }

    public SDCardBean getOnlineStorage(FileStruct fileStruct) {
        if (fileStruct == null) {
            return null;
        }
        return m62394a(fileStruct.getDevIndex());
    }

    public int getPageSize() {
        return this.f64838h;
    }

    public List<SDCardBean> getSdCardBeans() {
        return new ArrayList(this.f64837g);
    }

    public void init(RcspOpImpl rcspOpImpl) {
        if (this.f64844n) {
            C3552j.m15396a("It cannot be initialize morn than once!");
            return;
        }
        this.f64839i = rcspOpImpl;
        setLrcReadOperator(new LrcReadOperatorImpl(rcspOpImpl));
        setFileBrowseOperator(new FileBrowseOperatorImpl(rcspOpImpl));
        OnFileBrowseCallbackImpl onFileBrowseCallbackImpl = new OnFileBrowseCallbackImpl(rcspOpImpl, this, this);
        this.f64845o = onFileBrowseCallbackImpl;
        rcspOpImpl.registerOnRcspCallback(onFileBrowseCallbackImpl);
        this.f64844n = true;
    }

    public boolean isInit() {
        return this.f64844n;
    }

    public boolean isOnline(int i10) {
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (sDCardBean.getIndex() == i10) {
                return sDCardBean.isOnline();
            }
        }
        return false;
    }

    public boolean isOpenLrcCache() {
        return this.f64851u;
    }

    public boolean isReading() {
        return this.f64840j;
    }

    public int listFiles(Folder folder, int i10, boolean z10) {
        if (folder == null) {
            return 4097;
        }
        SDCardBean onlineStorage = getOnlineStorage(folder);
        if (onlineStorage == null || m62408b(onlineStorage)) {
            JL_Log.m62994w(f64826v, "listFiles", RcspUtil.formatString("Storage[%s] is offline.", onlineStorage));
            return 16384;
        }
        if (onlineStorage.getDevice() == null) {
            JL_Log.m62994w(f64826v, "listFiles", "Wrong parameters.");
            return 4097;
        }
        if (isReading()) {
            JL_Log.m62994w(f64826v, "listFiles", "Reading file data.");
            return 16385;
        }
        final List<FileStruct> listM62398a = m62398a(folder, i10);
        int size = listM62398a.size();
        String str = f64826v;
        JL_Log.m62984d(str, "listFiles", folder + ", offset = " + i10 + ", cacheFiles size = " + size);
        if (size > 0) {
            if (z10) {
                JL_Log.m62984d(str, "listFiles", "callback cache file list.");
                final boolean zM62404a = m62404a(folder, listM62398a.get(size - 1));
                this.f64846p.postDelayed(new Runnable() { // from class: com.jieli.jl_filebrowse.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f64874a.m62402a(listM62398a, zM62404a);
                    }
                }, 300L);
            }
            return 0;
        }
        PathData pathDataConvertPathData = folder.convertPathData(onlineStorage, (short) i10, this.f64838h);
        if (pathDataConvertPathData == null) {
            JL_Log.m62994w(str, "listFiles", "File is not in storage.");
            return 16390;
        }
        m62403a(true);
        m62407b(pathDataConvertPathData, onlineStorage);
        return 0;
    }

    public int loadMore(SDCardBean sDCardBean) {
        if (m62408b(sDCardBean)) {
            return 16384;
        }
        Folder currentReadFile = getCurrentReadFile(sDCardBean);
        if (currentReadFile == null) {
            return 16387;
        }
        if (currentReadFile.isLoadFinished(false)) {
            return 16386;
        }
        int childCount = currentReadFile.getChildCount() + 1;
        JL_Log.m62984d(f64826v, "loadMore", currentReadFile + ", offset = " + childCount);
        return listFiles(currentReadFile, childCount);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onBluetoothConnectionChange(BluetoothDevice bluetoothDevice, int i10) {
        if (bluetoothDevice == null) {
            return;
        }
        JL_Log.m62990i(f64826v, "onBluetoothConnectionChange", "device : " + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", status : " + i10);
        if (i10 == 0) {
            if (isReading()) {
                onFileReadFailed(8192);
            }
            cleanCache(bluetoothDevice);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileDataReceive(byte[] bArr) {
        if (isReading()) {
            try {
                String str = f64826v;
                StringBuilder sb2 = new StringBuilder("data size = ");
                sb2.append(bArr == null ? 0 : bArr.length);
                JL_Log.m62984d(str, "onFileDataReceive", sb2.toString());
                m62406b(0);
                this.f64836f.write(bArr);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadFailed(int i10) {
        if (isReading()) {
            final PathData pathData = this.f64842l;
            final SDCardBean sDCardBean = this.f64841k;
            JL_Log.m62990i(f64826v, "onFileReadFailed", "reason : " + i10 + "+ " + pathData);
            if (i10 == 3 && pathData != null && pathData.getRepeatTimes() > 0) {
                this.f64846p.postDelayed(new Runnable() { // from class: com.jieli.jl_filebrowse.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f64871a.m62400a(pathData, sDCardBean);
                    }
                }, 500L);
            } else {
                m62409c();
                this.f64833c.onFileReadFailed(i10);
            }
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStart() {
        this.f64833c.onFileReadStart();
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStop(boolean z10) {
        if (isReading()) {
            SDCardBean sDCardBean = this.f64841k;
            PathData pathData = this.f64842l;
            byte[] byteArray = this.f64836f.toByteArray();
            String str = f64826v;
            JL_Log.m62984d(str, "onFileReadStop", "isEnd = " + z10 + ", storage = " + sDCardBean + ", data size = " + byteArray.length);
            List<FileStruct> dataHasPacket = this.f64831a.dataHasPacket() ? FileBrowseUtil.parseDataHasPacket(byteArray) : FileBrowseUtil.parseData(byteArray);
            this.f64836f.reset();
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                JL_Log.m62987e(str, "onFileReadStop", "not found read folder. " + sDCardBean);
                onFileReadFailed(16387);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (FileStruct fileStruct : dataHasPacket) {
                if (fileStruct != null) {
                    JL_Log.m62984d(f64826v, "onFileReadStop", "" + fileStruct);
                    arrayList.add(fileStruct.isFile() ? new RegFile(currentReadFile, fileStruct) : new Folder(currentReadFile, fileStruct));
                }
            }
            if (!arrayList.isEmpty() && arrayList.get(0).getDevIndex() != currentReadFile.getDevIndex()) {
                JL_Log.m62994w(f64826v, "onFileReadStop", "File data does not match.");
                m62407b(pathData, sDCardBean);
                return;
            }
            if (!z10 && dataHasPacket.isEmpty()) {
                z10 = true;
            }
            currentReadFile.addChild(arrayList);
            currentReadFile.setLoadFinished(z10);
            m62409c();
            this.f64833c.onFileReceiver(dataHasPacket);
            this.f64833c.onFileReadStop(z10);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileStructureChange(FileChangeInfo fileChangeInfo) {
        List<SDCardBean> onlineDev;
        SDCardBean next;
        Folder currentReadFile;
        Folder parent;
        if (fileChangeInfo == null || (onlineDev = getOnlineDev()) == null || onlineDev.isEmpty()) {
            return;
        }
        Iterator<SDCardBean> it = onlineDev.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getDevHandler() != fileChangeInfo.getDevHandle());
        if (next == null || next.getDevHandler() != fileChangeInfo.getDevHandle() || (currentReadFile = getCurrentReadFile(next)) == null) {
            return;
        }
        do {
            parent = currentReadFile.getParent();
            if (parent != null) {
                currentReadFile = parent;
            }
        } while (parent != null);
        String str = f64826v;
        JL_Log.m62984d(str, "onFileStructureChange", currentReadFile + ",\n " + fileChangeInfo);
        Folder folderM62393a = m62393a(currentReadFile, fileChangeInfo.getFilePath());
        JL_Log.m62984d(str, "onFileStructureChange", "op = " + fileChangeInfo.getOp() + ", targetFolder = " + folderM62393a);
        if (folderM62393a == null) {
            return;
        }
        int op2 = fileChangeInfo.getOp();
        if (op2 == 1) {
            folderM62393a.removeChild(fileChangeInfo.getCluster());
        } else {
            if (op2 != 2) {
                return;
            }
            folderM62393a.setLoadFinished(false);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcDataReceive(byte[] bArr) throws Throwable {
        byte[] bArr2 = this.f64847q;
        if (bArr2 != null) {
            int i10 = this.f64848r;
            if (bArr.length + i10 > bArr2.length) {
                byte[] bArr3 = new byte[bArr2.length * 2];
                System.arraycopy(bArr2, 0, bArr3, 0, i10);
                this.f64847q = bArr3;
            }
            String str = f64826v;
            StringBuilder sb2 = new StringBuilder("lrcBuffer ---> ");
            byte[] bArr4 = this.f64847q;
            sb2.append(CHexConver.byte2HexStr(bArr4, bArr4.length));
            JL_Log.m62984d(str, "onLrcDataReceive", sb2.toString());
            System.arraycopy(bArr, 3, this.f64847q, this.f64848r, bArr.length - 3);
            this.f64848r += bArr.length - 3;
            if ((bArr[0] & 255) == 255) {
                onLrcReadStop();
            }
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadFailed(int i10) {
        JL_Log.m62984d(f64826v, "onLrcReadFailed", "reason : " + i10);
        this.f64848r = 0;
        this.f64847q = null;
        this.f64834d.onLrcReadFailed(i10);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStart() {
        this.f64848r = 0;
        this.f64847q = new byte[f64829y];
        this.f64834d.onLrcReadStart();
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStop() throws Throwable {
        int i10;
        String str;
        Throwable th2;
        FileOutputStream fileOutputStream;
        byte[] bArr = this.f64847q;
        if (bArr == null || (i10 = this.f64848r) < 5) {
            onLrcReadFailed(-1);
            return;
        }
        byte[] bytes = new byte[i10];
        System.arraycopy(bArr, 0, bytes, 0, i10);
        LrcDecoder lrcDecoder = this.f64850t;
        if (lrcDecoder != null) {
            bytes = lrcDecoder.decode(bytes);
        }
        byte b10 = bytes[0];
        if (b10 == -1) {
            str = "utf_16le";
        } else if (b10 == -2 && bytes[1] == -1) {
            str = "utf_16be";
        } else {
            str = (b10 == -17 && bytes[1] == -69 && bytes[2] == -65) ? DataUtil.UTF8 : "gbk";
        }
        try {
            bytes = new String(bytes, str).getBytes(StandardCharsets.UTF_8);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        try {
            fileOutputStream = new FileOutputStream(m62396a(this.f64843m, this.f64849s));
            try {
                try {
                    fileOutputStream.write(bytes);
                    this.f64848r = 0;
                    this.f64847q = null;
                    try {
                        fileOutputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    m62401a(m62396a(this.f64843m, this.f64849s));
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    onLrcReadFailed(16389);
                    this.f64848r = 0;
                    this.f64847q = null;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                this.f64848r = 0;
                this.f64847q = null;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (Exception e15) {
            e = e15;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th2 = th4;
            fileOutputStream = null;
            this.f64848r = 0;
            this.f64847q = null;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th2;
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onSdCardChange(List<SDCardBean> list) {
        SDCardBean sDCardBean = this.f64841k;
        this.f64837g.clear();
        this.f64837g.addAll(list);
        for (SDCardBean sDCardBean2 : list) {
            if (!sDCardBean2.isOnline()) {
                cleanCache(sDCardBean2);
                if (sDCardBean2.equals(sDCardBean)) {
                    this.f64846p.removeCallbacksAndMessages(null);
                    if (isReading()) {
                        onFileReadFailed(16384);
                    }
                }
            } else if (getCurrentReadFile(sDCardBean2) == null) {
                this.f64835e.put(m62397a(sDCardBean2), File.createRootFolder(sDCardBean2.getIndex()));
            }
        }
        this.f64833c.onSdCardStatusChange(getOnlineDev());
    }

    public int playFile(RegFile regFile) {
        if (regFile == null) {
            return 4097;
        }
        SDCardBean onlineStorage = getOnlineStorage(regFile);
        if (onlineStorage == null || m62408b(onlineStorage)) {
            return 16384;
        }
        if (isReading()) {
            return 16385;
        }
        JL_Log.m62984d(f64826v, "playFile", "" + regFile);
        m62403a(true);
        m62407b(regFile.convertPathData(onlineStorage, (short) 1, this.f64838h), onlineStorage);
        return 0;
    }

    public void release() {
        JL_Log.m62990i(f64826v, "release", "");
        this.f64844n = false;
        if (this.f64839i != null) {
            this.f64839i.unregisterOnRcspCallback(this.f64845o);
        }
        m62409c();
        cleanCache();
        this.f64833c.release();
        this.f64834d.release();
        this.f64835e.clear();
        f64828x = null;
    }

    public void removeFileObserver(FileObserver fileObserver) {
        this.f64833c.unregisterCallback(fileObserver);
    }

    public void removeLrcReadObserver(LrcReadObserver lrcReadObserver) {
        this.f64834d.unregisterCallback(lrcReadObserver);
    }

    public void setFileBrowseOperator(FileBrowseOperator fileBrowseOperator) {
        this.f64831a = fileBrowseOperator;
    }

    public void setLrcDecoder(LrcDecoder lrcDecoder) {
        this.f64850t = lrcDecoder;
    }

    public void setLrcReadOperator(LrcReadOperator lrcReadOperator) {
        this.f64832b = lrcReadOperator;
    }

    public void setOpenLrcCache(boolean z10) {
        this.f64851u = z10;
    }

    public void setPageSize(int i10) {
        this.f64838h = i10;
    }

    public void startLrcRead(Context context, FileStruct fileStruct) {
        if (this.f64832b != null) {
            java.io.File file = new java.io.File(m62396a(context, fileStruct));
            JL_Log.m62984d(f64826v, "startLrcRead", "path : " + file.getPath());
            if (file.exists()) {
                if (isOpenLrcCache()) {
                    m62401a(file.getPath());
                    return;
                }
                file.delete();
            }
            this.f64843m = context;
            this.f64849s = fileStruct;
            this.f64832b.startLrcRead(new OperatCallback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.5
                @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
                public void onError(int i10) {
                    FileBrowseManager.this.onLrcReadFailed(i10);
                }

                @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
                public void onSuccess() {
                    FileBrowseManager.this.onLrcReadStart();
                }
            });
        }
    }

    public int deleteFile(SDCardBean sDCardBean, List<FileStruct> list, DeleteCallback deleteCallback) {
        return deleteFile(sDCardBean, list, true, deleteCallback);
    }

    public int deleteFile(List<FileStruct> list, boolean z10, DeleteCallback deleteCallback) {
        if (list == null || list.isEmpty()) {
            return 4097;
        }
        return deleteFile(getOnlineStorage(list.get(0)), new ArrayList(list), z10, deleteCallback);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m62408b(SDCardBean sDCardBean) {
        if (sDCardBean == null) {
            return true;
        }
        return !isOnline(sDCardBean.getIndex());
    }

    /* JADX INFO: renamed from: b */
    public final void m62406b(int i10) {
        m62405b();
        Handler handler = this.f64846p;
        handler.sendMessageDelayed(handler.obtainMessage(4112, i10, 0), WAITING_CMD_TIMEOUT);
    }

    /* JADX INFO: renamed from: b */
    public final void m62405b() {
        this.f64846p.removeMessages(4112);
    }

    public int playFile(FileStruct fileStruct, SDCardBean sDCardBean) {
        if (fileStruct != null && sDCardBean != null) {
            if (m62408b(sDCardBean)) {
                return 16384;
            }
            Folder currentReadFile = getCurrentReadFile(sDCardBean);
            if (currentReadFile == null) {
                return 16387;
            }
            File childFile = currentReadFile.getChildFile(fileStruct.getCluster());
            if (childFile != null && !childFile.isFolder()) {
                return playFile((RegFile) childFile);
            }
        }
        return 4097;
    }

    public void cleanCache() {
        JL_Log.m62990i(f64826v, "cleanCache", "clear all");
        Iterator<SDCardBean> it = this.f64837g.iterator();
        while (it.hasNext()) {
            cleanCache(it.next());
        }
        this.f64837g.clear();
    }

    public void cleanCache(SDCardBean sDCardBean) {
        String strM62397a;
        Folder folder;
        if (sDCardBean == null || (folder = this.f64835e.get((strM62397a = m62397a(sDCardBean)))) == null) {
            return;
        }
        JL_Log.m62990i(f64826v, "cleanCache", sDCardBean + ",\n " + folder);
        this.f64835e.put(strM62397a, m62392a(folder));
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62402a(List list, boolean z10) {
        this.f64833c.onFileReceiver(list);
        this.f64833c.onFileReadStop(z10);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62400a(PathData pathData, SDCardBean sDCardBean) {
        pathData.setRepeatTimes(pathData.getRepeatTimes() - 1);
        m62407b(pathData, sDCardBean);
    }

    /* JADX INFO: renamed from: a */
    public final void m62403a(boolean z10) {
        this.f64840j = z10;
    }

    /* JADX INFO: renamed from: a */
    public final SDCardBean m62394a(int i10) {
        for (SDCardBean sDCardBean : getSdCardBeans()) {
            if (i10 == sDCardBean.getIndex() && sDCardBean.isOnline()) {
                return sDCardBean;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m62391a(final SDCardBean sDCardBean, final List<FileStruct> list, final boolean z10, final DeleteCallback deleteCallback) {
        if (sDCardBean == null || list == null) {
            return 4097;
        }
        if (list.isEmpty()) {
            return 0;
        }
        boolean z11 = list.size() == 1;
        final FileStruct fileStructRemove = list.remove(list.size() - 1);
        m62403a(true);
        final boolean z12 = z11;
        this.f64831a.deleteFile(sDCardBean.getDevHandler(), fileStructRemove.isFile() ? (byte) 1 : (byte) 0, fileStructRemove.getCluster(), z11, z10, new OperatCallback() { // from class: com.jieli.jl_filebrowse.FileBrowseManager.3
            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onError(int i10) {
                FileBrowseManager.this.m62409c();
                DeleteCallback deleteCallback2 = deleteCallback;
                if (deleteCallback2 != null) {
                    deleteCallback2.onError(i10, fileStructRemove);
                }
                if (!z12) {
                    FileBrowseManager.this.m62391a(sDCardBean, list, z10, deleteCallback);
                    return;
                }
                DeleteCallback deleteCallback3 = deleteCallback;
                if (deleteCallback3 != null) {
                    deleteCallback3.onFinish();
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.OperatCallback
            public void onSuccess() {
                FileBrowseManager.this.m62399a(fileStructRemove);
                FileBrowseManager.this.m62409c();
                DeleteCallback deleteCallback2 = deleteCallback;
                if (deleteCallback2 != null) {
                    deleteCallback2.onSuccess(fileStructRemove);
                }
                if (!z12) {
                    FileBrowseManager.this.m62391a(sDCardBean, list, z10, deleteCallback);
                    return;
                }
                DeleteCallback deleteCallback3 = deleteCallback;
                if (deleteCallback3 != null) {
                    deleteCallback3.onFinish();
                }
            }
        });
        return 0;
    }

    public int backBrowse(SDCardBean sDCardBean) {
        return backBrowse(sDCardBean, true);
    }

    /* JADX INFO: renamed from: a */
    public final String m62397a(SDCardBean sDCardBean) {
        if (sDCardBean == null) {
            return "";
        }
        BluetoothDevice device = sDCardBean.getDevice();
        if (device == null) {
            return String.valueOf(sDCardBean.getIndex());
        }
        return sDCardBean.getIndex() + "-" + device.getAddress();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m62404a(Folder folder, FileStruct fileStruct) {
        SDCardBean onlineStorage;
        Folder currentReadFile;
        if (folder == null || fileStruct == null || (onlineStorage = getOnlineStorage(folder)) == null || (currentReadFile = getCurrentReadFile(onlineStorage)) == null) {
            return false;
        }
        return currentReadFile.isEndElement(fileStruct);
    }

    /* JADX INFO: renamed from: a */
    public final void m62399a(FileStruct fileStruct) {
        SDCardBean sDCardBeanM62394a;
        Folder currentReadFile;
        if (fileStruct == null || (sDCardBeanM62394a = m62394a(fileStruct.getDevIndex())) == null || (currentReadFile = getCurrentReadFile(sDCardBeanM62394a)) == null) {
            return;
        }
        for (currentReadFile = getCurrentReadFile(sDCardBeanM62394a); currentReadFile != null && !currentReadFile.removeChild(fileStruct.getCluster()); currentReadFile = currentReadFile.getParent()) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final Folder m62392a(Folder folder) {
        if (folder == null) {
            return null;
        }
        folder.clean();
        Folder parent = folder.getParent();
        while (true) {
            Folder folder2 = parent;
            Folder folder3 = folder;
            folder = folder2;
            if (folder != null) {
                folder.clean();
                parent = folder.getParent();
            } else {
                folder3.clean();
                return folder3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final Folder m62393a(Folder folder, String str) {
        if (folder == null || str == null || str.isEmpty()) {
            return null;
        }
        String str2 = java.io.File.separator;
        int iLastIndexOf = str.lastIndexOf(str2);
        if (iLastIndexOf != -1 && !str2.equals(str)) {
            int i10 = 0;
            String strSubstring = str.substring(0, iLastIndexOf);
            String[] strArrSplit = strSubstring.split(str2);
            if (strArrSplit.length == 0) {
                strArrSplit = new String[]{strSubstring};
            }
            int length = strArrSplit.length;
            while (i10 < length) {
                Folder folderFindFolderByName = folder.findFolderByName(strArrSplit[i10]);
                if (folderFindFolderByName == null) {
                    break;
                }
                i10++;
                folder = folderFindFolderByName;
            }
        }
        return folder;
    }

    /* JADX INFO: renamed from: a */
    public final void m62401a(String str) {
        this.f64834d.onLrcReadStop(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m62396a(Context context, FileStruct fileStruct) {
        if (fileStruct == null) {
            return "lrc_Default";
        }
        return m62395a(context) + java.io.File.separator + fileStruct.getName() + fileStruct.getCluster();
    }

    /* JADX INFO: renamed from: a */
    public final String m62395a(Context context) {
        if (context == null) {
            return "";
        }
        if (TextUtils.isEmpty(f64830z)) {
            String path = context.getFilesDir().getPath();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(path);
            String str = java.io.File.separator;
            sb2.append(str);
            sb2.append(context.getPackageName());
            sb2.append(str);
            sb2.append("lrcCache");
            f64830z = sb2.toString();
        }
        java.io.File file = new java.io.File(f64830z);
        if (!file.exists() && !file.mkdirs()) {
            JL_Log.m62994w(f64826v, "getLrcCachePath", "can not create lrc cache path");
            return "";
        }
        return file.getPath();
    }

    public int listFiles(Folder folder, int i10) {
        return listFiles(folder, i10, true);
    }

    public int appenBrowse(Folder folder) {
        if (folder == null) {
            return 4097;
        }
        SDCardBean sDCardBeanM62394a = m62394a(folder.getDevIndex());
        if (sDCardBeanM62394a == null || m62408b(sDCardBeanM62394a)) {
            return 16384;
        }
        return appenBrowse(folder.getFileStruct(), sDCardBeanM62394a);
    }
}
