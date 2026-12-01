package com.jieli.jl_rcsp.watch.fatfs;

import android.bluetooth.BluetoothDevice;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.interfaces.OnFatFsInitListener;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.IWatchManager;
import com.jieli.jl_rcsp.interfaces.watch.OnUpdateResourceCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.WatchFileContent;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.tool.UpdateResourceThread;
import com.jieli.jl_rcsp.tool.WatchCallbackManager;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import com.jieli.jl_rcsp.watch.WatchBase;
import com.jieli.jl_rcsp.watch.WatchProgressHandler;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class FatFsWatch extends WatchBase implements IWatchManager {

    /* JADX INFO: renamed from: f */
    public FatFileSystem f65715f;

    /* JADX INFO: renamed from: g */
    public UpdateResourceThread f65716g;

    public FatFsWatch(RcspOpImpl rcspOpImpl, WatchCallbackManager watchCallbackManager) {
        super(rcspOpImpl, watchCallbackManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m63082a(final OnFatFsInitListener onFatFsInitListener, final OnFatFileProgressListener onFatFileProgressListener) {
        if (this.f65715f == null) {
            final BluetoothDevice targetDevice = this.mRcspOp.getTargetDevice();
            if (targetDevice == null) {
                if (onFatFsInitListener != null) {
                    onFatFsInitListener.onInitFailed(8192);
                    return;
                }
                return;
            }
            ExternalFlashMsgResponse extFlashMsg = this.mStatusManager.getExtFlashMsg(targetDevice);
            JL_Log.m62984d(this.TAG, "createFatFileSystem", "device : " + RcspUtil.printBtDeviceInfo(targetDevice) + ", " + extFlashMsg);
            if (extFlashMsg == null) {
                queryExtFlashMsg(new OnOperationCallback<ExternalFlashMsgResponse>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.7
                    @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                    public void onFailed(BaseError baseError) {
                        OnFatFsInitListener onFatFsInitListener2 = onFatFsInitListener;
                        if (onFatFsInitListener2 != null) {
                            onFatFsInitListener2.onInitFailed(baseError.getSubCode());
                        }
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                    public void onSuccess(ExternalFlashMsgResponse externalFlashMsgResponse) {
                        if (((WatchBase) FatFsWatch.this).mStatusManager.getExtFlashMsg(targetDevice) == null) {
                            ((WatchBase) FatFsWatch.this).mStatusManager.updateExtFlashMsg(targetDevice, externalFlashMsgResponse);
                        }
                        JL_Log.m62984d(((WatchBase) FatFsWatch.this).TAG, "createFatFileSystem", "GetExternalFlashMsg : " + externalFlashMsgResponse);
                        FatFsWatch.this.m63082a(onFatFsInitListener, onFatFileProgressListener);
                    }
                });
                return;
            }
            JL_Log.m62990i(this.TAG, "createFatFileSystem", "" + extFlashMsg);
            if (extFlashMsg.getSysStatus() != 0) {
                if (onFatFileProgressListener == null) {
                    if (onFatFsInitListener != null) {
                        onFatFsInitListener.onInitFailed(2);
                        return;
                    }
                    return;
                }
                setSysException(true);
            }
            this.f65715f = new FatFileSystem(extFlashMsg.getFlashSize(), extFlashMsg.getFatSize(), extFlashMsg.getSysStatus(), extFlashMsg.getMatchVersions(), new FatFsBluetoothImp(this), new OnFatFsInitListener() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.8
                @Override // com.jieli.jl_fatfs.interfaces.OnFatFsInitListener
                public void onInitFailed(int i10) {
                    JL_Log.m62987e(((WatchBase) FatFsWatch.this).TAG, "createFatFileSystem", "onInitFailed = " + i10);
                    FatFsWatch.this.destroyFatFileSystem();
                    OnFatFsInitListener onFatFsInitListener2 = onFatFsInitListener;
                    if (onFatFsInitListener2 != null) {
                        onFatFsInitListener2.onInitFailed(i10);
                    }
                    ((WatchBase) FatFsWatch.this).mWatchCallbackManager.onWatchSystemInit(i10);
                }

                @Override // com.jieli.jl_fatfs.interfaces.OnFatFsInitListener
                public void onInitOk() {
                    JL_Log.m62990i(((WatchBase) FatFsWatch.this).TAG, "createFatFileSystem", "onInitOk ====> ");
                    FatFsWatch.this.setSysException(false);
                    OnFatFsInitListener onFatFsInitListener2 = onFatFsInitListener;
                    if (onFatFsInitListener2 != null) {
                        onFatFsInitListener2.onInitOk();
                    }
                    ((WatchBase) FatFsWatch.this).mWatchCallbackManager.onWatchSystemInit(0);
                    BluetoothDevice targetDevice2 = ((WatchBase) FatFsWatch.this).mRcspOp.getTargetDevice();
                    if (((WatchBase) FatFsWatch.this).mStatusManager.getDeviceInfo(targetDevice2) != null) {
                        FatFsWatch fatFsWatch = FatFsWatch.this;
                        fatFsWatch.setUpdateResourceFlag(((WatchBase) fatFsWatch).mStatusManager.getDeviceInfo(targetDevice2).getExpandMode());
                        JL_Log.m62994w(((WatchBase) FatFsWatch.this).TAG, "createFatFileSystem", "isOTAResource = " + FatFsWatch.this.getOTAResourceFlag());
                        if (FatFsWatch.this.isOTAResource()) {
                            ((WatchBase) FatFsWatch.this).mWatchCallbackManager.onResourceUpdateUnfinished(targetDevice2);
                        }
                    }
                }
            }, onFatFileProgressListener);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public boolean cancelTransfer() {
        return false;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void createWatchFile(final String str, final boolean z10, final OnFatFileProgressListener onFatFileProgressListener) {
        if (this.f65715f == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else {
            if (str == null) {
                if (onFatFileProgressListener != null) {
                    onFatFileProgressListener.onStop(5);
                    return;
                }
                return;
            }
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                jumpToUpdateResource(false, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.4
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        JL_Log.m62994w(((WatchBase) FatFsWatch.this).TAG, "createWatchFile", "onFailed ---> " + baseError);
                        OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                        if (onFatFileProgressListener2 != null) {
                            onFatFileProgressListener2.onStop(baseError.getSubCode());
                        }
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(Boolean bool) {
                        FatFsWatch.this.m63085a(str, z10, onFatFileProgressListener);
                    }
                });
            } else if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(5);
            }
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void deleteWatchFile(final String str, final OnFatFileProgressListener onFatFileProgressListener) {
        if (this.f65715f == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else if (str != null) {
            jumpToUpdateResource(false, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.5
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                    if (onFatFileProgressListener2 != null) {
                        onFatFileProgressListener2.onStop(baseError.getSubCode());
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    final WatchProgressHandler watchProgressHandler = new WatchProgressHandler(FatFsWatch.this, 2, onFatFileProgressListener);
                    FatFsWatch.this.deleteFileStart(str, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.5.1
                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onFailed(BaseError baseError) {
                            watchProgressHandler.onStop(baseError.getSubCode());
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                        public void onSuccess(Boolean bool2) {
                            FatFsWatch.this.f65715f.deleteFatFile(str, watchProgressHandler);
                        }
                    });
                }
            });
        } else if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(5);
        }
    }

    @Override // com.jieli.jl_rcsp.watch.WatchBase, com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public void destroy() {
        super.destroy();
        UpdateResourceThread updateResourceThread = this.f65716g;
        if (updateResourceThread != null) {
            updateResourceThread.stopThread();
        }
        destroyFatFileSystem();
    }

    public void destroyFatFileSystem() {
        FatFileSystem fatFileSystem = this.f65715f;
        if (fatFileSystem != null) {
            fatFileSystem.destroy();
            setSysException(false);
            this.f65715f = null;
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public String getCurrentBrowsePath() {
        FatFileSystem fatFileSystem = this.f65715f;
        if (fatFileSystem == null) {
            return null;
        }
        return fatFileSystem.getCurBrowsePath();
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public FatFile getWatchFileByPath(String str) {
        FatFileSystem fatFileSystem = this.f65715f;
        if (fatFileSystem == null) {
            return null;
        }
        return fatFileSystem.getFatFileMsg(str);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchFileSize(String str, OnWatchOpCallback<WatchFileContent> onWatchOpCallback) {
        if (this.f65715f == null) {
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(new BaseError(22, FatUtil.getFatFsErrorCodeMsg(22)));
                return;
            }
            return;
        }
        FatFile watchFileByPath = getWatchFileByPath(str);
        if (watchFileByPath == null) {
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(new BaseError(4, FatUtil.getFatFsErrorCodeMsg(4)));
            }
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onSuccess(new WatchFileContent(watchFileByPath.getSize(), (short) 0));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void getWatchSysLeftSize(OnWatchOpCallback<Long> onWatchOpCallback) {
        FatFileSystem fatFileSystem = this.f65715f;
        if (fatFileSystem == null) {
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(new BaseError(22, FatUtil.getFatFsErrorCodeMsg(22)));
            }
        } else {
            long freeSize = ((long) fatFileSystem.getFreeSize()) * PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onSuccess(Long.valueOf(freeSize));
            }
        }
    }

    public FatFileSystem getWatchSystem() {
        return this.f65715f;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public void init() {
        m63082a(new OnFatFsInitListener() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.1
            @Override // com.jieli.jl_fatfs.interfaces.OnFatFsInitListener
            public void onInitFailed(int i10) {
                JL_Log.m62994w(((WatchBase) FatFsWatch.this).TAG, "init", "onInitFailed ---> code = " + i10);
            }

            @Override // com.jieli.jl_fatfs.interfaces.OnFatFsInitListener
            public void onInitOk() {
                JL_Log.m62990i(((WatchBase) FatFsWatch.this).TAG, "init", "onInitOk");
            }
        }, (OnFatFileProgressListener) null);
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchManager
    public boolean isInit() {
        return this.f65715f != null;
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void listWatchList(final OnWatchOpCallback<ArrayList<FatFile>> onWatchOpCallback) {
        FatFileSystem fatFileSystem = this.f65715f;
        if (fatFileSystem == null) {
            onCallbackError(onWatchOpCallback, 22);
        } else {
            fatFileSystem.listFatDir(WatchConstant.FAT_FS_ROOT, new OnFatFsOpResultListener() { // from class: com.jieli.jl_rcsp.watch.fatfs.b
                @Override // com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener
                public final void onResult(Object obj) {
                    this.f65745a.m63084a(onWatchOpCallback, (ArrayList) obj);
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void openWatchFile(String str, final OnWatchOpCallback<byte[]> onWatchOpCallback) {
        FatFileSystem fatFileSystem = this.f65715f;
        if (fatFileSystem != null && str != null) {
            fatFileSystem.openFatFile(str, new OnFatFsOpResultListener() { // from class: com.jieli.jl_rcsp.watch.fatfs.c
                @Override // com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener
                public final void onResult(Object obj) {
                    FatFsWatch.m63057a(onWatchOpCallback, (byte[]) obj);
                }
            });
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onFailed(new BaseError(4097, "param is error."));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void replaceWatchFile(final String str, final OnFatFileProgressListener onFatFileProgressListener) {
        if (this.f65715f == null) {
            if (onFatFileProgressListener != null) {
                onFatFileProgressListener.onStop(22);
            }
        } else if (WatchFileUtil.isFileExist(str)) {
            jumpToUpdateResource(false, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.6
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.m62994w(((WatchBase) FatFsWatch.this).TAG, "replaceWatchFile", "onFailed ---> " + baseError);
                    OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                    if (onFatFileProgressListener2 != null) {
                        onFatFileProgressListener2.onStop(baseError.getSubCode());
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    FatFsWatch.this.f65715f.replaceFatFile(str, new WatchProgressHandler(FatFsWatch.this, 3, onFatFileProgressListener));
                }
            });
        } else if (onFatFileProgressListener != null) {
            onFatFileProgressListener.onStop(5);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void restoreWatchSystem(OnFatFileProgressListener onFatFileProgressListener) {
        if (onFatFileProgressListener == null) {
            C3552j.m15396a("OnFatFileProgressListener can not be empty.");
            return;
        }
        JL_Log.m62994w(this.TAG, "restoreWatchSystem", "start. progressListener = " + onFatFileProgressListener);
        m63082a(new OnFatFsInitListener() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.2
            @Override // com.jieli.jl_fatfs.interfaces.OnFatFsInitListener
            public void onInitFailed(int i10) {
                JL_Log.m62987e(((WatchBase) FatFsWatch.this).TAG, "restoreWatchSystem", "onInitFailed = " + i10);
            }

            @Override // com.jieli.jl_fatfs.interfaces.OnFatFsInitListener
            public void onInitOk() {
                JL_Log.m62990i(((WatchBase) FatFsWatch.this).TAG, "restoreWatchSystem", "onInitOk ---> ");
            }
        }, new WatchProgressHandler(this, 4, onFatFileProgressListener));
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.IWatchOp
    public void updateWatchResource(final String str, final OnUpdateResourceCallback onUpdateResourceCallback) {
        FatFileSystem fatFileSystem = this.f65715f;
        if (fatFileSystem != null) {
            fatFileSystem.listFatDir(WatchConstant.FAT_FS_ROOT, new OnFatFsOpResultListener() { // from class: com.jieli.jl_rcsp.watch.fatfs.a
                @Override // com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener
                public final void onResult(Object obj) {
                    this.f65742a.m63083a(onUpdateResourceCallback, str, (ArrayList) obj);
                }
            });
        } else if (onUpdateResourceCallback != null) {
            onUpdateResourceCallback.onError(22, FatUtil.getFatFsErrorCodeMsg(22));
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m63083a(OnUpdateResourceCallback onUpdateResourceCallback, String str, ArrayList arrayList) {
        if (arrayList == null) {
            if (onUpdateResourceCallback != null) {
                onUpdateResourceCallback.onError(24, FatUtil.getFatFsErrorCodeMsg(24));
                return;
            }
            return;
        }
        JL_Log.m62990i(this.TAG, "updateWatchResource", "listFatDir >> " + arrayList.size());
        if (this.f65716g == null) {
            UpdateResourceThread updateResourceThread = new UpdateResourceThread(this, str, onUpdateResourceCallback, new ThreadStateListener() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.3
                @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                public void onFinish(long j10) {
                    if (FatFsWatch.this.f65716g == null || FatFsWatch.this.f65716g.getId() != j10) {
                        return;
                    }
                    FatFsWatch.this.f65716g = null;
                }

                @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                public void onStart(long j10) {
                }
            });
            this.f65716g = updateResourceThread;
            updateResourceThread.start();
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m63084a(OnWatchOpCallback onWatchOpCallback, ArrayList arrayList) {
        if (arrayList == null) {
            onCallbackError(onWatchOpCallback, 24);
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onSuccess(arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m63057a(OnWatchOpCallback onWatchOpCallback, byte[] bArr) {
        if (bArr == null) {
            if (onWatchOpCallback != null) {
                onWatchOpCallback.onFailed(new BaseError(12289, "fatfs op error."));
            }
        } else if (onWatchOpCallback != null) {
            onWatchOpCallback.onSuccess(bArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m63085a(final String str, final boolean z10, final OnFatFileProgressListener onFatFileProgressListener) {
        createFileStart(FatUtil.getFatFilePath(this.f65715f.getCurBrowsePath(), str), (int) new File(str).length(), new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsWatch.9
            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onFailed(BaseError baseError) {
                OnFatFileProgressListener onFatFileProgressListener2 = onFatFileProgressListener;
                if (onFatFileProgressListener2 != null) {
                    onFatFileProgressListener2.onStop(baseError.getSubCode());
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
            public void onSuccess(Boolean bool) {
                FatFsWatch.this.f65715f.createFatFile(str, z10, new WatchProgressHandler(FatFsWatch.this, 1, onFatFileProgressListener));
            }
        });
    }
}
