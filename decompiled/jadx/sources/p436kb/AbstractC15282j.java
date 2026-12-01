package p436kb;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p513ob.InterfaceC16738f;
import sb.AbstractC18453i;

/* JADX INFO: renamed from: kb.j */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15282j<T extends Entry> extends AbstractC15283k<T> implements InterfaceC16738f<T> {

    /* JADX INFO: renamed from: B */
    public int f82674B;

    /* JADX INFO: renamed from: C */
    public Drawable f82675C;

    /* JADX INFO: renamed from: D */
    public int f82676D;

    /* JADX INFO: renamed from: E */
    public float f82677E;

    /* JADX INFO: renamed from: F */
    public boolean f82678F;

    public AbstractC15282j(List<T> list, String str) {
        super(list, str);
        this.f82674B = Color.rgb(140, 234, 255);
        this.f82676D = 85;
        this.f82677E = 2.5f;
        this.f82678F = false;
    }

    @Override // p513ob.InterfaceC16738f
    /* JADX INFO: renamed from: M */
    public int mo79115M() {
        return this.f82674B;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m79116Q0(boolean z10) {
        this.f82678F = z10;
    }

    /* JADX INFO: renamed from: R0 */
    public void m79117R0(int i10) {
        this.f82676D = i10;
    }

    /* JADX INFO: renamed from: S0 */
    public void m79118S0(int i10) {
        this.f82674B = i10;
        this.f82675C = null;
    }

    /* JADX INFO: renamed from: T0 */
    public void m79119T0(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 0.0f;
        }
        if (f10 > 10.0f) {
            f10 = 10.0f;
        }
        this.f82677E = AbstractC18453i.m89520e(f10);
    }

    @Override // p513ob.InterfaceC16738f
    /* JADX INFO: renamed from: c */
    public int mo79120c() {
        return this.f82676D;
    }

    @Override // p513ob.InterfaceC16738f
    /* JADX INFO: renamed from: e0 */
    public boolean mo79121e0() {
        return this.f82678F;
    }

    @Override // p513ob.InterfaceC16738f
    /* JADX INFO: renamed from: g */
    public float mo79122g() {
        return this.f82677E;
    }

    @Override // p513ob.InterfaceC16738f
    /* JADX INFO: renamed from: p */
    public Drawable mo79123p() {
        return this.f82675C;
    }
}
