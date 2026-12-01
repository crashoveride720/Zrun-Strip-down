package com.baidu.platform.comapi.wnplatform.p223p.p224p;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.baidu.mapapi.VersionInfo;
import com.baidu.navisdk.util.jar.C7347a;
import com.baidu.platform.comapi.bikenavi.setting.BWNaviConst;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.p.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7865a {

    /* JADX INFO: renamed from: a */
    private static final String f38289a;

    /* JADX INFO: renamed from: b */
    private static final String f38290b;

    /* JADX INFO: renamed from: c */
    private static final String f38291c;

    /* JADX INFO: renamed from: d */
    private static String f38292d;

    /* JADX INFO: renamed from: e */
    private static String f38293e;

    /* JADX INFO: renamed from: f */
    private static AssetManager f38294f;

    /* JADX INFO: renamed from: g */
    private static Resources f38295g;

    /* JADX INFO: renamed from: h */
    private static Resources f38296h;

    /* JADX INFO: renamed from: i */
    private static Resources.Theme f38297i;

    /* JADX INFO: renamed from: j */
    private static Resources.Theme f38298j;

    /* JADX INFO: renamed from: k */
    private static Field f38299k;

    /* JADX INFO: renamed from: l */
    private static Field f38300l;

    /* JADX INFO: renamed from: m */
    private static Field f38301m;

    /* JADX INFO: renamed from: n */
    private static boolean f38302n;

    /* JADX INFO: renamed from: o */
    private static Context f38303o;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.p.a$a */
    public static class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C7865a.f38289a);
            sb2.append(".jar");
            return str.startsWith("BaiduBikeNavi_Resource_v") && !str.endsWith(sb2.toString());
        }
    }

    static {
        String apiVersion = VersionInfo.getApiVersion();
        f38289a = apiVersion;
        String str = "BaiduBikeNavi_Resource_v" + apiVersion + ".jar";
        f38290b = str;
        f38291c = "BaiduBikeNavi_Resource_v" + apiVersion + ".png";
        f38292d = Environment.getExternalStorageDirectory() + WatchConstant.FAT_FS_ROOT;
        f38293e = f38292d + str;
        f38294f = null;
        f38295g = null;
        f38296h = null;
        f38297i = null;
        f38298j = null;
        f38299k = null;
        f38300l = null;
        f38301m = null;
        f38302n = false;
    }

    /* JADX INFO: renamed from: a */
    private static Animation m42374a(Context context, XmlPullParser xmlPullParser, AnimationSet animationSet, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        Animation translateAnimation = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("set")) {
                    AnimationSet animationSet2 = new AnimationSet(context, attributeSet);
                    m42374a(context, xmlPullParser, animationSet2, attributeSet);
                    translateAnimation = animationSet2;
                } else if (name.equals("alpha")) {
                    translateAnimation = new AlphaAnimation(context, attributeSet);
                } else if (name.equals("scale")) {
                    translateAnimation = new ScaleAnimation(context, attributeSet);
                } else if (name.equals("rotate")) {
                    translateAnimation = new RotateAnimation(context, attributeSet);
                } else {
                    if (!name.equals("translate")) {
                        C7347a.m38592a("Unknown animation name: ", xmlPullParser.getName());
                        return null;
                    }
                    translateAnimation = new TranslateAnimation(context, attributeSet);
                }
                if (animationSet != null) {
                    animationSet.addAnimation(translateAnimation);
                }
            }
        }
        return translateAnimation;
    }

    /* JADX INFO: renamed from: b */
    private static AssetManager m42378b(String str) {
        AssetManager assetManager = null;
        try {
            Class<?> cls = Class.forName("android.content.res.AssetManager");
            AssetManager assetManager2 = (AssetManager) cls.getConstructor(null).newInstance(null);
            try {
                cls.getDeclaredMethod("addAssetPath", String.class).invoke(assetManager2, str);
                return assetManager2;
            } catch (Throwable th2) {
                th = th2;
                assetManager = assetManager2;
                C7799a.m42019c("", th.toString());
                return assetManager;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Animation m42383c(Context context, int i10) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                animation = m42388e().getAnimation(i10);
                Animation animationM42373a = m42373a(context, animation);
                if (animation != null) {
                    animation.close();
                }
                return animationM42373a;
            } catch (IOException e10) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i10));
                notFoundException.initCause(e10);
                throw notFoundException;
            } catch (XmlPullParserException e11) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i10));
                notFoundException2.initCause(e11);
                throw notFoundException2;
            }
        } catch (Throwable th2) {
            if (animation != null) {
                animation.close();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Field m42386d() {
        try {
            Field declaredField = Class.forName("android.app.ContextImpl").getDeclaredField("mResources");
            f38301m = declaredField;
            declaredField.setAccessible(true);
        } catch (Throwable th2) {
            C7799a.m42019c("", th2.toString());
        }
        return f38301m;
    }

    /* JADX INFO: renamed from: e */
    public static Resources m42388e() {
        if (f38295g == null) {
            f38295g = f38303o.getResources();
        }
        return f38295g;
    }

    /* JADX INFO: renamed from: f */
    private static Resources.Theme m42389f() {
        if (f38297i == null) {
            if (f38294f == null) {
                f38294f = m42378b(f38293e);
            }
            f38297i = f38295g.newTheme();
            f38297i.applyStyle(m42369a("com.android.internal.R.style.Theme"), true);
        }
        return f38297i;
    }

    /* JADX INFO: renamed from: g */
    public static void m42390g() {
        f38303o = null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m42387d(Context context) {
        if (!m42377a(context)) {
            return false;
        }
        f38302n = true;
        AssetManager assetManagerM42378b = m42378b(f38293e);
        f38294f = assetManagerM42378b;
        f38295g = m42370a(context, assetManagerM42378b);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static void m42380b() {
        File[] fileArrListFiles = new File(f38292d).listFiles(new a());
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m42382b(Context context) {
        f38292d = context.getFilesDir().getAbsolutePath();
        f38293e = f38292d + WatchConstant.FAT_FS_ROOT + f38290b;
    }

    /* JADX INFO: renamed from: b */
    public static String m42379b(Context context, int i10) {
        if (f38302n) {
            return m42388e().getString(i10);
        }
        return context.getResources().getString(i10);
    }

    /* JADX INFO: renamed from: b */
    public static void m42381b(Activity activity) {
        if (f38296h == null) {
            return;
        }
        try {
            f38301m.set(activity.getBaseContext(), f38296h);
            f38299k.set(activity, f38298j);
        } catch (Throwable th2) {
            try {
                C7799a.m42019c("", th2.toString());
            } finally {
                f38296h = null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m42385c(Context context) {
        if (context == null) {
            Log.d("context == null", "context == null");
            return false;
        }
        f38303o = context;
        if (!BWNaviConst.f36419a) {
            return true;
        }
        try {
            boolean zM42387d = m42387d(context);
            Log.d("tryret", "tryret" + zM42387d);
            return zM42387d;
        } catch (Exception unused) {
            Log.d("catch", "catch");
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Field m42384c() {
        try {
            Field declaredField = Class.forName("android.view.ContextThemeWrapper").getDeclaredField("mTheme");
            f38299k = declaredField;
            declaredField.setAccessible(true);
        } catch (Throwable th2) {
            C7799a.m42019c("", th2.toString());
        }
        return f38299k;
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m42371a(Context context, int i10) {
        if (f38302n) {
            return m42388e().getDrawable(i10);
        }
        return context.getResources().getDrawable(i10);
    }

    /* JADX INFO: renamed from: a */
    public static View m42372a(Activity activity, int i10, ViewGroup viewGroup) {
        if (!f38302n) {
            return LayoutInflater.from(activity).inflate(m42388e().getXml(i10), viewGroup);
        }
        XmlResourceParser xml = f38295g.getXml(i10);
        View viewInflate = null;
        try {
            boolean zM42376a = m42376a(activity);
            viewInflate = LayoutInflater.from(activity).inflate(xml, viewGroup);
            if (zM42376a) {
                m42381b(activity);
            }
            xml.close();
            return viewInflate;
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                C7799a.m42016a("ResUtils", "inflate", th2);
                return viewInflate;
            } finally {
                xml.close();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m42377a(Context context) {
        m42382b(context);
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(f38291c);
            File file = new File(f38293e);
            long length = file.length();
            int iAvailable = inputStreamOpen.available();
            if (file.exists() && length == iAvailable) {
                inputStreamOpen.close();
                return true;
            }
            m42380b();
            FileOutputStream fileOutputStream = new FileOutputStream(new File(f38292d, f38290b));
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStreamOpen.read(bArr);
                if (i10 > 0) {
                    fileOutputStream.write(bArr, 0, i10);
                } else {
                    inputStreamOpen.close();
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Resources m42370a(Context context, AssetManager assetManager) {
        return new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    public static int m42369a(String str) {
        try {
            String strSubstring = str.substring(0, str.indexOf(".R.") + 2);
            int iLastIndexOf = str.lastIndexOf(".");
            String strSubstring2 = str.substring(iLastIndexOf + 1, str.length());
            String strSubstring3 = str.substring(0, iLastIndexOf);
            return Class.forName(strSubstring + "$" + strSubstring3.substring(strSubstring3.lastIndexOf(".") + 1, strSubstring3.length())).getDeclaredField(strSubstring2).getInt(null);
        } catch (Throwable th2) {
            C7799a.m42019c("", th2.toString());
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42376a(Activity activity) {
        if (f38296h != null) {
            return false;
        }
        try {
            if (f38299k == null) {
                f38299k = m42384c();
            }
            if (f38301m == null) {
                f38301m = m42386d();
            }
            if (f38297i == null) {
                f38297i = m42389f();
            }
            Context baseContext = activity.getBaseContext();
            f38296h = (Resources) f38301m.get(baseContext);
            f38298j = (Resources.Theme) f38299k.get(activity);
            f38301m.set(baseContext, f38295g);
            f38299k.set(activity, f38297i);
            return true;
        } catch (Throwable th2) {
            C7799a.m42019c("", th2.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Animation m42373a(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return m42374a(context, xmlPullParser, null, Xml.asAttributeSet(xmlPullParser));
    }
}
