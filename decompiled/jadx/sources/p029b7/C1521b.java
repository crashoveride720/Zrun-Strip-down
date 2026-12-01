package p029b7;

import kotlin.jvm.internal.C15526s;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: b7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1521b implements InterfaceC1537r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20820b2 f7006a;

    public /* synthetic */ C1521b(InterfaceC20820b2 interfaceC20820b2) {
        this.f7006a = interfaceC20820b2;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C1521b m8002c(InterfaceC20820b2 interfaceC20820b2) {
        return new C1521b(interfaceC20820b2);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC20820b2 m8003f(InterfaceC20820b2 interfaceC20820b2) {
        return interfaceC20820b2;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m8004g(InterfaceC20820b2 interfaceC20820b2, Object obj) {
        return (obj instanceof C1521b) && C15526s.m79938b(interfaceC20820b2, ((C1521b) obj).m8007j());
    }

    /* JADX INFO: renamed from: h */
    public static int m8005h(InterfaceC20820b2 interfaceC20820b2) {
        return interfaceC20820b2.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public static String m8006i(InterfaceC20820b2 interfaceC20820b2) {
        return "BaseRequestDelegate(job=" + interfaceC20820b2 + ')';
    }

    public boolean equals(Object obj) {
        return m8004g(this.f7006a, obj);
    }

    public int hashCode() {
        return m8005h(this.f7006a);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC20820b2 m8007j() {
        return this.f7006a;
    }

    public String toString() {
        return m8006i(this.f7006a);
    }
}
