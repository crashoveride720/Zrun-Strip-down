package p001a0;

import androidx.camera.core.ImageCapture;
import com.baidu.p057b.C3582i;
import p425k0.AbstractC15126b0;

/* JADX INFO: renamed from: a0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0013d extends C0008b0.a {

    /* JADX INFO: renamed from: a */
    public final AbstractC15126b0<byte[]> f19a;

    /* JADX INFO: renamed from: b */
    public final ImageCapture.OutputFileOptions f20b;

    public C0013d(AbstractC15126b0<byte[]> abstractC15126b0, ImageCapture.OutputFileOptions outputFileOptions) {
        if (abstractC15126b0 == null) {
            C3582i.m15514a("Null packet");
            throw null;
        }
        this.f19a = abstractC15126b0;
        if (outputFileOptions != null) {
            this.f20b = outputFileOptions;
        } else {
            C3582i.m15514a("Null outputFileOptions");
            throw null;
        }
    }

    @Override // p001a0.C0008b0.a
    /* JADX INFO: renamed from: a */
    public ImageCapture.OutputFileOptions mo37a() {
        return this.f20b;
    }

    @Override // p001a0.C0008b0.a
    /* JADX INFO: renamed from: b */
    public AbstractC15126b0<byte[]> mo38b() {
        return this.f19a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0008b0.a) {
            C0008b0.a aVar = (C0008b0.a) obj;
            if (this.f19a.equals(aVar.mo38b()) && this.f20b.equals(aVar.mo37a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19a.hashCode() ^ 1000003) * 1000003) ^ this.f20b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f19a + ", outputFileOptions=" + this.f20b + "}";
    }
}
