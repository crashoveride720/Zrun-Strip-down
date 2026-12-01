package com.baidu.mshield.p114x6.p119f.p120m;

import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.mshield.p114x6.p119f.C4223f;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.m.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4232c {

    /* JADX INFO: renamed from: a */
    public static C4232c f20927a = null;

    /* JADX INFO: renamed from: b */
    public static int f20928b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    public static long f20929c = 120;

    /* JADX INFO: renamed from: d */
    public ThreadPoolExecutor f20930d;

    /* JADX INFO: renamed from: com.baidu.mshield.x6.f.m.c$a */
    public class a implements FileFilter {
        public a(C4232c c4232c) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    public C4232c() {
        int iM18673a = (m18673a() / 2) + 2;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iM18673a > 5 ? 5 : iM18673a, f20928b, f20929c, TimeUnit.SECONDS, new PriorityBlockingQueue());
        this.f20930d = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new ThreadFactoryC4231b());
    }

    /* JADX INFO: renamed from: b */
    public static C4232c m18672b() {
        synchronized (C4232c.class) {
            try {
                if (f20927a == null) {
                    f20927a = new C4232c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f20927a;
    }

    /* JADX INFO: renamed from: a */
    public int m18673a() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new a(this)).length;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return 2;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18675c() {
        try {
            this.f20930d.shutdownNow();
            f20927a = null;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18674a(InterfaceRunnableC4233d interfaceRunnableC4233d) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            this.f20930d.execute(interfaceRunnableC4233d);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }
}
