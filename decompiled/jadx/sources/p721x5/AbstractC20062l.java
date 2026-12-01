package p721x5;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: x5.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20062l {

    /* JADX INFO: renamed from: c */
    public static final Set<AbstractC20062l> f99553c = new HashSet();

    /* JADX INFO: renamed from: a */
    public final String f99554a;

    /* JADX INFO: renamed from: b */
    public final String f99555b;

    /* JADX INFO: renamed from: x5.l$a */
    public static class a extends AbstractC20062l {
        public a(String str, String str2) {
            super(str, str2);
        }
    }

    /* JADX INFO: renamed from: x5.l$b */
    public static class b extends AbstractC20062l {
        public b(String str, String str2) {
            super(str, str2);
        }
    }

    public AbstractC20062l(String str, String str2) {
        this.f99554a = str;
        this.f99555b = str2;
        f99553c.add(this);
    }
}
