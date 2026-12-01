package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p570q5.InterfaceC17597b;
import p748y5.AbstractC20542j;
import p748y5.AbstractC20551s;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC17597b<AbstractC20551s> {

    /* JADX INFO: renamed from: a */
    public static final String f5982a = AbstractC20542j.m96938f("WrkMgrInitializer");

    @Override // p570q5.InterfaceC17597b
    /* JADX INFO: renamed from: a */
    public List<Class<? extends InterfaceC17597b<?>>> mo4647a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p570q5.InterfaceC17597b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC20551s mo4648b(Context context) {
        AbstractC20542j.m96936c().mo96939a(f5982a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        AbstractC20551s.m96954e(context, new C1284a.b().m6831a());
        return AbstractC20551s.m96953d(context);
    }
}
