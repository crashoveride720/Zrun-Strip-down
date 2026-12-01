package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.C0534c;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.appcompat.view.menu.InterfaceC0541j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0604c1;
import androidx.appcompat.widget.C0607d1;
import androidx.appcompat.widget.C0617i;
import androidx.appcompat.widget.C0646w0;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.InterfaceC0606d0;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0792j1;
import androidx.core.view.C0800l1;
import androidx.core.view.C0834u;
import androidx.core.view.C0838v;
import androidx.core.view.InterfaceC0795k0;
import androidx.core.widget.C0870g;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.LifecycleOwner;
import com.jieli.component.audio.AudioConfig;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.p259uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C11880q;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import p355h.C14083a;
import p382i1.C14437c;
import p382i1.C14446l;
import p400j.AbstractC14702b;
import p400j.C14704d;
import p400j.C14705e;
import p400j.C14706f;
import p400j.C14707g;
import p400j.WindowCallbackC14709i;
import p402j1.C14715a;
import p426k1.C15182h;
import p490n6.C16412h0;
import p566q1.C17541k;
import p614rp.C18248r0;
import p743y0.C20374l;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatDelegateImpl extends AbstractC0512g implements C0536e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: j0 */
    public static final C20374l<String, Integer> f1789j0 = new C20374l<>();

    /* JADX INFO: renamed from: k0 */
    public static final boolean f1790k0 = false;

    /* JADX INFO: renamed from: l0 */
    public static final int[] f1791l0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: m0 */
    public static final boolean f1792m0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A */
    public boolean f1793A;

    /* JADX INFO: renamed from: B */
    public ViewGroup f1794B;

    /* JADX INFO: renamed from: C */
    public TextView f1795C;

    /* JADX INFO: renamed from: D */
    public View f1796D;

    /* JADX INFO: renamed from: E */
    public boolean f1797E;

    /* JADX INFO: renamed from: F */
    public boolean f1798F;

    /* JADX INFO: renamed from: G */
    public boolean f1799G;

    /* JADX INFO: renamed from: H */
    public boolean f1800H;

    /* JADX INFO: renamed from: I */
    public boolean f1801I;

    /* JADX INFO: renamed from: J */
    public boolean f1802J;

    /* JADX INFO: renamed from: K */
    public boolean f1803K;

    /* JADX INFO: renamed from: L */
    public boolean f1804L;

    /* JADX INFO: renamed from: M */
    public PanelFeatureState[] f1805M;

    /* JADX INFO: renamed from: N */
    public PanelFeatureState f1806N;

    /* JADX INFO: renamed from: O */
    public boolean f1807O;

    /* JADX INFO: renamed from: P */
    public boolean f1808P;

    /* JADX INFO: renamed from: Q */
    public boolean f1809Q;

    /* JADX INFO: renamed from: R */
    public boolean f1810R;

    /* JADX INFO: renamed from: S */
    public Configuration f1811S;

    /* JADX INFO: renamed from: T */
    public int f1812T;

    /* JADX INFO: renamed from: U */
    public int f1813U;

    /* JADX INFO: renamed from: V */
    public int f1814V;

    /* JADX INFO: renamed from: W */
    public boolean f1815W;

    /* JADX INFO: renamed from: X */
    public AbstractC0502p f1816X;

    /* JADX INFO: renamed from: Y */
    public AbstractC0502p f1817Y;

    /* JADX INFO: renamed from: Z */
    public boolean f1818Z;

    /* JADX INFO: renamed from: a0 */
    public int f1819a0;

    /* JADX INFO: renamed from: b0 */
    public final Runnable f1820b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f1821c0;

    /* JADX INFO: renamed from: d0 */
    public Rect f1822d0;

    /* JADX INFO: renamed from: e0 */
    public Rect f1823e0;

    /* JADX INFO: renamed from: f0 */
    public C0522q f1824f0;

    /* JADX INFO: renamed from: g0 */
    public C0524s f1825g0;

    /* JADX INFO: renamed from: h0 */
    public OnBackInvokedDispatcher f1826h0;

    /* JADX INFO: renamed from: i0 */
    public OnBackInvokedCallback f1827i0;

    /* JADX INFO: renamed from: j */
    public final Object f1828j;

    /* JADX INFO: renamed from: k */
    public final Context f1829k;

    /* JADX INFO: renamed from: l */
    public Window f1830l;

    /* JADX INFO: renamed from: m */
    public C0500n f1831m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC0510e f1832n;

    /* JADX INFO: renamed from: o */
    public AbstractC0506a f1833o;

    /* JADX INFO: renamed from: p */
    public MenuInflater f1834p;

    /* JADX INFO: renamed from: q */
    public CharSequence f1835q;

    /* JADX INFO: renamed from: r */
    public InterfaceC0606d0 f1836r;

    /* JADX INFO: renamed from: s */
    public C0494h f1837s;

    /* JADX INFO: renamed from: t */
    public C0505s f1838t;

    /* JADX INFO: renamed from: u */
    public AbstractC14702b f1839u;

    /* JADX INFO: renamed from: v */
    public ActionBarContextView f1840v;

    /* JADX INFO: renamed from: w */
    public PopupWindow f1841w;

    /* JADX INFO: renamed from: x */
    public Runnable f1842x;

    /* JADX INFO: renamed from: y */
    public C0792j1 f1843y;

    /* JADX INFO: renamed from: z */
    public boolean f1844z;

    public static final class PanelFeatureState {

        /* JADX INFO: renamed from: a */
        public int f1845a;

        /* JADX INFO: renamed from: b */
        public int f1846b;

        /* JADX INFO: renamed from: c */
        public int f1847c;

        /* JADX INFO: renamed from: d */
        public int f1848d;

        /* JADX INFO: renamed from: e */
        public int f1849e;

        /* JADX INFO: renamed from: f */
        public int f1850f;

        /* JADX INFO: renamed from: g */
        public ViewGroup f1851g;

        /* JADX INFO: renamed from: h */
        public View f1852h;

        /* JADX INFO: renamed from: i */
        public View f1853i;

        /* JADX INFO: renamed from: j */
        public C0536e f1854j;

        /* JADX INFO: renamed from: k */
        public C0534c f1855k;

        /* JADX INFO: renamed from: l */
        public Context f1856l;

        /* JADX INFO: renamed from: m */
        public boolean f1857m;

        /* JADX INFO: renamed from: n */
        public boolean f1858n;

        /* JADX INFO: renamed from: o */
        public boolean f1859o;

        /* JADX INFO: renamed from: p */
        public boolean f1860p;

        /* JADX INFO: renamed from: q */
        public boolean f1861q = false;

        /* JADX INFO: renamed from: r */
        public boolean f1862r;

        /* JADX INFO: renamed from: s */
        public Bundle f1863s;

        @SuppressLint({"BanParcelableUsage"})
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new C0486a();

            /* JADX INFO: renamed from: a */
            public int f1864a;

            /* JADX INFO: renamed from: b */
            public boolean f1865b;

            /* JADX INFO: renamed from: c */
            public Bundle f1866c;

            /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState$a */
            public class C0486a implements Parcelable.ClassLoaderCreator<SavedState> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m1888a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m1888a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i10) {
                    return new SavedState[i10];
                }
            }

            /* JADX INFO: renamed from: a */
            public static SavedState m1888a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f1864a = parcel.readInt();
                boolean z10 = parcel.readInt() == 1;
                savedState.f1865b = z10;
                if (z10) {
                    savedState.f1866c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f1864a);
                parcel.writeInt(this.f1865b ? 1 : 0);
                if (this.f1865b) {
                    parcel.writeBundle(this.f1866c);
                }
            }
        }

        public PanelFeatureState(int i10) {
            this.f1845a = i10;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC0541j m1884a(InterfaceC0540i.a aVar) {
            if (this.f1854j == null) {
                return null;
            }
            if (this.f1855k == null) {
                C0534c c0534c = new C0534c(this.f1856l, R$layout.abc_list_menu_item_layout);
                this.f1855k = c0534c;
                c0534c.mo2094e(aVar);
                this.f1854j.m2170b(this.f1855k);
            }
            return this.f1855k.m2132c(this.f1851g);
        }

        /* JADX INFO: renamed from: b */
        public boolean m1885b() {
            if (this.f1852h == null) {
                return false;
            }
            return this.f1853i != null || this.f1855k.m2131a().getCount() > 0;
        }

        /* JADX INFO: renamed from: c */
        public void m1886c(C0536e c0536e) {
            C0534c c0534c;
            C0536e c0536e2 = this.f1854j;
            if (c0536e == c0536e2) {
                return;
            }
            if (c0536e2 != null) {
                c0536e2.m2159R(this.f1855k);
            }
            this.f1854j = c0536e;
            if (c0536e == null || (c0534c = this.f1855k) == null) {
                return;
            }
            c0536e.m2170b(c0534c);
        }

        /* JADX INFO: renamed from: d */
        public void m1887d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
            }
            C14704d c14704d = new C14704d(context, 0);
            c14704d.getTheme().setTo(themeNewTheme);
            this.f1856l = c14704d;
            TypedArray typedArrayObtainStyledAttributes = c14704d.obtainStyledAttributes(R$styleable.AppCompatTheme);
            this.f1846b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
            this.f1850f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$a */
    public class RunnableC0487a implements Runnable {
        public RunnableC0487a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f1819a0 & 1) != 0) {
                appCompatDelegateImpl.m1861l0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f1819a0 & 4096) != 0) {
                appCompatDelegateImpl2.m1861l0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f1818Z = false;
            appCompatDelegateImpl3.f1819a0 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$b */
    public class C0488b implements InterfaceC0795k0 {
        public C0488b() {
        }

        @Override // androidx.core.view.InterfaceC0795k0
        public C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
            int iM3872l = c0758b2.m3872l();
            int iM1854h1 = AppCompatDelegateImpl.this.m1854h1(c0758b2, null);
            if (iM3872l != iM1854h1) {
                c0758b2 = c0758b2.m3877r(c0758b2.m3870j(), iM1854h1, c0758b2.m3871k(), c0758b2.m3869i());
            }
            return C0762c1.m3991a0(view, c0758b2);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$c */
    public class C0489c implements ContentFrameLayout.InterfaceC0576a {
        public C0489c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0576a
        /* JADX INFO: renamed from: a */
        public void mo1892a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0576a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.m1858j0();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d */
    public class RunnableC0490d implements Runnable {

        /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d$a */
        public class a extends C0800l1 {
            public a() {
            }

            @Override // androidx.core.view.InterfaceC0796k1
            /* JADX INFO: renamed from: b */
            public void mo1893b(View view) {
                AppCompatDelegateImpl.this.f1840v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f1843y.m4205g(null);
                AppCompatDelegateImpl.this.f1843y = null;
            }

            @Override // androidx.core.view.C0800l1, androidx.core.view.InterfaceC0796k1
            /* JADX INFO: renamed from: c */
            public void mo1894c(View view) {
                AppCompatDelegateImpl.this.f1840v.setVisibility(0);
            }
        }

        public RunnableC0490d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f1841w.showAtLocation(appCompatDelegateImpl.f1840v, 55, 0, 0);
            AppCompatDelegateImpl.this.m1862m0();
            boolean zM1830X0 = AppCompatDelegateImpl.this.m1830X0();
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (!zM1830X0) {
                appCompatDelegateImpl2.f1840v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f1840v.setVisibility(0);
            } else {
                appCompatDelegateImpl2.f1840v.setAlpha(LlmConfig.TEMPERATURE_MIN);
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f1843y = C0762c1.m3998e(appCompatDelegateImpl3.f1840v).m4200b(1.0f);
                AppCompatDelegateImpl.this.f1843y.m4205g(new a());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$e */
    public class C0491e extends C0800l1 {
        public C0491e() {
        }

        @Override // androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: b */
        public void mo1893b(View view) {
            AppCompatDelegateImpl.this.f1840v.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f1843y.m4205g(null);
            AppCompatDelegateImpl.this.f1843y = null;
        }

        @Override // androidx.core.view.C0800l1, androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: c */
        public void mo1894c(View view) {
            AppCompatDelegateImpl.this.f1840v.setVisibility(0);
            if (AppCompatDelegateImpl.this.f1840v.getParent() instanceof View) {
                C0762c1.m4013l0((View) AppCompatDelegateImpl.this.f1840v.getParent());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$f */
    public class C0492f implements InterfaceC0507b {
        public C0492f() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$g */
    public interface InterfaceC0493g {
        /* JADX INFO: renamed from: a */
        boolean mo1895a(int i10);

        View onCreatePanelView(int i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$h */
    public final class C0494h implements InterfaceC0540i.a {
        public C0494h() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: b */
        public void mo1896b(C0536e c0536e, boolean z10) {
            AppCompatDelegateImpl.this.m1841c0(c0536e);
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: c */
        public boolean mo1897c(C0536e c0536e) {
            Window.Callback callbackM1881y0 = AppCompatDelegateImpl.this.m1881y0();
            if (callbackM1881y0 == null) {
                return true;
            }
            callbackM1881y0.onMenuOpened(108, c0536e);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$i */
    public class C0495i implements AbstractC14702b.a {

        /* JADX INFO: renamed from: a */
        public AbstractC14702b.a f1875a;

        /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$i$a */
        public class a extends C0800l1 {
            public a() {
            }

            @Override // androidx.core.view.InterfaceC0796k1
            /* JADX INFO: renamed from: b */
            public void mo1893b(View view) {
                AppCompatDelegateImpl.this.f1840v.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f1841w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f1840v.getParent() instanceof View) {
                    C0762c1.m4013l0((View) AppCompatDelegateImpl.this.f1840v.getParent());
                }
                AppCompatDelegateImpl.this.f1840v.m2256k();
                AppCompatDelegateImpl.this.f1843y.m4205g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f1843y = null;
                C0762c1.m4013l0(appCompatDelegateImpl2.f1794B);
            }
        }

        public C0495i(AbstractC14702b.a aVar) {
            this.f1875a = aVar;
        }

        @Override // p400j.AbstractC14702b.a
        /* JADX INFO: renamed from: a */
        public boolean mo1898a(AbstractC14702b abstractC14702b, Menu menu) {
            return this.f1875a.mo1898a(abstractC14702b, menu);
        }

        @Override // p400j.AbstractC14702b.a
        /* JADX INFO: renamed from: b */
        public void mo1899b(AbstractC14702b abstractC14702b) {
            this.f1875a.mo1899b(abstractC14702b);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f1841w != null) {
                appCompatDelegateImpl.f1830l.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f1842x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f1840v != null) {
                appCompatDelegateImpl2.m1862m0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f1843y = C0762c1.m3998e(appCompatDelegateImpl3.f1840v).m4200b(LlmConfig.TEMPERATURE_MIN);
                AppCompatDelegateImpl.this.f1843y.m4205g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            InterfaceC0510e interfaceC0510e = appCompatDelegateImpl4.f1832n;
            if (interfaceC0510e != null) {
                interfaceC0510e.onSupportActionModeFinished(appCompatDelegateImpl4.f1839u);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f1839u = null;
            C0762c1.m4013l0(appCompatDelegateImpl5.f1794B);
            AppCompatDelegateImpl.this.m1850f1();
        }

        @Override // p400j.AbstractC14702b.a
        /* JADX INFO: renamed from: c */
        public boolean mo1900c(AbstractC14702b abstractC14702b, MenuItem menuItem) {
            return this.f1875a.mo1900c(abstractC14702b, menuItem);
        }

        @Override // p400j.AbstractC14702b.a
        /* JADX INFO: renamed from: d */
        public boolean mo1901d(AbstractC14702b abstractC14702b, Menu menu) {
            C0762c1.m4013l0(AppCompatDelegateImpl.this.f1794B);
            return this.f1875a.mo1901d(abstractC14702b, menu);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$j */
    public static class C0496j {
        /* JADX INFO: renamed from: a */
        public static boolean m1902a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        /* JADX INFO: renamed from: b */
        public static String m1903b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$k */
    public static class C0497k {
        /* JADX INFO: renamed from: a */
        public static void m1904a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        /* JADX INFO: renamed from: b */
        public static C17541k m1905b(Configuration configuration) {
            return C17541k.m85584b(configuration.getLocales().toLanguageTags());
        }

        /* JADX INFO: renamed from: c */
        public static void m1906c(C17541k c17541k) {
            LocaleList.setDefault(LocaleList.forLanguageTags(c17541k.m85590g()));
        }

        /* JADX INFO: renamed from: d */
        public static void m1907d(Configuration configuration, C17541k c17541k) {
            configuration.setLocales(LocaleList.forLanguageTags(c17541k.m85590g()));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$l */
    public static class C0498l {
        /* JADX INFO: renamed from: a */
        public static void m1908a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$m */
    public static class C0499m {
        /* JADX INFO: renamed from: a */
        public static OnBackInvokedDispatcher m1909a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* JADX INFO: renamed from: b */
        public static OnBackInvokedCallback m1910b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.n
                public final void onBackInvoked() {
                    appCompatDelegateImpl.m1801G0();
                }
            };
            C0515j.m1983a(obj).registerOnBackInvokedCallback(CrashStatKey.STATS_REPORT_FINISHED, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        /* JADX INFO: renamed from: c */
        public static void m1911c(Object obj, Object obj2) {
            C0515j.m1983a(obj).unregisterOnBackInvokedCallback(C0514i.m1982a(obj2));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$o */
    public class C0501o extends AbstractC0502p {

        /* JADX INFO: renamed from: c */
        public final PowerManager f1883c;

        public C0501o(Context context) {
            super();
            this.f1883c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0502p
        /* JADX INFO: renamed from: b */
        public IntentFilter mo1917b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0502p
        /* JADX INFO: renamed from: c */
        public int mo1918c() {
            return C0496j.m1902a(this.f1883c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0502p
        /* JADX INFO: renamed from: d */
        public void mo1919d() {
            AppCompatDelegateImpl.this.mo1848f();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$p */
    public abstract class AbstractC0502p {

        /* JADX INFO: renamed from: a */
        public BroadcastReceiver f1885a;

        /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$p$a */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AbstractC0502p.this.mo1919d();
            }
        }

        public AbstractC0502p() {
        }

        /* JADX INFO: renamed from: a */
        public void m1920a() {
            BroadcastReceiver broadcastReceiver = this.f1885a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f1829k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f1885a = null;
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract IntentFilter mo1917b();

        /* JADX INFO: renamed from: c */
        public abstract int mo1918c();

        /* JADX INFO: renamed from: d */
        public abstract void mo1919d();

        /* JADX INFO: renamed from: e */
        public void m1921e() {
            m1920a();
            IntentFilter intentFilterMo1917b = mo1917b();
            if (intentFilterMo1917b == null || intentFilterMo1917b.countActions() == 0) {
                return;
            }
            if (this.f1885a == null) {
                this.f1885a = new a();
            }
            AppCompatDelegateImpl.this.f1829k.registerReceiver(this.f1885a, intentFilterMo1917b);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$q */
    public class C0503q extends AbstractC0502p {

        /* JADX INFO: renamed from: c */
        public final C0528w f1888c;

        public C0503q(C0528w c0528w) {
            super();
            this.f1888c = c0528w;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0502p
        /* JADX INFO: renamed from: b */
        public IntentFilter mo1917b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0502p
        /* JADX INFO: renamed from: c */
        public int mo1918c() {
            return this.f1888c.m2031d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0502p
        /* JADX INFO: renamed from: d */
        public void mo1919d() {
            AppCompatDelegateImpl.this.mo1848f();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$r */
    public class C0504r extends ContentFrameLayout {
        public C0504r(Context context) {
            super(context);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m1922b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m1859k0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m1922b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m1846e0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(C14083a.m74069b(getContext(), i10));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$s */
    public final class C0505s implements InterfaceC0540i.a {
        public C0505s() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: b */
        public void mo1896b(C0536e c0536e, boolean z10) {
            C0536e c0536eMo2147F = c0536e.mo2147F();
            boolean z11 = c0536eMo2147F != c0536e;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z11) {
                c0536e = c0536eMo2147F;
            }
            PanelFeatureState panelFeatureStateM1867p0 = appCompatDelegateImpl.m1867p0(c0536e);
            if (panelFeatureStateM1867p0 != null) {
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                if (!z11) {
                    appCompatDelegateImpl2.m1849f0(panelFeatureStateM1867p0, z10);
                } else {
                    appCompatDelegateImpl2.m1839b0(panelFeatureStateM1867p0.f1845a, panelFeatureStateM1867p0, c0536eMo2147F);
                    AppCompatDelegateImpl.this.m1849f0(panelFeatureStateM1867p0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: c */
        public boolean mo1897c(C0536e c0536e) {
            Window.Callback callbackM1881y0;
            if (c0536e != c0536e.mo2147F()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f1799G || (callbackM1881y0 = appCompatDelegateImpl.m1881y0()) == null || AppCompatDelegateImpl.this.f1810R) {
                return true;
            }
            callbackM1881y0.onMenuOpened(108, c0536e);
            return true;
        }
    }

    public AppCompatDelegateImpl(Context context, Window window, InterfaceC0510e interfaceC0510e, Object obj) {
        C20374l<String, Integer> c20374l;
        Integer num;
        ActivityC0509d activityC0509dM1842c1;
        this.f1843y = null;
        this.f1844z = true;
        this.f1812T = -100;
        this.f1820b0 = new RunnableC0487a();
        this.f1829k = context;
        this.f1832n = interfaceC0510e;
        this.f1828j = obj;
        if (this.f1812T == -100 && (obj instanceof Dialog) && (activityC0509dM1842c1 = m1842c1()) != null) {
            this.f1812T = activityC0509dM1842c1.getDelegate().mo1868q();
        }
        if (this.f1812T == -100 && (num = (c20374l = f1789j0).get(obj.getClass().getName())) != null) {
            this.f1812T = num.intValue();
            c20374l.remove(obj.getClass().getName());
        }
        if (window != null) {
            m1831Y(window);
        }
        C0617i.m2580h();
    }

    /* JADX INFO: renamed from: q0 */
    public static Configuration m1788q0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = LlmConfig.TEMPERATURE_MIN;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            C0497k.m1904a(configuration, configuration2, configuration3);
            int i14 = configuration.touchscreen;
            int i15 = configuration2.touchscreen;
            if (i14 != i15) {
                configuration3.touchscreen = i15;
            }
            int i16 = configuration.keyboard;
            int i17 = configuration2.keyboard;
            if (i16 != i17) {
                configuration3.keyboard = i17;
            }
            int i18 = configuration.keyboardHidden;
            int i19 = configuration2.keyboardHidden;
            if (i18 != i19) {
                configuration3.keyboardHidden = i19;
            }
            int i20 = configuration.navigation;
            int i21 = configuration2.navigation;
            if (i20 != i21) {
                configuration3.navigation = i21;
            }
            int i22 = configuration.navigationHidden;
            int i23 = configuration2.navigationHidden;
            if (i22 != i23) {
                configuration3.navigationHidden = i23;
            }
            int i24 = configuration.orientation;
            int i25 = configuration2.orientation;
            if (i24 != i25) {
                configuration3.orientation = i25;
            }
            int i26 = configuration.screenLayout & 15;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 15)) {
                configuration3.screenLayout |= i27 & 15;
            }
            int i28 = configuration.screenLayout & 192;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & 192)) {
                configuration3.screenLayout |= i29 & 192;
            }
            int i30 = configuration.screenLayout & 48;
            int i31 = configuration2.screenLayout;
            if (i30 != (i31 & 48)) {
                configuration3.screenLayout |= i31 & 48;
            }
            int i32 = configuration.screenLayout & LogType.UNEXP_OTHER;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & LogType.UNEXP_OTHER)) {
                configuration3.screenLayout |= i33 & LogType.UNEXP_OTHER;
            }
            C0498l.m1908a(configuration, configuration2, configuration3);
            int i34 = configuration.uiMode & 15;
            int i35 = configuration2.uiMode;
            if (i34 != (i35 & 15)) {
                configuration3.uiMode |= i35 & 15;
            }
            int i36 = configuration.uiMode & 48;
            int i37 = configuration2.uiMode;
            if (i36 != (i37 & 48)) {
                configuration3.uiMode |= i37 & 48;
            }
            int i38 = configuration.screenWidthDp;
            int i39 = configuration2.screenWidthDp;
            if (i38 != i39) {
                configuration3.screenWidthDp = i39;
            }
            int i40 = configuration.screenHeightDp;
            int i41 = configuration2.screenHeightDp;
            if (i40 != i41) {
                configuration3.screenHeightDp = i41;
            }
            int i42 = configuration.smallestScreenWidthDp;
            int i43 = configuration2.smallestScreenWidthDp;
            if (i42 != i43) {
                configuration3.smallestScreenWidthDp = i43;
            }
            int i44 = configuration.densityDpi;
            int i45 = configuration2.densityDpi;
            if (i44 != i45) {
                configuration3.densityDpi = i45;
            }
        }
        return configuration3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: A */
    public void mo1789A() {
        if (this.f1828j instanceof Activity) {
            AbstractC0512g.m1960G(this);
        }
        if (this.f1818Z) {
            this.f1830l.getDecorView().removeCallbacks(this.f1820b0);
        }
        this.f1810R = true;
        if (this.f1812T != -100) {
            Object obj = this.f1828j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f1789j0.put(this.f1828j.getClass().getName(), Integer.valueOf(this.f1812T));
            } else {
                f1789j0.remove(this.f1828j.getClass().getName());
            }
        } else {
            f1789j0.remove(this.f1828j.getClass().getName());
        }
        AbstractC0506a abstractC0506a = this.f1833o;
        if (abstractC0506a != null) {
            abstractC0506a.mo1930m();
        }
        m1843d0();
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m1790A0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f1853i;
        if (view != null) {
            panelFeatureState.f1852h = view;
            return true;
        }
        if (panelFeatureState.f1854j == null) {
            return false;
        }
        if (this.f1838t == null) {
            this.f1838t = new C0505s();
        }
        View view2 = (View) panelFeatureState.m1884a(this.f1838t);
        panelFeatureState.f1852h = view2;
        return view2 != null;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: B */
    public void mo1791B(Bundle bundle) {
        m1864n0();
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m1792B0(PanelFeatureState panelFeatureState) {
        panelFeatureState.m1887d(m1869r0());
        panelFeatureState.f1851g = new C0504r(panelFeatureState.f1856l);
        panelFeatureState.f1847c = 81;
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: C */
    public void mo1793C() {
        AbstractC0506a abstractC0506aMo1873u = mo1873u();
        if (abstractC0506aMo1873u != null) {
            abstractC0506aMo1873u.mo1938u(true);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final boolean m1794C0(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.f1829k;
        int i10 = panelFeatureState.f1845a;
        if ((i10 == 0 || i10 == 108) && this.f1836r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                C14704d c14704d = new C14704d(context, 0);
                c14704d.getTheme().setTo(themeNewTheme);
                context = c14704d;
            }
        }
        C0536e c0536e = new C0536e(context);
        c0536e.mo2164W(this);
        panelFeatureState.m1886c(c0536e);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: D */
    public void mo1795D(Bundle bundle) {
    }

    /* JADX INFO: renamed from: D0 */
    public final void m1796D0(int i10) {
        this.f1819a0 = (1 << i10) | this.f1819a0;
        if (this.f1818Z) {
            return;
        }
        C0762c1.m4003g0(this.f1830l.getDecorView(), this.f1820b0);
        this.f1818Z = true;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: E */
    public void mo1797E() {
        m1827W(true, false);
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m1798E0() {
        return this.f1844z;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: F */
    public void mo1799F() {
        AbstractC0506a abstractC0506aMo1873u = mo1873u();
        if (abstractC0506aMo1873u != null) {
            abstractC0506aMo1873u.mo1938u(false);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public int m1800F0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return m1874u0(context).mo1918c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return m1872t0(context).mo1918c();
                }
                C18248r0.m88772a("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                return 0;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m1801G0() {
        boolean z10 = this.f1807O;
        this.f1807O = false;
        PanelFeatureState panelFeatureStateM1878w0 = m1878w0(0, false);
        if (panelFeatureStateM1878w0 != null && panelFeatureStateM1878w0.f1859o) {
            if (!z10) {
                m1849f0(panelFeatureStateM1878w0, true);
            }
            return true;
        }
        AbstractC14702b abstractC14702b = this.f1839u;
        if (abstractC14702b != null) {
            abstractC14702b.mo2057c();
            return true;
        }
        AbstractC0506a abstractC0506aMo1873u = mo1873u();
        return abstractC0506aMo1873u != null && abstractC0506aMo1873u.mo1924g();
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m1802H0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.f1807O = (keyEvent.getFlags() & 128) != 0;
        } else if (i10 == 82) {
            m1804I0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: I */
    public boolean mo1803I(int i10) {
        int iM1824U0 = m1824U0(i10);
        if (this.f1803K && iM1824U0 == 108) {
            return false;
        }
        if (this.f1799G && iM1824U0 == 1) {
            this.f1799G = false;
        }
        if (iM1824U0 == 1) {
            m1840b1();
            this.f1803K = true;
            return true;
        }
        if (iM1824U0 == 2) {
            m1840b1();
            this.f1797E = true;
            return true;
        }
        if (iM1824U0 == 5) {
            m1840b1();
            this.f1798F = true;
            return true;
        }
        if (iM1824U0 == 10) {
            m1840b1();
            this.f1801I = true;
            return true;
        }
        if (iM1824U0 == 108) {
            m1840b1();
            this.f1799G = true;
            return true;
        }
        if (iM1824U0 != 109) {
            return this.f1830l.requestFeature(iM1824U0);
        }
        m1840b1();
        this.f1800H = true;
        return true;
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m1804I0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateM1878w0 = m1878w0(i10, true);
        if (panelFeatureStateM1878w0.f1859o) {
            return false;
        }
        return m1822S0(panelFeatureStateM1878w0, keyEvent);
    }

    /* JADX INFO: renamed from: J0 */
    public boolean m1805J0(int i10, KeyEvent keyEvent) {
        AbstractC0506a abstractC0506aMo1873u = mo1873u();
        if (abstractC0506aMo1873u != null && abstractC0506aMo1873u.mo1931n(i10, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f1806N;
        if (panelFeatureState != null && m1820R0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.f1806N;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f1858n = true;
            }
            return true;
        }
        if (this.f1806N == null) {
            PanelFeatureState panelFeatureStateM1878w0 = m1878w0(0, true);
            m1822S0(panelFeatureStateM1878w0, keyEvent);
            boolean zM1820R0 = m1820R0(panelFeatureStateM1878w0, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateM1878w0.f1857m = false;
            if (zM1820R0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: K */
    public void mo1806K(int i10) {
        m1864n0();
        ViewGroup viewGroup = (ViewGroup) this.f1794B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1829k).inflate(i10, viewGroup);
        this.f1831m.m1913c(this.f1830l.getCallback());
    }

    /* JADX INFO: renamed from: K0 */
    public boolean m1807K0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                m1809L0(0, keyEvent);
                return true;
            }
        } else if (m1801G0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: L */
    public void mo1808L(View view) {
        m1864n0();
        ViewGroup viewGroup = (ViewGroup) this.f1794B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f1831m.m1913c(this.f1830l.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX INFO: renamed from: L0 */
    public final boolean m1809L0(int i10, KeyEvent keyEvent) {
        boolean zM1822S0;
        InterfaceC0606d0 interfaceC0606d0;
        if (this.f1839u != null) {
            return false;
        }
        boolean zMo2260b = true;
        PanelFeatureState panelFeatureStateM1878w0 = m1878w0(i10, true);
        if (i10 != 0 || (interfaceC0606d0 = this.f1836r) == null || !interfaceC0606d0.mo2259a() || ViewConfiguration.get(this.f1829k).hasPermanentMenuKey()) {
            boolean z10 = panelFeatureStateM1878w0.f1859o;
            if (z10 || panelFeatureStateM1878w0.f1858n) {
                m1849f0(panelFeatureStateM1878w0, true);
                zMo2260b = z10;
            } else if (panelFeatureStateM1878w0.f1857m) {
                if (panelFeatureStateM1878w0.f1862r) {
                    panelFeatureStateM1878w0.f1857m = false;
                    zM1822S0 = m1822S0(panelFeatureStateM1878w0, keyEvent);
                } else {
                    zM1822S0 = true;
                }
                if (zM1822S0) {
                    m1816P0(panelFeatureStateM1878w0, keyEvent);
                } else {
                    zMo2260b = false;
                }
            } else {
                zMo2260b = false;
            }
        } else if (this.f1836r.mo2263e()) {
            zMo2260b = this.f1836r.mo2260b();
        } else if (this.f1810R || !m1822S0(panelFeatureStateM1878w0, keyEvent)) {
            zMo2260b = false;
        } else {
            zMo2260b = this.f1836r.mo2261c();
        }
        if (zMo2260b) {
            AudioManager audioManager = (AudioManager) this.f1829k.getApplicationContext().getSystemService(AudioConfig.DIR_AUDIO);
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zMo2260b;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zMo2260b;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: M */
    public void mo1810M(View view, ViewGroup.LayoutParams layoutParams) {
        m1864n0();
        ViewGroup viewGroup = (ViewGroup) this.f1794B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f1831m.m1913c(this.f1830l.getCallback());
    }

    /* JADX INFO: renamed from: M0 */
    public void m1811M0(int i10) {
        AbstractC0506a abstractC0506aMo1873u;
        if (i10 != 108 || (abstractC0506aMo1873u = mo1873u()) == null) {
            return;
        }
        abstractC0506aMo1873u.mo1925h(true);
    }

    /* JADX INFO: renamed from: N0 */
    public void m1812N0(int i10) {
        if (i10 == 108) {
            AbstractC0506a abstractC0506aMo1873u = mo1873u();
            if (abstractC0506aMo1873u != null) {
                abstractC0506aMo1873u.mo1925h(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            PanelFeatureState panelFeatureStateM1878w0 = m1878w0(i10, true);
            if (panelFeatureStateM1878w0.f1859o) {
                m1849f0(panelFeatureStateM1878w0, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: O */
    public void mo1813O(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.mo1813O(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f1826h0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f1827i0) != null) {
            C0499m.m1911c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f1827i0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f1828j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f1826h0 = onBackInvokedDispatcher;
            } else {
                this.f1826h0 = C0499m.m1909a((Activity) this.f1828j);
            }
        } else {
            this.f1826h0 = onBackInvokedDispatcher;
        }
        m1850f1();
    }

    /* JADX INFO: renamed from: O0 */
    public void m1814O0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: P */
    public void mo1815P(Toolbar toolbar) {
        if (this.f1828j instanceof Activity) {
            AbstractC0506a abstractC0506aMo1873u = mo1873u();
            if (abstractC0506aMo1873u instanceof C0529x) {
                C18248r0.m88772a("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                return;
            }
            this.f1834p = null;
            if (abstractC0506aMo1873u != null) {
                abstractC0506aMo1873u.mo1930m();
            }
            this.f1833o = null;
            if (toolbar != null) {
                C0526u c0526u = new C0526u(toolbar, m1879x0(), this.f1831m);
                this.f1833o = c0526u;
                this.f1831m.m1915e(c0526u.f1933c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f1831m.m1915e(null);
            }
            mo1877w();
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: P0 */
    public final void m1816P0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.f1859o || this.f1810R) {
            return;
        }
        if (panelFeatureState.f1845a == 0 && (this.f1829k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackM1881y0 = m1881y0();
        if (callbackM1881y0 != null && !callbackM1881y0.onMenuOpened(panelFeatureState.f1845a, panelFeatureState.f1854j)) {
            m1849f0(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1829k.getSystemService("window");
        if (windowManager != null && m1822S0(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.f1851g;
            if (viewGroup != null && !panelFeatureState.f1861q) {
                View view = panelFeatureState.f1853i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                panelFeatureState.f1858n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, panelFeatureState.f1848d, panelFeatureState.f1849e, 1002, 8519680, -3);
                layoutParams2.gravity = panelFeatureState.f1847c;
                layoutParams2.windowAnimations = panelFeatureState.f1850f;
                windowManager.addView(panelFeatureState.f1851g, layoutParams2);
                panelFeatureState.f1859o = true;
                if (panelFeatureState.f1845a == 0) {
                    m1850f1();
                }
            }
            if (viewGroup == null) {
                if (!m1792B0(panelFeatureState) || panelFeatureState.f1851g == null) {
                    return;
                }
            } else if (panelFeatureState.f1861q && viewGroup.getChildCount() > 0) {
                panelFeatureState.f1851g.removeAllViews();
            }
            if (!m1790A0(panelFeatureState) || !panelFeatureState.m1885b()) {
                panelFeatureState.f1861q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = panelFeatureState.f1852h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            panelFeatureState.f1851g.setBackgroundResource(panelFeatureState.f1846b);
            ViewParent parent = panelFeatureState.f1852h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(panelFeatureState.f1852h);
            }
            panelFeatureState.f1851g.addView(panelFeatureState.f1852h, layoutParams3);
            if (!panelFeatureState.f1852h.hasFocus()) {
                panelFeatureState.f1852h.requestFocus();
            }
            i10 = -2;
            panelFeatureState.f1858n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, panelFeatureState.f1848d, panelFeatureState.f1849e, 1002, 8519680, -3);
            layoutParams4.gravity = panelFeatureState.f1847c;
            layoutParams4.windowAnimations = panelFeatureState.f1850f;
            windowManager.addView(panelFeatureState.f1851g, layoutParams4);
            panelFeatureState.f1859o = true;
            if (panelFeatureState.f1845a == 0) {
                m1850f1();
            }
        }
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: Q */
    public void mo1817Q(int i10) {
        this.f1813U = i10;
    }

    /* JADX INFO: renamed from: Q0 */
    public final AbstractC0506a m1818Q0() {
        return this.f1833o;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: R */
    public final void mo1819R(CharSequence charSequence) {
        this.f1835q = charSequence;
        InterfaceC0606d0 interfaceC0606d0 = this.f1836r;
        if (interfaceC0606d0 != null) {
            interfaceC0606d0.setWindowTitle(charSequence);
            return;
        }
        if (m1818Q0() != null) {
            m1818Q0().mo1940w(charSequence);
            return;
        }
        TextView textView = this.f1795C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m1820R0(PanelFeatureState panelFeatureState, int i10, KeyEvent keyEvent, int i11) {
        C0536e c0536e;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f1857m || m1822S0(panelFeatureState, keyEvent)) && (c0536e = panelFeatureState.f1854j) != null) {
            zPerformShortcut = c0536e.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.f1836r == null) {
            m1849f0(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: S */
    public AbstractC14702b mo1821S(AbstractC14702b.a aVar) {
        InterfaceC0510e interfaceC0510e;
        if (aVar == null) {
            C16412h0.m82600a("ActionMode callback can not be null.");
            return null;
        }
        AbstractC14702b abstractC14702b = this.f1839u;
        if (abstractC14702b != null) {
            abstractC14702b.mo2057c();
        }
        C0495i c0495i = new C0495i(aVar);
        AbstractC0506a abstractC0506aMo1873u = mo1873u();
        if (abstractC0506aMo1873u != null) {
            AbstractC14702b abstractC14702bMo1941x = abstractC0506aMo1873u.mo1941x(c0495i);
            this.f1839u = abstractC14702bMo1941x;
            if (abstractC14702bMo1941x != null && (interfaceC0510e = this.f1832n) != null) {
                interfaceC0510e.onSupportActionModeStarted(abstractC14702bMo1941x);
            }
        }
        if (this.f1839u == null) {
            this.f1839u = m1837a1(c0495i);
        }
        m1850f1();
        return this.f1839u;
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m1822S0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        InterfaceC0606d0 interfaceC0606d0;
        InterfaceC0606d0 interfaceC0606d1;
        InterfaceC0606d0 interfaceC0606d2;
        if (this.f1810R) {
            return false;
        }
        if (panelFeatureState.f1857m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f1806N;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            m1849f0(panelFeatureState2, false);
        }
        Window.Callback callbackM1881y0 = m1881y0();
        if (callbackM1881y0 != null) {
            panelFeatureState.f1853i = callbackM1881y0.onCreatePanelView(panelFeatureState.f1845a);
        }
        int i10 = panelFeatureState.f1845a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (interfaceC0606d2 = this.f1836r) != null) {
            interfaceC0606d2.mo2264f();
        }
        if (panelFeatureState.f1853i == null && (!z10 || !(m1818Q0() instanceof C0526u))) {
            C0536e c0536e = panelFeatureState.f1854j;
            if (c0536e == null || panelFeatureState.f1862r) {
                if (c0536e == null && (!m1794C0(panelFeatureState) || panelFeatureState.f1854j == null)) {
                    return false;
                }
                if (z10 && this.f1836r != null) {
                    if (this.f1837s == null) {
                        this.f1837s = new C0494h();
                    }
                    this.f1836r.mo2262d(panelFeatureState.f1854j, this.f1837s);
                }
                panelFeatureState.f1854j.m2185i0();
                if (!callbackM1881y0.onCreatePanelMenu(panelFeatureState.f1845a, panelFeatureState.f1854j)) {
                    panelFeatureState.m1886c(null);
                    if (z10 && (interfaceC0606d0 = this.f1836r) != null) {
                        interfaceC0606d0.mo2262d(null, this.f1837s);
                    }
                    return false;
                }
                panelFeatureState.f1862r = false;
            }
            panelFeatureState.f1854j.m2185i0();
            Bundle bundle = panelFeatureState.f1863s;
            if (bundle != null) {
                panelFeatureState.f1854j.m2160S(bundle);
                panelFeatureState.f1863s = null;
            }
            if (!callbackM1881y0.onPreparePanel(0, panelFeatureState.f1853i, panelFeatureState.f1854j)) {
                if (z10 && (interfaceC0606d1 = this.f1836r) != null) {
                    interfaceC0606d1.mo2262d(null, this.f1837s);
                }
                panelFeatureState.f1854j.m2183h0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f1860p = z11;
            panelFeatureState.f1854j.setQwertyMode(z11);
            panelFeatureState.f1854j.m2183h0();
        }
        panelFeatureState.f1857m = true;
        panelFeatureState.f1858n = false;
        this.f1806N = panelFeatureState;
        return true;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m1823T0(boolean z10) {
        InterfaceC0606d0 interfaceC0606d0 = this.f1836r;
        if (interfaceC0606d0 == null || !interfaceC0606d0.mo2259a() || (ViewConfiguration.get(this.f1829k).hasPermanentMenuKey() && !this.f1836r.mo2265g())) {
            PanelFeatureState panelFeatureStateM1878w0 = m1878w0(0, true);
            panelFeatureStateM1878w0.f1861q = true;
            m1849f0(panelFeatureStateM1878w0, false);
            m1816P0(panelFeatureStateM1878w0, null);
            return;
        }
        Window.Callback callbackM1881y0 = m1881y0();
        if (this.f1836r.mo2263e() && z10) {
            this.f1836r.mo2260b();
            if (this.f1810R) {
                return;
            }
            callbackM1881y0.onPanelClosed(108, m1878w0(0, true).f1854j);
            return;
        }
        if (callbackM1881y0 == null || this.f1810R) {
            return;
        }
        if (this.f1818Z && (this.f1819a0 & 1) != 0) {
            this.f1830l.getDecorView().removeCallbacks(this.f1820b0);
            this.f1820b0.run();
        }
        PanelFeatureState panelFeatureStateM1878w1 = m1878w0(0, true);
        C0536e c0536e = panelFeatureStateM1878w1.f1854j;
        if (c0536e == null || panelFeatureStateM1878w1.f1862r || !callbackM1881y0.onPreparePanel(0, panelFeatureStateM1878w1.f1853i, c0536e)) {
            return;
        }
        callbackM1881y0.onMenuOpened(108, panelFeatureStateM1878w1.f1854j);
        this.f1836r.mo2261c();
    }

    /* JADX INFO: renamed from: U0 */
    public final int m1824U0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m1825V(boolean z10) {
        return m1827W(z10, true);
    }

    /* JADX INFO: renamed from: V0 */
    public void m1826V0(Configuration configuration, C17541k c17541k) {
        C0497k.m1907d(configuration, c17541k);
    }

    /* JADX INFO: renamed from: W */
    public final boolean m1827W(boolean z10, boolean z11) {
        if (this.f1810R) {
            return false;
        }
        int iM1836a0 = m1836a0();
        int iM1800F0 = m1800F0(this.f1829k, iM1836a0);
        C17541k c17541kM1833Z = Build.VERSION.SDK_INT < 33 ? m1833Z(this.f1829k) : null;
        if (!z11 && c17541kM1833Z != null) {
            c17541kM1833Z = m1876v0(this.f1829k.getResources().getConfiguration());
        }
        boolean zM1847e1 = m1847e1(iM1800F0, c17541kM1833Z, z10);
        if (iM1836a0 == 0) {
            m1874u0(this.f1829k).m1921e();
        } else {
            AbstractC0502p abstractC0502p = this.f1816X;
            if (abstractC0502p != null) {
                abstractC0502p.m1920a();
            }
        }
        if (iM1836a0 == 3) {
            m1872t0(this.f1829k).m1921e();
            return zM1847e1;
        }
        AbstractC0502p abstractC0502p2 = this.f1817Y;
        if (abstractC0502p2 != null) {
            abstractC0502p2.m1920a();
        }
        return zM1847e1;
    }

    /* JADX INFO: renamed from: W0 */
    public void m1828W0(C17541k c17541k) {
        C0497k.m1906c(c17541k);
    }

    /* JADX INFO: renamed from: X */
    public final void m1829X() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f1794B.findViewById(R.id.content);
        View decorView = this.f1830l.getDecorView();
        contentFrameLayout.m2362a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f1829k.obtainStyledAttributes(R$styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m1830X0() {
        ViewGroup viewGroup;
        return this.f1793A && (viewGroup = this.f1794B) != null && viewGroup.isLaidOut();
    }

    /* JADX INFO: renamed from: Y */
    public final void m1831Y(Window window) {
        if (this.f1830l != null) {
            C18248r0.m88772a("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof C0500n) {
            C18248r0.m88772a("AppCompat has already installed itself into the Window");
            return;
        }
        C0500n c0500n = new C0500n(callback);
        this.f1831m = c0500n;
        window.setCallback(c0500n);
        C0646w0 c0646w0M2774u = C0646w0.m2774u(this.f1829k, null, f1791l0);
        Drawable drawableM2783h = c0646w0M2774u.m2783h(0);
        if (drawableM2783h != null) {
            window.setBackgroundDrawable(drawableM2783h);
        }
        c0646w0M2774u.m2796x();
        this.f1830l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f1826h0 != null) {
            return;
        }
        mo1813O(null);
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m1832Y0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f1830l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* JADX INFO: renamed from: Z */
    public C17541k m1833Z(Context context) {
        C17541k c17541kM1974t;
        if (Build.VERSION.SDK_INT >= 33 || (c17541kM1974t = AbstractC0512g.m1974t()) == null) {
            return null;
        }
        C17541k c17541kM1876v0 = m1876v0(context.getApplicationContext().getResources().getConfiguration());
        C17541k c17541kM2022b = C0525t.m2022b(c17541kM1974t, c17541kM1876v0);
        return c17541kM2022b.m85588e() ? c17541kM1876v0 : c17541kM2022b;
    }

    /* JADX INFO: renamed from: Z0 */
    public boolean m1834Z0() {
        if (this.f1826h0 == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateM1878w0 = m1878w0(0, false);
        return (panelFeatureStateM1878w0 != null && panelFeatureStateM1878w0.f1859o) || this.f1839u != null;
    }

    @Override // androidx.appcompat.view.menu.C0536e.a
    /* JADX INFO: renamed from: a */
    public boolean mo1835a(C0536e c0536e, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateM1867p0;
        Window.Callback callbackM1881y0 = m1881y0();
        if (callbackM1881y0 == null || this.f1810R || (panelFeatureStateM1867p0 = m1867p0(c0536e.mo2147F())) == null) {
            return false;
        }
        return callbackM1881y0.onMenuItemSelected(panelFeatureStateM1867p0.f1845a, menuItem);
    }

    /* JADX INFO: renamed from: a0 */
    public final int m1836a0() {
        int i10 = this.f1812T;
        return i10 != -100 ? i10 : AbstractC0512g.m1972o();
    }

    /* JADX INFO: renamed from: a1 */
    public AbstractC14702b m1837a1(AbstractC14702b.a aVar) {
        AbstractC14702b abstractC14702bOnWindowStartingSupportActionMode;
        InterfaceC0510e interfaceC0510e;
        m1862m0();
        AbstractC14702b abstractC14702b = this.f1839u;
        if (abstractC14702b != null) {
            abstractC14702b.mo2057c();
        }
        if (!(aVar instanceof C0495i)) {
            aVar = new C0495i(aVar);
        }
        InterfaceC0510e interfaceC0510e2 = this.f1832n;
        if (interfaceC0510e2 == null || this.f1810R) {
            abstractC14702bOnWindowStartingSupportActionMode = null;
        } else {
            try {
                abstractC14702bOnWindowStartingSupportActionMode = interfaceC0510e2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
                abstractC14702bOnWindowStartingSupportActionMode = null;
            }
        }
        if (abstractC14702bOnWindowStartingSupportActionMode != null) {
            this.f1839u = abstractC14702bOnWindowStartingSupportActionMode;
        } else {
            if (this.f1840v == null) {
                if (this.f1802J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f1829k.getTheme();
                    theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    int i10 = typedValue.resourceId;
                    Context c14704d = this.f1829k;
                    if (i10 != 0) {
                        Resources.Theme themeNewTheme = c14704d.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        c14704d = new C14704d(this.f1829k, 0);
                        c14704d.getTheme().setTo(themeNewTheme);
                    }
                    this.f1840v = new ActionBarContextView(c14704d);
                    PopupWindow popupWindow = new PopupWindow(c14704d, (AttributeSet) null, R$attr.actionModePopupWindowStyle);
                    this.f1841w = popupWindow;
                    C0870g.m4408b(popupWindow, 2);
                    this.f1841w.setContentView(this.f1840v);
                    this.f1841w.setWidth(-1);
                    c14704d.getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true);
                    this.f1840v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, c14704d.getResources().getDisplayMetrics()));
                    this.f1841w.setHeight(-2);
                    this.f1842x = new RunnableC0490d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f1794B.findViewById(R$id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m1869r0()));
                        this.f1840v = (ActionBarContextView) viewStubCompat.m2469a();
                    }
                }
            }
            if (this.f1840v != null) {
                m1862m0();
                this.f1840v.m2256k();
                C14705e c14705e = new C14705e(this.f1840v.getContext(), this.f1840v, aVar, this.f1841w == null);
                if (aVar.mo1898a(c14705e, c14705e.mo2059e())) {
                    c14705e.mo2063k();
                    this.f1840v.m2253h(c14705e);
                    this.f1839u = c14705e;
                    boolean zM1830X0 = m1830X0();
                    ActionBarContextView actionBarContextView = this.f1840v;
                    if (zM1830X0) {
                        actionBarContextView.setAlpha(LlmConfig.TEMPERATURE_MIN);
                        C0792j1 c0792j1M4200b = C0762c1.m3998e(this.f1840v).m4200b(1.0f);
                        this.f1843y = c0792j1M4200b;
                        c0792j1M4200b.m4205g(new C0491e());
                    } else {
                        actionBarContextView.setAlpha(1.0f);
                        this.f1840v.setVisibility(0);
                        if (this.f1840v.getParent() instanceof View) {
                            C0762c1.m4013l0((View) this.f1840v.getParent());
                        }
                    }
                    if (this.f1841w != null) {
                        this.f1830l.getDecorView().post(this.f1842x);
                    }
                } else {
                    this.f1839u = null;
                }
            }
        }
        AbstractC14702b abstractC14702b2 = this.f1839u;
        if (abstractC14702b2 != null && (interfaceC0510e = this.f1832n) != null) {
            interfaceC0510e.onSupportActionModeStarted(abstractC14702b2);
        }
        m1850f1();
        return this.f1839u;
    }

    @Override // androidx.appcompat.view.menu.C0536e.a
    /* JADX INFO: renamed from: b */
    public void mo1838b(C0536e c0536e) {
        m1823T0(true);
    }

    /* JADX INFO: renamed from: b0 */
    public void m1839b0(int i10, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i10 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f1805M;
                if (i10 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i10];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f1854j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f1859o) && !this.f1810R) {
            this.f1831m.m1914d(this.f1830l.getCallback(), i10, menu);
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final void m1840b1() {
        if (this.f1793A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m1841c0(C0536e c0536e) {
        if (this.f1804L) {
            return;
        }
        this.f1804L = true;
        this.f1836r.mo2267i();
        Window.Callback callbackM1881y0 = m1881y0();
        if (callbackM1881y0 != null && !this.f1810R) {
            callbackM1881y0.onPanelClosed(108, c0536e);
        }
        this.f1804L = false;
    }

    /* JADX INFO: renamed from: c1 */
    public final ActivityC0509d m1842c1() {
        for (Context baseContext = this.f1829k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof ActivityC0509d) {
                return (ActivityC0509d) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m1843d0() {
        AbstractC0502p abstractC0502p = this.f1816X;
        if (abstractC0502p != null) {
            abstractC0502p.m1920a();
        }
        AbstractC0502p abstractC0502p2 = this.f1817Y;
        if (abstractC0502p2 != null) {
            abstractC0502p2.m1920a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d1 */
    public final void m1844d1(Configuration configuration) {
        Activity activity = (Activity) this.f1828j;
        if (activity instanceof LifecycleOwner) {
            if (((LifecycleOwner) activity).getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f1809Q || this.f1810R) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: e */
    public void mo1845e(View view, ViewGroup.LayoutParams layoutParams) {
        m1864n0();
        ((ViewGroup) this.f1794B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f1831m.m1913c(this.f1830l.getCallback());
    }

    /* JADX INFO: renamed from: e0 */
    public void m1846e0(int i10) {
        m1849f0(m1878w0(i10, true), true);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX INFO: renamed from: e1 */
    public final boolean m1847e1(int i10, C17541k c17541k, boolean z10) {
        boolean z11;
        Configuration configurationM1851g0 = m1851g0(this.f1829k, i10, c17541k, null, false);
        int iM1871s0 = m1871s0(this.f1829k);
        Configuration configuration = this.f1811S;
        if (configuration == null) {
            configuration = this.f1829k.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationM1851g0.uiMode & 48;
        C17541k c17541kM1876v0 = m1876v0(configuration);
        C17541k c17541kM1876v1 = c17541k == null ? null : m1876v0(configurationM1851g0);
        int i13 = i11 != i12 ? 512 : 0;
        if (c17541kM1876v1 != null && !c17541kM1876v0.equals(c17541kM1876v1)) {
            i13 |= C11880q.a.f67711u;
        }
        boolean z12 = true;
        if (((~iM1871s0) & i13) != 0 && z10 && this.f1808P && (f1792m0 || this.f1809Q)) {
            Object obj = this.f1828j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i13 & 8192) != 0) {
                    ((Activity) this.f1828j).getWindow().getDecorView().setLayoutDirection(configurationM1851g0.getLayoutDirection());
                }
                C14437c.m75377p((Activity) this.f1828j);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            m1852g1(i12, c17541kM1876v1, (i13 & iM1871s0) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f1828j;
            if (obj2 instanceof ActivityC0509d) {
                if ((i13 & 512) != 0) {
                    ((ActivityC0509d) obj2).onNightModeChanged(i10);
                }
                if ((i13 & 4) != 0) {
                    ((ActivityC0509d) this.f1828j).onLocalesChanged(c17541k);
                }
            }
        }
        if (c17541kM1876v1 != null) {
            m1828W0(m1876v0(this.f1829k.getResources().getConfiguration()));
        }
        return z12;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: f */
    public boolean mo1848f() {
        return m1825V(true);
    }

    /* JADX INFO: renamed from: f0 */
    public void m1849f0(PanelFeatureState panelFeatureState, boolean z10) {
        ViewGroup viewGroup;
        InterfaceC0606d0 interfaceC0606d0;
        if (z10 && panelFeatureState.f1845a == 0 && (interfaceC0606d0 = this.f1836r) != null && interfaceC0606d0.mo2263e()) {
            m1841c0(panelFeatureState.f1854j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1829k.getSystemService("window");
        if (windowManager != null && panelFeatureState.f1859o && (viewGroup = panelFeatureState.f1851g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                m1839b0(panelFeatureState.f1845a, panelFeatureState, null);
            }
        }
        panelFeatureState.f1857m = false;
        panelFeatureState.f1858n = false;
        panelFeatureState.f1859o = false;
        panelFeatureState.f1852h = null;
        panelFeatureState.f1861q = true;
        if (this.f1806N == panelFeatureState) {
            this.f1806N = null;
        }
        if (panelFeatureState.f1845a == 0) {
            m1850f1();
        }
    }

    /* JADX INFO: renamed from: f1 */
    public void m1850f1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zM1834Z0 = m1834Z0();
            if (zM1834Z0 && this.f1827i0 == null) {
                this.f1827i0 = C0499m.m1910b(this.f1826h0, this);
            } else {
                if (zM1834Z0 || (onBackInvokedCallback = this.f1827i0) == null) {
                    return;
                }
                C0499m.m1911c(this.f1826h0, onBackInvokedCallback);
                this.f1827i0 = null;
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final Configuration m1851g0(Context context, int i10, C17541k c17541k, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = LlmConfig.TEMPERATURE_MIN;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (c17541k != null) {
            m1826V0(configuration2, c17541k);
        }
        return configuration2;
    }

    /* JADX INFO: renamed from: g1 */
    public final void m1852g1(int i10, C17541k c17541k, boolean z10, Configuration configuration) {
        Resources resources = this.f1829k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (c17541k != null) {
            m1826V0(configuration2, c17541k);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = this.f1813U;
        if (i11 != 0) {
            this.f1829k.setTheme(i11);
            this.f1829k.getTheme().applyStyle(this.f1813U, true);
        }
        if (z10 && (this.f1828j instanceof Activity)) {
            m1844d1(configuration2);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final ViewGroup m1853h0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f1829k.obtainStyledAttributes(R$styleable.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            C18248r0.m88772a("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return null;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
            mo1803I(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBar, false)) {
            mo1803I(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            mo1803I(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            mo1803I(10);
        }
        this.f1802J = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        m1865o0();
        this.f1830l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1829k);
        if (this.f1803K) {
            viewGroup = this.f1801I ? (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f1802J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
            this.f1800H = false;
            this.f1799G = false;
        } else if (this.f1799G) {
            TypedValue typedValue = new TypedValue();
            this.f1829k.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C14704d(this.f1829k, typedValue.resourceId) : this.f1829k).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC0606d0 interfaceC0606d0 = (InterfaceC0606d0) viewGroup.findViewById(R$id.decor_content_parent);
            this.f1836r = interfaceC0606d0;
            interfaceC0606d0.setWindowCallback(m1881y0());
            if (this.f1800H) {
                this.f1836r.mo2266h(109);
            }
            if (this.f1797E) {
                this.f1836r.mo2266h(2);
            }
            if (this.f1798F) {
                this.f1836r.mo2266h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f1799G + ", windowActionBarOverlay: " + this.f1800H + ", android:windowIsFloating: " + this.f1802J + ", windowActionModeOverlay: " + this.f1801I + ", windowNoTitle: " + this.f1803K + " }");
        }
        C0762c1.m3955B0(viewGroup, new C0488b());
        if (this.f1836r == null) {
            this.f1795C = (TextView) viewGroup.findViewById(R$id.title);
        }
        C0607d1.m2534c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f1830l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f1830l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C0489c());
        return viewGroup;
    }

    /* JADX INFO: renamed from: h1 */
    public final int m1854h1(C0758b2 c0758b2, Rect rect) {
        int iM3872l;
        boolean z10;
        boolean z11;
        if (c0758b2 != null) {
            iM3872l = c0758b2.m3872l();
        } else {
            iM3872l = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f1840v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1840v.getLayoutParams();
            boolean z12 = true;
            if (this.f1840v.isShown()) {
                if (this.f1822d0 == null) {
                    this.f1822d0 = new Rect();
                    this.f1823e0 = new Rect();
                }
                Rect rect2 = this.f1822d0;
                Rect rect3 = this.f1823e0;
                if (c0758b2 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c0758b2.m3870j(), c0758b2.m3872l(), c0758b2.m3871k(), c0758b2.m3869i());
                }
                C0607d1.m2532a(this.f1794B, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                C0758b2 c0758b2M3966H = C0762c1.m3966H(this.f1794B);
                int iM3870j = c0758b2M3966H == null ? 0 : c0758b2M3966H.m3870j();
                int iM3871k = c0758b2M3966H == null ? 0 : c0758b2M3966H.m3871k();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.f1796D != null) {
                    View view = this.f1796D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iM3870j || marginLayoutParams2.rightMargin != iM3871k) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iM3870j;
                            marginLayoutParams2.rightMargin = iM3871k;
                            this.f1796D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f1829k);
                    this.f1796D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM3870j;
                    layoutParams.rightMargin = iM3871k;
                    this.f1794B.addView(this.f1796D, -1, layoutParams);
                }
                View view3 = this.f1796D;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    m1857i1(this.f1796D);
                }
                if (!this.f1801I && z12) {
                    iM3872l = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f1840v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f1796D;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iM3872l;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: i */
    public Context mo1855i(Context context) {
        Context context2;
        this.f1808P = true;
        int iM1800F0 = m1800F0(context, m1836a0());
        if (AbstractC0512g.m1975x(context)) {
            AbstractC0512g.m1965U(context);
        }
        C17541k c17541kM1833Z = m1833Z(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(m1851g0(context2, iM1800F0, c17541kM1833Z, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof C14704d) {
            try {
                ((C14704d) context2).m76363a(m1851g0(context2, iM1800F0, c17541kM1833Z, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f1792m0) {
            return super.mo1855i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = LlmConfig.TEMPERATURE_MIN;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationM1851g0 = m1851g0(context2, iM1800F0, c17541kM1833Z, !configuration2.equals(configuration3) ? m1788q0(configuration2, configuration3) : null, true);
        C14704d c14704d = new C14704d(context2, R$style.Theme_AppCompat_Empty);
        c14704d.m76363a(configurationM1851g0);
        try {
            if (context2.getTheme() != null) {
                C15182h.f.m78420a(c14704d.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.mo1855i(c14704d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i0 */
    public View m1856i0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        if (this.f1824f0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f1829k.obtainStyledAttributes(R$styleable.AppCompatTheme);
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.AppCompatTheme_viewInflaterClass);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f1824f0 = new C0522q();
            } else {
                try {
                    this.f1824f0 = (C0522q) this.f1829k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th2);
                    this.f1824f0 = new C0522q();
                }
            }
        }
        boolean z11 = f1790k0;
        boolean zM1832Y0 = false;
        if (z11) {
            if (this.f1825g0 == null) {
                this.f1825g0 = new C0524s();
            }
            if (this.f1825g0.m2020a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zM1832Y0 = m1832Y0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zM1832Y0 = true;
                }
                z10 = zM1832Y0;
            }
        } else {
            z10 = zM1832Y0;
        }
        return this.f1824f0.m2010r(view, str, context, attributeSet, z10, z11, true, C0604c1.m2520d());
    }

    /* JADX INFO: renamed from: i1 */
    public final void m1857i1(View view) {
        int iM3976M = C0762c1.m3976M(view) & 8192;
        Context context = this.f1829k;
        view.setBackgroundColor(iM3976M != 0 ? C14715a.m76421b(context, R$color.abc_decor_view_status_guard_light) : C14715a.m76421b(context, R$color.abc_decor_view_status_guard));
    }

    /* JADX INFO: renamed from: j0 */
    public void m1858j0() {
        C0536e c0536e;
        InterfaceC0606d0 interfaceC0606d0 = this.f1836r;
        if (interfaceC0606d0 != null) {
            interfaceC0606d0.mo2267i();
        }
        if (this.f1841w != null) {
            this.f1830l.getDecorView().removeCallbacks(this.f1842x);
            if (this.f1841w.isShowing()) {
                try {
                    this.f1841w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f1841w = null;
        }
        m1862m0();
        PanelFeatureState panelFeatureStateM1878w0 = m1878w0(0, false);
        if (panelFeatureStateM1878w0 == null || (c0536e = panelFeatureStateM1878w0.f1854j) == null) {
            return;
        }
        c0536e.close();
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m1859k0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f1828j;
        if (((obj instanceof C0834u.a) || (obj instanceof DialogC0521p)) && (decorView = this.f1830l.getDecorView()) != null && C0834u.m4307d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f1831m.m1912b(this.f1830l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m1802H0(keyCode, keyEvent) : m1807K0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: l */
    public <T extends View> T mo1860l(int i10) {
        m1864n0();
        return (T) this.f1830l.findViewById(i10);
    }

    /* JADX INFO: renamed from: l0 */
    public void m1861l0(int i10) {
        PanelFeatureState panelFeatureStateM1878w0;
        PanelFeatureState panelFeatureStateM1878w1 = m1878w0(i10, true);
        if (panelFeatureStateM1878w1.f1854j != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateM1878w1.f1854j.m2162U(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateM1878w1.f1863s = bundle;
            }
            panelFeatureStateM1878w1.f1854j.m2185i0();
            panelFeatureStateM1878w1.f1854j.clear();
        }
        panelFeatureStateM1878w1.f1862r = true;
        panelFeatureStateM1878w1.f1861q = true;
        if ((i10 != 108 && i10 != 0) || this.f1836r == null || (panelFeatureStateM1878w0 = m1878w0(0, false)) == null) {
            return;
        }
        panelFeatureStateM1878w0.f1857m = false;
        m1822S0(panelFeatureStateM1878w0, null);
    }

    /* JADX INFO: renamed from: m0 */
    public void m1862m0() {
        C0792j1 c0792j1 = this.f1843y;
        if (c0792j1 != null) {
            c0792j1.m4201c();
        }
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: n */
    public Context mo1863n() {
        return this.f1829k;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m1864n0() {
        if (this.f1793A) {
            return;
        }
        this.f1794B = m1853h0();
        CharSequence charSequenceM1879x0 = m1879x0();
        if (!TextUtils.isEmpty(charSequenceM1879x0)) {
            InterfaceC0606d0 interfaceC0606d0 = this.f1836r;
            if (interfaceC0606d0 != null) {
                interfaceC0606d0.setWindowTitle(charSequenceM1879x0);
            } else if (m1818Q0() != null) {
                m1818Q0().mo1940w(charSequenceM1879x0);
            } else {
                TextView textView = this.f1795C;
                if (textView != null) {
                    textView.setText(charSequenceM1879x0);
                }
            }
        }
        m1829X();
        m1814O0(this.f1794B);
        this.f1793A = true;
        PanelFeatureState panelFeatureStateM1878w0 = m1878w0(0, false);
        if (this.f1810R) {
            return;
        }
        if (panelFeatureStateM1878w0 == null || panelFeatureStateM1878w0.f1854j == null) {
            m1796D0(108);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m1865o0() {
        if (this.f1830l == null) {
            Object obj = this.f1828j;
            if (obj instanceof Activity) {
                m1831Y(((Activity) obj).getWindow());
            }
        }
        if (this.f1830l != null) {
            return;
        }
        C18248r0.m88772a("We have not been given a Window");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: p */
    public final InterfaceC0507b mo1866p() {
        return new C0492f();
    }

    /* JADX INFO: renamed from: p0 */
    public PanelFeatureState m1867p0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f1805M;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
            if (panelFeatureState != null && panelFeatureState.f1854j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: q */
    public int mo1868q() {
        return this.f1812T;
    }

    /* JADX INFO: renamed from: r0 */
    public final Context m1869r0() {
        AbstractC0506a abstractC0506aMo1873u = mo1873u();
        Context contextMo1927j = abstractC0506aMo1873u != null ? abstractC0506aMo1873u.mo1927j() : null;
        return contextMo1927j == null ? this.f1829k : contextMo1927j;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: s */
    public MenuInflater mo1870s() {
        if (this.f1834p == null) {
            m1883z0();
            AbstractC0506a abstractC0506a = this.f1833o;
            this.f1834p = new C14707g(abstractC0506a != null ? abstractC0506a.mo1927j() : this.f1829k);
        }
        return this.f1834p;
    }

    /* JADX INFO: renamed from: s0 */
    public final int m1871s0(Context context) {
        if (!this.f1815W && (this.f1828j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f1828j.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f1814V = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f1814V = 0;
            }
        }
        this.f1815W = true;
        return this.f1814V;
    }

    /* JADX INFO: renamed from: t0 */
    public final AbstractC0502p m1872t0(Context context) {
        if (this.f1817Y == null) {
            this.f1817Y = new C0501o(context);
        }
        return this.f1817Y;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: u */
    public AbstractC0506a mo1873u() {
        m1883z0();
        return this.f1833o;
    }

    /* JADX INFO: renamed from: u0 */
    public final AbstractC0502p m1874u0(Context context) {
        if (this.f1816X == null) {
            this.f1816X = new C0503q(C0528w.m2028a(context));
        }
        return this.f1816X;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: v */
    public void mo1875v() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1829k);
        if (layoutInflaterFrom.getFactory() == null) {
            C0838v.m4313a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX INFO: renamed from: v0 */
    public C17541k m1876v0(Configuration configuration) {
        return C0497k.m1905b(configuration);
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: w */
    public void mo1877w() {
        if (m1818Q0() == null || mo1873u().mo1928k()) {
            return;
        }
        m1796D0(0);
    }

    /* JADX INFO: renamed from: w0 */
    public PanelFeatureState m1878w0(int i10, boolean z10) {
        PanelFeatureState[] panelFeatureStateArr = this.f1805M;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i10) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i10 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f1805M = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i10);
        panelFeatureStateArr[i10] = panelFeatureState2;
        return panelFeatureState2;
    }

    /* JADX INFO: renamed from: x0 */
    public final CharSequence m1879x0() {
        Object obj = this.f1828j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f1835q;
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: y */
    public void mo1880y(Configuration configuration) {
        AbstractC0506a abstractC0506aMo1873u;
        if (this.f1799G && this.f1793A && (abstractC0506aMo1873u = mo1873u()) != null) {
            abstractC0506aMo1873u.mo1929l(configuration);
        }
        C0617i.m2578b().m2585g(this.f1829k);
        this.f1811S = new Configuration(this.f1829k.getResources().getConfiguration());
        m1827W(false, false);
    }

    /* JADX INFO: renamed from: y0 */
    public final Window.Callback m1881y0() {
        return this.f1830l.getCallback();
    }

    @Override // androidx.appcompat.app.AbstractC0512g
    /* JADX INFO: renamed from: z */
    public void mo1882z(Bundle bundle) {
        String strM75421c;
        this.f1808P = true;
        m1825V(false);
        m1865o0();
        Object obj = this.f1828j;
        if (obj instanceof Activity) {
            try {
                strM75421c = C14446l.m75421c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strM75421c = null;
            }
            if (strM75421c != null) {
                AbstractC0506a abstractC0506aM1818Q0 = m1818Q0();
                if (abstractC0506aM1818Q0 == null) {
                    this.f1821c0 = true;
                } else {
                    abstractC0506aM1818Q0.mo1934q(true);
                }
            }
            AbstractC0512g.m1967d(this);
        }
        this.f1811S = new Configuration(this.f1829k.getResources().getConfiguration());
        this.f1809Q = true;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m1883z0() {
        m1864n0();
        if (this.f1799G && this.f1833o == null) {
            Object obj = this.f1828j;
            if (obj instanceof Activity) {
                this.f1833o = new C0529x((Activity) this.f1828j, this.f1800H);
            } else if (obj instanceof Dialog) {
                this.f1833o = new C0529x((Dialog) this.f1828j);
            }
            AbstractC0506a abstractC0506a = this.f1833o;
            if (abstractC0506a != null) {
                abstractC0506a.mo1934q(this.f1821c0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m1856i0(view, str, context, attributeSet);
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$n */
    public class C0500n extends WindowCallbackC14709i {

        /* JADX INFO: renamed from: b */
        public InterfaceC0493g f1878b;

        /* JADX INFO: renamed from: c */
        public boolean f1879c;

        /* JADX INFO: renamed from: d */
        public boolean f1880d;

        /* JADX INFO: renamed from: e */
        public boolean f1881e;

        public C0500n(Window.Callback callback) {
            super(callback);
        }

        /* JADX INFO: renamed from: b */
        public boolean m1912b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f1880d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f1880d = false;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m1913c(Window.Callback callback) {
            try {
                this.f1879c = true;
                callback.onContentChanged();
            } finally {
                this.f1879c = false;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m1914d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f1881e = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f1881e = false;
            }
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f1880d) {
                return m76391a().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.m1859k0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m1805J0(keyEvent.getKeyCode(), keyEvent);
        }

        /* JADX INFO: renamed from: e */
        public void m1915e(InterfaceC0493g interfaceC0493g) {
            this.f1878b = interfaceC0493g;
        }

        /* JADX INFO: renamed from: f */
        public final ActionMode m1916f(ActionMode.Callback callback) {
            C14706f.a aVar = new C14706f.a(AppCompatDelegateImpl.this.f1829k, callback);
            AbstractC14702b abstractC14702bMo1821S = AppCompatDelegateImpl.this.mo1821S(aVar);
            if (abstractC14702bMo1821S != null) {
                return aVar.m76368e(abstractC14702bMo1821S);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f1879c) {
                m76391a().onContentChanged();
            }
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof C0536e)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View viewOnCreatePanelView;
            InterfaceC0493g interfaceC0493g = this.f1878b;
            return (interfaceC0493g == null || (viewOnCreatePanelView = interfaceC0493g.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : viewOnCreatePanelView;
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            AppCompatDelegateImpl.this.m1811M0(i10);
            return true;
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f1881e) {
                m76391a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                AppCompatDelegateImpl.this.m1812N0(i10);
            }
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            C0536e c0536e = menu instanceof C0536e ? (C0536e) menu : null;
            if (i10 == 0 && c0536e == null) {
                return false;
            }
            if (c0536e != null) {
                c0536e.m2179f0(true);
            }
            InterfaceC0493g interfaceC0493g = this.f1878b;
            boolean zOnPreparePanel = interfaceC0493g != null && interfaceC0493g.mo1895a(i10);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            }
            if (c0536e != null) {
                c0536e.m2179f0(false);
            }
            return zOnPreparePanel;
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            C0536e c0536e;
            PanelFeatureState panelFeatureStateM1878w0 = AppCompatDelegateImpl.this.m1878w0(0, true);
            if (panelFeatureStateM1878w0 == null || (c0536e = panelFeatureStateM1878w0.f1854j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, c0536e, i10);
            }
        }

        @Override // p400j.WindowCallbackC14709i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (AppCompatDelegateImpl.this.m1798E0() && i10 == 0) ? m1916f(callback) : super.onWindowStartingActionMode(callback, i10);
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }
    }

    public AppCompatDelegateImpl(Dialog dialog, InterfaceC0510e interfaceC0510e) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC0510e, dialog);
    }

    public AppCompatDelegateImpl(Activity activity, InterfaceC0510e interfaceC0510e) {
        this(activity, null, interfaceC0510e, activity);
    }
}
