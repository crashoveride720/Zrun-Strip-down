package p742y;

import android.view.Surface;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: y.j */
/* JADX INFO: loaded from: classes.dex */
public final class C20309j extends C20308i2.g {

    /* JADX INFO: renamed from: a */
    public final int f100180a;

    /* JADX INFO: renamed from: b */
    public final Surface f100181b;

    public C20309j(int i10, Surface surface) {
        this.f100180a = i10;
        if (surface != null) {
            this.f100181b = surface;
        } else {
            C3582i.m15514a("Null surface");
            throw null;
        }
    }

    @Override // p742y.C20308i2.g
    /* JADX INFO: renamed from: a */
    public int mo95826a() {
        return this.f100180a;
    }

    @Override // p742y.C20308i2.g
    /* JADX INFO: renamed from: b */
    public Surface mo95827b() {
        return this.f100181b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C20308i2.g) {
            C20308i2.g gVar = (C20308i2.g) obj;
            if (this.f100180a == gVar.mo95826a() && this.f100181b.equals(gVar.mo95827b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f100180a ^ 1000003) * 1000003) ^ this.f100181b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f100180a + ", surface=" + this.f100181b + "}";
    }
}
