package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.C8623a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.o */
/* JADX INFO: loaded from: classes3.dex */
public class C8698o implements C8623a.d {

    /* JADX INFO: renamed from: b */
    public static final C8698o f42342b = m45814a().m45816a();

    /* JADX INFO: renamed from: a */
    public final String f42343a;

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f42344a;

        public /* synthetic */ a(C8704r c8704r) {
        }

        /* JADX INFO: renamed from: a */
        public C8698o m45816a() {
            return new C8698o(this.f42344a, null);
        }
    }

    public /* synthetic */ C8698o(String str, C8706s c8706s) {
        this.f42343a = str;
    }

    /* JADX INFO: renamed from: a */
    public static a m45814a() {
        return new a(null);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m45815b() {
        Bundle bundle = new Bundle();
        String str = this.f42343a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8698o) {
            return C8688j.m45785a(this.f42343a, ((C8698o) obj).f42343a);
        }
        return false;
    }

    public final int hashCode() {
        return C8688j.m45786b(this.f42343a);
    }
}
