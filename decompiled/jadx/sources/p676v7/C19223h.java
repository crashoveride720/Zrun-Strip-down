package p676v7;

import com.zijun.voicelib.llm.LlmConfig;
import p566q1.C17547q;
import p614rp.C18248r0;

/* JADX INFO: renamed from: v7.h */
/* JADX INFO: loaded from: classes.dex */
public class C19223h {

    /* JADX INFO: renamed from: a */
    public final String[] f97154a = new String[5];

    /* JADX INFO: renamed from: b */
    public final long[] f97155b = new long[5];

    /* JADX INFO: renamed from: c */
    public int f97156c = 0;

    /* JADX INFO: renamed from: d */
    public int f97157d = 0;

    /* JADX INFO: renamed from: a */
    public void m92801a(String str) {
        int i10 = this.f97156c;
        if (i10 == 5) {
            this.f97157d++;
            return;
        }
        this.f97154a[i10] = str;
        this.f97155b[i10] = System.nanoTime();
        C17547q.m85597a(str);
        this.f97156c++;
    }

    /* JADX INFO: renamed from: b */
    public float m92802b(String str) {
        int i10 = this.f97157d;
        if (i10 > 0) {
            this.f97157d = i10 - 1;
            return LlmConfig.TEMPERATURE_MIN;
        }
        int i11 = this.f97156c - 1;
        this.f97156c = i11;
        if (i11 == -1) {
            C18248r0.m88772a("Can't end trace section. There are none.");
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (str.equals(this.f97154a[i11])) {
            C17547q.m85598b();
            return (System.nanoTime() - this.f97155b[this.f97156c]) / 1000000.0f;
        }
        C19222g.m92800a("Unbalanced trace call ", str, ". Expected ", this.f97154a[this.f97156c], ".");
        return LlmConfig.TEMPERATURE_MIN;
    }
}
