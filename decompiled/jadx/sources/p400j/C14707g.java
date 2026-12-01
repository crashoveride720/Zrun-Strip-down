package p400j;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.widget.C0612f0;
import androidx.appcompat.widget.C0646w0;
import androidx.core.view.AbstractC0755b;
import androidx.core.view.C0756b0;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.p057b.p065d.C3573d;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p424k.MenuItemC15118c;
import p485n1.InterfaceMenuC16375a;
import p614rp.C18248r0;

/* JADX INFO: renamed from: j.g */
/* JADX INFO: loaded from: classes.dex */
public class C14707g extends MenuInflater {

    /* JADX INFO: renamed from: e */
    public static final Class<?>[] f80256e;

    /* JADX INFO: renamed from: f */
    public static final Class<?>[] f80257f;

    /* JADX INFO: renamed from: a */
    public final Object[] f80258a;

    /* JADX INFO: renamed from: b */
    public final Object[] f80259b;

    /* JADX INFO: renamed from: c */
    public Context f80260c;

    /* JADX INFO: renamed from: d */
    public Object f80261d;

    /* JADX INFO: renamed from: j.g$a */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c */
        public static final Class<?>[] f80262c = {MenuItem.class};

        /* JADX INFO: renamed from: a */
        public Object f80263a;

        /* JADX INFO: renamed from: b */
        public Method f80264b;

