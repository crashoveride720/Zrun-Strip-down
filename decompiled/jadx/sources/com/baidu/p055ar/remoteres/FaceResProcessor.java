package com.baidu.p055ar.remoteres;

import com.baidu.p055ar.DuMixController;
import com.baidu.p055ar.filter.FilterParam;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class FaceResProcessor implements IDuMixResProcessor {

    /* JADX INFO: renamed from: xJ */
    private boolean f16079xJ = false;

    /* JADX INFO: renamed from: xK */
    private boolean f16080xK = false;

    /* JADX INFO: renamed from: a */
    private void m15136a(DuMixController duMixController, File file) {
        File file2 = new File(file, "filter/beauty_skin_small_video.png");
        if (file2.exists()) {
            duMixController.updateFilter(FilterParam.SkinFilter.whitenFile, file2.getAbsolutePath());
        }
        File file3 = new File(file, "faceModels");
        if (file3.exists()) {
            duMixController.getARProxyManager().getFaceAR().setFaceModelPath(file3.getAbsolutePath() + WatchConstant.FAT_FS_ROOT);
        }
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public String getBusinessTag() {
        return "face_alg_model";
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isLoaded() {
        return this.f16079xJ;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean isReady(File file, File file2) {
        if (this.f16080xK) {
            return false;
        }
        if (this.f16079xJ) {
            return true;
        }
        return new File(file2, "faceModels").exists();
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public boolean load(DuMixController duMixController, File file, File file2) {
        if (duMixController != null) {
            try {
                m15136a(duMixController, file2);
            } catch (Throwable th2) {
                th2.printStackTrace();
                this.f16080xK = true;
                return false;
            }
        }
        this.f16080xK = false;
        this.f16079xJ = true;
        return true;
    }

    @Override // com.baidu.p055ar.remoteres.IDuMixResProcessor
    public void setUseLocalLib() {
    }
}
