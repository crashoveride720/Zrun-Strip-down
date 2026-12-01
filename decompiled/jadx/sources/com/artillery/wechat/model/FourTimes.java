package com.artillery.wechat.model;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
public final class FourTimes<A, B, C, D> {
    private final A first;
    private final D four;
    private final B second;
    private final C third;

    public FourTimes(A a10, B b10, C c10, D d10) {
        this.first = a10;
        this.second = b10;
        this.third = c10;
        this.four = d10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FourTimes copy$default(FourTimes fourTimes, Object obj, Object obj2, Object obj3, Object obj4, int i10, Object obj5) {
        if ((i10 & 1) != 0) {
            obj = fourTimes.first;
        }
        if ((i10 & 2) != 0) {
            obj2 = fourTimes.second;
        }
        if ((i10 & 4) != 0) {
            obj3 = fourTimes.third;
        }
        if ((i10 & 8) != 0) {
            obj4 = fourTimes.four;
        }
        return fourTimes.copy(obj, obj2, obj3, obj4);
    }

    public final A component1() {
        return this.first;
    }

    public final B component2() {
        return this.second;
    }

    public final C component3() {
        return this.third;
    }

    public final D component4() {
        return this.four;
    }

    public final FourTimes<A, B, C, D> copy(A a10, B b10, C c10, D d10) {
        return new FourTimes<>(a10, b10, c10, d10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FourTimes)) {
            return false;
        }
        FourTimes fourTimes = (FourTimes) obj;
        return C15526s.m79938b(this.first, fourTimes.first) && C15526s.m79938b(this.second, fourTimes.second) && C15526s.m79938b(this.third, fourTimes.third) && C15526s.m79938b(this.four, fourTimes.four);
    }

    public final A getFirst() {
        return this.first;
    }

    public final D getFour() {
        return this.four;
    }

    public final B getSecond() {
        return this.second;
    }

    public final C getThird() {
        return this.third;
    }

    public int hashCode() {
        A a10 = this.first;
        int iHashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.second;
        int iHashCode2 = (iHashCode + (b10 == null ? 0 : b10.hashCode())) * 31;
        C c10 = this.third;
        int iHashCode3 = (iHashCode2 + (c10 == null ? 0 : c10.hashCode())) * 31;
        D d10 = this.four;
        return iHashCode3 + (d10 != null ? d10.hashCode() : 0);
    }

    public String toString() {
        return "(" + this.first + ", " + this.second + ", " + this.third + ", " + this.four + ")";
    }
}
