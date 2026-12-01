package p585ql;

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
import com.jieli.watchtool.JLBluetoothHelper;
import com.jieli.watchtool.tool.watch.WatchManager;
import java.util.ArrayList;
import java.util.List;
import p467lq.C15836a;

/* JADX INFO: renamed from: ql.f0 */
/* JADX INFO: loaded from: classes5.dex */
public class C17732f0 {

    /* JADX INFO: renamed from: h */
    public static final String f90554h = "f0";

    /* JADX INFO: renamed from: i */
    public static C17732f0 f90555i;

    /* JADX INFO: renamed from: a */
    public FileBrowseManager f90556a;

    /* JADX INFO: renamed from: b */
    public SDCardBean f90557b;

    /* JADX INFO: renamed from: c */
    public Folder f90558c;

    /* JADX INFO: renamed from: e */
    public ITask f90560e;

    /* JADX INFO: renamed from: f */
    public b f90561f;

    /* JADX INFO: renamed from: d */
    public final List<FileStruct> f90559d = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final FileObserver f90562g = new a();

    /* JADX INFO: renamed from: ql.f0$a */
    public class a implements FileObserver {
        public a() {
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void OnFlayCallback(boolean z10) {
            if (C17732f0.this.f90561f != null) {
                C17732f0.this.f90561f.OnFlayCallback(z10);
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadFailed(int i10) {
            if (C17732f0.this.f90561f != null) {
                C17732f0.this.f90561f.onFileReadFailed(i10);
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadStart() {
            if (C17732f0.this.f90561f != null) {
                C17732f0.this.f90561f.onFileReadStart();
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReadStop(boolean z10) {
            if (C17732f0.this.f90561f != null) {
                C17732f0.this.f90561f.onFileReadStop(z10);
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onFileReceiver(List<FileStruct> list) {
            if (C17732f0.this.f90561f != null) {
                if (list.isEmpty()) {
                    C17732f0.this.f90561f.onFileReceiver(list);
                    return;
                }
                boolean zIsFile = list.get(0).isFile();
                C17732f0 c17732f0 = C17732f0.this;
                if (!zIsFile) {
                    c17732f0.f90561f.onFolderReceiver(list);
                } else {
                    c17732f0.f90559d.addAll(list);
                    C17732f0.this.f90561f.onFileReceiver(list);
                }
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.FileObserver
        public void onSdCardStatusChange(List<SDCardBean> list) {
            if (C17732f0.this.f90561f != null) {
                C17732f0.this.f90561f.onSdCardStatusChange(list);
            }
        }
    }

    /* JADX INFO: renamed from: ql.f0$b */
    public interface b {
        void OnFlayCallback(boolean z10);

        void onFileReadFailed(int i10);

        void onFileReadStart();

        void onFileReadStop(boolean z10);

        void onFileReceiver(List<FileStruct> list);

        void onFolderReceiver(List<FileStruct> list);

        void onSdCardStatusChange(List<SDCardBean> list);
    }

    /* JADX INFO: renamed from: h */
    public static C17732f0 m86447h() {
        if (f90555i == null) {
            synchronized (C17732f0.class) {
                try {
                    if (f90555i == null) {
                        f90555i = new C17732f0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f90555i;
    }

    /* JADX INFO: renamed from: c */
    public void m86448c(b bVar) {
        this.f90561f = bVar;
        FileBrowseManager fileBrowseManagerM86452g = m86452g();
        FileBrowseManager fileBrowseManager = this.f90556a;
        if (fileBrowseManager != null && fileBrowseManager != fileBrowseManagerM86452g) {
            fileBrowseManager.removeFileObserver(this.f90562g);
            C15836a.m80952d(f90554h).mo80953a("addFileObserver: 文件浏览实例已变化，从旧实例移除观察者", new Object[0]);
        }
        if (this.f90556a != fileBrowseManagerM86452g) {
            fileBrowseManagerM86452g.addFileObserver(this.f90562g);
            this.f90556a = fileBrowseManagerM86452g;
            C15836a.m80952d(f90554h).mo80953a("addFileObserver: 已挂载文件浏览观察者到当前实例: " + fileBrowseManagerM86452g, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m86449d(FileStruct fileStruct) {
        this.f90559d.clear();
        m86452g().appenBrowse(fileStruct, this.f90557b);
    }

    /* JADX INFO: renamed from: e */
    public void m86450e() {
        m86452g().cleanCache(this.f90557b);
    }

    /* JADX INFO: renamed from: f */
    public void m86451f(List<FileStruct> list, DeleteCallback deleteCallback) {
        m86452g().deleteFile(this.f90557b, list, false, deleteCallback);
    }

    /* JADX INFO: renamed from: g */
    public final FileBrowseManager m86452g() {
        return FileBrowseManager.getInstance();
    }

    /* JADX INFO: renamed from: i */
    public boolean m86453i() {
        return DeviceChoseUtil.getTargetDev() != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m86454j() {
        FileBrowseManager fileBrowseManagerM86452g = m86452g();
        return fileBrowseManagerM86452g.isInit() && fileBrowseManagerM86452g.getOnlineDev().size() >= 1;
    }

    /* JADX INFO: renamed from: k */
    public void m86455k() {
        m86452g().loadMore(this.f90557b);
    }

    /* JADX INFO: renamed from: l */
    public void m86456l(String str) {
        FileBrowseManager fileBrowseManagerM86452g = m86452g();
        int size = fileBrowseManagerM86452g.getOnlineDev().size();
        C15836a.m80952d(f90554h).mo80953a("%s: FileBrowseManager实例=%s, 已初始化=%b, 在线设备数=%d, DeviceChoseUtil目标设备=%s, JL已连接=%b", str, fileBrowseManagerM86452g, Boolean.valueOf(fileBrowseManagerM86452g.isInit()), Integer.valueOf(size), DeviceChoseUtil.getTargetDev(), Boolean.valueOf(JLBluetoothHelper.getInstance().getConnectDevice() != null));
    }

    /* JADX INFO: renamed from: m */
    public void m86457m() {
        FileBrowseManager fileBrowseManagerM86452g = m86452g();
        if (!fileBrowseManagerM86452g.isInit()) {
            C15836a.m80952d(f90554h).mo80954b("readFileList: FileBrowseManager 未初始化，跳过读取", new Object[0]);
            return;
        }
        List<SDCardBean> onlineDev = fileBrowseManagerM86452g.getOnlineDev();
        String str = f90554h;
        C15836a.m80952d(str).mo80953a("readFileList: FileBrowseManager 在线设备数=" + onlineDev.size(), new Object[0]);
        if (onlineDev.size() < 1) {
            C15836a.m80952d(str).mo80959n("readFileList: FileBrowseManager 没有在线设备，直接返回", new Object[0]);
            return;
        }
        SDCardBean sDCardBean = onlineDev.get(0);
        this.f90557b = sDCardBean;
        this.f90558c = fileBrowseManagerM86452g.getCurrentReadFile(sDCardBean);
        C15836a.m80952d(str).mo80953a("readFileList: sdCardBean=" + this.f90557b + ", currentFolder=" + this.f90558c, new Object[0]);
        fileBrowseManagerM86452g.loadMore(this.f90557b);
    }

    /* JADX INFO: renamed from: n */
    public void m86458n(b bVar) {
        this.f90561f = null;
        FileBrowseManager fileBrowseManagerM86452g = m86452g();
        fileBrowseManagerM86452g.removeFileObserver(this.f90562g);
        FileBrowseManager fileBrowseManager = this.f90556a;
        if (fileBrowseManager != null && fileBrowseManager != fileBrowseManagerM86452g) {
            fileBrowseManager.removeFileObserver(this.f90562g);
        }
        this.f90556a = null;
    }

    /* JADX INFO: renamed from: o */
    public void m86459o(String str, FileStruct fileStruct, TaskListener taskListener) {
        GetFileByNameTask getFileByNameTask = new GetFileByNameTask(WatchManager.getInstance(), new GetFileByNameTask.Param(this.f90557b.getDevHandler(), fileStruct.getName(), str, false));
        getFileByNameTask.setListener(taskListener);
        getFileByNameTask.start();
    }

    /* JADX INFO: renamed from: p */
    public void m86460p(String str, FileStruct fileStruct, TaskListener taskListener) {
        GetFileByClusterTask getFileByClusterTask = new GetFileByClusterTask(WatchManager.getInstance(), new GetFileByClusterTask.Param(this.f90557b.getDevHandler(), 0, fileStruct.getCluster(), str));
        getFileByClusterTask.setListener(taskListener);
        getFileByClusterTask.start();
    }

    /* JADX INFO: renamed from: q */
    public void m86461q(String str, TaskListener taskListener) {
        WatchManager watchManager = WatchManager.getInstance();
        m86452g().getOnlineDev();
        SDCardBean targetDev = DeviceChoseUtil.getTargetDev();
        if (targetDev == null) {
            return;
        }
        TransferTask.Param param = new TransferTask.Param();
        param.devHandler = targetDev.getDevHandler();
        TransferTask transferTask = new TransferTask(watchManager, str, param);
        this.f90560e = transferTask;
        transferTask.setListener(taskListener);
        if (this.f90560e.isRun()) {
            return;
        }
        this.f90560e.start();
    }

    /* JADX INFO: renamed from: r */
    public void m86462r(String str, TaskListener taskListener) {
        WatchManager watchManager = WatchManager.getInstance();
        SDCardBean targetDev = null;
        for (SDCardBean sDCardBean : m86452g().getOnlineDev()) {
            if (sDCardBean.getName().contains("SD Card 1")) {
                targetDev = sDCardBean;
            }
        }
        if (targetDev == null) {
            targetDev = DeviceChoseUtil.getTargetDev();
        }
        if (targetDev == null) {
            String str2 = f90554h;
            C15836a.m80952d(str2).mo80954b(str2, "杰里文件传输 ERROR -> sdCardBean is NULL");
            return;
        }
        ITask iTask = this.f90560e;
        if (iTask != null && iTask.isRun()) {
            String str3 = f90554h;
            C15836a.m80952d(str3).mo80954b(str3, "杰里正在传输文件中！");
            return;
        }
        TransferTask.Param param = new TransferTask.Param();
        param.devHandler = targetDev.getDevHandler();
        TransferTask transferTask = new TransferTask(watchManager, str, param);
        this.f90560e = transferTask;
        transferTask.setListener(taskListener);
        this.f90560e.start();
    }

    /* JADX INFO: renamed from: s */
    public void m86463s() {
        ITask iTask = this.f90560e;
        if (iTask == null) {
            Log.d(f90554h, "stopSendFile: 没有发送文件");
        } else if (iTask.isRun()) {
            this.f90560e.cancel((byte) 1);
        } else {
            Log.d(f90554h, "stopSendFile: 发送文件结束");
        }
    }

    /* JADX INFO: renamed from: t */
    public void m86464t() {
        FileBrowseManager fileBrowseManagerM86452g = m86452g();
        FileBrowseManager fileBrowseManager = this.f90556a;
        if (fileBrowseManager != null && fileBrowseManager != fileBrowseManagerM86452g) {
            fileBrowseManager.removeFileObserver(this.f90562g);
        }
        if (this.f90556a == fileBrowseManagerM86452g) {
            this.f90556a = null;
        }
        C17762r.f90892k1.m86958a().m86936u3();
    }
}
