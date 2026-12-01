package p290dp;

import p021b.C1335a;
import p314eo.AbstractC13430a;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: dp.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C13183d0 {

    /* JADX INFO: renamed from: a */
    public static final StackTraceElement f74282a = new C1335a().m7165a();

    /* JADX INFO: renamed from: b */
    public static final String f74283b;

    /* JADX INFO: renamed from: c */
    public static final String f74284c;

    static {
        Object objM95611b;
        Object objM95611b2;
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(AbstractC13430a.class.getCanonicalName());
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95614e(objM95611b) != null) {
            objM95611b = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f74283b = (String) objM95611b;
        try {
            objM95611b2 = C20233o.m95611b(C13183d0.class.getCanonicalName());
        } catch (Throwable th3) {
            C20233o.a aVar3 = C20233o.f100018b;
            objM95611b2 = C20233o.m95611b(C20234p.m95620a(th3));
        }
        if (C20233o.m95614e(objM95611b2) != null) {
            objM95611b2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f74284c = (String) objM95611b2;
    }

    /* JADX INFO: renamed from: a */
    public static final <E extends Throwable> E m70844a(E e10) {
        return e10;
    }
}
