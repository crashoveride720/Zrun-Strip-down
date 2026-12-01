package p602rb;

import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import gb.C13929a;
import p436kb.AbstractC15279g;
import p494nb.InterfaceC16446b;
import p513ob.InterfaceC16734b;
import p513ob.InterfaceC16736d;
import sb.C18454j;

/* JADX INFO: renamed from: rb.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18032c extends AbstractC18033d {

    /* JADX INFO: renamed from: g */
    public a f92630g;

    /* JADX INFO: renamed from: rb.c$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public int f92631a;

        /* JADX INFO: renamed from: b */
        public int f92632b;

        /* JADX INFO: renamed from: c */
        public int f92633c;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public void m87920a(InterfaceC16446b interfaceC16446b, InterfaceC16734b interfaceC16734b) {
            float fMax = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min(1.0f, AbstractC18032c.this.f92635b.m73708c()));
            float lowestVisibleX = interfaceC16446b.getLowestVisibleX();
            float highestVisibleX = interfaceC16446b.getHighestVisibleX();
            T tMo79093Q = interfaceC16734b.mo79093Q(lowestVisibleX, Float.NaN, AbstractC15279g.a.DOWN);
            T tMo79093Q2 = interfaceC16734b.mo79093Q(highestVisibleX, Float.NaN, AbstractC15279g.a.UP);
            this.f92631a = tMo79093Q == 0 ? 0 : interfaceC16734b.mo79097e(tMo79093Q);
            int iMo79097e = tMo79093Q2 != 0 ? interfaceC16734b.mo79097e(tMo79093Q2) : 0;
            this.f92632b = iMo79097e;
            this.f92633c = (int) ((iMo79097e - this.f92631a) * fMax);
        }
    }

    public AbstractC18032c(C13929a c13929a, C18454j c18454j) {
        super(c13929a, c18454j);
        this.f92630g = new a();
    }

    /* JADX INFO: renamed from: h */
    public boolean m87918h(Entry entry, InterfaceC16734b interfaceC16734b) {
        return entry != null && ((float) interfaceC16734b.mo79097e(entry)) < ((float) interfaceC16734b.mo79101v0()) * this.f92635b.m73708c();
    }

    /* JADX INFO: renamed from: i */
    public boolean m87919i(InterfaceC16736d interfaceC16736d) {
        if (interfaceC16736d.isVisible()) {
            return interfaceC16736d.mo79043F() || interfaceC16736d.mo79050W();
        }
        return false;
    }
}
