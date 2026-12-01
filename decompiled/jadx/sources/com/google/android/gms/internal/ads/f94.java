package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class f94 extends g94 {

    /* JADX INFO: renamed from: a */
    public Object[] f47438a;

    /* JADX INFO: renamed from: b */
    public int f47439b;

    /* JADX INFO: renamed from: c */
    public boolean f47440c;

    public f94(int i10) {
        g84.m49658b(i10, "initialCapacity");
        this.f47438a = new Object[i10];
        this.f47439b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final f94 m49156c(Object obj) {
        obj.getClass();
        m49159f(1);
        Object[] objArr = this.f47438a;
        int i10 = this.f47439b;
        this.f47439b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final void m49157d(Object[] objArr, int i10) {
        gb4.m49680a(objArr, 2);
        m49159f(2);
        System.arraycopy(objArr, 0, this.f47438a, this.f47439b, 2);
        this.f47439b += 2;
    }

    /* JADX INFO: renamed from: e */
    public final g94 m49158e(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            m49159f(collection.size());
            if (collection instanceof h94) {
                this.f47439b = ((h94) collection).mo50276o(this.f47438a, this.f47439b);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            mo49662a(it.next());
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final void m49159f(int i10) {
        int length = this.f47438a.length;
        int iM49661b = g94.m49661b(length, this.f47439b + i10);
        if (iM49661b > length || this.f47440c) {
            this.f47438a = Arrays.copyOf(this.f47438a, iM49661b);
            this.f47440c = false;
        }
    }
}
