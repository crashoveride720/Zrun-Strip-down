package com.baidu.navisdk.util.statistic;

import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7387c {

    /* JADX INFO: renamed from: a */
    long f35412a;

    /* JADX INFO: renamed from: b */
    long f35413b;

    /* JADX INFO: renamed from: c */
    long f35414c;

    /* JADX INFO: renamed from: d */
    long f35415d;

    /* JADX INFO: renamed from: e */
    String f35416e;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C7387c f35417a = new C7387c();
    }

    private C7387c() {
        this.f35416e = "/proc/" + Process.myPid() + "/stat";
    }

    /* JADX INFO: renamed from: a */
    private long m38936a(String str) {
        long j10 = 0;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.setLength(0);
            while (true) {
                String line = randomAccessFile.readLine();
                if (line == null) {
                    break;
                }
                stringBuffer.append(line + "\n");
            }
            String[] strArrSplit = stringBuffer.toString().split(" ");
            if (strArrSplit.length > 0) {
                j10 = Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[13]);
            }
            randomAccessFile.close();
            return j10;
        } catch (FileNotFoundException e10) {
            Log.e("", "FileNotFoundException: " + e10.getMessage());
            e10.printStackTrace();
            return j10;
        } catch (IOException e11) {
            e11.printStackTrace();
            return j10;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C7387c m38937d() {
        return b.f35417a;
    }

    /* JADX INFO: renamed from: b */
    public long m38939b() {
        long j10 = this.f35414c - this.f35412a;
        if (j10 <= 0) {
            return 0L;
        }
        return ((this.f35415d - this.f35413b) * 3600000) / j10;
    }

    /* JADX INFO: renamed from: c */
    public void m38940c() {
        this.f35412a = SystemClock.elapsedRealtime();
        this.f35413b = m38936a(this.f35416e);
        LogUtil.m37974e("CpuStat", "start jiffies=" + this.f35413b);
    }

    /* JADX INFO: renamed from: a */
    public void m38938a() {
        this.f35414c = SystemClock.elapsedRealtime();
        LogUtil.m37974e("CpuStat", "end jiffies=" + this.f35415d);
        this.f35415d = m38936a(this.f35416e);
    }
}
