package p399ip;

import java.util.List;

/* JADX INFO: renamed from: ip.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14676c extends C14684k {

    /* JADX INFO: renamed from: a */
    public final List<String> f80219a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C14676c(List<String> list, String str) {
        String str2;
        list.getClass();
        str.getClass();
        if (list.size() == 1) {
            str2 = "Field '" + list.get(0) + "' is required for type with serial name '" + str + "', but it was missing";
        } else {
            str2 = "Fields " + list + " are required for type with serial name '" + str + "', but they were missing";
        }
        this(list, str2, null);
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m76316a() {
        return this.f80219a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14676c(List<String> list, String str, Throwable th2) {
        super(str, th2);
        list.getClass();
        this.f80219a = list;
    }
}
