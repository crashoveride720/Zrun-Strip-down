package mp;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15565l;
import kp.InterfaceC15559f;

/* JADX INFO: renamed from: mp.r2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16335r2 implements InterfaceC15559f, InterfaceC16312n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15559f f85551a;

    /* JADX INFO: renamed from: b */
    public final String f85552b;

    /* JADX INFO: renamed from: c */
    public final Set<String> f85553c;

    public C16335r2(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        this.f85551a = interfaceC15559f;
        this.f85552b = interfaceC15559f.mo79990i() + '?';
        this.f85553c = C16260c2.m82225a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16312n
    /* JADX INFO: renamed from: a */
    public Set<String> mo79993a() {
        return this.f85553c;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: b */
    public boolean mo79983b() {
        return true;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: c */
    public int mo79984c(String str) {
        str.getClass();
        return this.f85551a.mo79984c(str);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: d */
    public AbstractC15565l mo79985d() {
        return this.f85551a.mo79985d();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: e */
    public int mo79986e() {
        return this.f85551a.mo79986e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C16335r2) && C15526s.m79938b(this.f85551a, ((C16335r2) obj).f85551a);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: f */
    public String mo79987f(int i10) {
        return this.f85551a.mo79987f(i10);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: g */
    public List<Annotation> mo79988g(int i10) {
        return this.f85551a.mo79988g(i10);
    }

    @Override // kp.InterfaceC15559f
    public List<Annotation> getAnnotations() {
        return this.f85551a.getAnnotations();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: h */
    public InterfaceC15559f mo79989h(int i10) {
        return this.f85551a.mo79989h(i10);
    }

    public int hashCode() {
        return this.f85551a.hashCode() * 31;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: i */
    public String mo79990i() {
        return this.f85552b;
    }

    @Override // kp.InterfaceC15559f
    public boolean isInline() {
        return this.f85551a.isInline();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: j */
    public boolean mo79991j(int i10) {
        return this.f85551a.mo79991j(i10);
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC15559f m82416k() {
        return this.f85551a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f85551a);
        sb2.append('?');
        return sb2.toString();
    }
}
