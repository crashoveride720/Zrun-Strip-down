package p627sp;

import java.util.GregorianCalendar;

/* JADX INFO: renamed from: sp.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C18546t {

    /* JADX INFO: renamed from: a */
    public static final byte[] f94343a = new byte[0];

    /* JADX INFO: renamed from: a */
    public static final long m89921a(int i10, int i11, int i12, int i13, int i14, int i15) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(i10, i11 - 1, i12, i13, i14, i15);
        return gregorianCalendar.getTime().getTime();
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m89922b() {
        return f94343a;
    }
}
