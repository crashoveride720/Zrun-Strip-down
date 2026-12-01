package p416jg;

import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: renamed from: jg.d */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC14881d implements InterfaceC14893p<Character> {

    /* JADX INFO: renamed from: jg.d$a */
    public static abstract class a extends AbstractC14881d {
        @Override // p416jg.InterfaceC14893p
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch2) {
            return super.m77257b(ch2);
        }
    }

    /* JADX INFO: renamed from: jg.d$b */
    public static final class b extends a {

        /* JADX INFO: renamed from: a */
        public final char f81045a;

        public b(char c10) {
            this.f81045a = c10;
        }

        @Override // p416jg.AbstractC14881d
        /* JADX INFO: renamed from: e */
        public boolean mo77259e(char c10) {
            return c10 == this.f81045a;
        }

        public String toString() {
            return "CharMatcher.is('" + AbstractC14881d.m77256g(this.f81045a) + "')";
        }
    }

    /* JADX INFO: renamed from: jg.d$c */
    public static abstract class c extends a {

        /* JADX INFO: renamed from: a */
        public final String f81046a;

        public c(String str) {
            this.f81046a = (String) C14892o.m77294l(str);
        }

        public final String toString() {
            return this.f81046a;
        }
    }

    /* JADX INFO: renamed from: jg.d$d */
    public static final class d extends c {

        /* JADX INFO: renamed from: b */
        public static final AbstractC14881d f81047b = new d();

        public d() {
            super("CharMatcher.none()");
        }

        @Override // p416jg.AbstractC14881d
        /* JADX INFO: renamed from: c */
        public int mo77258c(CharSequence charSequence, int i10) {
            C14892o.m77296n(i10, charSequence.length());
            return -1;
        }

        @Override // p416jg.AbstractC14881d
        /* JADX INFO: renamed from: e */
        public boolean mo77259e(char c10) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC14881d m77254d(char c10) {
        return new b(c10);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC14881d m77255f() {
        return d.f81047b;
    }

    /* JADX INFO: renamed from: g */
    public static String m77256g(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = CHexConver.f65630a.charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public boolean m77257b(Character ch2) {
        return mo77259e(ch2.charValue());
    }

    /* JADX INFO: renamed from: c */
    public int mo77258c(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        C14892o.m77296n(i10, length);
        while (i10 < length) {
            if (mo77259e(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo77259e(char c10);
}
