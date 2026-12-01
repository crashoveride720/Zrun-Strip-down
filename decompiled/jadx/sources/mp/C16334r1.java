package mp;

import java.lang.annotation.Annotation;
import java.util.List;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import p739xn.C20224g;

/* JADX INFO: renamed from: mp.r1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16334r1 implements InterfaceC15559f {

    /* JADX INFO: renamed from: a */
    public static final C16334r1 f85548a = new C16334r1();

    /* JADX INFO: renamed from: b */
    public static final AbstractC15565l f85549b = AbstractC15566m.d.f83421a;

    /* JADX INFO: renamed from: c */
    public static final String f85550c = "kotlin.Nothing";

    /* JADX INFO: renamed from: a */
    public final Void m82415a() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: b */
    public boolean mo79983b() {
        return super.mo79983b();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: c */
    public int mo79984c(String str) {
        str.getClass();
        m82415a();
        throw new C20224g();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: d */
    public AbstractC15565l mo79985d() {
        return f85549b;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: e */
    public int mo79986e() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: f */
    public String mo79987f(int i10) {
        m82415a();
        throw new C20224g();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: g */
    public List<Annotation> mo79988g(int i10) {
        m82415a();
        throw new C20224g();
    }

    @Override // kp.InterfaceC15559f
    public List<Annotation> getAnnotations() {
        return super.getAnnotations();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: h */
    public InterfaceC15559f mo79989h(int i10) {
        m82415a();
        throw new C20224g();
    }

    public int hashCode() {
        return mo79990i().hashCode() + (mo79985d().hashCode() * 31);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: i */
    public String mo79990i() {
        return f85550c;
    }

    @Override // kp.InterfaceC15559f
    public boolean isInline() {
        return super.isInline();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: j */
    public boolean mo79991j(int i10) {
        m82415a();
        throw new C20224g();
    }

    public String toString() {
        return "NothingSerialDescriptor";
    }
}
