package p509o7;

import java.util.List;
import p572q7.C17632q;

/* JADX INFO: renamed from: o7.d */
/* JADX INFO: loaded from: classes.dex */
public class C16696d {

    /* JADX INFO: renamed from: a */
    public final List<C17632q> f86664a;

    /* JADX INFO: renamed from: b */
    public final char f86665b;

    /* JADX INFO: renamed from: c */
    public final double f86666c;

    /* JADX INFO: renamed from: d */
    public final double f86667d;

    /* JADX INFO: renamed from: e */
    public final String f86668e;

    /* JADX INFO: renamed from: f */
    public final String f86669f;

    public C16696d(List<C17632q> list, char c10, double d10, double d11, String str, String str2) {
        this.f86664a = list;
        this.f86665b = c10;
        this.f86666c = d10;
        this.f86667d = d11;
        this.f86668e = str;
        this.f86669f = str2;
    }

    /* JADX INFO: renamed from: c */
    public static int m83557c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public List<C17632q> m83558a() {
        return this.f86664a;
    }

    /* JADX INFO: renamed from: b */
    public double m83559b() {
        return this.f86667d;
    }

    public int hashCode() {
        return m83557c(this.f86665b, this.f86669f, this.f86668e);
    }
}
