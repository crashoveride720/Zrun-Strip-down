package p009a8;

/* JADX INFO: renamed from: a8.g */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0153g {
    AV_LOG_STDERR(-16),
    AV_LOG_QUIET(-8),
    AV_LOG_PANIC(0),
    AV_LOG_FATAL(8),
    AV_LOG_ERROR(16),
    AV_LOG_WARNING(24),
    AV_LOG_INFO(32),
    AV_LOG_VERBOSE(40),
    AV_LOG_DEBUG(48),
    AV_LOG_TRACE(56);


    /* JADX INFO: renamed from: a */
    public final int f636a;

    EnumC0153g(int i10) {
        this.f636a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC0153g m761b(int i10) {
        EnumC0153g enumC0153g = AV_LOG_STDERR;
        if (i10 == enumC0153g.m762c()) {
            return enumC0153g;
        }
        EnumC0153g enumC0153g2 = AV_LOG_QUIET;
        if (i10 == enumC0153g2.m762c()) {
            return enumC0153g2;
        }
        EnumC0153g enumC0153g3 = AV_LOG_PANIC;
        if (i10 == enumC0153g3.m762c()) {
            return enumC0153g3;
        }
        EnumC0153g enumC0153g4 = AV_LOG_FATAL;
        if (i10 == enumC0153g4.m762c()) {
            return enumC0153g4;
        }
        EnumC0153g enumC0153g5 = AV_LOG_ERROR;
        if (i10 == enumC0153g5.m762c()) {
            return enumC0153g5;
        }
        EnumC0153g enumC0153g6 = AV_LOG_WARNING;
        if (i10 == enumC0153g6.m762c()) {
            return enumC0153g6;
        }
        EnumC0153g enumC0153g7 = AV_LOG_INFO;
        if (i10 == enumC0153g7.m762c()) {
            return enumC0153g7;
        }
        EnumC0153g enumC0153g8 = AV_LOG_VERBOSE;
        if (i10 == enumC0153g8.m762c()) {
            return enumC0153g8;
        }
        EnumC0153g enumC0153g9 = AV_LOG_DEBUG;
        return i10 == enumC0153g9.m762c() ? enumC0153g9 : AV_LOG_TRACE;
    }

    /* JADX INFO: renamed from: c */
    public int m762c() {
        return this.f636a;
    }
}
