package zm;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/* JADX INFO: renamed from: zm.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C21343g {

    /* JADX INFO: renamed from: a */
    public static final C21343g f103332a = new C21343g();

    /* JADX INFO: renamed from: a */
    public static final C21337d.a m99472a(LocalDate localDate, LocalDate localDate2, int i10, int i11) {
        localDate.getClass();
        if (localDate2 == null) {
            return C21337d.a.DEFAULT;
        }
        if (i10 <= 0 || i11 <= 0 || i10 >= i11) {
            return C21337d.a.DEFAULT;
        }
        long j10 = i11;
        long jBetween = ((ChronoUnit.DAYS.between(localDate2.minusDays(i10 - 1), localDate) % j10) + j10) % j10;
        long j11 = i11 - 14;
        long j12 = i10;
        long jMax = Math.max(j12, j11 - ((long) 5));
        long j13 = ((long) 4) + j11;
        if (jBetween < j12) {
            return C21337d.a.MENSTRUAL_PERIOD;
        }
        if (jBetween == j11) {
            return C21337d.a.OVULATION_DATE;
        }
        return (jMax > jBetween || jBetween > j13) ? C21337d.a.SAFE_PERIOD : C21337d.a.OVULATION_PERIOD;
    }
}
