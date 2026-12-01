package com.baidu.navcore.http.handler;

import java.io.File;

/* JADX INFO: renamed from: com.baidu.navcore.http.handler.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4248c extends AbstractC4246a {

    /* JADX INFO: renamed from: e */
    private File f20977e;

    public AbstractC4248c(File file) {
        this.f20977e = file;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18697a(int i10, File file);

    /* JADX INFO: renamed from: a */
    public abstract void mo18698a(int i10, Throwable th2, File file);

    @Override // com.baidu.navcore.http.handler.AbstractC4246a
    /* JADX INFO: renamed from: a */
    public void mo18699a(int i10, byte[] bArr) {
        mo18697a(i10, this.f20977e);
    }

    @Override // com.baidu.navcore.http.handler.AbstractC4246a
    /* JADX INFO: renamed from: a */
    public void mo18700a(int i10, byte[] bArr, Throwable th2) {
        mo18698a(i10, th2, this.f20977e);
    }
}
