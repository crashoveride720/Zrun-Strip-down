package p278d8;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: d8.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13035l {

    /* JADX INFO: renamed from: a */
    public static final Map f73502a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static Gson m70197a() {
        return new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
    }

    /* JADX INFO: renamed from: b */
    public static Object m70198b(Gson gson, String str, Class cls) {
        return gson.fromJson(str, cls);
    }

    /* JADX INFO: renamed from: c */
    public static Object m70199c(String str, Class cls) {
        return m70198b(m70202f(), str, cls);
    }

    /* JADX INFO: renamed from: d */
    public static String m70200d(Gson gson, Object obj) {
        return gson.toJson(obj);
    }

    /* JADX INFO: renamed from: e */
    public static String m70201e(Object obj) {
        return m70200d(m70202f(), obj);
    }

    /* JADX INFO: renamed from: f */
    public static Gson m70202f() {
        Map map = f73502a;
        Gson gson = (Gson) map.get("delegateGson");
        if (gson != null) {
            return gson;
        }
        Gson gson2 = (Gson) map.get("defaultGson");
        if (gson2 != null) {
            return gson2;
        }
        Gson gsonM70197a = m70197a();
        map.put("defaultGson", gsonM70197a);
        return gsonM70197a;
    }

    /* JADX INFO: renamed from: g */
    public static Gson m70203g() {
        Map map = f73502a;
        Gson gson = (Gson) map.get("logUtilsGson");
        if (gson != null) {
            return gson;
        }
        Gson gsonCreate = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
        map.put("logUtilsGson", gsonCreate);
        return gsonCreate;
    }
}
