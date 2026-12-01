package p001a0;

import androidx.camera.core.InterfaceC0667d;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: a0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0019f extends C0041p0.b {

    /* JADX INFO: renamed from: a */
    public final C0043q0 f31a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0667d f32b;

    public C0019f(C0043q0 c0043q0, InterfaceC0667d interfaceC0667d) {
        if (c0043q0 == null) {
            C3582i.m15514a("Null processingRequest");
            throw null;
        }
        this.f31a = c0043q0;
        if (interfaceC0667d != null) {
            this.f32b = interfaceC0667d;
        } else {
            C3582i.m15514a("Null imageProxy");
            throw null;
        }
    }

    @Override // p001a0.C0041p0.b
    /* JADX INFO: renamed from: a */
    public InterfaceC0667d mo48a() {
        return this.f32b;
    }

    @Override // p001a0.C0041p0.b
    /* JADX INFO: renamed from: b */
    public C0043q0 mo49b() {
        return this.f31a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0041p0.b) {
            C0041p0.b bVar = (C0041p0.b) obj;
            if (this.f31a.equals(bVar.mo49b()) && this.f32b.equals(bVar.mo48a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f31a.hashCode() ^ 1000003) * 1000003) ^ this.f32b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f31a + ", imageProxy=" + this.f32b + "}";
    }
}
