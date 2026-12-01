package zm;

import com.artillery.ctc.uitls.StringUtils;
import com.zijun.zrun.R;
import java.time.LocalDate;
import java.util.Calendar;
import p789zl.C21275b0;

/* JADX INFO: renamed from: zm.e */
/* JADX INFO: loaded from: classes5.dex */
public class C21339e {

    /* JADX INFO: renamed from: zm.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f103309a;

        static {
            int[] iArr = new int[C21337d.a.values().length];
            f103309a = iArr;
            try {
                iArr[C21337d.a.MENSTRUAL_PERIOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f103309a[C21337d.a.OVULATION_DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f103309a[C21337d.a.OVULATION_PERIOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f103309a[C21337d.a.SAFE_PERIOD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f103309a[C21337d.a.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f103309a[C21337d.a.HEADER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: zm.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f103310a;

        /* JADX INFO: renamed from: b */
        public final int f103311b;

        /* JADX INFO: renamed from: c */
        public final LocalDate f103312c;

        public b(int i10, int i11, LocalDate localDate) {
            this.f103310a = i10;
            this.f103311b = i11;
            this.f103312c = localDate;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m99443a() {
        Calendar calendar = Calendar.getInstance();
        int i10 = a.f103309a[m99444b(calendar.get(1), calendar.get(2), calendar.get(5)).ordinal()];
        if (i10 == 1) {
            return StringUtils.getString(R.string.detail_at_menstrual);
        }
        if (i10 == 2 || i10 == 3) {
            return StringUtils.getString(R.string.detail_at_ovulation);
        }
        return i10 != 4 ? StringUtils.getString(R.string.detail_at_safe) : StringUtils.getString(R.string.detail_at_safe);
    }

    /* JADX INFO: renamed from: b */
    public static C21337d.a m99444b(int i10, int i11, int i12) {
        return m99445c(i10, i11, i12, m99446d());
    }

    /* JADX INFO: renamed from: c */
    public static C21337d.a m99445c(int i10, int i11, int i12, b bVar) {
        return C21343g.m99472a(LocalDate.of(i10, i11 + 1, i12), bVar.f103312c, bVar.f103310a, bVar.f103311b);
    }

    /* JADX INFO: renamed from: d */
    public static b m99446d() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        return new b(c21275b0.m99171i("shared_mens_length", 5), c21275b0.m99171i("shared_mens_cycle_length", 28), m99447e(c21275b0.m99171i("shared_mens_last_end_date_y", 0), c21275b0.m99171i("shared_mens_last_end_date_m", 0), c21275b0.m99171i("shared_mens_last_end_date_d", 0)));
    }

    /* JADX INFO: renamed from: e */
    public static LocalDate m99447e(int i10, int i11, int i12) {
        if (i10 > 0 && i11 >= 1 && i11 <= 12 && i12 >= 1 && i12 <= 31) {
            try {
                return LocalDate.of(i10, i11, i12);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
