package pa;

import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15546l;

/* JADX INFO: renamed from: pa.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C17442k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15546l f88999a;

    public /* synthetic */ C17442k(InterfaceC15546l interfaceC15546l) {
        this.f88999a = interfaceC15546l;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C17442k m85300a(InterfaceC15546l interfaceC15546l) {
        return new C17442k(interfaceC15546l);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC15546l m85301b(InterfaceC15546l interfaceC15546l) {
        interfaceC15546l.getClass();
        return interfaceC15546l;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85302c(InterfaceC15546l interfaceC15546l, Object obj) {
        return (obj instanceof C17442k) && C15526s.m79938b(interfaceC15546l, ((C17442k) obj).m85305f());
    }

    /* JADX INFO: renamed from: d */
    public static int m85303d(InterfaceC15546l interfaceC15546l) {
        return interfaceC15546l.hashCode();
    }

    /* JADX INFO: renamed from: e */
    public static String m85304e(InterfaceC15546l interfaceC15546l) {
        return "RequestKType(value=" + interfaceC15546l + ')';
    }

    public boolean equals(Object obj) {
        return m85302c(this.f88999a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC15546l m85305f() {
        return this.f88999a;
    }

    public int hashCode() {
        return m85303d(this.f88999a);
    }

    public String toString() {
        return m85304e(this.f88999a);
    }
}
