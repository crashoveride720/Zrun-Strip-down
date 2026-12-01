package com.qix.library.legacysdk;

import android.app.Application;
import com.jieli.watchtool.JLBluetoothHelper;
import com.qix.library.legacysdk.internal.LegacyManager;
import com.qix.library.legacysdk.internal.LegacyManagerImpl;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes3.dex */
public final class LegacySdk {
    private static volatile Application app;
    private static volatile LegacySdkConfig config = new LegacySdkConfig();
    private static volatile LegacyManager managerImpl;

    private LegacySdk() {
    }

    public static LegacySdkConfig config() {
        return config;
    }

    public static void init(Application application, LegacySdkConfig legacySdkConfig) {
        app = application;
        if (legacySdkConfig == null) {
            legacySdkConfig = new LegacySdkConfig();
        }
        config = legacySdkConfig;
        JLBluetoothHelper.getInstance().init(application);
    }

    public static LegacyManager manager() {
        if (managerImpl != null) {
            return managerImpl;
        }
        synchronized (LegacySdk.class) {
            try {
                if (managerImpl != null) {
                    return managerImpl;
                }
                managerImpl = new LegacyManagerImpl(requireApp());
                return managerImpl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static Application requireApp() {
        Application application = app;
        if (application != null) {
            return application;
        }
        C18248r0.m88772a("请先调用 LegacySdk.init(application)");
        return null;
    }

    public static void init(Application application) {
        init(application, new LegacySdkConfig());
    }
}
