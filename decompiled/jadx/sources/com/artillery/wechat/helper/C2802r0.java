package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2802r0 {

    /* JADX INFO: renamed from: a */
    public final String f13460a;

    /* JADX INFO: renamed from: b */
    public final String f13461b;

    public C2802r0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f13460a = str;
        this.f13461b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m12412a() {
        return this.f13461b;
    }

    /* JADX INFO: renamed from: b */
    public final String m12413b() {
        return this.f13460a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2802r0)) {
            return false;
        }
        C2802r0 c2802r0 = (C2802r0) obj;
        return C15526s.m79938b(this.f13460a, c2802r0.f13460a) && C15526s.m79938b(this.f13461b, c2802r0.f13461b);
    }

    public int hashCode() {
        return (this.f13460a.hashCode() * 31) + this.f13461b.hashCode();
    }

    public String toString() {
        return "QueryDeviceCacheIdentity(mac=" + this.f13460a + ", channel=" + this.f13461b + ")";
    }
}
