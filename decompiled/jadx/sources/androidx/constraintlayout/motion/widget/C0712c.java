package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.C0712c;
import androidx.constraintlayout.widget.C0721a;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$id;
import androidx.constraintlayout.widget.R$styleable;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p039c1.C2086c;
import p039c1.C2087d;
import p357h1.AbstractC14090d;
import p357h1.C14087a;
import p357h1.C14093g;
import p357h1.C14099m;

/* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.c */
/* JADX INFO: loaded from: classes.dex */
public class C0712c {

    /* JADX INFO: renamed from: a */
    public int f3246a;

    /* JADX INFO: renamed from: e */
    public int f3250e;

    /* JADX INFO: renamed from: f */
    public C14093g f3251f;

    /* JADX INFO: renamed from: g */
    public C0724d.a f3252g;

    /* JADX INFO: renamed from: j */
    public int f3255j;

    /* JADX INFO: renamed from: k */
    public String f3256k;

    /* JADX INFO: renamed from: o */
    public Context f3260o;

    /* JADX INFO: renamed from: b */
    public int f3247b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f3248c = false;

    /* JADX INFO: renamed from: d */
    public int f3249d = 0;

    /* JADX INFO: renamed from: h */
    public int f3253h = -1;

    /* JADX INFO: renamed from: i */
    public int f3254i = -1;

    /* JADX INFO: renamed from: l */
    public int f3257l = 0;

    /* JADX INFO: renamed from: m */
    public String f3258m = null;

    /* JADX INFO: renamed from: n */
    public int f3259n = -1;

    /* JADX INFO: renamed from: p */
    public int f3261p = -1;

    /* JADX INFO: renamed from: q */
    public int f3262q = -1;

    /* JADX INFO: renamed from: r */
    public int f3263r = -1;

    /* JADX INFO: renamed from: s */
    public int f3264s = -1;

    /* JADX INFO: renamed from: t */
    public int f3265t = -1;

    /* JADX INFO: renamed from: u */
    public int f3266u = -1;

    /* JADX INFO: renamed from: v */
    public int f3267v = -1;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.c$a */
    public class a implements Interpolator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2086c f3268a;

