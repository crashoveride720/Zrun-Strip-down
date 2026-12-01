package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class fb5 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f47456a;

    /* JADX INFO: renamed from: b */
    public z75 f47457b;

    public /* synthetic */ fb5(c85 c85Var, byte[] bArr) {
        if (!(c85Var instanceof gb5)) {
            this.f47456a = null;
            this.f47457b = (z75) c85Var;
            return;
        }
        gb5 gb5Var = (gb5) c85Var;
        ArrayDeque arrayDeque = new ArrayDeque(gb5Var.mo47690A());
        this.f47456a = arrayDeque;
        arrayDeque.push(gb5Var);
        this.f47457b = m49168b(gb5Var.m49686Q());
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final z75 next() {
        z75 z75VarM49168b;
        z75 z75Var = this.f47457b;
        if (z75Var == null) {
            C18109a0.m88300a();
            return null;
        }
        do {
            ArrayDeque arrayDeque = this.f47456a;
            z75VarM49168b = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            z75VarM49168b = m49168b(((gb5) arrayDeque.pop()).m49685M());
        } while (z75VarM49168b.m47693E());
        this.f47457b = z75VarM49168b;
        return z75Var;
    }

    /* JADX INFO: renamed from: b */
    public final z75 m49168b(c85 c85Var) {
        while (c85Var instanceof gb5) {
            gb5 gb5Var = (gb5) c85Var;
            this.f47456a.push(gb5Var);
            c85Var = gb5Var.m49686Q();
        }
        return (z75) c85Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f47457b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
