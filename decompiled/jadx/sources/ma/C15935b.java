package ma;

import java.util.Map;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONObject;
import p739xn.C20232n;
import p765yn.C20795m0;

/* JADX INFO: renamed from: ma.b */
/* JADX INFO: loaded from: classes3.dex */
public class C15935b extends AbstractC15934a {

    /* JADX INFO: renamed from: f */
    public RequestBody f84442f;

    /* JADX INFO: renamed from: g */
    public MultipartBody.Builder f84443g;

    /* JADX INFO: renamed from: h */
    public FormBody.Builder f84444h;

    /* JADX INFO: renamed from: i */
    public MediaType f84445i = C15936c.f84447a.m81418a();

    /* JADX INFO: renamed from: j */
    public EnumC15937d f84446j = EnumC15937d.POST;

    /* JADX WARN: Multi-variable type inference failed */
    public C15935b() {
        int i10 = 1;
        this.f84443g = new MultipartBody.Builder(null, i10, 0 == true ? 1 : 0);
        this.f84444h = new FormBody.Builder(0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: A */
    public final void m81407A(String str) {
        m81413G(str != null ? RequestBody.Companion.create(str, C15936c.f84447a.m81419b()) : null);
    }

    /* JADX INFO: renamed from: B */
    public final void m81408B(Map<String, ? extends Object> map) {
        RequestBody.Companion companion = RequestBody.Companion;
        if (map == null) {
            return;
        }
        String string = new JSONObject(map).toString();
        string.getClass();
        m81413G(companion.create(string, C15936c.f84447a.m81419b()));
    }

    /* JADX INFO: renamed from: C */
    public final void m81409C(C20232n<String, ? extends Object>... c20232nArr) {
        c20232nArr.getClass();
        RequestBody.Companion companion = RequestBody.Companion;
        String string = new JSONObject(C20795m0.m97656v(c20232nArr)).toString();
        string.getClass();
        m81413G(companion.create(string, C15936c.f84447a.m81419b()));
    }

    /* JADX INFO: renamed from: D */
    public void m81410D(String str, Boolean bool) {
        str.getClass();
        if (bool != null) {
            m81415x().add(str, bool.toString());
        }
    }

    /* JADX INFO: renamed from: E */
    public void m81411E(String str, Number number) {
        str.getClass();
        if (number == null) {
            return;
        }
        m81415x().add(str, number.toString());
    }

    /* JADX INFO: renamed from: F */
    public void m81412F(String str, String str2) {
        str.getClass();
        FormBody.Builder builderM81415x = m81415x();
        if (str2 == null) {
            return;
        }
        builderM81415x.add(str, str2);
    }

    /* JADX INFO: renamed from: G */
    public void m81413G(RequestBody requestBody) {
        this.f84442f = requestBody;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [okhttp3.RequestBody] */
    /* JADX WARN: Type inference failed for: r0v2, types: [okhttp3.FormBody] */
    /* JADX WARN: Type inference failed for: r0v4, types: [okhttp3.MultipartBody] */
    /* JADX WARN: Type inference failed for: r0v5, types: [okhttp3.RequestBody] */
    /* JADX WARN: Type inference failed for: r1v4, types: [okhttp3.Request$Builder] */
    @Override // ma.AbstractC15934a
    /* JADX INFO: renamed from: f */
    public Request mo81390f() {
        ?? Build;
        if (m81414w() != null) {
            Build = m81414w();
        } else {
            Build = m81415x().build();
            try {
                m81417z().build();
                int size = Build.size();
                for (int i10 = 0; i10 < size; i10++) {
                    m81417z().addFormDataPart(Build.name(i10), Build.value(i10));
                }
                Build = m81417z().setType(m81416y()).build();
            } catch (IllegalStateException unused) {
            }
        }
        return C15938e.m81423b(m81395k().method(mo81393i().name(), Build).url(m81392h().build()), m81391g()).build();
    }

    @Override // ma.AbstractC15934a
    /* JADX INFO: renamed from: i */
    public EnumC15937d mo81393i() {
        return this.f84446j;
    }

    @Override // ma.AbstractC15934a
    /* JADX INFO: renamed from: t */
    public void mo81404t(EnumC15937d enumC15937d) {
        enumC15937d.getClass();
        this.f84446j = enumC15937d;
    }

    /* JADX INFO: renamed from: w */
    public RequestBody m81414w() {
        return this.f84442f;
    }

    /* JADX INFO: renamed from: x */
    public FormBody.Builder m81415x() {
        return this.f84444h;
    }

    /* JADX INFO: renamed from: y */
    public MediaType m81416y() {
        return this.f84445i;
    }

    /* JADX INFO: renamed from: z */
    public MultipartBody.Builder m81417z() {
        return this.f84443g;
    }
}
