package p409j8;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: j8.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C14788j {

    /* JADX INFO: renamed from: a */
    public static final Map<String, Gson> f80536a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static Gson m76650a() {
        return new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m76651b(Gson gson, String str, Class<T> cls) {
        return (T) gson.fromJson(str, (Class) cls);
    }

    /* JADX INFO: renamed from: c */
    public static <T> T m76652c(String str, Class<T> cls) {
        return (T) m76651b(m76653d(), str, cls);
    }

    /* JADX INFO: renamed from: d */
    public static Gson m76653d() {
        Map<String, Gson> map = f80536a;
        Gson gson = map.get("delegateGson");
        if (gson != null) {
            return gson;
        }
        Gson gson2 = map.get("defaultGson");
        if (gson2 != null) {
            return gson2;
        }
        Gson gsonM76650a = m76650a();
        map.put("defaultGson", gsonM76650a);
        return gsonM76650a;
    }

    /* JADX INFO: renamed from: e */
    public static Gson m76654e() {
        Map<String, Gson> map = f80536a;
        Gson gson = map.get("logUtilsGson");
        if (gson != null) {
            return gson;
        }
        Gson gsonCreate = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
        map.put("logUtilsGson", gsonCreate);
        return gsonCreate;
    }

    /* JADX INFO: renamed from: f */
    public static String m76655f(Gson gson, Object obj) {
        return gson.toJson(obj);
    }

    /* JADX INFO: renamed from: g */
    public static String m76656g(Object obj) {
        return m76655f(m76653d(), obj);
    }
}
