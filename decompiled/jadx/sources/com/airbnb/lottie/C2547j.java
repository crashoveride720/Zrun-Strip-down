package com.airbnb.lottie;

import android.graphics.Rect;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p509o7.C16695c;
import p509o7.C16696d;
import p509o7.C16700h;
import p598r7.C18017e;
import p676v7.C19220e;
import p676v7.C19226k;
import p676v7.C19239x;
import p743y0.C20371i;
import p743y0.C20375m;

/* JADX INFO: renamed from: com.airbnb.lottie.j */
/* JADX INFO: loaded from: classes.dex */
public class C2547j {

    /* JADX INFO: renamed from: c */
    public Map<String, List<C18017e>> f12008c;

    /* JADX INFO: renamed from: d */
    public Map<String, C2552l0> f12009d;

    /* JADX INFO: renamed from: e */
    public float f12010e;

    /* JADX INFO: renamed from: f */
    public Map<String, C16695c> f12011f;

    /* JADX INFO: renamed from: g */
    public List<C16700h> f12012g;

    /* JADX INFO: renamed from: h */
    public C20375m<C16696d> f12013h;

    /* JADX INFO: renamed from: i */
    public C20371i<C18017e> f12014i;

    /* JADX INFO: renamed from: j */
    public List<C18017e> f12015j;

    /* JADX INFO: renamed from: k */
    public Rect f12016k;

    /* JADX INFO: renamed from: l */
    public float f12017l;

    /* JADX INFO: renamed from: m */
    public float f12018m;

    /* JADX INFO: renamed from: n */
    public float f12019n;

    /* JADX INFO: renamed from: o */
    public boolean f12020o;

    /* JADX INFO: renamed from: q */
    public int f12022q;

    /* JADX INFO: renamed from: r */
    public int f12023r;

    /* JADX INFO: renamed from: a */
    public final C2570u0 f12006a = new C2570u0();

    /* JADX INFO: renamed from: b */
    public final HashSet<String> f12007b = new HashSet<>();

    /* JADX INFO: renamed from: p */
    public int f12021p = 0;

    /* JADX INFO: renamed from: a */
    public void m10833a(String str) {
        C19220e.m92798c(str);
        this.f12007b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public Rect m10834b() {
        return this.f12016k;
    }

    /* JADX INFO: renamed from: c */
    public C20375m<C16696d> m10835c() {
        return this.f12013h;
    }

    /* JADX INFO: renamed from: d */
    public float m10836d() {
        return (long) ((m10837e() / this.f12019n) * 1000.0f);
    }

    /* JADX INFO: renamed from: e */
    public float m10837e() {
        return this.f12018m - this.f12017l;
    }

    /* JADX INFO: renamed from: f */
    public float m10838f() {
        return this.f12018m;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, C16695c> m10839g() {
        return this.f12011f;
    }

    /* JADX INFO: renamed from: h */
    public float m10840h(float f10) {
        return C19226k.m92837i(this.f12017l, this.f12018m, f10);
    }

    /* JADX INFO: renamed from: i */
    public float m10841i() {
        return this.f12019n;
    }

    /* JADX INFO: renamed from: j */
    public Map<String, C2552l0> m10842j() {
        float fM92871e = C19239x.m92871e();
        if (fM92871e != this.f12010e) {
            for (Map.Entry<String, C2552l0> entry : this.f12009d.entrySet()) {
                this.f12009d.put(entry.getKey(), entry.getValue().m10858a(this.f12010e / fM92871e));
            }
        }
        this.f12010e = fM92871e;
        return this.f12009d;
    }

    /* JADX INFO: renamed from: k */
    public List<C18017e> m10843k() {
        return this.f12015j;
    }

    /* JADX INFO: renamed from: l */
    public C16700h m10844l(String str) {
        int size = this.f12012g.size();
        for (int i10 = 0; i10 < size; i10++) {
            C16700h c16700h = this.f12012g.get(i10);
            if (c16700h.m83573a(str)) {
                return c16700h;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public int m10845m() {
        return this.f12021p;
    }

    /* JADX INFO: renamed from: n */
    public C2570u0 m10846n() {
        return this.f12006a;
    }

    /* JADX INFO: renamed from: o */
    public List<C18017e> m10847o(String str) {
        return this.f12008c.get(str);
    }

    /* JADX INFO: renamed from: p */
    public float m10848p() {
        return this.f12017l;
    }

    /* JADX INFO: renamed from: q */
    public boolean m10849q() {
        return this.f12020o;
    }

    /* JADX INFO: renamed from: r */
    public void m10850r(int i10) {
        this.f12021p += i10;
    }

    /* JADX INFO: renamed from: s */
    public void m10851s(Rect rect, float f10, float f11, float f12, List<C18017e> list, C20371i<C18017e> c20371i, Map<String, List<C18017e>> map, Map<String, C2552l0> map2, float f13, C20375m<C16696d> c20375m, Map<String, C16695c> map3, List<C16700h> list2, int i10, int i11) {
        this.f12016k = rect;
        this.f12017l = f10;
        this.f12018m = f11;
        this.f12019n = f12;
        this.f12015j = list;
        this.f12014i = c20371i;
        this.f12008c = map;
        this.f12009d = map2;
        this.f12010e = f13;
        this.f12013h = c20375m;
        this.f12011f = map3;
        this.f12012g = list2;
        this.f12022q = i10;
        this.f12023r = i11;
    }

    /* JADX INFO: renamed from: t */
    public C18017e m10852t(long j10) {
        return this.f12014i.m96024d(j10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<C18017e> it = this.f12015j.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().m87856z("\t"));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m10853u(boolean z10) {
        this.f12020o = z10;
    }

    /* JADX INFO: renamed from: v */
    public void m10854v(boolean z10) {
        this.f12006a.m10924b(z10);
    }
}
