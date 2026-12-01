package p405j4;

import com.umeng.analytics.pro.C11759a0;
import java.util.List;
import p618s2.C18339a;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: j4.i */
/* JADX INFO: loaded from: classes.dex */
public class C14743i {
    /* JADX INFO: renamed from: a */
    public static int m76472a(InterfaceC14745k interfaceC14745k, long j10) {
        if (j10 == -9223372036854775807L) {
            return 0;
        }
        int iMo76464a = interfaceC14745k.mo76464a(j10);
        if (iMo76464a == -1) {
            iMo76464a = interfaceC14745k.mo76467d();
        }
        return (iMo76464a <= 0 || interfaceC14745k.mo76466c(iMo76464a + (-1)) != j10) ? iMo76464a : iMo76464a - 1;
    }

    /* JADX INFO: renamed from: b */
    public static void m76473b(InterfaceC14745k interfaceC14745k, int i10, InterfaceC18624n<C14739e> interfaceC18624n) {
        long jMo76466c = interfaceC14745k.mo76466c(i10);
        List<C18339a> listMo76465b = interfaceC14745k.mo76465b(jMo76466c);
        if (listMo76465b.isEmpty()) {
            return;
        }
        if (i10 == interfaceC14745k.mo76467d() - 1) {
            C11759a0.m64510a();
            return;
        }
        long jMo76466c2 = interfaceC14745k.mo76466c(i10 + 1) - interfaceC14745k.mo76466c(i10);
        if (jMo76466c2 > 0) {
            interfaceC18624n.accept(new C14739e(listMo76465b, jMo76466c, jMo76466c2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX INFO: renamed from: c */
    public static void m76474c(InterfaceC14745k interfaceC14745k, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        boolean z10;
        int iM76472a = m76472a(interfaceC14745k, bVar.f80382a);
        if (bVar.f80382a == -9223372036854775807L || iM76472a >= interfaceC14745k.mo76467d()) {
            z10 = false;
        } else {
            List<C18339a> listMo76465b = interfaceC14745k.mo76465b(bVar.f80382a);
            long jMo76466c = interfaceC14745k.mo76466c(iM76472a);
            if (listMo76465b.isEmpty()) {
                z10 = false;
            } else {
                long j10 = bVar.f80382a;
                if (j10 < jMo76466c) {
                    interfaceC18624n.accept(new C14739e(listMo76465b, j10, jMo76466c - j10));
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        for (int i10 = iM76472a; i10 < interfaceC14745k.mo76467d(); i10++) {
            m76473b(interfaceC14745k, i10, interfaceC18624n);
        }
        if (bVar.f80383b) {
            if (z10) {
                iM76472a--;
            }
            for (int i11 = 0; i11 < iM76472a; i11++) {
                m76473b(interfaceC14745k, i11, interfaceC18624n);
            }
            if (z10) {
                interfaceC18624n.accept(new C14739e(interfaceC14745k.mo76465b(bVar.f80382a), interfaceC14745k.mo76466c(iM76472a), bVar.f80382a - interfaceC14745k.mo76466c(iM76472a)));
            }
        }
    }
}
