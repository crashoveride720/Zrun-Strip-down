package p379hq;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p036bq.InterfaceC2062a;
import p036bq.InterfaceC2063b;
import p444kq.C15567a;
import p444kq.C15568b;
import p444kq.C15575i;
import p444kq.C15577k;
import p767yp.C20930c;

/* JADX INFO: renamed from: hq.h */
/* JADX INFO: loaded from: classes6.dex */
public class C14424h extends AbstractC14417a<C14424h> {

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f79244j;

    public C14424h(String str, EnumC14425i enumC14425i) {
        super(str, enumC14425i);
    }

    @Override // p379hq.InterfaceC14422f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C14424h mo75347l(String str, Object obj) {
        m75356E();
        this.f79244j.put(str, obj);
        return this;
    }

    /* JADX INFO: renamed from: B */
    public C14424h m75353B(JsonObject jsonObject) {
        return m75355D(C15577k.m80044d(jsonObject));
    }

    /* JADX INFO: renamed from: C */
    public C14424h m75354C(String str) {
        return m75353B(JsonParser.parseString(str).getAsJsonObject());
    }

    /* JADX INFO: renamed from: D */
    public C14424h m75355D(Map<String, ?> map) {
        m75356E();
        return (C14424h) super.m75351d(map);
    }

    /* JADX INFO: renamed from: E */
    public final void m75356E() {
        if (this.f79244j == null) {
            this.f79244j = new LinkedHashMap();
        }
    }

    @Override // p379hq.InterfaceC14423g
    /* JADX INFO: renamed from: h */
    public RequestBody mo75346h() {
        Map<String, Object> map = this.f79244j;
        return map == null ? RequestBody.create((MediaType) null, new byte[0]) : m75335r(map);
    }

    @Override // p379hq.AbstractC14418b
    /* JADX INFO: renamed from: q */
    public String mo75334q() {
        HttpUrl httpUrlM80007d = C15567a.m80007d(mo75328e(), C15568b.m80009b(m75339v()), m75338u());
        return httpUrlM80007d.newBuilder().addQueryParameter(BodyData.TYPE_JSON, C15575i.m80021j(C15568b.m80010c(this.f79244j))).toString();
    }

    @Override // p379hq.AbstractC14418b
    /* JADX INFO: renamed from: t */
    public InterfaceC2062a mo75337t() {
        InterfaceC2062a interfaceC2062aMo75337t = super.mo75337t();
        return !(interfaceC2062aMo75337t instanceof InterfaceC2063b) ? C20930c.m98094c() : interfaceC2062aMo75337t;
    }

    public String toString() {
        String strMo75328e = mo75328e();
        if (strMo75328e.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP)) {
            strMo75328e = m75341x();
        }
        return "JsonParam{url = " + strMo75328e + " bodyParam = " + this.f79244j + '}';
    }
}
