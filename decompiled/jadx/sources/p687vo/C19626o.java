package p687vo;

import com.baidu.p057b.p059b.C3541g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p666uo.C19134r;
import p666uo.InterfaceC19125i;
import p765yn.C20802q;
import to.C18912h;

/* JADX INFO: renamed from: vo.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C19626o implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final a f98194b = new a(null);

    /* JADX INFO: renamed from: a */
    public final Pattern f98195a;

    /* JADX INFO: renamed from: vo.o$b */
    public static final /* synthetic */ class b extends C15521p implements InterfaceC16567l<InterfaceC19621k, InterfaceC19621k> {

        /* JADX INFO: renamed from: b */
        public static final b f98196b = new b();

        public b() {
            super(1, InterfaceC19621k.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final InterfaceC19621k invoke(InterfaceC19621k interfaceC19621k) {
            interfaceC19621k.getClass();
            return interfaceC19621k.next();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C19626o(String str, EnumC19628q enumC19628q) {
        str.getClass();
        enumC19628q.getClass();
        Pattern patternCompile = Pattern.compile(str, f98194b.m93979b(enumC19628q.m93991b()));
        patternCompile.getClass();
        this(patternCompile);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC19621k m93969a(C19626o c19626o, CharSequence charSequence, int i10) {
        return c19626o.m93972c(charSequence, i10);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC19621k m93970d(C19626o c19626o, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return c19626o.m93972c(charSequence, i10);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m93971b(CharSequence charSequence) {
        charSequence.getClass();
        return this.f98195a.matcher(charSequence).find();
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC19621k m93972c(CharSequence charSequence, int i10) {
        charSequence.getClass();
        Matcher matcher = this.f98195a.matcher(charSequence);
        matcher.getClass();
        return C19627p.m93986e(matcher, i10, charSequence);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC19125i<InterfaceC19621k> m93973e(final CharSequence charSequence, final int i10) {
        charSequence.getClass();
        if (i10 >= 0 && i10 <= charSequence.length()) {
            return C19134r.m92590p(new InterfaceC16556a() { // from class: vo.n
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C19626o.m93969a(this.f98191a, charSequence, i10);
                }
            }, b.f98196b);
        }
        C3541g.m15357a("Start index out of bounds: ", i10, ", input length: ", charSequence.length());
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC19621k m93974f(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.f98195a.matcher(charSequence);
        matcher.getClass();
        return C19627p.m93987f(matcher, charSequence);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m93975g(CharSequence charSequence) {
        charSequence.getClass();
        return this.f98195a.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: h */
    public final String m93976h(CharSequence charSequence, String str) {
        charSequence.getClass();
        str.getClass();
        String strReplaceAll = this.f98195a.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: i */
    public final List<String> m93977i(CharSequence charSequence, int i10) {
        charSequence.getClass();
        C19614g0.m93874K0(i10);
        Matcher matcher = this.f98195a.matcher(charSequence);
        if (i10 == 1 || !matcher.find()) {
            return C20802q.m97718e(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i10 > 0 ? C18912h.m91896h(i10, 10) : 10);
        int i11 = i10 - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i11 >= 0 && arrayList.size() == i11) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.f98195a.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: vo.o$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final int m93979b(int i10) {
            return (i10 & 2) != 0 ? i10 | 64 : i10;
        }

        /* JADX INFO: renamed from: c */
        public final String m93980c(String str) {
            str.getClass();
            String strQuote = Pattern.quote(str);
            strQuote.getClass();
            return strQuote;
        }

        public a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C19626o(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this(patternCompile);
    }

    public C19626o(Pattern pattern) {
        pattern.getClass();
        this.f98195a = pattern;
    }
}
