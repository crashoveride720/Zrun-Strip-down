package p766yo;

import p290dp.C13185e0;

/* JADX INFO: renamed from: yo.j2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20860j2 {

    /* JADX INFO: renamed from: a */
    public static final C13185e0 f102071a = new C13185e0("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b */
    public static final C13185e0 f102072b = new C13185e0("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c */
    public static final C13185e0 f102073c = new C13185e0("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d */
    public static final C13185e0 f102074d = new C13185e0("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e */
    public static final C13185e0 f102075e = new C13185e0("SEALED");

    /* JADX INFO: renamed from: f */
    public static final C20859j1 f102076f = new C20859j1(false);

    /* JADX INFO: renamed from: g */
    public static final C20859j1 f102077g = new C20859j1(true);

    /* JADX INFO: renamed from: g */
    public static final Object m97943g(Object obj) {
        return obj instanceof InterfaceC20914w1 ? new C20918x1((InterfaceC20914w1) obj) : obj;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m97944h(Object obj) {
        InterfaceC20914w1 interfaceC20914w1;
        C20918x1 c20918x1 = obj instanceof C20918x1 ? (C20918x1) obj : null;
        return (c20918x1 == null || (interfaceC20914w1 = c20918x1.f102132a) == null) ? obj : interfaceC20914w1;
    }
}
