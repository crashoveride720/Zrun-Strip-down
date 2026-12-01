package p444kq;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;
import p765yn.C20804s;

/* JADX INFO: renamed from: kq.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C15577k {
    /* JADX INFO: renamed from: a */
    public static final Object m80041a(JsonElement jsonElement) {
        jsonElement.getClass();
        if (jsonElement instanceof JsonObject) {
            return m80044d((JsonObject) jsonElement);
        }
        if (jsonElement instanceof JsonArray) {
            return m80043c((JsonArray) jsonElement);
        }
        if (jsonElement instanceof JsonPrimitive) {
            return m80042b((JsonPrimitive) jsonElement);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m80042b(JsonPrimitive jsonPrimitive) {
        Object objValueOf;
        jsonPrimitive.getClass();
        if (jsonPrimitive.isNumber()) {
            Number asNumber = jsonPrimitive.getAsNumber();
            asNumber.getClass();
            objValueOf = m80045e(asNumber);
        } else {
            objValueOf = jsonPrimitive.isBoolean() ? Boolean.valueOf(jsonPrimitive.getAsBoolean()) : jsonPrimitive.getAsString();
        }
        objValueOf.getClass();
        return objValueOf;
    }

    /* JADX INFO: renamed from: c */
    public static final List<Object> m80043c(JsonArray jsonArray) {
        jsonArray.getClass();
        ArrayList arrayList = new ArrayList(C20804s.m97735v(jsonArray, 10));
        for (JsonElement jsonElement : jsonArray) {
            jsonElement.getClass();
            arrayList.add(m80041a(jsonElement));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final Map<String, Object> m80044d(JsonObject jsonObject) {
        jsonObject.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            entry.getClass();
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            value.getClass();
            linkedHashMap.put(key, m80041a(value));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public static final Number m80045e(Number number) {
        number.getClass();
        if (!(number instanceof LazilyParsedNumber)) {
            return number;
        }
        LazilyParsedNumber lazilyParsedNumber = (LazilyParsedNumber) number;
        String string = lazilyParsedNumber.toString();
        string.getClass();
        if (C19614g0.m93895a0(string, ".", false, 2, null)) {
            double dDoubleValue = lazilyParsedNumber.doubleValue();
            return C15526s.m79938b(String.valueOf(dDoubleValue), string) ? Double.valueOf(dDoubleValue) : new BigDecimal(string);
        }
        long jLongValue = lazilyParsedNumber.longValue();
        return C15526s.m79938b(String.valueOf(jLongValue), string) ? Long.valueOf(jLongValue) : new BigInteger(string);
    }
}
