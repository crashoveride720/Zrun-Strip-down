package kp;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15538d;

/* JADX INFO: renamed from: kp.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15556c implements InterfaceC15559f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15559f f83383a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15538d<?> f83384b;

    /* JADX INFO: renamed from: c */
    public final String f83385c;

    public C15556c(InterfaceC15559f interfaceC15559f, InterfaceC15538d<?> interfaceC15538d) {
        interfaceC15559f.getClass();
        interfaceC15538d.getClass();
        this.f83383a = interfaceC15559f;
        this.f83384b = interfaceC15538d;
        this.f83385c = interfaceC15559f.mo79990i() + '<' + interfaceC15538d.mo79884h() + '>';
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: b */
    public boolean mo79983b() {
        return this.f83383a.mo79983b();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: c */
    public int mo79984c(String str) {
        str.getClass();
        return this.f83383a.mo79984c(str);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: d */
    public AbstractC15565l mo79985d() {
        return this.f83383a.mo79985d();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: e */
    public int mo79986e() {
        return this.f83383a.mo79986e();
    }

    public boolean equals(Object obj) {
        C15556c c15556c = obj instanceof C15556c ? (C15556c) obj : null;
        return c15556c != null && C15526s.m79938b(this.f83383a, c15556c.f83383a) && C15526s.m79938b(c15556c.f83384b, this.f83384b);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: f */
    public String mo79987f(int i10) {
        return this.f83383a.mo79987f(i10);
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: g */
    public List<Annotation> mo79988g(int i10) {
        return this.f83383a.mo79988g(i10);
    }

    @Override // kp.InterfaceC15559f
    public List<Annotation> getAnnotations() {
        return this.f83383a.getAnnotations();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: h */
    public InterfaceC15559f mo79989h(int i10) {
        return this.f83383a.mo79989h(i10);
    }

    public int hashCode() {
        return (this.f83384b.hashCode() * 31) + mo79990i().hashCode();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: i */
    public String mo79990i() {
        return this.f83385c;
    }

    @Override // kp.InterfaceC15559f
    public boolean isInline() {
        return this.f83383a.isInline();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: j */
    public boolean mo79991j(int i10) {
        return this.f83383a.mo79991j(i10);
    }

    public String toString() {
        return "ContextDescriptor(kClass: " + this.f83384b + ", original: " + this.f83383a + ')';
    }
}
