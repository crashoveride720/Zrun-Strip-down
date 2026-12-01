package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2782h0 {

    /* JADX INFO: renamed from: a */
    public final String f13380a;

    /* JADX INFO: renamed from: b */
    public final String f13381b;

    /* JADX INFO: renamed from: c */
    public final String f13382c;

    /* JADX INFO: renamed from: d */
    public final String f13383d;

    /* JADX INFO: renamed from: e */
    public final String f13384e;

    public C2782h0(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.f13380a = str;
        this.f13381b = str2;
        this.f13382c = str3;
        this.f13383d = str4;
        this.f13384e = str5;
    }

    /* JADX INFO: renamed from: a */
    public final String m12255a() {
        return this.f13381b;
    }

    /* JADX INFO: renamed from: b */
    public final String m12256b() {
        return this.f13380a;
    }

    /* JADX INFO: renamed from: c */
    public final String m12257c() {
        return this.f13383d;
    }

    /* JADX INFO: renamed from: d */
    public final String m12258d() {
        return this.f13384e;
    }

    /* JADX INFO: renamed from: e */
    public final String m12259e() {
        return this.f13382c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2782h0)) {
            return false;
        }
        C2782h0 c2782h0 = (C2782h0) obj;
        return C15526s.m79938b(this.f13380a, c2782h0.f13380a) && C15526s.m79938b(this.f13381b, c2782h0.f13381b) && C15526s.m79938b(this.f13382c, c2782h0.f13382c) && C15526s.m79938b(this.f13383d, c2782h0.f13383d) && C15526s.m79938b(this.f13384e, c2782h0.f13384e);
    }

    public int hashCode() {
        return (((((((this.f13380a.hashCode() * 31) + this.f13381b.hashCode()) * 31) + this.f13382c.hashCode()) * 31) + this.f13383d.hashCode()) * 31) + this.f13384e.hashCode();
    }

    public String toString() {
        return "OssUploadConfig(dir=" + this.f13380a + ", accessKeyId=" + this.f13381b + ", signature=" + this.f13382c + ", host=" + this.f13383d + ", policy=" + this.f13384e + ")";
    }
}
