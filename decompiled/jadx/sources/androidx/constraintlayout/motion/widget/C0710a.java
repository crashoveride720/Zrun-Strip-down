package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.C0729i;
import androidx.constraintlayout.widget.R$id;
import androidx.constraintlayout.widget.R$styleable;
import com.baidu.platform.comapi.UIMsg;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p039c1.C2086c;
import p357h1.C14087a;
import p357h1.C14093g;
import p357h1.C14099m;

/* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.a */
/* JADX INFO: loaded from: classes.dex */
public class C0710a {

    /* JADX INFO: renamed from: a */
    public final MotionLayout f3167a;

    /* JADX INFO: renamed from: m */
    public MotionEvent f3179m;

    /* JADX INFO: renamed from: p */
    public MotionLayout.InterfaceC0705g f3182p;

    /* JADX INFO: renamed from: q */
    public boolean f3183q;

    /* JADX INFO: renamed from: r */
    public final C0713d f3184r;

    /* JADX INFO: renamed from: s */
    public float f3185s;

    /* JADX INFO: renamed from: t */
    public float f3186t;

    /* JADX INFO: renamed from: b */
    public C0729i f3168b = null;

    /* JADX INFO: renamed from: c */
    public b f3169c = null;

    /* JADX INFO: renamed from: d */
    public boolean f3170d = false;

    /* JADX INFO: renamed from: e */
    public ArrayList<b> f3171e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public b f3172f = null;

    /* JADX INFO: renamed from: g */
    public ArrayList<b> f3173g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public SparseArray<C0724d> f3174h = new SparseArray<>();

    /* JADX INFO: renamed from: i */
    public HashMap<String, Integer> f3175i = new HashMap<>();

    /* JADX INFO: renamed from: j */
    public SparseIntArray f3176j = new SparseIntArray();

    /* JADX INFO: renamed from: k */
    public int f3177k = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;

    /* JADX INFO: renamed from: l */
    public int f3178l = 0;

    /* JADX INFO: renamed from: n */
    public boolean f3180n = false;

    /* JADX INFO: renamed from: o */
    public boolean f3181o = false;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.a$a */
    public class a implements Interpolator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2086c f3187a;

