package hm;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.baidu.platform.comapi.UIMsg;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.DeleteCallback;
import com.jieli.jl_rcsp.task.TaskListener;
import com.qix.library.bean.PictureSize;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.utils.ALog;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p376hl.C14381a;
import p409j8.C14787i;
import p525ol.InterfaceC16898a;
import p585ql.C17732f0;
import p789zl.C21292h;
import p789zl.C21297j;
import p789zl.C21320u0;
import p789zl.C21321v;
import p789zl.C21329z;

/* JADX INFO: renamed from: hm.k */
/* JADX INFO: loaded from: classes5.dex */
public class C14392k implements InterfaceC14383b {

    /* JADX INFO: renamed from: L */
    public static final String f79143L = "k";

    /* JADX INFO: renamed from: J */
    public PictureSize f79153J;

    /* JADX INFO: renamed from: a */
    public InterfaceC14384c f79155a;

    /* JADX INFO: renamed from: c */
    public C17732f0 f79157c;

    /* JADX INFO: renamed from: w */
    public int f79177w;

    /* JADX INFO: renamed from: b */
    public BTCommandManager f79156b = null;

    /* JADX INFO: renamed from: d */
    public final String f79158d = "PHOTOS";

    /* JADX INFO: renamed from: e */
    public final String f79159e = "NORMAL";

    /* JADX INFO: renamed from: f */
    public final String f79160f = "PREVIEW";

    /* JADX INFO: renamed from: g */
    public final List<FileStruct> f79161g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final List<FileStruct> f79162h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final List<FileStruct> f79163i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final List<String> f79164j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public boolean f79165k = false;

    /* JADX INFO: renamed from: l */
    public int f79166l = 0;

    /* JADX INFO: renamed from: m */
    public int f79167m = 0;

    /* JADX INFO: renamed from: n */
    public final int f79168n = 0;

    /* JADX INFO: renamed from: o */
    public final int f79169o = 1;

    /* JADX INFO: renamed from: p */
    public final int f79170p = 2;

    /* JADX INFO: renamed from: q */
    public final int f79171q = 3;

    /* JADX INFO: renamed from: r */
    public final int f79172r = 4;

    /* JADX INFO: renamed from: s */
    public final int f79173s = 5;

    /* JADX INFO: renamed from: t */
    public final int f79174t = 6;

    /* JADX INFO: renamed from: u */
    public final int f79175u = 7;

    /* JADX INFO: renamed from: v */
    public final int f79176v = 8;

    /* JADX INFO: renamed from: x */
    public int f79178x = 0;

    /* JADX INFO: renamed from: y */
    public int f79179y = 0;

    /* JADX INFO: renamed from: z */
    public boolean f79180z = false;

    /* JADX INFO: renamed from: A */
    public final Handler f79144A = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: B */
    public String f79145B = "";

    /* JADX INFO: renamed from: C */
    public String f79146C = "";

    /* JADX INFO: renamed from: D */
    public byte f79147D = 0;

    /* JADX INFO: renamed from: E */
    public final C17732f0.b f79148E = new d();

    /* JADX INFO: renamed from: F */
    public final C21320u0 f79149F = new C21320u0();

    /* JADX INFO: renamed from: G */
    public final C21320u0 f79150G = new C21320u0();

    /* JADX INFO: renamed from: H */
    public final C21320u0.b f79151H = new C21320u0.b() { // from class: hm.g
        @Override // p789zl.C21320u0.b
        public final void run() {
            this.f79139a.m75249P();
        }
    };

    /* JADX INFO: renamed from: I */
    public final C21320u0.b f79152I = new C21320u0.b() { // from class: hm.h
        @Override // p789zl.C21320u0.b
        public final void run() {
            this.f79140a.m75250Q();
        }
    };

    /* JADX INFO: renamed from: K */
    public final InterfaceC16898a f79154K = new f();

