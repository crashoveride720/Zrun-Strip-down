package p444kq;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p316eq.C13449e;

/* JADX INFO: renamed from: kq.o */
/* JADX INFO: loaded from: classes6.dex */
public class C15581o {
    /* JADX INFO: renamed from: a */
    public static Type m80070a(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getRawType() == C13449e.class) {
            return parameterizedType.getActualTypeArguments()[0];
        }
        return null;
    }
}
