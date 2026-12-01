package ma;

import ca.C2159b;
import com.drake.net.exception.URLParseException;
import ga.InterfaceC13928a;
import java.io.File;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import p303ea.EnumC13322a;
import p391ia.AbstractC14578c;
import p614rp.C18237m;
import pa.C17433b;
import pa.C17435d;
import pa.C17437f;
import pa.C17440i;

/* JADX INFO: renamed from: ma.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15934a {

    /* JADX INFO: renamed from: a */
    public HttpUrl.Builder f84437a = new HttpUrl.Builder();

    /* JADX INFO: renamed from: b */
    public InterfaceC13928a f84438b;

    /* JADX INFO: renamed from: c */
    public EnumC15937d f84439c;

    /* JADX INFO: renamed from: d */
    public Request.Builder f84440d;

    /* JADX INFO: renamed from: e */
    public OkHttpClient f84441e;

    public AbstractC15934a() {
        C2159b c2159b = C2159b.f9801a;
        this.f84438b = c2159b.m9165b();
        this.f84439c = EnumC15937d.GET;
        this.f84440d = new Request.Builder();
        this.f84441e = c2159b.m9170g();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m81385e(AbstractC15934a abstractC15934a, String str, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: addQuery");
            return;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        abstractC15934a.m81389d(str, str2, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m81386a(AbstractC14578c abstractC14578c) {
        abstractC14578c.getClass();
        C15938e.m81422a(m81395k()).add(abstractC14578c);
    }

    /* JADX INFO: renamed from: b */
    public final void m81387b(String str, String str2) {
        str.getClass();
        str2.getClass();
        m81395k().addHeader(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public final void m81388c(String str, Number number) {
        String string;
        str.getClass();
        if (number == null || (string = number.toString()) == null) {
            return;
        }
        m81385e(this, str, string, false, 4, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m81389d(String str, String str2, boolean z10) {
        str.getClass();
        if (z10) {
            m81392h().addEncodedQueryParameter(str, str2);
        } else {
            m81392h().addQueryParameter(str, str2);
        }
    }

    /* JADX INFO: renamed from: f */
    public Request mo81390f() {
        return C15938e.m81423b(m81395k().method(mo81393i().name(), null).url(m81392h().build()), m81391g()).build();
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC13928a m81391g() {
        return this.f84438b;
    }

    /* JADX INFO: renamed from: h */
    public HttpUrl.Builder m81392h() {
        return this.f84437a;
    }

    /* JADX INFO: renamed from: i */
    public EnumC15937d mo81393i() {
        return this.f84439c;
    }

    /* JADX INFO: renamed from: j */
    public OkHttpClient m81394j() {
        return this.f84441e;
    }

    /* JADX INFO: renamed from: k */
    public Request.Builder m81395k() {
        return this.f84440d;
    }

    /* JADX INFO: renamed from: l */
    public final void m81396l(EnumC13322a enumC13322a) {
        enumC13322a.getClass();
        m81395k().tag(EnumC13322a.class, enumC13322a);
    }

    /* JADX INFO: renamed from: m */
    public final void m81397m(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        m81395k().tag(C17433b.class, C17433b.m85254a(C17433b.m85255b(timeUnit.toMillis(j10))));
    }

    /* JADX INFO: renamed from: n */
    public final void m81398n(File file) {
        file.getClass();
        m81395k().tag(C17435d.class, C17435d.m85264a(C17435d.m85265b(file)));
    }

    /* JADX INFO: renamed from: o */
    public final void m81399o(String str) {
        str.getClass();
        m81395k().tag(C17437f.class, C17437f.m85275a(C17437f.m85276b(str)));
    }

    /* JADX INFO: renamed from: p */
    public final void m81400p(boolean z10) {
        m81395k().tag(C17440i.class, C17440i.m85288a(C17440i.m85289b(z10)));
    }

    /* JADX INFO: renamed from: q */
    public final void m81401q(Object obj) {
        C15938e.m81424c(m81395k(), obj);
    }

    /* JADX INFO: renamed from: r */
    public final void m81402r(String str, String str2) {
        str.getClass();
        str2.getClass();
        m81395k().header(str, str2);
    }

    /* JADX INFO: renamed from: s */
    public void m81403s(HttpUrl.Builder builder) {
        builder.getClass();
        this.f84437a = builder;
    }

    /* JADX INFO: renamed from: t */
    public void mo81404t(EnumC15937d enumC15937d) {
        enumC15937d.getClass();
        this.f84439c = enumC15937d;
    }

    /* JADX INFO: renamed from: u */
    public final void m81405u(String str) {
        HttpUrl httpUrl = str != null ? HttpUrl.Companion.parse(str) : null;
        if (httpUrl != null) {
            m81403s(httpUrl.newBuilder());
            return;
        }
        try {
            m81403s(HttpUrl.Companion.get(C2159b.f9801a.m9169f() + str).newBuilder());
        } catch (Throwable th2) {
            throw new URLParseException(C2159b.f9801a.m9169f() + str, th2);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m81406v(Object obj) {
        m81395k().tag(obj);
    }
}
