package com.baidu.p055ar.remoteres;

import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.DuMixController;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class CloudIRResProcessor implements IDuMixResProcessor {

    /* JADX INFO: renamed from: xI */
    private static final String[] f16050xI = {"dumixar"};

    /* JADX INFO: renamed from: xJ */
    private boolean f16051xJ = false;

    /* JADX INFO: renamed from: xK */
    private boolean f16052xK = false;

    /* JADX INFO: renamed from: xL */
    private boolean f16053xL = false;

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public String getBusinessTag() {
        return "egl_core";
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isLoaded() {
        return this.f16051xJ;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isReady(File file, File file2) {
        if (this.f16052xK) {
            return false;
        }
        if (!this.f16051xJ && !this.f16053xL) {
            for (String str : f16050xI) {
                if (!new File(file, "lib" + str + ".so").exists()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean load(DuMixController duMixController, File file, File file2) {
        try {
            if (!this.f16053xL) {
                for (String str : f16050xI) {
                    C3135fn.require(str);
                }
            }
            this.f16051xJ = true;
            this.f16052xK = false;
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            this.f16052xK = true;
            return false;
        }
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public void setUseLocalLib() {
        this.f16053xL = true;
    }
}
