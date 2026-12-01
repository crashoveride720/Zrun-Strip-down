package com.baidu.mshield.p102x0.p104d.p105h;

import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p104d.C4179d;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.mshield.x0.d.h.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4186d {

    /* JADX INFO: renamed from: a */
    public static C4186d f20796a = null;

    /* JADX INFO: renamed from: b */
    public static int f20797b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    public static long f20798c = 120;

    /* JADX INFO: renamed from: d */
    public ThreadPoolExecutor f20799d;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.d.h.d$a */
    public class a implements FileFilter {
        public a(C4186d c4186d) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    public C4186d() {
        int iM18318a = (m18318a() / 2) + 2;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iM18318a > 5 ? 5 : iM18318a, f20797b, f20798c, TimeUnit.SECONDS, new PriorityBlockingQueue());
        this.f20799d = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new ThreadFactoryC4185c());
    }

    /* JADX INFO: renamed from: b */
    public static C4186d m18317b() {
        synchronized (C4186d.class) {
            try {
                if (f20796a == null) {
                    f20796a = new C4186d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f20796a;
    }

    /* JADX INFO: renamed from: a */
    public int m18318a() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new a(this)).length;
        } catch (Throwable unused) {
            return 2;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18320c() {
        try {
            this.f20799d.shutdownNow();
            f20796a = null;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18319a(InterfaceRunnableC4183a interfaceRunnableC4183a) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            this.f20799d.execute(interfaceRunnableC4183a);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }
}
