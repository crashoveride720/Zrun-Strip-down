package p357h1;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.C0721a;
import androidx.constraintlayout.widget.C0724d;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p039c1.C2086c;
import p342g1.AbstractC13810d;

/* JADX INFO: renamed from: h1.l */
/* JADX INFO: loaded from: classes.dex */
public class C14098l implements Comparable<C14098l> {

    /* JADX INFO: renamed from: D */
    public static String[] f77800D = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: c */
    public int f77806c;

    /* JADX INFO: renamed from: t */
    public C2086c f77823t;

    /* JADX INFO: renamed from: v */
    public float f77825v;

    /* JADX INFO: renamed from: w */
    public float f77826w;

    /* JADX INFO: renamed from: x */
    public float f77827x;

    /* JADX INFO: renamed from: y */
    public float f77828y;

    /* JADX INFO: renamed from: z */
    public float f77829z;

    /* JADX INFO: renamed from: a */
    public float f77804a = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: b */
    public int f77805b = 0;

    /* JADX INFO: renamed from: d */
    public LinkedHashMap<String, C0721a> f77807d = new LinkedHashMap<>();

    /* JADX INFO: renamed from: e */
    public int f77808e = 0;

    /* JADX INFO: renamed from: f */
    public double[] f77809f = new double[18];

    /* JADX INFO: renamed from: g */
    public double[] f77810g = new double[18];

    /* JADX INFO: renamed from: h */
    public float f77811h = 1.0f;

    /* JADX INFO: renamed from: i */
    public boolean f77812i = false;

    /* JADX INFO: renamed from: j */
    public float f77813j = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: k */
    public float f77814k = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: l */
    public float f77815l = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: m */
    public float f77816m = 1.0f;

    /* JADX INFO: renamed from: n */
    public float f77817n = 1.0f;

    /* JADX INFO: renamed from: o */
    public float f77818o = Float.NaN;

    /* JADX INFO: renamed from: p */
    public float f77819p = Float.NaN;

    /* JADX INFO: renamed from: q */
    public float f77820q = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: r */
    public float f77821r = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: s */
    public float f77822s = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: u */
    public int f77824u = 0;

    /* JADX INFO: renamed from: A */
    public float f77801A = Float.NaN;

    /* JADX INFO: renamed from: B */
    public float f77802B = Float.NaN;

