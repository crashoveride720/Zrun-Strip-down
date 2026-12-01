package com.baidu.navisdk.ugc.eventdetails.model;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6497g {

    /* JADX INFO: renamed from: a */
    private final String f30204a;

    /* JADX INFO: renamed from: b */
    private final String f30205b;

    /* JADX INFO: renamed from: c */
    private final int f30206c;

    /* JADX INFO: renamed from: d */
    private final long f30207d;

    static {
        new a(null);
    }

    public C6497g(String str, String str2, int i10, long j10) {
        str.getClass();
        str2.getClass();
        this.f30204a = str;
        this.f30205b = str2;
        this.f30206c = i10;
        this.f30207d = j10;
    }

    /* JADX INFO: renamed from: a */
    public final String m32008a() {
        return this.f30205b;
    }

    /* JADX INFO: renamed from: b */
    public final String m32009b() {
        return this.f30204a;
    }

    /* JADX INFO: renamed from: c */
    public final long m32010c() {
        return this.f30207d;
    }

    /* JADX INFO: renamed from: d */
    public final int m32011d() {
        return this.f30206c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6497g)) {
            return false;
        }
        C6497g c6497g = (C6497g) obj;
        return C15526s.m79938b(this.f30204a, c6497g.f30204a) && C15526s.m79938b(this.f30205b, c6497g.f30205b) && this.f30206c == c6497g.f30206c && this.f30207d == c6497g.f30207d;
    }

    public int hashCode() {
        return (((((this.f30204a.hashCode() * 31) + this.f30205b.hashCode()) * 31) + Integer.hashCode(this.f30206c)) * 31) + Long.hashCode(this.f30207d);
    }

    public String toString() {
        return "UgcImageAndVideoItemDataModel(thumbnailUrl=" + this.f30204a + ", actualUrl=" + this.f30205b + ", type=" + this.f30206c + ", timeStamp=" + this.f30207d + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.g$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
