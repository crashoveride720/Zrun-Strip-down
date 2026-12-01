package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.i */
/* JADX INFO: loaded from: classes.dex */
public class C0729i {

    /* JADX INFO: renamed from: a */
    public int f3609a = -1;

    /* JADX INFO: renamed from: b */
    public int f3610b = -1;

    /* JADX INFO: renamed from: c */
    public int f3611c = -1;

    /* JADX INFO: renamed from: d */
    public SparseArray<a> f3612d = new SparseArray<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f3613a;

        /* JADX INFO: renamed from: b */
        public ArrayList<b> f3614b = new ArrayList<>();

        /* JADX INFO: renamed from: c */
        public int f3615c;

        /* JADX INFO: renamed from: d */
        public boolean f3616d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f3615c = -1;
            this.f3616d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.State_android_id) {
                    this.f3613a = typedArrayObtainStyledAttributes.getResourceId(index, this.f3613a);
                } else if (index == R$styleable.State_constraints) {
                    this.f3615c = typedArrayObtainStyledAttributes.getResourceId(index, this.f3615c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3615c);
                    context.getResources().getResourceName(this.f3615c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f3616d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public void m3652a(b bVar) {
            this.f3614b.add(bVar);
        }

        /* JADX INFO: renamed from: b */
        public int m3653b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f3614b.size(); i10++) {
                if (this.f3614b.get(i10).m3654a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.i$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public float f3617a;

        /* JADX INFO: renamed from: b */
        public float f3618b;

        /* JADX INFO: renamed from: c */
        public float f3619c;

        /* JADX INFO: renamed from: d */
        public float f3620d;

        /* JADX INFO: renamed from: e */
        public int f3621e;

        /* JADX INFO: renamed from: f */
        public boolean f3622f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f3617a = Float.NaN;
            this.f3618b = Float.NaN;
            this.f3619c = Float.NaN;
            this.f3620d = Float.NaN;
            this.f3621e = -1;
            this.f3622f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.Variant_constraints) {
                    this.f3621e = typedArrayObtainStyledAttributes.getResourceId(index, this.f3621e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3621e);
                    context.getResources().getResourceName(this.f3621e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f3622f = true;
                    }
                } else if (index == R$styleable.Variant_region_heightLessThan) {
                    this.f3620d = typedArrayObtainStyledAttributes.getDimension(index, this.f3620d);
                } else if (index == R$styleable.Variant_region_heightMoreThan) {
                    this.f3618b = typedArrayObtainStyledAttributes.getDimension(index, this.f3618b);
                } else if (index == R$styleable.Variant_region_widthLessThan) {
                    this.f3619c = typedArrayObtainStyledAttributes.getDimension(index, this.f3619c);
                } else if (index == R$styleable.Variant_region_widthMoreThan) {
                    this.f3617a = typedArrayObtainStyledAttributes.getDimension(index, this.f3617a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public boolean m3654a(float f10, float f11) {
            if (!Float.isNaN(this.f3617a) && f10 < this.f3617a) {
                return false;
            }
            if (!Float.isNaN(this.f3618b) && f11 < this.f3618b) {
                return false;
            }
            if (Float.isNaN(this.f3619c) || f10 <= this.f3619c) {
                return Float.isNaN(this.f3620d) || f11 <= this.f3620d;
            }
            return false;
        }
    }

    public C0729i(Context context, XmlPullParser xmlPullParser) {
        m3649b(context, xmlPullParser);
    }

    /* JADX INFO: renamed from: a */
    public int m3648a(int i10, int i11, float f10, float f11) {
        a aVar = this.f3612d.get(i11);
        if (aVar == null) {
            return i11;
        }
        if (f10 != -1.0f && f11 != -1.0f) {
            b bVar = null;
            for (b bVar2 : aVar.f3614b) {
                if (bVar2.m3654a(f10, f11)) {
                    if (i10 != bVar2.f3621e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f3621e : aVar.f3615c;
        }
        if (aVar.f3615c != i10) {
            Iterator<b> it = aVar.f3614b.iterator();
            while (it.hasNext()) {
                if (i10 == it.next().f3621e) {
                }
            }
            return aVar.f3615c;
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m3649b(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.StateSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == R$styleable.StateSet_defaultState) {
                this.f3609a = typedArrayObtainStyledAttributes.getResourceId(index, this.f3609a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xmlPullParser);
                                this.f3612d.put(aVar.f3613a, aVar);
                            }
                            break;
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xmlPullParser);
                                if (aVar != null) {
                                    aVar.m3652a(bVar);
                                }
                            }
                            break;
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e11);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m3650c(int i10, int i11, int i12) {
        return m3651d(-1, i10, i11, i12);
    }

    /* JADX INFO: renamed from: d */
    public int m3651d(int i10, int i11, float f10, float f11) {
        int iM3653b;
        if (i10 != i11) {
            a aVar = this.f3612d.get(i11);
            if (aVar == null) {
                return -1;
            }
            int iM3653b2 = aVar.m3653b(f10, f11);
            return iM3653b2 == -1 ? aVar.f3615c : aVar.f3614b.get(iM3653b2).f3621e;
        }
        SparseArray<a> sparseArray = this.f3612d;
        a aVarValueAt = i11 == -1 ? sparseArray.valueAt(0) : sparseArray.get(this.f3610b);
        if (aVarValueAt == null) {
            return -1;
        }
        if ((this.f3611c == -1 || !aVarValueAt.f3614b.get(i10).m3654a(f10, f11)) && i10 != (iM3653b = aVarValueAt.m3653b(f10, f11))) {
            return iM3653b == -1 ? aVarValueAt.f3615c : aVarValueAt.f3614b.get(iM3653b).f3621e;
        }
        return i10;
    }
}
