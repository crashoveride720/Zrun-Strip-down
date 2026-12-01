package p048cb;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.Serializable;
import java.util.Calendar;

/* JADX INFO: renamed from: cb.b */
/* JADX INFO: loaded from: classes3.dex */
public class C2161b implements Serializable {

    /* JADX INFO: renamed from: a */
    public int f9815a;

    /* JADX INFO: renamed from: b */
    public int f9816b;

    /* JADX INFO: renamed from: c */
    public int f9817c;

    /* JADX INFO: renamed from: d */
    public static C2161b m9191d() {
        return m9193i(Calendar.getInstance());
    }

    /* JADX INFO: renamed from: h */
    public static C2161b m9192h(int i10, int i11, int i12) {
        C2161b c2161b = new C2161b();
        c2161b.m9197e(i10);
        c2161b.m9198f(i11);
        c2161b.m9199g(i12);
        return c2161b;
    }

    /* JADX INFO: renamed from: i */
    public static C2161b m9193i(Calendar calendar) {
        return m9192h(calendar.get(11), calendar.get(12), calendar.get(13));
    }

    /* JADX INFO: renamed from: a */
    public int m9194a() {
        return this.f9815a;
    }

    /* JADX INFO: renamed from: b */
    public int m9195b() {
        return this.f9816b;
    }

    /* JADX INFO: renamed from: c */
    public int m9196c() {
        return this.f9817c;
    }

    /* JADX INFO: renamed from: e */
    public void m9197e(int i10) {
        this.f9815a = i10;
    }

    /* JADX INFO: renamed from: f */
    public void m9198f(int i10) {
        this.f9816b = i10;
    }

    /* JADX INFO: renamed from: g */
    public void m9199g(int i10) {
        this.f9817c = i10;
    }

    /* JADX INFO: renamed from: j */
    public long m9200j() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, this.f9815a);
        calendar.set(12, this.f9816b);
        calendar.set(13, this.f9817c);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public String toString() {
        return this.f9815a + SystemInfoUtil.COLON + this.f9816b + SystemInfoUtil.COLON + this.f9817c;
    }
}
