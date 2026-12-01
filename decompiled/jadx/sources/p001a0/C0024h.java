package p001a0;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import com.baidu.p057b.C3582i;
import java.util.List;
import java.util.concurrent.Executor;
import p022b0.AbstractC1391m;

/* JADX INFO: renamed from: a0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0024h extends AbstractC0021f1 {

    /* JADX INFO: renamed from: b */
    public final Executor f38b;

    /* JADX INFO: renamed from: c */
    public final ImageCapture.AbstractC0659e f39c;

    /* JADX INFO: renamed from: d */
    public final ImageCapture.OnImageSavedCallback f40d;

    /* JADX INFO: renamed from: e */
    public final ImageCapture.OutputFileOptions f41e;

    /* JADX INFO: renamed from: f */
    public final Rect f42f;

    /* JADX INFO: renamed from: g */
    public final Matrix f43g;

    /* JADX INFO: renamed from: h */
    public final int f44h;

    /* JADX INFO: renamed from: i */
    public final int f45i;

    /* JADX INFO: renamed from: j */
    public final int f46j;

    /* JADX INFO: renamed from: k */
    public final List<AbstractC1391m> f47k;

    public C0024h(Executor executor, ImageCapture.AbstractC0659e abstractC0659e, ImageCapture.OnImageSavedCallback onImageSavedCallback, ImageCapture.OutputFileOptions outputFileOptions, Rect rect, Matrix matrix, int i10, int i11, int i12, List<AbstractC1391m> list) {
        if (executor == null) {
            C3582i.m15514a("Null appExecutor");
            throw null;
        }
        this.f38b = executor;
        this.f39c = abstractC0659e;
        this.f40d = onImageSavedCallback;
        this.f41e = outputFileOptions;
        if (rect == null) {
            C3582i.m15514a("Null cropRect");
            throw null;
        }
        this.f42f = rect;
        if (matrix == null) {
            C3582i.m15514a("Null sensorToBufferTransform");
            throw null;
        }
        this.f43g = matrix;
        this.f44h = i10;
        this.f45i = i11;
        this.f46j = i12;
        if (list != null) {
            this.f47k = list;
        } else {
            C3582i.m15514a("Null sessionConfigCameraCaptureCallbacks");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0021f1) {
            AbstractC0021f1 abstractC0021f1 = (AbstractC0021f1) obj;
            if (this.f38b.equals(abstractC0021f1.mo67g())) {
                abstractC0021f1.mo70j();
                ImageCapture.OnImageSavedCallback onImageSavedCallback = this.f40d;
                if (onImageSavedCallback != null ? onImageSavedCallback.equals(abstractC0021f1.mo72l()) : abstractC0021f1.mo72l() == null) {
                    ImageCapture.OutputFileOptions outputFileOptions = this.f41e;
                    if (outputFileOptions != null ? outputFileOptions.equals(abstractC0021f1.mo73m()) : abstractC0021f1.mo73m() == null) {
                        if (this.f42f.equals(abstractC0021f1.mo69i()) && this.f43g.equals(abstractC0021f1.mo75o()) && this.f44h == abstractC0021f1.mo74n() && this.f45i == abstractC0021f1.mo71k() && this.f46j == abstractC0021f1.mo68h() && this.f47k.equals(abstractC0021f1.mo76p())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: g */
    public Executor mo67g() {
        return this.f38b;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: h */
    public int mo68h() {
        return this.f46j;
    }

    public int hashCode() {
        int iHashCode = (((this.f38b.hashCode() ^ 1000003) * 1000003) ^ 0) * 1000003;
        ImageCapture.OnImageSavedCallback onImageSavedCallback = this.f40d;
        int iHashCode2 = (iHashCode ^ (onImageSavedCallback == null ? 0 : onImageSavedCallback.hashCode())) * 1000003;
        ImageCapture.OutputFileOptions outputFileOptions = this.f41e;
        return ((((((((((((iHashCode2 ^ (outputFileOptions != null ? outputFileOptions.hashCode() : 0)) * 1000003) ^ this.f42f.hashCode()) * 1000003) ^ this.f43g.hashCode()) * 1000003) ^ this.f44h) * 1000003) ^ this.f45i) * 1000003) ^ this.f46j) * 1000003) ^ this.f47k.hashCode();
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: i */
    public Rect mo69i() {
        return this.f42f;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: j */
    public ImageCapture.AbstractC0659e mo70j() {
        return this.f39c;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: k */
    public int mo71k() {
        return this.f45i;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: l */
    public ImageCapture.OnImageSavedCallback mo72l() {
        return this.f40d;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: m */
    public ImageCapture.OutputFileOptions mo73m() {
        return this.f41e;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: n */
    public int mo74n() {
        return this.f44h;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: o */
    public Matrix mo75o() {
        return this.f43g;
    }

    @Override // p001a0.AbstractC0021f1
    /* JADX INFO: renamed from: p */
    public List<AbstractC1391m> mo76p() {
        return this.f47k;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.f38b + ", inMemoryCallback=" + this.f39c + ", onDiskCallback=" + this.f40d + ", outputFileOptions=" + this.f41e + ", cropRect=" + this.f42f + ", sensorToBufferTransform=" + this.f43g + ", rotationDegrees=" + this.f44h + ", jpegQuality=" + this.f45i + ", captureMode=" + this.f46j + ", sessionConfigCameraCaptureCallbacks=" + this.f47k + "}";
    }
}
