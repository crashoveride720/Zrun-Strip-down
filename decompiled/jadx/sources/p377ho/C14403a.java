package p377ho;

import java.lang.reflect.InvocationTargetException;
import p354go.C14072a;

/* JADX INFO: renamed from: ho.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14403a extends C14072a {

    /* JADX INFO: renamed from: ho.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f79198a = new a();

        /* JADX INFO: renamed from: b */
        public static final Integer f79199b;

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
            f79199b = num2;
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m75263c(int i10) {
        Integer num = a.f79199b;
        return num == null || num.intValue() >= i10;
    }

    @Override // p354go.C14072a
    /* JADX INFO: renamed from: a */
    public void mo74039a(Throwable th2, Throwable th3) throws IllegalAccessException, InvocationTargetException {
        th2.getClass();
        th3.getClass();
        if (m75263c(19)) {
            th2.addSuppressed(th3);
        } else {
            super.mo74039a(th2, th3);
        }
    }
}
