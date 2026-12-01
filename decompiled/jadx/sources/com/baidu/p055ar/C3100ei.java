package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.face.FaceListener;
import com.baidu.p055ar.face.IFace;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.ar.ei */
/* JADX INFO: loaded from: classes.dex */
public class C3100ei extends AbstractC3090e implements IFace {

    /* JADX INFO: renamed from: al */
    private String f14786al;

    /* JADX INFO: renamed from: rk */
    private WeakReference<IFace> f14787rk;

    /* JADX INFO: renamed from: rl */
    private FaceListener f14788rl;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.p055ar.AbstractC3090e
    /* JADX INFO: renamed from: a */
    public void mo13331a(AbstractC3049d abstractC3049d) {
        if (abstractC3049d == 0) {
            WeakReference<IFace> weakReference = this.f14787rk;
            if (weakReference != null) {
                weakReference.clear();
                this.f14787rk = null;
                return;
            }
            return;
        }
        if (abstractC3049d instanceof IFace) {
            this.f14787rk = new WeakReference<>((IFace) abstractC3049d);
            if (!TextUtils.isEmpty(this.f14786al)) {
                this.f14787rk.get().setFaceModelPath(this.f14786al);
            }
        }
        if (this.f14788rl != null) {
            this.f14787rk.get().setFaceListener(this.f14788rl);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3090e
    public void release() {
        WeakReference<IFace> weakReference = this.f14787rk;
        if (weakReference != null) {
            weakReference.clear();
            this.f14787rk = null;
        }
        this.f14788rl = null;
    }

    @Override // com.baidu.p055ar.face.IFace
    public void setFaceListener(FaceListener faceListener) {
        this.f14788rl = faceListener;
        WeakReference<IFace> weakReference = this.f14787rk;
        if (weakReference != null) {
            weakReference.get().setFaceListener(this.f14788rl);
        }
    }

    @Override // com.baidu.p055ar.face.IFace
    public void setFaceModelPath(String str) {
        this.f14786al = str;
        WeakReference<IFace> weakReference = this.f14787rk;
        if (weakReference != null) {
            weakReference.get().setFaceModelPath(str);
        }
    }
}
