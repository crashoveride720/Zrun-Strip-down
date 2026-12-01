package com.efs.sdk.memleaksdk.monitor.internal;

import android.system.Os;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ab */
/* JADX INFO: loaded from: classes3.dex */
public class C8349ab extends AbstractC8352ae {

    /* JADX INFO: renamed from: b */
    private int f40357b = 0;

    /* JADX INFO: renamed from: c */
    private int f40358c = 0;

    /* JADX INFO: renamed from: e */
    private int m44121e() {
        File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
        if (fileArrListFiles != null) {
            return fileArrListFiles.length;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private void m44122f() {
        File[] fileArrListFiles;
        FileOutputStream fileOutputStream;
        if (this.f40358c <= m44338a().getMaxOverThresholdCount() && (fileArrListFiles = new File("/proc/self/fd").listFiles()) != null) {
            C8438g.m44643b("UMonitor.Fd", "over threshold dump fd if need.");
            StringBuilder sb2 = new StringBuilder();
            for (File file : fileArrListFiles) {
                try {
                    sb2.append(Os.readlink(file.getPath()));
                    sb2.append(SystemInfoUtil.COMMA);
                } catch (Throwable unused) {
                }
            }
            sb2.setLength(sb2.length() - 1);
            try {
                fileOutputStream = new FileOutputStream(C8436e.m44624a(C8436e.m44635e()), false);
                try {
                    fileOutputStream.write(sb2.toString().getBytes());
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                fileOutputStream = null;
            }
            C8440i.m44652a(fileOutputStream);
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: b */
    public boolean mo44123b() {
        int iM44121e = m44121e();
        if (iM44121e <= m44338a().getFdThreshold() || iM44121e < this.f40357b - 50) {
            m44124c();
        } else {
            int i10 = this.f40358c + 1;
            this.f40358c = i10;
            C8438g.m44645c("UMonitor.Fd", String.format(Locale.US, "match: overThresholdCount: %d, fdCount: %d", Integer.valueOf(i10), Integer.valueOf(iM44121e)));
            m44122f();
        }
        this.f40357b = iM44121e;
        return this.f40358c >= m44338a().getMaxOverThresholdCount();
    }

    /* JADX INFO: renamed from: c */
    public void m44124c() {
        this.f40357b = 0;
        this.f40358c = 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: d */
    public String mo44125d() {
        return "reason_fd";
    }
}
