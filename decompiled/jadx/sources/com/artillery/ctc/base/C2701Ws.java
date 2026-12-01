package com.artillery.ctc.base;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.ctc.base.Ws */
/* JADX INFO: loaded from: classes.dex */
@Keep
public final class C2701Ws {

    /* JADX INFO: renamed from: bg */
    private final int f12191bg;

    /* JADX INFO: renamed from: cw */
    private final List<C2619Cw> f12192cw;

    /* JADX INFO: renamed from: ed */
    private final int f12193ed;

    public /* synthetic */ C2701Ws(List list, int i10, int i11, int i12, C15509j c15509j) {
        this(list, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C2701Ws copy$default(C2701Ws c2701Ws, List list, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = c2701Ws.f12192cw;
        }
        if ((i12 & 2) != 0) {
            i10 = c2701Ws.f12191bg;
        }
        if ((i12 & 4) != 0) {
            i11 = c2701Ws.f12193ed;
        }
        return c2701Ws.copy(list, i10, i11);
    }

    public final List<C2619Cw> component1() {
        return this.f12192cw;
    }

    public final int component2() {
        return this.f12191bg;
    }

    public final int component3() {
        return this.f12193ed;
    }

    public final C2701Ws copy(List<C2619Cw> list, int i10, int i11) {
        list.getClass();
        return new C2701Ws(list, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2701Ws)) {
            return false;
        }
        C2701Ws c2701Ws = (C2701Ws) obj;
        return C15526s.m79938b(this.f12192cw, c2701Ws.f12192cw) && this.f12191bg == c2701Ws.f12191bg && this.f12193ed == c2701Ws.f12193ed;
    }

    public final int getBg() {
        return this.f12191bg;
    }

    public final List<C2619Cw> getCw() {
        return this.f12192cw;
    }

    public final int getEd() {
        return this.f12193ed;
    }

    public int hashCode() {
        return (((this.f12192cw.hashCode() * 31) + Integer.hashCode(this.f12191bg)) * 31) + Integer.hashCode(this.f12193ed);
    }

    public String toString() {
        return "Ws(cw=" + this.f12192cw + ", bg=" + this.f12191bg + ", ed=" + this.f12193ed + ')';
    }

    public C2701Ws(List<C2619Cw> list, int i10, int i11) {
        list.getClass();
        this.f12192cw = list;
        this.f12191bg = i10;
        this.f12193ed = i11;
    }
}
