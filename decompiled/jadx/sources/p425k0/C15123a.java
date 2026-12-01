package p425k0;

import com.baidu.p057b.C3582i;
import p002a1.C0064c;

/* JADX INFO: renamed from: k0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15123a extends C15161t.b {

    /* JADX INFO: renamed from: a */
    public final int f81796a;

    /* JADX INFO: renamed from: b */
    public final int f81797b;

    /* JADX INFO: renamed from: c */
    public final C0064c.a<Void> f81798c;

    public C15123a(int i10, int i11, C0064c.a<Void> aVar) {
        this.f81796a = i10;
        this.f81797b = i11;
        if (aVar != null) {
            this.f81798c = aVar;
        } else {
            C3582i.m15514a("Null completer");
            throw null;
        }
    }

    @Override // p425k0.C15161t.b
    /* JADX INFO: renamed from: a */
    public C0064c.a<Void> mo78198a() {
        return this.f81798c;
    }

    @Override // p425k0.C15161t.b
    /* JADX INFO: renamed from: b */
    public int mo78199b() {
        return this.f81796a;
    }

    @Override // p425k0.C15161t.b
    /* JADX INFO: renamed from: c */
    public int mo78200c() {
        return this.f81797b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C15161t.b) {
            C15161t.b bVar = (C15161t.b) obj;
            if (this.f81796a == bVar.mo78199b() && this.f81797b == bVar.mo78200c() && this.f81798c.equals(bVar.mo78198a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f81796a ^ 1000003) * 1000003) ^ this.f81797b) * 1000003) ^ this.f81798c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f81796a + ", rotationDegrees=" + this.f81797b + ", completer=" + this.f81798c + "}";
    }
}
