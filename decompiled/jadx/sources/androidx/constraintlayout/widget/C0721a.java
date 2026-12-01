package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.a */
/* JADX INFO: loaded from: classes.dex */
public class C0721a {

    /* JADX INFO: renamed from: a */
    public boolean f3412a;

    /* JADX INFO: renamed from: b */
    public String f3413b;

    /* JADX INFO: renamed from: c */
    public a f3414c;

    /* JADX INFO: renamed from: d */
    public int f3415d;

    /* JADX INFO: renamed from: e */
    public float f3416e;

    /* JADX INFO: renamed from: f */
    public String f3417f;

    /* JADX INFO: renamed from: g */
    public boolean f3418g;

    /* JADX INFO: renamed from: h */
    public int f3419h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a */
    public enum a {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public C0721a(C0721a c0721a, Object obj) {
        this.f3412a = false;
        this.f3413b = c0721a.f3413b;
        this.f3414c = c0721a.f3414c;
        m3547k(obj);
    }

    /* JADX INFO: renamed from: b */
    public static HashMap<String, C0721a> m3537b(HashMap<String, C0721a> map, View view) {
        HashMap<String, C0721a> map2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C0721a c0721a = map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new C0721a(c0721a, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new C0721a(c0721a, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e10) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e10);
            } catch (NoSuchMethodException e11) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e11);
            } catch (InvocationTargetException e12) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e12);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: i */
    public static void m3538i(Context context, XmlPullParser xmlPullParser, HashMap<String, C0721a> map) {
        a aVar;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.CustomAttribute);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        a aVar2 = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == R$styleable.CustomAttribute_attributeName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == R$styleable.CustomAttribute_methodName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z10 = true;
            } else if (index == R$styleable.CustomAttribute_customBoolean) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                aVar2 = a.BOOLEAN_TYPE;
            } else {
                if (index == R$styleable.CustomAttribute_customColorValue) {
                    aVar = a.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == R$styleable.CustomAttribute_customColorDrawableValue) {
                    aVar = a.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == R$styleable.CustomAttribute_customPixelDimension) {
                    aVar = a.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, LlmConfig.TEMPERATURE_MIN), context.getResources().getDisplayMetrics()));
                } else if (index == R$styleable.CustomAttribute_customDimension) {
                    aVar = a.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, LlmConfig.TEMPERATURE_MIN));
                } else if (index == R$styleable.CustomAttribute_customFloatValue) {
                    aVar = a.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == R$styleable.CustomAttribute_customIntegerValue) {
                    aVar = a.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == R$styleable.CustomAttribute_customStringValue) {
                    aVar = a.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R$styleable.CustomAttribute_customReference) {
                    aVar = a.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                aVar2 = aVar;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new C0721a(string, aVar2, objValueOf2, z10));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: j */
    public static void m3539j(View view, HashMap<String, C0721a> map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C0721a c0721a = map.get(str);
            String str2 = c0721a.f3412a ? str : "set" + str;
            try {
                int iOrdinal = c0721a.f3414c.ordinal();
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (iOrdinal) {
                    case 0:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c0721a.f3415d));
                        break;
                    case 1:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(c0721a.f3416e));
                        break;
                    case 2:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c0721a.f3419h));
                        break;
                    case 3:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(c0721a.f3419h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(str2, CharSequence.class).invoke(view, c0721a.f3417f);
                        break;
                    case 5:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(c0721a.f3418g));
                        break;
                    case 6:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(c0721a.f3416e));
                        break;
                    case 7:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c0721a.f3415d));
                        break;
                }
            } catch (IllegalAccessException e10) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e10);
            } catch (NoSuchMethodException e11) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + str2, e11);
            } catch (InvocationTargetException e12) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e12);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3540a(View view) {
        String str;
        Class<?> cls = view.getClass();
        String str2 = this.f3413b;
        if (this.f3412a) {
            str = str2;
        } else {
            str = "set" + str2;
        }
        try {
            int iOrdinal = this.f3414c.ordinal();
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            switch (iOrdinal) {
                case 0:
                case 7:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf(this.f3415d));
                    break;
                case 1:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(this.f3416e));
                    break;
                case 2:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf(this.f3419h));
                    break;
                case 3:
                    Method method = cls.getMethod(str, Drawable.class);
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(this.f3419h);
                    method.invoke(view, colorDrawable);
                    break;
                case 4:
                    cls.getMethod(str, CharSequence.class).invoke(view, this.f3417f);
                    break;
                case 5:
                    cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(this.f3418g));
                    break;
                case 6:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(this.f3416e));
                    break;
            }
        } catch (IllegalAccessException e10) {
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName(), e10);
        } catch (NoSuchMethodException e11) {
            Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e11);
        } catch (InvocationTargetException e12) {
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName(), e12);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m3541c() {
        return this.f3413b;
    }

    /* JADX INFO: renamed from: d */
    public a m3542d() {
        return this.f3414c;
    }

    /* JADX INFO: renamed from: e */
    public float m3543e() {
        switch (this.f3414c) {
            case INT_TYPE:
                return this.f3415d;
            case FLOAT_TYPE:
            case DIMENSION_TYPE:
                return this.f3416e;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                C3552j.m15396a("Color does not have a single color to interpolate");
                return LlmConfig.TEMPERATURE_MIN;
            case STRING_TYPE:
                C3552j.m15396a("Cannot interpolate String");
                return LlmConfig.TEMPERATURE_MIN;
            case BOOLEAN_TYPE:
                if (this.f3418g) {
                    return 1.0f;
                }
                return LlmConfig.TEMPERATURE_MIN;
            default:
                return Float.NaN;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m3544f(float[] fArr) {
        switch (this.f3414c) {
            case INT_TYPE:
                fArr[0] = this.f3415d;
                break;
            case FLOAT_TYPE:
                fArr[0] = this.f3416e;
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int i10 = this.f3419h;
                int i11 = (i10 >> 24) & 255;
                float fPow = (float) Math.pow(((i10 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i10 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i10 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i11 / 255.0f;
                break;
            case STRING_TYPE:
                C3552j.m15396a("Color does not have a single color to interpolate");
                break;
            case BOOLEAN_TYPE:
                fArr[0] = this.f3418g ? 1.0f : LlmConfig.TEMPERATURE_MIN;
                break;
            case DIMENSION_TYPE:
                fArr[0] = this.f3416e;
                break;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m3545g() {
        int iOrdinal = this.f3414c.ordinal();
        return (iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 7) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public int m3546h() {
        int iOrdinal = this.f3414c.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }

    /* JADX INFO: renamed from: k */
    public void m3547k(Object obj) {
        switch (this.f3414c) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.f3415d = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
                this.f3416e = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.f3419h = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.f3417f = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.f3418g = ((Boolean) obj).booleanValue();
                break;
            case DIMENSION_TYPE:
                this.f3416e = ((Float) obj).floatValue();
                break;
        }
    }

    public C0721a(String str, a aVar, Object obj, boolean z10) {
        this.f3413b = str;
        this.f3414c = aVar;
        this.f3412a = z10;
        m3547k(obj);
    }
}
