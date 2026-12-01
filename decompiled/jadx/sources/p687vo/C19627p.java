package p687vo;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import to.C18910f;
import to.C18912h;

/* JADX INFO: renamed from: vo.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C19627p {
    /* JADX INFO: renamed from: e */
    public static final InterfaceC19621k m93986e(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new C19623l(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC19621k m93987f(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new C19623l(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final C18910f m93988g(MatchResult matchResult) {
        return C18912h.m91904p(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: renamed from: h */
    public static final C18910f m93989h(MatchResult matchResult, int i10) {
        return C18912h.m91904p(matchResult.start(i10), matchResult.end(i10));
    }
}