        public a(Object obj, String str) {
            this.f80263a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f80264b = cls.getMethod(str, f80262c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                Class<?> returnType = this.f80264b.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Method method = this.f80264b;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(this.f80263a, menuItem)).booleanValue();
                }
                method.invoke(this.f80263a, menuItem);
                return true;
            } catch (Exception e10) {
                C3573d.m15456a(e10);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: j.g$b */
    public class b {

        /* JADX INFO: renamed from: A */
        public AbstractC0755b f80265A;

        /* JADX INFO: renamed from: B */
        public CharSequence f80266B;

        /* JADX INFO: renamed from: C */
        public CharSequence f80267C;

        /* JADX INFO: renamed from: D */
        public ColorStateList f80268D = null;

        /* JADX INFO: renamed from: E */
        public PorterDuff.Mode f80269E = null;

        /* JADX INFO: renamed from: a */
        public Menu f80271a;

        /* JADX INFO: renamed from: b */
        public int f80272b;

        /* JADX INFO: renamed from: c */
        public int f80273c;

        /* JADX INFO: renamed from: d */
        public int f80274d;

        /* JADX INFO: renamed from: e */
        public int f80275e;

        /* JADX INFO: renamed from: f */
        public boolean f80276f;

        /* JADX INFO: renamed from: g */
        public boolean f80277g;

        /* JADX INFO: renamed from: h */
        public boolean f80278h;

        /* JADX INFO: renamed from: i */
        public int f80279i;

        /* JADX INFO: renamed from: j */
        public int f80280j;

        /* JADX INFO: renamed from: k */
        public CharSequence f80281k;

        /* JADX INFO: renamed from: l */
        public CharSequence f80282l;

        /* JADX INFO: renamed from: m */
        public int f80283m;

        /* JADX INFO: renamed from: n */
        public char f80284n;

        /* JADX INFO: renamed from: o */
        public int f80285o;

        /* JADX INFO: renamed from: p */
        public char f80286p;

        /* JADX INFO: renamed from: q */
        public int f80287q;

        /* JADX INFO: renamed from: r */
        public int f80288r;

        /* JADX INFO: renamed from: s */
        public boolean f80289s;

        /* JADX INFO: renamed from: t */
        public boolean f80290t;

        /* JADX INFO: renamed from: u */
        public boolean f80291u;

        /* JADX INFO: renamed from: v */
        public int f80292v;

        /* JADX INFO: renamed from: w */
        public int f80293w;

        /* JADX INFO: renamed from: x */
        public String f80294x;

        /* JADX INFO: renamed from: y */
        public String f80295y;

        /* JADX INFO: renamed from: z */
        public String f80296z;

        public b(Menu menu) {
            this.f80271a = menu;
            m76380h();
        }

        /* JADX INFO: renamed from: a */
        public void m76373a() {
            this.f80278h = true;
            m76381i(this.f80271a.add(this.f80272b, this.f80279i, this.f80280j, this.f80281k));
        }

        /* JADX INFO: renamed from: b */
        public SubMenu m76374b() {
            this.f80278h = true;
            SubMenu subMenuAddSubMenu = this.f80271a.addSubMenu(this.f80272b, this.f80279i, this.f80280j, this.f80281k);
            m76381i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* JADX INFO: renamed from: c */
        public final char m76375c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* JADX INFO: renamed from: d */
        public boolean m76376d() {
            return this.f80278h;
        }

        /* JADX INFO: renamed from: e */
        public final <T> T m76377e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C14707g.this.f80260c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m76378f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = C14707g.this.f80260c.obtainStyledAttributes(attributeSet, R$styleable.MenuGroup);
            this.f80272b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MenuGroup_android_id, 0);
            this.f80273c = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_menuCategory, 0);
            this.f80274d = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_orderInCategory, 0);
            this.f80275e = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_checkableBehavior, 0);
            this.f80276f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_visible, true);
            this.f80277g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: g */
        public void m76379g(AttributeSet attributeSet) {
            C0646w0 c0646w0M2774u = C0646w0.m2774u(C14707g.this.f80260c, attributeSet, R$styleable.MenuItem);
            this.f80279i = c0646w0M2774u.m2789n(R$styleable.MenuItem_android_id, 0);
            this.f80280j = (c0646w0M2774u.m2786k(R$styleable.MenuItem_android_menuCategory, this.f80273c) & (-65536)) | (c0646w0M2774u.m2786k(R$styleable.MenuItem_android_orderInCategory, this.f80274d) & 65535);
            this.f80281k = c0646w0M2774u.m2791p(R$styleable.MenuItem_android_title);
            this.f80282l = c0646w0M2774u.m2791p(R$styleable.MenuItem_android_titleCondensed);
            this.f80283m = c0646w0M2774u.m2789n(R$styleable.MenuItem_android_icon, 0);
            this.f80284n = m76375c(c0646w0M2774u.m2790o(R$styleable.MenuItem_android_alphabeticShortcut));
            this.f80285o = c0646w0M2774u.m2786k(R$styleable.MenuItem_alphabeticModifiers, 4096);
            this.f80286p = m76375c(c0646w0M2774u.m2790o(R$styleable.MenuItem_android_numericShortcut));
            this.f80287q = c0646w0M2774u.m2786k(R$styleable.MenuItem_numericModifiers, 4096);
            if (c0646w0M2774u.m2794s(R$styleable.MenuItem_android_checkable)) {
                this.f80288r = c0646w0M2774u.m2776a(R$styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f80288r = this.f80275e;
            }
            this.f80289s = c0646w0M2774u.m2776a(R$styleable.MenuItem_android_checked, false);
            this.f80290t = c0646w0M2774u.m2776a(R$styleable.MenuItem_android_visible, this.f80276f);
            this.f80291u = c0646w0M2774u.m2776a(R$styleable.MenuItem_android_enabled, this.f80277g);
            this.f80292v = c0646w0M2774u.m2786k(R$styleable.MenuItem_showAsAction, -1);
            this.f80296z = c0646w0M2774u.m2790o(R$styleable.MenuItem_android_onClick);
            this.f80293w = c0646w0M2774u.m2789n(R$styleable.MenuItem_actionLayout, 0);
            this.f80294x = c0646w0M2774u.m2790o(R$styleable.MenuItem_actionViewClass);
            String strM2790o = c0646w0M2774u.m2790o(R$styleable.MenuItem_actionProviderClass);
            this.f80295y = strM2790o;
            boolean z10 = strM2790o != null;
            if (z10 && this.f80293w == 0 && this.f80294x == null) {
                this.f80265A = (AbstractC0755b) m76377e(strM2790o, C14707g.f80257f, C14707g.this.f80259b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f80265A = null;
            }
            this.f80266B = c0646w0M2774u.m2791p(R$styleable.MenuItem_contentDescription);
            this.f80267C = c0646w0M2774u.m2791p(R$styleable.MenuItem_tooltipText);
            if (c0646w0M2774u.m2794s(R$styleable.MenuItem_iconTintMode)) {
                this.f80269E = C0612f0.m2540d(c0646w0M2774u.m2786k(R$styleable.MenuItem_iconTintMode, -1), this.f80269E);
            } else {
                this.f80269E = null;
            }
            if (c0646w0M2774u.m2794s(R$styleable.MenuItem_iconTint)) {
                this.f80268D = c0646w0M2774u.m2778c(R$styleable.MenuItem_iconTint);
            } else {
                this.f80268D = null;
            }
            c0646w0M2774u.m2796x();
            this.f80278h = false;
        }

        /* JADX INFO: renamed from: h */
        public void m76380h() {
            this.f80272b = 0;
            this.f80273c = 0;
            this.f80274d = 0;
            this.f80275e = 0;
            this.f80276f = true;
            this.f80277g = true;
        }

        /* JADX INFO: renamed from: i */
        public final void m76381i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f80289s).setVisible(this.f80290t).setEnabled(this.f80291u).setCheckable(this.f80288r >= 1).setTitleCondensed(this.f80282l).setIcon(this.f80283m);
            int i10 = this.f80292v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f80296z != null) {
                if (C14707g.this.f80260c.isRestricted()) {
                    C18248r0.m88772a("The android:onClick attribute cannot be used within a restricted context");
                    return;
                }
                menuItem.setOnMenuItemClickListener(new a(C14707g.this.m76371b(), this.f80296z));
            }
            if (this.f80288r >= 2) {
                if (menuItem instanceof C0538g) {
                    ((C0538g) menuItem).m2225t(true);
                } else if (menuItem instanceof MenuItemC15118c) {
                    ((MenuItemC15118c) menuItem).m78190h(true);
                }
            }
            String str = this.f80294x;
            if (str != null) {
                menuItem.setActionView((View) m76377e(str, C14707g.f80256e, C14707g.this.f80258a));
                z10 = true;
            }
            int i11 = this.f80293w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            AbstractC0755b abstractC0755b = this.f80265A;
            if (abstractC0755b != null) {
                C0756b0.m3845a(menuItem, abstractC0755b);
            }
            C0756b0.m3847c(menuItem, this.f80266B);
            C0756b0.m3851g(menuItem, this.f80267C);
            C0756b0.m3846b(menuItem, this.f80284n, this.f80285o);
            C0756b0.m3850f(menuItem, this.f80286p, this.f80287q);
            PorterDuff.Mode mode = this.f80269E;
            if (mode != null) {
                C0756b0.m3849e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f80268D;
            if (colorStateList != null) {
                C0756b0.m3848d(menuItem, colorStateList);
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f80256e = clsArr;
        f80257f = clsArr;
    }

    public C14707g(Context context) {
        super(context);
        this.f80260c = context;
        Object[] objArr = {context};
        this.f80258a = objArr;
        this.f80259b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public final Object m76370a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m76370a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: b */
    public Object m76371b() {
        if (this.f80261d == null) {
            this.f80261d = m76370a(this.f80260c);
        }
        return this.f80261d;
    }

    /* JADX INFO: renamed from: c */
    public final void m76372c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                } else {
                    C3552j.m15396a("Expecting menu, got ".concat(name));
                    return;
                }
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                C3552j.m15396a("Unexpected end of document");
                return;
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.m76380h();
                    } else if (name2.equals("item")) {
                        if (!bVar.m76376d()) {
                            AbstractC0755b abstractC0755b = bVar.f80265A;
                            if (abstractC0755b == null || !abstractC0755b.mo3835a()) {
                                bVar.m76373a();
                            } else {
                                bVar.m76374b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.m76378f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.m76379g(attributeSet);
                } else if (name3.equals("menu")) {
                    m76372c(xmlPullParser, attributeSet, bVar.m76374b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof InterfaceMenuC16375a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f80260c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof C0536e) {
                    C0536e c0536e = (C0536e) menu;
                    if (c0536e.m2149H()) {
                        c0536e.m2185i0();
                        z10 = true;
                    }
                }
                m76372c(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((C0536e) menu).m2183h0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z10) {
                ((C0536e) menu).m2183h0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
