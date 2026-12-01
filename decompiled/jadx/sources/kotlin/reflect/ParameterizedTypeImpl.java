package kotlin.reflect;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p765yn.C20796n;

/* JADX INFO: loaded from: classes5.dex */
final class ParameterizedTypeImpl implements ParameterizedType, Type {
    private final Type ownerType;
    private final Class<?> rawType;
    private final Type[] typeArguments;

    /* JADX INFO: renamed from: kotlin.reflect.ParameterizedTypeImpl$a */
    public static final /* synthetic */ class C15534a extends C15521p implements InterfaceC16567l<Type, String> {

        /* JADX INFO: renamed from: b */
        public static final C15534a f83351b = new C15534a();

        public C15534a() {
            super(1, C15552r.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final String invoke(Type type) {
            type.getClass();
            return C15552r.m79968h(type);
        }
    }

    public ParameterizedTypeImpl(Class<?> cls, Type type, List<? extends Type> list) {
        cls.getClass();
        list.getClass();
        this.rawType = cls;
        this.ownerType = type;
        this.typeArguments = (Type[]) list.toArray(new Type[0]);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return C15526s.m79938b(this.rawType, parameterizedType.getRawType()) && C15526s.m79938b(this.ownerType, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.typeArguments;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.rawType;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Type type = this.ownerType;
        if (type != null) {
            sb2.append(C15552r.m79968h(type));
            sb2.append("$");
            sb2.append(this.rawType.getSimpleName());
        } else {
            sb2.append(C15552r.m79968h(this.rawType));
        }
        Type[] typeArr = this.typeArguments;
        if (!(typeArr.length == 0)) {
            C20796n.m97679U(typeArr, sb2, (50 & 2) != 0 ? ", " : null, (50 & 4) != 0 ? "" : "<", (50 & 8) == 0 ? ">" : "", (50 & 16) != 0 ? -1 : 0, (50 & 32) != 0 ? "..." : null, (50 & 64) != 0 ? null : C15534a.f83351b);
        }
        return sb2.toString();
    }

    public int hashCode() {
        int iHashCode = this.rawType.hashCode();
        Type type = this.ownerType;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    public String toString() {
        return getTypeName();
    }
}
