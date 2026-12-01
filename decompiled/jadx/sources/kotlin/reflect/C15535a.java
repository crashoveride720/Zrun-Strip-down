package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.C15526s;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: kotlin.reflect.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15535a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: a */
    public final Type f83352a;

    public C15535a(Type type) {
        type.getClass();
        this.f83352a = type;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && C15526s.m79938b(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.f83352a;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return C15552r.m79968h(this.f83352a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
