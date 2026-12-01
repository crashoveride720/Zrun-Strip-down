package com.baidu.navisdk.jni.control;

import android.app.ActivityManager;
import android.content.Context;
import android.media.AudioManager;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.commontool.BNPowerSaver;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4672a;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.module.abtest.model.AbstractC4942k;
import com.baidu.navisdk.preset.model.C5420a;
import com.baidu.navisdk.preset.model.C5421b;
import com.baidu.navisdk.preset.model.C5422c;
import com.baidu.navisdk.preset.model.C5423d;
import com.baidu.navisdk.preset.viaduct.C5424a;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7278n;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7360b;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.component.audio.AudioConfig;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class JNICommonDispatcher {
    private static double aCpu;

    /* JADX INFO: renamed from: hm */
    private static HashMap<Long, Double> f22762hm = new HashMap<>();
    private static double o_aCpu;
    private static double o_pCpu;
    private static double pCpu;
    private static double p_jif;

    public static boolean BNJniAddABTestStatistics(int i10, String str, String str2) {
        InterfaceC4672a interfaceC4672aM21148a = C4678c.m21147p().m21148a();
        if (interfaceC4672aM21148a == null) {
            return false;
        }
        ((AbstractC4942k) interfaceC4672aM21148a.mo21133h(i10)).m22624e(str, str2);
        return true;
    }

    public static boolean BNJniAddUserOp(String str, String str2, String str3, String str4) {
        try {
            C7411b c7411bM39083r = C7411b.m39083r();
            if (TextUtils.isEmpty(str2)) {
                str2 = null;
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = null;
            }
            if (TextUtils.isEmpty(str4)) {
                str4 = null;
            }
            c7411bM39083r.m39087a(str, str2, str3, str4);
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return true;
        }
    }

    public static boolean BNJniPushABTestStatistics(int i10) {
        InterfaceC4672a interfaceC4672aM21148a = C4678c.m21147p().m21148a();
        if (interfaceC4672aM21148a == null) {
            return false;
        }
        interfaceC4672aM21148a.mo21134k(i10);
        return true;
    }

    public static String GetNaviBatteryMonitorInfo() throws Throwable {
        String str;
        String strConcat;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Common", "GetNaviBatteryMonitorInfo");
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a != null) {
            String strConcat2 = (("" + String.valueOf(BNPowerSaver.getInstance().m20123a())).concat(SystemInfoUtil.COMMA) + String.valueOf(((AudioManager) contextM20959a.getSystemService(AudioConfig.DIR_AUDIO)).getStreamVolume(3))).concat(SystemInfoUtil.COMMA);
            int iM38178a = C7278n.m38178a(contextM20959a);
            if (C7278n.m38181b(contextM20959a) == 1) {
                iM38178a = -1;
            }
            String strConcat3 = ((strConcat2 + String.valueOf(iM38178a)).concat(SystemInfoUtil.COMMA) + String.valueOf(EnvironmentUtil.getNetStatus(contextM20959a))).concat(SystemInfoUtil.COMMA);
            int iMyPid = Process.myPid();
            long[] pss = getPSS(contextM20959a, iMyPid);
            if (pss.length >= 3) {
                strConcat = (strConcat3 + String.valueOf(pss[2] / 1024)).concat(SystemInfoUtil.COMMA);
            } else {
                strConcat = strConcat3.concat("0,");
            }
            str = strConcat.concat("0,") + getProcessCpu(iMyPid);
        } else {
            str = "";
        }
        return str.length() >= 4096 ? "" : str;
    }

    public static void closeReader(BufferedReader bufferedReader) {
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public static double div(double d10, double d11, int i10) {
        try {
            return new BigDecimal(Double.toString(d10)).divide(new BigDecimal(Double.toString(d11)), i10, 1).doubleValue();
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0.0d;
        }
    }

    public static String getAppMonitorInfo() throws Throwable {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Common", "getAppMonitorInfo");
        }
        if (C4665a.m20958c().m20959a() == null) {
            return "";
        }
        int iMyPid = Process.myPid();
        String processCpuUsage = getProcessCpuUsage(iMyPid);
        return (("" + processCpuUsage) + String.valueOf(getPSS(C4665a.m20958c().m20959a(), iMyPid)[2])).concat(",0,0,0,0");
    }

    public static ArrayList<String> getCpuAction() throws Throwable {
        BufferedReader bufferedReader;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Common", "getCpuAction");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        File file = new File("/proc/stat");
        if (!file.exists() || !file.canRead()) {
            return arrayList;
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file), 8192);
                try {
                    String line = bufferedReader.readLine();
                    if (line != null && !line.isEmpty() && line.indexOf(C11807bt.f67115w) != -1) {
                        String[] strArrSplit = line.trim().split(" ");
                        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                            if (strArrSplit[i10].indexOf(C11807bt.f67115w) == -1 && strArrSplit[i10].indexOf(" ") == -1 && !strArrSplit[i10].isEmpty()) {
                                arrayList.add(strArrSplit[i10]);
                            }
                        }
                    }
                } catch (FileNotFoundException e10) {
                    e = e10;
                    bufferedReader2 = bufferedReader;
                    e.printStackTrace();
                    bufferedReader = bufferedReader2;
                } catch (IOException e11) {
                    e = e11;
                    bufferedReader2 = bufferedReader;
                    e.printStackTrace();
                    bufferedReader = bufferedReader2;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    closeReader(bufferedReader2);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e12) {
            e = e12;
        } catch (IOException e13) {
            e = e13;
        }
        closeReader(bufferedReader);
        return arrayList;
    }

    public static int[] getNavigationHwContextState() {
        return C5424a.m26114a();
    }

    public static long[] getPSS(Context context, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Common", "getPSS");
        }
        long[] jArr = new long[4];
        for (int i11 = 0; i11 < 4; i11++) {
            jArr[i11] = 0;
        }
        if (i10 >= 0) {
            Debug.MemoryInfo[] processMemoryInfo = ((ActivityManager) context.getSystemService("activity")).getProcessMemoryInfo(new int[]{i10});
            if (processMemoryInfo != null && processMemoryInfo.length >= 1) {
                Debug.MemoryInfo memoryInfo = processMemoryInfo[0];
                jArr[0] = memoryInfo.nativePss;
                jArr[1] = memoryInfo.dalvikPss;
                jArr[2] = memoryInfo.getTotalPss();
                jArr[3] = memoryInfo.getTotalSharedDirty();
            }
        }
        return jArr;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    public static String getProcessCpu(int i10) throws Throwable {
        double dDiv;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Common", "getProcessCpu");
        }
        String str = "";
        if (i10 < 0) {
            return "";
        }
        String[] processCpuAction = getProcessCpuAction(i10);
        if (processCpuAction != null) {
            pCpu = 0.0d;
            for (int i11 = 1; i11 < processCpuAction.length; i11++) {
                pCpu += Double.parseDouble(processCpuAction[i11]);
            }
        }
        ArrayList<String> cpuAction = getCpuAction();
        if (cpuAction != null) {
            aCpu = 0.0d;
            for (int i12 = 0; i12 < cpuAction.size(); i12++) {
                aCpu += Double.parseDouble(cpuAction.get(i12));
            }
        }
        double d10 = aCpu - o_aCpu;
        if (d10 != 0.0d) {
            dDiv = div((pCpu - o_pCpu) * 100.0d, d10, 2);
            if (dDiv < 0.0d) {
                dDiv = 0.0d;
            } else if (dDiv > 100.0d) {
                dDiv = 100.0d;
            }
        } else {
            dDiv = 0.0d;
        }
        ArrayList arrayList = new ArrayList();
        getProcessThreadAction(arrayList, i10);
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            ThreadData threadData = (ThreadData) arrayList.get(i13);
            double d11 = threadData.tcpu;
            Double d12 = f22762hm.get(Long.valueOf(threadData.threadId));
            double d13 = aCpu - o_aCpu;
            double dDiv2 = d13 != 0.0d ? d12 == null ? div((d11 - 0.0d) * 100.0d, d13, 0) : div((d11 - d12.doubleValue()) * 100.0d, aCpu - o_aCpu, 0) : 0.0d;
            if (dDiv2 < 0.0d) {
                dDiv2 = 0.0d;
            } else if (dDiv2 > 100.0d) {
                dDiv2 = 100.0d;
            }
            if (dDiv2 > 0.0d) {
                str = str + threadData.threadName + SystemInfoUtil.COLON + Double.toString(dDiv2) + ";";
            }
        }
        f22762hm.clear();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            ThreadData threadData2 = (ThreadData) arrayList.get(i14);
            f22762hm.put(new Long(threadData2.threadId), new Double(threadData2.tcpu));
        }
        String string = Double.toString(dDiv);
        if (str != null && !str.isEmpty()) {
            string = (string + "(").concat(str).concat(")");
        }
        o_pCpu = pCpu;
        o_aCpu = aCpu;
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static String[] getProcessCpuAction(int i10) throws Throwable {
        BufferedReader bufferedReader;
        IOException e10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Common", "getProcessCpuAction");
        }
        String str = "/proc/" + i10 + "/stat";
        String[] strArr = new String[3];
        for (int i11 = 0; i11 < 3; i11++) {
            strArr[i11] = "0";
        }
        ?? file = new File(str);
        if (!file.exists() || !file.canRead()) {
            return strArr;
        }
        ?? r10 = 0;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader((File) file), 8192);
                try {
                    String line = bufferedReader.readLine();
                    file = bufferedReader;
                    if (line != null) {
                        file = bufferedReader;
                        if (!line.isEmpty()) {
                            String[] strArrSplit = line.trim().split(" ");
                            file = bufferedReader;
                            if (strArrSplit.length >= 15) {
                                strArr[0] = strArrSplit[1];
                                strArr[1] = strArrSplit[13];
                                strArr[2] = strArrSplit[14];
                                file = bufferedReader;
                            }
                        }
                    }
                } catch (IOException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                    file = bufferedReader;
                }
            } catch (Throwable th2) {
                ?? r11 = file;
                th = th2;
                r10 = r11;
                closeReader(r10);
                throw th;
            }
        } catch (IOException e12) {
            bufferedReader = null;
            e10 = e12;
        } catch (Throwable th3) {
            th = th3;
            closeReader(r10);
            throw th;
        }
        closeReader(file);
        return strArr;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    public static String getProcessCpuUsage(int i10) throws Throwable {
        double dDiv;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Common", "getProcessCpuUsage");
        }
        String strConcat = "";
        if (i10 >= 0) {
            ArrayList arrayList = new ArrayList();
            getProcessThreadAction(arrayList, i10);
            String[] processCpuAction = getProcessCpuAction(i10);
            if (processCpuAction != null) {
                pCpu = Double.parseDouble(processCpuAction[1]) + Double.parseDouble(processCpuAction[2]);
            }
            ArrayList<String> cpuAction = getCpuAction();
            double d10 = 0.0d;
            if (cpuAction != null) {
                aCpu = 0.0d;
                for (int i11 = 0; i11 < cpuAction.size(); i11++) {
                    aCpu += Double.parseDouble(cpuAction.get(i11));
                }
            }
            double d11 = aCpu - o_aCpu;
            double d12 = 100.0d;
            if (d11 != 0.0d) {
                dDiv = div((pCpu - o_pCpu) * 100.0d, d11, 2);
                if (dDiv < 0.0d) {
                    dDiv = 0.0d;
                } else if (dDiv > 100.0d) {
                    dDiv = 100.0d;
                }
            } else {
                dDiv = 0.0d;
            }
            String strConcat2 = "";
            int i12 = 0;
            while (i12 < arrayList.size()) {
                ThreadData threadData = (ThreadData) arrayList.get(i12);
                double d13 = threadData.tcpu;
                double d14 = d10;
                Double d15 = f22762hm.get(Long.valueOf(threadData.threadId));
                double d16 = d12;
                double d17 = aCpu - o_aCpu;
                double dDiv2 = d17 != d14 ? d15 == null ? div((d13 - d14) * d16, d17, 0) : div((d13 - d15.doubleValue()) * d16, aCpu - o_aCpu, 0) : d14;
                if (dDiv2 < d14) {
                    dDiv2 = d14;
                } else if (dDiv2 > d16) {
                    dDiv2 = d16;
                }
                if (dDiv2 > d14) {
                    strConcat2 = strConcat2 + Long.toString(threadData.threadId) + SystemInfoUtil.COLON + threadData.threadName + SystemInfoUtil.COLON + Double.toString(dDiv2) + "#";
                }
                i12++;
                d10 = d14;
                d12 = d16;
            }
            if (strConcat2.isEmpty()) {
                strConcat2 = strConcat2.concat("#");
            }
            f22762hm.clear();
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                ThreadData threadData2 = (ThreadData) arrayList.get(i13);
                f22762hm.put(new Long(threadData2.threadId), new Double(threadData2.tcpu));
            }
            o_pCpu = pCpu;
            o_aCpu = aCpu;
            strConcat = ("" + Double.toString(dDiv)).concat("#").concat(strConcat2);
        }
        p_jif = pCpu;
        return strConcat;
    }

    public static void getProcessThreadAction(ArrayList<ThreadData> arrayList, int i10) throws Throwable {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Common", "getProcessThreadAction");
        }
        String str = "/proc/" + i10 + "/task";
        File file = new File(str);
        if (file.exists() && file.canRead()) {
            for (File file2 : file.listFiles()) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    BufferedReader bufferedReader = null;
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new FileReader(new File(str + WatchConstant.FAT_FS_ROOT + name + "/stat")), 512);
                        try {
                            String line = bufferedReader2.readLine();
                            if (line != null && !line.isEmpty()) {
                                String strTrim = line.trim();
                                ThreadData threadData = new ThreadData();
                                threadData.threadId = Long.parseLong(name);
                                int iIndexOf = strTrim.indexOf("(");
                                int iIndexOf2 = strTrim.indexOf(")");
                                if (iIndexOf != -1 && iIndexOf2 != -1) {
                                    String strSubstring = strTrim.substring(iIndexOf + 1, iIndexOf2);
                                    threadData.threadName = strSubstring;
                                    threadData.threadName = strSubstring.replace('#', ' ');
                                    String[] strArrSplit = strTrim.split(" ");
                                    if (strArrSplit.length >= 15) {
                                        threadData.tcpu = Double.valueOf(strArrSplit[13]).doubleValue() + Double.valueOf(strArrSplit[14]).doubleValue();
                                    } else {
                                        threadData.tcpu = 0.0d;
                                    }
                                    arrayList.add(threadData);
                                }
                            }
                        } catch (IOException unused) {
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                            closeReader(bufferedReader);
                            throw th;
                        }
                        bufferedReader = bufferedReader2;
                    } catch (IOException unused2) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    closeReader(bufferedReader);
                }
            }
        }
    }

    public static boolean sendCurrentTrafficState(long j10, int i10, int i11) {
        String strM38058g = C7261e0.m38058g();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("hwloc", "车道状态 timestamp:" + j10 + " curlane:" + i10 + " totallane:" + i11);
        }
        C4751a.m21395a().m21403a(new C5421b(strM38058g, j10, i10, i11));
        return true;
    }

    public static boolean sendMapMatchingResult(double d10, double d11, double d12, double d13, float f10, int i10, int i11, boolean z10, boolean z11, long j10, boolean z12) {
        C5420a c5420a = new C5420a(j10, Math.round(d10 * 100000.0d) / 100000.0d, Math.round(d11 * 100000.0d) / 100000.0d, Math.round(d12 * 100000.0d) / 100000.0d, Math.round(d13 * 100000.0d) / 100000.0d, f10, i10, i11, z10, z11, z12);
        if (BNSettingManager.isShowJavaLog()) {
            SDKDebugFileUtil.get(SDKDebugFileUtil.HUAWEI_MM_LOCATION).asyncAdd(c5420a.toString());
        }
        if (!C7360b.m38647b().m38648a()) {
            return true;
        }
        C4751a.m21395a().m21396d(c5420a);
        return true;
    }

    public static boolean sendMapMatchingResultForOS(long j10, float f10, float f11, double d10, double d11, double d12, double d13, float f12) {
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k == null) {
            return true;
        }
        interfaceC4704lM21161k.mo19969a(j10, f10, f11, d10, d11, d12, d13, f12);
        return true;
    }

    public static boolean sendNavigationDelayMsg(int i10, long j10, int i11) {
        String strM38058g = C7261e0.m38058g();
        String strValueOf = String.valueOf(j10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("huawei", "引擎调用上层接口 - sendNavigationDelayMsg，type:" + i10 + ", timestamp: " + j10 + ", distanceToCrossroad: " + i11 + ", packageName: " + strM38058g);
        }
        C4751a.m21395a().m21403a(new C5422c(strM38058g, i10, strValueOf, i11));
        return true;
    }

    public static boolean sendTurnState(long j10, int i10) {
        String strM38058g = C7261e0.m38058g();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("hwloc", "车道转弯状态 timestamp:" + j10 + " turn:" + i10);
        }
        C4751a.m21395a().m21403a(new C5423d(strM38058g, j10, i10));
        return true;
    }
}
