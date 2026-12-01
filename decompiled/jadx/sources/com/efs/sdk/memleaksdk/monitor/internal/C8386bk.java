package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Serializable;
import kotlin.jvm.internal.C15526s;
import p508o6.C16666h;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bk */
/* JADX INFO: loaded from: classes3.dex */
public final class C8386bk implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final a f40803c = new a(0);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final C8384bi f40804a;

    /* JADX INFO: renamed from: b */
    final b f40805b;

    /* JADX INFO: renamed from: d */
    private final String f40806d;

    /* JADX INFO: renamed from: e */
    private final String f40807e;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bk$b */
    public enum b {
        INSTANCE_FIELD,
        STATIC_FIELD,
        LOCAL,
        ARRAY_ENTRY
    }

    public C8386bk(C8384bi c8384bi, b bVar, String str, String str2) {
        c8384bi.getClass();
        bVar.getClass();
        str.getClass();
        str2.getClass();
        this.f40804a = c8384bi;
        this.f40805b = bVar;
        this.f40806d = str;
        this.f40807e = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m44415a() {
        return C8422ct.m44534a(this.f40806d, '.');
    }

    /* JADX INFO: renamed from: b */
    public final String m44416b() {
        int i10 = C8387bl.f40813a[this.f40805b.ordinal()];
        if (i10 == 1) {
            return "[" + this.f40807e + ']';
        }
        if (i10 == 2 || i10 == 3) {
            return this.f40807e;
        }
        if (i10 == 4) {
            return "<Java Local>";
        }
        C16666h.m83504a();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final String m44417c() {
        int i10 = C8387bl.f40814b[this.f40805b.ordinal()];
        if (i10 == 1) {
            return "[x]";
        }
        if (i10 == 2 || i10 == 3) {
            return this.f40807e;
        }
        if (i10 == 4) {
            return "<Java Local>";
        }
        C16666h.m83504a();
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8386bk)) {
            return false;
        }
        C8386bk c8386bk = (C8386bk) obj;
        return C15526s.m79938b(this.f40804a, c8386bk.f40804a) && C15526s.m79938b(this.f40805b, c8386bk.f40805b) && C15526s.m79938b(this.f40806d, c8386bk.f40806d) && C15526s.m79938b(this.f40807e, c8386bk.f40807e);
    }

    public int hashCode() {
        C8384bi c8384bi = this.f40804a;
        int iHashCode = (c8384bi != null ? c8384bi.hashCode() : 0) * 31;
        b bVar = this.f40805b;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f40806d;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f40807e;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LeakTraceReference(originObject=" + this.f40804a + ", referenceType=" + this.f40805b + ", owningClassName=" + this.f40806d + ", referenceName=" + this.f40807e + ")";
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bk$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }
}
