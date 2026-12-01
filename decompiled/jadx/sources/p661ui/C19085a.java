package p661ui;

import java.util.Locale;

/* JADX INFO: renamed from: ui.a */
/* JADX INFO: loaded from: classes2.dex */
public class C19085a {
    /* JADX INFO: renamed from: a */
    public static Locale m92505a(int i10) {
        switch (i10) {
            case 1:
                return Locale.TRADITIONAL_CHINESE;
            case 2:
                return Locale.ENGLISH;
            case 3:
                return Locale.KOREA;
            case 4:
                return Locale.GERMANY;
            case 5:
                return Locale.FRANCE;
            case 6:
                return Locale.JAPAN;
            case 7:
                return new Locale("vi");
            case 8:
                return new Locale("es", "ES");
            default:
                return Locale.CHINESE;
        }
    }
}
