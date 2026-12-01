package p357h1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0721a;
import androidx.constraintlayout.widget.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import p342g1.AbstractC13810d;

/* JADX INFO: renamed from: h1.k */
/* JADX INFO: loaded from: classes.dex */
public class C14097k extends AbstractC14090d {

    /* JADX INFO: renamed from: A */
    public boolean f77778A;

    /* JADX INFO: renamed from: g */
    public float f77779g = 0.1f;

    /* JADX INFO: renamed from: h */
    public int f77780h;

    /* JADX INFO: renamed from: i */
    public int f77781i;

    /* JADX INFO: renamed from: j */
    public int f77782j;

    /* JADX INFO: renamed from: k */
    public RectF f77783k;

    /* JADX INFO: renamed from: l */
    public RectF f77784l;

    /* JADX INFO: renamed from: m */
    public HashMap<String, Method> f77785m;

    /* JADX INFO: renamed from: n */
    public int f77786n;

    /* JADX INFO: renamed from: o */
    public String f77787o;

    /* JADX INFO: renamed from: p */
    public int f77788p;

    /* JADX INFO: renamed from: q */
    public String f77789q;

    /* JADX INFO: renamed from: r */
    public String f77790r;

    /* JADX INFO: renamed from: s */
    public int f77791s;

    /* JADX INFO: renamed from: t */
    public int f77792t;

    /* JADX INFO: renamed from: u */
    public View f77793u;

    /* JADX INFO: renamed from: v */
    public boolean f77794v;

    /* JADX INFO: renamed from: w */
    public boolean f77795w;

    /* JADX INFO: renamed from: x */
    public boolean f77796x;

    /* JADX INFO: renamed from: y */
    public float f77797y;

    /* JADX INFO: renamed from: z */
    public float f77798z;

