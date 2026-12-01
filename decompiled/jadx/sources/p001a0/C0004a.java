package p001a0;

import android.graphics.Bitmap;
import com.baidu.p057b.C3582i;
import p425k0.AbstractC15126b0;

/* JADX INFO: renamed from: a0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0004a extends C0026i.b {

    /* JADX INFO: renamed from: a */
    public final AbstractC15126b0<Bitmap> f0a;

    /* JADX INFO: renamed from: b */
    public final int f1b;

    public C0004a(AbstractC15126b0<Bitmap> abstractC15126b0, int i10) {
        if (abstractC15126b0 == null) {
            C3582i.m15514a("Null packet");
            throw null;
        }
        this.f0a = abstractC15126b0;
        this.f1b = i10;
    }

    @Override // p001a0.C0026i.b
    /* JADX INFO: renamed from: a */
    public int mo8a() {
        return this.f1b;
    }

    @Override // p001a0.C0026i.b
    /* JADX INFO: renamed from: b */
    public AbstractC15126b0<Bitmap> mo9b() {
        return this.f0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0026i.b) {
            C0026i.b bVar = (C0026i.b) obj;
            if (this.f0a.equals(bVar.mo9b()) && this.f1b == bVar.mo8a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f0a.hashCode() ^ 1000003) * 1000003) ^ this.f1b;
    }

    public String toString() {
        return "In{packet=" + this.f0a + ", jpegQuality=" + this.f1b + "}";
    }
}
