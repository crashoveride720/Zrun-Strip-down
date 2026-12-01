package kotlin.jvm.internal;

import java.util.List;
import kotlin.reflect.C15548n;
import kotlin.reflect.EnumC15549o;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15539e;
import kotlin.reflect.InterfaceC15546l;
import mo.C16245a;
import no.InterfaceC16567l;
import p508o6.C16666h;
import p765yn.C20771a0;

/* JADX INFO: renamed from: kotlin.jvm.internal.q0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C15524q0 implements InterfaceC15546l {

    /* JADX INFO: renamed from: e */
    public static final a f83343e = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC15539e f83344a;

    /* JADX INFO: renamed from: b */
    public final List<C15548n> f83345b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15546l f83346c;

    /* JADX INFO: renamed from: d */
    public final int f83347d;

    /* JADX INFO: renamed from: kotlin.jvm.internal.q0$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f83348a;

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
            f83348a = iArr;
        }
    }

    public C15524q0(InterfaceC15539e interfaceC15539e, List<C15548n> list, InterfaceC15546l interfaceC15546l, int i10) {
        interfaceC15539e.getClass();
        list.getClass();
        this.f83344a = interfaceC15539e;
        this.f83345b = list;
        this.f83346c = interfaceC15546l;
        this.f83347d = i10;
    }

    /* JADX INFO: renamed from: a */
    public static CharSequence m79931a(C15524q0 c15524q0, C15548n c15548n) {
        c15548n.getClass();
        return c15524q0.m79934i(c15548n);
    }

    @Override // kotlin.reflect.InterfaceC15546l
    /* JADX INFO: renamed from: b */
    public boolean mo79932b() {
        return (this.f83347d & 1) != 0;
    }

    @Override // kotlin.reflect.InterfaceC15546l
    /* JADX INFO: renamed from: e */
    public InterfaceC15539e mo79933e() {
        return this.f83344a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C15524q0)) {
            return false;
        }
        C15524q0 c15524q0 = (C15524q0) obj;
        return C15526s.m79938b(mo79933e(), c15524q0.mo79933e()) && C15526s.m79938b(getArguments(), c15524q0.getArguments()) && C15526s.m79938b(this.f83346c, c15524q0.f83346c) && this.f83347d == c15524q0.f83347d;
    }

    @Override // kotlin.reflect.InterfaceC15546l
    public List<C15548n> getArguments() {
        return this.f83345b;
    }

    public int hashCode() {
        return (((mo79933e().hashCode() * 31) + getArguments().hashCode()) * 31) + Integer.hashCode(this.f83347d);
    }

    /* JADX INFO: renamed from: i */
    public final String m79934i(C15548n c15548n) {
        String strValueOf;
        if (c15548n.m79957d() == null) {
            return "*";
        }
        InterfaceC15546l interfaceC15546lM79956c = c15548n.m79956c();
        C15524q0 c15524q0 = interfaceC15546lM79956c instanceof C15524q0 ? (C15524q0) interfaceC15546lM79956c : null;
        if (c15524q0 == null || (strValueOf = c15524q0.m79935j(true)) == null) {
            strValueOf = String.valueOf(c15548n.m79956c());
        }
        EnumC15549o enumC15549oM79957d = c15548n.m79957d();
        int i10 = enumC15549oM79957d == null ? -1 : b.f83348a[enumC15549oM79957d.ordinal()];
        if (i10 == 1) {
            return strValueOf;
        }
        if (i10 == 2) {
            return "in ".concat(strValueOf);
        }
        if (i10 == 3) {
            return "out ".concat(strValueOf);
        }
        C16666h.m83504a();
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final String m79935j(boolean z10) {
        String name;
        InterfaceC15539e interfaceC15539eMo79933e = mo79933e();
        InterfaceC15538d interfaceC15538d = interfaceC15539eMo79933e instanceof InterfaceC15538d ? (InterfaceC15538d) interfaceC15539eMo79933e : null;
        Class<?> clsM82145a = interfaceC15538d != null ? C16245a.m82145a(interfaceC15538d) : null;
        if (clsM82145a == null) {
            name = mo79933e().toString();
        } else if ((this.f83347d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsM82145a.isArray()) {
            name = m79936k(clsM82145a);
        } else if (z10 && clsM82145a.isPrimitive()) {
            InterfaceC15539e interfaceC15539eMo79933e2 = mo79933e();
            interfaceC15539eMo79933e2.getClass();
            name = C16245a.m82146b((InterfaceC15538d) interfaceC15539eMo79933e2).getName();
        } else {
            name = clsM82145a.getName();
        }
        String str = name + (getArguments().isEmpty() ? "" : C20771a0.m97542h0(getArguments(), ", ", "<", ">", 0, null, new InterfaceC16567l() { // from class: kotlin.jvm.internal.p0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C15524q0.m79931a(this.f83342a, (C15548n) obj);
            }
        }, 24, null)) + (mo79932b() ? "?" : "");
        InterfaceC15546l interfaceC15546l = this.f83346c;
        if (!(interfaceC15546l instanceof C15524q0)) {
            return str;
        }
        String strM79935j = ((C15524q0) interfaceC15546l).m79935j(true);
        if (C15526s.m79938b(strM79935j, str)) {
            return str;
        }
        if (C15526s.m79938b(strM79935j, str.concat("?"))) {
            return str.concat("!");
        }
        return "(" + str + ".." + strM79935j + ')';
    }

    /* JADX INFO: renamed from: k */
    public final String m79936k(Class<?> cls) {
        if (C15526s.m79938b(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (C15526s.m79938b(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (C15526s.m79938b(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (C15526s.m79938b(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (C15526s.m79938b(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (C15526s.m79938b(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (C15526s.m79938b(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return C15526s.m79938b(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public String toString() {
        return m79935j(false) + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: renamed from: kotlin.jvm.internal.q0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C15524q0(InterfaceC15539e interfaceC15539e, List<C15548n> list, boolean z10) {
        this(interfaceC15539e, list, null, z10 ? 1 : 0);
        interfaceC15539e.getClass();
        list.getClass();
    }
}
