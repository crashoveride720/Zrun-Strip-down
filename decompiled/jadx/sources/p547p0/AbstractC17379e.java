package p547p0;

import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: p0.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC17379e implements Comparable<AbstractC17379e> {

    /* JADX INFO: renamed from: a */
    public static final AbstractC17379e f88765a = m84976c(1, 0, 0, "");

    /* JADX INFO: renamed from: b */
    public static final AbstractC17379e f88766b = m84976c(1, 1, 0, "");

    /* JADX INFO: renamed from: c */
    public static final AbstractC17379e f88767c = m84976c(1, 2, 0, "");

    /* JADX INFO: renamed from: d */
    public static final AbstractC17379e f88768d = m84976c(1, 3, 0, "");

    /* JADX INFO: renamed from: e */
    public static final AbstractC17379e f88769e = m84976c(1, 4, 0, "");

    /* JADX INFO: renamed from: f */
    public static final Pattern f88770f = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\-(.+))?");

    /* JADX INFO: renamed from: c */
    public static AbstractC17379e m84976c(int i10, int i11, int i12, String str) {
        return new C17375a(i10, i11, i12, str);
    }

    /* JADX INFO: renamed from: d */
    public static BigInteger m84977d(AbstractC17379e abstractC17379e) {
        return BigInteger.valueOf(abstractC17379e.mo84962f()).shiftLeft(32).or(BigInteger.valueOf(abstractC17379e.mo84963g())).shiftLeft(32).or(BigInteger.valueOf(abstractC17379e.mo84964h()));
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC17379e m84978l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f88770f.matcher(str);
        if (matcher.matches()) {
            return m84976c(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)), matcher.group(4) != null ? matcher.group(4) : "");
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int m84979a(int i10, int i11) {
        return mo84962f() == i10 ? Integer.compare(mo84963g(), i11) : Integer.compare(mo84962f(), i10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC17379e abstractC17379e) {
        return m84977d(this).compareTo(m84977d(abstractC17379e));
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo84961e();

    public final boolean equals(Object obj) {
        if (!(obj instanceof AbstractC17379e)) {
            return false;
        }
        AbstractC17379e abstractC17379e = (AbstractC17379e) obj;
        return Integer.valueOf(mo84962f()).equals(Integer.valueOf(abstractC17379e.mo84962f())) && Integer.valueOf(mo84963g()).equals(Integer.valueOf(abstractC17379e.mo84963g())) && Integer.valueOf(mo84964h()).equals(Integer.valueOf(abstractC17379e.mo84964h()));
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo84962f();

    /* JADX INFO: renamed from: g */
    public abstract int mo84963g();

    /* JADX INFO: renamed from: h */
    public abstract int mo84964h();

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(mo84962f()), Integer.valueOf(mo84963g()), Integer.valueOf(mo84964h()));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(mo84962f() + "." + mo84963g() + "." + mo84964h());
        if (!TextUtils.isEmpty(mo84961e())) {
            sb2.append("-" + mo84961e());
        }
        return sb2.toString();
    }
}
