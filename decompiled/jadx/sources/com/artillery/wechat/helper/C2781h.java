package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2781h {

    /* JADX INFO: renamed from: a */
    public final String f13378a;

    /* JADX INFO: renamed from: b */
    public final String f13379b;

    public /* synthetic */ C2781h(String str, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2781h m12251a(C2781h c2781h, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c2781h.f13378a;
        }
        if ((i10 & 2) != 0) {
            str2 = c2781h.f13379b;
        }
        return c2781h.m12252a(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public final String m12254b() {
        return this.f13379b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2781h)) {
            return false;
        }
        C2781h c2781h = (C2781h) obj;
        return C15526s.m79938b(this.f13378a, c2781h.f13378a) && C15526s.m79938b(this.f13379b, c2781h.f13379b);
    }

    public int hashCode() {
        return (this.f13378a.hashCode() * 31) + this.f13379b.hashCode();
    }

    public String toString() {
        return "ContactProfile(nickName=" + this.f13378a + ", remark=" + this.f13379b + ")";
    }

    public C2781h(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f13378a = str;
        this.f13379b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final C2781h m12252a(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new C2781h(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final String m12253a() {
        return this.f13378a;
    }
}
