package p001a0;

import androidx.camera.core.InterfaceC0667d;
import com.baidu.p057b.C3582i;
import p425k0.AbstractC15126b0;

/* JADX INFO: renamed from: a0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0010c extends C0056x.a {

    /* JADX INFO: renamed from: a */
    public final AbstractC15126b0<InterfaceC0667d> f15a;

    /* JADX INFO: renamed from: b */
    public final int f16b;

    public C0010c(AbstractC15126b0<InterfaceC0667d> abstractC15126b0, int i10) {
        if (abstractC15126b0 == null) {
            C3582i.m15514a("Null packet");
            throw null;
        }
        this.f15a = abstractC15126b0;
        this.f16b = i10;
    }

    @Override // p001a0.C0056x.a
    /* JADX INFO: renamed from: a */
    public int mo39a() {
        return this.f16b;
    }

    @Override // p001a0.C0056x.a
    /* JADX INFO: renamed from: b */
    public AbstractC15126b0<InterfaceC0667d> mo40b() {
        return this.f15a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0056x.a) {
            C0056x.a aVar = (C0056x.a) obj;
            if (this.f15a.equals(aVar.mo40b()) && this.f16b == aVar.mo39a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f15a.hashCode() ^ 1000003) * 1000003) ^ this.f16b;
    }

    public String toString() {
        return "In{packet=" + this.f15a + ", jpegQuality=" + this.f16b + "}";
    }
}
