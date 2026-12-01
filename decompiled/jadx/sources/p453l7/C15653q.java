package p453l7;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Collections;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.q */
/* JADX INFO: loaded from: classes.dex */
public class C15653q<K, A> extends AbstractC15637a<K, A> {

    /* JADX INFO: renamed from: i */
    public final A f83712i;

    public C15653q(C19679c<A> c19679c, A a10) {
        super(Collections.EMPTY_LIST);
        m80264o(c19679c);
        this.f83712i = a10;
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: c */
    public float mo80252c() {
        return 1.0f;
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: h */
    public A mo80257h() {
        C19679c<A> c19679c = this.f83649e;
        A a10 = this.f83712i;
        return c19679c.m94152b(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, a10, a10, m80255f(), m80255f(), m80255f());
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: i */
    public A mo80258i(C19677a<K> c19677a, float f10) {
        return mo80257h();
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: l */
    public void mo80261l() {
        if (this.f83649e != null) {
            super.mo80261l();
        }
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: n */
    public void mo80263n(float f10) {
        this.f83648d = f10;
    }

    public C15653q(C19679c<A> c19679c) {
        this(c19679c, null);
    }
}
