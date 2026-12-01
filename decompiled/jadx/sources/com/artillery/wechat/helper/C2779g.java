package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2779g {

    /* JADX INFO: renamed from: a */
    public final String f13368a;

    /* JADX INFO: renamed from: b */
    public final String f13369b;

    /* JADX INFO: renamed from: c */
    public final Long f13370c;

    /* JADX INFO: renamed from: d */
    public final Long f13371d;

    /* JADX INFO: renamed from: e */
    public final boolean f13372e;

    public /* synthetic */ C2779g(String str, String str2, Long l10, Long l11, boolean z10, int i10, C15509j c15509j) {
        this(str, str2, (i10 & 4) != 0 ? null : l10, (i10 & 8) != 0 ? null : l11, (i10 & 16) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: a */
    public final Long m12239a() {
        return this.f13370c;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12240b() {
        return this.f13372e;
    }

    /* JADX INFO: renamed from: c */
    public final String m12241c() {
        return this.f13369b;
    }

    /* JADX INFO: renamed from: d */
    public final Long m12242d() {
        return this.f13371d;
    }

    /* JADX INFO: renamed from: e */
    public final String m12243e() {
        return this.f13368a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2779g)) {
            return false;
        }
        C2779g c2779g = (C2779g) obj;
        return C15526s.m79938b(this.f13368a, c2779g.f13368a) && C15526s.m79938b(this.f13369b, c2779g.f13369b) && C15526s.m79938b(this.f13370c, c2779g.f13370c) && C15526s.m79938b(this.f13371d, c2779g.f13371d) && this.f13372e == c2779g.f13372e;
    }

    public int hashCode() {
        int iHashCode = this.f13368a.hashCode() * 31;
        String str = this.f13369b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.f13370c;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f13371d;
        return ((iHashCode3 + (l11 != null ? l11.hashCode() : 0)) * 31) + Boolean.hashCode(this.f13372e);
    }

    public String toString() {
        return "BriefNameChange(userName=" + this.f13368a + ", nickName=" + this.f13369b + ", createTime=" + this.f13370c + ", sequence=" + this.f13371d + ", groupRename=" + this.f13372e + ")";
    }

    public C2779g(String str, String str2, Long l10, Long l11, boolean z10) {
        str.getClass();
        this.f13368a = str;
        this.f13369b = str2;
        this.f13370c = l10;
        this.f13371d = l11;
        this.f13372e = z10;
    }
}
