package kotlin.jvm.internal;

import java.util.List;
import kotlin.reflect.C15548n;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15539e;
import kotlin.reflect.InterfaceC15540f;
import kotlin.reflect.InterfaceC15541g;
import kotlin.reflect.InterfaceC15542h;
import kotlin.reflect.InterfaceC15543i;
import kotlin.reflect.InterfaceC15544j;
import kotlin.reflect.InterfaceC15546l;

/* JADX INFO: renamed from: kotlin.jvm.internal.l0 */
/* JADX INFO: loaded from: classes5.dex */
public class C15514l0 {
    /* JADX INFO: renamed from: a */
    public InterfaceC15541g m79903a(C15519o c15519o) {
        return c15519o;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC15538d m79904b(Class cls) {
        return new C15505h(cls);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC15540f m79905c(Class cls, String str) {
        return new C15492a0(cls, str);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC15542h m79906d(AbstractC15531x abstractC15531x) {
        return abstractC15531x;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC15543i m79907e(AbstractC15494b0 abstractC15494b0) {
        return abstractC15494b0;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC15544j m79908f(AbstractC15498d0 abstractC15498d0) {
        return abstractC15498d0;
    }

    /* JADX INFO: renamed from: g */
    public String m79909g(InterfaceC15517n interfaceC15517n) {
        String string = interfaceC15517n.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: h */
    public String m79910h(AbstractC15528u abstractC15528u) {
        return m79909g(abstractC15528u);
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC15546l m79911i(InterfaceC15539e interfaceC15539e, List<C15548n> list, boolean z10) {
        return new C15524q0(interfaceC15539e, list, z10);
    }
}
