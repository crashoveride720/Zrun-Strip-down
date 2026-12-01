package com.qix.library.legacysdk.internal.transfer;

import android.util.Log;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.DeleteCallback;
import com.jieli.jl_filebrowse.interfaces.FileObserver;
import com.jieli.jl_filebrowse.util.DeviceChoseUtil;
import com.jieli.jl_rcsp.task.GetFileByClusterTask;
import com.jieli.jl_rcsp.task.GetFileByNameTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.watchtool.tool.watch.WatchManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class JieLiFileOperate {
    private static final String TAG = "JieLiFileOperate";
    private static JieLiFileOperate instance;
    private Folder currentFolder;
    private ReadFileListener mReadFileListener;
    private SDCardBean sdCardBean;
    private ITask task;
    private final List<FileStruct> fileList = new ArrayList();
    private final FileObserver fileObserver = new FileObserver() { // from class: com.qix.library.legacysdk.internal.transfer.JieLiFileOperate.1
        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void OnFlayCallback(boolean z10) {
            if (JieLiFileOperate.this.mReadFileListener != null) {
                JieLiFileOperate.this.mReadFileListener.OnFlayCallback(z10);
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadFailed(int i10) {
            if (JieLiFileOperate.this.mReadFileListener != null) {
                JieLiFileOperate.this.mReadFileListener.onFileReadFailed(i10);
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadStart() {
            if (JieLiFileOperate.this.mReadFileListener != null) {
                JieLiFileOperate.this.mReadFileListener.onFileReadStart();
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadStop(boolean z10) {
            if (JieLiFileOperate.this.mReadFileListener != null) {
                JieLiFileOperate.this.mReadFileListener.onFileReadStop(z10);
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReceiver(List<FileStruct> list) {
            if (JieLiFileOperate.this.mReadFileListener != null) {
                if (list.isEmpty()) {
                    JieLiFileOperate.this.mReadFileListener.onFileReceiver(list);
                    return;
                }
                boolean zIsFile = list.get(0).isFile();
                JieLiFileOperate jieLiFileOperate = JieLiFileOperate.this;
                if (!zIsFile) {
                    jieLiFileOperate.mReadFileListener.onFolderReceiver(list);
                } else {
                    jieLiFileOperate.fileList.addAll(list);
                    JieLiFileOperate.this.mReadFileListener.onFileReceiver(list);
                }
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onSdCardStatusChange(List<SDCardBean> list) {
            if (JieLiFileOperate.this.mReadFileListener != null) {
                JieLiFileOperate.this.mReadFileListener.onSdCardStatusChange(list);
            }
        }
    };
    private final FileBrowseManager fileBrowseManager = FileBrowseManager.getInstance();

    public interface ReadFileListener {
        void OnFlayCallback(boolean z10);

        void onFileReadFailed(int i10);

        void onFileReadStart();

        void onFileReadStop(boolean z10);

        void onFileReceiver(List<FileStruct> list);

        void onFolderReceiver(List<FileStruct> list);

        void onSdCardStatusChange(List<SDCardBean> list);
    }

    private JieLiFileOperate() {
    }

    public static JieLiFileOperate getInstance() {
        if (instance == null) {
            synchronized (JieLiFileOperate.class) {
                try {
                    if (instance == null) {
                        instance = new JieLiFileOperate();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public void addFileObserver(ReadFileListener readFileListener) {
        this.mReadFileListener = readFileListener;
        this.fileBrowseManager.addFileObserver(this.fileObserver);
    }

    public void backBrowse() {
        this.fileList.clear();
        this.fileBrowseManager.backBrowse(this.sdCardBean, true);
    }

    public void browseNext(int i10) {
        this.fileList.clear();
        this.fileBrowseManager.appenBrowse(this.currentFolder.getChildFileStructs().get(i10), this.sdCardBean);
    }

    public void cleanCache() {
        this.fileBrowseManager.cleanCache(this.sdCardBean);
    }

    public void deleteFile(List<FileStruct> list, DeleteCallback deleteCallback) {
        this.fileBrowseManager.deleteFile(this.sdCardBean, list, false, deleteCallback);
    }

    public Folder getCurrentFolder() {
        return this.currentFolder;
    }

    public List<FileStruct> getFileStructList() {
        return this.fileList;
    }

    public SDCardBean getSdCardBean() {
        return this.sdCardBean;
    }

    public void loadMore() {
        this.fileBrowseManager.loadMore(this.sdCardBean);
    }

    public void readFileList() {
        List<SDCardBean> onlineDev = this.fileBrowseManager.getOnlineDev();
        if (onlineDev.size() < 1) {
            return;
        }
        SDCardBean sDCardBean = onlineDev.get(0);
        this.sdCardBean = sDCardBean;
        this.currentFolder = this.fileBrowseManager.getCurrentReadFile(sDCardBean);
        this.fileBrowseManager.loadMore(this.sdCardBean);
    }

    public void removeFileObserver(ReadFileListener readFileListener) {
        this.mReadFileListener = null;
        this.fileBrowseManager.removeFileObserver(this.fileObserver);
    }

    public void startReadFile(String str, FileStruct fileStruct, TaskListener taskListener) {
        GetFileByNameTask getFileByNameTask = new GetFileByNameTask(WatchManager.getInstance(), new GetFileByNameTask.Param(this.sdCardBean.getDevHandler(), fileStruct.getName(), str, false));
        getFileByNameTask.setListener(taskListener);
        getFileByNameTask.start();
    }

    public void startReadFileByCluster(String str, FileStruct fileStruct, TaskListener taskListener) {
        GetFileByClusterTask getFileByClusterTask = new GetFileByClusterTask(WatchManager.getInstance(), new GetFileByClusterTask.Param(this.sdCardBean.getDevHandler(), 0, fileStruct.getCluster(), str));
        getFileByClusterTask.setListener(taskListener);
        getFileByClusterTask.start();
    }

    public void startSendFile(String str, TaskListener taskListener, boolean z10) {
        WatchManager watchManager = WatchManager.getInstance();
        SDCardBean targetDev = DeviceChoseUtil.getTargetDev();
        if (targetDev == null) {
            Log.e(TAG, "杰里文件传输 ERROR -> sdCardBean is NULL");
            return;
        }
        TransferTask.Param param = new TransferTask.Param();
        param.devHandler = targetDev.getDevHandler();
        param.isOtherEncode = z10;
        TransferTask transferTask = new TransferTask(watchManager, str, param);
        this.task = transferTask;
        transferTask.setListener(taskListener);
        if (this.task.isRun()) {
            return;
        }
        this.task.start();
    }

    public void startSendFile1(String str, TaskListener taskListener) {
        WatchManager watchManager = WatchManager.getInstance();
        SDCardBean targetDev = null;
        for (SDCardBean sDCardBean : this.fileBrowseManager.getOnlineDev()) {
            if (sDCardBean.getName().contains("SD Card 1")) {
                targetDev = sDCardBean;
            }
        }
        if (targetDev == null) {
            targetDev = DeviceChoseUtil.getTargetDev();
        }
        if (targetDev == null) {
            Log.e(TAG, "杰里文件传输 ERROR -> sdCardBean is NULL");
            return;
        }
        ITask iTask = this.task;
        if (iTask != null && iTask.isRun()) {
            Log.e(TAG, "杰里正在传输文件中！");
            return;
        }
        TransferTask.Param param = new TransferTask.Param();
        param.devHandler = targetDev.getDevHandler();
        TransferTask transferTask = new TransferTask(watchManager, str, param);
        this.task = transferTask;
        transferTask.setListener(taskListener);
        this.task.start();
    }

    public void stopSendFile() {
        ITask iTask = this.task;
        if (iTask == null) {
            Log.d(TAG, "stopSendFile: 没有发送文件");
        } else if (iTask.isRun()) {
            this.task.cancel((byte) 1);
        } else {
            Log.d(TAG, "stopSendFile: 发送文件结束");
        }
    }

    public void browseNext(FileStruct fileStruct) {
        this.fileList.clear();
        this.fileBrowseManager.appenBrowse(fileStruct, this.sdCardBean);
    }

    public void startSendFile(String str, TaskListener taskListener) {
        WatchManager watchManager = WatchManager.getInstance();
        SDCardBean targetDev = DeviceChoseUtil.getTargetDev();
        if (targetDev == null) {
            return;
        }
        TransferTask.Param param = new TransferTask.Param();
        param.devHandler = targetDev.getDevHandler();
        TransferTask transferTask = new TransferTask(watchManager, str, param);
        this.task = transferTask;
        transferTask.setListener(taskListener);
        if (this.task.isRun()) {
            return;
        }
        this.task.start();
    }
}
