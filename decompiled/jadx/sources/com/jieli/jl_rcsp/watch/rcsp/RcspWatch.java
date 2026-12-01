package com.jieli.jl_rcsp.watch.rcsp;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.gson.GsonBuilder;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.model.FileExtMsg;
import com.jieli.jl_fatfs.tool.PackResFormat;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.DeleteCallback;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.NetworkOpImpl;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.impl.SettingFunctionImpl;
import com.jieli.jl_rcsp.impl.WatchOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.IWatchManager;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.WatchConfigure;
import com.jieli.jl_rcsp.model.WatchFileContent;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CmdError;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.command.setting.PublicSettingsCmd;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.settings.p258v0.DialExpandInfo;
import com.jieli.jl_rcsp.model.device.settings.p258v0.NetworkInfo;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.model.response.flash.GetFlashFileInfoResponse;
import com.jieli.jl_rcsp.model.response.flash.GetFlashFreeSpaceResponse;
import com.jieli.jl_rcsp.task.GetFileByClusterTask;
import com.jieli.jl_rcsp.task.GetFileTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.UpdateResourceTask;
import com.jieli.jl_rcsp.tool.WatchCallbackManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.jieli.jl_rcsp.watch.WatchBase;
import com.jieli.jl_rcsp.watch.WatchProgressHandler;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class RcspWatch extends WatchBase implements IWatchManager, TaskListener {

    /* JADX INFO: renamed from: q */
    public static final int f65748q = 4114;

    /* JADX INFO: renamed from: f */
    public OnFatFileProgressListener f65749f;

    /* JADX INFO: renamed from: g */
    public OnWatchOpCallback<byte[]> f65750g;

    /* JADX INFO: renamed from: h */
    public PackResFormat f65751h;

    /* JADX INFO: renamed from: i */
    public ITask f65752i;

    /* JADX INFO: renamed from: j */
    public UpdateResourceTask f65753j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f65754k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f65755l;

    /* JADX INFO: renamed from: m */
    public volatile boolean f65756m;

    /* JADX INFO: renamed from: n */
    public ExecutorService f65757n;

    /* JADX INFO: renamed from: o */
    public final Handler f65758o;

    /* JADX INFO: renamed from: p */
    public final FileObserver f65759p;

    /* JADX INFO: renamed from: com.jieli.jl_rcsp.watch.rcsp.RcspWatch$1 */
    public class C113341 implements OnWatchOpCallback<ArrayList<FatFile>> {

        /* JADX INFO: renamed from: a */
        public int f65760a;

        public C113341() {
        }

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void m63139a() {
            RcspWatch.this.listWatchList(this);
        }

        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onFailed(BaseError baseError) {
            int i10;
            RcspWatch.this.f65756m = false;
            if (baseError.getSubCode() != 16385 || (i10 = this.f65760a) >= 2) {
                JL_Log.m62987e(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH#listWatchList", "onFailed ---> " + baseError);
                this.f65760a = 0;
                RcspWatch.this.m63129b(baseError.getSubCode());
                return;
            }
            this.f65760a = i10 + 1;
            JL_Log.m62994w(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH#listWatchList", "onFailed : reTry ---> " + this.f65760a);
            RcspWatch.this.f65758o.postDelayed(new Runnable() { // from class: com.jieli.jl_rcsp.watch.rcsp.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65793a.m63139a();
                }
            }, 500L);
        }

        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
        public void onSuccess(ArrayList<FatFile> arrayList) {
            JL_Log.m62990i(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH#listWatchList", "onSuccess :: " + arrayList);
            this.f65760a = 0;
            RcspWatch.this.f65756m = false;
            BluetoothDevice connectedDevice = RcspWatch.this.getConnectedDevice();
            WatchConfigure watchConfigure = RcspWatch.this.getWatchConfigure(connectedDevice);
            JL_Log.m62984d(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH", "" + watchConfigure);
            if (watchConfigure != null && watchConfigure.getFunctionOption().isSupportDialExpandInfo()) {
                RcspWatch.this.m63121a(connectedDevice);
            }
            RcspWatch.this.m63129b(0);
            if (watchConfigure != null && watchConfigure.getFunctionOption().isSupportNetworkModule()) {
                RcspWatch rcspWatch = RcspWatch.this;
                if (rcspWatch.m63126a(((WatchBase) rcspWatch).mRcspOp.getDeviceInfo().getNetworkInfo())) {
                    JL_Log.m62994w(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH", "Network Module has exception. ");
                    return;
                }
            }
            JL_Log.m62994w(((WatchBase) RcspWatch.this).TAG, "MSG_INIT_WATCH", "isOTAResource = " + RcspWatch.this.getOTAResourceFlag());
            if (RcspWatch.this.isOTAResource()) {
                ((WatchBase) RcspWatch.this).mWatchCallbackManager.onResourceUpdateUnfinished(connectedDevice);
            }
        }
    }

    public RcspWatch(RcspOpImpl rcspOpImpl, WatchCallbackManager watchCallbackManager) {
        super(rcspOpImpl, watchCallbackManager);
        this.f65757n = Executors.newSingleThreadExecutor();
        this.f65758o = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_rcsp.watch.rcsp.d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f65790a.m63125a(message);
            }
        });
        this.f65759p = new FileObserver() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.9
            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void OnFlayCallback(boolean z10) {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onFileReadFailed(int i10) {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onFileReadStart() {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onFileReadStop(boolean z10) {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onFileReceiver(List<FileStruct> list) {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
            public void onSdCardStatusChange(List<SDCardBean> list) {
                RcspWatch.this.m63138h();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final boolean m63127a(String str, byte[] bArr) {
        String jsonFileName = WatchFileUtil.getJsonFileName(str);
        PackResFormat packResFormat = this.f65751h;
        if (packResFormat != null && jsonFileName != null && bArr != null && bArr.length != 0) {
            byte[] fileData = packResFormat.getFileData(bArr, jsonFileName);
            String str2 = this.TAG;
            StringBuilder sb2 = new StringBuilder("data = ");
            sb2.append(CHexConver.byte2HexStr(fileData));
            sb2.append(", text = ");
            sb2.append(fileData == null ? "" : new String(fileData));
            JL_Log.m62984d(str2, "isMatchVersion", sb2.toString());
            if (fileData == null) {
                return false;
            }
            try {
                FileExtMsg fileExtMsg = (FileExtMsg) new GsonBuilder().create().fromJson(new String(fileData).trim(), FileExtMsg.class);
                JL_Log.m62984d(this.TAG, "isMatchVersion", "fileExtMsg = " + fileExtMsg);
                if (fileExtMsg == null) {
                    return false;
                }
                String[] matchVersions = getExternalFlashMsg(this.mRcspOp.getTargetDevice()) != null ? getExternalFlashMsg(this.mRcspOp.getTargetDevice()).getMatchVersions() : null;
                String str3 = this.TAG;
                StringBuilder sb3 = new StringBuilder("matchVersions = ");
                sb3.append(matchVersions == null ? "null" : Arrays.toString(matchVersions));
                JL_Log.m62984d(str3, "isMatchVersion", sb3.toString());
                if (matchVersions == null || matchVersions.length <= 0) {
                    return true;
                }
                for (String str4 : matchVersions) {
                    JL_Log.m62984d(this.TAG, "isMatchVersion", "version = " + str4);
                    if (str4.equalsIgnoreCase(fileExtMsg.getVersionID())) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m63130b(String str) {
        if (m63135e() == null) {
            m63120a(16384);
            return;
        }
        ITask iTask = this.f65752i;
        if (iTask == null || !iTask.isRun()) {
            TransferTask.Param param = new TransferTask.Param();
            param.devHandler = m63135e().getDevHandler();
            param.useFlash = true;
            this.f65752i = new TransferTask(this.mRcspOp, str, param);
        } else if (this.f65752i.isRun()) {
            m63120a(4352);
            return;
        }
        this.f65752i.setListener(this);
        ((TransferTask) this.f65752i).setPath(str);
        this.f65752i.start();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m63132c(int i10) {
        OnWatchOpCallback<byte[]> onWatchOpCallback;
        JL_Log.m62990i(this.TAG, "callbackStop", "result = " + i10);
        OnFatFileProgressListener onFatFileProgressListener = this.f65749f;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(i10);
            this.f65749f = null;
        }
        ITask iTask = this.f65752i;
        if (!(iTask instanceof GetFileByClusterTask) || (onWatchOpCallback = this.f65750g) == null) {
            return;
        }
        if (i10 == 0) {
            this.f65750g.onSuccess(((GetFileByClusterTask) iTask).getCacheData());
        } else {
            onWatchOpCallback.onFailed(new BaseError(i10, WatchError.getErrorDesc(i10)));
        }
        this.f65750g = null;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public boolean cancelTransfer() {
        return m63134d();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void createWatchFile(String str, boolean z10, OnFatFileProgressListener onFatFileProgressListener) {
        if (m63135e() == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(16384);
                return;
            }
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(5);
                return;
            }
            return;
        }
        String fatFilePath = FatUtil.getFatFilePath(str);
        JL_Log.m62984d(this.TAG, "createWatchFile", "fatFilePath : " + fatFilePath + ", OnFatFileProgressListener = " + onFatFileProgressListener);
        m63124a(str, z10, new WatchProgressHandler(this, 1, onFatFileProgressListener));
    }

    /* JADX INFO: renamed from: d */
    public final void m63133d(int i10) {
        if (m63135e() == null) {
            m63120a(16384);
            return;
        }
        ITask iTask = this.f65752i;
        if (iTask == null || !iTask.isRun()) {
            this.f65752i = new GetFileByClusterTask(this.mRcspOp, new GetFileByClusterTask.Param(m63135e().getDevHandler(), 0, i10, GetFileTask.BYTE_ARRAY_STREAM));
        } else if (this.f65752i.isRun()) {
            m63120a(4352);
            return;
        }
        this.f65752i.setListener(this);
        this.f65752i.start();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void deleteWatchFile(String str, final OnFatFileProgressListener onFatFileProgressListener) {
        final SDCardBean sDCardBeanM63135e = m63135e();
        if (sDCardBeanM63135e == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(16384);
                return;
            }
            return;
        }
        final FileStruct fileStructM63117a = m63117a(str);
        if (fileStructM63117a == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(4);
            }
        } else {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStart(fileStructM63117a.getName());
                onFatFileProgressListener.onProgress(LlmConfig.TEMPERATURE_MIN);
            }
            deleteFileStart(WatchConstant.FAT_FS_ROOT + fileStructM63117a.getName(), new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.6
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                    if (onFatFileProgressListener2 != null) {
                        onFatFileProgressListener2.onStop(baseError.getSubCode());
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    RcspWatch.this.m63122a(sDCardBeanM63135e, fileStructM63117a, onFatFileProgressListener);
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.watch.WatchBase, com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public void destroy() {
        super.destroy();
        this.f65754k = false;
        m63134d();
        this.f65758o.removeCallbacksAndMessages(null);
        if (!this.f65757n.isShutdown()) {
            this.f65757n.shutdownNow();
        }
        UpdateResourceTask updateResourceTask = this.f65753j;
        if (updateResourceTask != null) {
            updateResourceTask.stopThread();
        }
        FileBrowseManager.getInstance().removeFileObserver(this.f65759p);
        PackResFormat packResFormat = this.f65751h;
        if (packResFormat != null) {
            packResFormat.destroy();
            this.f65751h = null;
        }
        this.f65752i = null;
    }

    /* JADX INFO: renamed from: e */
    public final SDCardBean m63135e() {
        return m63118a(FileBrowseManager.getInstance().getOnlineDev());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m63136f() {
        ITask iTask = this.f65752i;
        return iTask != null && iTask.isRun();
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m63137g() {
        if (this.f65749f != null) {
            ITask iTask = this.f65752i;
            this.f65749f.onStart((iTask == null || !(iTask instanceof TransferTask)) ? null : ((TransferTask) iTask).getPath());
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public String getCurrentBrowsePath() {
        Folder currentReadFile;
        SDCardBean sDCardBeanM63135e = m63135e();
        if (sDCardBeanM63135e == null || (currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(sDCardBeanM63135e)) == null) {
            return null;
        }
        return currentReadFile.getPathString();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public FatFile getWatchFileByPath(String str) {
        FileStruct fileStructM63117a = m63117a(str);
        if (fileStructM63117a == null) {
            return null;
        }
        return FatFile.create(fileStructM63117a);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchFileSize(String str, OnWatchOpCallback<WatchFileContent> onWatchOpCallback) {
        if (str != null) {
            RcspOpImpl rcspOpImpl = this.mRcspOp;
            rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashGetFileMsgCmd(str), 5000, new WatchBase.HandleRcspCallback("getWatchFileSize", onWatchOpCallback, new IHandleResult<WatchFileContent, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.8
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public WatchFileContent handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    if (!(externalFlashIOCtrlCmd.getResponse() instanceof GetFlashFileInfoResponse)) {
                        return null;
                    }
                    GetFlashFileInfoResponse getFlashFileInfoResponse = (GetFlashFileInfoResponse) externalFlashIOCtrlCmd.getResponse();
                    return new WatchFileContent(getFlashFileInfoResponse.getFileSize(), getFlashFileInfoResponse.getCrc());
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    if (externalFlashIOCtrlCmd == null) {
                        return 1;
                    }
                    if (externalFlashIOCtrlCmd.getStatus() != 0) {
                        return externalFlashIOCtrlCmd.getStatus();
                    }
                    if (externalFlashIOCtrlCmd.getResponse() == null) {
                        return 1;
                    }
                    return externalFlashIOCtrlCmd.getResponse().getResult();
                }
            }));
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(19, FatUtil.getFatFsErrorCodeMsg(19)));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchSysLeftSize(OnWatchOpCallback<Long> onWatchOpCallback) {
        RcspOpImpl rcspOpImpl = this.mRcspOp;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildExternalFlashGetLeftSpaceCmd(), new WatchBase.HandleRcspCallback("getWatchSysLeftSize", onWatchOpCallback, new IHandleResult<Long, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.7
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public Long handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                if (externalFlashIOCtrlCmd.getResponse() instanceof GetFlashFreeSpaceResponse) {
                    return Long.valueOf(((GetFlashFreeSpaceResponse) externalFlashIOCtrlCmd.getResponse()).getRealFreeSpace());
                }
                return 0L;
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                if (externalFlashIOCtrlCmd == null) {
                    return 1;
                }
                if (externalFlashIOCtrlCmd.getStatus() != 0) {
                    return externalFlashIOCtrlCmd.getStatus();
                }
                if (externalFlashIOCtrlCmd.getResponse() == null) {
                    return 1;
                }
                return externalFlashIOCtrlCmd.getResponse().getResult();
            }
        }));
    }

    /* JADX INFO: renamed from: h */
    public final void m63138h() {
        if (this.f65754k || this.f65755l || this.f65756m) {
            return;
        }
        SDCardBean sDCardBeanM63135e = m63135e();
        this.f65758o.removeMessages(4114);
        if (sDCardBeanM63135e == null || !sDCardBeanM63135e.isOnline()) {
            this.f65758o.sendEmptyMessageDelayed(4114, 3000L);
        } else {
            this.f65758o.sendEmptyMessage(4114);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public void init() {
        this.f65754k = false;
        this.f65755l = false;
        FileBrowseManager.getInstance().addFileObserver(this.f65759p);
        this.f65751h = new PackResFormat();
        if (this.f65757n.isShutdown()) {
            this.f65757n = Executors.newSingleThreadExecutor();
        }
        BluetoothDevice connectedDevice = getConnectedDevice();
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo(connectedDevice);
        JL_Log.m62994w(this.TAG, "init", "" + deviceInfo);
        if (deviceInfo == null) {
            m63129b(8192);
            return;
        }
        ExternalFlashMsgResponse externalFlashMsg = getExternalFlashMsg(connectedDevice);
        if (externalFlashMsg != null) {
            setSysException(externalFlashMsg.getSysStatus() != 0);
            JL_Log.m62994w(this.TAG, "init", "isSysException = " + this.isSysException);
            if (this.isSysException) {
                m63129b(externalFlashMsg.getSysStatus());
                return;
            }
        }
        setUpdateResourceFlag(deviceInfo.getExpandMode());
        if (!deviceInfo.isSupportDevConfigure()) {
            m63138h();
        } else {
            this.f65755l = true;
            requestDeviceConfigure(new OnWatchOpCallback<WatchConfigure>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.2
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.m62994w(((WatchBase) RcspWatch.this).TAG, "init#requestDeviceConfigure", "onFailed ---> " + baseError);
                    RcspWatch.this.f65755l = false;
                    RcspWatch.this.m63138h();
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(WatchConfigure watchConfigure) {
                    RcspWatch.this.f65755l = false;
                    JL_Log.m62984d(((WatchBase) RcspWatch.this).TAG, "init#requestDeviceConfigure", "" + watchConfigure);
                    if (watchConfigure == null || !watchConfigure.getFunctionOption().isSupportNetworkModule()) {
                        RcspWatch.this.m63138h();
                    } else {
                        NetworkOpImpl.instance(((WatchBase) RcspWatch.this).mRcspOp).queryNetworkInfo(RcspWatch.this.getConnectedDevice(), new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.2.1
                            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                            public void onFailed(BaseError baseError) {
                                JL_Log.m62994w(((WatchBase) RcspWatch.this).TAG, "init#queryNetworkInfo", "onFailed ---> " + baseError);
                                RcspWatch.this.m63138h();
                            }

                            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                            public void onSuccess(Boolean bool) {
                                NetworkInfo networkInfo = ((WatchBase) RcspWatch.this).mStatusManager.getDeviceInfo(RcspWatch.this.getConnectedDevice()).getNetworkInfo();
                                JL_Log.m62984d(((WatchBase) RcspWatch.this).TAG, "init#queryNetworkInfo", networkInfo + ", isInit = " + RcspWatch.this.f65754k);
                                boolean z10 = RcspWatch.this.f65754k;
                                C113372 c113372 = C113372.this;
                                if (z10) {
                                    RcspWatch.this.m63126a(networkInfo);
                                } else {
                                    RcspWatch.this.m63138h();
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public boolean isInit() {
        ExternalFlashMsgResponse externalFlashMsg;
        return getConnectedDevice() != null && (externalFlashMsg = getExternalFlashMsg(getConnectedDevice())) != null && externalFlashMsg.getSysStatus() == 0 && this.f65754k;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void listWatchList(OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback) {
        SDCardBean sDCardBeanM63135e = m63135e();
        JL_Log.m62984d(this.TAG, "listWatchList", "flash = " + sDCardBeanM63135e);
        if (sDCardBeanM63135e == null) {
            onCallbackError(onWatchOpCallback, 16384);
            return;
        }
        Folder currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(sDCardBeanM63135e);
        JL_Log.m62984d(this.TAG, "listWatchList", "folder = " + currentReadFile);
        if (currentReadFile == null) {
            onCallbackError(onWatchOpCallback, 16387);
            return;
        }
        boolean zIsReading = FileBrowseManager.getInstance().isReading();
        JL_Log.m62984d(this.TAG, "listWatchList", "isReading = " + zIsReading);
        if (zIsReading) {
            onCallbackError(onWatchOpCallback, 16385);
            return;
        }
        List<FileStruct> childFileStructs = currentReadFile.getChildFileStructs();
        if (!currentReadFile.isLoadFinished(false)) {
            FileBrowseManager.getInstance().addFileObserver(new ListDirObserver(this, onWatchOpCallback, null));
            FileBrowseManager.getInstance().loadMore(sDCardBeanM63135e);
            JL_Log.m62984d(this.TAG, "listWatchList", "loadMore >>>> ");
            return;
        }
        ArrayList<FatFile> arrayList = new ArrayList<>();
        for (FileStruct fileStruct : childFileStructs) {
            if (!FatFileSystem.isIgnoreFile(fileStruct.getName())) {
                arrayList.add(FatFile.create(fileStruct));
            }
        }
        JL_Log.m62984d(this.TAG, "listWatchList", "callback ----> " + arrayList.size());
        if (onWatchOpCallback != null) {
            onWatchOpCallback.onSuccess(arrayList);
        }
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onBegin() {
        m63131c();
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onCancel(int i10) {
        JL_Log.m62994w(this.TAG, "Transfer", "onCancel ==== >>> reason = " + i10);
        m63120a(4098);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onError(int i10, String str) {
        JL_Log.m62987e(this.TAG, "Transfer", "onError ==== >>> code = " + i10 + ", message = " + str);
        if (i10 == 12293) {
            CmdError cmdError = CmdError.parseCmdError(str);
            if (cmdError != null && (cmdError.getCmdId() == 27 || cmdError.getCmdId() == 28)) {
                int subCode = cmdError.getSubCode();
                if (subCode == 3) {
                    i10 = 12544;
                } else if (subCode == 4) {
                    i10 = 20;
                }
            }
        } else if (i10 == 16897) {
            i10 = 20;
        }
        m63120a(i10);
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onFinish() {
        JL_Log.m62990i(this.TAG, "Transfer", "onFinish ==== >>> ");
        m63120a(0);
    }

    @Override // com.jieli.jl_rcsp.task.TaskListener
    public void onProgress(int i10) {
        m63119a(i10);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void openWatchFile(String str, OnWatchOpCallback<byte[]> onWatchOpCallback) {
        if (m63135e() == null) {
            onCallbackError(onWatchOpCallback, 16384);
            return;
        }
        FileStruct fileStructM63117a = m63117a(str);
        if (fileStructM63117a != null) {
            this.f65750g = onWatchOpCallback;
            m63133d(fileStructM63117a.getCluster());
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(4, FatUtil.getFatFsErrorCodeMsg(4)));
        }
    }

    public void reLoadFolder(OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback) {
        SDCardBean sDCardBeanM63135e = m63135e();
        if (sDCardBeanM63135e != null) {
            FileBrowseManager.getInstance().cleanCache(sDCardBeanM63135e);
        }
        listWatchList(onWatchOpCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void replaceWatchFile(String str, OnFatFileProgressListener onFatFileProgressListener) {
        if (m63135e() == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(16384);
            }
        } else if (WatchFileUtil.isFileExist(str)) {
            createWatchFile(str, true, onFatFileProgressListener);
        } else if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(5);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void restoreWatchSystem(OnFatFileProgressListener onFatFileProgressListener) {
        if (m63135e() == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(16384);
            }
        } else {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStart(WatchConstant.FAT_FS_ROOT);
                onFatFileProgressListener.onProgress(LlmConfig.TEMPERATURE_MIN);
            }
            final WatchProgressHandler watchProgressHandler = new WatchProgressHandler(this, 4, onFatFileProgressListener);
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashRestoreSystemCmd(), 5000, new CustomRcspActionCallback("restoreWatchSystem", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.3
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    watchProgressHandler.onStop(baseError.getSubCode());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    watchProgressHandler.onProgress(100.0f);
                    watchProgressHandler.onStop(0);
                }
            }, new IHandleResult<Boolean, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.4
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    ExternalFlashIOCtrlResponse response;
                    if (externalFlashIOCtrlCmd == null || (response = externalFlashIOCtrlCmd.getResponse()) == null) {
                        return -1;
                    }
                    return response.getResult();
                }

                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public Boolean handleResult(BluetoothDevice bluetoothDevice, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                    return Boolean.TRUE;
                }
            }));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void updateWatchResource(final String str, final OnUpdateResourceCallback onUpdateResourceCallback) {
        if (m63135e() != null) {
            listWatchList(new OnWatchOpCallback<ArrayList<FatFile>>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.5
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    OnUpdateResourceCallback onUpdateResourceCallback2 = onUpdateResourceCallback;
                    if (onUpdateResourceCallback2 != null) {
                        onUpdateResourceCallback2.onError(baseError.getSubCode(), WatchError.getErrorDesc(baseError.getSubCode()));
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(ArrayList<FatFile> arrayList) {
                    if (RcspWatch.this.f65753j == null) {
                        RcspWatch.this.f65753j = new UpdateResourceTask(RcspWatch.this, str, onUpdateResourceCallback, new ThreadStateListener() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.5.1
                            @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                            public void onFinish(long j10) {
                                if (RcspWatch.this.f65753j == null || RcspWatch.this.f65753j.getId() != j10) {
                                    return;
                                }
                                RcspWatch.this.f65753j = null;
                            }

                            @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                            public void onStart(long j10) {
                            }
                        });
                        RcspWatch.this.f65753j.start();
                    }
                }
            });
        } else if (onUpdateResourceCallback != null) {
            onUpdateResourceCallback.onError(16384, WatchError.getErrorDesc(16384));
        }
    }

    public class ListDirObserver implements FileObserver {

        /* JADX INFO: renamed from: a */
        public final OnWatchOpCallback<ArrayList<FatFile>> f65782a;

        public ListDirObserver(OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback) {
            this.f65782a = onWatchOpCallback;
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void OnFlayCallback(boolean z10) {
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadFailed(int i10) {
            OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback = this.f65782a;
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(RcspErrorCode.buildJsonError(13, 12293, i10, RcspUtil.formatInt(i10)));
            }
            FileBrowseManager.getInstance().removeFileObserver(this);
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadStart() {
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadStop(boolean z10) {
            if (z10) {
                RcspWatch.this.listWatchList(this.f65782a);
            } else {
                FileBrowseManager.getInstance().loadMore(RcspWatch.this.m63135e());
            }
            if (z10) {
                FileBrowseManager.getInstance().removeFileObserver(this);
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReceiver(List<FileStruct> list) {
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onSdCardStatusChange(List<SDCardBean> list) {
        }

        public /* synthetic */ ListDirObserver(RcspWatch rcspWatch, OnWatchOpCallback onWatchOpCallback, C113341 c113341) {
            this(onWatchOpCallback);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m63131c() {
        this.f65758o.post(new Runnable() { // from class: com.jieli.jl_rcsp.watch.rcsp.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f65787a.m63137g();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final boolean m63134d() {
        ITask iTask = this.f65752i;
        if (iTask == null || !iTask.isRun()) {
            return false;
        }
        this.f65752i.cancel((byte) 0);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m63129b(int i10) {
        this.f65754k = i10 == 0;
        JL_Log.m62990i(this.TAG, "callbackWatchSystemInit", "code : " + RcspUtil.formatInt(i10) + ", isInit = " + this.f65754k);
        this.mWatchCallbackManager.onWatchSystemInit(i10);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m63128b(float f10) {
        OnFatFileProgressListener onFatFileProgressListener = this.f65749f;
        if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onProgress(f10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean m63125a(Message message) {
        if (message.what == 4114) {
            if (this.f65754k) {
                return false;
            }
            SDCardBean sDCardBeanM63135e = m63135e();
            JL_Log.m62994w(this.TAG, "MSG_INIT_WATCH", "flash = " + sDCardBeanM63135e);
            if (sDCardBeanM63135e != null && sDCardBeanM63135e.isOnline()) {
                this.f65756m = true;
                listWatchList(new C113341());
            } else {
                m63129b(16384);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final SDCardBean m63118a(List<SDCardBean> list) {
        int[] iArr = WatchOpImpl.WATCH_STORAGE_INDEX_LIST;
        if (iArr == null) {
            return null;
        }
        for (SDCardBean sDCardBean : list) {
            for (int i10 : iArr) {
                if (sDCardBean.getIndex() == i10) {
                    return sDCardBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final FileStruct m63117a(String str) {
        String fileName = WatchFileUtil.getFileName(str);
        if (fileName == null) {
            JL_Log.m62994w(this.TAG, "getFileStructByFlashPath", "fileName is null.");
            return null;
        }
        SDCardBean sDCardBeanM63135e = m63135e();
        if (sDCardBeanM63135e == null) {
            JL_Log.m62994w(this.TAG, "getFileStructByFlashPath", "flash is null.");
            return null;
        }
        Folder currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(sDCardBeanM63135e);
        if (currentReadFile == null) {
            JL_Log.m62994w(this.TAG, "getFileStructByFlashPath", "folder is null.");
            return null;
        }
        List<FileStruct> childFileStructs = currentReadFile.getChildFileStructs();
        for (FileStruct fileStruct : childFileStructs) {
            if (fileName.equalsIgnoreCase(fileStruct.getName())) {
                return fileStruct;
            }
        }
        JL_Log.m62994w(this.TAG, "getFileStructByFlashPath", "not found file info. file size = " + childFileStructs.size() + ", path = " + str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m63122a(SDCardBean sDCardBean, FileStruct fileStruct, final OnFatFileProgressListener onFatFileProgressListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(fileStruct);
        int iDeleteFile = FileBrowseManager.getInstance().deleteFile(sDCardBean, arrayList, new DeleteCallback() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.10
            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onError(int i10, FileStruct fileStruct2) {
                JL_Log.m62994w(((WatchBase) RcspWatch.this).TAG, "deleteFlashFile", "onError :: code = " + i10 + ", " + fileStruct2);
                OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onStop(i10);
                }
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onFinish() {
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onSuccess(FileStruct fileStruct2) {
                JL_Log.m62990i(((WatchBase) RcspWatch.this).TAG, "deleteFlashFile", "onSuccess :: " + fileStruct2);
                OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onProgress(100.0f);
                    onFatFileProgressListener.onStop(0);
                }
            }
        });
        JL_Log.m62994w(this.TAG, "deleteFlashFile", "delResult = " + iDeleteFile);
        if (iDeleteFile == 0 || onFatFileProgressListener == null) {
            return;
        }
        onFatFileProgressListener.onStop(iDeleteFile);
    }

    /* JADX INFO: renamed from: a */
    public final void m63124a(final String str, final boolean z10, OnFatFileProgressListener onFatFileProgressListener) {
        if (!m63136f()) {
            this.f65749f = onFatFileProgressListener;
            this.f65757n.submit(new Runnable() { // from class: com.jieli.jl_rcsp.watch.rcsp.a
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f65784a.m63123a(str, z10);
                }
            });
        } else if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(4352);
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m63123a(String str, boolean z10) throws Throwable {
        byte[] fileData = WatchFileUtil.readFileData(str);
        if (fileData != null && fileData.length != 0) {
            if (!z10 && !m63127a(str, fileData)) {
                m63120a(16896);
                return;
            } else {
                m63130b(str);
                return;
            }
        }
        m63120a(4);
    }

    /* JADX INFO: renamed from: a */
    public final void m63119a(final float f10) {
        this.f65758o.post(new Runnable() { // from class: com.jieli.jl_rcsp.watch.rcsp.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f65791a.m63128b(f10);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m63120a(final int i10) {
        this.f65758o.post(new Runnable() { // from class: com.jieli.jl_rcsp.watch.rcsp.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f65788a.m63132c(i10);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final boolean m63126a(NetworkInfo networkInfo) {
        JL_Log.m62984d(this.TAG, "checkNetworkOTAState", "networkInfo = " + networkInfo);
        if (networkInfo == null || !networkInfo.isMandatoryOTA()) {
            return false;
        }
        this.mWatchCallbackManager.onNetworkModuleException(getConnectedDevice(), networkInfo);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m63121a(final BluetoothDevice bluetoothDevice) {
        SettingFunctionImpl.instance(this.mRcspOp).settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new DialExpandInfo()), new OnOperationCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.jl_rcsp.watch.rcsp.RcspWatch.11
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                JL_Log.m62984d(((WatchBase) RcspWatch.this).TAG, "readDialExpandInfo", "onFailed :: " + baseError);
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(PublicSettingsCmd.Response response) {
                WatchConfigure watchConfigure = RcspWatch.this.getWatchConfigure(bluetoothDevice);
                JL_Log.m62984d(((WatchBase) RcspWatch.this).TAG, "readDialExpandInfo", "onSuccess :: " + response);
                if (watchConfigure == null || !(response.getSettingData() instanceof DialExpandInfo)) {
                    return;
                }
                watchConfigure.setDialExpandInfo((DialExpandInfo) response.getSettingData());
                ((WatchBase) RcspWatch.this).mStatusManager.updateDeviceConfigure(bluetoothDevice, watchConfigure);
            }
        });
    }
}
