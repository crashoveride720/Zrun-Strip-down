package com.efs.sdk.base.core.cache;

import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p239a.C8264a;
import com.efs.sdk.base.core.p244d.C8302b;
import com.efs.sdk.base.core.p244d.C8306f;
import com.efs.sdk.base.core.util.C8311a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.ProcessUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CacheManager {

    /* JADX INFO: renamed from: a */
    private boolean f40113a;

    /* JADX INFO: renamed from: b */
    private boolean f40114b;

    /* JADX INFO: renamed from: c */
    private C8288a f40115c;

    /* JADX INFO: renamed from: d */
    private C8286a f40116d;

    /* JADX INFO: renamed from: e */
    private List<File> f40117e;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.cache.CacheManager$a */
    public static class C8286a implements Comparator<File> {
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            long jLastModified = file.lastModified() - file2.lastModified();
            if (jLastModified > 0) {
                return 1;
            }
            return jLastModified == 0 ? 0 : -1;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.base.core.cache.CacheManager$b */
    public static class C8287b {

        /* JADX INFO: renamed from: a */
        private static final CacheManager f40118a = new CacheManager(0);
    }

    private CacheManager() {
        this.f40113a = false;
        this.f40114b = true;
        this.f40115c = new C8288a();
        this.f40116d = new C8286a();
    }

    /* JADX INFO: renamed from: a */
    private void m43951a() {
        String[] list;
        File fileM44045d = C8311a.m44045d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!fileM44045d.exists() || !fileM44045d.isDirectory() || (list = fileM44045d.list()) == null || list.length <= 0) {
            return;
        }
        for (String str : list) {
            if (!ProcessUtil.isProcessExist(ControllerCenter.getGlobalEnvStruct().mAppContext, str)) {
                File file = new File(fileM44045d, str);
                List<File> listListFiles = FileUtil.listFiles(file);
                if (!listListFiles.isEmpty()) {
                    for (File file2 : listListFiles) {
                        if (m43953a(file2.getName())) {
                            m43952a(file2);
                        } else {
                            String name = file2.getName();
                            LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
                            if (logDtoCreateLogDtoByName == null) {
                                onChangeDtoError(file2);
                            } else {
                                InterfaceC8291d interfaceC8291dM43956a = this.f40115c.m43956a(logDtoCreateLogDtoByName.getLogProtocol());
                                if (interfaceC8291dM43956a == null) {
                                    onChangeDtoError(file2);
                                } else {
                                    interfaceC8291dM43956a.mo43960a(file2);
                                }
                            }
                        }
                    }
                }
                FileUtil.delete(file);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m43954b() {
        String[] list;
        File fileM44046e = C8311a.m44046e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!fileM44046e.exists() || !fileM44046e.isDirectory() || (list = fileM44046e.list()) == null || list.length <= 0) {
            return;
        }
        for (String str : list) {
            if (!ProcessUtil.isProcessExist(ControllerCenter.getGlobalEnvStruct().mAppContext, str)) {
                File file = new File(fileM44046e, str);
                List<File> listListFiles = FileUtil.listFiles(file);
                if (!listListFiles.isEmpty()) {
                    for (File file2 : listListFiles) {
                        if (m43953a(file2.getName())) {
                            m43952a(file2);
                        } else {
                            String name = file2.getName();
                            LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
                            if (logDtoCreateLogDtoByName == null) {
                                onChangeDtoError(file2);
                            } else {
                                InterfaceC8291d interfaceC8291dM43956a = this.f40115c.m43956a(logDtoCreateLogDtoByName.getLogProtocol());
                                if (interfaceC8291dM43956a == null) {
                                    onChangeDtoError(file2);
                                } else {
                                    interfaceC8291dM43956a.mo43960a(file2);
                                }
                            }
                        }
                    }
                }
                FileUtil.delete(file);
            }
        }
    }

    public static CacheManager getInstance() {
        return C8287b.f40118a;
    }

    public LogDto changeLogDto(File file) {
        try {
            if (!file.exists()) {
                return null;
            }
            if (m43953a(file.getName())) {
                m43952a(file);
                return null;
            }
            String name = file.getName();
            LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
            if (logDtoCreateLogDtoByName == null) {
                onChangeDtoError(file);
                return null;
            }
            InterfaceC8291d interfaceC8291dM43956a = this.f40115c.m43956a(logDtoCreateLogDtoByName.getLogProtocol());
            if (interfaceC8291dM43956a == null) {
                onChangeDtoError(file);
                return null;
            }
            if (interfaceC8291dM43956a.mo43962a(file, logDtoCreateLogDtoByName)) {
                return logDtoCreateLogDtoByName;
            }
            onChangeDtoError(file);
            return null;
        } catch (Throwable th2) {
            Log.m44039w("efs.cache", th2);
            onChangeDtoError(file);
            return null;
        }
    }

    public void flushImmediately(byte b10, String str) {
        InterfaceC8291d interfaceC8291dM43956a = this.f40115c.m43956a(b10);
        if (interfaceC8291dM43956a == null) {
            return;
        }
        interfaceC8291dM43956a.mo43961a(str);
    }

    public List<File> getCodeLogList() {
        return this.f40117e;
    }

    public List<File> getFileList(int i10, IFileFilter iFileFilter) {
        m43951a();
        File fileM44049h = C8311a.m44049h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!fileM44049h.exists()) {
            return Collections.EMPTY_LIST;
        }
        List<File> listListFiles = FileUtil.listFiles(fileM44049h);
        if (this.f40114b) {
            C8306f c8306f = C8306f.a.f40205a;
            int size = listListFiles.size();
            if (c8306f.f40202b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                C8302b c8302b = new C8302b("efs_core", "log_lag", c8306f.f40201a.f40195c);
                c8302b.put("cnt", Integer.valueOf(size));
                c8306f.f40202b.send(c8302b);
            }
            this.f40114b = false;
        }
        Collections.sort(listListFiles, this.f40116d);
        ArrayList arrayList = new ArrayList(i10);
        for (int size2 = listListFiles.size() - 1; size2 >= 0 && arrayList.size() < i10; size2--) {
            File file = listListFiles.get(size2);
            if (file.exists() && (iFileFilter == null || !iFileFilter.filter(file))) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    public List<File> getFileListCodeLog(int i10, IFileFilter iFileFilter) {
        m43954b();
        List<File> list = this.f40117e;
        if (list == null || list.isEmpty()) {
            File fileM44050i = C8311a.m44050i(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
            if (!fileM44050i.exists()) {
                return Collections.EMPTY_LIST;
            }
            List<File> listListFiles = FileUtil.listFiles(fileM44050i);
            this.f40117e = listListFiles;
            Collections.sort(listListFiles, this.f40116d);
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int size = this.f40117e.size() - 1; size >= 0 && arrayList.size() < i10; size--) {
            File file = this.f40117e.get(size);
            if (file.exists()) {
                if (iFileFilter == null || !iFileFilter.filter(file)) {
                    Log.m44029i("efs.cache", "[-->>] add file is " + file.getName());
                    arrayList.add(file);
                } else {
                    Log.m44029i("efs.cache", "[--xx] filter file is " + file.getName());
                }
            }
        }
        return arrayList;
    }

    public List<LogDto> getLogDto(int i10, IFileFilter iFileFilter) {
        m43951a();
        List<File> fileList = getFileList(i10, iFileFilter);
        ArrayList arrayList = new ArrayList(i10);
        for (File file : fileList) {
            LogDto logDtoChangeLogDto = changeLogDto(file);
            if (logDtoChangeLogDto == null) {
                Log.m44037w("efs.cache", "file upload error, name is " + file.getName());
            } else {
                arrayList.add(logDtoChangeLogDto);
            }
        }
        return arrayList;
    }

    public List<LogDto> getLogDtoCodeLog(int i10, IFileFilter iFileFilter) {
        m43954b();
        List<File> fileListCodeLog = getFileListCodeLog(i10, iFileFilter);
        ArrayList arrayList = new ArrayList(i10);
        for (File file : fileListCodeLog) {
            LogDto logDtoChangeLogDto = changeLogDto(file);
            if (logDtoChangeLogDto == null) {
                Log.m44037w("efs.cache", "file upload error, name is " + file.getName());
            } else {
                arrayList.add(logDtoChangeLogDto);
            }
        }
        return arrayList;
    }

    public void onChangeDtoError(File file) {
        if (!file.getName().startsWith("wa_")) {
            C8306f.a.f40205a.f40203c.f40197c.incrementAndGet();
        }
        FileUtil.delete(file);
    }

    public void put(LogDto logDto) {
        InterfaceC8291d interfaceC8291dM43956a;
        if (!"wa".equals(logDto.getLogType()) && !Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType()) && !HandlerC8289b.m43957a().f40120a) {
            if (!this.f40113a) {
                C8306f c8306f = C8306f.a.f40205a;
                int i10 = C8296b.m43978a().f40160d.mConfigVersion;
                if (c8306f.f40202b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                    c8306f.f40202b.send(c8306f.m44013a("disk_limit", i10));
                }
            }
            this.f40113a = true;
            return;
        }
        if (!Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType()) || HandlerC8289b.m43957a().f40121b) {
            if ((logDto.getLogBodyType() == 0 && (logDto.getData() == null || logDto.getData().length == 0)) || (interfaceC8291dM43956a = this.f40115c.m43956a(logDto.getLogProtocol())) == null) {
                return;
            }
            interfaceC8291dM43956a.mo43959a(logDto);
        }
    }

    public /* synthetic */ CacheManager(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43953a(String str) {
        long j10;
        try {
            if (str.startsWith(Constants.LOG_TYPE_CODELOGPERF)) {
                j10 = Long.parseLong(str.substring(str.lastIndexOf(JNISearchConst.LAYER_ID_DIVIDER) + 1));
            } else {
                j10 = Long.parseLong(str.substring(str.lastIndexOf(JNISearchConst.LAYER_ID_DIVIDER) + 1));
            }
            C8264a.m43909a();
            return Math.abs(C8264a.m43912b() - j10) >= 604800000;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m43952a(File file) {
        StringBuilder sb2 = new StringBuilder("file is expire: ");
        sb2.append(file.getName());
        sb2.append(", now is ");
        C8264a.m43909a();
        sb2.append(C8264a.m43912b());
        Log.m44029i("efs.cache", sb2.toString());
        if (!file.getName().startsWith("wa_")) {
            C8306f.a.f40205a.f40203c.m44011d();
        }
        FileUtil.delete(file);
    }
}
