package com.baidu.platform.comapi.cache.p175sp;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapapi.JNIInitializer;
import java.util.HashMap;
import java.util.Map;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes3.dex */
final class SpStorageService {

    /* JADX INFO: renamed from: a */
    private static final Map<String, C7602a> f36691a = new HashMap();

    /* JADX INFO: renamed from: b */
    private SpStorageConfig f36692b;

    /* JADX INFO: renamed from: c */
    private C7602a f36693c;

    private SpStorageService(SpStorageConfig spStorageConfig) {
        if (JNIInitializer.getCachedContext() == null) {
            return;
        }
        this.f36692b = spStorageConfig;
        String storageName = spStorageConfig.getStorageName();
        if (!spStorageConfig.isCacheModel()) {
            this.f36693c = new C7602a(JNIInitializer.getCachedContext().getSharedPreferences(storageName, 0));
            return;
        }
        Map<String, C7602a> map = f36691a;
        C7602a c7602a = map.get(storageName);
        if (c7602a != null) {
            this.f36693c = c7602a;
            return;
        }
        C7602a c7602a2 = new C7602a(JNIInitializer.getCachedContext().getSharedPreferences(storageName, 0));
        this.f36693c = c7602a2;
        map.put(storageName, c7602a2);
    }

    /* JADX INFO: renamed from: a */
    private void m40637a() {
        synchronized (this.f36692b) {
            try {
                C7602a c7602a = this.f36693c;
                if (c7602a.f36695b != null) {
                    return;
                }
                c7602a.f36695b = c7602a.f36694a.edit();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40645b(String str, int i10) {
        synchronized (this.f36692b) {
            m40637a();
            this.f36693c.f36695b.putInt(str, i10).apply();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.cache.sp.SpStorageService$a */
    public static class C7602a {

        /* JADX INFO: renamed from: a */
        private final SharedPreferences f36694a;

        /* JADX INFO: renamed from: b */
        private SharedPreferences.Editor f36695b;

        public C7602a(SharedPreferences sharedPreferences) {
            this.f36694a = sharedPreferences;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40644b(String str, float f10) {
        synchronized (this.f36692b) {
            m40637a();
            this.f36693c.f36695b.putFloat(str, f10).apply();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40646b(String str, long j10) {
        synchronized (this.f36692b) {
            m40637a();
            this.f36693c.f36695b.putLong(str, j10).apply();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m40639a(String str, int i10) {
        int i11;
        synchronized (this.f36692b) {
            i11 = this.f36693c.f36694a.getInt(str, i10);
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public void m40648b(String str, boolean z10) {
        synchronized (this.f36692b) {
            m40637a();
            this.f36693c.f36695b.putBoolean(str, z10).apply();
        }
    }

    /* JADX INFO: renamed from: a */
    public float m40638a(String str, float f10) {
        float f11;
        synchronized (this.f36692b) {
            f11 = this.f36693c.f36694a.getFloat(str, f10);
        }
        return f11;
    }

    /* JADX INFO: renamed from: a */
    public long m40640a(String str, long j10) {
        long j11;
        synchronized (this.f36692b) {
            j11 = this.f36693c.f36694a.getLong(str, j10);
        }
        return j11;
    }

    /* JADX INFO: renamed from: b */
    public void m40647b(String str, String str2) {
        synchronized (this.f36692b) {
            m40637a();
            this.f36693c.f36695b.putString(str, str2).apply();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40643a(String str, boolean z10) {
        boolean z11;
        synchronized (this.f36692b) {
            z11 = this.f36693c.f36694a.getBoolean(str, z10);
        }
        return z11;
    }

    /* JADX INFO: renamed from: a */
    public String m40641a(String str, String str2) {
        String string;
        synchronized (this.f36692b) {
            string = this.f36693c.f36694a.getString(str, str2);
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    public void m40642a(String str) {
        synchronized (this.f36692b) {
            m40637a();
            this.f36693c.f36695b.remove(str).apply();
        }
    }

    /* JADX INFO: renamed from: a */
    public static SpStorageService m40636a(SpStorageConfig spStorageConfig) {
        if (!TextUtils.isEmpty(spStorageConfig.getStorageName())) {
            return new SpStorageService(spStorageConfig);
        }
        C18246q0.m88765a();
        return null;
    }
}
