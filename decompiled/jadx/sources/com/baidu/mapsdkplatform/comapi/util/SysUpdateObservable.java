package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SysUpdateObservable {

    /* JADX INFO: renamed from: a */
    private static volatile SysUpdateObservable f20585a;

    /* JADX INFO: renamed from: b */
    private List<SysUpdateObserver> f20586b;

    private SysUpdateObservable() {
        this.f20586b = null;
        this.f20586b = new ArrayList();
    }

    public static SysUpdateObservable getInstance() {
        if (f20585a == null) {
            synchronized (SysUpdateObservable.class) {
                try {
                    if (f20585a == null) {
                        f20585a = new SysUpdateObservable();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f20585a;
    }

    public synchronized void addObserver(SysUpdateObserver sysUpdateObserver) {
        this.f20586b.add(sysUpdateObserver);
    }

    public synchronized void init(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f20586b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.init(str);
            }
        }
    }

    public synchronized void updateCuid(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f20586b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateCuid(str);
            }
        }
    }

    public synchronized void updateNetworkInfo(Context context) {
        for (SysUpdateObserver sysUpdateObserver : this.f20586b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateNetworkInfo(context);
            }
        }
    }

    public synchronized void updateNetworkProxy(Context context) {
        for (SysUpdateObserver sysUpdateObserver : this.f20586b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateNetworkProxy(context);
            }
        }
    }

    public synchronized void updatePhoneInfo(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f20586b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updatePhoneInfo(str);
            }
        }
    }

    public synchronized void updateZid(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f20586b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateZid(str);
            }
        }
    }
}
