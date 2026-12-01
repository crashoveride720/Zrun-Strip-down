package p416jg;

import com.baidu.p057b.C3582i;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: jg.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C14886i {

    /* JADX INFO: renamed from: jg.i$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f81057a;

        /* JADX INFO: renamed from: b */
        public final a f81058b;

        /* JADX INFO: renamed from: c */
        public a f81059c;

        /* JADX INFO: renamed from: d */
        public boolean f81060d;

        /* JADX INFO: renamed from: e */
        public boolean f81061e;

        /* JADX INFO: renamed from: jg.i$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public String f81062a;

            /* JADX INFO: renamed from: b */
            public Object f81063b;

            /* JADX INFO: renamed from: c */
            public a f81064c;
        }

        public b(String str) {
            a aVar = new a();
            this.f81058b = aVar;
            this.f81059c = aVar;
            this.f81060d = false;
            this.f81061e = false;
            this.f81057a = (String) C14892o.m77294l(str);
        }

        /* JADX INFO: renamed from: d */
        public static boolean m77271d(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof AbstractC14889l) {
                return !((AbstractC14889l) obj).mo77241b();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* JADX INFO: renamed from: a */
        public final a m77272a() {
            a aVar = new a();
            this.f81059c.f81064c = aVar;
            this.f81059c = aVar;
            return aVar;
        }

        /* JADX INFO: renamed from: b */
        public final b m77273b(Object obj) {
            m77272a().f81063b = obj;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m77274c(Object obj) {
            return m77273b(obj);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002c  */
        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:18:0x0059  */
        public String toString() {
            String str;
            boolean z10 = this.f81060d;
            boolean z11 = this.f81061e;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f81057a);
            sb2.append('{');
            String str2 = "";
            for (a aVar = this.f81058b.f81064c; aVar != null; aVar = aVar.f81064c) {
                Object obj = aVar.f81063b;
                if (obj == null) {
                    if (!z10) {
                        sb2.append(str2);
                        str = aVar.f81062a;
                        if (str != null) {
                            sb2.append(str);
                            sb2.append('=');
                        }
                        if (obj == null && obj.getClass().isArray()) {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        } else {
                            sb2.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z11 || !m77271d(obj)) {
                    sb2.append(str2);
                    str = aVar.f81062a;
                    if (str != null) {
                        sb2.append(str);
                        sb2.append('=');
                    }
                    if (obj == null) {
                        sb2.append(obj);
                    } else {
                        sb2.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m77269a(T t10, T t11) {
        if (t10 != null) {
            return t10;
        }
        if (t11 != null) {
            return t11;
        }
        C3582i.m15514a("Both parameters are null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static b m77270b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
