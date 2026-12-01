package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.ctc.base.Cw */
/* JADX INFO: loaded from: classes.dex */
@Keep
public final class C2619Cw {

    /* JADX INFO: renamed from: sc */
    private final int f12165sc;

    /* JADX INFO: renamed from: w */
    private final String f12166w;

    public /* synthetic */ C2619Cw(int i10, String str, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ C2619Cw copy$default(C2619Cw c2619Cw, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = c2619Cw.f12165sc;
        }
        if ((i11 & 2) != 0) {
            str = c2619Cw.f12166w;
        }
        return c2619Cw.copy(i10, str);
    }

    public final int component1() {
        return this.f12165sc;
    }

    public final String component2() {
        return this.f12166w;
    }

    public final C2619Cw copy(int i10, String str) {
        return new C2619Cw(i10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2619Cw)) {
            return false;
        }
        C2619Cw c2619Cw = (C2619Cw) obj;
        return this.f12165sc == c2619Cw.f12165sc && C15526s.m79938b(this.f12166w, c2619Cw.f12166w);
    }

    public final int getSc() {
        return this.f12165sc;
    }

    public final String getW() {
        return this.f12166w;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f12165sc) * 31;
        String str = this.f12166w;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Cw(sc=" + this.f12165sc + ", w=" + this.f12166w + ')';
    }

    public C2619Cw(int i10, String str) {
        this.f12165sc = i10;
        this.f12166w = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2619Cw() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }
}
