package p742y;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: y.i */
/* JADX INFO: loaded from: classes.dex */
public final class C20305i extends InterfaceC20356x1.b {

    /* JADX INFO: renamed from: a */
    public final int f100147a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20356x1 f100148b;

    public C20305i(int i10, InterfaceC20356x1 interfaceC20356x1) {
        this.f100147a = i10;
        if (interfaceC20356x1 != null) {
            this.f100148b = interfaceC20356x1;
        } else {
            C3582i.m15514a("Null surfaceOutput");
            throw null;
        }
    }

    @Override // p742y.InterfaceC20356x1.b
    /* JADX INFO: renamed from: a */
    public int mo95797a() {
        return this.f100147a;
    }

    @Override // p742y.InterfaceC20356x1.b
    /* JADX INFO: renamed from: b */
    public InterfaceC20356x1 mo95798b() {
        return this.f100148b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC20356x1.b) {
            InterfaceC20356x1.b bVar = (InterfaceC20356x1.b) obj;
            if (this.f100147a == bVar.mo95797a() && this.f100148b.equals(bVar.mo95798b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f100147a ^ 1000003) * 1000003) ^ this.f100148b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f100147a + ", surfaceOutput=" + this.f100148b + "}";
    }
}
