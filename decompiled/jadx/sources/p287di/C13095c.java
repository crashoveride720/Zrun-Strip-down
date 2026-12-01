package p287di;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17684s;

/* JADX INFO: renamed from: di.c */
/* JADX INFO: loaded from: classes4.dex */
public class C13095c {

    /* JADX INFO: renamed from: a */
    public C17683r f73765a;

    /* JADX INFO: renamed from: b */
    public C13113u f73766b;

    /* JADX INFO: renamed from: c */
    public final int f73767c = 2;

    public C13095c(C17683r c17683r, C13113u c13113u) {
        this.f73765a = c17683r;
        this.f73766b = c13113u;
    }

    /* JADX INFO: renamed from: e */
    public static List<C17685t> m70434e(List<C17685t> list, C13113u c13113u) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C17685t> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c13113u.m70483f(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public EnumC17666a m70435a() {
        return this.f73765a.m86255b();
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m70436b() {
        return this.f73766b.m70479b(null, 2);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m70437c() {
        return this.f73765a.m86256c();
    }

    /* JADX INFO: renamed from: d */
    public Map<EnumC17684s, Object> m70438d() {
        return this.f73765a.m86257d();
    }

    public String toString() {
        return this.f73765a.m86259f();
    }
}
