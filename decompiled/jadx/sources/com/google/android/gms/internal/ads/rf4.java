package com.google.android.gms.internal.ads;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class rf4 {

    /* JADX INFO: renamed from: a */
    public final f74 f55597a = new f74();

    /* JADX INFO: renamed from: b */
    public final String f55598b;

    /* JADX INFO: renamed from: c */
    public volatile Logger f55599c;

    public rf4(Class cls) {
        this.f55598b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public final Logger m55114a() {
        Logger logger = this.f55599c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f55597a) {
            try {
                Logger logger2 = this.f55599c;
                if (logger2 != null) {
                    return logger2;
                }
                this.f55599c = Logger.getLogger(this.f55598b);
                return this.f55599c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
