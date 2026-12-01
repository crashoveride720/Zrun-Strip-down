package p436kb;

import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Typeface;
import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;
import lb.AbstractC15676e;
import p412jb.C14810e;
import p412jb.C14814i;
import p513ob.InterfaceC16736d;
import p575qb.C17652a;
import sb.AbstractC18453i;
import sb.C18445a;
import sb.C18449e;

/* JADX INFO: renamed from: kb.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15276d<T extends Entry> implements InterfaceC16736d<T> {

    /* JADX INFO: renamed from: a */
    public List<Integer> f82623a;

    /* JADX INFO: renamed from: b */
    public List<C17652a> f82624b;

    /* JADX INFO: renamed from: c */
    public List<Integer> f82625c;

    /* JADX INFO: renamed from: d */
    public String f82626d;

    /* JADX INFO: renamed from: e */
    public C14814i.a f82627e;

    /* JADX INFO: renamed from: f */
    public boolean f82628f;

    /* JADX INFO: renamed from: g */
    public transient AbstractC15676e f82629g;

    /* JADX INFO: renamed from: h */
    public Typeface f82630h;

    /* JADX INFO: renamed from: i */
    public C14810e.c f82631i;

    /* JADX INFO: renamed from: j */
    public float f82632j;

    /* JADX INFO: renamed from: k */
    public float f82633k;

    /* JADX INFO: renamed from: l */
    public DashPathEffect f82634l;

    /* JADX INFO: renamed from: m */
    public boolean f82635m;

    /* JADX INFO: renamed from: n */
    public boolean f82636n;

    /* JADX INFO: renamed from: o */
    public C18449e f82637o;

    /* JADX INFO: renamed from: p */
    public float f82638p;

    /* JADX INFO: renamed from: q */
    public boolean f82639q;

    public AbstractC15276d() {
        this.f82623a = null;
        this.f82624b = null;
        this.f82625c = null;
        this.f82626d = "DataSet";
        this.f82627e = C14814i.a.LEFT;
        this.f82628f = true;
        this.f82631i = C14810e.c.DEFAULT;
        this.f82632j = Float.NaN;
        this.f82633k = Float.NaN;
        this.f82634l = null;
        this.f82635m = true;
        this.f82636n = true;
        this.f82637o = new C18449e();
        this.f82638p = 17.0f;
        this.f82639q = true;
        this.f82623a = new ArrayList();
        this.f82625c = new ArrayList();
        this.f82623a.add(Integer.valueOf(Color.rgb(140, 234, 255)));
        this.f82625c.add(-16777216);
    }

    /* JADX INFO: renamed from: E0 */
    public void m79042E0() {
        if (this.f82623a == null) {
            this.f82623a = new ArrayList();
        }
        this.f82623a.clear();
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: F */
    public boolean mo79043F() {
        return this.f82635m;
    }

    /* JADX INFO: renamed from: F0 */
    public void m79044F0(int i10) {
        m79042E0();
        this.f82623a.add(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: G0 */
    public void m79045G0(int... iArr) {
        this.f82623a = C18445a.m89482b(iArr);
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: H */
    public C14814i.a mo79046H() {
        return this.f82627e;
    }

    /* JADX INFO: renamed from: H0 */
    public void m79047H0(boolean z10) {
        this.f82635m = z10;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: I */
    public int mo79048I() {
        return this.f82623a.get(0).intValue();
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: T */
    public DashPathEffect mo79049T() {
        return this.f82634l;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: W */
    public boolean mo79050W() {
        return this.f82636n;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: a */
    public void mo79051a(AbstractC15676e abstractC15676e) {
        if (abstractC15676e == null) {
            return;
        }
        this.f82629g = abstractC15676e;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: b0 */
    public float mo79052b0() {
        return this.f82638p;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: c0 */
    public float mo79053c0() {
        return this.f82633k;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: g0 */
    public int mo79054g0(int i10) {
        List<Integer> list = this.f82623a;
        return list.get(i10 % list.size()).intValue();
    }

    @Override // p513ob.InterfaceC16736d
    public boolean isVisible() {
        return this.f82639q;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: j */
    public C14810e.c mo79055j() {
        return this.f82631i;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: j0 */
    public boolean mo79056j0() {
        return this.f82629g == null;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: l */
    public String mo79057l() {
        return this.f82626d;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: q */
    public AbstractC15676e mo79058q() {
        return mo79056j0() ? AbstractC18453i.m89525j() : this.f82629g;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: t */
    public float mo79059t() {
        return this.f82632j;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: w */
    public Typeface mo79060w() {
        return this.f82630h;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: w0 */
    public C18449e mo79061w0() {
        return this.f82637o;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: x */
    public int mo79062x(int i10) {
        List<Integer> list = this.f82625c;
        return list.get(i10 % list.size()).intValue();
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: y */
    public List<Integer> mo79063y() {
        return this.f82623a;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: y0 */
    public boolean mo79064y0() {
        return this.f82628f;
    }

    public AbstractC15276d(String str) {
        this();
        this.f82626d = str;
    }
}
