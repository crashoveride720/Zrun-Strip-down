package com.jieli.watchtool.tool.watch;

import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import com.jieli.jl_fatfs.model.FatFile;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.impl.WatchOpImpl;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.watchtool.data.bean.WatchInfo;
import com.jieli.watchtool.util.AppUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GetWatchMsgTask extends Thread {
    private static final String TAG = "GetWatchMsgTask";
    private volatile boolean isLock;
    private final OnWatchOpCallback<ArrayList<WatchInfo>> mCallback;
    private final ThreadStateListener mStateListener;
    private final WatchOpImpl mWatchOp;
    private final List<FatFile> taskList;
    private final ArrayList<WatchInfo> watchList = new ArrayList<>();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Object mLock = new Object();

    public GetWatchMsgTask(WatchOpImpl watchOpImpl, List<FatFile> list, OnWatchOpCallback<ArrayList<WatchInfo>> onWatchOpCallback, ThreadStateListener threadStateListener) {
        this.mWatchOp = watchOpImpl;
        this.taskList = list;
        this.mCallback = onWatchOpCallback;
        this.mStateListener = threadStateListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$run$0() {
        boolean zIsEmpty = this.watchList.isEmpty();
        OnWatchOpCallback<ArrayList<WatchInfo>> onWatchOpCallback = this.mCallback;
        if (zIsEmpty) {
            onWatchOpCallback.onFailed(new BaseError(12288, "request watch message failed."));
        } else {
            onWatchOpCallback.onSuccess(this.watchList);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        ThreadStateListener threadStateListener = this.mStateListener;
        if (threadStateListener != null) {
            threadStateListener.onStart(getId());
        }
        List<FatFile> list = this.taskList;
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (this.mLock) {
            for (final FatFile fatFile : this.taskList) {
                this.isLock = false;
                this.mWatchOp.getWatchMessage(fatFile.getPath(), new OnWatchOpCallback<String>() { // from class: com.jieli.watchtool.tool.watch.GetWatchMsgTask.1
                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onFailed(BaseError baseError) {
                        synchronized (GetWatchMsgTask.this.mLock) {
                            try {
                                if (GetWatchMsgTask.this.isLock) {
                                    GetWatchMsgTask.this.mLock.notify();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                    public void onSuccess(final String str) {
                        JL_Log.m62989i(GetWatchMsgTask.TAG, "getWatchMessage >>> -onSuccess- result = " + str + ", path = " + fatFile.getPath());
                        GetWatchMsgTask.this.mWatchOp.getCustomWatchBgInfo(fatFile.getPath(), new OnWatchOpCallback<String>() { // from class: com.jieli.watchtool.tool.watch.GetWatchMsgTask.1.1
                            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                            public void onFailed(BaseError baseError) {
                                synchronized (GetWatchMsgTask.this.mLock) {
                                    try {
                                        if (GetWatchMsgTask.this.isLock) {
                                            GetWatchMsgTask.this.mLock.notify();
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }

                            @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                            public void onSuccess(String str2) {
                                JL_Log.m62993w(GetWatchMsgTask.TAG, "getCustomWatchBgInfo >>> -onSuccess- result = " + str2 + ", path = " + fatFile.getPath());
                                if (!"null".equals(str2)) {
                                    str2 = WatchConstant.FAT_FS_ROOT + AppUtil.getFileNameByPath(str2).toUpperCase();
                                }
                                GetWatchMsgTask.this.watchList.add(new WatchInfo().setName(fatFile.getName()).setFatFile(fatFile).setVersion(str).setSize(fatFile.getSize() * PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM).setStatus(1).setCustomBgFatPath(str2));
                                synchronized (GetWatchMsgTask.this.mLock) {
                                    try {
                                        if (GetWatchMsgTask.this.isLock) {
                                            GetWatchMsgTask.this.mLock.notify();
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        });
                    }
                });
                this.isLock = true;
                try {
                    this.mLock.wait();
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                    this.isLock = false;
                }
            }
            if (this.mCallback != null) {
                this.mHandler.post(new Runnable() { // from class: com.jieli.watchtool.tool.watch.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f65800a.lambda$run$0();
                    }
                });
            }
        }
        ThreadStateListener threadStateListener2 = this.mStateListener;
        if (threadStateListener2 != null) {
            threadStateListener2.onFinish(getId());
        }
    }
}
