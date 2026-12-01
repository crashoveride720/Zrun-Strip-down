package kotlin.reflect;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p508o6.C16666h;
import ro.C18203d;

/* JADX INFO: renamed from: kotlin.reflect.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C15548n {

    /* JADX INFO: renamed from: c */
    public static final a f83353c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final C15548n f83354d = new C15548n(null, null);

    /* JADX INFO: renamed from: a */
    public final EnumC15549o f83355a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15546l f83356b;

    /* JADX INFO: renamed from: kotlin.reflect.n$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f83357a;

        static {
            int[] iArr = new int[EnumC15549o.values().length];
            try {
                iArr[EnumC15549o.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15549o.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15549o.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f83357a = iArr;
        }
    }

    public C15548n(EnumC15549o enumC15549o, InterfaceC15546l interfaceC15546l) {
        String str;
        this.f83355a = enumC15549o;
        this.f83356b = interfaceC15546l;
        if ((enumC15549o == null) == (interfaceC15546l == null)) {
            return;
        }
        if (enumC15549o == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + enumC15549o + " requires type to be specified.";
        }
        C18203d.m88505a(str);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC15549o m79954a() {
        return this.f83355a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC15546l m79955b() {
        return this.f83356b;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC15546l m79956c() {
        return this.f83356b;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC15549o m79957d() {
        return this.f83355a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15548n)) {
            return false;
        }
        C15548n c15548n = (C15548n) obj;
        return this.f83355a == c15548n.f83355a && C15526s.m79938b(this.f83356b, c15548n.f83356b);
    }

    public int hashCode() {
        EnumC15549o enumC15549o = this.f83355a;
        int iHashCode = (enumC15549o == null ? 0 : enumC15549o.hashCode()) * 31;
        InterfaceC15546l interfaceC15546l = this.f83356b;
        return iHashCode + (interfaceC15546l != null ? interfaceC15546l.hashCode() : 0);
    }

    public String toString() {
        EnumC15549o enumC15549o = this.f83355a;
        int i10 = enumC15549o == null ? -1 : b.f83357a[enumC15549o.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        if (i10 == 1) {
            return String.valueOf(this.f83356b);
        }
        if (i10 == 2) {
            return "in " + this.f83356b;
        }
        if (i10 != 3) {
            C16666h.m83504a();
            return null;
        }
        return "out " + this.f83356b;
    }

    /* JADX INFO: renamed from: kotlin.reflect.n$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C15548n m79958a(InterfaceC15546l interfaceC15546l) {
            interfaceC15546l.getClass();
            return new C15548n(EnumC15549o.INVARIANT, interfaceC15546l);
        }

        public a() {
        }
    }
}
