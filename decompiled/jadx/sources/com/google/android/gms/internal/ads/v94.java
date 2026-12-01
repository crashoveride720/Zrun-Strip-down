package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class v94 extends f94 {

    /* JADX INFO: renamed from: d */
    public Object[] f58386d;

    /* JADX INFO: renamed from: e */
    public int f58387e;

    public v94(int i10, boolean z10) {
        super(i10);
        this.f58386d = new Object[w94.m57306x(i10)];
    }

    @Override // com.google.android.gms.internal.ads.g94
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ g94 mo49662a(Object obj) {
        m56890g(obj);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final v94 m56890g(Object obj) {
        obj.getClass();
        if (this.f58386d != null) {
            int iM57306x = w94.m57306x(this.f47439b);
            Object[] objArr = this.f58386d;
            if (iM57306x <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iM48638a = e94.m48638a(iHashCode);
                while (true) {
                    int i10 = iM48638a & length;
                    Object[] objArr2 = this.f58386d;
                    Object obj2 = objArr2[i10];
                    if (obj2 == null) {
                        objArr2[i10] = obj;
                        this.f58387e += iHashCode;
                        super.m49156c(obj);
                        return this;
                    }
                    if (obj2.equals(obj)) {
                        return this;
                    }
                    iM48638a = i10 + 1;
                }
            }
        }
        this.f58386d = null;
        super.m49156c(obj);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final v94 m56891h(Iterable iterable) {
        iterable.getClass();
        if (this.f58386d == null) {
            super.m49158e(iterable);
            return this;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m56890g(it.next());
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final w94 m56892i() {
        w94 w94VarM57297G;
        int i10 = this.f47439b;
        if (i10 == 0) {
            return pb4.f54366i;
        }
        if (i10 == 1) {
            Object obj = this.f47438a[0];
            Objects.requireNonNull(obj);
            return new zb4(obj);
        }
        if (this.f58386d == null || w94.m57306x(i10) != this.f58386d.length) {
            w94VarM57297G = w94.m57297G(this.f47439b, this.f47438a);
            this.f47439b = w94VarM57297G.size();
        } else {
            int i11 = this.f47439b;
            Object[] objArrCopyOf = this.f47438a;
            if (w94.m57298H(i11, objArrCopyOf.length)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i11);
            }
            int i12 = this.f58387e;
            Object[] objArr = this.f58386d;
            w94VarM57297G = new pb4(objArrCopyOf, i12, objArr, objArr.length - 1, this.f47439b);
        }
        this.f47440c = true;
        this.f58386d = null;
        return w94VarM57297G;
    }

    public v94() {
        super(4);
    }
}
