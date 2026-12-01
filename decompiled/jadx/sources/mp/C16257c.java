package mp;

import kotlin.reflect.InterfaceC15538d;
import p399ip.C14684k;
import p739xn.C20224g;

/* JADX INFO: renamed from: mp.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16257c {
    /* JADX INFO: renamed from: a */
    public static final Void m82221a(String str, InterfaceC15538d<?> interfaceC15538d) {
        String str2;
        interfaceC15538d.getClass();
        String str3 = "in the polymorphic scope of '" + interfaceC15538d.mo79884h() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + str3 + '.';
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + str3 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + interfaceC15538d.mo79884h() + "' has to be sealed and '@Serializable'.";
        }
        throw new C14684k(str2);
    }

    /* JADX INFO: renamed from: b */
    public static final Void m82222b(InterfaceC15538d<?> interfaceC15538d, InterfaceC15538d<?> interfaceC15538d2) {
        interfaceC15538d.getClass();
        interfaceC15538d2.getClass();
        String strMo79884h = interfaceC15538d.mo79884h();
        if (strMo79884h == null) {
            strMo79884h = String.valueOf(interfaceC15538d);
        }
        m82221a(strMo79884h, interfaceC15538d2);
        throw new C20224g();
    }
}
