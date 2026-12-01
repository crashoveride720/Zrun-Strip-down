package p789zl;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.C15518n0;
import p490n6.C16412h0;
import p739xn.C20232n;

/* JADX INFO: renamed from: zl.t0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21318t0 {

    /* JADX INFO: renamed from: a */
    public static final C21318t0 f103244a = new C21318t0();

    /* JADX INFO: renamed from: a */
    public final long m99335a(long j10) {
        return j10 - ((long) (TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000));
    }

    /* JADX INFO: renamed from: b */
    public final String m99336b(int i10) {
        if (i10 < 0) {
            C16412h0.m82600a("Minutes cannot be negative");
            return null;
        }
        int i11 = i10 / 60;
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11), Integer.valueOf(i10 % 60)}, 2));
    }

    /* JADX INFO: renamed from: c */
    public final String m99337c(int i10) {
        int iMax = Math.max(0, i10);
        int i11 = iMax / 3600;
        int i12 = (iMax % 3600) / 60;
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(iMax % 60)}, 3));
    }

    /* JADX INFO: renamed from: d */
    public final String m99338d(long j10) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date(j10 * ((long) 1000)));
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: e */
    public final String m99339e(long j10) {
        String str = LocalDateTime.ofInstant(Instant.ofEpochSecond(j10), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("MM/dd HH:mm"));
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: f */
    public final int m99340f() {
        return YearMonth.from(LocalDate.now()).lengthOfMonth();
    }

    /* JADX INFO: renamed from: g */
    public final int m99341g(Date date) {
        date.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.getActualMaximum(5);
    }

    /* JADX INFO: renamed from: h */
    public final Date m99342h(Date date) {
        date.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        time.getClass();
        return time;
    }

    /* JADX INFO: renamed from: i */
    public final String m99343i(long j10) {
        Date date = new Date(j10 * ((long) 1000));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i10 = calendar.get(11);
        int i11 = calendar.get(12);
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}, 2));
    }

    /* JADX INFO: renamed from: j */
    public final Date m99344j(Date date) {
        date.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.setFirstDayOfWeek(2);
        int i10 = calendar.get(7);
        if (i10 == 1) {
            i10 = 8;
        }
        calendar.add(5, -(i10 - 2));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        time.getClass();
        return time;
    }

    /* JADX INFO: renamed from: k */
    public final C20232n<Long, Long> m99345k(int i10, int i11) {
        YearMonth yearMonthOf = YearMonth.of(i10, i11);
        LocalDate localDateAtDay = yearMonthOf.atDay(1);
        LocalDate localDateAtEndOfMonth = yearMonthOf.atEndOfMonth();
        LocalDateTime localDateTimeOf = LocalDateTime.of(localDateAtDay, LocalTime.MIN);
        LocalDateTime localDateTimeOf2 = LocalDateTime.of(localDateAtEndOfMonth, LocalTime.MAX);
        return new C20232n<>(Long.valueOf(localDateTimeOf.toEpochSecond(ZoneOffset.of("+8"))), Long.valueOf(localDateTimeOf2.toEpochSecond(ZoneOffset.of("+8"))));
    }

    /* JADX INFO: renamed from: l */
    public final C20232n<Long, Long> m99346l(Date date) {
        date.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.add(11, -6);
        long j10 = 1000;
        long timeInMillis = calendar.getTimeInMillis() / j10;
        calendar.add(11, 18);
        return new C20232n<>(Long.valueOf(timeInMillis), Long.valueOf(calendar.getTimeInMillis() / j10));
    }

    /* JADX INFO: renamed from: m */
    public final C20232n<Long, Long> m99347m(Date date) {
        date.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long j10 = 1000;
        long timeInMillis = calendar.getTimeInMillis() / j10;
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        return new C20232n<>(Long.valueOf(timeInMillis), Long.valueOf(calendar.getTimeInMillis() / j10));
    }

    /* JADX INFO: renamed from: n */
    public final boolean m99348n(Date date, Date date2) {
        date.getClass();
        date2.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    /* JADX INFO: renamed from: o */
    public final long m99349o() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.add(5, 1);
        return calendar.getTimeInMillis() - jCurrentTimeMillis;
    }
}
