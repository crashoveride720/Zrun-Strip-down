package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.p057b.C3582i;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15545k;
import mo.C16245a;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import okhttp3.HttpUrl;
import p666uo.C19134r;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p739xn.C20228j;
import p739xn.C20238t;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20792l;
import p765yn.C20795m0;
import p765yn.C20799o0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8369av {

    /* JADX INFO: renamed from: a */
    static final Set<String> f40592a;

    /* JADX INFO: renamed from: b */
    public static final a f40593b = new a(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: c */
    private static final Map<String, EnumC8393br> f40594c;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$d */
    public static final class d extends AbstractC8369av {

        /* JADX INFO: renamed from: c */
        private final C8372ay f40613c;

        /* JADX INFO: renamed from: d */
        private final AbstractC8415cm.c f40614d;

        /* JADX INFO: renamed from: e */
        private final long f40615e;

        /* JADX INFO: renamed from: f */
        private final int f40616f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C8372ay c8372ay, AbstractC8415cm.c cVar, long j10, int i10) {
            super((byte) 0);
            c8372ay.getClass();
            cVar.getClass();
            this.f40613c = c8372ay;
            this.f40614d = cVar;
            this.f40615e = j10;
            this.f40616f = i10;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: a */
        public long mo44255a() {
            return this.f40615e;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: c */
        public int mo44257c() {
            return (int) this.f40614d.mo44490b();
        }

        /* JADX INFO: renamed from: f */
        public final String m44295f() {
            return this.f40613c.m44324d(this.f40614d.f40985a);
        }

        /* JADX INFO: renamed from: g */
        public final int m44296g() {
            return this.f40613c.m44320b(mo44255a(), this.f40614d);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public AbstractC8376ba.a.AbstractC21549a.c mo44256b() {
            return this.f40613c.m44314a(mo44255a(), this.f40614d);
        }

        public String toString() {
            return "object array @" + mo44255a() + " of " + m44295f();
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$e */
    public static final class e extends AbstractC8369av {

        /* JADX INFO: renamed from: c */
        private final C8372ay f40617c;

        /* JADX INFO: renamed from: d */
        private final AbstractC8415cm.d f40618d;

        /* JADX INFO: renamed from: e */
        private final long f40619e;

        /* JADX INFO: renamed from: f */
        private final int f40620f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C8372ay c8372ay, AbstractC8415cm.d dVar, long j10, int i10) {
            super((byte) 0);
            c8372ay.getClass();
            dVar.getClass();
            this.f40617c = c8372ay;
            this.f40618d = dVar;
            this.f40619e = j10;
            this.f40620f = i10;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: a */
        public long mo44255a() {
            return this.f40619e;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: c */
        public int mo44257c() {
            return (int) this.f40618d.mo44490b();
        }

        /* JADX INFO: renamed from: f */
        public final int m44298f() {
            return this.f40617c.m44321b(mo44255a(), this.f40618d);
        }

        /* JADX INFO: renamed from: g */
        public final String m44299g() {
            StringBuilder sb2 = new StringBuilder();
            String strName = this.f40618d.m44491c().name();
            Locale locale = Locale.US;
            locale.getClass();
            if (strName == null) {
                C3582i.m15514a("null cannot be cast to non-null type java.lang.String");
                return null;
            }
            String lowerCase = strName.toLowerCase(locale);
            lowerCase.getClass();
            sb2.append(lowerCase);
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return sb2.toString();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public AbstractC8376ba.a.AbstractC21549a.d mo44256b() {
            return this.f40617c.m44315a(mo44255a(), this.f40618d);
        }

        public String toString() {
            return "primitive array @" + mo44255a() + " of " + m44299g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC8393br[] enumC8393brArrValues = EnumC8393br.values();
        ArrayList arrayList = new ArrayList(enumC8393brArrValues.length);
        for (EnumC8393br enumC8393br : enumC8393brArrValues) {
            StringBuilder sb2 = new StringBuilder();
            String strName = enumC8393br.name();
            Locale locale = Locale.US;
            locale.getClass();
            if (strName == null) {
                C3582i.m15514a("null cannot be cast to non-null type java.lang.String");
                return;
            }
            String lowerCase = strName.toLowerCase(locale);
            lowerCase.getClass();
            sb2.append(lowerCase);
            sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            arrayList.add(C20238t.m95628a(sb2.toString(), enumC8393br));
        }
        f40594c = C20795m0.m97653s(arrayList);
        f40592a = C20799o0.m97711f(Boolean.class.getName(), Character.class.getName(), Float.class.getName(), Double.class.getName(), Byte.class.getName(), Short.class.getName(), Integer.class.getName(), Long.class.getName());
    }

    private AbstractC8369av() {
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo44255a();

    /* JADX INFO: renamed from: b */
    public abstract AbstractC8376ba.a.AbstractC21549a mo44256b();

    /* JADX INFO: renamed from: c */
    public abstract int mo44257c();

    /* JADX INFO: renamed from: d */
    public final b m44258d() {
        if (this instanceof b) {
            return (b) this;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final c m44259e() {
        if (this instanceof c) {
            return (c) this;
        }
        return null;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    public /* synthetic */ AbstractC8369av(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$c */
    public static final class c extends AbstractC8369av {

        /* JADX INFO: renamed from: c */
        public final AbstractC8415cm.b f40603c;

        /* JADX INFO: renamed from: d */
        private final C8372ay f40604d;

        /* JADX INFO: renamed from: e */
        private final long f40605e;

        /* JADX INFO: renamed from: f */
        private final int f40606f;

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$c$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l<b, InterfaceC19125i<? extends C8367at>> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ InterfaceC20227i f40608b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ InterfaceC15545k f40609c;

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$c$a$1, reason: invalid class name */
            public static final class AnonymousClass1 extends AbstractC15528u implements InterfaceC16567l<AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a, C8367at> {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ b f40611b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(b bVar) {
                    super(1);
                    this.f40611b = bVar;
                }

                @Override // no.InterfaceC16567l
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final C8367at invoke(AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a c21551a) {
                    c21551a.getClass();
                    return new C8367at(this.f40611b, c.this.f40604d.m44317a(this.f40611b.mo44255a(), c21551a), new C8370aw(c.this.f40604d, ((C8411ci) a.this.f40608b.getValue()).m44472a(c21551a)));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC20227i interfaceC20227i, InterfaceC15545k interfaceC15545k) {
                super(1);
                this.f40608b = interfaceC20227i;
                this.f40609c = interfaceC15545k;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC19125i<C8367at> invoke(b bVar) {
                bVar.getClass();
                return C19138v.m92599G(C20771a0.m97524P(bVar.m44273o()), new AnonymousClass1(bVar));
            }
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$c$b */
        public static final class b extends AbstractC15528u implements InterfaceC16556a<C8411ci> {
            public b() {
                super(0);
            }

            @Override // no.InterfaceC16556a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C8411ci invoke() {
                return c.this.f40604d.m44316a(c.this.mo44256b());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C8372ay c8372ay, AbstractC8415cm.b bVar, long j10, int i10) {
            super((byte) 0);
            c8372ay.getClass();
            bVar.getClass();
            this.f40604d = c8372ay;
            this.f40603c = bVar;
            this.f40605e = j10;
            this.f40606f = i10;
        }

        /* JADX INFO: renamed from: a */
        public final C8367at m44279a(String str, String str2) {
            C8367at next;
            str.getClass();
            str2.getClass();
            Iterator<C8367at> it = m44290l().iterator();
            while (it.hasNext()) {
                next = it.next();
                C8367at c8367at = next;
                if (C15526s.m79938b(c8367at.f40589a.m44264f(), str) && C15526s.m79938b(c8367at.f40590b, str2)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        /* JADX INFO: renamed from: b */
        public final C8367at m44283b(InterfaceC15538d<? extends Object> interfaceC15538d, String str) {
            interfaceC15538d.getClass();
            str.getClass();
            return m44280a(interfaceC15538d, str);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: c */
        public int mo44257c() {
            return (int) this.f40603c.mo44490b();
        }

        /* JADX INFO: renamed from: f */
        public final boolean m44284f() {
            return AbstractC8369av.f40592a.contains(m44286h());
        }

        /* JADX INFO: renamed from: g */
        public InterfaceC8368au m44285g() {
            return this.f40604d;
        }

        /* JADX INFO: renamed from: h */
        public final String m44286h() {
            return this.f40604d.m44324d(this.f40603c.f40982a);
        }

        /* JADX INFO: renamed from: i */
        public final b m44287i() {
            AbstractC8369av abstractC8369avMo44248a = this.f40604d.mo44248a(this.f40603c.f40982a);
            if (abstractC8369avMo44248a != null) {
                return (b) abstractC8369avMo44248a;
            }
            C3582i.m15514a("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
            return null;
        }

        /* JADX INFO: renamed from: j */
        public final long m44288j() {
            return this.f40603c.f40982a;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public AbstractC8376ba.a.AbstractC21549a.b mo44256b() {
            return this.f40604d.m44313a(mo44255a(), this.f40603c);
        }

        /* JADX INFO: renamed from: l */
        public final InterfaceC19125i<C8367at> m44290l() {
            return C19134r.m92584j(C19138v.m92599G(m44287i().m44269k(), new a(C20228j.m95603a(new b()), null)));
        }

        /* JADX INFO: renamed from: m */
        public final String m44291m() {
            char[] cArrM97625l;
            C8370aw c8370aw;
            C8370aw c8370aw2;
            Integer numM44302b = null;
            if (!C15526s.m79938b(m44286h(), "java.lang.String")) {
                return null;
            }
            C8367at c8367atM44282b = m44282b("java.lang.String", "count");
            Integer numM44302b2 = (c8367atM44282b == null || (c8370aw2 = c8367atM44282b.f40591c) == null) ? null : c8370aw2.m44302b();
            if (numM44302b2 != null && numM44302b2.intValue() == 0) {
                return "";
            }
            C8367at c8367atM44282b2 = m44282b("java.lang.String", "value");
            c8367atM44282b2.getClass();
            AbstractC8369av abstractC8369avM44306f = c8367atM44282b2.f40591c.m44306f();
            abstractC8369avM44306f.getClass();
            AbstractC8376ba.a.AbstractC21549a abstractC21549aMo44256b = abstractC8369avM44306f.mo44256b();
            if (abstractC21549aMo44256b instanceof AbstractC8376ba.a.AbstractC21549a.d.c) {
                C8367at c8367atM44282b3 = m44282b("java.lang.String", "offset");
                if (c8367atM44282b3 != null && (c8370aw = c8367atM44282b3.f40591c) != null) {
                    numM44302b = c8370aw.m44302b();
                }
                if (numM44302b2 == null || numM44302b == null) {
                    cArrM97625l = ((AbstractC8376ba.a.AbstractC21549a.d.c) abstractC21549aMo44256b).f40681a;
                } else {
                    int iIntValue = numM44302b.intValue() + numM44302b2.intValue();
                    AbstractC8376ba.a.AbstractC21549a.d.c cVar = (AbstractC8376ba.a.AbstractC21549a.d.c) abstractC21549aMo44256b;
                    char[] cArr = cVar.f40681a;
                    cArrM97625l = C20792l.m97625l(cVar.f40681a, numM44302b.intValue(), iIntValue > cArr.length ? cArr.length : numM44302b2.intValue() + numM44302b.intValue());
                }
                return new String(cArrM97625l);
            }
            if (abstractC21549aMo44256b instanceof AbstractC8376ba.a.AbstractC21549a.d.b) {
                byte[] bArr = ((AbstractC8376ba.a.AbstractC21549a.d.b) abstractC21549aMo44256b).f40678a;
                Charset charsetForName = Charset.forName("UTF-8");
                charsetForName.getClass();
                return new String(bArr, charsetForName);
            }
            StringBuilder sb2 = new StringBuilder("'value' field ");
            C8367at c8367atM44282b4 = m44282b("java.lang.String", "value");
            c8367atM44282b4.getClass();
            sb2.append(c8367atM44282b4.f40591c);
            long jMo44255a = mo44255a();
            sb2.append(" was expected to be either a char or byte array in string instance with id ");
            sb2.append(jMo44255a);
            throw new UnsupportedOperationException(sb2.toString());
        }

        public String toString() {
            return "instance @" + mo44255a() + " of " + m44286h();
        }

        /* JADX INFO: renamed from: b */
        public final C8367at m44282b(String str, String str2) {
            str.getClass();
            str2.getClass();
            return m44279a(str, str2);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: a */
        public long mo44255a() {
            return this.f40605e;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m44281a(String str) {
            str.getClass();
            Iterator<b> it = m44287i().m44269k().iterator();
            while (it.hasNext()) {
                if (C15526s.m79938b(it.next().m44264f(), str)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        public final C8367at m44280a(InterfaceC15538d<? extends Object> interfaceC15538d, String str) {
            interfaceC15538d.getClass();
            str.getClass();
            return m44279a(C16245a.m82145a(interfaceC15538d).getName(), str);
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b */
    public static final class b extends AbstractC8369av {

        /* JADX INFO: renamed from: c */
        private InterfaceC19125i<b> f40595c;

        /* JADX INFO: renamed from: d */
        private final C8372ay f40596d;

        /* JADX INFO: renamed from: e */
        private final AbstractC8415cm.a f40597e;

        /* JADX INFO: renamed from: f */
        private final long f40598f;

        /* JADX INFO: renamed from: g */
        private final int f40599g;

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l<b, b> {

            /* JADX INFO: renamed from: a */
            public static final a f40600a = new a();

            public a() {
                super(1);
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b invoke(b bVar) {
                bVar.getClass();
                return bVar.m44268j();
            }
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b$b, reason: collision with other inner class name */
        public static final class C21548b extends AbstractC15528u implements InterfaceC16567l<c, Boolean> {
            public C21548b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final boolean m44276a(c cVar) {
                cVar.getClass();
                return cVar.f40603c.f40982a == b.this.mo44255a();
            }

            @Override // no.InterfaceC16567l
            public /* synthetic */ Boolean invoke(c cVar) {
                return Boolean.valueOf(m44276a(cVar));
            }
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b$c */
        public static final class c extends AbstractC15528u implements InterfaceC16567l<AbstractC8376ba.a.AbstractC21549a.C21550a.b, C8367at> {
            public c() {
                super(1);
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C8367at invoke(AbstractC8376ba.a.AbstractC21549a.C21550a.b bVar) {
                bVar.getClass();
                b bVar2 = b.this;
                return new C8367at(bVar2, bVar2.f40596d.m44318a(b.this.mo44255a(), bVar), new C8370aw(b.this.f40596d, bVar.f40665b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C8372ay c8372ay, AbstractC8415cm.a aVar, long j10, int i10) {
            super((byte) 0);
            c8372ay.getClass();
            aVar.getClass();
            this.f40596d = c8372ay;
            this.f40597e = aVar;
            this.f40598f = j10;
            this.f40599g = i10;
        }

        /* JADX INFO: renamed from: a */
        public final C8367at m44261a(String str) {
            str.getClass();
            for (AbstractC8376ba.a.AbstractC21549a.C21550a.b bVar : m44272n()) {
                if (C15526s.m79938b(this.f40596d.m44318a(mo44255a(), bVar), str)) {
                    return new C8367at(this, str, new C8370aw(this.f40596d, bVar.f40665b));
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final C8367at m44263b(String str) {
            str.getClass();
            return m44261a(str);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: c */
        public int mo44257c() {
            return (int) this.f40597e.mo44490b();
        }

        /* JADX INFO: renamed from: f */
        public final String m44264f() {
            return this.f40596d.m44324d(mo44255a());
        }

        /* JADX INFO: renamed from: g */
        public final int m44265g() {
            return this.f40597e.f40978b;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m44266h() {
            return this.f40596d.m44323c(this.f40597e);
        }

        /* JADX INFO: renamed from: i */
        public final int m44267i() {
            int iMo44246a = 0;
            for (AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a c21551a : m44273o()) {
                iMo44246a += c21551a.f40663b == 2 ? this.f40596d.mo44246a() : ((Number) C20795m0.m97643i(EnumC8393br.f40853m, Integer.valueOf(c21551a.f40663b))).intValue();
            }
            return iMo44246a;
        }

        /* JADX INFO: renamed from: j */
        public final b m44268j() {
            long j10 = this.f40597e.f40977a;
            if (j10 == 0) {
                return null;
            }
            AbstractC8369av abstractC8369avMo44248a = this.f40596d.mo44248a(j10);
            if (abstractC8369avMo44248a != null) {
                return (b) abstractC8369avMo44248a;
            }
            C3582i.m15514a("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
            return null;
        }

        /* JADX INFO: renamed from: k */
        public final InterfaceC19125i<b> m44269k() {
            if (this.f40595c == null) {
                this.f40595c = C19134r.m92588n(this, a.f40600a);
            }
            InterfaceC19125i<b> interfaceC19125i = this.f40595c;
            interfaceC19125i.getClass();
            return interfaceC19125i;
        }

        /* JADX INFO: renamed from: l */
        public final InterfaceC19125i<c> m44270l() {
            return C19138v.m92607x(this.f40596d.mo44254e(), new C21548b());
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public AbstractC8376ba.a.AbstractC21549a.C21550a mo44256b() {
            return this.f40596d.m44312a(mo44255a(), this.f40597e);
        }

        /* JADX INFO: renamed from: n */
        public final List<AbstractC8376ba.a.AbstractC21549a.C21550a.b> m44272n() {
            return this.f40596d.m44319a(this.f40597e);
        }

        /* JADX INFO: renamed from: o */
        public final List<AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a> m44273o() {
            return this.f40596d.m44322b(this.f40597e);
        }

        /* JADX INFO: renamed from: p */
        public final InterfaceC19125i<C8367at> m44274p() {
            return C19138v.m92599G(C20771a0.m97524P(m44272n()), new c());
        }

        public String toString() {
            return "class " + m44264f();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av
        /* JADX INFO: renamed from: a */
        public long mo44255a() {
            return this.f40598f;
        }

        /* JADX INFO: renamed from: a */
        public final String m44262a(AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a c21551a) {
            c21551a.getClass();
            return this.f40596d.m44317a(mo44255a(), c21551a);
        }
    }
}
