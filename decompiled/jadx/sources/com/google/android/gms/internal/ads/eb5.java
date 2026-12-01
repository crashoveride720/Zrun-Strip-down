package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class eb5 {
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ c85 m48646a(c85 c85Var, c85 c85Var2, ArrayDeque arrayDeque) {
        m48647b(c85Var, arrayDeque);
        m48647b(c85Var2, arrayDeque);
        c85 gb5Var = (c85) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            gb5Var = new gb5((c85) arrayDeque.pop(), gb5Var, null);
        }
        return gb5Var;
    }

    /* JADX INFO: renamed from: b */
    public static final void m48647b(c85 c85Var, ArrayDeque arrayDeque) {
        byte[] bArr;
        if (!c85Var.mo47691C()) {
            if (!(c85Var instanceof gb5)) {
                C16412h0.m82600a("Has a new type of ByteString been created? Found ".concat(String.valueOf(c85Var.getClass())));
                return;
            }
            gb5 gb5Var = (gb5) c85Var;
            m48647b(gb5Var.m49686Q(), arrayDeque);
            m48647b(gb5Var.m49685M(), arrayDeque);
            return;
        }
        int iM48648c = m48648c(c85Var.mo46096o(), arrayDeque);
        int iM49684P = gb5.m49684P(iM48648c + 1);
        if (arrayDeque.isEmpty() || ((c85) arrayDeque.peek()).mo46096o() >= iM49684P) {
            arrayDeque.push(c85Var);
            return;
        }
        int iM49684P2 = gb5.m49684P(iM48648c);
        c85 gb5Var2 = (c85) arrayDeque.pop();
        while (true) {
            bArr = null;
            if (arrayDeque.isEmpty() || ((c85) arrayDeque.peek()).mo46096o() >= iM49684P2) {
                break;
            } else {
                gb5Var2 = new gb5((c85) arrayDeque.pop(), gb5Var2, bArr);
            }
        }
        gb5 gb5Var3 = new gb5(gb5Var2, c85Var, bArr);
        while (!arrayDeque.isEmpty()) {
            if (((c85) arrayDeque.peek()).mo46096o() >= gb5.m49684P(m48648c(gb5Var3.mo46096o(), arrayDeque) + 1)) {
                break;
            } else {
                gb5Var3 = new gb5((c85) arrayDeque.pop(), gb5Var3, bArr);
            }
        }
        arrayDeque.push(gb5Var3);
    }

    /* JADX INFO: renamed from: c */
    public static final int m48648c(int i10, ArrayDeque arrayDeque) {
        int iBinarySearch = Arrays.binarySearch(gb5.f48256h, i10);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }
}
