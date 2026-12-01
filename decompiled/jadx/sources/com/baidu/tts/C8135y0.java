package com.baidu.tts;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.baidu.tts.y0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8135y0 {

    /* JADX INFO: renamed from: g */
    public static volatile C8135y0 f39447g;

    /* JADX INFO: renamed from: b */
    public ExecutorService f39449b;

    /* JADX INFO: renamed from: c */
    public C7988b1 f39450c;

    /* JADX INFO: renamed from: d */
    public C8141z0 f39451d = new C8141z0();

    /* JADX INFO: renamed from: e */
    public a f39452e = a.RELEASE;

    /* JADX INFO: renamed from: f */
    public boolean f39453f = false;

    /* JADX INFO: renamed from: a */
    public List<InterfaceC8121w0> f39448a = m43050a();

    /* JADX INFO: renamed from: com.baidu.tts.y0$a */
    public enum a {
        DEVELOP,
        RELEASE
    }

    /* JADX INFO: renamed from: com.baidu.tts.y0$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public C8129x0 f39457a;

        public b(C8129x0 c8129x0) {
            this.f39457a = c8129x0;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator<InterfaceC8121w0> it = C8135y0.this.f39448a.iterator();
            while (it.hasNext()) {
                it.next().mo42848a(this.f39457a, null, C8135y0.f39447g);
            }
        }
    }

    public C8135y0() {
        C7988b1 c7988b1 = new C7988b1();
        this.f39450c = c7988b1;
        this.f39448a.add(c7988b1);
        this.f39449b = Executors.newSingleThreadExecutor(new ThreadFactoryC7983a3("LoggerChainPoolThread"));
    }

    /* JADX INFO: renamed from: a */
    public void m43051a(int i10, String str, String str2) {
        C8129x0 c8129x0 = new C8129x0();
        c8129x0.f39320d = System.currentTimeMillis();
        c8129x0.f39317a = i10;
        c8129x0.f39318b = str;
        c8129x0.f39319c = str2;
        int iOrdinal = this.f39452e.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                return;
            }
            int i11 = c8129x0.f39317a;
            if (this.f39453f || Log.isLoggable("TTSLOG", i11)) {
                this.f39451d.m43065a(c8129x0);
                return;
            }
            return;
        }
        this.f39451d.m43065a(c8129x0);
        try {
            ExecutorService executorService = this.f39449b;
            if (executorService == null || executorService.isShutdown()) {
                return;
            }
            this.f39449b.execute(new b(c8129x0));
        } catch (Exception e10) {
            Log.e("LoggerChain", "executeWork exception=" + e10.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC8121w0> m43050a() {
        List<InterfaceC8121w0> list = this.f39448a;
        return list == null ? new CopyOnWriteArrayList() : list;
    }
}
