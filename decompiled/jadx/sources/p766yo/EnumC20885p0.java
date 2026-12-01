package p766yo;

import bo.C2016g;
import bo.InterfaceC2014e;
import fo.C13782b;
import fo.InterfaceC13781a;
import no.InterfaceC16571p;
import p315ep.C13443a;
import p315ep.C13444b;
import p508o6.C16666h;

/* JADX INFO: renamed from: yo.p0 */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC20885p0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;


    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC13781a f102114f = C13782b.m73170a(m98031a());

    /* JADX INFO: renamed from: yo.p0$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f102115a;

        static {
            int[] iArr = new int[EnumC20885p0.values().length];
            try {
                iArr[EnumC20885p0.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20885p0.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC20885p0.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC20885p0.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f102115a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public final <R, T> void m98032b(InterfaceC16571p<? super R, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, R r10, InterfaceC2014e<? super T> interfaceC2014e) {
        int i10 = a.f102115a[ordinal()];
        if (i10 == 1) {
            C13443a.m71977c(interfaceC16571p, r10, interfaceC2014e);
            return;
        }
        if (i10 == 2) {
            C2016g.m8617a(interfaceC16571p, r10, interfaceC2014e);
        } else if (i10 == 3) {
            C13444b.m71980c(interfaceC16571p, r10, interfaceC2014e);
        } else {
            if (i10 == 4) {
                return;
            }
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m98033c() {
        return this == LAZY;
    }
}
