package p001a0;

import com.baidu.p057b.C3582i;
import p742y.C20355x0;

/* JADX INFO: renamed from: a0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0022g extends C0061z0.b {

    /* JADX INFO: renamed from: a */
    public final int f36a;

    /* JADX INFO: renamed from: b */
    public final C20355x0 f37b;

    public C0022g(int i10, C20355x0 c20355x0) {
        this.f36a = i10;
        if (c20355x0 != null) {
            this.f37b = c20355x0;
        } else {
            C3582i.m15514a("Null imageCaptureException");
            throw null;
        }
    }

    @Override // p001a0.C0061z0.b
    /* JADX INFO: renamed from: a */
    public C20355x0 mo83a() {
        return this.f37b;
    }

    @Override // p001a0.C0061z0.b
    /* JADX INFO: renamed from: b */
    public int mo84b() {
        return this.f36a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0061z0.b) {
            C0061z0.b bVar = (C0061z0.b) obj;
            if (this.f36a == bVar.mo84b() && this.f37b.equals(bVar.mo83a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f36a ^ 1000003) * 1000003) ^ this.f37b.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f36a + ", imageCaptureException=" + this.f37b + "}";
    }
}
