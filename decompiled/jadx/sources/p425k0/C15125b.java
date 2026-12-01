package p425k0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import com.baidu.p057b.C3582i;
import p022b0.InterfaceC1431w;
import p038c0.C2072f;

/* JADX INFO: renamed from: k0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C15125b<T> extends AbstractC15126b0<T> {

    /* JADX INFO: renamed from: a */
    public final T f81799a;

    /* JADX INFO: renamed from: b */
    public final C2072f f81800b;

    /* JADX INFO: renamed from: c */
    public final int f81801c;

    /* JADX INFO: renamed from: d */
    public final Size f81802d;

    /* JADX INFO: renamed from: e */
    public final Rect f81803e;

    /* JADX INFO: renamed from: f */
    public final int f81804f;

    /* JADX INFO: renamed from: g */
    public final Matrix f81805g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC1431w f81806h;

    public C15125b(T t10, C2072f c2072f, int i10, Size size, Rect rect, int i11, Matrix matrix, InterfaceC1431w interfaceC1431w) {
        if (t10 == null) {
            C3582i.m15514a("Null data");
            throw null;
        }
        this.f81799a = t10;
        this.f81800b = c2072f;
        this.f81801c = i10;
        if (size == null) {
            C3582i.m15514a("Null size");
            throw null;
        }
        this.f81802d = size;
        if (rect == null) {
            C3582i.m15514a("Null cropRect");
            throw null;
        }
        this.f81803e = rect;
        this.f81804f = i11;
        if (matrix == null) {
            C3582i.m15514a("Null sensorToBufferTransform");
            throw null;
        }
        this.f81805g = matrix;
        if (interfaceC1431w != null) {
            this.f81806h = interfaceC1431w;
        } else {
            C3582i.m15514a("Null cameraCaptureResult");
            throw null;
        }
    }

    @Override // p425k0.AbstractC15126b0
    /* JADX INFO: renamed from: a */
    public InterfaceC1431w mo78201a() {
        return this.f81806h;
    }

    @Override // p425k0.AbstractC15126b0
    /* JADX INFO: renamed from: b */
    public Rect mo78202b() {
        return this.f81803e;
    }

    @Override // p425k0.AbstractC15126b0
    /* JADX INFO: renamed from: c */
    public T mo78203c() {
        return this.f81799a;
    }

    @Override // p425k0.AbstractC15126b0
    /* JADX INFO: renamed from: d */
    public C2072f mo78204d() {
        return this.f81800b;
    }

    @Override // p425k0.AbstractC15126b0
    /* JADX INFO: renamed from: e */
    public int mo78205e() {
        return this.f81801c;
    }

    public boolean equals(Object obj) {
        C2072f c2072f;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15126b0) {
            AbstractC15126b0 abstractC15126b0 = (AbstractC15126b0) obj;
            if (this.f81799a.equals(abstractC15126b0.mo78203c()) && ((c2072f = this.f81800b) != null ? c2072f.equals(abstractC15126b0.mo78204d()) : abstractC15126b0.mo78204d() == null) && this.f81801c == abstractC15126b0.mo78205e() && this.f81802d.equals(abstractC15126b0.mo78208h()) && this.f81803e.equals(abstractC15126b0.mo78202b()) && this.f81804f == abstractC15126b0.mo78206f() && this.f81805g.equals(abstractC15126b0.mo78207g()) && this.f81806h.equals(abstractC15126b0.mo78201a())) {
                return true;
            }
        }
        return false;
    }

    @Override // p425k0.AbstractC15126b0
    /* JADX INFO: renamed from: f */
    public int mo78206f() {
        return this.f81804f;
    }

    @Override // p425k0.AbstractC15126b0
    /* JADX INFO: renamed from: g */
    public Matrix mo78207g() {
        return this.f81805g;
    }

    @Override // p425k0.AbstractC15126b0
    /* JADX INFO: renamed from: h */
    public Size mo78208h() {
        return this.f81802d;
    }

    public int hashCode() {
        int iHashCode = (this.f81799a.hashCode() ^ 1000003) * 1000003;
        C2072f c2072f = this.f81800b;
        return ((((((((((((iHashCode ^ (c2072f == null ? 0 : c2072f.hashCode())) * 1000003) ^ this.f81801c) * 1000003) ^ this.f81802d.hashCode()) * 1000003) ^ this.f81803e.hashCode()) * 1000003) ^ this.f81804f) * 1000003) ^ this.f81805g.hashCode()) * 1000003) ^ this.f81806h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f81799a + ", exif=" + this.f81800b + ", format=" + this.f81801c + ", size=" + this.f81802d + ", cropRect=" + this.f81803e + ", rotationDegrees=" + this.f81804f + ", sensorToBufferTransform=" + this.f81805g + ", cameraCaptureResult=" + this.f81806h + "}";
    }
}
