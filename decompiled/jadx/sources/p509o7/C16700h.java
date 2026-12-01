package p509o7;

/* JADX INFO: renamed from: o7.h */
/* JADX INFO: loaded from: classes.dex */
public class C16700h {

    /* JADX INFO: renamed from: a */
    public final String f86675a;

    /* JADX INFO: renamed from: b */
    public final float f86676b;

    /* JADX INFO: renamed from: c */
    public final float f86677c;

    public C16700h(String str, float f10, float f11) {
        this.f86675a = str;
        this.f86677c = f11;
        this.f86676b = f10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m83573a(String str) {
        if (this.f86675a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f86675a.endsWith("\r")) {
            String str2 = this.f86675a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
