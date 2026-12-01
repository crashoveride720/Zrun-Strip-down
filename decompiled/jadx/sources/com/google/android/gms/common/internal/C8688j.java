package com.google.android.gms.common.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C8688j {

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final List f42332a;

        /* JADX INFO: renamed from: b */
        public final Object f42333b;

        public /* synthetic */ a(Object obj, byte[] bArr) {
            C8690k.m45797i(obj);
            this.f42333b = obj;
            this.f42332a = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public a m45788a(String str, Object obj) {
            C8690k.m45797i(str);
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(length + 1 + strValueOf.length());
            sb2.append(str);
            sb2.append("=");
            sb2.append(strValueOf);
            this.f42332a.add(sb2.toString());
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f42333b.getClass().getSimpleName());
            sb2.append('{');
            List list = this.f42332a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) list.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45785a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m45786b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static a m45787c(Object obj) {
        return new a(obj, null);
    }
}
