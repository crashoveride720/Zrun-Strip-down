package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.baidu.mapsdkplatform.comapi.Initializer;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4117d {

    /* JADX INFO: renamed from: a */
    private final boolean f20610a;

    /* JADX INFO: renamed from: b */
    private final String f20611b;

    /* JADX INFO: renamed from: c */
    private final String f20612c;

    /* JADX INFO: renamed from: d */
    private final String f20613d;

    /* JADX INFO: renamed from: e */
    private final String f20614e;

    /* JADX INFO: renamed from: f */
    private final String f20615f;

    public C4117d(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null || !externalFilesDir.exists()) {
                this.f20611b = context.getFilesDir().getPath();
            } else {
                this.f20611b = externalFilesDir.getPath();
            }
        } else if (Initializer.isAgreePrivacyMode()) {
            this.f20611b = Environment.getExternalStorageDirectory().getAbsolutePath();
        } else {
            this.f20611b = context.getFilesDir().getAbsolutePath();
        }
        this.f20610a = false;
        this.f20612c = this.f20611b + File.separator + "BaiduMapSDKNew";
        this.f20613d = context.getCacheDir().getAbsolutePath();
        this.f20614e = "";
        this.f20615f = "";
    }

    /* JADX INFO: renamed from: a */
    public String m17869a() {
        return this.f20611b + File.separator + "BaiduMapSDKNew";
    }

    /* JADX INFO: renamed from: b */
    public String m17870b() {
        return this.f20613d;
    }

    /* JADX INFO: renamed from: c */
    public String m17871c() {
        return this.f20611b;
    }

    /* JADX INFO: renamed from: d */
    public String m17872d() {
        return this.f20614e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C4117d.class.isInstance(obj)) {
            return false;
        }
        return this.f20611b.equals(((C4117d) obj).f20611b);
    }
}
