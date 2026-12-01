package p528op;

import java.lang.annotation.Annotation;
import kp.AbstractC15557d;
import kp.AbstractC15558e;
import kp.AbstractC15565l;
import kp.InterfaceC15559f;
import mp.C16358x0;
import np.AbstractC16581b;
import np.EnumC16579a;
import np.InterfaceC16591g;
import p399ip.C14682i;
import p399ip.InterfaceC14685l;
import p614rp.C18248r0;

/* JADX INFO: renamed from: op.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17017g0 {

    /* JADX INFO: renamed from: op.g0$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87619a;

        static {
            int[] iArr = new int[EnumC16579a.values().length];
            try {
                iArr[EnumC16579a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC16579a.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC16579a.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f87619a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m84565b(AbstractC15565l abstractC15565l) {
        abstractC15565l.getClass();
        if (abstractC15565l instanceof AbstractC15565l.b) {
            C18248r0.m88772a("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (abstractC15565l instanceof AbstractC15558e) {
            C18248r0.m88772a("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (abstractC15565l instanceof AbstractC15557d) {
            C18248r0.m88772a("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m84566c(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b) {
        interfaceC15559f.getClass();
        abstractC16581b.getClass();
        for (Annotation annotation : interfaceC15559f.getAnnotations()) {
            if (annotation instanceof InterfaceC16591g) {
                return ((InterfaceC16591g) annotation).discriminator();
            }
        }
        return abstractC16581b.m83165c().m83203e();
    }

    /* JADX INFO: renamed from: d */
    public static final void m84567d(InterfaceC14685l<?> interfaceC14685l, InterfaceC14685l<?> interfaceC14685l2, String str) {
        if ((interfaceC14685l instanceof C14682i) && C16358x0.m82451a(interfaceC14685l2.getDescriptor()).contains(str)) {
            String strMo79990i = ((C14682i) interfaceC14685l).getDescriptor().mo79990i();
            throw new IllegalStateException(("Sealed class '" + interfaceC14685l2.getDescriptor().mo79990i() + "' cannot be serialized as base class '" + strMo79990i + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
}