    /* JADX INFO: renamed from: C */
    public int f77803C = -1;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public void m74223a(HashMap<String, AbstractC13810d> map, int i10) {
        for (String str : map.keySet()) {
            AbstractC13810d abstractC13810d = map.get(str);
            if (abstractC13810d != null) {
                str.getClass();
                byte b10 = -1;
                switch (str.hashCode()) {
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            b10 = 0;
                        }
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            b10 = 1;
                        }
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            b10 = 2;
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            b10 = 3;
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            b10 = 4;
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            b10 = 5;
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            b10 = 6;
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            b10 = 7;
                        }
                        break;
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            b10 = 8;
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            b10 = 9;
                        }
                        break;
                    case -40300674:
                        if (str.equals(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                            b10 = 10;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b10 = 11;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b10 = 12;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b10 = 13;
                        }
                        break;
                }
                float f10 = LlmConfig.TEMPERATURE_MIN;
                switch (b10) {
                    case 0:
                        if (!Float.isNaN(this.f77815l)) {
                            f10 = this.f77815l;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 1:
                        if (!Float.isNaN(this.f77804a)) {
                            f10 = this.f77804a;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 2:
                        if (!Float.isNaN(this.f77820q)) {
                            f10 = this.f77820q;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 3:
                        if (!Float.isNaN(this.f77821r)) {
                            f10 = this.f77821r;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 4:
                        if (!Float.isNaN(this.f77822s)) {
                            f10 = this.f77822s;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 5:
                        if (!Float.isNaN(this.f77802B)) {
                            f10 = this.f77802B;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 6:
                        abstractC13810d.mo9008b(i10, Float.isNaN(this.f77816m) ? 1.0f : this.f77816m);
                        break;
                    case 7:
                        abstractC13810d.mo9008b(i10, Float.isNaN(this.f77817n) ? 1.0f : this.f77817n);
                        break;
                    case 8:
                        if (!Float.isNaN(this.f77818o)) {
                            f10 = this.f77818o;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 9:
                        if (!Float.isNaN(this.f77819p)) {
                            f10 = this.f77819p;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 10:
                        if (!Float.isNaN(this.f77814k)) {
                            f10 = this.f77814k;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 11:
                        if (!Float.isNaN(this.f77813j)) {
                            f10 = this.f77813j;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 12:
                        if (!Float.isNaN(this.f77801A)) {
                            f10 = this.f77801A;
                        }
                        abstractC13810d.mo9008b(i10, f10);
                        break;
                    case 13:
                        abstractC13810d.mo9008b(i10, Float.isNaN(this.f77811h) ? 1.0f : this.f77811h);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(SystemInfoUtil.COMMA)[1];
                            if (this.f77807d.containsKey(str2)) {
                                C0721a c0721a = this.f77807d.get(str2);
                                if (abstractC13810d instanceof AbstractC13810d.b) {
                                    ((AbstractC13810d.b) abstractC13810d).m73282h(i10, c0721a);
                                } else {
                                    Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i10 + ", value" + c0721a.m3543e() + abstractC13810d);
                                }
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN spline ".concat(str));
                        }
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m74224b(View view) {
        this.f77806c = view.getVisibility();
        this.f77811h = view.getVisibility() != 0 ? LlmConfig.TEMPERATURE_MIN : view.getAlpha();
        this.f77812i = false;
        this.f77813j = view.getElevation();
        this.f77814k = view.getRotation();
        this.f77815l = view.getRotationX();
        this.f77804a = view.getRotationY();
        this.f77816m = view.getScaleX();
        this.f77817n = view.getScaleY();
        this.f77818o = view.getPivotX();
        this.f77819p = view.getPivotY();
        this.f77820q = view.getTranslationX();
        this.f77821r = view.getTranslationY();
        this.f77822s = view.getTranslationZ();
    }

    /* JADX INFO: renamed from: c */
    public void m74225c(C0724d.a aVar) {
        C0724d.d dVar = aVar.f3467c;
        int i10 = dVar.f3572c;
        this.f77805b = i10;
        int i11 = dVar.f3571b;
        this.f77806c = i11;
        this.f77811h = (i11 == 0 || i10 != 0) ? dVar.f3573d : LlmConfig.TEMPERATURE_MIN;
        C0724d.e eVar = aVar.f3470f;
        this.f77812i = eVar.f3588m;
        this.f77813j = eVar.f3589n;
        this.f77814k = eVar.f3577b;
        this.f77815l = eVar.f3578c;
        this.f77804a = eVar.f3579d;
        this.f77816m = eVar.f3580e;
        this.f77817n = eVar.f3581f;
        this.f77818o = eVar.f3582g;
        this.f77819p = eVar.f3583h;
        this.f77820q = eVar.f3585j;
        this.f77821r = eVar.f3586k;
        this.f77822s = eVar.f3587l;
        this.f77823t = C2086c.m8976c(aVar.f3468d.f3559d);
        C0724d.c cVar = aVar.f3468d;
        this.f77801A = cVar.f3564i;
        this.f77824u = cVar.f3561f;
        this.f77803C = cVar.f3557b;
        this.f77802B = aVar.f3467c.f3574e;
        for (String str : aVar.f3471g.keySet()) {
            C0721a c0721a = aVar.f3471g.get(str);
            if (c0721a.m3545g()) {
                this.f77807d.put(str, c0721a);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(C14098l c14098l) {
        return Float.compare(this.f77825v, c14098l.f77825v);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m74227e(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX INFO: renamed from: f */
    public void m74228f(C14098l c14098l, HashSet<String> hashSet) {
        if (m74227e(this.f77811h, c14098l.f77811h)) {
            hashSet.add("alpha");
        }
        if (m74227e(this.f77813j, c14098l.f77813j)) {
            hashSet.add("elevation");
        }
        int i10 = this.f77806c;
        int i11 = c14098l.f77806c;
        if (i10 != i11 && this.f77805b == 0 && (i10 == 0 || i11 == 0)) {
            hashSet.add("alpha");
        }
        if (m74227e(this.f77814k, c14098l.f77814k)) {
            hashSet.add(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        }
        if (!Float.isNaN(this.f77801A) || !Float.isNaN(c14098l.f77801A)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f77802B) || !Float.isNaN(c14098l.f77802B)) {
            hashSet.add("progress");
        }
        if (m74227e(this.f77815l, c14098l.f77815l)) {
            hashSet.add("rotationX");
        }
        if (m74227e(this.f77804a, c14098l.f77804a)) {
            hashSet.add("rotationY");
        }
        if (m74227e(this.f77818o, c14098l.f77818o)) {
            hashSet.add("transformPivotX");
        }
        if (m74227e(this.f77819p, c14098l.f77819p)) {
            hashSet.add("transformPivotY");
        }
        if (m74227e(this.f77816m, c14098l.f77816m)) {
            hashSet.add("scaleX");
        }
        if (m74227e(this.f77817n, c14098l.f77817n)) {
            hashSet.add("scaleY");
        }
        if (m74227e(this.f77820q, c14098l.f77820q)) {
            hashSet.add("translationX");
        }
        if (m74227e(this.f77821r, c14098l.f77821r)) {
            hashSet.add("translationY");
        }
        if (m74227e(this.f77822s, c14098l.f77822s)) {
            hashSet.add("translationZ");
        }
    }

    /* JADX INFO: renamed from: g */
    public void m74229g(float f10, float f11, float f12, float f13) {
        this.f77826w = f10;
        this.f77827x = f11;
        this.f77828y = f12;
        this.f77829z = f13;
    }

    /* JADX INFO: renamed from: h */
    public void m74230h(Rect rect, View view, int i10, float f10) {
        m74229g(rect.left, rect.top, rect.width(), rect.height());
        m74224b(view);
        this.f77818o = Float.NaN;
        this.f77819p = Float.NaN;
        if (i10 == 1) {
            this.f77814k = f10 - 90.0f;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f77814k = f10 + 90.0f;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m74231l(Rect rect, C0724d c0724d, int i10, int i11) {
        m74229g(rect.left, rect.top, rect.width(), rect.height());
        m74225c(c0724d.m3620z(i11));
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            float f10 = this.f77814k + 90.0f;
            this.f77814k = f10;
            if (f10 > 180.0f) {
                this.f77814k = f10 - 360.0f;
                return;
            }
            return;
        }
        this.f77814k -= 90.0f;
    }

    /* JADX INFO: renamed from: m */
    public void m74232m(View view) {
        m74229g(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m74224b(view);
    }
}
