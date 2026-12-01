package p609rj;

import java.util.Comparator;

/* JADX INFO: renamed from: rj.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C18150a<T> implements Comparable<C18150a<T>>, Comparator<C18150a<T>> {

    /* JADX INFO: renamed from: c */
    public int f93246c;

    /* JADX INFO: renamed from: a */
    public String f93244a = "";

    /* JADX INFO: renamed from: b */
    public String f93245b = "";

    /* JADX INFO: renamed from: d */
    public Class<?> f93247d = C18150a.class;

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(C18150a<T> c18150a, C18150a<T> c18150a2) {
        if (c18150a2 == null || c18150a == null) {
            return 0;
        }
        return c18150a.f93246c - c18150a2.f93246c;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C18150a<T> c18150a) {
        if ((c18150a != null ? c18150a.f93244a : null) == null) {
            return 0;
        }
        return this.f93246c - c18150a.f93246c;
    }

    /* JADX INFO: renamed from: c */
    public final String m88461c() {
        return this.f93245b;
    }

    /* JADX INFO: renamed from: d */
    public final int m88462d() {
        return this.f93246c;
    }

    /* JADX INFO: renamed from: e */
    public final Class<?> m88463e() {
        return this.f93247d;
    }

    /* JADX INFO: renamed from: f */
    public final void m88464f(String str) {
        str.getClass();
        this.f93245b = str;
    }
}
