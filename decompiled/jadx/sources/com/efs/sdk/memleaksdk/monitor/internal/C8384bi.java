package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.p057b.C3582i;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import p508o6.C16666h;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bi */
/* JADX INFO: loaded from: classes3.dex */
public final class C8384bi implements Serializable {

    /* JADX INFO: renamed from: h */
    public static final a f40785h = new a(0);
    private static final long serialVersionUID = -3616216391305196341L;

    /* JADX INFO: renamed from: a */
    public final long f40786a;

    /* JADX INFO: renamed from: b */
    public final String f40787b;

    /* JADX INFO: renamed from: c */
    public final Set<String> f40788c;

    /* JADX INFO: renamed from: d */
    final b f40789d;

    /* JADX INFO: renamed from: e */
    public String f40790e;

    /* JADX INFO: renamed from: f */
    public final Integer f40791f;

    /* JADX INFO: renamed from: g */
    public final Integer f40792g;

    /* JADX INFO: renamed from: i */
    private final c f40793i;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bi$b */
    public enum b {
        NOT_LEAKING,
        LEAKING,
        UNKNOWN
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bi$c */
    public enum c {
        CLASS,
        ARRAY,
        INSTANCE
    }

    public C8384bi(long j10, c cVar, String str, Set<String> set, b bVar, String str2, Integer num, Integer num2) {
        cVar.getClass();
        str.getClass();
        set.getClass();
        bVar.getClass();
        str2.getClass();
        this.f40786a = j10;
        this.f40793i = cVar;
        this.f40787b = str;
        this.f40788c = set;
        this.f40789d = bVar;
        this.f40790e = str2;
        this.f40791f = num;
        this.f40792g = num2;
    }

    /* JADX INFO: renamed from: a */
    public final String m44411a(String str, String str2, boolean z10, String str3) {
        String str4;
        str.getClass();
        str2.getClass();
        str3.getClass();
        int i10 = C8385bj.f40802a[this.f40789d.ordinal()];
        if (i10 == 1) {
            str4 = "UNKNOWN";
        } else if (i10 == 2) {
            str4 = "NO (" + this.f40790e + ')';
        } else {
            if (i10 != 3) {
                C16666h.m83504a();
                return null;
            }
            str4 = "YES (" + this.f40790e + ')';
        }
        String str5 = "" + str + this.f40787b + ' ' + str3;
        if (z10) {
            str5 = str5 + '\n' + str2 + "Leaking: " + str4;
        }
        Integer num = this.f40791f;
        if (num != null) {
            str5 = str5 + '\n' + str2 + "Retaining " + f40785h.m44414a(num.intValue()) + " in " + this.f40792g + " objects";
        }
        Iterator<String> it = this.f40788c.iterator();
        while (it.hasNext()) {
            str5 = str5 + '\n' + str2 + it.next();
        }
        return str5;
    }

    /* JADX INFO: renamed from: b */
    public final String m44413b() {
        String strName = this.f40793i.name();
        Locale locale = Locale.US;
        locale.getClass();
        if (strName == null) {
            C3582i.m15514a("null cannot be cast to non-null type java.lang.String");
            return null;
        }
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        return lowerCase;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8384bi)) {
            return false;
        }
        C8384bi c8384bi = (C8384bi) obj;
        return this.f40786a == c8384bi.f40786a && C15526s.m79938b(this.f40793i, c8384bi.f40793i) && C15526s.m79938b(this.f40787b, c8384bi.f40787b) && C15526s.m79938b(this.f40788c, c8384bi.f40788c) && C15526s.m79938b(this.f40789d, c8384bi.f40789d) && C15526s.m79938b(this.f40790e, c8384bi.f40790e) && C15526s.m79938b(this.f40791f, c8384bi.f40791f) && C15526s.m79938b(this.f40792g, c8384bi.f40792g);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f40786a) * 31;
        c cVar = this.f40793i;
        int iHashCode2 = (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31;
        String str = this.f40787b;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Set<String> set = this.f40788c;
        int iHashCode4 = (iHashCode3 + (set != null ? set.hashCode() : 0)) * 31;
        b bVar = this.f40789d;
        int iHashCode5 = (iHashCode4 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str2 = this.f40790e;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.f40791f;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.f40792g;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return m44409a(this, "", "\u200b  ", true, null, 8);
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bi$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final String m44414a(long j10) {
            if (j10 < 1000) {
                return j10 + " B";
            }
            double d10 = j10;
            double d11 = 1000;
            int iLog = (int) (Math.log(d10) / Math.log(d11));
            char cCharAt = "kMGTPE".charAt(iLog - 1);
            C15518n0 c15518n0 = C15518n0.f83341a;
            return String.format("%.1f %sB", Arrays.copyOf(new Object[]{Double.valueOf(d10 / Math.pow(d11, iLog)), Character.valueOf(cCharAt)}, 2));
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m44410a() {
        return C8422ct.m44534a(this.f40787b, '.');
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m44409a(C8384bi c8384bi, String str, String str2, boolean z10, String str3, int i10) {
        if ((i10 & 8) != 0) {
            str3 = c8384bi.m44413b();
        }
        return c8384bi.m44411a(str, str2, z10, str3);
    }

    /* JADX INFO: renamed from: a */
    public final void m44412a(String str) {
        str.getClass();
        this.f40790e = str;
    }
}
