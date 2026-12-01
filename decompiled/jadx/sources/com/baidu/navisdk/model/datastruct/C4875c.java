package com.baidu.navisdk.model.datastruct;

import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4875c {

    /* JADX INFO: renamed from: a */
    private double f23065a;

    /* JADX INFO: renamed from: b */
    private int f23066b;

    /* JADX INFO: renamed from: c */
    private int f23067c;

    /* JADX INFO: renamed from: d */
    private List<? extends C4912r> f23068d;

    public C4875c(double d10, int i10, int i11, List<? extends C4912r> list) {
        list.getClass();
        this.f23065a = d10;
        this.f23066b = i10;
        this.f23067c = i11;
        this.f23068d = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4875c)) {
            return false;
        }
        C4875c c4875c = (C4875c) obj;
        return C15526s.m79938b(Double.valueOf(this.f23065a), Double.valueOf(c4875c.f23065a)) && this.f23066b == c4875c.f23066b && this.f23067c == c4875c.f23067c && C15526s.m79938b(this.f23068d, c4875c.f23068d);
    }

    public int hashCode() {
        return (((((Double.hashCode(this.f23065a) * 31) + Integer.hashCode(this.f23066b)) * 31) + Integer.hashCode(this.f23067c)) * 31) + this.f23068d.hashCode();
    }

    public String toString() {
        return "BNRoadConditionBean(curCarProgress=" + this.f23065a + ", totalAddDist=" + this.f23066b + ", curCarAddDist=" + this.f23067c + ", data=" + this.f23068d + ')';
    }
}