    /* JADX INFO: renamed from: h1.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static SparseIntArray f77799a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f77799a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyTrigger_framePosition, 8);
            f77799a.append(R$styleable.KeyTrigger_onCross, 4);
            f77799a.append(R$styleable.KeyTrigger_onNegativeCross, 1);
            f77799a.append(R$styleable.KeyTrigger_onPositiveCross, 2);
            f77799a.append(R$styleable.KeyTrigger_motionTarget, 7);
            f77799a.append(R$styleable.KeyTrigger_triggerId, 6);
            f77799a.append(R$styleable.KeyTrigger_triggerSlack, 5);
            f77799a.append(R$styleable.KeyTrigger_motion_triggerOnCollision, 9);
            f77799a.append(R$styleable.KeyTrigger_motion_postLayoutCollision, 10);
            f77799a.append(R$styleable.KeyTrigger_triggerReceiver, 11);
            f77799a.append(R$styleable.KeyTrigger_viewTransitionOnCross, 12);
            f77799a.append(R$styleable.KeyTrigger_viewTransitionOnNegativeCross, 13);
            f77799a.append(R$styleable.KeyTrigger_viewTransitionOnPositiveCross, 14);
        }

        /* JADX INFO: renamed from: a */
        public static void m74222a(C14097k c14097k, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f77799a.get(index)) {
                    case 1:
                        c14097k.f77789q = typedArray.getString(index);
                        break;
                    case 2:
                        c14097k.f77790r = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f77799a.get(index));
                        break;
                    case 4:
                        c14097k.f77787o = typedArray.getString(index);
                        break;
                    case 5:
                        c14097k.f77779g = typedArray.getFloat(index, c14097k.f77779g);
                        break;
                    case 6:
                        c14097k.f77791s = typedArray.getResourceId(index, c14097k.f77791s);
                        break;
                    case 7:
                        if (MotionLayout.f3035Z0) {
                            int resourceId = typedArray.getResourceId(index, c14097k.f77700b);
                            c14097k.f77700b = resourceId;
                            if (resourceId == -1) {
                                c14097k.f77701c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c14097k.f77701c = typedArray.getString(index);
                        } else {
                            c14097k.f77700b = typedArray.getResourceId(index, c14097k.f77700b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, c14097k.f77699a);
                        c14097k.f77699a = integer;
                        c14097k.f77797y = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        c14097k.f77792t = typedArray.getResourceId(index, c14097k.f77792t);
                        break;
                    case 10:
                        c14097k.f77778A = typedArray.getBoolean(index, c14097k.f77778A);
                        break;
                    case 11:
                        c14097k.f77788p = typedArray.getResourceId(index, c14097k.f77788p);
                        break;
                    case 12:
                        c14097k.f77782j = typedArray.getResourceId(index, c14097k.f77782j);
                        break;
                    case 13:
                        c14097k.f77780h = typedArray.getResourceId(index, c14097k.f77780h);
                        break;
                    case 14:
                        c14097k.f77781i = typedArray.getResourceId(index, c14097k.f77781i);
                        break;
                }
            }
        }
    }

    public C14097k() {
        int i10 = AbstractC14090d.f77698f;
        this.f77780h = i10;
        this.f77781i = i10;
        this.f77782j = i10;
        this.f77783k = new RectF();
        this.f77784l = new RectF();
        this.f77785m = new HashMap<>();
        this.f77786n = -1;
        this.f77787o = null;
        int i11 = AbstractC14090d.f77698f;
        this.f77788p = i11;
        this.f77789q = null;
        this.f77790r = null;
        this.f77791s = i11;
        this.f77792t = i11;
        this.f77793u = null;
        this.f77794v = true;
        this.f77795w = true;
        this.f77796x = true;
        this.f77797y = Float.NaN;
        this.f77778A = false;
        this.f77702d = 5;
        this.f77703e = new HashMap<>();
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: a */
    public void mo74082a(HashMap<String, AbstractC13810d> map) {
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: b */
    public AbstractC14090d clone() {
        return new C14097k().mo74084c(this);
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: c */
    public AbstractC14090d mo74084c(AbstractC14090d abstractC14090d) {
        super.mo74084c(abstractC14090d);
        C14097k c14097k = (C14097k) abstractC14090d;
        this.f77786n = c14097k.f77786n;
        this.f77787o = c14097k.f77787o;
        this.f77788p = c14097k.f77788p;
        this.f77789q = c14097k.f77789q;
        this.f77790r = c14097k.f77790r;
        this.f77791s = c14097k.f77791s;
        this.f77792t = c14097k.f77792t;
        this.f77793u = c14097k.f77793u;
        this.f77779g = c14097k.f77779g;
        this.f77794v = c14097k.f77794v;
        this.f77795w = c14097k.f77795w;
        this.f77796x = c14097k.f77796x;
        this.f77797y = c14097k.f77797y;
        this.f77798z = c14097k.f77798z;
        this.f77778A = c14097k.f77778A;
        this.f77783k = c14097k.f77783k;
        this.f77784l = c14097k.f77784l;
        this.f77785m = c14097k.f77785m;
        return this;
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: d */
    public void mo74085d(HashSet<String> hashSet) {
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: e */
    public void mo74086e(Context context, AttributeSet attributeSet) {
        a.m74222a(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyTrigger), context);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d0  */
    /* JADX INFO: renamed from: u */
    public void m74218u(float f10, View view) {
        boolean z10;
        boolean z11;
        float f11;
        boolean z12;
        boolean z13;
        float f12;
        float f13;
        boolean z14;
        float f14;
        boolean z15 = true;
        boolean z16 = false;
        if (this.f77792t != AbstractC14090d.f77698f) {
            if (this.f77793u == null) {
                this.f77793u = ((ViewGroup) view.getParent()).findViewById(this.f77792t);
            }
            m74221x(this.f77783k, this.f77793u, this.f77778A);
            m74221x(this.f77784l, view, this.f77778A);
            boolean zIntersect = this.f77783k.intersect(this.f77784l);
            boolean z17 = this.f77794v;
            if (zIntersect) {
                if (z17) {
                    this.f77794v = false;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f77796x) {
                    this.f77796x = false;
                    z14 = true;
                } else {
                    z14 = false;
                }
                this.f77795w = true;
            } else {
                if (z17) {
                    z10 = false;
                } else {
                    this.f77794v = true;
                    z10 = true;
                }
                if (this.f77795w) {
                    this.f77795w = false;
                    z12 = true;
                } else {
                    z12 = false;
                }
                this.f77796x = true;
                z16 = z12;
                z14 = false;
            }
        } else {
            boolean z18 = this.f77794v;
            float f15 = this.f77797y;
            if (z18) {
                if ((f10 - f15) * (this.f77798z - f15) < LlmConfig.TEMPERATURE_MIN) {
                    this.f77794v = false;
                    z10 = true;
                }
                z11 = this.f77795w;
                f11 = this.f77797y;
                if (z11) {
                    f14 = f10 - f11;
                    if ((this.f77798z - f11) * f14 >= LlmConfig.TEMPERATURE_MIN && f14 < LlmConfig.TEMPERATURE_MIN) {
                        this.f77795w = false;
                        z12 = true;
                    }
                    z13 = this.f77796x;
                    f12 = this.f77797y;
                    if (z13) {
                        f13 = f10 - f12;
                        if ((this.f77798z - f12) * f13 < LlmConfig.TEMPERATURE_MIN || f13 <= LlmConfig.TEMPERATURE_MIN) {
                            z15 = false;
                        } else {
                            this.f77796x = false;
                        }
                        z16 = z12;
                        z14 = z15;
                    } else {
                        if (Math.abs(f10 - f12) > this.f77779g) {
                            this.f77796x = true;
                        }
                        z16 = z12;
                        z14 = false;
                    }
                } else if (Math.abs(f10 - f11) > this.f77779g) {
                    this.f77795w = true;
                }
                z12 = false;
                z13 = this.f77796x;
                f12 = this.f77797y;
                if (z13) {
                    f13 = f10 - f12;
                    if ((this.f77798z - f12) * f13 < LlmConfig.TEMPERATURE_MIN) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    z16 = z12;
                    z14 = z15;
                } else {
                    if (Math.abs(f10 - f12) > this.f77779g) {
                        this.f77796x = true;
                    }
                    z16 = z12;
                    z14 = false;
                }
            } else if (Math.abs(f10 - f15) > this.f77779g) {
                this.f77794v = true;
            }
            z10 = false;
            z11 = this.f77795w;
            f11 = this.f77797y;
            if (z11) {
                f14 = f10 - f11;
                if ((this.f77798z - f11) * f14 >= LlmConfig.TEMPERATURE_MIN) {
                }
                z13 = this.f77796x;
                f12 = this.f77797y;
                if (z13) {
                    f13 = f10 - f12;
                    if ((this.f77798z - f12) * f13 < LlmConfig.TEMPERATURE_MIN) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    z16 = z12;
                    z14 = z15;
                } else {
                    if (Math.abs(f10 - f12) > this.f77779g) {
                        this.f77796x = true;
                    }
                    z16 = z12;
                    z14 = false;
                }
            } else if (Math.abs(f10 - f11) > this.f77779g) {
                this.f77795w = true;
            }
            z12 = false;
            z13 = this.f77796x;
            f12 = this.f77797y;
            if (z13) {
                f13 = f10 - f12;
                if ((this.f77798z - f12) * f13 < LlmConfig.TEMPERATURE_MIN) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                z16 = z12;
                z14 = z15;
            } else {
                if (Math.abs(f10 - f12) > this.f77779g) {
                    this.f77796x = true;
                }
                z16 = z12;
                z14 = false;
            }
        }
        this.f77798z = f10;
        if (z16 || z10 || z14) {
            ((MotionLayout) view.getParent()).m3305K(this.f77791s, z14, f10);
        }
        View viewFindViewById = this.f77788p == AbstractC14090d.f77698f ? view : ((MotionLayout) view.getParent()).findViewById(this.f77788p);
        if (z16) {
            String str = this.f77789q;
            if (str != null) {
                m74219v(str, viewFindViewById);
            }
            if (this.f77780h != AbstractC14090d.f77698f) {
                ((MotionLayout) view.getParent()).m3328h0(this.f77780h, viewFindViewById);
            }
        }
        if (z14) {
            String str2 = this.f77790r;
            if (str2 != null) {
                m74219v(str2, viewFindViewById);
            }
            if (this.f77781i != AbstractC14090d.f77698f) {
                ((MotionLayout) view.getParent()).m3328h0(this.f77781i, viewFindViewById);
            }
        }
        if (z10) {
            String str3 = this.f77787o;
            if (str3 != null) {
                m74219v(str3, viewFindViewById);
            }
            if (this.f77782j != AbstractC14090d.f77698f) {
                ((MotionLayout) view.getParent()).m3328h0(this.f77782j, viewFindViewById);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m74219v(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            m74220w(str, view);
            return;
        }
        if (this.f77785m.containsKey(str)) {
            method = this.f77785m.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.f77785m.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f77785m.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + C14087a.m74077d(view));
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.f77787o + "\"on class " + view.getClass().getSimpleName() + " " + C14087a.m74077d(view));
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m74220w(String str, View view) {
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f77703e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z10 || lowerCase.matches(str)) {
                C0721a c0721a = this.f77703e.get(str2);
                if (c0721a != null) {
                    c0721a.m3540a(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m74221x(RectF rectF, View view, boolean z10) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }
}
