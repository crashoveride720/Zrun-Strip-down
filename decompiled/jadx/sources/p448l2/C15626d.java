package p448l2;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1068z0;
import kotlin.reflect.InterfaceC15538d;
import mo.C16245a;

/* JADX INFO: renamed from: l2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C15626d {
    /* JADX INFO: renamed from: a */
    public static final <VM extends AbstractC1062w0> VM m80217a(C1068z0.c cVar, InterfaceC15538d<VM> interfaceC15538d, AbstractC15623a abstractC15623a) {
        cVar.getClass();
        interfaceC15538d.getClass();
        abstractC15623a.getClass();
        try {
            try {
                return (VM) cVar.create(interfaceC15538d, abstractC15623a);
            } catch (AbstractMethodError unused) {
                return (VM) cVar.create(C16245a.m82145a(interfaceC15538d));
            }
        } catch (AbstractMethodError unused2) {
            return (VM) cVar.create(C16245a.m82145a(interfaceC15538d), abstractC15623a);
        }
    }
}
