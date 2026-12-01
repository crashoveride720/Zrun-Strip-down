package p268cq;

import com.baidu.p057b.C3582i;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p036bq.InterfaceC2063b;
import p444kq.C15575i;
import p614rp.C18231j;
import p687vo.C19605c;
import p767yp.C20930c;

/* JADX INFO: renamed from: cq.a */
/* JADX INFO: loaded from: classes6.dex */
public class C12907a implements InterfaceC2063b {

    /* JADX INFO: renamed from: b */
    public final Gson f73149b;

    /* JADX INFO: renamed from: c */
    public final MediaType f73150c;

    public C12907a(Gson gson, MediaType mediaType) {
        this.f73149b = gson;
        this.f73150c = mediaType;
    }

    /* JADX INFO: renamed from: b */
    public static C12907a m69745b() {
        return m69746c(C15575i.m80018g());
    }

    /* JADX INFO: renamed from: c */
    public static C12907a m69746c(Gson gson) {
        return m69747d(gson, InterfaceC2063b.f9485a);
    }

    /* JADX INFO: renamed from: d */
    public static C12907a m69747d(Gson gson, MediaType mediaType) {
        if (gson != null) {
            return new C12907a(gson, mediaType);
        }
        C3582i.m15514a("gson == null");
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p036bq.InterfaceC2062a
    /* JADX INFO: renamed from: a */
    public <T> T mo8805a(ResponseBody responseBody, Type type, boolean z10) throws IOException {
        T t10;
        try {
            if (z10 || type == String.class) {
                String str = (T) responseBody.string();
                Object obj = str;
                if (z10) {
                    obj = (T) C20930c.m98100i(str);
                }
                if (type == String.class) {
                    responseBody.close();
                    return (T) obj;
                }
                t10 = (T) this.f73149b.fromJson((String) obj, type);
            } else {
                t10 = (T) this.f73149b.fromJson(responseBody.charStream(), type);
            }
            if (t10 != null) {
                responseBody.close();
                return t10;
            }
            throw new IllegalStateException("GsonConverter Could not deserialize body as " + type);
        } catch (Throwable th2) {
            responseBody.close();
            throw th2;
        }
    }

    @Override // p036bq.InterfaceC2062a
    public <T> RequestBody convert(T t10) throws IOException {
        TypeAdapter<T> adapter = this.f73149b.getAdapter(TypeToken.get((Class) t10.getClass()));
        C18231j c18231j = new C18231j();
        JsonWriter jsonWriterNewJsonWriter = this.f73149b.newJsonWriter(new OutputStreamWriter(c18231j.m88636e0(), C19605c.f98122b));
        adapter.write(jsonWriterNewJsonWriter, t10);
        jsonWriterNewJsonWriter.close();
        return RequestBody.create(this.f73150c, c18231j.mo88633c1());
    }
}
