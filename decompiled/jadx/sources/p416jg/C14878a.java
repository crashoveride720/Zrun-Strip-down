package p416jg;

/* JADX INFO: renamed from: jg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C14878a<T> extends AbstractC14889l<T> {

    /* JADX INFO: renamed from: a */
    public static final C14878a<Object> f81037a = new C14878a<>();

    /* JADX INFO: renamed from: d */
    public static <T> AbstractC14889l<T> m77240d() {
        return f81037a;
    }

    @Override // p416jg.AbstractC14889l
    /* JADX INFO: renamed from: b */
    public boolean mo77241b() {
        return false;
    }

    @Override // p416jg.AbstractC14889l
    /* JADX INFO: renamed from: c */
    public T mo77242c(T t10) {
        return (T) C14892o.m77295m(t10, "use Optional.orNull() instead of Optional.or(null)");
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
