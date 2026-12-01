package p275d5;

import android.adservices.topics.GetTopicsRequest;
import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: d5.l */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi", "ClassVerificationFailure"})
public final class C13007l extends C13015t {
    /* JADX WARN: Illegal instructions before constructor call */
    public C13007l(Context context) {
        context.getClass();
        Object systemService = context.getSystemService((Class<Object>) C13000e.m70137a());
        systemService.getClass();
        super(C13001f.m70138a(systemService));
    }

    @Override // p275d5.C13015t
    /* JADX INFO: renamed from: c */
    public GetTopicsRequest mo70143c(C12996a c12996a) {
        c12996a.getClass();
        GetTopicsRequest getTopicsRequestBuild = C13003h.m70139a().setAdsSdkName(c12996a.m70126a()).setShouldRecordObservation(c12996a.m70127b()).build();
        getTopicsRequestBuild.getClass();
        return getTopicsRequestBuild;
    }
}
