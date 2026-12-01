package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class o94 {

    /* JADX INFO: renamed from: a */
    public Object[] f53741a;

    /* JADX INFO: renamed from: b */
    public int f53742b;

    /* JADX INFO: renamed from: c */
    public n94 f53743c;

    public o94(int i10) {
        this.f53741a = new Object[i10 + i10];
        this.f53742b = 0;
    }

    /* JADX INFO: renamed from: a */
    public final o94 m53767a(Object obj, Object obj2) {
        m53771e(this.f53742b + 1);
        g84.m49657a(obj, obj2);
        Object[] objArr = this.f53741a;
        int i10 = this.f53742b;
        int i11 = i10 + i10;
        objArr[i11] = obj;
        objArr[i11 + 1] = obj2;
        this.f53742b = i10 + 1;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final o94 m53768b(Iterable iterable) {
        if (iterable instanceof Collection) {
            m53771e(this.f53742b + ((Collection) iterable).size());
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m53767a(entry.getKey(), entry.getValue());
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final p94 m53769c() {
        return m53772f(true);
    }

    /* JADX INFO: renamed from: d */
    public final p94 m53770d() {
        return m53772f(false);
    }

    /* JADX INFO: renamed from: e */
    public final void m53771e(int i10) {
        Object[] objArr = this.f53741a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.f53741a = Arrays.copyOf(objArr, g94.m49661b(length, i11));
        }
    }

    /* JADX INFO: renamed from: f */
    public final p94 m53772f(boolean z10) {
        n94 n94Var;
        n94 n94Var2;
        if (z10 && (n94Var2 = this.f53743c) != null) {
            throw n94Var2.m53322a();
        }
        ob4 ob4VarM53787j = ob4.m53787j(this.f53742b, this.f53741a, this);
        if (!z10 || (n94Var = this.f53743c) == null) {
            return ob4VarM53787j;
        }
        throw n94Var.m53322a();
    }

    public o94() {
        this(4);
    }
}
