package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import java.util.ArrayDeque;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class tp4 extends o65 {
    /* JADX INFO: renamed from: a */
    public static final i65 m56317a(f75 f75Var) throws IOException {
        String strM49093D;
        int iM49098a0 = f75Var.m49098a0();
        i65 i65VarM56319c = m56319c(f75Var, iM49098a0);
        if (i65VarM56319c == null) {
            return m56318b(f75Var, iM49098a0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (f75Var.m49109m()) {
                if (i65VarM56319c instanceof k65) {
                    strM49093D = f75Var.m49093D();
                    if (!vp4.m57138a(strM49093D)) {
                        C2923a0.m12816a("illegal characters in string");
                        return null;
                    }
                } else {
                    strM49093D = null;
                }
                int iM49098a1 = f75Var.m49098a0();
                i65 i65VarM56319c2 = m56319c(f75Var, iM49098a1);
                i65 i65VarM56318b = i65VarM56319c2 == null ? m56318b(f75Var, iM49098a1) : i65VarM56319c2;
                if (i65VarM56319c instanceof h65) {
                    ((h65) i65VarM56319c).m50186j(i65VarM56318b);
                } else {
                    k65 k65Var = (k65) i65VarM56319c;
                    if (k65Var.m51679o(strM49093D)) {
                        C2923a0.m12816a("duplicate key: ".concat(String.valueOf(strM49093D)));
                        return null;
                    }
                    k65Var.m51677j(strM49093D, i65VarM56318b);
                }
                if (i65VarM56319c2 != null) {
                    arrayDeque.addLast(i65VarM56319c);
                    if (arrayDeque.size() > 100) {
                        C2923a0.m12816a("too many recursions");
                        return null;
                    }
                    i65VarM56319c = i65VarM56318b;
                } else {
                    continue;
                }
            } else {
                if (i65VarM56319c instanceof h65) {
                    f75Var.m49106j();
                } else {
                    f75Var.m49108l();
                }
                if (arrayDeque.isEmpty()) {
                    return i65VarM56319c;
                }
                i65VarM56319c = (i65) arrayDeque.removeLast();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final i65 m56318b(f75 f75Var, int i10) throws IOException {
        int i11 = i10 - 1;
        if (i11 == 5) {
            String strM49094F = f75Var.m49094F();
            if (vp4.m57138a(strM49094F)) {
                return new m65(strM49094F);
            }
            C2923a0.m12816a("illegal characters in string");
            return null;
        }
        if (i11 == 6) {
            return new m65(new up4(f75Var.m49094F()));
        }
        if (i11 == 7) {
            return new m65(Boolean.valueOf(f75Var.m49095P()));
        }
        if (i11 == 8) {
            f75Var.m49096W();
            return j65.f50661a;
        }
        C18248r0.m88772a("Unexpected token: ".concat(g75.m49652a(i10)));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final i65 m56319c(f75 f75Var, int i10) throws IOException {
        int i11 = i10 - 1;
        if (i11 == 0) {
            f75Var.m49103g();
            return new h65();
        }
        if (i11 != 2) {
            return null;
        }
        f75Var.m49107k();
        return new k65();
    }
}
