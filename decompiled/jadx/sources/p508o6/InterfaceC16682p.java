package p508o6;

import kotlin.jvm.internal.C15526s;
import p614rp.InterfaceC18235l;

/* JADX INFO: renamed from: o6.p */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC16682p {

    /* JADX INFO: renamed from: a */
    public static final a f86615a = a.f86619a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC16682p f86616b = new InterfaceC16682p() { // from class: o6.m
        @Override // p508o6.InterfaceC16682p
        /* JADX INFO: renamed from: d */
        public final boolean mo83518d(String str, InterfaceC18235l interfaceC18235l) {
            return InterfaceC16682p.m83524c(str, interfaceC18235l);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final InterfaceC16682p f86617c = new InterfaceC16682p() { // from class: o6.n
        @Override // p508o6.InterfaceC16682p
        /* JADX INFO: renamed from: d */
        public final boolean mo83518d(String str, InterfaceC18235l interfaceC18235l) {
            return InterfaceC16682p.m83523b(str, interfaceC18235l);
        }
    };

    /* JADX INFO: renamed from: d */
    public static final InterfaceC16682p f86618d = new InterfaceC16682p() { // from class: o6.o
        @Override // p508o6.InterfaceC16682p
        /* JADX INFO: renamed from: d */
        public final boolean mo83518d(String str, InterfaceC18235l interfaceC18235l) {
            return InterfaceC16682p.m83522a(str, interfaceC18235l);
        }
    };

    /* JADX INFO: renamed from: o6.p$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f86619a = new a();
    }

    /* JADX INFO: renamed from: a */
    static boolean m83522a(String str, InterfaceC18235l interfaceC18235l) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    static boolean m83523b(String str, InterfaceC18235l interfaceC18235l) {
        if (str != null) {
            return C15526s.m79938b(str, "image/jpeg") || C15526s.m79938b(str, "image/webp") || C15526s.m79938b(str, "image/heic") || C15526s.m79938b(str, "image/heif");
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    static boolean m83524c(String str, InterfaceC18235l interfaceC18235l) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    boolean mo83518d(String str, InterfaceC18235l interfaceC18235l);
}
