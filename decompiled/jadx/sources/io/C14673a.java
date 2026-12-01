package io;

import p377ho.C14403a;
import ro.AbstractC18202c;
import so.C18526a;

/* JADX INFO: renamed from: io.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14673a extends C14403a {

    /* JADX INFO: renamed from: io.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f80217a = new a();

        /* JADX INFO: renamed from: b */
        public static final Integer f80218b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f80218b = num2;
        }
    }

    @Override // p354go.C14072a
    /* JADX INFO: renamed from: b */
    public AbstractC18202c mo74040b() {
        return m76315c(34) ? new C18526a() : super.mo74040b();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m76315c(int i10) {
        Integer num = a.f80218b;
        return num == null || num.intValue() >= i10;
    }
}
