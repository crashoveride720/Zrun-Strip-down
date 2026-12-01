package p739xn;

import no.InterfaceC16556a;
import p508o6.C16666h;

/* JADX INFO: renamed from: xn.j */
/* JADX INFO: loaded from: classes5.dex */
public class C20228j {

    /* JADX INFO: renamed from: xn.j$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f100010a;

        static {
            int[] iArr = new int[EnumC20229k.values().length];
            try {
                iArr[EnumC20229k.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20229k.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC20229k.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f100010a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> InterfaceC20227i<T> m95603a(InterfaceC16556a<? extends T> interfaceC16556a) {
        interfaceC16556a.getClass();
        return new C20236r(interfaceC16556a, null, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC20227i<T> m95604b(EnumC20229k enumC20229k, InterfaceC16556a<? extends T> interfaceC16556a) {
        enumC20229k.getClass();
        interfaceC16556a.getClass();
        int i10 = a.f100010a[enumC20229k.ordinal()];
        if (i10 == 1) {
            return new C20236r(interfaceC16556a, null, 2, null);
        }
        if (i10 == 2) {
            return new C20235q(interfaceC16556a);
        }
        if (i10 == 3) {
            return new C20223f0(interfaceC16556a);
        }
        C16666h.m83504a();
        return null;
    }
}
