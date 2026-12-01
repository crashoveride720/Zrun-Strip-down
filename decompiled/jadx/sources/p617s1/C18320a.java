package p617s1;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: renamed from: s1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18320a {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC18336q f93551d;

    /* JADX INFO: renamed from: e */
    public static final String f93552e;

    /* JADX INFO: renamed from: f */
    public static final String f93553f;

    /* JADX INFO: renamed from: g */
    public static final C18320a f93554g;

    /* JADX INFO: renamed from: h */
    public static final C18320a f93555h;

    /* JADX INFO: renamed from: a */
    public final boolean f93556a;

    /* JADX INFO: renamed from: b */
    public final int f93557b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18336q f93558c;

    /* JADX INFO: renamed from: s1.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f93559a;

        /* JADX INFO: renamed from: b */
        public int f93560b;

        /* JADX INFO: renamed from: c */
        public InterfaceC18336q f93561c;

        public a() {
            m88960c(C18320a.m88950e(Locale.getDefault()));
        }

        /* JADX INFO: renamed from: b */
        public static C18320a m88958b(boolean z10) {
            return z10 ? C18320a.f93555h : C18320a.f93554g;
        }

        /* JADX INFO: renamed from: a */
        public C18320a m88959a() {
            return (this.f93560b == 2 && this.f93561c == C18320a.f93551d) ? m88958b(this.f93559a) : new C18320a(this.f93559a, this.f93560b, this.f93561c);
        }

        /* JADX INFO: renamed from: c */
        public final void m88960c(boolean z10) {
            this.f93559a = z10;
            this.f93561c = C18320a.f93551d;
            this.f93560b = 2;
        }
    }

    /* JADX INFO: renamed from: s1.a$b */
    public static class b {

        /* JADX INFO: renamed from: f */
        public static final byte[] f93562f = new byte[1792];

        /* JADX INFO: renamed from: a */
        public final CharSequence f93563a;

        /* JADX INFO: renamed from: b */
        public final boolean f93564b;

        /* JADX INFO: renamed from: c */
        public final int f93565c;

        /* JADX INFO: renamed from: d */
        public int f93566d;

        /* JADX INFO: renamed from: e */
        public char f93567e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f93562f[i10] = Character.getDirectionality(i10);
            }
        }

        public b(CharSequence charSequence, boolean z10) {
            this.f93563a = charSequence;
            this.f93564b = z10;
            this.f93565c = charSequence.length();
        }

        /* JADX INFO: renamed from: c */
        public static byte m88961c(char c10) {
            return c10 < 1792 ? f93562f[c10] : Character.getDirectionality(c10);
        }

        /* JADX INFO: renamed from: a */
        public byte m88962a() {
            char cCharAt = this.f93563a.charAt(this.f93566d - 1);
            this.f93567e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f93563a, this.f93566d);
                this.f93566d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f93566d--;
            byte bM88961c = m88961c(this.f93567e);
            if (!this.f93564b) {
                return bM88961c;
            }
            char c10 = this.f93567e;
            if (c10 == '>') {
                return m88968h();
            }
            return c10 == ';' ? m88966f() : bM88961c;
        }

        /* JADX INFO: renamed from: b */
        public byte m88963b() {
            char cCharAt = this.f93563a.charAt(this.f93566d);
            this.f93567e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f93563a, this.f93566d);
                this.f93566d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f93566d++;
            byte bM88961c = m88961c(this.f93567e);
            if (!this.f93564b) {
                return bM88961c;
            }
            char c10 = this.f93567e;
            if (c10 == '<') {
                return m88969i();
            }
            return c10 == '&' ? m88967g() : bM88961c;
        }

        /* JADX INFO: renamed from: d */
        public int m88964d() {
            this.f93566d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f93566d < this.f93565c && i10 == 0) {
                byte bM88963b = m88963b();
                if (bM88963b != 0) {
                    if (bM88963b == 1 || bM88963b == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (bM88963b != 9) {
                        switch (bM88963b) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f93566d > 0) {
                switch (m88962a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public int m88965e() {
            this.f93566d = this.f93565c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f93566d > 0) {
                    byte bM88962a = m88962a();
                    if (bM88962a == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bM88962a == 1 || bM88962a == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bM88962a != 9) {
                        switch (bM88962a) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }

        /* JADX INFO: renamed from: f */
        public final byte m88966f() {
            char cCharAt;
            int i10 = this.f93566d;
            do {
                int i11 = this.f93566d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f93563a;
                int i12 = i11 - 1;
                this.f93566d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f93567e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f93566d = i10;
            this.f93567e = ';';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: g */
        public final byte m88967g() {
            char cCharAt;
            do {
                int i10 = this.f93566d;
                if (i10 >= this.f93565c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f93563a;
                this.f93566d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f93567e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* JADX INFO: renamed from: h */
        public final byte m88968h() {
            char cCharAt;
            int i10 = this.f93566d;
            while (true) {
                int i11 = this.f93566d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f93563a;
                int i12 = i11 - 1;
                this.f93566d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f93567e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f93566d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f93563a;
                        int i14 = i13 - 1;
                        this.f93566d = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.f93567e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f93566d = i10;
            this.f93567e = '>';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: i */
        public final byte m88969i() {
            char cCharAt;
            int i10 = this.f93566d;
            while (true) {
                int i11 = this.f93566d;
                if (i11 >= this.f93565c) {
                    this.f93566d = i10;
                    this.f93567e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f93563a;
                this.f93566d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f93567e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f93566d;
                        if (i12 >= this.f93565c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f93563a;
                        this.f93566d = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.f93567e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }
    }

    static {
        InterfaceC18336q interfaceC18336q = C18337r.f93583c;
        f93551d = interfaceC18336q;
        f93552e = Character.toString((char) 8206);
        f93553f = Character.toString((char) 8207);
        f93554g = new C18320a(false, 2, interfaceC18336q);
        f93555h = new C18320a(true, 2, interfaceC18336q);
    }

    public C18320a(boolean z10, int i10, InterfaceC18336q interfaceC18336q) {
        this.f93556a = z10;
        this.f93557b = i10;
        this.f93558c = interfaceC18336q;
    }

    /* JADX INFO: renamed from: a */
    public static int m88947a(CharSequence charSequence) {
        return new b(charSequence, false).m88964d();
    }

    /* JADX INFO: renamed from: b */
    public static int m88948b(CharSequence charSequence) {
        return new b(charSequence, false).m88965e();
    }

    /* JADX INFO: renamed from: c */
    public static C18320a m88949c() {
        return new a().m88959a();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m88950e(Locale locale) {
        return C18338s.m89000a(locale) == 1;
    }

    /* JADX INFO: renamed from: d */
    public boolean m88951d() {
        return (this.f93557b & 2) != 0;
    }

    /* JADX INFO: renamed from: f */
    public final String m88952f(CharSequence charSequence, InterfaceC18336q interfaceC18336q) {
        boolean zIsRtl = interfaceC18336q.isRtl(charSequence, 0, charSequence.length());
        if (!this.f93556a && (zIsRtl || m88948b(charSequence) == 1)) {
            return f93552e;
        }
        if (this.f93556a) {
            return (!zIsRtl || m88948b(charSequence) == -1) ? f93553f : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: g */
    public final String m88953g(CharSequence charSequence, InterfaceC18336q interfaceC18336q) {
        boolean zIsRtl = interfaceC18336q.isRtl(charSequence, 0, charSequence.length());
        if (!this.f93556a && (zIsRtl || m88947a(charSequence) == 1)) {
            return f93552e;
        }
        if (this.f93556a) {
            return (!zIsRtl || m88947a(charSequence) == -1) ? f93553f : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m88954h(CharSequence charSequence) {
        return m88955i(charSequence, this.f93558c, true);
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m88955i(CharSequence charSequence, InterfaceC18336q interfaceC18336q, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = interfaceC18336q.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m88951d() && z10) {
            spannableStringBuilder.append((CharSequence) m88953g(charSequence, zIsRtl ? C18337r.f93582b : C18337r.f93581a));
        }
        if (zIsRtl != this.f93556a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) m88952f(charSequence, zIsRtl ? C18337r.f93582b : C18337r.f93581a));
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: j */
    public String m88956j(String str) {
        return m88957k(str, this.f93558c, true);
    }

    /* JADX INFO: renamed from: k */
    public String m88957k(String str, InterfaceC18336q interfaceC18336q, boolean z10) {
        if (str == null) {
            return null;
        }
        return m88955i(str, interfaceC18336q, z10).toString();
    }
}
