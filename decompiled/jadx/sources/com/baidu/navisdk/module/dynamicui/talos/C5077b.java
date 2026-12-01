package com.baidu.navisdk.module.dynamicui.talos;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.talos.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5077b {

    /* JADX INFO: renamed from: e */
    public static final a f24524e = new a(null);

    /* JADX INFO: renamed from: a */
    private String f24525a;

    /* JADX INFO: renamed from: b */
    private String f24526b;

    /* JADX INFO: renamed from: c */
    private String f24527c;

    /* JADX INFO: renamed from: d */
    private String f24528d;

    public /* synthetic */ C5077b(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    /* JADX INFO: renamed from: a */
    public final String m23362a() {
        return this.f24526b;
    }

    /* JADX INFO: renamed from: b */
    public final String m23364b() {
        return this.f24525a;
    }

    /* JADX INFO: renamed from: c */
    public final void m23366c(String str) {
        this.f24526b = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m23367d(String str) {
        this.f24525a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5077b)) {
            return false;
        }
        C5077b c5077b = (C5077b) obj;
        return C15526s.m79938b(this.f24525a, c5077b.f24525a) && C15526s.m79938b(this.f24526b, c5077b.f24526b) && C15526s.m79938b(this.f24527c, c5077b.f24527c) && C15526s.m79938b(this.f24528d, c5077b.f24528d);
    }

    public int hashCode() {
        String str = this.f24525a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f24526b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f24527c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f24528d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "BRuleTalosDialogModel(packageName=" + this.f24525a + ", moduleName=" + this.f24526b + ", miniVersion=" + this.f24527c + ", initParams=" + this.f24528d + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.talos.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5077b m23368a(String str) {
            C5077b c5077b = new C5077b(null, null, null, null, 15, null);
            JSONObject jSONObject = new JSONObject(str);
            c5077b.m23367d(jSONObject.optString("packageName"));
            c5077b.m23366c(jSONObject.optString("moduleName"));
            c5077b.m23365b(jSONObject.optString("miniVersion"));
            c5077b.m23363a(jSONObject.optString("initParams"));
            return c5077b;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m23363a(String str) {
        this.f24528d = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m23365b(String str) {
        this.f24527c = str;
    }

    public C5077b(String str, String str2, String str3, String str4) {
        this.f24525a = str;
        this.f24526b = str2;
        this.f24527c = str3;
        this.f24528d = str4;
    }

    public C5077b() {
        this(null, null, null, null, 15, null);
    }
}