        public a(C2086c c2086c) {
            this.f3187a = c2086c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f3187a.mo8977a(f10);
        }
    }

    public C0710a(Context context, MotionLayout motionLayout, int i10) {
        this.f3167a = motionLayout;
        this.f3184r = new C0713d(motionLayout);
        m3390K(context, i10);
        this.f3174h.put(R$id.motion_base, new C0724d());
        this.f3175i.put("motion_base", Integer.valueOf(R$id.motion_base));
    }

    /* JADX INFO: renamed from: a0 */
    public static String m3375a0(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    /* JADX INFO: renamed from: A */
    public float m3380A() {
        b bVar = this.f3169c;
        return (bVar == null || bVar.f3200l == null) ? LlmConfig.TEMPERATURE_MIN : this.f3169c.f3200l.m3476l();
    }

    /* JADX INFO: renamed from: B */
    public float m3381B() {
        b bVar = this.f3169c;
        return (bVar == null || bVar.f3200l == null) ? LlmConfig.TEMPERATURE_MIN : this.f3169c.f3200l.m3477m();
    }

    /* JADX INFO: renamed from: C */
    public float m3382C() {
        b bVar = this.f3169c;
        return (bVar == null || bVar.f3200l == null) ? LlmConfig.TEMPERATURE_MIN : this.f3169c.f3200l.m3478n();
    }

    /* JADX INFO: renamed from: D */
    public float m3383D() {
        b bVar = this.f3169c;
        return (bVar == null || bVar.f3200l == null) ? LlmConfig.TEMPERATURE_MIN : this.f3169c.f3200l.m3479o();
    }

    /* JADX INFO: renamed from: E */
    public float m3384E() {
        b bVar = this.f3169c;
        return bVar != null ? bVar.f3197i : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: F */
    public int m3385F() {
        b bVar = this.f3169c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f3192d;
    }

    /* JADX INFO: renamed from: G */
    public b m3386G(int i10) {
        for (b bVar : this.f3171e) {
            if (bVar.f3189a == i10) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public List<b> m3387H(int i10) {
        int iM3427y = m3427y(i10);
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f3171e) {
            if (bVar.f3192d == iM3427y || bVar.f3191c == iM3427y) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m3388I(int i10) {
        int i11 = this.f3176j.get(i10);
        int size = this.f3176j.size();
        while (i11 > 0) {
            if (i11 == i10) {
                return true;
            }
            int i12 = size - 1;
            if (size < 0) {
                return true;
            }
            i11 = this.f3176j.get(i11);
            size = i12;
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m3389J() {
        return this.f3182p != null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: K */
    public final void m3390K(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            b bVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m3391L(context, xml);
                            }
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                C14093g c14093g = new C14093g(context, xml);
                                if (bVar != null) {
                                    bVar.f3199k.add(c14093g);
                                }
                            }
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                m3393N(context, xml);
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                this.f3184r.m3510a(new C0712c(context, xml));
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                ArrayList<b> arrayList = this.f3171e;
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f3169c == null && !bVar.f3190b) {
                                    this.f3169c = bVar;
                                    if (bVar.f3200l != null) {
                                        this.f3169c.f3200l.m3488x(this.f3183q);
                                    }
                                }
                                if (bVar.f3190b) {
                                    if (bVar.f3191c == -1) {
                                        this.f3172f = bVar;
                                    } else {
                                        this.f3173g.add(bVar);
                                    }
                                    this.f3171e.remove(bVar);
                                }
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick") && bVar != null && !this.f3167a.isInEditMode()) {
                                bVar.m3456u(context, xml);
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (bVar == null) {
                                    Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i10) + ".xml:" + xml.getLineNumber() + ")");
                                }
                                if (bVar != null) {
                                    bVar.f3200l = new C0711b(context, this.f3167a, xml);
                                }
                            }
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                m3394O(context, xml);
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.f3168b = new C0729i(context, xml);
                            }
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                m3393N(context, xml);
                            }
                            break;
                    }
                }
            }
        } catch (IOException e10) {
            Log.e("MotionScene", "Error parsing resource: " + i10, e10);
        } catch (XmlPullParserException e11) {
            Log.e("MotionScene", "Error parsing resource: " + i10, e11);
        }
    }

    /* JADX INFO: renamed from: L */
    public final int m3391L(Context context, XmlPullParser xmlPullParser) {
        C0724d c0724d = new C0724d();
        c0724d.m3596T(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iM3419q = -1;
        int iM3419q2 = -1;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iM3419q2 = m3419q(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        c0724d.f3461e = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                c0724d.f3461e = 4;
                                break;
                            case "left":
                                c0724d.f3461e = 2;
                                break;
                            case "none":
                                c0724d.f3461e = 0;
                                break;
                            case "right":
                                c0724d.f3461e = 1;
                                break;
                            case "x_right":
                                c0724d.f3461e = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iM3419q = m3419q(context, attributeValue);
                    this.f3175i.put(m3375a0(attributeValue), Integer.valueOf(iM3419q));
                    c0724d.f3458b = C14087a.m74076c(context, iM3419q);
                    break;
                case "stateLabels":
                    c0724d.m3598V(attributeValue);
                    break;
            }
        }
        if (iM3419q != -1) {
            if (this.f3167a.f3072S != 0) {
                c0724d.m3599W(true);
            }
            c0724d.m3591F(context, xmlPullParser);
            if (iM3419q2 != -1) {
                this.f3176j.put(iM3419q, iM3419q2);
            }
            this.f3174h.put(iM3419q, c0724d);
        }
        return iM3419q;
    }

    /* JADX INFO: renamed from: M */
    public final int m3392M(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return m3391L(context, xml);
                }
            }
            return -1;
        } catch (IOException e10) {
            Log.e("MotionScene", "Error parsing resource: " + i10, e10);
            return -1;
        } catch (XmlPullParserException e11) {
            Log.e("MotionScene", "Error parsing resource: " + i10, e11);
            return -1;
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m3393N(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.include);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == R$styleable.include_constraintSet) {
                m3392M(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: O */
    public final void m3394O(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.MotionScene);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == R$styleable.MotionScene_defaultDuration) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f3177k);
                this.f3177k = i11;
                if (i11 < 8) {
                    this.f3177k = 8;
                }
            } else if (index == R$styleable.MotionScene_layoutDuringTransition) {
                this.f3178l = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: P */
    public void m3395P(float f10, float f11) {
        b bVar = this.f3169c;
        if (bVar == null || bVar.f3200l == null) {
            return;
        }
        this.f3169c.f3200l.m3485u(f10, f11);
    }

    /* JADX INFO: renamed from: Q */
    public void m3396Q(float f10, float f11) {
        b bVar = this.f3169c;
        if (bVar == null || bVar.f3200l == null) {
            return;
        }
        this.f3169c.f3200l.m3486v(f10, f11);
    }

    /* JADX INFO: renamed from: R */
    public void m3397R(MotionEvent motionEvent, int i10, MotionLayout motionLayout) {
        MotionLayout.InterfaceC0705g interfaceC0705g;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f3182p == null) {
            this.f3182p = this.f3167a.m3311Q();
        }
        this.f3182p.mo3356b(motionEvent);
        if (i10 != -1) {
            int action = motionEvent.getAction();
            boolean z10 = false;
            if (action == 0) {
                this.f3185s = motionEvent.getRawX();
                this.f3186t = motionEvent.getRawY();
                this.f3179m = motionEvent;
                this.f3180n = false;
                if (this.f3169c.f3200l != null) {
                    RectF rectFM3470f = this.f3169c.f3200l.m3470f(this.f3167a, rectF);
                    if (rectFM3470f != null && !rectFM3470f.contains(this.f3179m.getX(), this.f3179m.getY())) {
                        this.f3179m = null;
                        this.f3180n = true;
                        return;
                    }
                    RectF rectFM3480p = this.f3169c.f3200l.m3480p(this.f3167a, rectF);
                    if (rectFM3480p == null || rectFM3480p.contains(this.f3179m.getX(), this.f3179m.getY())) {
                        this.f3181o = false;
                    } else {
                        this.f3181o = true;
                    }
                    this.f3169c.f3200l.m3487w(this.f3185s, this.f3186t);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f3180n) {
                float rawY = motionEvent.getRawY() - this.f3186t;
                float rawX = motionEvent.getRawX() - this.f3185s;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f3179m) == null) {
                    return;
                }
                b bVarM3410h = m3410h(i10, rawX, rawY, motionEvent2);
                if (bVarM3410h != null) {
                    motionLayout.setTransition(bVarM3410h);
                    RectF rectFM3480p2 = this.f3169c.f3200l.m3480p(this.f3167a, rectF);
                    if (rectFM3480p2 != null && !rectFM3480p2.contains(this.f3179m.getX(), this.f3179m.getY())) {
                        z10 = true;
                    }
                    this.f3181o = z10;
                    this.f3169c.f3200l.m3489y(this.f3185s, this.f3186t);
                }
            }
        }
        if (this.f3180n) {
            return;
        }
        b bVar = this.f3169c;
        if (bVar != null && bVar.f3200l != null && !this.f3181o) {
            this.f3169c.f3200l.m3483s(motionEvent, this.f3182p, i10, this);
        }
        this.f3185s = motionEvent.getRawX();
        this.f3186t = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (interfaceC0705g = this.f3182p) == null) {
            return;
        }
        interfaceC0705g.mo3355a();
        this.f3182p = null;
        int i11 = motionLayout.f3036A;
        if (i11 != -1) {
            m3409g(motionLayout, i11);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m3398S(int i10, MotionLayout motionLayout) {
        C0724d c0724d = this.f3174h.get(i10);
        c0724d.f3459c = c0724d.f3458b;
        int i11 = this.f3176j.get(i10);
        if (i11 > 0) {
            m3398S(i11, motionLayout);
            C0724d c0724d2 = this.f3174h.get(i11);
            if (c0724d2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + C14087a.m74076c(this.f3167a.getContext(), i11));
                return;
            } else {
                c0724d.f3459c += WatchConstant.FAT_FS_ROOT + c0724d2.f3459c;
                c0724d.m3595O(c0724d2);
            }
        } else {
            c0724d.f3459c += "  layout";
            c0724d.m3594N(motionLayout);
        }
        c0724d.m3603h(c0724d);
    }

    /* JADX INFO: renamed from: T */
    public void m3399T(MotionLayout motionLayout) {
        for (int i10 = 0; i10 < this.f3174h.size(); i10++) {
            int iKeyAt = this.f3174h.keyAt(i10);
            if (m3388I(iKeyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m3398S(iKeyAt, motionLayout);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m3400U(int i10, C0724d c0724d) {
        this.f3174h.put(i10, c0724d);
    }

    /* JADX INFO: renamed from: V */
    public void m3401V(int i10) {
        b bVar = this.f3169c;
        if (bVar != null) {
            bVar.m3452E(i10);
        } else {
            this.f3177k = i10;
        }
    }

    /* JADX INFO: renamed from: W */
    public void m3402W(boolean z10) {
        this.f3183q = z10;
        b bVar = this.f3169c;
        if (bVar == null || bVar.f3200l == null) {
            return;
        }
        this.f3169c.f3200l.m3488x(this.f3183q);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0075 A[SYNTHETIC] */
    /* JADX INFO: renamed from: X */
    public void m3403X(int i10, int i11) {
        int iM3650c;
        int iM3650c2;
        b bVar;
        Iterator<b> it;
        b bVar2;
        b bVar3;
        b next;
        C0729i c0729i = this.f3168b;
        if (c0729i != null) {
            iM3650c = c0729i.m3650c(i10, -1, -1);
            if (iM3650c == -1) {
                iM3650c = i10;
            }
            iM3650c2 = this.f3168b.m3650c(i11, -1, -1);
            if (iM3650c2 == -1) {
            }
            bVar = this.f3169c;
            if (bVar == null && bVar.f3191c == i11 && this.f3169c.f3192d == i10) {
                return;
            }
            it = this.f3171e.iterator();
            while (true) {
                if (it.hasNext()) {
                    bVar2 = this.f3172f;
                    for (b bVar4 : this.f3173g) {
                        if (bVar4.f3191c == i11) {
                            bVar2 = bVar4;
                        }
                    }
                    bVar3 = new b(this, bVar2);
                    bVar3.f3192d = iM3650c;
                    bVar3.f3191c = iM3650c2;
                    if (iM3650c != -1) {
                        this.f3171e.add(bVar3);
                    }
                    this.f3169c = bVar3;
                    return;
                }
                next = it.next();
                if ((next.f3191c != iM3650c2 && next.f3192d == iM3650c) || (next.f3191c == i11 && next.f3192d == i10)) {
                    break;
                }
            }
            this.f3169c = next;
            if (next != null || next.f3200l == null) {
            }
            this.f3169c.f3200l.m3488x(this.f3183q);
            return;
        }
        iM3650c = i10;
        iM3650c2 = i11;
        bVar = this.f3169c;
        if (bVar == null) {
        }
        it = this.f3171e.iterator();
        while (true) {
            if (it.hasNext()) {
                bVar2 = this.f3172f;
                while (r3.hasNext()) {
                    if (bVar4.f3191c == i11) {
                        bVar2 = bVar4;
                    }
                }
                bVar3 = new b(this, bVar2);
                bVar3.f3192d = iM3650c;
                bVar3.f3191c = iM3650c2;
                if (iM3650c != -1) {
                    this.f3171e.add(bVar3);
                }
                this.f3169c = bVar3;
                return;
            }
            next = it.next();
            if (next.f3191c != iM3650c2) {
            }
        }
        this.f3169c = next;
        if (next != null) {
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m3404Y(b bVar) {
        this.f3169c = bVar;
        if (bVar == null || bVar.f3200l == null) {
            return;
        }
        this.f3169c.f3200l.m3488x(this.f3183q);
    }

    /* JADX INFO: renamed from: Z */
    public void m3405Z() {
        b bVar = this.f3169c;
        if (bVar == null || bVar.f3200l == null) {
            return;
        }
        this.f3169c.f3200l.m3490z();
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m3406b0() {
        Iterator<b> it = this.f3171e.iterator();
        while (it.hasNext()) {
            if (it.next().f3200l != null) {
                return true;
            }
        }
        b bVar = this.f3169c;
        return (bVar == null || bVar.f3200l == null) ? false : true;
    }

    /* JADX INFO: renamed from: c0 */
    public void m3407c0(int i10, View... viewArr) {
        this.f3184r.m3517h(i10, viewArr);
    }

    /* JADX INFO: renamed from: f */
    public void m3408f(MotionLayout motionLayout, int i10) {
        for (b bVar : this.f3171e) {
            if (bVar.f3201m.size() > 0) {
                Iterator it = bVar.f3201m.iterator();
                while (it.hasNext()) {
                    ((b.a) it.next()).m3464c(motionLayout);
                }
            }
        }
        for (b bVar2 : this.f3173g) {
            if (bVar2.f3201m.size() > 0) {
                Iterator it2 = bVar2.f3201m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).m3464c(motionLayout);
                }
            }
        }
        for (b bVar3 : this.f3171e) {
            if (bVar3.f3201m.size() > 0) {
                Iterator it3 = bVar3.f3201m.iterator();
                while (it3.hasNext()) {
                    ((b.a) it3.next()).m3462a(motionLayout, i10, bVar3);
                }
            }
        }
        for (b bVar4 : this.f3173g) {
            if (bVar4.f3201m.size() > 0) {
                Iterator it4 = bVar4.f3201m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).m3462a(motionLayout, i10, bVar4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m3409g(MotionLayout motionLayout, int i10) {
        b bVar;
        if (m3389J() || this.f3170d) {
            return false;
        }
        for (b bVar2 : this.f3171e) {
            if (bVar2.f3202n != 0 && ((bVar = this.f3169c) != bVar2 || !bVar.m3451D(2))) {
                if (i10 == bVar2.f3192d && (bVar2.f3202n == 4 || bVar2.f3202n == 2)) {
                    MotionLayout.EnumC0709k enumC0709k = MotionLayout.EnumC0709k.FINISHED;
                    motionLayout.setState(enumC0709k);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f3202n == 4) {
                        motionLayout.m3320Z();
                        motionLayout.setState(MotionLayout.EnumC0709k.SETUP);
                        motionLayout.setState(MotionLayout.EnumC0709k.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m3300F(true);
                        motionLayout.setState(MotionLayout.EnumC0709k.SETUP);
                        motionLayout.setState(MotionLayout.EnumC0709k.MOVING);
                        motionLayout.setState(enumC0709k);
                        motionLayout.m3312R();
                    }
                    return true;
                }
                if (i10 == bVar2.f3191c && (bVar2.f3202n == 3 || bVar2.f3202n == 1)) {
                    MotionLayout.EnumC0709k enumC0709k2 = MotionLayout.EnumC0709k.FINISHED;
                    motionLayout.setState(enumC0709k2);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f3202n == 3) {
                        motionLayout.m3322b0();
                        motionLayout.setState(MotionLayout.EnumC0709k.SETUP);
                        motionLayout.setState(MotionLayout.EnumC0709k.MOVING);
                    } else {
                        motionLayout.setProgress(LlmConfig.TEMPERATURE_MIN);
                        motionLayout.m3300F(true);
                        motionLayout.setState(MotionLayout.EnumC0709k.SETUP);
                        motionLayout.setState(MotionLayout.EnumC0709k.MOVING);
                        motionLayout.setState(enumC0709k2);
                        motionLayout.m3312R();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public b m3410h(int i10, float f10, float f11, MotionEvent motionEvent) {
        if (i10 == -1) {
            return this.f3169c;
        }
        List<b> listM3387H = m3387H(i10);
        RectF rectF = new RectF();
        float f12 = LlmConfig.TEMPERATURE_MIN;
        b bVar = null;
        for (b bVar2 : listM3387H) {
            if (!bVar2.f3203o && bVar2.f3200l != null) {
                bVar2.f3200l.m3488x(this.f3183q);
                RectF rectFM3480p = bVar2.f3200l.m3480p(this.f3167a, rectF);
                if (rectFM3480p == null || motionEvent == null || rectFM3480p.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFM3470f = bVar2.f3200l.m3470f(this.f3167a, rectF);
                    if (rectFM3470f == null || motionEvent == null || rectFM3470f.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fM3465a = bVar2.f3200l.m3465a(f10, f11);
                        if (bVar2.f3200l.f3229l && motionEvent != null) {
                            float x10 = motionEvent.getX() - bVar2.f3200l.f3226i;
                            float y10 = motionEvent.getY() - bVar2.f3200l.f3227j;
                            fM3465a = ((float) (Math.atan2(f11 + y10, f10 + x10) - Math.atan2(x10, y10))) * 10.0f;
                        }
                        float f13 = fM3465a * (bVar2.f3191c == i10 ? -1.0f : 1.1f);
                        if (f13 > f12) {
                            bVar = bVar2;
                            f12 = f13;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: i */
    public int m3411i() {
        b bVar = this.f3169c;
        if (bVar != null) {
            return bVar.f3204p;
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public int m3412j() {
        b bVar = this.f3169c;
        if (bVar == null || bVar.f3200l == null) {
            return 0;
        }
        return this.f3169c.f3200l.m3468d();
    }

    /* JADX INFO: renamed from: k */
    public C0724d m3413k(int i10) {
        return m3414l(i10, -1, -1);
    }

    /* JADX INFO: renamed from: l */
    public C0724d m3414l(int i10, int i11, int i12) {
        int iM3650c;
        C0729i c0729i = this.f3168b;
        if (c0729i != null && (iM3650c = c0729i.m3650c(i10, i11, i12)) != -1) {
            i10 = iM3650c;
        }
        if (this.f3174h.get(i10) != null) {
            return this.f3174h.get(i10);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + C14087a.m74076c(this.f3167a.getContext(), i10) + " In MotionScene");
        SparseArray<C0724d> sparseArray = this.f3174h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    /* JADX INFO: renamed from: m */
    public int[] m3415m() {
        int size = this.f3174h.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = this.f3174h.keyAt(i10);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: n */
    public ArrayList<b> m3416n() {
        return this.f3171e;
    }

    /* JADX INFO: renamed from: o */
    public int m3417o() {
        b bVar = this.f3169c;
        return bVar != null ? bVar.f3196h : this.f3177k;
    }

    /* JADX INFO: renamed from: p */
    public int m3418p() {
        b bVar = this.f3169c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f3191c;
    }

    /* JADX INFO: renamed from: q */
    public final int m3419q(Context context, String str) {
        int identifier;
        if (str.contains(WatchConstant.FAT_FS_ROOT)) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    /* JADX INFO: renamed from: r */
    public Interpolator m3420r() {
        int i10 = this.f3169c.f3193e;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(this.f3167a.getContext(), this.f3169c.f3195g);
        }
        if (i10 == -1) {
            return new a(C2086c.m8976c(this.f3169c.f3194f));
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

    /* JADX INFO: renamed from: s */
    public void m3421s(C14099m c14099m) {
        b bVar = this.f3169c;
        if (bVar != null) {
            Iterator it = bVar.f3199k.iterator();
            while (it.hasNext()) {
                ((C14093g) it.next()).m74165b(c14099m);
            }
        } else {
            b bVar2 = this.f3172f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f3199k.iterator();
                while (it2.hasNext()) {
                    ((C14093g) it2.next()).m74165b(c14099m);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public int[] m3422t(String... strArr) {
        int size = this.f3174h.size();
        int[] iArr = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C0724d c0724dValueAt = this.f3174h.valueAt(i11);
            int iKeyAt = this.f3174h.keyAt(i11);
            if (c0724dValueAt.m3592H(strArr)) {
                c0724dValueAt.m3586A();
                iArr[i10] = iKeyAt;
                i10++;
            }
        }
        return Arrays.copyOf(iArr, i10);
    }

    /* JADX INFO: renamed from: u */
    public float m3423u() {
        b bVar = this.f3169c;
        return (bVar == null || bVar.f3200l == null) ? LlmConfig.TEMPERATURE_MIN : this.f3169c.f3200l.m3471g();
    }

    /* JADX INFO: renamed from: v */
    public float m3424v() {
        b bVar = this.f3169c;
        return (bVar == null || bVar.f3200l == null) ? LlmConfig.TEMPERATURE_MIN : this.f3169c.f3200l.m3472h();
    }

    /* JADX INFO: renamed from: w */
    public boolean m3425w() {
        b bVar = this.f3169c;
        if (bVar == null || bVar.f3200l == null) {
            return false;
        }
        return this.f3169c.f3200l.m3473i();
    }

    /* JADX INFO: renamed from: x */
    public float m3426x(float f10, float f11) {
        b bVar = this.f3169c;
        return (bVar == null || bVar.f3200l == null) ? LlmConfig.TEMPERATURE_MIN : this.f3169c.f3200l.m3474j(f10, f11);
    }

    /* JADX INFO: renamed from: y */
    public final int m3427y(int i10) {
        int iM3650c;
        C0729i c0729i = this.f3168b;
        return (c0729i == null || (iM3650c = c0729i.m3650c(i10, -1, -1)) == -1) ? i10 : iM3650c;
    }

    /* JADX INFO: renamed from: z */
    public int m3428z() {
        b bVar = this.f3169c;
        if (bVar == null || bVar.f3200l == null) {
            return 0;
        }
        return this.f3169c.f3200l.m3475k();
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f3189a;

        /* JADX INFO: renamed from: b */
        public boolean f3190b;

        /* JADX INFO: renamed from: c */
        public int f3191c;

        /* JADX INFO: renamed from: d */
        public int f3192d;

        /* JADX INFO: renamed from: e */
        public int f3193e;

        /* JADX INFO: renamed from: f */
        public String f3194f;

        /* JADX INFO: renamed from: g */
        public int f3195g;

        /* JADX INFO: renamed from: h */
        public int f3196h;

        /* JADX INFO: renamed from: i */
        public float f3197i;

        /* JADX INFO: renamed from: j */
        public final C0710a f3198j;

        /* JADX INFO: renamed from: k */
        public ArrayList<C14093g> f3199k;

        /* JADX INFO: renamed from: l */
        public C0711b f3200l;

        /* JADX INFO: renamed from: m */
        public ArrayList<a> f3201m;

        /* JADX INFO: renamed from: n */
        public int f3202n;

        /* JADX INFO: renamed from: o */
        public boolean f3203o;

        /* JADX INFO: renamed from: p */
        public int f3204p;

        /* JADX INFO: renamed from: q */
        public int f3205q;

        /* JADX INFO: renamed from: r */
        public int f3206r;

        /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.a$b$a */
        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a */
            public final b f3207a;

            /* JADX INFO: renamed from: b */
            public int f3208b;

            /* JADX INFO: renamed from: c */
            public int f3209c;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f3208b = -1;
                this.f3209c = 17;
                this.f3207a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.OnClick);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    if (index == R$styleable.OnClick_targetId) {
                        this.f3208b = typedArrayObtainStyledAttributes.getResourceId(index, this.f3208b);
                    } else if (index == R$styleable.OnClick_clickAction) {
                        this.f3209c = typedArrayObtainStyledAttributes.getInt(index, this.f3209c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            /* JADX INFO: renamed from: a */
            public void m3462a(MotionLayout motionLayout, int i10, b bVar) {
                int i11 = this.f3208b;
                View viewFindViewById = motionLayout;
                if (i11 != -1) {
                    viewFindViewById = motionLayout.findViewById(i11);
                }
                if (viewFindViewById == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f3208b);
                    return;
                }
                int i12 = bVar.f3192d;
                int i13 = bVar.f3191c;
                if (i12 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i14 = this.f3209c;
                boolean z10 = false;
                boolean z11 = ((i14 & 1) != 0 && i10 == i12) | ((i14 & 1) != 0 && i10 == i12) | ((i14 & 256) != 0 && i10 == i12) | ((i14 & 16) != 0 && i10 == i13);
                if ((i14 & 4096) != 0 && i10 == i13) {
                    z10 = true;
                }
                if (z11 || z10) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            /* JADX INFO: renamed from: b */
            public boolean m3463b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f3207a;
                if (bVar2 == bVar) {
                    return true;
                }
                int i10 = bVar2.f3191c;
                int i11 = this.f3207a.f3192d;
                if (i11 == -1) {
                    return motionLayout.f3036A != i10;
                }
                int i12 = motionLayout.f3036A;
                return i12 == i11 || i12 == i10;
            }

            /* JADX INFO: renamed from: c */
            public void m3464c(MotionLayout motionLayout) {
                int i10 = this.f3208b;
                if (i10 == -1) {
                    return;
                }
                View viewFindViewById = motionLayout.findViewById(i10);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f3208b);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f3207a.f3198j.f3167a;
                if (motionLayout.m3310P()) {
                    if (this.f3207a.f3192d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        b bVar = this.f3207a;
                        if (currentState == -1) {
                            motionLayout.m3323c0(bVar.f3191c);
                            return;
                        }
                        b bVar2 = new b(bVar.f3198j, this.f3207a);
                        bVar2.f3192d = currentState;
                        bVar2.f3191c = this.f3207a.f3191c;
                        motionLayout.setTransition(bVar2);
                        motionLayout.m3320Z();
                        return;
                    }
                    b bVar3 = this.f3207a.f3198j.f3169c;
                    int i10 = this.f3209c;
                    boolean z10 = false;
                    boolean z11 = ((i10 & 1) == 0 && (i10 & 256) == 0) ? false : true;
                    boolean z12 = ((i10 & 16) == 0 && (i10 & 4096) == 0) ? false : true;
                    if (z11 && z12) {
                        b bVar4 = this.f3207a.f3198j.f3169c;
                        b bVar5 = this.f3207a;
                        if (bVar4 != bVar5) {
                            motionLayout.setTransition(bVar5);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z12 = false;
                            z10 = z11;
                        }
                    } else {
                        z10 = z11;
                    }
                    if (m3463b(bVar3, motionLayout)) {
                        if (z10 && (this.f3209c & 1) != 0) {
                            motionLayout.setTransition(this.f3207a);
                            motionLayout.m3320Z();
                            return;
                        }
                        if (z12 && (this.f3209c & 16) != 0) {
                            motionLayout.setTransition(this.f3207a);
                            motionLayout.m3322b0();
                        } else if (z10 && (this.f3209c & 256) != 0) {
                            motionLayout.setTransition(this.f3207a);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z12 || (this.f3209c & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f3207a);
                            motionLayout.setProgress(LlmConfig.TEMPERATURE_MIN);
                        }
                    }
                }
            }
        }

        public b(C0710a c0710a, b bVar) {
            this.f3189a = -1;
            this.f3190b = false;
            this.f3191c = -1;
            this.f3192d = -1;
            this.f3193e = 0;
            this.f3194f = null;
            this.f3195g = -1;
            this.f3196h = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
            this.f3197i = LlmConfig.TEMPERATURE_MIN;
            this.f3199k = new ArrayList<>();
            this.f3200l = null;
            this.f3201m = new ArrayList<>();
            this.f3202n = 0;
            this.f3203o = false;
            this.f3204p = -1;
            this.f3205q = 0;
            this.f3206r = 0;
            this.f3198j = c0710a;
            this.f3196h = c0710a.f3177k;
            if (bVar != null) {
                this.f3204p = bVar.f3204p;
                this.f3193e = bVar.f3193e;
                this.f3194f = bVar.f3194f;
                this.f3195g = bVar.f3195g;
                this.f3196h = bVar.f3196h;
                this.f3199k = bVar.f3199k;
                this.f3197i = bVar.f3197i;
                this.f3205q = bVar.f3205q;
            }
        }

        /* JADX INFO: renamed from: A */
        public int m3448A() {
            return this.f3192d;
        }

        /* JADX INFO: renamed from: B */
        public C0711b m3449B() {
            return this.f3200l;
        }

        /* JADX INFO: renamed from: C */
        public boolean m3450C() {
            return !this.f3203o;
        }

        /* JADX INFO: renamed from: D */
        public boolean m3451D(int i10) {
            return (i10 & this.f3206r) != 0;
        }

        /* JADX INFO: renamed from: E */
        public void m3452E(int i10) {
            this.f3196h = Math.max(i10, 8);
        }

        /* JADX INFO: renamed from: F */
        public void m3453F(int i10, String str, int i11) {
            this.f3193e = i10;
            this.f3194f = str;
            this.f3195g = i11;
        }

        /* JADX INFO: renamed from: G */
        public void m3454G(int i10) {
            this.f3204p = i10;
        }

        /* JADX INFO: renamed from: t */
        public void m3455t(C14093g c14093g) {
            this.f3199k.add(c14093g);
        }

        /* JADX INFO: renamed from: u */
        public void m3456u(Context context, XmlPullParser xmlPullParser) {
            this.f3201m.add(new a(context, this, xmlPullParser));
        }

        /* JADX INFO: renamed from: v */
        public final void m3457v(C0710a c0710a, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                if (index == R$styleable.Transition_constraintSetEnd) {
                    this.f3191c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3191c);
                    if ("layout".equals(resourceTypeName)) {
                        C0724d c0724d = new C0724d();
                        c0724d.m3590E(context, this.f3191c);
                        c0710a.f3174h.append(this.f3191c, c0724d);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f3191c = c0710a.m3392M(context, this.f3191c);
                    }
                } else if (index == R$styleable.Transition_constraintSetStart) {
                    this.f3192d = typedArray.getResourceId(index, this.f3192d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f3192d);
                    if ("layout".equals(resourceTypeName2)) {
                        C0724d c0724d2 = new C0724d();
                        c0724d2.m3590E(context, this.f3192d);
                        c0710a.f3174h.append(this.f3192d, c0724d2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f3192d = c0710a.m3392M(context, this.f3192d);
                    }
                } else if (index == R$styleable.Transition_motionInterpolator) {
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f3195g = resourceId;
                        if (resourceId != -1) {
                            this.f3193e = -2;
                        }
                    } else if (i11 == 3) {
                        String string = typedArray.getString(index);
                        this.f3194f = string;
                        if (string != null) {
                            if (string.indexOf(WatchConstant.FAT_FS_ROOT) > 0) {
                                this.f3195g = typedArray.getResourceId(index, -1);
                                this.f3193e = -2;
                            } else {
                                this.f3193e = -1;
                            }
                        }
                    } else {
                        this.f3193e = typedArray.getInteger(index, this.f3193e);
                    }
                } else if (index == R$styleable.Transition_duration) {
                    int i12 = typedArray.getInt(index, this.f3196h);
                    this.f3196h = i12;
                    if (i12 < 8) {
                        this.f3196h = 8;
                    }
                } else if (index == R$styleable.Transition_staggered) {
                    this.f3197i = typedArray.getFloat(index, this.f3197i);
                } else if (index == R$styleable.Transition_autoTransition) {
                    this.f3202n = typedArray.getInteger(index, this.f3202n);
                } else if (index == R$styleable.Transition_android_id) {
                    this.f3189a = typedArray.getResourceId(index, this.f3189a);
                } else if (index == R$styleable.Transition_transitionDisable) {
                    this.f3203o = typedArray.getBoolean(index, this.f3203o);
                } else if (index == R$styleable.Transition_pathMotionArc) {
                    this.f3204p = typedArray.getInteger(index, -1);
                } else if (index == R$styleable.Transition_layoutDuringTransition) {
                    this.f3205q = typedArray.getInteger(index, 0);
                } else if (index == R$styleable.Transition_transitionFlags) {
                    this.f3206r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f3192d == -1) {
                this.f3190b = true;
            }
        }

        /* JADX INFO: renamed from: w */
        public final void m3458w(C0710a c0710a, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transition);
            m3457v(c0710a, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: x */
        public int m3459x() {
            return this.f3202n;
        }

        /* JADX INFO: renamed from: y */
        public int m3460y() {
            return this.f3191c;
        }

        /* JADX INFO: renamed from: z */
        public int m3461z() {
            return this.f3205q;
        }

        public b(int i10, C0710a c0710a, int i11, int i12) {
            this.f3189a = -1;
            this.f3190b = false;
            this.f3191c = -1;
            this.f3192d = -1;
            this.f3193e = 0;
            this.f3194f = null;
            this.f3195g = -1;
            this.f3196h = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
            this.f3197i = LlmConfig.TEMPERATURE_MIN;
            this.f3199k = new ArrayList<>();
            this.f3200l = null;
            this.f3201m = new ArrayList<>();
            this.f3202n = 0;
            this.f3203o = false;
            this.f3204p = -1;
            this.f3205q = 0;
            this.f3206r = 0;
            this.f3189a = i10;
            this.f3198j = c0710a;
            this.f3192d = i11;
            this.f3191c = i12;
            this.f3196h = c0710a.f3177k;
            this.f3205q = c0710a.f3178l;
        }

        public b(C0710a c0710a, Context context, XmlPullParser xmlPullParser) {
            this.f3189a = -1;
            this.f3190b = false;
            this.f3191c = -1;
            this.f3192d = -1;
            this.f3193e = 0;
            this.f3194f = null;
            this.f3195g = -1;
            this.f3196h = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
            this.f3197i = LlmConfig.TEMPERATURE_MIN;
            this.f3199k = new ArrayList<>();
            this.f3200l = null;
            this.f3201m = new ArrayList<>();
            this.f3202n = 0;
            this.f3203o = false;
            this.f3204p = -1;
            this.f3205q = 0;
            this.f3206r = 0;
            this.f3196h = c0710a.f3177k;
            this.f3205q = c0710a.f3178l;
            this.f3198j = c0710a;
            m3458w(c0710a, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
