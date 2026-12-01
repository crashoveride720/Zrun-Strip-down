package com.google.common.reflect;

import com.baidu.p057b.p065d.C3573d;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import kg.AbstractC15407z;
import kg.C15369i0;
import okhttp3.HttpUrl;
import p416jg.C14885h;
import p416jg.C14888k;
import p416jg.C14892o;
import p416jg.InterfaceC14884g;
import p614rp.C18227h;

/* JADX INFO: loaded from: classes4.dex */
public final class Types {

    /* JADX INFO: renamed from: a */
    public static final C14885h f64028a = C14885h.m77261g(", ").mo77268i("null");

    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final AbstractC15407z<Type> argumentsList;
        private final Type ownerType;
        private final Class<?> rawType;

        public ParameterizedTypeImpl(Type type, Class<?> cls, Type[] typeArr) {
            C14892o.m77294l(cls);
            C14892o.m77286d(typeArr.length == cls.getTypeParameters().length);
            Types.m61643d(typeArr, "type parameter");
            this.ownerType = type;
            this.rawType = cls;
            this.argumentsList = EnumC10562b.f64034e.m61650e(typeArr);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            return getRawType().equals(parameterizedType.getRawType()) && C14888k.m77276a(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return Types.m61644e(this.argumentsList);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        public int hashCode() {
            Type type = this.ownerType;
            return ((type == null ? 0 : type.hashCode()) ^ this.argumentsList.hashCode()) ^ this.rawType.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.ownerType != null) {
                EnumC10562b enumC10562b = EnumC10562b.f64034e;
                if (enumC10562b.mo61647b()) {
                    sb2.append(enumC10562b.mo61648c(this.ownerType));
                    sb2.append('.');
                }
            }
            sb2.append(this.rawType.getName());
            sb2.append('<');
            C14885h c14885h = Types.f64028a;
            AbstractC15407z<Type> abstractC15407z = this.argumentsList;
            final EnumC10562b enumC10562b2 = EnumC10562b.f64034e;
            Objects.requireNonNull(enumC10562b2);
            sb2.append(c14885h.m77265d(C15369i0.m79523p(abstractC15407z, new InterfaceC14884g() { // from class: com.google.common.reflect.d
                @Override // p416jg.InterfaceC14884g
                public final Object apply(Object obj) {
                    return enumC10562b2.mo61648c((Type) obj);
                }
            })));
            sb2.append('>');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.Types$a */
    public static final class C10561a implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: a */
        public final Type f64029a;

        public C10561a(Type type) {
            this.f64029a = EnumC10562b.f64034e.mo61649d(type);
        }

        public boolean equals(Object obj) {
            if (obj instanceof GenericArrayType) {
                return C14888k.m77276a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f64029a;
        }

        public int hashCode() {
            return this.f64029a.hashCode();
        }

        public String toString() {
            return Types.m61645f(this.f64029a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m61643d(Type[] typeArr, String str) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                C14892o.m77291i(!cls.isPrimitive(), "Primitive type '%s' used as %s", cls, str);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static Type[] m61644e(Collection<Type> collection) {
        return (Type[]) collection.toArray(new Type[0]);
    }

    /* JADX INFO: renamed from: f */
    public static String m61645f(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.reflect.Types$b */
    public static abstract class EnumC10562b {

        /* JADX INFO: renamed from: a */
        public static final EnumC10562b f64030a;

        /* JADX INFO: renamed from: b */
        public static final EnumC10562b f64031b;

        /* JADX INFO: renamed from: c */
        public static final EnumC10562b f64032c;

        /* JADX INFO: renamed from: d */
        public static final EnumC10562b f64033d;

        /* JADX INFO: renamed from: e */
        public static final EnumC10562b f64034e;

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ EnumC10562b[] f64035f;

        /* JADX INFO: renamed from: com.google.common.reflect.Types$b$a */
        public final enum a extends EnumC10562b {
            public a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.EnumC10562b
            /* JADX INFO: renamed from: d */
            public Type mo61649d(Type type) {
                C14892o.m77294l(type);
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new C10561a(cls.getComponentType()) : type;
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.Types$b$b */
        public final enum b extends EnumC10562b {
            public b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.EnumC10562b
            /* JADX INFO: renamed from: d */
            public Type mo61649d(Type type) {
                return (Type) C14892o.m77294l(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.Types$b$c */
        public final enum c extends EnumC10562b {
            public c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.EnumC10562b
            /* JADX INFO: renamed from: c */
            public String mo61648c(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException e10) {
                    e = e10;
                    C3573d.m15456a(e);
                    return null;
                } catch (NoSuchMethodException unused) {
                    C18227h.m88594a("Type.getTypeName should be available in Java 8");
                    return null;
                } catch (InvocationTargetException e11) {
                    e = e11;
                    C3573d.m15456a(e);
                    return null;
                }
            }

            @Override // com.google.common.reflect.Types.EnumC10562b
            /* JADX INFO: renamed from: d */
            public Type mo61649d(Type type) {
                return EnumC10562b.f64031b.mo61649d(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.Types$b$d */
        public final enum d extends EnumC10562b {
            public d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.Types.EnumC10562b
            /* JADX INFO: renamed from: b */
            public boolean mo61647b() {
                return false;
            }

            @Override // com.google.common.reflect.Types.EnumC10562b
            /* JADX INFO: renamed from: c */
            public String mo61648c(Type type) {
                return EnumC10562b.f64032c.mo61648c(type);
            }

            @Override // com.google.common.reflect.Types.EnumC10562b
            /* JADX INFO: renamed from: d */
            public Type mo61649d(Type type) {
                return EnumC10562b.f64032c.mo61649d(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.Types$b$e */
        public class e extends AbstractC10563a<Map.Entry<String, int[][]>> {
        }

        /* JADX INFO: renamed from: com.google.common.reflect.Types$b$f */
        public class f extends AbstractC10563a<int[]> {
        }

        static {
            a aVar = new a("JAVA6", 0);
            f64030a = aVar;
            b bVar = new b("JAVA7", 1);
            f64031b = bVar;
            c cVar = new c("JAVA8", 2);
            f64032c = cVar;
            d dVar = new d("JAVA9", 3);
            f64033d = dVar;
            f64035f = m61646a();
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new e().m61651a().toString().contains("java.util.Map.java.util.Map")) {
                    f64034e = cVar;
                    return;
                } else {
                    f64034e = dVar;
                    return;
                }
            }
            if (new f().m61651a() instanceof Class) {
                f64034e = bVar;
            } else {
                f64034e = aVar;
            }
        }

        public EnumC10562b(String str, int i10) {
            super(str, i10);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ EnumC10562b[] m61646a() {
            return new EnumC10562b[]{f64030a, f64031b, f64032c, f64033d};
        }

        public static EnumC10562b valueOf(String str) {
            return (EnumC10562b) Enum.valueOf(EnumC10562b.class, str);
        }

        public static EnumC10562b[] values() {
            return (EnumC10562b[]) f64035f.clone();
        }

        /* JADX INFO: renamed from: b */
        public boolean mo61647b() {
            return true;
        }

        /* JADX INFO: renamed from: c */
        public String mo61648c(Type type) {
            return Types.m61645f(type);
        }

        /* JADX INFO: renamed from: d */
        public abstract Type mo61649d(Type type);

        /* JADX INFO: renamed from: e */
        public final AbstractC15407z<Type> m61650e(Type[] typeArr) {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (Type type : typeArr) {
                aVarM79731s.mo79454a(mo61649d(type));
            }
            return aVarM79731s.m79747m();
        }

        public /* synthetic */ EnumC10562b(String str, int i10, C10565c c10565c) {
            this(str, i10);
        }
    }
}
