package com.baidu.p055ar.remoteres;

import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.DuMixController;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class OnDeviceIRResProcessor implements IDuMixResProcessor {

    /* JADX INFO: renamed from: xJ */
    private boolean f16081xJ = false;

    /* JADX INFO: renamed from: xK */
    private boolean f16082xK = false;

    /* JADX INFO: renamed from: xL */
    private boolean f16083xL = false;

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public String getBusinessTag() {
        return "local_recognize";
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isLoaded() {
        return this.f16081xJ;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isReady(File file, File file2) {
        if (this.f16082xK) {
            return false;
        }
        if (this.f16081xJ) {
            return true;
        }
        return new File(file, "libImgRecognition.so").exists();
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean load(DuMixController duMixController, File file, File file2) {
        try {
            if (!this.f16083xL) {
                C3135fn.require("ImgRecognition");
            }
            this.f16082xK = false;
            this.f16081xJ = true;
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            this.f16082xK = true;
            return false;
        }
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public void setUseLocalLib() {
        this.f16083xL = true;
    }
}
