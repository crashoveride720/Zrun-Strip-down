package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class nm3 extends po3 {

    /* JADX INFO: renamed from: b */
    public final long f53419b;

    /* JADX INFO: renamed from: c */
    public final List f53420c;

    /* JADX INFO: renamed from: d */
    public final List f53421d;

    public nm3(int i10, long j10) {
        super(i10, null);
        this.f53419b = j10;
        this.f53420c = new ArrayList();
        this.f53421d = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public final void m53517b(on3 on3Var) {
        this.f53420c.add(on3Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m53518c(nm3 nm3Var) {
        this.f53421d.add(nm3Var);
    }

    /* JADX INFO: renamed from: d */
    public final on3 m53519d(int i10) {
        List list = this.f53420c;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            on3 on3Var = (on3) list.get(i11);
            if (on3Var.f54583a == i10) {
                return on3Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final nm3 m53520e(int i10) {
        List list = this.f53421d;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            nm3 nm3Var = (nm3) list.get(i11);
            if (nm3Var.f54583a == i10) {
                return nm3Var;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.po3
    public final String toString() {
        List list = this.f53420c;
        String strM54343a = po3.m54343a(this.f54583a);
        String string = Arrays.toString(list.toArray());
        String string2 = Arrays.toString(this.f53421d.toArray());
        int length = strM54343a.length();
        StringBuilder sb2 = new StringBuilder(length + 9 + String.valueOf(string).length() + 13 + String.valueOf(string2).length());
        sb2.append(strM54343a);
        sb2.append(" leaves: ");
        sb2.append(string);
        sb2.append(" containers: ");
        sb2.append(string2);
        return sb2.toString();
    }
}
