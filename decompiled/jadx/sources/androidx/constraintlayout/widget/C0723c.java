package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.c */
/* JADX INFO: loaded from: classes.dex */
public class C0723c {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f3438a;

    /* JADX INFO: renamed from: b */
    public C0724d f3439b;

    /* JADX INFO: renamed from: c */
    public int f3440c = -1;

    /* JADX INFO: renamed from: d */
    public int f3441d = -1;

    /* JADX INFO: renamed from: e */
    public SparseArray<a> f3442e = new SparseArray<>();

    /* JADX INFO: renamed from: f */
    public SparseArray<C0724d> f3443f = new SparseArray<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f3444a;

        /* JADX INFO: renamed from: b */
        public ArrayList<b> f3445b = new ArrayList<>();

        /* JADX INFO: renamed from: c */
        public int f3446c;

        /* JADX INFO: renamed from: d */
        public C0724d f3447d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f3446c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.State_android_id) {
                    this.f3444a = typedArrayObtainStyledAttributes.getResourceId(index, this.f3444a);
                } else if (index == R$styleable.State_constraints) {
                    this.f3446c = typedArrayObtainStyledAttributes.getResourceId(index, this.f3446c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3446c);
                    context.getResources().getResourceName(this.f3446c);
                    if ("layout".equals(resourceTypeName)) {
                        C0724d c0724d = new C0724d();
                        this.f3447d = c0724d;
                        c0724d.m3608n(context, this.f3446c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public void m3567a(b bVar) {
            this.f3445b.add(bVar);
        }

        /* JADX INFO: renamed from: b */
        public int m3568b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f3445b.size(); i10++) {
                if (this.f3445b.get(i10).m3569a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public float f3448a;

        /* JADX INFO: renamed from: b */
        public float f3449b;

        /* JADX INFO: renamed from: c */
        public float f3450c;

        /* JADX INFO: renamed from: d */
        public float f3451d;

        /* JADX INFO: renamed from: e */
        public int f3452e;

        /* JADX INFO: renamed from: f */
        public C0724d f3453f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f3448a = Float.NaN;
            this.f3449b = Float.NaN;
            this.f3450c = Float.NaN;
            this.f3451d = Float.NaN;
            this.f3452e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.Variant_constraints) {
                    this.f3452e = typedArrayObtainStyledAttributes.getResourceId(index, this.f3452e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3452e);
                    context.getResources().getResourceName(this.f3452e);
                    if ("layout".equals(resourceTypeName)) {
                        C0724d c0724d = new C0724d();
                        this.f3453f = c0724d;
                        c0724d.m3608n(context, this.f3452e);
                    }
                } else if (index == R$styleable.Variant_region_heightLessThan) {
                    this.f3451d = typedArrayObtainStyledAttributes.getDimension(index, this.f3451d);
                } else if (index == R$styleable.Variant_region_heightMoreThan) {
                    this.f3449b = typedArrayObtainStyledAttributes.getDimension(index, this.f3449b);
                } else if (index == R$styleable.Variant_region_widthLessThan) {
                    this.f3450c = typedArrayObtainStyledAttributes.getDimension(index, this.f3450c);
                } else if (index == R$styleable.Variant_region_widthMoreThan) {
                    this.f3448a = typedArrayObtainStyledAttributes.getDimension(index, this.f3448a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public boolean m3569a(float f10, float f11) {
            if (!Float.isNaN(this.f3448a) && f10 < this.f3448a) {
                return false;
            }
            if (!Float.isNaN(this.f3449b) && f11 < this.f3449b) {
                return false;
            }
            if (Float.isNaN(this.f3450c) || f10 <= this.f3450c) {
                return Float.isNaN(this.f3451d) || f11 <= this.f3451d;
            }
            return false;
        }
    }

    public C0723c(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f3438a = constraintLayout;
        m3563a(context, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m3563a(Context context, int i10) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m3564b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                a aVar2 = new a(context, xml);
                                this.f3442e.put(aVar2.f3444a, aVar2);
                                aVar = aVar2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xml);
                                if (aVar != null) {
                                    aVar.m3567a(bVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e10) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i10, e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i10, e11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3564b(Context context, XmlPullParser xmlPullParser) {
        C0724d c0724d = new C0724d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains(WatchConstant.FAT_FS_ROOT) ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c0724d.m3591F(context, xmlPullParser);
                this.f3443f.put(identifier, c0724d);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3565c(AbstractC0726f abstractC0726f) {
    }

    /* JADX INFO: renamed from: d */
    public void m3566d(int i10, float f10, float f11) {
        int iM3568b;
        int i11 = this.f3440c;
        if (i11 == i10) {
            SparseArray<a> sparseArray = this.f3442e;
            a aVarValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(i11);
            int i12 = this.f3441d;
            if ((i12 == -1 || !aVarValueAt.f3445b.get(i12).m3569a(f10, f11)) && this.f3441d != (iM3568b = aVarValueAt.m3568b(f10, f11))) {
                C0724d c0724d = iM3568b == -1 ? this.f3439b : aVarValueAt.f3445b.get(iM3568b).f3453f;
                if (iM3568b != -1) {
                    int i13 = aVarValueAt.f3445b.get(iM3568b).f3452e;
                }
                if (c0724d == null) {
                    return;
                }
                this.f3441d = iM3568b;
                c0724d.m3604i(this.f3438a);
                return;
            }
            return;
        }
        this.f3440c = i10;
        a aVar = this.f3442e.get(i10);
        int iM3568b2 = aVar.m3568b(f10, f11);
        C0724d c0724d2 = iM3568b2 == -1 ? aVar.f3447d : aVar.f3445b.get(iM3568b2).f3453f;
        if (iM3568b2 != -1) {
            int i14 = aVar.f3445b.get(iM3568b2).f3452e;
        }
        if (c0724d2 != null) {
            this.f3441d = iM3568b2;
            c0724d2.m3604i(this.f3438a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =" + f10 + ", " + f11);
    }
}
