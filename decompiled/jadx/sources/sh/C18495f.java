package sh;

import p581qh.C17698j;
import p581qh.EnumC17694f;
import p581qh.EnumC17696h;

/* JADX INFO: renamed from: sh.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C18495f {

    /* JADX INFO: renamed from: a */
    public EnumC17696h f94204a;

    /* JADX INFO: renamed from: b */
    public EnumC17694f f94205b;

    /* JADX INFO: renamed from: c */
    public C17698j f94206c;

    /* JADX INFO: renamed from: d */
    public int f94207d = -1;

    /* JADX INFO: renamed from: e */
    public C18491b f94208e;

    /* JADX INFO: renamed from: b */
    public static boolean m89748b(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    /* JADX INFO: renamed from: a */
    public C18491b m89749a() {
        return this.f94208e;
    }

    /* JADX INFO: renamed from: c */
    public void m89750c(EnumC17694f enumC17694f) {
        this.f94205b = enumC17694f;
    }

    /* JADX INFO: renamed from: d */
    public void m89751d(int i10) {
        this.f94207d = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m89752e(C18491b c18491b) {
        this.f94208e = c18491b;
    }

    /* JADX INFO: renamed from: f */
    public void m89753f(EnumC17696h enumC17696h) {
        this.f94204a = enumC17696h;
    }

    /* JADX INFO: renamed from: g */
    public void m89754g(C17698j c17698j) {
        this.f94206c = c17698j;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n mode: ");
        sb2.append(this.f94204a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f94205b);
        sb2.append("\n version: ");
        sb2.append(this.f94206c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f94207d);
        if (this.f94208e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f94208e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
