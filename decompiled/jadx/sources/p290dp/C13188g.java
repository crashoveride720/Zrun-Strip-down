package p290dp;

import bo.InterfaceC2018i;
import java.util.Iterator;
import p739xn.C20220e;
import p766yo.C20868l0;
import p766yo.InterfaceC20863k0;

/* JADX INFO: renamed from: dp.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13188g {
    /* JADX INFO: renamed from: a */
    public static final void m70855a(InterfaceC2018i interfaceC2018i, Throwable th2) {
        Iterator<InterfaceC20863k0> it = C13186f.m70845a().iterator();
        while (it.hasNext()) {
            try {
                it.next().mo11678A0(interfaceC2018i, th2);
            } catch (Throwable th3) {
                C13186f.m70846b(C20868l0.m97958b(th2, th3));
            }
        }
        try {
            C20220e.m95598a(th2, new C13190h(interfaceC2018i));
        } catch (Throwable unused) {
        }
        C13186f.m70846b(th2);
    }
}
