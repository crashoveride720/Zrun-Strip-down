package mp;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p739xn.C20224g;

/* JADX INFO: renamed from: mp.o2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16320o2 implements InterfaceC15559f {

    /* JADX INFO: renamed from: a */
    public final String f85529a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15558e f85530b;

    public C16320o2(String str, AbstractC15558e abstractC15558e) {
        str.getClass();
        abstractC15558e.getClass();
        this.f85529a = str;
        this.f85530b = abstractC15558e;
    }

    /* JADX INFO: renamed from: a */
    private final Void m82373a() {
        throw new IllegalStateException("Primitive descriptor " + mo79990i() + " does not have elements");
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
        m82373a();
        throw new C20224g();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: e */
    public int mo79986e() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16320o2)) {
            return false;
        }
        C16320o2 c16320o2 = (C16320o2) obj;
        return C15526s.m79938b(mo79990i(), c16320o2.mo79990i()) && C15526s.m79938b(mo79985d(), c16320o2.mo79985d());
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: f */
    public String mo79987f(int i10) {
        m82373a();
        throw new C20224g();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: g */
    public List<Annotation> mo79988g(int i10) {
        m82373a();
        throw new C20224g();
    }

    @Override // kp.InterfaceC15559f
    public List<Annotation> getAnnotations() {
        return super.getAnnotations();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: h */
    public InterfaceC15559f mo79989h(int i10) {
        m82373a();
        throw new C20224g();
    }

    public int hashCode() {
        return mo79990i().hashCode() + (mo79985d().hashCode() * 31);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: i */
    public String mo79990i() {
        return this.f85529a;
    }

    @Override // kp.InterfaceC15559f
    public boolean isInline() {
        return super.isInline();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: j */
    public boolean mo79991j(int i10) {
        m82373a();
        throw new C20224g();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC15558e mo79985d() {
        return this.f85530b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + mo79990i() + ')';
    }
}
