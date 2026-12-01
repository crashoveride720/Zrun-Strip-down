package p713wo;

import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: wo.d */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC19782d {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);


    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ InterfaceC13781a f98558j = C13782b.m73170a(m94385a());

    /* JADX INFO: renamed from: a */
    public final TimeUnit f98559a;

    EnumC19782d(TimeUnit timeUnit) {
        this.f98559a = timeUnit;
    }

    /* JADX INFO: renamed from: b */
    public final TimeUnit m94386b() {
        return this.f98559a;
    }
}
