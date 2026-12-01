package com.baidu.p055ar;

import com.baidu.p055ar.remoteres.IDuMixResProcessor;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.ar.id */
/* JADX INFO: loaded from: classes.dex */
public class C3206id implements IDuMixResProcessor {

    /* JADX INFO: renamed from: xV */
    private static final String[] f15188xV = {"dlModels/gesture", "dlModels/hairSeg"};

    /* JADX INFO: renamed from: xJ */
    private boolean f15189xJ = false;

    /* JADX INFO: renamed from: xK */
    private boolean f15190xK = false;

    /* JADX INFO: renamed from: xL */
    private boolean f15191xL = false;

    /* JADX INFO: renamed from: P */
    public void m14106P(boolean z10) {
        this.f15189xJ = z10;
    }

    /* JADX INFO: renamed from: b */
    public void m14107b(DuMixController duMixController, File file) {
        if (duMixController == null || this.f15189xJ) {
            return;
        }
        for (String str : f15188xV) {
            File file2 = new File(file, str);
            if (file2.exists()) {
                duMixController.setMdlModelPath(file2.getAbsolutePath());
            }
        }
        this.f15190xK = false;
        this.f15189xJ = true;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public String getBusinessTag() {
        return "egl_core";
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isLoaded() {
        return this.f15189xJ;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isReady(File file, File file2) {
        if (this.f15190xK) {
            return false;
        }
        if (this.f15189xJ) {
            return true;
        }
        if (!this.f15191xL && !new File(file, "libdumixar.so").exists()) {
            return false;
        }
        for (String str : f15188xV) {
            if (!new File(file2, str + "/dl_config.json").exists()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean load(DuMixController duMixController, File file, File file2) {
        try {
            C3135fn.require("dumixar");
            this.f15190xK = false;
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            this.f15190xK = true;
            return false;
        }
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public void setUseLocalLib() {
        this.f15191xL = true;
    }
}