    /* JADX INFO: renamed from: hm.k$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ void m75258b() {
            C14392k.this.m75254U();
        }

        /* JADX WARN: Code duplicated, block: B:53:0x02f2  */
        /* JADX WARN: Code duplicated, block: B:54:0x0314 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:55:0x0316  */
        /* JADX WARN: Code duplicated, block: B:56:0x0348  */
        /* JADX WARN: Instruction removed from duplicated block: B:55:0x0316, please report this as an issue */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    int i10 = message.arg1;
                    ALog.m63850d(C14392k.f79143L, "WHAT_FOLDER_READ: stepAtFolderRead=" + i10 + ", folderList.size=" + C14392k.this.f79161g.size());
                    FileStruct fileStruct = null;
                    if (i10 == 1) {
                        FileStruct fileStruct2 = null;
                        for (FileStruct fileStruct3 : C14392k.this.f79161g) {
                            ALog.m63850d(C14392k.f79143L, "===== ROOT fileStruct = " + fileStruct3);
                            String name = fileStruct3.getName();
                            if ("PHOTOS".equals(name)) {
                                fileStruct = fileStruct3;
                                if (fileStruct != null) {
                                    C14392k.this.f79167m = 2;
                                    ALog.m63850d(C14392k.f79143L, "找到 PHOTOS 文件夹，进入");
                                    C14392k.this.f79157c.m86449d(fileStruct);
                                    C14392k.this.f79157c.m86455k();
                                } else if (fileStruct2 != null) {
                                    C14392k.this.f79167m = 2;
                                    ALog.m63850d(C14392k.f79143L, "未找到 PHOTOS，兜底进入文件夹: " + fileStruct2.getName());
                                    C14392k.this.f79157c.m86449d(fileStruct2);
                                    C14392k.this.f79157c.m86455k();
                                } else {
                                    ALog.m63850d(C14392k.f79143L, "根目录没有文件夹，返回空列表");
                                    C14392k.this.f79167m = 0;
                                    C14392k c14392k = C14392k.this;
                                    c14392k.m75246M(c14392k.f79162h);
                                }
                                break;
                            } else {
                                if (fileStruct2 == null) {
                                    fileStruct2 = fileStruct3;
                                }
                                String lowerCase = name.toLowerCase();
                                if (lowerCase.contains("photo") || lowerCase.contains("dcim") || lowerCase.contains("image") || lowerCase.contains("picture")) {
                                    fileStruct2 = fileStruct3;
                                }
                            }
                        }
                        if (fileStruct != null) {
                            C14392k.this.f79167m = 2;
                            ALog.m63850d(C14392k.f79143L, "找到 PHOTOS 文件夹，进入");
                            C14392k.this.f79157c.m86449d(fileStruct);
                            C14392k.this.f79157c.m86455k();
                        } else if (fileStruct2 != null) {
                            C14392k.this.f79167m = 2;
                            ALog.m63850d(C14392k.f79143L, "未找到 PHOTOS，兜底进入文件夹: " + fileStruct2.getName());
                            C14392k.this.f79157c.m86449d(fileStruct2);
                            C14392k.this.f79157c.m86455k();
                        } else {
                            ALog.m63850d(C14392k.f79143L, "根目录没有文件夹，返回空列表");
                            C14392k.this.f79167m = 0;
                            C14392k c14392k2 = C14392k.this;
                            c14392k2.m75246M(c14392k2.f79162h);
                        }
                    } else if (i10 == 2) {
                        FileStruct fileStruct4 = null;
                        for (FileStruct fileStruct5 : C14392k.this.f79161g) {
                            ALog.m63850d(C14392k.f79143L, "===== PHOTOS fileStruct = " + fileStruct5);
                            String name2 = fileStruct5.getName();
                            if ("NORMAL".equals(name2)) {
                                fileStruct = fileStruct5;
                            } else if ("PREVIEW".equals(name2)) {
                                fileStruct4 = fileStruct5;
                            }
                        }
                        if (fileStruct != null) {
                            C14392k.this.f79167m = 3;
                            ALog.m63850d(C14392k.f79143L, "找到 NORMAL 子文件夹，进入");
                            C14392k.this.f79157c.m86449d(fileStruct);
                            C14392k.this.f79157c.m86455k();
                        } else if (fileStruct4 != null) {
                            C14392k.this.f79167m = 3;
                            ALog.m63850d(C14392k.f79143L, "未找到 NORMAL，兜底进入 PREVIEW 子文件夹");
                            C14392k.this.f79157c.m86449d(fileStruct4);
                            C14392k.this.f79157c.m86455k();
                        } else {
                            ALog.m63850d(C14392k.f79143L, "PHOTOS 下没有 NORMAL/PREVIEW 子文件夹，返回空列表");
                            C14392k.this.f79167m = 0;
                            C14392k c14392k3 = C14392k.this;
                            c14392k3.m75246M(c14392k3.f79162h);
                        }
                    } else {
                        ALog.m63854w(C14392k.f79143L, "WHAT_FOLDER_READ: 未知步骤 " + i10 + "，忽略");
                    }
                    break;
                case 1:
                    C14392k.this.f79155a.mo75187b(message.arg1, (String) message.obj);
                    C14392k.this.f79149F.m99370a(20000L, C14392k.this.f79151H);
                    break;
                case 2:
                    C14392k.this.f79149F.m99371b();
                    C14392k.this.f79155a.mo75186a();
                    C14392k c14392k4 = C14392k.this;
                    c14392k4.f79147D = (byte) (c14392k4.f79147D + 1);
                    c14392k4.f79144A.postDelayed(new Runnable() { // from class: hm.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f79142a.m75258b();
                        }
                    }, 300L);
                    break;
                case 3:
                    C14392k.this.f79149F.m99371b();
                    C14392k.this.f79155a.mo75186a();
                    C14392k c14392k5 = C14392k.this;
                    c14392k5.f79147D = (byte) 0;
                    c14392k5.f79155a.mo75189e(MyApp.f69527f.m66896a().getString(R.string.transfer_fail));
                    break;
                case 4:
                    C14392k.this.f79161g.clear();
                    C14392k.this.f79162h.clear();
                    C14392k.this.f79163i.clear();
                    C14392k.this.f79167m = 1;
                    C14392k.this.f79157c.m86450e();
                    ALog.m63850d(C14392k.f79143L, "WHAT_READ_DEVICE_FILE: 重新读取设备相册，currentStep=ROOT，等待刷新 = " + C14392k.this.f79165k + "，重试次数 = " + C14392k.this.f79166l);
                    C14392k.this.m75253T();
                    break;
                case 5:
                    C14392k.this.f79155a.mo75189e((String) message.obj);
                    break;
                case 6:
                    C14392k.this.f79155a.mo75189e(MyApp.f69527f.m66896a().getString(R.string.transfer_success));
                    C14392k.this.f79155a.mo75186a();
                    C14392k.this.f79155a.mo75191h(message.arg1);
                    break;
                case 7:
                    ALog.m63851e(C14392k.f79143L, "读取设备相册超时");
                    if (C14392k.this.f79180z) {
                        ALog.m63850d(C14392k.f79143L, "WHAT_LOAD_TIMEOUT: 仍在等待在线设备，由轮询逻辑处理最终超时");
                        return;
                    }
                    C14392k.this.f79167m = 0;
                    C14392k c14392k6 = C14392k.this;
                    c14392k6.m75246M(c14392k6.f79162h);
                    break;
                    break;
                case 8:
                    if (C14392k.this.f79180z) {
                        C14392k.this.f79178x++;
                        C14392k.this.f79157c.m86456l("WHAT_WAIT_ONLINE_DEVICE_RETRY-" + C14392k.this.f79178x);
                        ALog.m63850d(C14392k.f79143L, "WHAT_WAIT_ONLINE_DEVICE_RETRY: 第 " + C14392k.this.f79178x + " 次检查文件浏览就绪");
                        if (C14392k.this.f79157c.m86454j()) {
                            ALog.m63850d(C14392k.f79143L, "WHAT_WAIT_ONLINE_DEVICE_RETRY: 文件浏览已就绪，开始读取");
                            C14392k.this.m75253T();
                        } else if (C14392k.this.f79178x >= 25) {
                            ALog.m63851e(C14392k.f79143L, "WHAT_WAIT_ONLINE_DEVICE_RETRY: 等待文件浏览就绪超时");
                            C14392k.this.f79180z = false;
                            C14392k.this.f79167m = 0;
                            C14392k c14392k7 = C14392k.this;
                            c14392k7.m75246M(c14392k7.f79162h);
                            C14392k.this.f79155a.mo75189e(MyApp.f69527f.m66896a().getString(R.string.album_device_not_ready));
                        } else {
                            if (C14392k.this.f79178x == 3 && C14392k.this.f79157c.m86453i() && C14392k.this.f79179y < 1) {
                                C14392k.this.f79179y++;
                                ALog.m63854w(C14392k.f79143L, "WHAT_WAIT_ONLINE_DEVICE_RETRY: 等待 3000ms 文件浏览未就绪，触发杰里蓝牙重连，尝试次数 = " + C14392k.this.f79179y);
                                C14392k.this.f79157c.m86464t();
                                C14392k.this.f79155a.mo75189e(MyApp.f69527f.m66896a().getString(R.string.album_reconnecting_device_file_service));
                            }
                            C14392k.this.f79144A.sendEmptyMessageDelayed(8, 800L);
                        }
                    } else {
                        ALog.m63850d(C14392k.f79143L, "WHAT_WAIT_ONLINE_DEVICE_RETRY: 已取消等待，忽略");
                    }
                    break;
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: hm.k$b */
    public class b implements DeleteCallback {
        public b() {
        }

        @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
        public void onError(int i10, FileStruct fileStruct) {
            Log.e(C14392k.f79143L, "onError: i = " + i10 + ",fileStruct = " + fileStruct);
            C14392k.this.m75252S(0);
        }

        @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
        public void onFinish() {
            Log.e(C14392k.f79143L, "onFinish: ");
            ALog.m63850d(C14392k.f79143L, "deleteDeviceFile: 删除完成重新读取文件");
            if (C14392k.this.f79162h.isEmpty()) {
                C14392k c14392k = C14392k.this;
                c14392k.m75246M(c14392k.f79162h);
            }
            C14392k.this.f79144A.sendEmptyMessage(4);
            C14392k.this.m75252S(0);
        }

        @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
        public void onSuccess(FileStruct fileStruct) {
            Log.e(C14392k.f79143L, "onSuccess: fileStruct = " + fileStruct);
            Message message = new Message();
            message.what = 5;
            message.obj = "删除成功";
            C14392k.this.f79144A.sendMessage(message);
        }
    }

    /* JADX INFO: renamed from: hm.k$c */
    public class c implements TaskListener {
        public c() {
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            Log.e(C14392k.f79143L, "onBegin:");
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            Log.e(C14392k.f79143L, "onCancel: i = " + i10);
            C14392k.this.m75252S(0);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            C14392k.this.f79144A.sendEmptyMessage(3);
            C14392k.this.m75252S(0);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            Log.e(C14392k.f79143L, "onFinish:");
            C14392k.this.f79144A.sendEmptyMessage(2);
            if (C14392k.this.f79147D == 1) {
                ALog.m63850d(C14392k.f79143L, "发送图片完成，启动相册刷新重试机制，预期文件 = " + C14392k.this.f79164j);
                C14392k.this.f79165k = true;
                C14392k.this.f79166l = 0;
                C14392k.this.f79144A.sendEmptyMessage(4);
                Message message = new Message();
                message.what = 5;
                message.obj = MyApp.f69527f.m66896a().getString(R.string.transfer_success);
                C14392k.this.f79144A.sendMessage(message);
            }
            C14392k.this.m75252S(0);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            Log.e(C14392k.f79143L, "onProgress: progress = " + i10);
            String str = MyApp.f69527f.m66896a().getString(R.string.album_adding_photo_progress) + " " + i10 + "%";
            Message message = new Message();
            message.what = 1;
            message.arg1 = i10;
            message.obj = str;
            C14392k.this.f79144A.sendMessage(message);
        }
    }

    /* JADX INFO: renamed from: hm.k$d */
    public class d implements C17732f0.b {
        public d() {
        }

        @Override // p585ql.C17732f0.b
        public void OnFlayCallback(boolean z10) {
            ALog.m63850d(C14392k.f79143L, "---------------OnFlayCallback ");
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadFailed(int i10) {
            ALog.m63850d(C14392k.f79143L, "---------------onFileReadFailed reason=" + i10 + ", currentStep=" + C14392k.this.f79167m);
            if (C14392k.this.f79167m == 3) {
                C14392k.this.f79167m = 0;
                C14392k c14392k = C14392k.this;
                c14392k.m75246M(c14392k.f79162h);
            }
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadStart() {
            ALog.m63850d(C14392k.f79143L, "---------------onFileReadStart ");
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadStop(boolean z10) {
            ALog.m63850d(C14392k.f79143L, "---------------onFileReadStop currentStep=" + C14392k.this.f79167m + ", isEnd=" + z10);
            if (C14392k.this.f79167m == 3) {
                C14392k.this.f79167m = 0;
                C14392k c14392k = C14392k.this;
                c14392k.m75246M(c14392k.f79162h);
            }
        }

        @Override // p585ql.C17732f0.b
        public void onFileReceiver(List<FileStruct> list) {
            ALog.m63850d(C14392k.f79143L, "---------------onFileReceiver currentStep=" + C14392k.this.f79167m + ", size=" + list.size());
            ArrayList<FileStruct> arrayList = new ArrayList();
            for (FileStruct fileStruct : list) {
                ALog.m63850d(C14392k.f79143L, "读取到内容 fileStruct = " + fileStruct);
                arrayList.add(fileStruct);
            }
            if (C14392k.this.f79167m == 1) {
                ALog.m63850d(C14392k.f79143L, "onFileReceiver ROOT: 直接收到文件列表 size=" + arrayList.size());
                C14392k.this.f79167m = 0;
                C14392k.this.f79162h.addAll(arrayList);
                C14392k c14392k = C14392k.this;
                c14392k.m75246M(c14392k.f79162h);
                return;
            }
            if (C14392k.this.f79167m != 2) {
                if (C14392k.this.f79167m == 3) {
                    if (!arrayList.isEmpty()) {
                        ALog.m63850d(C14392k.f79143L, "onFileReceiver NORMAL: 收到图片 size=" + arrayList.size() + ", total=" + (C14392k.this.f79162h.size() + arrayList.size()));
                        C14392k.this.f79162h.addAll(arrayList);
                        C14392k c14392k2 = C14392k.this;
                        c14392k2.m75246M(c14392k2.f79162h);
                        C14392k.this.f79157c.m86455k();
                        return;
                    }
                    ALog.m63850d(C14392k.f79143L, "onFileReceiver NORMAL: 空列表");
                    boolean zIsEmpty = C14392k.this.f79162h.isEmpty();
                    C14392k c14392k3 = C14392k.this;
                    if (zIsEmpty) {
                        c14392k3.f79167m = 0;
                        C14392k c14392k4 = C14392k.this;
                        c14392k4.m75246M(c14392k4.f79162h);
                        return;
                    } else {
                        c14392k3.f79167m = 0;
                        C14392k c14392k5 = C14392k.this;
                        c14392k5.m75246M(c14392k5.f79162h);
                        return;
                    }
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            FileStruct fileStruct2 = null;
            FileStruct fileStruct3 = null;
            for (FileStruct fileStruct4 : arrayList) {
                if (fileStruct4.isFile()) {
                    arrayList2.add(fileStruct4);
                } else if ("NORMAL".equals(fileStruct4.getName())) {
                    fileStruct2 = fileStruct4;
                } else if ("PREVIEW".equals(fileStruct4.getName())) {
                    fileStruct3 = fileStruct4;
                }
            }
            if (fileStruct2 != null) {
                C14392k.this.f79167m = 3;
                ALog.m63850d(C14392k.f79143L, "onFileReceiver PHOTOS: 找到 NORMAL，进入");
                C14392k.this.f79157c.m86449d(fileStruct2);
                C14392k.this.f79157c.m86455k();
                return;
            }
            if (fileStruct3 != null) {
                C14392k.this.f79167m = 3;
                ALog.m63850d(C14392k.f79143L, "onFileReceiver PHOTOS: 未找到 NORMAL，兜底进入 PREVIEW");
                C14392k.this.f79157c.m86449d(fileStruct3);
                C14392k.this.f79157c.m86455k();
                return;
            }
            if (arrayList2.isEmpty()) {
                ALog.m63850d(C14392k.f79143L, "onFileReceiver PHOTOS: 空目录");
                C14392k.this.f79167m = 0;
                C14392k c14392k6 = C14392k.this;
                c14392k6.m75246M(c14392k6.f79162h);
                return;
            }
            ALog.m63850d(C14392k.f79143L, "onFileReceiver PHOTOS: 无 NORMAL/PREVIEW，直接文件 size=" + arrayList2.size());
            C14392k.this.f79167m = 0;
            C14392k.this.f79162h.addAll(arrayList2);
            C14392k c14392k7 = C14392k.this;
            c14392k7.m75246M(c14392k7.f79162h);
        }

        @Override // p585ql.C17732f0.b
        public void onFolderReceiver(List<FileStruct> list) {
            ALog.m63850d(C14392k.f79143L, "---------------onFolderReceiver currentStep=" + C14392k.this.f79167m + " ---------------");
            for (FileStruct fileStruct : list) {
                ALog.m63850d(C14392k.f79143L, "读取到文件夹 fileStruct = " + fileStruct);
            }
            C14392k.this.f79161g.clear();
            C14392k.this.f79161g.addAll(list);
            Message message = new Message();
            message.what = 0;
            message.arg1 = C14392k.this.f79167m;
            C14392k.this.f79144A.sendMessage(message);
        }

        @Override // p585ql.C17732f0.b
        public void onSdCardStatusChange(List<SDCardBean> list) {
            String str = C14392k.f79143L;
            StringBuilder sb2 = new StringBuilder("---------------onSdCardStatusChange onlineCount=");
            sb2.append(list == null ? 0 : list.size());
            ALog.m63850d(str, sb2.toString());
            C14392k.this.f79157c.m86456l("onSdCardStatusChange");
            if (!C14392k.this.f79180z || list == null || list.isEmpty()) {
                return;
            }
            ALog.m63850d(C14392k.f79143L, "onSdCardStatusChange: 在线设备变化且正在等待，立即重试读取");
            C14392k.this.f79144A.removeMessages(8);
            C14392k.this.m75253T();
        }
    }

    /* JADX INFO: renamed from: hm.k$e */
    public class e implements TaskListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f79185a;

        public e(int i10) {
            this.f79185a = i10;
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            Log.e(C14392k.f79143L, "onBegin:");
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            Log.e(C14392k.f79143L, "onCancel: i = " + i10);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            Log.e(C14392k.f79143L, "onFinish:");
            Message message = new Message();
            message.what = 6;
            message.arg1 = this.f79185a;
            C14392k.this.f79144A.sendMessage(message);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            Log.e(C14392k.f79143L, "onProgress: progress = " + i10);
            Message message = new Message();
            message.what = 1;
            message.arg1 = i10;
            message.obj = "正在读取手表相片  " + i10 + "%";
            C14392k.this.f79144A.sendMessage(message);
        }
    }

    /* JADX INFO: renamed from: hm.k$f */
    public class f implements InterfaceC16898a {
        public f() {
        }

        @Override // p525ol.InterfaceC16898a
        /* JADX INFO: renamed from: a */
        public void mo75259a(byte b10) {
            ALog.m63850d(C14392k.f79143L, "onResponse: 响应type = " + C21292h.m99205a(new byte[]{b10}));
            ALog.m63850d(C14392k.f79143L, "onResponse: sendFileIndex = " + ((int) C14392k.this.f79147D));
            if (b10 == -36) {
                C14392k c14392k = C14392k.this;
                byte b11 = c14392k.f79147D;
                if (b11 == 0) {
                    c14392k.m75251R(c14392k.f79146C);
                } else if (b11 == 1) {
                    c14392k.m75251R(c14392k.f79145B);
                }
            }
        }

        @Override // p525ol.InterfaceC16898a
        /* JADX INFO: renamed from: b */
        public void mo75260b(byte b10, Object obj) {
            ALog.m63850d(C14392k.f79143L, "onReceive: type = " + C21292h.m99205a(new byte[]{b10}) + ",obj = " + obj);
            if (b10 == -37 && (obj instanceof PictureSize)) {
                PictureSize pictureSize = (PictureSize) obj;
                if (pictureSize.getAlbumHigh() < 600) {
                    C14392k.this.f79153J = pictureSize;
                }
            }
        }
    }

    public C14392k(InterfaceC14384c interfaceC14384c) {
        this.f79155a = interfaceC14384c;
        interfaceC14384c.setPresenter(this);
    }

    /* JADX INFO: renamed from: L */
    public final void m75245L() {
        this.f79165k = false;
        this.f79166l = 0;
        this.f79164j.clear();
    }

    /* JADX INFO: renamed from: M */
    public final void m75246M(List<FileStruct> list) {
        this.f79150G.m99371b();
        this.f79155a.mo75188c(list);
        if (this.f79165k) {
            Iterator<FileStruct> it = list.iterator();
            while (it.hasNext()) {
                if (this.f79164j.contains(it.next().getName())) {
                    ALog.m63850d(f79143L, "finishLoading: 已找到传输文件，刷新完成");
                    m75245L();
                    return;
                }
            }
            int i10 = this.f79166l;
            if (i10 >= 5) {
                ALog.m63851e(f79143L, "finishLoading: 重试达到上限，仍未找到传输文件，停止重试");
                m75245L();
                return;
            }
            this.f79166l = i10 + 1;
            ALog.m63850d(f79143L, "finishLoading: 未找到传输文件，第 " + this.f79166l + " 次重试，延迟 1000ms");
            this.f79144A.postDelayed(new Runnable() { // from class: hm.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f79141a.m75248O();
                }
            }, 1000L);
        }
    }

    /* JADX INFO: renamed from: N */
    public int m75247N() {
        return this.f79177w;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m75248O() {
        this.f79144A.sendEmptyMessage(4);
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ void m75249P() {
        this.f79144A.sendEmptyMessage(3);
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ void m75250Q() {
        this.f79144A.sendEmptyMessage(7);
    }

    /* JADX INFO: renamed from: R */
    public final void m75251R(String str) {
        if (str.isEmpty()) {
            Log.e(f79143L, "sendPhotoFile: filePath 路径为空");
            return;
        }
        String str2 = MyApp.f69527f.m66896a().getString(R.string.album_adding_photo_progress) + " 0%";
        Message message = new Message();
        message.what = 1;
        message.arg1 = 0;
        message.obj = str2;
        m75252S(1);
        this.f79157c.m86461q(str, new c());
    }

    /* JADX INFO: renamed from: S */
    public void m75252S(int i10) {
        this.f79177w = i10;
    }

    /* JADX INFO: renamed from: T */
    public final void m75253T() {
        this.f79157c.m86456l("startReadFileListWithOnlineCheck");
        this.f79157c.m86448c(this.f79148E);
        if (!this.f79157c.m86454j()) {
            ALog.m63854w(f79143L, "startReadFileListWithOnlineCheck: 文件浏览未就绪，进入等待重试");
            this.f79180z = true;
            this.f79144A.sendEmptyMessageDelayed(8, 800L);
        } else {
            ALog.m63850d(f79143L, "startReadFileListWithOnlineCheck: 文件浏览已就绪，开始读取文件列表");
            this.f79180z = false;
            this.f79157c.m86457m();
            this.f79150G.m99370a(8000L, this.f79152I);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m75254U() {
        String str = f79143L;
        ALog.m63850d(str, "startSendFile: filePathRes = " + this.f79145B + ",filePathShrink = " + this.f79146C);
        StringBuilder sb2 = new StringBuilder("startSendFile: sendFileIndex = ");
        sb2.append((int) this.f79147D);
        ALog.m63850d(str, sb2.toString());
        if (this.f79145B.isEmpty() || this.f79146C.isEmpty()) {
            return;
        }
        byte b10 = this.f79147D;
        if (b10 == 0) {
            m75252S(1);
            this.f79156b.command_a2d_setSendFileType((byte) 2);
        } else if (b10 != 1) {
            this.f79147D = (byte) 0;
        } else {
            m75252S(1);
            this.f79156b.command_a2d_setSendFileType((byte) 3);
        }
    }

    @Override // p525ol.InterfaceC16899b
    /* JADX INFO: renamed from: a */
    public void mo75255a() {
        String str = f79143L;
        Log.e(str, "onLoadData: 首次加载数据");
        C14381a.m75169c().m75172d(this.f79154K);
        BTCommandManager bTCommandManager = BTCommandManager.getInstance();
        this.f79156b = bTCommandManager;
        bTCommandManager.command_a2d_getPictureSize();
        this.f79157c = C17732f0.m86447h();
        this.f79177w = 0;
        this.f79162h.clear();
        this.f79163i.clear();
        this.f79167m = 1;
        this.f79157c.m86450e();
        this.f79157c.m86448c(this.f79148E);
        this.f79157c.m86456l("onLoadData");
        ALog.m63850d(str, "onLoadData: 开始读取设备相册，currentStep=ROOT，fileBrowseReady=" + this.f79157c.m86454j() + ", hasTransferTarget=" + this.f79157c.m86453i());
        this.f79178x = 0;
        this.f79179y = 0;
        this.f79180z = false;
        m75253T();
        PictureSize pictureSize = new PictureSize();
        this.f79153J = pictureSize;
        pictureSize.setAlbumShrinkWide(128);
        this.f79153J.setAlbumShrinkHigh(160);
        this.f79153J.setAlbumWide(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE);
        this.f79153J.setAlbumHigh(496);
        BTCommandManager.getInstance().command_a2d_setSendFileSt((byte) 1);
    }

    @Override // hm.InterfaceC14383b
    /* JADX INFO: renamed from: b */
    public void mo75181b(FileStruct fileStruct) {
        String name = fileStruct.getName();
        if (name.contains("origin_")) {
            name = name.substring(7);
        }
        ALog.m63850d(f79143L, "deleteDeviceFile: 删除文件名 name = ".concat(name));
        ArrayList<FileStruct> arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f79162h.size(); i10++) {
            FileStruct fileStruct2 = this.f79162h.get(i10);
            if (fileStruct2.getName().contains(name)) {
                arrayList.add(fileStruct2);
                this.f79162h.remove(fileStruct2);
                break;
            }
        }
        for (int i11 = 0; i11 < this.f79163i.size(); i11++) {
            FileStruct fileStruct3 = this.f79163i.get(i11);
            if (fileStruct3.getName().contains(name)) {
                arrayList.add(fileStruct3);
                this.f79163i.remove(fileStruct3);
                break;
            }
        }
        for (FileStruct fileStruct4 : arrayList) {
            ALog.m63850d(f79143L, "deleteDeviceFile: 删除文件的 struct = " + fileStruct4);
        }
        m75252S(2);
        this.f79157c.m86451f(arrayList, new b());
    }

    @Override // hm.InterfaceC14383b
    /* JADX INFO: renamed from: c */
    public PictureSize mo75182c() {
        return this.f79153J;
    }

    @Override // hm.InterfaceC14383b
    /* JADX INFO: renamed from: d */
    public void mo75183d(Context context, String str) {
        String absolutePath = C21321v.m99374d(context).getAbsolutePath();
        if (!C21321v.m99376f(absolutePath)) {
            C21321v.m99372a(absolutePath);
        }
        Date dateM99243b = C21297j.m99243b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(absolutePath);
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("origin_");
        sb2.append(C21297j.m99242a(dateM99243b, "yyyyMMddHHmmss"));
        sb2.append(".jpg");
        this.f79145B = sb2.toString();
        this.f79146C = absolutePath + str2 + C21297j.m99242a(dateM99243b, "yyyyMMddHHmmss") + ".jpg";
        if (this.f79153J != null) {
            String str3 = f79143L;
            ALog.m63850d(str3, "cutPhotoResult: uriPath = " + str);
            ALog.m63850d(str3, "cutPhotoResult: filePathRes = " + this.f79145B + ",filePathShrink = " + this.f79146C);
            C21329z.m99423a(this.f79153J.getAlbumWide(), this.f79153J.getAlbumHigh(), str, this.f79145B);
            C21329z.m99423a(this.f79153J.getAlbumShrinkWide(), this.f79153J.getAlbumShrinkHigh(), str, this.f79146C);
            this.f79164j.clear();
            this.f79164j.add(new File(this.f79145B).getName());
            this.f79164j.add(new File(this.f79146C).getName());
            this.f79165k = false;
            this.f79166l = 0;
            ALog.m63850d(str3, "cutPhotoResult: 预期设备文件名 = " + this.f79164j);
            this.f79147D = (byte) 0;
            m75254U();
        }
    }

    @Override // p525ol.InterfaceC16899b
    /* JADX INFO: renamed from: e */
    public void mo75256e() {
    }

    @Override // hm.InterfaceC14383b
    /* JADX INFO: renamed from: f */
    public void mo75184f() {
        this.f79144A.removeCallbacksAndMessages(null);
        this.f79150G.m99371b();
        this.f79149F.m99371b();
        m75245L();
        this.f79180z = false;
        this.f79178x = 0;
        this.f79179y = 0;
        this.f79157c.m86458n(this.f79148E);
        this.f79167m = 0;
        this.f79157c.m86450e();
        C14381a.m75169c().m75173e(this.f79154K);
        BTCommandManager.getInstance().command_a2d_setSendFileSt((byte) 0);
    }

    @Override // hm.InterfaceC14383b
    /* JADX INFO: renamed from: g */
    public void mo75185g(Context context, int i10) {
        if (this.f79162h.isEmpty()) {
            return;
        }
        FileStruct fileStruct = this.f79162h.get(i10);
        ALog.m63850d(f79143L, "getDeviceFile: fileStruct = " + fileStruct);
        String str = C21321v.m99374d(context).getAbsolutePath() + File.separator + fileStruct.getName();
        if (C14787i.m76639c(str)) {
            this.f79157c.m86460p(str, fileStruct, new e(i10));
        }
    }
}
