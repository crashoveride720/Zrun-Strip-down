package kp;

import java.lang.annotation.Annotation;
import java.util.List;
import p765yn.C20803r;

/* JADX INFO: renamed from: kp.f */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15559f {
    /* JADX INFO: renamed from: b */
    default boolean mo79983b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    int mo79984c(String str);

    /* JADX INFO: renamed from: d */
    AbstractC15565l mo79985d();

    /* JADX INFO: renamed from: e */
    int mo79986e();

    /* JADX INFO: renamed from: f */
    String mo79987f(int i10);

    /* JADX INFO: renamed from: g */
    List<Annotation> mo79988g(int i10);

    default List<Annotation> getAnnotations() {
        return C20803r.m97725l();
    }

    /* JADX INFO: renamed from: h */
    InterfaceC15559f mo79989h(int i10);

    /* JADX INFO: renamed from: i */
    String mo79990i();

    default boolean isInline() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    boolean mo79991j(int i10);
}
