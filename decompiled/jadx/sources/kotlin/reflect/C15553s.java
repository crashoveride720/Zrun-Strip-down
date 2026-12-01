package kotlin.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: kotlin.reflect.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C15553s implements WildcardType, Type {

    /* JADX INFO: renamed from: c */
    public static final a f83372c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final C15553s f83373d = new C15553s(null, null);

    /* JADX INFO: renamed from: a */
    public final Type f83374a;

    /* JADX INFO: renamed from: b */
    public final Type f83375b;

    public C15553s(Type type, Type type2) {
        this.f83374a = type;
        this.f83375b = type2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.f83375b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        if (this.f83375b != null) {
            return "? super " + C15552r.m79968h(this.f83375b);
        }
        Type type = this.f83374a;
        if (type == null || C15526s.m79938b(type, Object.class)) {
            return "?";
        }
        return "? extends " + C15552r.m79968h(this.f83374a);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        Type type = this.f83374a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    public String toString() {
        return getTypeName();
    }

    /* JADX INFO: renamed from: kotlin.reflect.s$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C15553s m79971a() {
            return C15553s.f83373d;
        }

        public a() {
        }
    }
}
