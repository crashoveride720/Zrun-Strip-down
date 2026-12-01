package com.baidu.navisdk.p159ui.util;

import android.os.SystemClock;
import android.util.LruCache;
import com.baidu.navisdk.util.common.C7267h0;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7084f {

    /* JADX INFO: renamed from: a */
    private static final Object f34557a = new Object();

    /* JADX INFO: renamed from: b */
    private static final a f34558b = new a(64);

    /* JADX INFO: renamed from: c */
    private static final ConcurrentHashMap<String, Long> f34559c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.util.f$a */
    public static class a extends LruCache<String, Long> {
        public a(int i10) {
            super(i10);
        }

        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z10, String str, Long l10, Long l11) {
            super.entryRemoved(z10, str, l10, l11);
            if (!z10 || l10 == null || str == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - l10.longValue() > 20000) {
                C7084f.f34559c.clear();
            } else {
                C7084f.f34559c.put(str, l10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37827a(String str, long j10) {
        boolean z10;
        C7267h0.m38095a(str, "fast click tag can not be null!");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (f34557a) {
            try {
                a aVar = f34558b;
                Long lRemove = aVar.get(str);
                if (lRemove == null) {
                    lRemove = f34559c.remove(str);
                }
                z10 = lRemove != null && jElapsedRealtime - lRemove.longValue() <= j10;
                if (!z10) {
                    aVar.put(str, Long.valueOf(jElapsedRealtime));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m37828b() {
        return m37827a("fast_click_default_tag", 800L);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37825a(long j10) {
        return m37827a("fast_click_default_tag", j10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37826a(String str) {
        return m37827a(str, 800L);
    }
}
