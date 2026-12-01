package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.remoteres.IDuMixResProcessor;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.ar.ia */
/* JADX INFO: loaded from: classes.dex */
public class C3203ia implements IDuMixResProcessor {

    /* JADX INFO: renamed from: xJ */
    private boolean f15185xJ = false;

    /* JADX INFO: renamed from: xK */
    private boolean f15186xK = false;

    /* JADX INFO: renamed from: xU */
    private String f15187xU;

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public String getBusinessTag() {
        return TextUtils.isEmpty(this.f15187xU) ? "egl_core" : this.f15187xU;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isLoaded() {
        return this.f15185xJ;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isReady(File file, File file2) {
        return !this.f15186xK;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean load(DuMixController duMixController, File file, File file2) {
        try {
            this.f15186xK = false;
            this.f15185xJ = true;
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            this.f15186xK = true;
            return false;
        }
    }

    public void setBusinessTag(String str) {
        this.f15187xU = str;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public void setUseLocalLib() {
    }
}
