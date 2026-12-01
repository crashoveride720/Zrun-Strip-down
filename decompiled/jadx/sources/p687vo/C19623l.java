package p687vo;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import no.InterfaceC16567l;
import p666uo.C19138v;
import p765yn.AbstractC20772b;
import p765yn.AbstractC20776d;
import p765yn.C20771a0;
import p765yn.C20803r;
import to.C18910f;

/* JADX INFO: renamed from: vo.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C19623l implements InterfaceC19621k {

    /* JADX INFO: renamed from: a */
    public final Matcher f98184a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f98185b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC19619j f98186c;

    /* JADX INFO: renamed from: d */
    public List<String> f98187d;

    /* JADX INFO: renamed from: vo.l$a */
    public static final class a extends AbstractC20776d<String> {
        public a() {
        }

        @Override // p765yn.AbstractC20772b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return m93963h((String) obj);
            }
            return false;
        }

        @Override // p765yn.AbstractC20772b
        /* JADX INFO: renamed from: g */
        public int mo73171g() {
            return C19623l.this.m93962e().groupCount() + 1;
        }

        @Override // p765yn.AbstractC20776d, java.util.List
        public String get(int i10) {
            String strGroup = C19623l.this.m93962e().group(i10);
            return strGroup == null ? "" : strGroup;
        }

        /* JADX INFO: renamed from: h */
        public /* bridge */ boolean m93963h(String str) {
            return super.contains(str);
        }

        /* JADX INFO: renamed from: i */
        public /* bridge */ int m93964i(String str) {
            return super.indexOf(str);
        }

        @Override // p765yn.AbstractC20776d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return m93964i((String) obj);
            }
            return -1;
        }

        /* JADX INFO: renamed from: j */
        public /* bridge */ int m93965j(String str) {
            return super.lastIndexOf(str);
        }

        @Override // p765yn.AbstractC20776d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return m93965j((String) obj);
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: vo.l$b */
    public static final class b extends AbstractC20772b<C19617i> implements InterfaceC19619j {
        public b() {
        }

        /* JADX INFO: renamed from: h */
        public static C19617i m93966h(b bVar, int i10) {
            return bVar.m93968j(i10);
        }

        @Override // p765yn.AbstractC20772b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof C19617i) {
                return m93967i((C19617i) obj);
            }
            return false;
        }

        @Override // p765yn.AbstractC20772b
        /* JADX INFO: renamed from: g */
        public int mo73171g() {
            return C19623l.this.m93962e().groupCount() + 1;
        }

        /* JADX INFO: renamed from: i */
        public /* bridge */ boolean m93967i(C19617i c19617i) {
            return super.contains(c19617i);
        }

        @Override // p765yn.AbstractC20772b, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<C19617i> iterator() {
            return C19138v.m92599G(C20771a0.m97524P(C20803r.m97726m(this)), new InterfaceC16567l() { // from class: vo.m
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C19623l.b.m93966h(this.f98190a, ((Integer) obj).intValue());
                }
            }).iterator();
        }

        /* JADX INFO: renamed from: j */
        public C19617i m93968j(int i10) {
            C18910f c18910fM93989h = C19627p.m93989h(C19623l.this.m93962e(), i10);
            if (c18910fM93989h.m91887r().intValue() < 0) {
                return null;
            }
            String strGroup = C19623l.this.m93962e().group(i10);
            strGroup.getClass();
            return new C19617i(strGroup, c18910fM93989h);
        }
    }

    public C19623l(Matcher matcher, CharSequence charSequence) {
        matcher.getClass();
        charSequence.getClass();
        this.f98184a = matcher;
        this.f98185b = charSequence;
        this.f98186c = new b();
    }

    @Override // p687vo.InterfaceC19621k
    /* JADX INFO: renamed from: a */
    public InterfaceC19621k.b mo93944a() {
        return InterfaceC19621k.a.m93947a(this);
    }

    @Override // p687vo.InterfaceC19621k
    /* JADX INFO: renamed from: b */
    public List<String> mo93945b() {
        if (this.f98187d == null) {
            this.f98187d = new a();
        }
        List<String> list = this.f98187d;
        list.getClass();
        return list;
    }

    @Override // p687vo.InterfaceC19621k
    /* JADX INFO: renamed from: c */
    public C18910f mo93946c() {
        return C19627p.m93988g(m93962e());
    }

    /* JADX INFO: renamed from: e */
    public final MatchResult m93962e() {
        return this.f98184a;
    }

    @Override // p687vo.InterfaceC19621k
    public String getValue() {
        String strGroup = m93962e().group();
        strGroup.getClass();
        return strGroup;
    }

    @Override // p687vo.InterfaceC19621k
    public InterfaceC19621k next() {
        int iEnd = m93962e().end() + (m93962e().end() == m93962e().start() ? 1 : 0);
        if (iEnd > this.f98185b.length()) {
            return null;
        }
        Matcher matcher = this.f98184a.pattern().matcher(this.f98185b);
        matcher.getClass();
        return C19627p.m93986e(matcher, iEnd, this.f98185b);
    }
}
