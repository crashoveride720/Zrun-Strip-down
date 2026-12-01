package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Locale;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ag */
/* JADX INFO: loaded from: classes3.dex */
public class C8354ag extends AbstractC8352ae {

    /* JADX INFO: renamed from: b */
    private int f40362b = 0;

    /* JADX INFO: renamed from: c */
    private int f40363c = 0;

    /* JADX INFO: renamed from: e */
    private void m44127e() {
        File[] fileArrListFiles;
        if (this.f40363c > m44338a().getMaxOverThresholdCount() || (fileArrListFiles = new File("/proc/self/task").listFiles()) == null) {
            return;
        }
        C8438g.m44643b("UMonitor.Thread", "over threshold dump thread");
        StringBuilder sb2 = new StringBuilder();
        int length = fileArrListFiles.length;
        int i10 = 0;
        while (true) {
            Closeable closeable = null;
            if (i10 < length) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(fileArrListFiles[i10], "comm")));
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb2.append(line);
                            sb2.append(SystemInfoUtil.COMMA);
                        }
                        C8440i.m44652a(bufferedReader);
                    } catch (Throwable unused) {
                        closeable = bufferedReader;
                        C8440i.m44652a(closeable);
                    }
                } catch (Throwable unused2) {
                }
                i10++;
            } else {
                sb2.setLength(sb2.length() - 1);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(C8436e.m44624a(C8436e.m44634d()), false);
                    try {
                        fileOutputStream.write(sb2.toString().getBytes());
                        C8440i.m44652a(fileOutputStream);
                        return;
                    } catch (Throwable unused3) {
                        closeable = fileOutputStream;
                        C8440i.m44652a(closeable);
                        return;
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: b */
    public boolean mo44123b() {
        int i10 = C8355ah.f40368e.f40383a;
        if (i10 <= m44338a().getThreadThreshold() || i10 < this.f40362b - 50) {
            m44128c();
        } else {
            int i11 = this.f40363c + 1;
            this.f40363c = i11;
            C8438g.m44645c("UMonitor.Thread", String.format(Locale.US, "match: overThresholdCount: %d, threadCount: %d", Integer.valueOf(i11), Integer.valueOf(i10)));
            m44127e();
        }
        this.f40362b = i10;
        return this.f40363c > m44338a().getMaxOverThresholdCount();
    }

    /* JADX INFO: renamed from: c */
    public void m44128c() {
        this.f40362b = 0;
        this.f40363c = 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: d */
    public String mo44125d() {
        return "reason_thread";
    }
}
