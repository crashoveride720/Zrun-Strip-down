package com.baidu.platform.comapi.util;

import com.baidu.p055ar.util.SystemInfoUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JsonBuilder {

    /* JADX INFO: renamed from: a */
    private StringBuilder f37230a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    private boolean f37231b = false;

    /* JADX INFO: renamed from: a */
    private void m40956a() {
        if (this.f37231b) {
            this.f37230a.append(SystemInfoUtil.COMMA);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m40957b() {
        this.f37231b = true;
    }

    /* JADX INFO: renamed from: c */
    private void m40958c() {
        this.f37231b = false;
    }

    public JsonBuilder arrayValue() {
        m40956a();
        this.f37230a.append("[");
        m40958c();
        return this;
    }

    public JsonBuilder endArrayValue() {
        this.f37230a.append("]");
        m40957b();
        return this;
    }

    public JsonBuilder endObject() {
        this.f37230a.append("}");
        m40957b();
        return this;
    }

    public String getJson() {
        return this.f37230a.toString();
    }

    public JsonBuilder key(String str) {
        m40956a();
        this.f37230a.append(JSONObject.quote(str));
        this.f37230a.append(SystemInfoUtil.COLON);
        m40958c();
        return this;
    }

    public JsonBuilder object() {
        m40956a();
        this.f37230a.append("{");
        m40958c();
        return this;
    }

    public JsonBuilder objectValue(String str) {
        m40956a();
        this.f37230a.append(str);
        m40957b();
        return this;
    }

    public JsonBuilder putObjectValue(String str, String str2) {
        if (str2 != null) {
            key(str).objectValue(str2);
        }
        return this;
    }

    public JsonBuilder putStringValue(String str, String str2) {
        if (str2 != null) {
            key(str).value(str2);
        }
        return this;
    }

    public void reset() {
        this.f37230a.setLength(0);
        this.f37231b = false;
    }

    public String toString() {
        return getJson();
    }

    public JsonBuilder value(Object obj) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (obj instanceof Byte) {
                return value((int) number.byteValue());
            }
            if (obj instanceof Short) {
                return value((int) number.shortValue());
            }
            if (obj instanceof Integer) {
                return value(number.intValue());
            }
            if (obj instanceof Long) {
                return value(number.longValue());
            }
            if (obj instanceof Float) {
                return value(number.floatValue());
            }
            if (obj instanceof Double) {
                return value(number.doubleValue());
            }
        }
        return value(obj.toString());
    }

    public JsonBuilder valueDirect(String str) {
        m40956a();
        this.f37230a.append(str);
        m40957b();
        return this;
    }

    public JsonBuilder value(int i10) {
        m40956a();
        this.f37230a.append(i10);
        m40957b();
        return this;
    }

    public JsonBuilder value(long j10) {
        m40956a();
        this.f37230a.append(j10);
        m40957b();
        return this;
    }

    public JsonBuilder value(double d10) {
        m40956a();
        this.f37230a.append(String.valueOf(d10));
        m40957b();
        return this;
    }

    public JsonBuilder value(String str) {
        m40956a();
        this.f37230a.append(JSONObject.quote(str));
        m40957b();
        return this;
    }

    public JsonBuilder value(boolean z10) {
        m40956a();
        this.f37230a.append(z10);
        m40957b();
        return this;
    }
}
