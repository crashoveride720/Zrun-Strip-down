package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Objects;
import okhttp3.HttpUrl;
import okhttp3.ResponseBody;
import p614rp.C18231j;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes6.dex */
public final class Utils {

    /* JADX INFO: renamed from: a */
    public static final Type[] f93016a = new Type[0];

    public static final class ParameterizedTypeImpl implements ParameterizedType {
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        public ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                    C18246q0.m88765a();
                    throw null;
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                Utils.m88273b(type3);
            }
            this.ownerType = type;
            this.rawType = type2;
            this.typeArguments = (Type[]) typeArr.clone();
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && Utils.m88275d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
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
            int iHashCode = Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode();
            Type type = this.ownerType;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.typeArguments;
            if (typeArr.length == 0) {
                return Utils.m88291t(this.rawType);
            }
            StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
            sb2.append(Utils.m88291t(this.rawType));
            sb2.append("<");
            sb2.append(Utils.m88291t(this.typeArguments[0]));
            for (int i10 = 1; i10 < this.typeArguments.length; i10++) {
                sb2.append(", ");
                sb2.append(Utils.m88291t(this.typeArguments[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: retrofit2.Utils$a */
    public static final class C18106a implements GenericArrayType {

        /* JADX INFO: renamed from: a */
        public final Type f93017a;

        public C18106a(Type type) {
            this.f93017a = type;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && Utils.m88275d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f93017a;
        }

        public int hashCode() {
            return this.f93017a.hashCode();
        }

        public String toString() {
            return Utils.m88291t(this.f93017a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX INFO: renamed from: retrofit2.Utils$b */
    public static final class C18107b implements WildcardType {

        /* JADX INFO: renamed from: a */
        public final Type f93018a;

        /* JADX INFO: renamed from: b */
        public final Type f93019b;

        public C18107b(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                C18246q0.m88765a();
                throw null;
            }
            if (typeArr.length != 1) {
                C18246q0.m88765a();
                throw null;
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                Utils.m88273b(typeArr[0]);
                this.f93019b = null;
                this.f93018a = typeArr[0];
                return;
            }
            typeArr2[0].getClass();
            Utils.m88273b(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                C18246q0.m88765a();
                throw null;
            }
            this.f93019b = typeArr2[0];
            this.f93018a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && Utils.m88275d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f93019b;
            return type != null ? new Type[]{type} : Utils.f93016a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f93018a};
        }

        public int hashCode() {
            Type type = this.f93019b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f93018a.hashCode() + 31);
        }

        public String toString() {
            if (this.f93019b != null) {
                return "? super " + Utils.m88291t(this.f93019b);
            }
            if (this.f93018a == Object.class) {
                return "?";
            }
            return "? extends " + Utils.m88291t(this.f93018a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ResponseBody m88272a(ResponseBody responseBody) throws IOException {
        C18231j c18231j = new C18231j();
        responseBody.source().mo88622Q(c18231j);
        return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), c18231j);
    }

    /* JADX INFO: renamed from: b */
    public static void m88273b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            C18246q0.m88765a();
        }
    }

    /* JADX INFO: renamed from: c */
    public static Class<?> m88274c(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m88275d(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m88275d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: e */
    public static Type m88276e(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i10 = 0; i10 < length; i10++) {
                Class<?> cls3 = interfaces[i10];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i10];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m88276e(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m88276e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: f */
    public static Type m88277f(int i10, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i10];
        return type instanceof WildcardType ? ((WildcardType) type).getLowerBounds()[0] : type;
    }

    /* JADX INFO: renamed from: g */
    public static Type m88278g(int i10, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i10 >= 0 && i10 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i10];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        throw new IllegalArgumentException("Index " + i10 + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    /* JADX INFO: renamed from: h */
    public static Class<?> m88279h(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            C18246q0.m88765a();
            return null;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m88279h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m88279h(((WildcardType) type).getUpperBounds()[0]);
        }
        StringBuilder sb2 = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        sb2.append(type);
        C18111b0.m88302a(sb2, "> is of type ", type.getClass().getName());
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static Type m88280i(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m88288q(type, cls, m88276e(type, cls, cls2));
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m88281j(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof GenericArrayType) {
                return m88281j(((GenericArrayType) type).getGenericComponentType());
            }
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            C18113c0.m88308a("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
            return false;
        }
        for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
            if (m88281j(type2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static int m88282k(Object[] objArr, Object obj) {
        for (int i10 = 0; i10 < objArr.length; i10++) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
        }
        C18109a0.m88300a();
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m88283l(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static RuntimeException m88284m(Method method, String str, Object... objArr) {
        return m88285n(method, null, str, objArr);
    }

    /* JADX INFO: renamed from: n */
    public static RuntimeException m88285n(Method method, Throwable th2, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), th2);
    }

    /* JADX INFO: renamed from: o */
    public static RuntimeException m88286o(Method method, int i10, String str, Object... objArr) {
        return m88284m(method, str + " (parameter #" + (i10 + 1) + ")", objArr);
    }

    /* JADX INFO: renamed from: p */
    public static RuntimeException m88287p(Method method, Throwable th2, int i10, String str, Object... objArr) {
        return m88285n(method, th2, str + " (parameter #" + (i10 + 1) + ")", objArr);
    }

    /* JADX INFO: renamed from: q */
    public static Type m88288q(Type type, Class<?> cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeM88289r = m88289r(type, cls, typeVariable);
            if (typeM88289r == typeVariable) {
                return typeM88289r;
            }
            type3 = typeM88289r;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeM88288q = m88288q(type, cls, componentType);
                return componentType == typeM88288q ? cls2 : new C18106a(typeM88288q);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM88288q2 = m88288q(type, cls, genericComponentType);
            return genericComponentType == typeM88288q2 ? genericArrayType : new C18106a(typeM88288q2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM88288q3 = m88288q(type, cls, ownerType);
            boolean z10 = typeM88288q3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i10 = 0; i10 < length; i10++) {
                Type typeM88288q4 = m88288q(type, cls, actualTypeArguments[i10]);
                if (typeM88288q4 != actualTypeArguments[i10]) {
                    if (!z10) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z10 = true;
                    }
                    actualTypeArguments[i10] = typeM88288q4;
                }
            }
            return z10 ? new ParameterizedTypeImpl(typeM88288q3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z11 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z11) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM88288q5 = m88288q(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeM88288q5 != lowerBounds[0]) {
                    return new C18107b(new Type[]{Object.class}, new Type[]{typeM88288q5});
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM88288q6 = m88288q(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeM88288q6 != upperBounds[0]) {
                        return new C18107b(new Type[]{typeM88288q6}, f93016a);
                    }
                }
            }
        }
        return type4;
    }

    /* JADX INFO: renamed from: r */
    public static Type m88289r(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM88274c = m88274c(typeVariable);
        if (clsM88274c != null) {
            Type typeM88276e = m88276e(type, cls, clsM88274c);
            if (typeM88276e instanceof ParameterizedType) {
                return ((ParameterizedType) typeM88276e).getActualTypeArguments()[m88282k(clsM88274c.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* JADX INFO: renamed from: s */
    public static void m88290s(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m88291t(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
