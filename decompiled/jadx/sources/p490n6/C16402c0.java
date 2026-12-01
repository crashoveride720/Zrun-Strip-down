package p490n6;

import android.content.Context;
import com.umeng.analytics.pro.C11807bt;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15509j;
import p002a1.C0063b;

/* JADX INFO: renamed from: n6.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C16402c0 {

    /* JADX INFO: renamed from: a */
    public static final C16402c0 f85737a = new C16402c0();

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ b f85738b = new b(null);

    /* JADX INFO: renamed from: n6.c0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC16424r mo82565a(Context context);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC16424r m82562a(Context context) {
        Object obj = b.f85739b.get(f85738b);
        InterfaceC16424r interfaceC16424r = obj instanceof InterfaceC16424r ? (InterfaceC16424r) obj : null;
        return interfaceC16424r == null ? f85737a.m82564c(context) : interfaceC16424r;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC16424r m82564c(Context context) {
        InterfaceC16424r interfaceC16424r;
        b bVar = f85738b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f85739b;
        InterfaceC16424r interfaceC16424rMo82565a = null;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(bVar);
            if (obj instanceof InterfaceC16424r) {
                interfaceC16424r = interfaceC16424rMo82565a;
                interfaceC16424rMo82565a = (InterfaceC16424r) obj;
            } else {
                if (interfaceC16424rMo82565a == null) {
                    a aVar = obj instanceof a ? (a) obj : null;
                    if (aVar == null || (interfaceC16424rMo82565a = aVar.mo82565a(context)) == null) {
                        a aVarM82570a = C16408f0.m82570a(context);
                        interfaceC16424rMo82565a = aVarM82570a != null ? aVarM82570a.mo82565a(context) : C16406e0.f85743a.mo82565a(context);
                    }
                }
                interfaceC16424r = interfaceC16424rMo82565a;
            }
            if (C0063b.m260a(atomicReferenceFieldUpdater, bVar, obj, interfaceC16424rMo82565a)) {
                interfaceC16424rMo82565a.getClass();
                return interfaceC16424rMo82565a;
            }
            interfaceC16424rMo82565a = interfaceC16424r;
        }
    }

    /* JADX INFO: renamed from: n6.c0$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f85739b = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, C11807bt.f67018aB);

        /* JADX INFO: renamed from: a */
        public volatile /* synthetic */ Object f85740a;

        public b() {
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }
}
