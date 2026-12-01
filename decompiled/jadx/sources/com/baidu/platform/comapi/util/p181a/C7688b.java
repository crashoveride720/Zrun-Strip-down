package com.baidu.platform.comapi.util.p181a;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.p233vi.VIContext;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.a.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7688b {

    /* JADX INFO: renamed from: a */
    private String f37260a;

    /* JADX INFO: renamed from: b */
    private String f37261b;

    /* JADX INFO: renamed from: c */
    private String f37262c;

    /* JADX INFO: renamed from: d */
    private String f37263d;

    /* JADX INFO: renamed from: e */
    private String f37264e;

    /* JADX INFO: renamed from: f */
    private String f37265f;

    /* JADX INFO: renamed from: g */
    private String f37266g;

    /* JADX INFO: renamed from: a */
    public void m40974a(Context context) {
        this.f37260a = context.getFilesDir().getAbsolutePath();
        String absolutePath = context.getCacheDir().getAbsolutePath();
        this.f37263d = absolutePath;
        this.f37264e = absolutePath;
        this.f37261b = Environment.getExternalStorageDirectory().getPath();
        this.f37262c = Environment.getExternalStorageDirectory().getPath();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            this.f37265f = externalFilesDir.getAbsolutePath();
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            this.f37266g = externalCacheDir.getAbsolutePath();
        }
    }

    /* JADX INFO: renamed from: b */
    public String m40975b() {
        if (TextUtils.isEmpty(this.f37265f)) {
            m40974a(VIContext.getContext());
        }
        return this.f37265f;
    }

    /* JADX INFO: renamed from: c */
    public String m40976c() {
        if (TextUtils.isEmpty(this.f37263d)) {
            m40974a(VIContext.getContext());
        }
        return this.f37263d;
    }

    /* JADX INFO: renamed from: d */
    public String m40977d() {
        if (TextUtils.isEmpty(this.f37260a)) {
            m40974a(VIContext.getContext());
        }
        return this.f37260a;
    }

    /* JADX INFO: renamed from: e */
    public String m40978e() {
        if (TextUtils.isEmpty(this.f37261b)) {
            m40974a(VIContext.getContext());
        }
        return this.f37261b;
    }

    /* JADX INFO: renamed from: a */
    public String m40973a() {
        if (TextUtils.isEmpty(this.f37262c)) {
            m40974a(VIContext.getContext());
        }
        return this.f37262c;
    }
}
