package p742y;

import android.graphics.Rect;
import android.util.Size;
import com.baidu.p057b.C3582i;
import p022b0.InterfaceC1368g0;

/* JADX INFO: renamed from: y.h */
/* JADX INFO: loaded from: classes.dex */
public final class C20301h extends InterfaceC20356x1.a {

    /* JADX INFO: renamed from: a */
    public final Size f100138a;

    /* JADX INFO: renamed from: b */
    public final Rect f100139b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1368g0 f100140c;

    /* JADX INFO: renamed from: d */
    public final int f100141d;

    /* JADX INFO: renamed from: e */
    public final boolean f100142e;

    public C20301h(Size size, Rect rect, InterfaceC1368g0 interfaceC1368g0, int i10, boolean z10) {
        if (size == null) {
            C3582i.m15514a("Null inputSize");
            throw null;
        }
        this.f100138a = size;
        if (rect == null) {
            C3582i.m15514a("Null inputCropRect");
            throw null;
        }
        this.f100139b = rect;
        this.f100140c = interfaceC1368g0;
        this.f100141d = i10;
        this.f100142e = z10;
    }

    @Override // p742y.InterfaceC20356x1.a
    /* JADX INFO: renamed from: a */
    public InterfaceC1368g0 mo95779a() {
        return this.f100140c;
    }

    @Override // p742y.InterfaceC20356x1.a
    /* JADX INFO: renamed from: b */
    public Rect mo95780b() {
        return this.f100139b;
    }

    @Override // p742y.InterfaceC20356x1.a
    /* JADX INFO: renamed from: c */
    public Size mo95781c() {
        return this.f100138a;
    }

    @Override // p742y.InterfaceC20356x1.a
    /* JADX INFO: renamed from: d */
    public boolean mo95782d() {
        return this.f100142e;
    }

    @Override // p742y.InterfaceC20356x1.a
    /* JADX INFO: renamed from: e */
    public int mo95783e() {
        return this.f100141d;
    }

    public boolean equals(Object obj) {
        InterfaceC1368g0 interfaceC1368g0;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC20356x1.a) {
            InterfaceC20356x1.a aVar = (InterfaceC20356x1.a) obj;
            if (this.f100138a.equals(aVar.mo95781c()) && this.f100139b.equals(aVar.mo95780b()) && ((interfaceC1368g0 = this.f100140c) != null ? interfaceC1368g0.equals(aVar.mo95779a()) : aVar.mo95779a() == null) && this.f100141d == aVar.mo95783e() && this.f100142e == aVar.mo95782d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f100138a.hashCode() ^ 1000003) * 1000003) ^ this.f100139b.hashCode()) * 1000003;
        InterfaceC1368g0 interfaceC1368g0 = this.f100140c;
        return ((((iHashCode ^ (interfaceC1368g0 == null ? 0 : interfaceC1368g0.hashCode())) * 1000003) ^ this.f100141d) * 1000003) ^ (this.f100142e ? 1231 : 1237);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f100138a + ", inputCropRect=" + this.f100139b + ", cameraInternal=" + this.f100140c + ", rotationDegrees=" + this.f100141d + ", mirroring=" + this.f100142e + "}";
    }
}
