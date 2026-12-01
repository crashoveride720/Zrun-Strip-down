package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2808u0 {

    /* JADX INFO: renamed from: a */
    public final String f13477a;

    /* JADX INFO: renamed from: b */
    public final String f13478b;

    /* JADX INFO: renamed from: c */
    public final String f13479c;

    public C2808u0(String str, String str2, String str3) {
        this.f13477a = str;
        this.f13478b = str2;
        this.f13479c = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m12441a() {
        return this.f13477a;
    }

    /* JADX INFO: renamed from: b */
    public final String m12442b() {
        return this.f13478b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2808u0)) {
            return false;
        }
        C2808u0 c2808u0 = (C2808u0) obj;
        return C15526s.m79938b(this.f13477a, c2808u0.f13477a) && C15526s.m79938b(this.f13478b, c2808u0.f13478b) && C15526s.m79938b(this.f13479c, c2808u0.f13479c);
    }

    public int hashCode() {
        String str = this.f13477a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f13478b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f13479c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "VoiceDownloadPayload(buffer=" + this.f13477a + ", fileUrl=" + this.f13478b + ", fileName=" + this.f13479c + ")";
    }
}
