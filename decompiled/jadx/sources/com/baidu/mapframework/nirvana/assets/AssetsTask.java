package com.baidu.mapframework.nirvana.assets;

import android.content.Context;
import com.baidu.mapframework.nirvana.NirvanaTask;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class AssetsTask extends NirvanaTask {

    /* JADX INFO: renamed from: c */
    private final String f20115c;

    /* JADX INFO: renamed from: d */
    private final Context f20116d;

    /* JADX INFO: renamed from: e */
    private int f20117e = 2;

    /* JADX INFO: renamed from: f */
    private InputStream f20118f;

    public AssetsTask(Context context, String str) {
        this.f20116d = context;
        this.f20115c = str;
    }

    /* JADX INFO: renamed from: a */
    public void m17391a(InputStream inputStream) {
        this.f20118f = inputStream;
    }

    /* JADX INFO: renamed from: b */
    public Context m17392b() {
        return this.f20116d;
    }

    /* JADX INFO: renamed from: c */
    public String m17393c() {
        return this.f20115c;
    }

    public InputStream getInputStream() {
        return this.f20118f;
    }

    public void setAccessMode(int i10) {
        this.f20117e = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m17390a() {
        return this.f20117e;
    }
}
