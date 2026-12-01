package p760yi;

import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: yi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C20687a {

    /* JADX INFO: renamed from: b */
    public static C20687a f101594b;

    /* JADX INFO: renamed from: a */
    public List<LocalMedia> f101595a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public static C20687a m97279b() {
        if (f101594b == null) {
            synchronized (C20687a.class) {
                try {
                    if (f101594b == null) {
                        f101594b = new C20687a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f101594b;
    }

    /* JADX INFO: renamed from: a */
    public void m97280a() {
        this.f101595a.clear();
    }

    /* JADX INFO: renamed from: c */
    public List<LocalMedia> m97281c() {
        return this.f101595a;
    }

    /* JADX INFO: renamed from: d */
    public void m97282d(List<LocalMedia> list) {
        this.f101595a = list;
    }
}
