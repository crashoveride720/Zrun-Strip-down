package rxhttp.wrapper.entity;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p444kq.C15582p;

/* JADX INFO: loaded from: classes6.dex */
public class ParameterizedTypeImpl implements ParameterizedType {
    private final Type[] actualTypeArguments;
    private final Type ownerType;
    private final Type rawType;

    public ParameterizedTypeImpl(Type type, Type type2) {
        this(null, type, type2);
    }

    public static ParameterizedType get(Type type, Type... typeArr) {
        int length = typeArr.length;
        Type typeM80072b = C15582p.m80072b(typeArr[length - 1]);
        int i10 = length - 2;
        while (i10 >= 0) {
            ParameterizedTypeImpl parameterizedTypeImpl = new ParameterizedTypeImpl(typeArr[i10], typeM80072b);
            i10--;
            typeM80072b = parameterizedTypeImpl;
        }
        return new ParameterizedTypeImpl(type, typeM80072b);
    }

    public static ParameterizedType getParameterized(Type type, Type... typeArr) {
        int length = typeArr.length;
        Type[] typeArr2 = new Type[length];
        for (int i10 = 0; i10 < length; i10++) {
            typeArr2[i10] = C15582p.m80072b(typeArr[i10]);
        }
        return new ParameterizedTypeImpl(null, type, typeArr2);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.actualTypeArguments;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.rawType;
    }

    public ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
        this.rawType = type2;
        this.ownerType = type;
        this.actualTypeArguments = typeArr;
    }
}
