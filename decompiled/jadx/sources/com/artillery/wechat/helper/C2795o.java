package com.artillery.wechat.helper;

import java.util.Map;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2795o {

    /* JADX INFO: renamed from: a */
    public final String f13442a;

    /* JADX INFO: renamed from: b */
    public final Map f13443b;

    public C2795o(String str, Map map) {
        str.getClass();
        map.getClass();
        this.f13442a = str;
        this.f13443b = map;
    }

    /* JADX INFO: renamed from: a */
    public final Map m12351a() {
        return this.f13443b;
    }

    /* JADX INFO: renamed from: b */
    public final String m12352b() {
        return this.f13442a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2795o)) {
            return false;
        }
        C2795o c2795o = (C2795o) obj;
        return C15526s.m79938b(this.f13442a, c2795o.f13442a) && C15526s.m79938b(this.f13443b, c2795o.f13443b);
    }

    public int hashCode() {
        return (this.f13442a.hashCode() * 31) + this.f13443b.hashCode();
    }

    public String toString() {
        return "GroupMemberNames(roomName=" + this.f13442a + ", members=" + this.f13443b + ")";
    }
}
