package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.io.IOException;
import java.nio.ByteBuffer;
import p320f2.C13493h;
import p320f2.C13495j;
import p343g2.C13814b;
import p566q1.C17547q;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.emoji2.text.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0921f {

    /* JADX INFO: renamed from: a */
    public final C13814b f4078a;

    /* JADX INFO: renamed from: b */
    public final char[] f4079b;

    /* JADX INFO: renamed from: c */
    public final a f4080c = new a(1024);

    /* JADX INFO: renamed from: d */
    public final Typeface f4081d;

    public C0921f(Typeface typeface, C13814b c13814b) {
        this.f4081d = typeface;
        this.f4078a = c13814b;
        this.f4079b = new char[c13814b.m73306k() * 2];
        m4734a(c13814b);
    }

    /* JADX INFO: renamed from: b */
    public static C0921f m4733b(Typeface typeface, ByteBuffer byteBuffer) throws IOException {
        try {
            C17547q.m85597a("EmojiCompat.MetadataRepo.create");
            return new C0921f(typeface, C13493h.m72191b(byteBuffer));
        } finally {
            C17547q.m85598b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4734a(C13814b c13814b) {
        int iM73306k = c13814b.m73306k();
        for (int i10 = 0; i10 < iM73306k; i10++) {
            C13495j c13495j = new C13495j(this, i10);
            Character.toChars(c13495j.m72215f(), this.f4079b, i10 * 2);
            m4740h(c13495j);
        }
    }

    /* JADX INFO: renamed from: c */
    public char[] m4735c() {
        return this.f4079b;
    }

    /* JADX INFO: renamed from: d */
    public C13814b m4736d() {
        return this.f4078a;
    }

    /* JADX INFO: renamed from: e */
    public int m4737e() {
        return this.f4078a.m73307l();
    }

    /* JADX INFO: renamed from: f */
    public a m4738f() {
        return this.f4080c;
    }

    /* JADX INFO: renamed from: g */
    public Typeface m4739g() {
        return this.f4081d;
    }

    /* JADX INFO: renamed from: h */
    public void m4740h(C13495j c13495j) {
        C18595i.m90008h(c13495j, "emoji metadata cannot be null");
        C18595i.m90002b(c13495j.m72212c() > 0, "invalid metadata codepoint length");
        this.f4080c.m4743c(c13495j, 0, c13495j.m72212c() - 1);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final SparseArray<a> f4082a;

        /* JADX INFO: renamed from: b */
        public C13495j f4083b;

        public a(int i10) {
            this.f4082a = new SparseArray<>(i10);
        }

        /* JADX INFO: renamed from: a */
        public a m4741a(int i10) {
            SparseArray<a> sparseArray = this.f4082a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        /* JADX INFO: renamed from: b */
        public final C13495j m4742b() {
            return this.f4083b;
        }

        /* JADX INFO: renamed from: c */
        public void m4743c(C13495j c13495j, int i10, int i11) {
            a aVarM4741a = m4741a(c13495j.m72211b(i10));
            if (aVarM4741a == null) {
                aVarM4741a = new a();
                this.f4082a.put(c13495j.m72211b(i10), aVarM4741a);
            }
            if (i11 > i10) {
                aVarM4741a.m4743c(c13495j, i10 + 1, i11);
            } else {
                aVarM4741a.f4083b = c13495j;
            }
        }

        public a() {
            this(1);
        }
    }
}
