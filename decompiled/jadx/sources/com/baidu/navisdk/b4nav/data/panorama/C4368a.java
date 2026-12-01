package com.baidu.navisdk.b4nav.data.panorama;

import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.data.panorama.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4368a {

    /* JADX INFO: renamed from: a */
    private final String f21389a;

    /* JADX INFO: renamed from: b */
    private final int f21390b;

    /* JADX INFO: renamed from: c */
    private final String f21391c;

    /* JADX INFO: renamed from: d */
    private final C7505c f21392d;

    /* JADX INFO: renamed from: e */
    private final GeoPoint f21393e;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final String m19464a() {
        return this.f21391c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4368a)) {
            return false;
        }
        C4368a c4368a = (C4368a) obj;
        return C15526s.m79938b(this.f21389a, c4368a.f21389a) && this.f21390b == c4368a.f21390b && C15526s.m79938b(this.f21391c, c4368a.f21391c) && C15526s.m79938b(this.f21392d, c4368a.f21392d);
    }

    public int hashCode() {
        return (((((this.f21389a.hashCode() * 31) + this.f21390b) * 31) + this.f21391c.hashCode()) * 31) + this.f21392d.hashCode();
    }

    public String toString() {
        return "PanoramaInfo(imgUrl='" + this.f21389a + "', imgType=" + this.f21390b + ", jumpUrl='" + this.f21391c + "', point=" + this.f21392d + ", geoPoint=" + this.f21393e + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.data.panorama.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
