package com.baidu.platform.comjni.map.favorite;

import android.os.Bundle;
import com.baidu.platform.comjni.JNIBaseApi;

/* JADX INFO: loaded from: classes3.dex */
public class NAFavorite extends JNIBaseApi {

    /* JADX INFO: renamed from: a */
    private long f38395a = 0;

    private native boolean nativeAdd(long j10, String str, String str2);

    private native boolean nativeClear(long j10);

    private native boolean nativeCloseCache(long j10);

    private native long nativeCreate();

    private native boolean nativeDelete(long j10);

    private native int nativeGetAll(long j10, Bundle bundle);

    private native int nativeGetLength(long j10);

    private native int nativeGetRelations(long j10, String str, Bundle bundle, int i10);

    private native String nativeGetValue(long j10, String str);

    private native boolean nativeIsExist(long j10, String str);

    private native boolean nativeLoad(long j10, String str, String str2, String str3, int i10, int i11, int i12);

    private native int nativeRelease(long j10);

    private native boolean nativeRemove(long j10, String str);

    private native boolean nativeResumeCache(long j10);

    private native boolean nativeSaveCache(long j10);

    private native boolean nativeSetType(long j10, int i10);

    private native boolean nativeUpdate(long j10, String str, String str2);

    private native boolean nativeUpdateInOrder(long j10, String str, String str2);

    /* JADX INFO: renamed from: a */
    public boolean m42508a(String str, String str2, String str3, int i10, int i11, int i12) {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return false;
        }
        return nativeLoad(j10, str, str2, str3, i10, i11, i12);
    }

    /* JADX INFO: renamed from: b */
    public boolean m42510b(String str) {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return false;
        }
        try {
            return nativeIsExist(j10, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m42513c(String str) {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return false;
        }
        return nativeRemove(j10, str);
    }

    /* JADX INFO: renamed from: d */
    public boolean m42514d() {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return false;
        }
        return nativeSaveCache(j10);
    }

    /* JADX INFO: renamed from: c */
    public int m42512c() {
        return nativeRelease(this.f38395a);
    }

    /* JADX INFO: renamed from: b */
    public boolean m42511b(String str, String str2) {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return false;
        }
        return nativeUpdate(j10, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public long m42509b() {
        long jNativeCreate = nativeCreate();
        this.f38395a = jNativeCreate;
        return jNativeCreate;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42506a(int i10) {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return false;
        }
        return nativeSetType(j10, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m42507a(String str, String str2) {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return false;
        }
        return nativeAdd(j10, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m42505a() {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return false;
        }
        return nativeClear(j10);
    }

    /* JADX INFO: renamed from: a */
    public String m42504a(String str) {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return null;
        }
        try {
            return nativeGetValue(j10, str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m42503a(Bundle bundle) {
        long j10 = this.f38395a;
        if (j10 == 0) {
            return 0;
        }
        try {
            return nativeGetAll(j10, bundle);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
