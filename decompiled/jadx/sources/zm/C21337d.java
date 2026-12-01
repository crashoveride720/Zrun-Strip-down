package zm;

import java.util.Calendar;

/* JADX INFO: renamed from: zm.d */
/* JADX INFO: loaded from: classes5.dex */
public class C21337d {

    /* JADX INFO: renamed from: a */
    public int f103295a;

    /* JADX INFO: renamed from: b */
    public int f103296b;

    /* JADX INFO: renamed from: c */
    public int f103297c;

    /* JADX INFO: renamed from: d */
    public String f103298d;

    /* JADX INFO: renamed from: e */
    public a f103299e;

    /* JADX INFO: renamed from: f */
    public boolean f103300f;

    /* JADX INFO: renamed from: zm.d$a */
    public enum a {
        HEADER,
        MENSTRUAL_PERIOD,
        OVULATION_DATE,
        OVULATION_PERIOD,
        SAFE_PERIOD,
        DEFAULT
    }

    /* JADX INFO: renamed from: a */
    public int m99429a() {
        return this.f103295a;
    }

    /* JADX INFO: renamed from: b */
    public String m99430b() {
        return this.f103298d;
    }

    /* JADX INFO: renamed from: c */
    public int m99431c() {
        return this.f103296b;
    }

    /* JADX INFO: renamed from: d */
    public a m99432d() {
        return this.f103299e;
    }

    /* JADX INFO: renamed from: e */
    public int m99433e() {
        return this.f103297c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m99434f() {
        return this.f103300f;
    }

    /* JADX INFO: renamed from: g */
    public boolean m99435g() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(5) == this.f103295a && calendar.get(2) == this.f103296b && calendar.get(1) == this.f103297c;
    }

    /* JADX INFO: renamed from: h */
    public void m99436h(boolean z10) {
        this.f103300f = z10;
    }

    /* JADX INFO: renamed from: i */
    public void m99437i(int i10) {
        this.f103295a = i10;
    }

    /* JADX INFO: renamed from: j */
    public void m99438j(String str) {
        this.f103298d = str;
    }

    /* JADX INFO: renamed from: k */
    public void m99439k(int i10) {
        this.f103296b = i10;
    }

    /* JADX INFO: renamed from: l */
    public void m99440l(a aVar) {
        this.f103299e = aVar;
    }

    /* JADX INFO: renamed from: m */
    public void m99441m(int i10) {
        this.f103297c = i10;
    }
}
