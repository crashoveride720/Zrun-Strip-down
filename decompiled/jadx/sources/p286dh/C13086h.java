package p286dh;

import java.nio.charset.StandardCharsets;
import p490n6.C16412h0;
import p580qg.C17671f;

/* JADX INFO: renamed from: dh.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C13086h {

    /* JADX INFO: renamed from: a */
    public final String f73738a;

    /* JADX INFO: renamed from: b */
    public EnumC13090l f73739b;

    /* JADX INFO: renamed from: c */
    public C17671f f73740c;

    /* JADX INFO: renamed from: d */
    public C17671f f73741d;

    /* JADX INFO: renamed from: e */
    public final StringBuilder f73742e;

    /* JADX INFO: renamed from: f */
    public int f73743f;

    /* JADX INFO: renamed from: g */
    public int f73744g;

    /* JADX INFO: renamed from: h */
    public C13089k f73745h;

    /* JADX INFO: renamed from: i */
    public int f73746i;

    public C13086h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & 255);
            if (c10 == '?' && str.charAt(i10) != '?') {
                C16412h0.m82600a("Message contains characters outside ISO-8859-1 encoding.");
                throw null;
            }
            sb2.append(c10);
        }
        this.f73738a = sb2.toString();
        this.f73739b = EnumC13090l.FORCE_NONE;
        this.f73742e = new StringBuilder(str.length());
        this.f73744g = -1;
    }

    /* JADX INFO: renamed from: a */
    public int m70387a() {
        return this.f73742e.length();
    }

    /* JADX INFO: renamed from: b */
    public StringBuilder m70388b() {
        return this.f73742e;
    }

    /* JADX INFO: renamed from: c */
    public char m70389c() {
        return this.f73738a.charAt(this.f73743f);
    }

    /* JADX INFO: renamed from: d */
    public String m70390d() {
        return this.f73738a;
    }

    /* JADX INFO: renamed from: e */
    public int m70391e() {
        return this.f73744g;
    }

    /* JADX INFO: renamed from: f */
    public int m70392f() {
        return m70394h() - this.f73743f;
    }

    /* JADX INFO: renamed from: g */
    public C13089k m70393g() {
        return this.f73745h;
    }

    /* JADX INFO: renamed from: h */
    public final int m70394h() {
        return this.f73738a.length() - this.f73746i;
    }

    /* JADX INFO: renamed from: i */
    public boolean m70395i() {
        return this.f73743f < m70394h();
    }

    /* JADX INFO: renamed from: j */
    public void m70396j() {
        this.f73744g = -1;
    }

    /* JADX INFO: renamed from: k */
    public void m70397k() {
        this.f73745h = null;
    }

    /* JADX INFO: renamed from: l */
    public void m70398l(C17671f c17671f, C17671f c17671f2) {
        this.f73740c = c17671f;
        this.f73741d = c17671f2;
    }

    /* JADX INFO: renamed from: m */
    public void m70399m(int i10) {
        this.f73746i = i10;
    }

    /* JADX INFO: renamed from: n */
    public void m70400n(EnumC13090l enumC13090l) {
        this.f73739b = enumC13090l;
    }

    /* JADX INFO: renamed from: o */
    public void m70401o(int i10) {
        this.f73744g = i10;
    }

    /* JADX INFO: renamed from: p */
    public void m70402p() {
        m70403q(m70387a());
    }

    /* JADX INFO: renamed from: q */
    public void m70403q(int i10) {
        C13089k c13089k = this.f73745h;
        if (c13089k == null || i10 > c13089k.m70424a()) {
            this.f73745h = C13089k.m70423l(i10, this.f73739b, this.f73740c, this.f73741d, true);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m70404r(char c10) {
        this.f73742e.append(c10);
    }

    /* JADX INFO: renamed from: s */
    public void m70405s(String str) {
        this.f73742e.append(str);
    }
}
