package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.View;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0602c;
import androidx.appcompat.widget.C0603c0;
import androidx.appcompat.widget.C0608e;
import androidx.appcompat.widget.C0611f;
import androidx.appcompat.widget.C0619j;
import androidx.appcompat.widget.C0627n;
import androidx.appcompat.widget.C0631p;
import androidx.appcompat.widget.C0637s;
import androidx.appcompat.widget.C0639t;
import androidx.appcompat.widget.C0640t0;
import androidx.appcompat.widget.C0643v;
import androidx.core.view.C0762c1;
import com.baidu.p055ar.C3119f0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p400j.C14704d;
import p676v7.C19222g;
import p743y0.C20374l;

/* JADX INFO: renamed from: androidx.appcompat.app.q */
/* JADX INFO: loaded from: classes.dex */
public class C0522q {

    /* JADX INFO: renamed from: b */
    public static final Class<?>[] f1918b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c */
    public static final int[] f1919c = {R.attr.onClick};

    /* JADX INFO: renamed from: d */
    public static final int[] f1920d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e */
    public static final int[] f1921e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f */
    public static final int[] f1922f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g */
    public static final String[] f1923g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h */
    public static final C20374l<String, Constructor<? extends View>> f1924h = new C20374l<>();

    /* JADX INFO: renamed from: a */
    public final Object[] f1925a = new Object[2];

    /* JADX INFO: renamed from: androidx.appcompat.app.q$a */
    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final View f1926a;

        /* JADX INFO: renamed from: b */
        public final String f1927b;

        /* JADX INFO: renamed from: c */
        public Method f1928c;

        /* JADX INFO: renamed from: d */
        public Context f1929d;

        public a(View view, String str) {
            this.f1926a = view;
            this.f1927b = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m2014a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f1927b, View.class)) != null) {
                        this.f1928c = method;
                        this.f1929d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id2 = this.f1926a.getId();
            if (id2 == -1) {
                str = "";
            } else {
                str = " with id '" + this.f1926a.getContext().getResources().getResourceEntryName(id2) + "'";
            }
            C19222g.m92800a("Could not find method ", this.f1927b, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ", this.f1926a.getClass(), str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f1928c == null) {
                m2014a(this.f1926a.getContext());
            }
            try {
                this.f1928c.invoke(this.f1929d, view);
            } catch (IllegalAccessException e10) {
                C3119f0.m13693a("Could not execute non-public method for android:onClick", e10);
            } catch (InvocationTargetException e11) {
                C3119f0.m13693a("Could not execute method for android:onClick", e11);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static Context m1992u(Context context, AttributeSet attributeSet, boolean z10, boolean z11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.View, 0, 0);
        int resourceId = z10 ? typedArrayObtainStyledAttributes.getResourceId(R$styleable.View_android_theme, 0) : 0;
        if (z11 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.View_theme, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof C14704d) && ((C14704d) context).m76365c() == resourceId)) ? context : new C14704d(context, resourceId);
    }

    /* JADX INFO: renamed from: a */
    public final void m1993a(Context context, View view, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1920d);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            C0762c1.m4021p0(view, typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f1921e);
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            C0762c1.m4025r0(view, typedArrayObtainStyledAttributes2.getString(0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f1922f);
        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
            C0762c1.m3961E0(view, typedArrayObtainStyledAttributes3.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes3.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final void m1994b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1919c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: c */
    public C0602c mo1995c(Context context, AttributeSet attributeSet) {
        return new C0602c(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    public AppCompatButton mo1996d(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* JADX INFO: renamed from: e */
    public C0608e mo1997e(Context context, AttributeSet attributeSet) {
        return new C0608e(context, attributeSet);
    }

    /* JADX INFO: renamed from: f */
    public C0611f m1998f(Context context, AttributeSet attributeSet) {
        return new C0611f(context, attributeSet);
    }

    /* JADX INFO: renamed from: g */
    public C0619j m1999g(Context context, AttributeSet attributeSet) {
        return new C0619j(context, attributeSet);
    }

    /* JADX INFO: renamed from: h */
    public C0627n m2000h(Context context, AttributeSet attributeSet) {
        return new C0627n(context, attributeSet);
    }

    /* JADX INFO: renamed from: i */
    public AppCompatImageView m2001i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    /* JADX INFO: renamed from: j */
    public C0631p m2002j(Context context, AttributeSet attributeSet) {
        return new C0631p(context, attributeSet);
    }

    /* JADX INFO: renamed from: k */
    public C0637s mo2003k(Context context, AttributeSet attributeSet) {
        return new C0637s(context, attributeSet);
    }

    /* JADX INFO: renamed from: l */
    public C0639t m2004l(Context context, AttributeSet attributeSet) {
        return new C0639t(context, attributeSet);
    }

    /* JADX INFO: renamed from: m */
    public C0643v m2005m(Context context, AttributeSet attributeSet) {
        return new C0643v(context, attributeSet);
    }

    /* JADX INFO: renamed from: n */
    public AppCompatSpinner m2006n(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    /* JADX INFO: renamed from: o */
    public AppCompatTextView mo2007o(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* JADX INFO: renamed from: p */
    public C0603c0 m2008p(Context context, AttributeSet attributeSet) {
        return new C0603c0(context, attributeSet);
    }

    /* JADX INFO: renamed from: q */
    public View m2009q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final View m2010r(View view, String str, Context context, AttributeSet attributeSet, boolean z10, boolean z11, boolean z12, boolean z13) {
        View viewM2004l;
        Context context2 = (!z10 || view == null) ? context : view.getContext();
        if (z11 || z12) {
            context2 = m1992u(context2, attributeSet, z11, z12);
        }
        if (z13) {
            context2 = C0640t0.m2761b(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                viewM2004l = m2004l(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "CheckedTextView":
                viewM2004l = m1998f(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "MultiAutoCompleteTextView":
                viewM2004l = m2002j(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "TextView":
                viewM2004l = mo2007o(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "ImageButton":
                viewM2004l = m2000h(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "SeekBar":
                viewM2004l = m2005m(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "Spinner":
                viewM2004l = m2006n(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "RadioButton":
                viewM2004l = mo2003k(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "ToggleButton":
                viewM2004l = m2008p(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "ImageView":
                viewM2004l = m2001i(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "AutoCompleteTextView":
                viewM2004l = mo1995c(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "CheckBox":
                viewM2004l = mo1997e(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "EditText":
                viewM2004l = m1999g(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            case "Button":
                viewM2004l = mo1996d(context2, attributeSet);
                m2013v(viewM2004l, str);
                break;
            default:
                viewM2004l = m2009q(context2, str, attributeSet);
                break;
        }
        if (viewM2004l == null && context != context2) {
            viewM2004l = m2012t(context2, str, attributeSet);
        }
        if (viewM2004l != null) {
            m1994b(viewM2004l, attributeSet);
            m1993a(context2, viewM2004l, attributeSet);
        }
        return viewM2004l;
    }

    /* JADX INFO: renamed from: s */
    public final View m2011s(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        C20374l<String, Constructor<? extends View>> c20374l = f1924h;
        Constructor<? extends View> constructor = c20374l.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f1918b);
            c20374l.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f1925a);
    }

    /* JADX INFO: renamed from: t */
    public final View m2012t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f1925a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m2011s(context, str, null);
            }
            int i10 = 0;
            while (true) {
                String[] strArr = f1923g;
                if (i10 >= strArr.length) {
                    return null;
                }
                View viewM2011s = m2011s(context, str, strArr[i10]);
                if (viewM2011s != null) {
                    return viewM2011s;
                }
                i10++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f1925a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m2013v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
