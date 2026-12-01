package com.baidu.platform.comapi.wnplatform.p210e.p211f;

import com.baidu.p055ar.util.SystemInfoUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.e.f.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7805a {

    /* JADX INFO: renamed from: a */
    private StringBuilder f38069a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    private boolean f38070b = false;

    /* JADX INFO: renamed from: c */
    private void m42037c() {
        this.f38070b = false;
    }

    /* JADX INFO: renamed from: a */
    public C7805a m42041a(Object obj) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (obj instanceof Byte) {
                return m42039a((int) number.byteValue());
            }
            if (obj instanceof Short) {
                return m42039a((int) number.shortValue());
            }
            if (obj instanceof Integer) {
                return m42039a(number.intValue());
            }
            if (obj instanceof Long) {
                return m42040a(number.longValue());
            }
            if (obj instanceof Float) {
                return m42038a(number.floatValue());
            }
            if (obj instanceof Double) {
                return m42038a(number.doubleValue());
            }
        }
        return m42044b(obj.toString());
    }

    /* JADX INFO: renamed from: b */
    public C7805a m42044b(String str) {
        m42035a();
        this.f38069a.append(JSONObject.quote(str));
        m42036b();
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C7805a m42045d() {
        this.f38069a.append("}");
        m42036b();
        return this;
    }

    /* JADX INFO: renamed from: e */
    public String m42046e() {
        return this.f38069a.toString();
    }

    /* JADX INFO: renamed from: f */
    public C7805a m42047f() {
        m42035a();
        this.f38069a.append("{");
        m42037c();
        return this;
    }

    public String toString() {
        return m42046e();
    }

    /* JADX INFO: renamed from: b */
    private void m42036b() {
        this.f38070b = true;
    }

    /* JADX INFO: renamed from: a */
    public C7805a m42043a(boolean z10) {
        m42035a();
        this.f38069a.append(z10);
        m42036b();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7805a m42039a(int i10) {
        m42035a();
        this.f38069a.append(i10);
        m42036b();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7805a m42040a(long j10) {
        m42035a();
        this.f38069a.append(j10);
        m42036b();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7805a m42038a(double d10) {
        m42035a();
        this.f38069a.append(String.format("%f", Double.valueOf(d10)));
        m42036b();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7805a m42042a(String str) {
        m42035a();
        this.f38069a.append(JSONObject.quote(str));
        this.f38069a.append(SystemInfoUtil.COLON);
        m42037c();
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m42035a() {
        if (this.f38070b) {
            this.f38069a.append(SystemInfoUtil.COMMA);
        }
    }
}
