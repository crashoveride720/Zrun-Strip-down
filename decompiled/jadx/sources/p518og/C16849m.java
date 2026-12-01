package p518og;

import java.util.logging.Logger;

/* JADX INFO: renamed from: og.m */
/* JADX INFO: loaded from: classes4.dex */
public final class C16849m {

    /* JADX INFO: renamed from: a */
    public final Object f87252a = new Object();

    /* JADX INFO: renamed from: b */
    public final String f87253b;

    /* JADX INFO: renamed from: c */
    public volatile Logger f87254c;

    public C16849m(Class<?> cls) {
        this.f87253b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public Logger m84204a() {
        Logger logger = this.f87254c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f87252a) {
            try {
                Logger logger2 = this.f87254c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f87253b);
                this.f87254c = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
