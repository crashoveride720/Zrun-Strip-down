package p658ue;

import android.os.IBinder;
import com.google.android.gms.common.internal.C8690k;
import java.lang.reflect.Field;
import p490n6.C16412h0;
import p515od.C16755h;

/* JADX INFO: renamed from: ue.b */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC19072b<T> extends InterfaceC19071a.a {

    /* JADX INFO: renamed from: a */
    public final Object f96730a;

    public BinderC19072b(Object obj) {
        this.f96730a = obj;
    }

    /* JADX INFO: renamed from: n1 */
    public static <T> InterfaceC19071a m92462n1(T t10) {
        return new BinderC19072b(t10);
    }

    /* JADX INFO: renamed from: z0 */
    public static <T> T m92463z0(InterfaceC19071a interfaceC19071a) {
        if (interfaceC19071a instanceof BinderC19072b) {
            return (T) ((BinderC19072b) interfaceC19071a).f96730a;
        }
        IBinder iBinderAsBinder = interfaceC19071a.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            int length = declaredFields.length;
            C16755h.m83887a(String.valueOf(length).length() + 53, "Unexpected number of IObjectWrapper declared fields: ", length);
            return null;
        }
        C8690k.m45797i(field);
        if (field.isAccessible()) {
            C16412h0.m82600a("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }
}
