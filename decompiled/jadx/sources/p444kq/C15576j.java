package p444kq;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: kq.j */
/* JADX INFO: loaded from: classes6.dex */
public class C15576j {

    /* JADX INFO: renamed from: a */
    public final StringBuilder f83429a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public final List<a> f83430b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final String f83431c;

    /* JADX INFO: renamed from: kq.j$a */
    public enum a {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public C15576j(int i10) {
        char[] cArr = new char[i10];
        Arrays.fill(cArr, ' ');
        this.f83431c = new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public C15576j m80022a() throws JSONException {
        return m80031j(a.EMPTY_ARRAY, "[");
    }

    /* JADX INFO: renamed from: b */
    public final void m80023b() throws JSONException {
        a aVarM80032k = m80032k();
        if (aVarM80032k == a.NONEMPTY_OBJECT) {
            this.f83429a.append(',');
        } else if (aVarM80032k != a.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        m80029h();
        m80033l(a.DANGLING_KEY);
    }

    /* JADX INFO: renamed from: c */
    public final void m80024c() throws JSONException {
        if (this.f83430b.isEmpty()) {
            return;
        }
        a aVarM80032k = m80032k();
        if (aVarM80032k == a.EMPTY_ARRAY) {
            m80033l(a.NONEMPTY_ARRAY);
            m80029h();
        } else if (aVarM80032k == a.NONEMPTY_ARRAY) {
            this.f83429a.append(',');
            m80029h();
        } else if (aVarM80032k == a.DANGLING_KEY) {
            this.f83429a.append(this.f83431c == null ? SystemInfoUtil.COLON : ": ");
            m80033l(a.NONEMPTY_OBJECT);
        } else if (aVarM80032k != a.NULL) {
            throw new JSONException("Nesting problem");
        }
    }

    /* JADX INFO: renamed from: d */
    public C15576j m80025d(a aVar, a aVar2, String str) throws JSONException {
        a aVarM80032k = m80032k();
        if (aVarM80032k != aVar2 && aVarM80032k != aVar) {
            throw new JSONException("Nesting problem");
        }
        List<a> list = this.f83430b;
        list.remove(list.size() - 1);
        if (aVarM80032k == aVar2) {
            m80029h();
        }
        this.f83429a.append(str);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C15576j m80026e() throws JSONException {
        return m80025d(a.EMPTY_ARRAY, a.NONEMPTY_ARRAY, "]");
    }

    /* JADX INFO: renamed from: f */
    public C15576j m80027f() throws JSONException {
        return m80025d(a.EMPTY_OBJECT, a.NONEMPTY_OBJECT, "}");
    }

    /* JADX INFO: renamed from: g */
    public C15576j m80028g(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Names must be non-null");
        }
        m80023b();
        m80034m(str);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m80029h() {
        if (this.f83431c == null) {
            return;
        }
        this.f83429a.append("\n");
        for (int i10 = 0; i10 < this.f83430b.size(); i10++) {
            this.f83429a.append(this.f83431c);
        }
    }

    /* JADX INFO: renamed from: i */
    public C15576j m80030i() throws JSONException {
        return m80031j(a.EMPTY_OBJECT, "{");
    }

    /* JADX INFO: renamed from: j */
    public C15576j m80031j(a aVar, String str) throws JSONException {
        if (this.f83430b.isEmpty() && this.f83429a.length() > 0) {
            throw new JSONException("Nesting problem: multiple top-level roots");
        }
        m80024c();
        this.f83430b.add(aVar);
        this.f83429a.append(str);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final a m80032k() throws JSONException {
        if (this.f83430b.isEmpty()) {
            throw new JSONException("Nesting problem");
        }
        List<a> list = this.f83430b;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: l */
    public final void m80033l(a aVar) {
        List<a> list = this.f83430b;
        list.set(list.size() - 1, aVar);
    }

    /* JADX INFO: renamed from: m */
    public final void m80034m(String str) {
        this.f83429a.append("\"");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\f') {
                this.f83429a.append("\\f");
            } else if (cCharAt == '\r') {
                this.f83429a.append("\\r");
            } else if (cCharAt != '\"' && cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        this.f83429a.append("\\b");
                        break;
                    case '\t':
                        this.f83429a.append("\\t");
                        break;
                    case '\n':
                        this.f83429a.append("\\n");
                        break;
                    default:
                        StringBuilder sb2 = this.f83429a;
                        if (cCharAt <= 31) {
                            sb2.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                        } else {
                            sb2.append(cCharAt);
                        }
                        break;
                }
            } else {
                StringBuilder sb3 = this.f83429a;
                sb3.append('\\');
                sb3.append(cCharAt);
            }
        }
        this.f83429a.append("\"");
    }

    /* JADX INFO: renamed from: n */
    public C15576j m80035n(Object obj) throws JSONException {
        if (this.f83430b.isEmpty()) {
            throw new JSONException("Nesting problem");
        }
        if (obj instanceof JSONArray) {
            m80038q((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            m80039r((JSONObject) obj);
            return this;
        }
        if (obj instanceof Collection) {
            m80036o((Collection) obj);
            return this;
        }
        if (obj instanceof Map) {
            m80037p((Map) obj);
            return this;
        }
        m80024c();
        if (obj == null || (obj instanceof Boolean) || obj == JSONObject.NULL) {
            this.f83429a.append(obj);
            return this;
        }
        if (obj instanceof Number) {
            this.f83429a.append(JSONObject.numberToString((Number) obj));
            return this;
        }
        m80034m(obj.toString());
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C15576j m80036o(Collection<?> collection) throws JSONException {
        m80022a();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            m80035n(it.next());
        }
        m80026e();
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C15576j m80037p(Map<?, ?> map) throws JSONException {
        m80030i();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            m80028g(entry.getKey().toString()).m80035n(entry.getValue());
        }
        m80027f();
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C15576j m80038q(JSONArray jSONArray) throws JSONException {
        m80022a();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            m80035n(jSONArray.opt(i10));
        }
        m80026e();
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C15576j m80039r(JSONObject jSONObject) throws JSONException {
        m80030i();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String string = itKeys.next().toString();
            m80028g(string).m80035n(jSONObject.opt(string));
        }
        m80027f();
        return this;
    }

    public String toString() {
        if (this.f83429a.length() == 0) {
            return null;
        }
        return this.f83429a.toString();
    }
}
