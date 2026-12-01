package p444kq;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: kq.i */
/* JADX INFO: loaded from: classes6.dex */
public class C15575i {

    /* JADX INFO: renamed from: a */
    public static final JsonDeserializer<String> f83423a = new JsonDeserializer() { // from class: kq.d
        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return C15575i.m80012a(jsonElement, type, jsonDeserializationContext);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final JsonDeserializer<Integer> f83424b = new JsonDeserializer() { // from class: kq.e
        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return Integer.valueOf(C15575i.m80019h(jsonElement) ? 0 : jsonElement.getAsInt());
        }
    };

    /* JADX INFO: renamed from: c */
    public static final JsonDeserializer<Float> f83425c = new JsonDeserializer() { // from class: kq.f
        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return Float.valueOf(C15575i.m80019h(jsonElement) ? LlmConfig.TEMPERATURE_MIN : jsonElement.getAsFloat());
        }
    };

    /* JADX INFO: renamed from: d */
    public static final JsonDeserializer<Double> f83426d = new JsonDeserializer() { // from class: kq.g
        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return Double.valueOf(C15575i.m80019h(jsonElement) ? 0.0d : jsonElement.getAsDouble());
        }
    };

    /* JADX INFO: renamed from: e */
    public static final JsonDeserializer<Long> f83427e = new JsonDeserializer() { // from class: kq.h
        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return Long.valueOf(C15575i.m80019h(jsonElement) ? 0L : jsonElement.getAsLong());
        }
    };

    /* JADX INFO: renamed from: kq.i$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final Gson f83428a = C15575i.m80020i();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m80012a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return jsonElement instanceof JsonPrimitive ? jsonElement.getAsString() : jsonElement.toString();
    }

    /* JADX INFO: renamed from: g */
    public static Gson m80018g() {
        return a.f83428a;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m80019h(JsonElement jsonElement) {
        try {
            String asString = jsonElement.getAsString();
            return "".equals(asString) || "null".equals(asString);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static Gson m80020i() {
        GsonBuilder gsonBuilderRegisterTypeAdapter = new GsonBuilder().disableHtmlEscaping().registerTypeAdapter(String.class, f83423a);
        JsonDeserializer<Integer> jsonDeserializer = f83424b;
        GsonBuilder gsonBuilderRegisterTypeAdapter2 = gsonBuilderRegisterTypeAdapter.registerTypeAdapter(Integer.TYPE, jsonDeserializer).registerTypeAdapter(Integer.class, jsonDeserializer);
        JsonDeserializer<Float> jsonDeserializer2 = f83425c;
        GsonBuilder gsonBuilderRegisterTypeAdapter3 = gsonBuilderRegisterTypeAdapter2.registerTypeAdapter(Float.TYPE, jsonDeserializer2).registerTypeAdapter(Float.class, jsonDeserializer2);
        JsonDeserializer<Double> jsonDeserializer3 = f83426d;
        GsonBuilder gsonBuilderRegisterTypeAdapter4 = gsonBuilderRegisterTypeAdapter3.registerTypeAdapter(Double.TYPE, jsonDeserializer3).registerTypeAdapter(Double.class, jsonDeserializer3);
        JsonDeserializer<Long> jsonDeserializer4 = f83427e;
        return gsonBuilderRegisterTypeAdapter4.registerTypeAdapter(Long.TYPE, jsonDeserializer4).registerTypeAdapter(Long.class, jsonDeserializer4).create();
    }

    /* JADX INFO: renamed from: j */
    public static String m80021j(Object obj) {
        return m80018g().toJson(obj);
    }
}
