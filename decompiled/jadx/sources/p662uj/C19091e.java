package p662uj;

import java.util.Arrays;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16572q;
import p739xn.C20221e0;

/* JADX INFO: renamed from: uj.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C19091e {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<C19087a<?>, Object> f96770a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public final C19092f<C19087a<?>, Object> f96771b;

    /* JADX INFO: renamed from: c */
    public final WeakHashMap<C19087a<?>, Object> f96772c;

    /* JADX INFO: renamed from: uj.e$a */
    public static final class a extends AbstractC15528u implements InterfaceC16572q<C19087a<?>, Object, Object, C20221e0> {
        public a() {
            super(3);
        }

        /* JADX INFO: renamed from: b */
        public final void m92524b(C19087a<?> c19087a, Object obj, Object obj2) {
            WeakHashMap weakHashMap = C19091e.this.f96772c;
            C19091e c19091e = C19091e.this;
            synchronized (weakHashMap) {
                c19091e.f96772c.put(c19087a, obj);
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ C20221e0 invoke(C19087a<?> c19087a, Object obj, Object obj2) {
            m92524b(c19087a, obj, obj2);
            return C20221e0.f100007a;
        }
    }

    public C19091e() {
        C19092f<C19087a<?>, Object> c19092f = new C19092f<>(10);
        c19092f.m92525a(new a());
        this.f96771b = c19092f;
        this.f96772c = new WeakHashMap<>();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final <T> T m92522b(Class<T> cls, Object... objArr) {
        T t10;
        cls.getClass();
        objArr.getClass();
        C19087a<?> c19087a = new C19087a<>(cls, Arrays.copyOf(objArr, objArr.length));
        T t11 = (T) this.f96770a.get(c19087a);
        if (t11 != null || (t11 = (T) this.f96771b.get(c19087a)) != null) {
            return t11;
        }
        synchronized (this.f96772c) {
            t10 = (T) this.f96772c.remove(c19087a);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        if (t10 != null) {
            this.f96771b.put(c19087a, t10);
        }
        return t10;
    }

    /* JADX INFO: renamed from: c */
    public final <T> void m92523c(Class<T> cls, T t10, Object... objArr) {
        cls.getClass();
        objArr.getClass();
        C19087a<?> c19087a = new C19087a<>(cls, Arrays.copyOf(objArr, objArr.length));
        if (cls.isAnnotationPresent(InterfaceC19095i.class)) {
            if (t10 != null) {
                this.f96770a.put(c19087a, t10);
            }
        } else {
            if (cls.isAnnotationPresent(InterfaceC19090d.class)) {
                return;
            }
            this.f96771b.put(c19087a, t10);
        }
    }
}
