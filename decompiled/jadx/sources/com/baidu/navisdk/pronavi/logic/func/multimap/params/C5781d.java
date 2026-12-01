package com.baidu.navisdk.pronavi.logic.func.multimap.params;

import android.os.Bundle;
import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5769a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.params.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5781d {

    /* JADX INFO: renamed from: a */
    private final EnumC5769a f27765a;

    /* JADX INFO: renamed from: b */
    private final Bundle f27766b;

    public /* synthetic */ C5781d(EnumC5769a enumC5769a, Bundle bundle, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? EnumC5769a.LANE : enumC5769a, (i10 & 2) != 0 ? null : bundle);
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m28209a() {
        return this.f27766b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5781d)) {
            return false;
        }
        C5781d c5781d = (C5781d) obj;
        return this.f27765a == c5781d.f27765a && C15526s.m79938b(this.f27766b, c5781d.f27766b);
    }

    public int hashCode() {
        int iHashCode = this.f27765a.hashCode() * 31;
        Bundle bundle = this.f27766b;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "D3MapParams(d3MapType=" + this.f27765a + ", data=" + this.f27766b + ')';
    }

    public C5781d(EnumC5769a enumC5769a, Bundle bundle) {
        enumC5769a.getClass();
        this.f27765a = enumC5769a;
        this.f27766b = bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5781d() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