        public a(C2086c c2086c) {
            this.f3268a = c2086c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f3268a.mo8977a(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f3270a;

        /* JADX INFO: renamed from: b */
        public final int f3271b;

        /* JADX INFO: renamed from: c */
        public long f3272c;

        /* JADX INFO: renamed from: d */
        public C14099m f3273d;

        /* JADX INFO: renamed from: e */
        public int f3274e;

        /* JADX INFO: renamed from: f */
        public int f3275f;

        /* JADX INFO: renamed from: h */
        public C0713d f3277h;

        /* JADX INFO: renamed from: i */
        public Interpolator f3278i;

        /* JADX INFO: renamed from: k */
        public float f3280k;

        /* JADX INFO: renamed from: l */
        public float f3281l;

        /* JADX INFO: renamed from: m */
        public long f3282m;

        /* JADX INFO: renamed from: o */
        public boolean f3284o;

        /* JADX INFO: renamed from: g */
        public C2087d f3276g = new C2087d();

        /* JADX INFO: renamed from: j */
        public boolean f3279j = false;

        /* JADX INFO: renamed from: n */
        public Rect f3283n = new Rect();

        public b(C0713d c0713d, C14099m c14099m, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            this.f3284o = false;
            this.f3277h = c0713d;
            this.f3273d = c14099m;
            this.f3274e = i10;
            this.f3275f = i11;
            long jNanoTime = System.nanoTime();
            this.f3272c = jNanoTime;
            this.f3282m = jNanoTime;
            this.f3277h.m3511b(this);
            this.f3278i = interpolator;
            this.f3270a = i13;
            this.f3271b = i14;
            if (i12 == 3) {
                this.f3284o = true;
            }
            this.f3281l = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            m3505a();
        }

        /* JADX INFO: renamed from: a */
        public void m3505a() {
            if (this.f3279j) {
                m3507c();
            } else {
                m3506b();
            }
        }

        /* JADX INFO: renamed from: b */
        public void m3506b() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.f3282m;
            this.f3282m = jNanoTime;
            float f10 = this.f3280k + (((float) (j10 * 1.0E-6d)) * this.f3281l);
            this.f3280k = f10;
            if (f10 >= 1.0f) {
                this.f3280k = 1.0f;
            }
            Interpolator interpolator = this.f3278i;
            float interpolation = this.f3280k;
            if (interpolator != null) {
                interpolation = interpolator.getInterpolation(interpolation);
            }
            float f11 = interpolation;
            C14099m c14099m = this.f3273d;
            boolean zM74260u = c14099m.m74260u(c14099m.f77843b, f11, jNanoTime, this.f3276g);
            if (this.f3280k >= 1.0f) {
                if (this.f3270a != -1) {
                    this.f3273d.m74258s().setTag(this.f3270a, Long.valueOf(System.nanoTime()));
                }
                if (this.f3271b != -1) {
                    this.f3273d.m74258s().setTag(this.f3271b, null);
                }
                if (!this.f3284o) {
                    this.f3277h.m3515f(this);
                }
            }
            if (this.f3280k < 1.0f || zM74260u) {
                this.f3277h.m3513d();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m3507c() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.f3282m;
            this.f3282m = jNanoTime;
            float f10 = this.f3280k - (((float) (j10 * 1.0E-6d)) * this.f3281l);
            this.f3280k = f10;
            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                this.f3280k = LlmConfig.TEMPERATURE_MIN;
            }
            Interpolator interpolator = this.f3278i;
            float interpolation = this.f3280k;
            if (interpolator != null) {
                interpolation = interpolator.getInterpolation(interpolation);
            }
            float f11 = interpolation;
            C14099m c14099m = this.f3273d;
            boolean zM74260u = c14099m.m74260u(c14099m.f77843b, f11, jNanoTime, this.f3276g);
            if (this.f3280k <= LlmConfig.TEMPERATURE_MIN) {
                if (this.f3270a != -1) {
                    this.f3273d.m74258s().setTag(this.f3270a, Long.valueOf(System.nanoTime()));
                }
                if (this.f3271b != -1) {
                    this.f3273d.m74258s().setTag(this.f3271b, null);
                }
                this.f3277h.m3515f(this);
            }
            if (this.f3280k > LlmConfig.TEMPERATURE_MIN || zM74260u) {
                this.f3277h.m3513d();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m3508d(int i10, float f10, float f11) {
            if (i10 == 1) {
                if (this.f3279j) {
                    return;
                }
                m3509e(true);
            } else {
                if (i10 != 2) {
                    return;
                }
                this.f3273d.m74258s().getHitRect(this.f3283n);
                if (this.f3283n.contains((int) f10, (int) f11) || this.f3279j) {
                    return;
                }
                m3509e(true);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m3509e(boolean z10) {
            int i10;
            this.f3279j = z10;
            if (z10 && (i10 = this.f3275f) != -1) {
                this.f3281l = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            }
            this.f3277h.m3513d();
            this.f3282m = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0099 A[Catch: IOException -> 0x0045, XmlPullParserException -> 0x0048, TryCatch #2 {IOException -> 0x0045, XmlPullParserException -> 0x0048, blocks: (B:3:0x002a, B:37:0x00cc, B:11:0x0039, B:18:0x004b, B:19:0x0053, B:36:0x0099, B:21:0x0057, B:26:0x0068, B:24:0x0060, B:27:0x0070, B:29:0x0076, B:30:0x007a, B:32:0x0082, B:33:0x008a, B:35:0x0092), top: B:42:0x002a }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0099, please report this as an issue */
    public C0712c(Context context, XmlPullParser xmlPullParser) {
        this.f3260o = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                Log.e("ViewTransition", C14087a.m74074a() + " unknown tag " + name);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(".xml:");
                                sb2.append(xmlPullParser.getLineNumber());
                                Log.e("ViewTransition", sb2.toString());
                            } else {
                                this.f3252g = C0724d.m3585m(context, xmlPullParser);
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                Log.e("ViewTransition", C14087a.m74074a() + " unknown tag " + name);
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(".xml:");
                                sb3.append(xmlPullParser.getLineNumber());
                                Log.e("ViewTransition", sb3.toString());
                            } else {
                                this.f3251f = new C14093g(context, xmlPullParser);
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                Log.e("ViewTransition", C14087a.m74074a() + " unknown tag " + name);
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(".xml:");
                                sb4.append(xmlPullParser.getLineNumber());
                                Log.e("ViewTransition", sb4.toString());
                            } else {
                                m3502k(context, xmlPullParser);
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                Log.e("ViewTransition", C14087a.m74074a() + " unknown tag " + name);
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(".xml:");
                                sb5.append(xmlPullParser.getLineNumber());
                                Log.e("ViewTransition", sb5.toString());
                            } else {
                                C0721a.m3538i(context, xmlPullParser, this.f3252g.f3471g);
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                Log.e("ViewTransition", C14087a.m74074a() + " unknown tag " + name);
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(".xml:");
                                sb6.append(xmlPullParser.getLineNumber());
                                Log.e("ViewTransition", sb6.toString());
                            } else {
                                C0721a.m3538i(context, xmlPullParser, this.f3252g.f3471g);
                            }
                            break;
                        default:
                            Log.e("ViewTransition", C14087a.m74074a() + " unknown tag " + name);
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(".xml:");
                            sb7.append(xmlPullParser.getLineNumber());
                            Log.e("ViewTransition", sb7.toString());
                            break;
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            Log.e("ViewTransition", "Error parsing XML resource", e10);
        } catch (XmlPullParserException e11) {
            Log.e("ViewTransition", "Error parsing XML resource", e11);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3492a(C0712c c0712c, View[] viewArr) {
        if (c0712c.f3261p != -1) {
            for (View view : viewArr) {
                view.setTag(c0712c.f3261p, Long.valueOf(System.nanoTime()));
            }
        }
        if (c0712c.f3262q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(c0712c.f3262q, null);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m3493b(C0713d c0713d, MotionLayout motionLayout, View view) {
        C14099m c14099m = new C14099m(view);
        c14099m.m74264y(view);
        this.f3251f.m74164a(c14099m);
        c14099m.m74239F(motionLayout.getWidth(), motionLayout.getHeight(), this.f3253h, System.nanoTime());
        new b(c0713d, c14099m, this.f3253h, this.f3254i, this.f3247b, m3497f(motionLayout.getContext()), this.f3261p, this.f3262q);
    }

    /* JADX INFO: renamed from: c */
    public void m3494c(C0713d c0713d, MotionLayout motionLayout, int i10, C0724d c0724d, final View... viewArr) {
        if (this.f3248c) {
            return;
        }
        int i11 = this.f3250e;
        if (i11 == 2) {
            m3493b(c0713d, motionLayout, viewArr[0]);
            return;
        }
        if (i11 == 1) {
            for (int i12 : motionLayout.getConstraintSetIds()) {
                if (i12 != i10) {
                    C0724d constraintSet = motionLayout.getConstraintSet(i12);
                    for (View view : viewArr) {
                        C0724d.a aVarM3617w = constraintSet.m3617w(view.getId());
                        C0724d.a aVar = this.f3252g;
                        if (aVar != null) {
                            aVar.m3624d(aVarM3617w);
                            aVarM3617w.f3471g.putAll(this.f3252g.f3471g);
                        }
                    }
                }
            }
        }
        C0724d c0724d2 = new C0724d();
        c0724d2.m3610p(c0724d);
        for (View view2 : viewArr) {
            C0724d.a aVarM3617w2 = c0724d2.m3617w(view2.getId());
            C0724d.a aVar2 = this.f3252g;
            if (aVar2 != null) {
                aVar2.m3624d(aVarM3617w2);
                aVarM3617w2.f3471g.putAll(this.f3252g.f3471g);
            }
        }
        motionLayout.m3327g0(i10, c0724d2);
        motionLayout.m3327g0(R$id.view_transition, c0724d);
        motionLayout.setState(R$id.view_transition, -1, -1);
        C0710a.b bVar = new C0710a.b(-1, motionLayout.f3105v, R$id.view_transition, i10);
        for (View view3 : viewArr) {
            m3504m(bVar, view3);
        }
        motionLayout.setTransition(bVar);
        motionLayout.m3321a0(new Runnable() { // from class: h1.q
            @Override // java.lang.Runnable
            public final void run() {
                C0712c.m3492a(this.f77893a, viewArr);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public boolean m3495d(View view) {
        int i10 = this.f3263r;
        boolean z10 = i10 == -1 || view.getTag(i10) != null;
        int i11 = this.f3264s;
        return z10 && (i11 == -1 || view.getTag(i11) == null);
    }

    /* JADX INFO: renamed from: e */
    public int m3496e() {
        return this.f3246a;
    }

    /* JADX INFO: renamed from: f */
    public Interpolator m3497f(Context context) {
        int i10 = this.f3257l;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f3259n);
        }
        if (i10 == -1) {
            return new a(C2086c.m8976c(this.f3258m));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* JADX INFO: renamed from: g */
    public int m3498g() {
        return this.f3265t;
    }

    /* JADX INFO: renamed from: h */
    public int m3499h() {
        return this.f3266u;
    }

    /* JADX INFO: renamed from: i */
    public int m3500i() {
        return this.f3247b;
    }

    /* JADX INFO: renamed from: j */
    public boolean m3501j(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f3255j == -1 && this.f3256k == null) || !m3495d(view)) {
            return false;
        }
        if (view.getId() == this.f3255j) {
            return true;
        }
        return this.f3256k != null && (view.getLayoutParams() instanceof ConstraintLayout.C0718b) && (str = ((ConstraintLayout.C0718b) view.getLayoutParams()).f3356c0) != null && str.matches(this.f3256k);
    }

    /* JADX INFO: renamed from: k */
    public final void m3502k(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == R$styleable.ViewTransition_android_id) {
                this.f3246a = typedArrayObtainStyledAttributes.getResourceId(index, this.f3246a);
            } else if (index == R$styleable.ViewTransition_motionTarget) {
                if (MotionLayout.f3035Z0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f3255j);
                    this.f3255j = resourceId;
                    if (resourceId == -1) {
                        this.f3256k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f3256k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f3255j = typedArrayObtainStyledAttributes.getResourceId(index, this.f3255j);
                }
            } else if (index == R$styleable.ViewTransition_onStateTransition) {
                this.f3247b = typedArrayObtainStyledAttributes.getInt(index, this.f3247b);
            } else if (index == R$styleable.ViewTransition_transitionDisable) {
                this.f3248c = typedArrayObtainStyledAttributes.getBoolean(index, this.f3248c);
            } else if (index == R$styleable.ViewTransition_pathMotionArc) {
                this.f3249d = typedArrayObtainStyledAttributes.getInt(index, this.f3249d);
            } else if (index == R$styleable.ViewTransition_duration) {
                this.f3253h = typedArrayObtainStyledAttributes.getInt(index, this.f3253h);
            } else if (index == R$styleable.ViewTransition_upDuration) {
                this.f3254i = typedArrayObtainStyledAttributes.getInt(index, this.f3254i);
            } else if (index == R$styleable.ViewTransition_viewTransitionMode) {
                this.f3250e = typedArrayObtainStyledAttributes.getInt(index, this.f3250e);
            } else if (index == R$styleable.ViewTransition_motionInterpolator) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f3259n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f3257l = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f3258m = string;
                    if (string == null || string.indexOf(WatchConstant.FAT_FS_ROOT) <= 0) {
                        this.f3257l = -1;
                    } else {
                        this.f3259n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f3257l = -2;
                    }
                } else {
                    this.f3257l = typedArrayObtainStyledAttributes.getInteger(index, this.f3257l);
                }
            } else if (index == R$styleable.ViewTransition_setsTag) {
                this.f3261p = typedArrayObtainStyledAttributes.getResourceId(index, this.f3261p);
            } else if (index == R$styleable.ViewTransition_clearsTag) {
                this.f3262q = typedArrayObtainStyledAttributes.getResourceId(index, this.f3262q);
            } else if (index == R$styleable.ViewTransition_ifTagSet) {
                this.f3263r = typedArrayObtainStyledAttributes.getResourceId(index, this.f3263r);
            } else if (index == R$styleable.ViewTransition_ifTagNotSet) {
                this.f3264s = typedArrayObtainStyledAttributes.getResourceId(index, this.f3264s);
            } else if (index == R$styleable.ViewTransition_SharedValueId) {
                this.f3266u = typedArrayObtainStyledAttributes.getResourceId(index, this.f3266u);
            } else if (index == R$styleable.ViewTransition_SharedValue) {
                this.f3265t = typedArrayObtainStyledAttributes.getInteger(index, this.f3265t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: l */
    public boolean m3503l(int i10) {
        int i11 = this.f3247b;
        if (i11 == 1) {
            return i10 == 0;
        }
        if (i11 == 2) {
            return i10 == 1;
        }
        return i11 == 3 && i10 == 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m3504m(C0710a.b bVar, View view) {
        int i10 = this.f3253h;
        if (i10 != -1) {
            bVar.m3452E(i10);
        }
        bVar.m3454G(this.f3249d);
        bVar.m3453F(this.f3257l, this.f3258m, this.f3259n);
        int id2 = view.getId();
        C14093g c14093g = this.f3251f;
        if (c14093g != null) {
            ArrayList<AbstractC14090d> arrayListM74167d = c14093g.m74167d(-1);
            C14093g c14093g2 = new C14093g();
            Iterator<AbstractC14090d> it = arrayListM74167d.iterator();
            while (it.hasNext()) {
                c14093g2.m74166c(it.next().clone().m74089h(id2));
            }
            bVar.m3455t(c14093g2);
        }
    }

    public String toString() {
        return "ViewTransition(" + C14087a.m74076c(this.f3260o, this.f3246a) + ")";
    }
}
