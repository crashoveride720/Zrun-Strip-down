package com.baidu.navisdk.module.pronavi.model;

import com.baidu.nplatform.comapi.basestruct.C7505c;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5245a {

    /* JADX INFO: renamed from: a */
    private final String f25580a;

    /* JADX INFO: renamed from: b */
    private final C7505c f25581b;

    /* JADX INFO: renamed from: c */
    private final int f25582c;

    public C5245a(String str, C7505c c7505c, int i10) {
        str.getClass();
        c7505c.getClass();
        this.f25580a = str;
        this.f25581b = c7505c;
        this.f25582c = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5245a)) {
            return false;
        }
        C5245a c5245a = (C5245a) obj;
        return C15526s.m79938b(this.f25580a, c5245a.f25580a) && C15526s.m79938b(this.f25581b, c5245a.f25581b) && this.f25582c == c5245a.f25582c;
    }

    public int hashCode() {
        return (((this.f25580a.hashCode() * 31) + this.f25581b.hashCode()) * 31) + Integer.hashCode(this.f25582c);
    }

    public String toString() {
        return "BNParkingBean(name=" + this.f25580a + ", point=" + this.f25581b + ", distance=" + this.f25582c + ')';
    }
}
