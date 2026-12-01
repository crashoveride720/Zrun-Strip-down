package p412jb;

import android.graphics.DashPathEffect;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import lb.AbstractC15676e;
import lb.C15672a;
import sb.AbstractC18453i;

/* JADX INFO: renamed from: jb.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14806a extends AbstractC14807b {

    /* JADX INFO: renamed from: g */
    public AbstractC15676e f80594g;

    /* JADX INFO: renamed from: n */
    public int f80601n;

    /* JADX INFO: renamed from: o */
    public int f80602o;

    /* JADX INFO: renamed from: z */
    public List<C14812g> f80613z;

    /* JADX INFO: renamed from: h */
    public int f80595h = -7829368;

    /* JADX INFO: renamed from: i */
    public float f80596i = 1.0f;

    /* JADX INFO: renamed from: j */
    public int f80597j = -7829368;

    /* JADX INFO: renamed from: k */
    public float f80598k = 1.0f;

    /* JADX INFO: renamed from: l */
    public float[] f80599l = new float[0];

    /* JADX INFO: renamed from: m */
    public float[] f80600m = new float[0];

    /* JADX INFO: renamed from: p */
    public int f80603p = 6;

    /* JADX INFO: renamed from: q */
    public float f80604q = 1.0f;

    /* JADX INFO: renamed from: r */
    public boolean f80605r = false;

    /* JADX INFO: renamed from: s */
    public boolean f80606s = false;

    /* JADX INFO: renamed from: t */
    public boolean f80607t = true;

    /* JADX INFO: renamed from: u */
    public boolean f80608u = true;

    /* JADX INFO: renamed from: v */
    public boolean f80609v = true;

    /* JADX INFO: renamed from: w */
    public boolean f80610w = false;

    /* JADX INFO: renamed from: x */
    public DashPathEffect f80611x = null;

    /* JADX INFO: renamed from: y */
    public DashPathEffect f80612y = null;

    /* JADX INFO: renamed from: A */
    public boolean f80585A = false;

    /* JADX INFO: renamed from: B */
    public boolean f80586B = true;

    /* JADX INFO: renamed from: C */
    public float f80587C = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: D */
    public float f80588D = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: E */
    public boolean f80589E = false;

    /* JADX INFO: renamed from: F */
    public boolean f80590F = false;

    /* JADX INFO: renamed from: G */
    public float f80591G = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: H */
    public float f80592H = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: I */
    public float f80593I = LlmConfig.TEMPERATURE_MIN;

    public AbstractC14806a() {
        this.f80618e = AbstractC18453i.m89520e(10.0f);
        this.f80615b = AbstractC18453i.m89520e(5.0f);
        this.f80616c = AbstractC18453i.m89520e(5.0f);
        this.f80613z = new ArrayList();
    }

    /* JADX INFO: renamed from: A */
    public boolean m76753A() {
        return this.f80585A;
    }

    /* JADX INFO: renamed from: B */
    public boolean m76754B() {
        return this.f80606s;
    }

    /* JADX INFO: renamed from: C */
    public boolean m76755C() {
        return this.f80605r;
    }

    /* JADX INFO: renamed from: D */
    public void m76756D(float f10) {
        this.f80590F = true;
        this.f80591G = f10;
        this.f80593I = Math.abs(f10 - this.f80592H);
    }

    /* JADX INFO: renamed from: E */
    public void m76757E(float f10) {
        this.f80589E = true;
        this.f80592H = f10;
        this.f80593I = Math.abs(this.f80591G - f10);
    }

    /* JADX INFO: renamed from: F */
    public void m76758F(boolean z10) {
        this.f80608u = z10;
    }

    /* JADX INFO: renamed from: G */
    public void m76759G(boolean z10) {
        this.f80607t = z10;
    }

    /* JADX INFO: renamed from: H */
    public void m76760H(int i10) {
        this.f80595h = i10;
    }

    /* JADX INFO: renamed from: I */
    public void m76761I(int i10) {
        if (i10 > 25) {
            i10 = 25;
        }
        if (i10 < 2) {
            i10 = 2;
        }
        this.f80603p = i10;
        this.f80606s = false;
    }

    /* JADX INFO: renamed from: J */
    public void m76762J(int i10, boolean z10) {
        m76761I(i10);
        this.f80606s = z10;
    }

    /* JADX INFO: renamed from: K */
    public void m76763K(float f10) {
        this.f80588D = f10;
    }

    /* JADX INFO: renamed from: L */
    public void m76764L(float f10) {
        this.f80587C = f10;
    }

    /* JADX INFO: renamed from: M */
    public void m76765M(AbstractC15676e abstractC15676e) {
        if (abstractC15676e == null) {
            this.f80594g = new C15672a(this.f80602o);
        } else {
            this.f80594g = abstractC15676e;
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo76766i(float f10, float f11) {
        float f12 = this.f80589E ? this.f80592H : f10 - this.f80587C;
        float f13 = this.f80590F ? this.f80591G : f11 + this.f80588D;
        if (Math.abs(f13 - f12) == LlmConfig.TEMPERATURE_MIN) {
            f13 += 1.0f;
            f12 -= 1.0f;
        }
        this.f80592H = f12;
        this.f80591G = f13;
        this.f80593I = Math.abs(f13 - f12);
    }

    /* JADX INFO: renamed from: j */
    public int m76767j() {
        return this.f80597j;
    }

    /* JADX INFO: renamed from: k */
    public DashPathEffect m76768k() {
        return this.f80611x;
    }

    /* JADX INFO: renamed from: l */
    public float m76769l() {
        return this.f80598k;
    }

    /* JADX INFO: renamed from: m */
    public String m76770m(int i10) {
        return (i10 < 0 || i10 >= this.f80599l.length) ? "" : m76778u().m80382a(this.f80599l[i10], this);
    }

    /* JADX INFO: renamed from: n */
    public float m76771n() {
        return this.f80604q;
    }

    /* JADX INFO: renamed from: o */
    public int m76772o() {
        return this.f80595h;
    }

    /* JADX INFO: renamed from: p */
    public DashPathEffect m76773p() {
        return this.f80612y;
    }

    /* JADX INFO: renamed from: q */
    public float m76774q() {
        return this.f80596i;
    }

    /* JADX INFO: renamed from: r */
    public int m76775r() {
        return this.f80603p;
    }

    /* JADX INFO: renamed from: s */
    public List<C14812g> m76776s() {
        return this.f80613z;
    }

    /* JADX INFO: renamed from: t */
    public String m76777t() {
        String str = "";
        for (int i10 = 0; i10 < this.f80599l.length; i10++) {
            String strM76770m = m76770m(i10);
            if (strM76770m != null && str.length() < strM76770m.length()) {
                str = strM76770m;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: u */
    public AbstractC15676e m76778u() {
        AbstractC15676e abstractC15676e = this.f80594g;
        if (abstractC15676e == null || ((abstractC15676e instanceof C15672a) && ((C15672a) abstractC15676e).m80379h() != this.f80602o)) {
            this.f80594g = new C15672a(this.f80602o);
        }
        return this.f80594g;
    }

    /* JADX INFO: renamed from: v */
    public boolean m76779v() {
        return this.f80610w && this.f80601n > 0;
    }

    /* JADX INFO: renamed from: w */
    public boolean m76780w() {
        return this.f80608u;
    }

    /* JADX INFO: renamed from: x */
    public boolean m76781x() {
        return this.f80586B;
    }

    /* JADX INFO: renamed from: y */
    public boolean m76782y() {
        return this.f80607t;
    }

    /* JADX INFO: renamed from: z */
    public boolean m76783z() {
        return this.f80609v;
    }
}
