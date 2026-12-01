package mo;

import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.InterfaceC15503g;
import kotlin.reflect.InterfaceC15538d;

/* JADX INFO: renamed from: mo.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C16245a {
    /* JADX INFO: renamed from: a */
    public static final <T> Class<T> m82145a(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        Class<T> cls = (Class<T>) ((InterfaceC15503g) interfaceC15538d).mo79877a();
        cls.getClass();
        return cls;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Class<T> m82146b(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        Class<T> cls = (Class<T>) ((InterfaceC15503g) interfaceC15538d).mo79877a();
        if (!cls.isPrimitive()) {
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? cls : Double.class;
            case 104431:
                return !name.equals("int") ? cls : Integer.class;
            case 3039496:
                return !name.equals("byte") ? cls : Byte.class;
            case 3052374:
                return !name.equals("char") ? cls : Character.class;
            case 3327612:
                return !name.equals("long") ? cls : Long.class;
            case 3625364:
                return !name.equals("void") ? cls : Void.class;
            case 64711720:
                return !name.equals("boolean") ? cls : Boolean.class;
            case 97526364:
                return !name.equals("float") ? cls : Float.class;
            case 109413500:
                return !name.equals("short") ? cls : Short.class;
            default:
                return cls;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC15538d<T> m82147c(Class<T> cls) {
        cls.getClass();
        return C15512k0.m79893b(cls);
    }
}
