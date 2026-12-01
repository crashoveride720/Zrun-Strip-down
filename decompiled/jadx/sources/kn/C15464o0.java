package kn;

import java.util.List;
import org.json.JSONArray;
import p467lq.C15836a;
import p610rk.C18163l;
import p687vo.C19614g0;
import p765yn.C20802q;
import p765yn.C20803r;

/* JADX INFO: renamed from: kn.o0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C15464o0 {

    /* JADX INFO: renamed from: a */
    public static final C15464o0 f83275a = new C15464o0();

    /* JADX INFO: renamed from: a */
    public final List<C18163l> m79840a(String str) {
        if (str == null || C19614g0.m93923o0(str)) {
            return C20803r.m97725l();
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            List listM97717d = C20802q.m97717d(jSONArray.length());
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i10);
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 2) {
                    listM97717d.add(new C18163l(jSONArrayOptJSONArray.getDouble(0), jSONArrayOptJSONArray.getDouble(1), jSONArrayOptJSONArray.length() >= 3 ? jSONArrayOptJSONArray.getLong(2) : 0L));
                }
            }
            return C20802q.m97714a(listM97717d);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportTrackCodec").mo80955c(e10, "轨迹解码失败", new Object[0]);
            return C20803r.m97725l();
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m79841b(List<C18163l> list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (C18163l c18163l : list) {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(c18163l.m88476a());
                jSONArray2.put(c18163l.m88477b());
                jSONArray2.put(c18163l.m88478c());
                jSONArray.put(jSONArray2);
            }
            return jSONArray.toString();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportTrackCodec").mo80955c(e10, "轨迹编码失败", new Object[0]);
            return null;
        }
    }
}
