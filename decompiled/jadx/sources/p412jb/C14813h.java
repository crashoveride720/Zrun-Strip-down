package p412jb;

import com.zijun.voicelib.llm.LlmConfig;
import sb.AbstractC18453i;

/* JADX INFO: renamed from: jb.h */
/* JADX INFO: loaded from: classes3.dex */
public class C14813h extends AbstractC14806a {

    /* JADX INFO: renamed from: J */
    public int f80688J = 1;

    /* JADX INFO: renamed from: K */
    public int f80689K = 1;

    /* JADX INFO: renamed from: L */
    public int f80690L = 1;

    /* JADX INFO: renamed from: M */
    public int f80691M = 1;

    /* JADX INFO: renamed from: N */
    public float f80692N = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: O */
    public boolean f80693O = false;

    /* JADX INFO: renamed from: P */
    public a f80694P = a.TOP;

    /* JADX INFO: renamed from: jb.h$a */
    public enum a {
        TOP,
        BOTTOM,
        BOTH_SIDED,
        TOP_INSIDE,
        BOTTOM_INSIDE
    }

    public C14813h() {
        this.f80616c = AbstractC18453i.m89520e(4.0f);
    }

    /* JADX INFO: renamed from: N */
    public float m76827N() {
        return this.f80692N;
    }

    /* JADX INFO: renamed from: O */
    public a m76828O() {
        return this.f80694P;
    }

    /* JADX INFO: renamed from: P */
    public boolean m76829P() {
        return this.f80693O;
    }

    /* JADX INFO: renamed from: Q */
    public void m76830Q(a aVar) {
        this.f80694P = aVar;
    }
}
