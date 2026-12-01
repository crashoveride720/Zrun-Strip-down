package p348g7;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Iterator;
import java.util.Map;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p765yn.C20771a0;

/* JADX INFO: renamed from: g7.u */
/* JADX INFO: loaded from: classes.dex */
public class C13898u<K, V> {

    /* JADX INFO: renamed from: a */
    public final long f77218a;

    /* JADX INFO: renamed from: b */
    public final Map<K, V> f77219b = C13875c.m73619b(0, LlmConfig.TEMPERATURE_MIN, 3, null);

    /* JADX INFO: renamed from: c */
    public long f77220c;

    public C13898u(long j10) {
        this.f77218a = j10;
        if (j10 > 0) {
            return;
        }
        C16412h0.m82600a("maxSize <= 0");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final void m73684a() {
        m73694k(-1L);
    }

    /* JADX INFO: renamed from: b */
    public void mo73685b(K k10, V v10, V v11) {
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final V m73686c(K k10) {
        return this.f77219b.get(k10);
    }

    /* JADX INFO: renamed from: d */
    public final long m73687d() {
        return this.f77218a;
    }

    /* JADX INFO: renamed from: e */
    public final long m73688e() {
        if (this.f77220c == -1) {
            this.f77220c = m73690g();
        }
        return this.f77220c;
    }

    /* JADX INFO: renamed from: f */
    public final V m73689f(K k10, V v10) {
        V vPut = this.f77219b.put(k10, v10);
        this.f77220c = m73688e() + m73692i(k10, v10);
        if (vPut != null) {
            this.f77220c = m73688e() - m73692i(k10, vPut);
            mo73685b(k10, vPut, v10);
        }
        m73694k(this.f77218a);
        return vPut;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final long m73690g() {
        Iterator<T> it = this.f77219b.entrySet().iterator();
        long jM73692i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jM73692i += m73692i(entry.getKey(), entry.getValue());
        }
        return jM73692i;
    }

    /* JADX INFO: renamed from: h */
    public final V m73691h(K k10) {
        V vRemove = this.f77219b.remove(k10);
        if (vRemove != null) {
            this.f77220c = m73688e() - m73692i(k10, vRemove);
            mo73685b(k10, vRemove, null);
        }
        return vRemove;
    }

    /* JADX INFO: renamed from: i */
    public final long m73692i(K k10, V v10) throws Exception {
        try {
            long jMo73693j = mo73693j(k10, v10);
            if (jMo73693j >= 0) {
                return jMo73693j;
            }
            throw new IllegalStateException(("sizeOf(" + k10 + ", " + v10 + ") returned a negative value: " + jMo73693j).toString());
        } catch (Exception e10) {
            this.f77220c = -1L;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: j */
    public long mo73693j(K k10, V v10) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final void m73694k(long j10) {
        while (m73688e() > j10) {
            if (this.f77219b.isEmpty()) {
                if (m73688e() == 0) {
                    return;
                }
                C18248r0.m88772a("sizeOf() is returning inconsistent values");
                return;
            } else {
                Map.Entry entry = (Map.Entry) C20771a0.m97531W(this.f77219b.entrySet());
                Object key = entry.getKey();
                Object value = entry.getValue();
                this.f77219b.remove(key);
                this.f77220c = m73688e() - m73692i(key, value);
                mo73685b(key, value, null);
            }
        }
    }
}
