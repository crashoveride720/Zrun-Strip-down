package p306ef;

/* JADX INFO: renamed from: ef.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C13342c extends IllegalStateException {
    public C13342c(String str, Throwable th2) {
        super(str, th2);
    }

    /* JADX INFO: renamed from: a */
    public static IllegalStateException m71752a(AbstractC13350i<?> abstractC13350i) {
        String strConcat;
        if (!abstractC13350i.mo71764l()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excMo71761i = abstractC13350i.mo71761i();
        if (excMo71761i != null) {
            strConcat = "failure";
        } else if (abstractC13350i.mo71765m()) {
            strConcat = "result ".concat(String.valueOf(abstractC13350i.mo71762j()));
        } else {
            strConcat = abstractC13350i.mo71763k() ? "cancellation" : "unknown issue";
        }
        return new C13342c("Complete with: ".concat(strConcat), excMo71761i);
    }
}
