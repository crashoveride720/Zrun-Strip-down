package com.baidu.navisdk.debug;

import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class SDKDebugFileUtil {
    public static final String AUTO_CHECK_LOG = "auto_check_log";
    public static final String END_GUIDE_FILENAME = "end_guide";
    public static final String FIX_ALL_LOG = "fix_log";
    public static final String HUAWEI_MM_LOCATION = "mm_location";
    private static final int MAX_LINE = 50000;
    private static final int MAX_SIZE = 10485760;
    public static final String NAVING_FLPLOC_FILENAME = "naving_flploc_debug";
    public static final String NAVING_SYSLOC_FILENAME = "naving_sysloc_debug";
    public static final String NORMAL_ALL_LOG = "normal_all_log";
    public static final String PERFORMANCE_LOG_FILENAME = "navi_perf_log";
    public static final String POWER_SAVE_LOG = "power_save_log";
    public static final String RoutePlan_FILENAME = "RoutePlan_debug";
    public static final String SYSLOC_FILENAME = "sysloc_debug";
    public static final String TTS_FILENAME = "TTS_debug";
    public static final String USEROP_FILENAME = "userop_debug";
    public static final String USER_ALL_LOG = "USER_ALL_LOG";
    public static final String VECTOR_ENLARGE_FILENAME = "vector_enlarge_debug";
    private static String sModuleFileName;
    private static String sSDCardPath;
    private long TIME_INTERVAL;
    private boolean mAddFileNameTime;
    private int mAllCoreLogLine;
    private BufferedWriter mBW;
    private C4659e.b mChildThreadCallback;
    private BufferedWriter mCoreLogBW;
    private BufferedWriter mCoreLogBWForAllLog;
    private File mCoreLogDir;
    private int mCoreLogLine;
    private boolean mCoreLogRecordEnable;
    private SimpleDateFormat mCoreLogSDF;
    private File mFile;
    private String mFileName;
    private String mFilePath;
    private boolean mHasTime;
    private SimpleDateFormat mSDF;
    private long noNormalLastTimeGPS1;
    private long noNormalLastTimeGPS2;
    private long normalLastTimeGPS1;
    private long normalLastTimeGPS2;
    private static C4659e mDebugFileThread = new C4659e("DebugFileHandlerThread");
    private static Map<String, SDKDebugFileUtil> sFiles = new ConcurrentHashMap();
    private static SDKDebugFileUtil sInstance = null;
    private static String actionLogFilePath = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.SDKDebugFileUtil$b */
    public class RunnableC4651b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22171a;

        public RunnableC4651b(String str) {
            this.f22171a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (SDKDebugFileUtil.this.mBW == null) {
                return;
            }
            try {
                BufferedWriter bufferedWriter = SDKDebugFileUtil.this.mBW;
                StringBuilder sb2 = new StringBuilder();
                if (SDKDebugFileUtil.this.mHasTime) {
                    str = SDKDebugFileUtil.this.mSDF.format(new Date()) + " ### " + this.f22171a;
                } else {
                    str = this.f22171a;
                }
                sb2.append(str);
                sb2.append("\n");
                bufferedWriter.append((CharSequence) sb2.toString());
                SDKDebugFileUtil.this.mBW.flush();
            } catch (IOException unused) {
            }
        }
    }

    private SDKDebugFileUtil(String str, String str2, boolean z10, boolean z11) {
        String str3;
        this.mCoreLogDir = null;
        this.mCoreLogBW = null;
        this.mCoreLogBWForAllLog = null;
        this.mCoreLogSDF = null;
        this.normalLastTimeGPS1 = 0L;
        this.noNormalLastTimeGPS1 = 0L;
        this.normalLastTimeGPS2 = 0L;
        this.noNormalLastTimeGPS2 = 0L;
        this.TIME_INTERVAL = 30000L;
        this.mAllCoreLogLine = 0;
        this.mCoreLogLine = 0;
        this.mFilePath = null;
        this.mFileName = null;
        this.mAddFileNameTime = true;
        this.mHasTime = true;
        this.mFile = null;
        this.mBW = null;
        this.mSDF = null;
        this.mCoreLogRecordEnable = true;
        this.mChildThreadCallback = new C4650a();
        this.mFilePath = str;
        this.mFileName = str2;
        this.mAddFileNameTime = z10;
        this.mHasTime = z11;
        if ((str == null || str.length() == 0) && !TextUtils.isEmpty(sSDCardPath)) {
            this.mFilePath = sSDCardPath + File.separator + "log";
        }
        if (this.mFilePath == null || this.mFileName == null) {
            this.mFile = null;
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HH");
            this.mSDF = simpleDateFormat;
            String str4 = simpleDateFormat.format(new Date());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.mFilePath);
            sb2.append(File.separator);
            sb2.append(this.mFileName);
            if (this.mAddFileNameTime) {
                str3 = JNISearchConst.LAYER_ID_DIVIDER + str4;
            } else {
                str3 = "";
            }
            sb2.append(str3);
            sb2.append(".txt");
            File file = new File(sb2.toString());
            this.mFile = file;
            try {
                if (!file.getParentFile().exists()) {
                    this.mFile.getParentFile().mkdirs();
                }
            } catch (Exception unused) {
                this.mFile = null;
            }
            if (!this.mFile.exists()) {
                try {
                    if (!this.mFile.createNewFile()) {
                        this.mFile = null;
                    }
                } catch (IOException unused2) {
                    this.mFile = null;
                }
            }
        }
        if (this.mFile != null) {
            this.mSDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");
            try {
                this.mBW = new BufferedWriter(new FileWriter(this.mFile, true));
                sFiles.put(getKey(), this);
                mDebugFileThread.m20941a(this.mChildThreadCallback);
            } catch (IOException unused3) {
                this.mSDF = null;
                this.mFile = null;
                this.mBW = null;
            }
        }
    }

    private void checkAllLogFile(File file) {
        if (this.mAllCoreLogLine >= MAX_LINE && this.mCoreLogBWForAllLog != null && file.length() > 10485760) {
            this.mAllCoreLogLine = 0;
            try {
                this.mCoreLogBWForAllLog.flush();
                this.mCoreLogBWForAllLog.close();
                this.mCoreLogBWForAllLog = null;
            } catch (IOException e10) {
                this.mCoreLogBWForAllLog = null;
                EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("checkAllLogFile", e10.getLocalizedMessage());
                }
            }
        }
    }

    private void checkCoreLogFile(File file) {
        if (this.mCoreLogLine >= MAX_LINE && this.mCoreLogBW != null && file.length() > 10485760) {
            this.mCoreLogLine = 0;
            try {
                this.mCoreLogBW.flush();
                this.mCoreLogBW.close();
                this.mCoreLogBW = null;
            } catch (IOException e10) {
                this.mCoreLogBW = null;
                EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("checkCoreLogFile", e10.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAddCoreLog(int i10, String str) {
        File file;
        boolean z10;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2;
        if (getCoreLogDir() == null) {
            return;
        }
        if (4 == i10) {
            file = new File(getCoreLogDir() + File.separator + "naviAllLog");
            checkAllLogFile(file);
        } else {
            File file2 = new File(getCoreLogDir() + File.separator + "naviCoreLog_" + new SimpleDateFormat("yyyyMMdd").format(new Date()));
            checkCoreLogFile(file2);
            file = file2;
        }
        if (file.exists()) {
            z10 = false;
        } else {
            try {
                ensureFileNum();
                if (!file.createNewFile()) {
                    file = null;
                }
                z10 = true;
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("doAddCoreLog", e10.getLocalizedMessage());
                }
                z10 = false;
                file = null;
            }
        }
        if (file == null || !file.exists()) {
            return;
        }
        if (this.mCoreLogSDF == null) {
            this.mCoreLogSDF = new SimpleDateFormat("HH:mm:ss:SSS");
        }
        if (4 == i10) {
            if (this.mCoreLogBWForAllLog == null) {
                try {
                    this.mAllCoreLogLine = 0;
                    this.mCoreLogBWForAllLog = new BufferedWriter(new FileWriter(file));
                } catch (IOException e11) {
                    this.mCoreLogBWForAllLog = null;
                    EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
                    if (enumC7268i2.m38117c()) {
                        enumC7268i2.m38116c("doAddCoreLog", e11.getLocalizedMessage());
                    }
                }
            }
            if (this.mCoreLogSDF == null || (bufferedWriter2 = this.mCoreLogBWForAllLog) == null) {
                return;
            }
            try {
                this.mAllCoreLogLine++;
                bufferedWriter2.append((CharSequence) (this.mCoreLogSDF.format(new Date()) + " " + str + "\n"));
                this.mCoreLogBWForAllLog.flush();
                return;
            } catch (IOException e12) {
                this.mCoreLogBWForAllLog = null;
                EnumC7268i enumC7268i3 = EnumC7268i.EYE_SPY;
                if (enumC7268i3.m38117c()) {
                    enumC7268i3.m38116c("doAddCoreLog", e12.getLocalizedMessage());
                    return;
                }
                return;
            }
        }
        if (this.mCoreLogBW == null || z10) {
            try {
                this.mCoreLogLine = 0;
                this.mCoreLogBW = new BufferedWriter(new FileWriter(file));
            } catch (IOException e13) {
                this.mCoreLogBW = null;
                EnumC7268i enumC7268i4 = EnumC7268i.EYE_SPY;
                if (enumC7268i4.m38117c()) {
                    enumC7268i4.m38116c("doAddCoreLog", e13.getLocalizedMessage());
                }
            }
        }
        if (this.mCoreLogSDF == null || (bufferedWriter = this.mCoreLogBW) == null) {
            return;
        }
        try {
            bufferedWriter.append((CharSequence) (this.mCoreLogSDF.format(new Date()) + " " + str + "\n"));
            this.mCoreLogLine = this.mCoreLogLine + 1;
            this.mCoreLogBW.flush();
        } catch (IOException e14) {
            this.mCoreLogBW = null;
            EnumC7268i enumC7268i5 = EnumC7268i.EYE_SPY;
            if (enumC7268i5.m38117c()) {
                enumC7268i5.m38116c("doAddCoreLog", e14.getLocalizedMessage());
            }
        }
    }

    public static void end(String str, String str2) {
        SDKDebugFileUtil sDKDebugFileUtil;
        BufferedWriter bufferedWriter;
        String key = getKey(str, str2);
        if (!sFiles.containsKey(key) || (sDKDebugFileUtil = sFiles.get(key)) == null || (bufferedWriter = sDKDebugFileUtil.mBW) == null) {
            return;
        }
        try {
            bufferedWriter.flush();
            sDKDebugFileUtil.mBW.close();
        } catch (IOException unused) {
        } finally {
            sFiles.remove(key);
        }
    }

    private void ensureFileNum() {
        try {
            File[] fileArrListFiles = new File(getCoreLogDir()).listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= 3) {
                return;
            }
            for (int i10 = 0; i10 < fileArrListFiles.length - 3; i10++) {
                File fileFindOldestFile = findOldestFile(getCoreLogDir());
                if (fileFindOldestFile != null) {
                    fileFindOldestFile.delete();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private File findOldestFile(String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        File file = null;
        if (fileArrListFiles == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
            Date date = simpleDateFormat.parse("99999999");
            for (File file2 : fileArrListFiles) {
                if (file2.getName().contains("naviCoreLog")) {
                    Date date2 = simpleDateFormat.parse(file2.getName().substring(12));
                    if (date2.compareTo(date) < 0) {
                        file = file2;
                        date = date2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return file;
    }

    public static synchronized SDKDebugFileUtil get(String str, String str2, boolean z10, boolean z11) {
        String key = getKey(str, str2);
        if (sFiles.containsKey(key)) {
            SDKDebugFileUtil sDKDebugFileUtil = sFiles.get(key);
            if (sDKDebugFileUtil != null && sDKDebugFileUtil.isValid()) {
                return sDKDebugFileUtil;
            }
            sFiles.remove(key);
        }
        SDKDebugFileUtil sDKDebugFileUtil2 = new SDKDebugFileUtil(str, str2, z10, z11);
        File file = sDKDebugFileUtil2.mFile;
        if (file != null) {
            actionLogFilePath = file.getAbsolutePath();
        }
        return sDKDebugFileUtil2;
    }

    public static String getEngineNetLogPath() {
        return sSDCardPath + File.separator + "netUrlLog.txt";
    }

    public static SDKDebugFileUtil getInstance() {
        if (sInstance == null) {
            synchronized (SDKDebugFileUtil.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SDKDebugFileUtil();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    public static String getKey(String str, String str2) {
        if ((str == null || str.length() == 0) && !TextUtils.isEmpty(sSDCardPath)) {
            str = sSDCardPath + File.separator + "log";
        }
        return str + str2;
    }

    public static List<String> getKeyFileList(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File(str).listFiles();
        int length = fileArrListFiles.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (fileArrListFiles[i10].getName().contains(str2)) {
                String absolutePath = fileArrListFiles[i10].getAbsolutePath();
                String str3 = actionLogFilePath;
                if (str3 == null || !str3.equals(absolutePath)) {
                    arrayList.add(absolutePath);
                }
            }
        }
        return arrayList;
    }

    public static String getSdkLogFilePath() {
        if (TextUtils.isEmpty(sSDCardPath)) {
            return null;
        }
        return sSDCardPath + File.separator + "log";
    }

    public static void setModuleFileName(String str) {
        sModuleFileName = str;
    }

    public static void setSDCardPath(String str) {
        sSDCardPath = str;
    }

    public void add(String str) {
        BufferedWriter bufferedWriter = this.mBW;
        if (bufferedWriter == null) {
            return;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            if (this.mHasTime) {
                str = this.mSDF.format(new Date()) + " # " + str;
            }
            sb2.append(str);
            sb2.append("\n");
            bufferedWriter.append((CharSequence) sb2.toString());
            this.mBW.flush();
        } catch (IOException unused) {
        }
    }

    public void addCoreLog(String str, String str2) {
        int i10;
        if (this.mCoreLogRecordEnable) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a(str, str2);
                return;
            }
            if ("GPS: ".equals(str)) {
                i10 = 2;
            } else if ("TTS: ".equals(str)) {
                i10 = 3;
            } else {
                i10 = "ALL: ".equals(str) ? 4 : 1;
            }
            int i11 = i10;
            if (LogUtil.LOGGABLE) {
                Log.e(str, str2);
            }
            mDebugFileThread.m20942a(300, hashCode(), i11, str + str2, 0L);
        }
    }

    public void asyncAdd(String str) {
        SimpleDateFormat simpleDateFormat;
        String str2 = (!this.mHasTime || (simpleDateFormat = this.mSDF) == null) ? "" : simpleDateFormat.format(new Date());
        String str3 = Process.myPid() + " " + Process.myTid();
        C4659e c4659e = mDebugFileThread;
        int iHashCode = hashCode();
        if (!TextUtils.isEmpty(str2)) {
            str = str2 + "###" + str3 + "###" + str;
        }
        c4659e.m20942a(303, iHashCode, 0, str, 0L);
    }

    public void asyncAddV2(String str) {
        mDebugFileThread.m20942a(303, hashCode(), 0, str, 0L);
    }

    public void doAsyncAdd(String str) {
        BufferedWriter bufferedWriter = this.mBW;
        if (bufferedWriter == null) {
            return;
        }
        try {
            bufferedWriter.append((CharSequence) str).append((CharSequence) "\n");
            this.mBW.flush();
        } catch (IOException unused) {
        }
    }

    public void forceAdd(String str) {
        if (mDebugFileThread.m20940a() != null) {
            mDebugFileThread.m20940a().post(new RunnableC4651b(str));
        }
    }

    public String getCoreLogDir() {
        try {
            File file = this.mCoreLogDir;
            if ((file == null || !file.exists() || !this.mCoreLogDir.isDirectory()) && !TextUtils.isEmpty(sModuleFileName)) {
                File file2 = new File(sModuleFileName + File.separator + "NaviCoreLog");
                this.mCoreLogDir = file2;
                if (!file2.exists()) {
                    this.mCoreLogDir.mkdirs();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        File file3 = this.mCoreLogDir;
        if (file3 != null) {
            return file3.getAbsolutePath();
        }
        return null;
    }

    public File getFile() {
        return this.mFile;
    }

    public boolean isShowCoreLog(int i10, int i11, int i12, String str, Object obj) {
        if (!this.mCoreLogRecordEnable) {
            return false;
        }
        if (i10 != 2) {
            if (i10 == 3 && i11 == 0 && i12 != 1) {
                return true;
            }
        } else if (i11 != 0) {
            if (i11 == 1) {
                if (i12 >= 3) {
                    if (System.currentTimeMillis() - this.normalLastTimeGPS2 > this.TIME_INTERVAL) {
                        this.normalLastTimeGPS2 = System.currentTimeMillis();
                        this.noNormalLastTimeGPS2 = 0L;
                        return true;
                    }
                } else if (System.currentTimeMillis() - this.noNormalLastTimeGPS2 > this.TIME_INTERVAL) {
                    this.noNormalLastTimeGPS2 = System.currentTimeMillis();
                    this.normalLastTimeGPS2 = 0L;
                    return true;
                }
            }
        } else if (i12 >= 3) {
            if (System.currentTimeMillis() - this.normalLastTimeGPS1 > this.TIME_INTERVAL) {
                this.normalLastTimeGPS1 = System.currentTimeMillis();
                this.noNormalLastTimeGPS1 = 0L;
                return true;
            }
        } else if (System.currentTimeMillis() - this.noNormalLastTimeGPS1 > this.TIME_INTERVAL) {
            this.noNormalLastTimeGPS1 = System.currentTimeMillis();
            this.normalLastTimeGPS1 = 0L;
            return true;
        }
        return false;
    }

    public boolean isValid() {
        File file = this.mFile;
        if (file != null && file.exists() && this.mFile.isFile()) {
            return true;
        }
        mDebugFileThread.m20943b(this.mChildThreadCallback);
        return false;
    }

    public void setCoreLogRecordEnable(boolean z10) {
        this.mCoreLogRecordEnable = z10;
    }

    public void uploadLogFile(int i10, boolean z10, boolean z11, long j10) {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.SDKDebugFileUtil$a */
    public class C4650a extends C4659e.b {
        public C4650a() {
        }

        @Override // com.baidu.navisdk.debug.C4659e.b
        /* JADX INFO: renamed from: a */
        public void mo20851a(Message message) {
            if (message.arg1 != SDKDebugFileUtil.this.hashCode()) {
                return;
            }
            int i10 = message.what;
            if (i10 == 300) {
                SDKDebugFileUtil.this.doAddCoreLog(message.arg2, (String) message.obj);
            } else {
                if (i10 != 303) {
                    return;
                }
                SDKDebugFileUtil.this.doAsyncAdd((String) message.obj);
            }
        }

        @Override // com.baidu.navisdk.debug.C4659e.b
        /* JADX INFO: renamed from: a */
        public void mo20850a() {
            m20944a(300);
            m20944a(303);
        }
    }

    public static void end(String str) {
        end(null, str);
    }

    public String getKey() {
        return this.mFilePath + this.mFileName;
    }

    public static SDKDebugFileUtil get(String str, boolean z10, boolean z11) {
        return get(null, str, z10, z11);
    }

    public static SDKDebugFileUtil get(String str, String str2, boolean z10) {
        return get(str, str2, true, z10);
    }

    public static SDKDebugFileUtil get(String str) {
        return get(null, str, true, true);
    }

    private SDKDebugFileUtil() {
        this.mCoreLogDir = null;
        this.mCoreLogBW = null;
        this.mCoreLogBWForAllLog = null;
        this.mCoreLogSDF = null;
        this.normalLastTimeGPS1 = 0L;
        this.noNormalLastTimeGPS1 = 0L;
        this.normalLastTimeGPS2 = 0L;
        this.noNormalLastTimeGPS2 = 0L;
        this.TIME_INTERVAL = 30000L;
        this.mAllCoreLogLine = 0;
        this.mCoreLogLine = 0;
        this.mFilePath = null;
        this.mFileName = null;
        this.mAddFileNameTime = true;
        this.mHasTime = true;
        this.mFile = null;
        this.mBW = null;
        this.mSDF = null;
        this.mCoreLogRecordEnable = true;
        C4650a c4650a = new C4650a();
        this.mChildThreadCallback = c4650a;
        mDebugFileThread.m20941a(c4650a);
    }
}
