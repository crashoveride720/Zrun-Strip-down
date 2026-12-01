package com.baidu.navisdk.util.jar;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.GridLayoutAnimationController;
import android.view.animation.Interpolator;
import android.view.animation.LayoutAnimationController;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.style.BNInflaterFactory;
import com.baidu.p055ar.npc.C3389a;
import com.jieli.component.utils.Constants;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public class JarUtils {
    private static final String TAG = "JarUtils";
    private static boolean mAsJar = false;
    private static AssetManager selfAsset;
    private static Resources selfDayResources;
    private static Resources selfNightResources;

    private static Animation createAnimationFromXml(Context context, XmlPullParser xmlPullParser, AnimationSet animationSet, AttributeSet attributeSet) throws XmlPullParserException, IOException {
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
                    createAnimationFromXml(context, xmlPullParser, animationSet2, attributeSet);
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

    private static Interpolator createInterpolatorFromXml(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Interpolator bounceInterpolator;
        int depth = xmlPullParser.getDepth();
        Interpolator interpolator = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
                String name = xmlPullParser.getName();
                if (name.equals("linearInterpolator")) {
                    bounceInterpolator = new LinearInterpolator(context, attributeSetAsAttributeSet);
                } else if (name.equals("accelerateInterpolator")) {
                    bounceInterpolator = new AccelerateInterpolator(context, attributeSetAsAttributeSet);
                } else if (name.equals("decelerateInterpolator")) {
                    bounceInterpolator = new DecelerateInterpolator(context, attributeSetAsAttributeSet);
                } else if (name.equals("accelerateDecelerateInterpolator")) {
                    bounceInterpolator = new AccelerateDecelerateInterpolator(context, attributeSetAsAttributeSet);
                } else if (name.equals("cycleInterpolator")) {
                    bounceInterpolator = new CycleInterpolator(context, attributeSetAsAttributeSet);
                } else if (name.equals("anticipateInterpolator")) {
                    bounceInterpolator = new AnticipateInterpolator(context, attributeSetAsAttributeSet);
                } else if (name.equals("overshootInterpolator")) {
                    bounceInterpolator = new OvershootInterpolator(context, attributeSetAsAttributeSet);
                } else if (name.equals("anticipateOvershootInterpolator")) {
                    bounceInterpolator = new AnticipateOvershootInterpolator(context, attributeSetAsAttributeSet);
                } else {
                    if (!name.equals("bounceInterpolator")) {
                        C7347a.m38592a("Unknown interpolator name: ", xmlPullParser.getName());
                        return null;
                    }
                    bounceInterpolator = new BounceInterpolator(context, attributeSetAsAttributeSet);
                }
                interpolator = bounceInterpolator;
            }
        }
        return interpolator;
    }

    private static LayoutAnimationController createLayoutAnimationFromXml(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        LayoutAnimationController layoutAnimationController = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if ("layoutAnimation".equals(name)) {
                    layoutAnimationController = new LayoutAnimationController(context, attributeSet);
                } else {
                    if (!"gridLayoutAnimation".equals(name)) {
                        C3389a.m14818a("Unknown layout animation name: ", name);
                        return null;
                    }
                    layoutAnimationController = new GridLayoutAnimationController(context, attributeSet);
                }
            }
        }
        return layoutAnimationController;
    }

    public static boolean getAsJar() {
        return mAsJar;
    }

    public static Resources getNightResources() {
        if (selfNightResources == null && C4665a.m20958c().m20959a() != null) {
            Configuration configuration = new Configuration();
            configuration.uiMode = (configuration.uiMode & (-49)) | 32;
            selfNightResources = C4665a.m20958c().m20959a().createConfigurationContext(configuration).getResources();
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("getNightResources: selfNightResources = ");
            Resources resources = selfNightResources;
            sb2.append(resources == null ? "null" : resources.getConfiguration());
            enumC7268i.m38122e(TAG, sb2.toString());
        }
        return selfNightResources;
    }

    public static String getPackageName() {
        if (mAsJar) {
            return "com.baidu.navisdk";
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        return contextM20959a != null ? contextM20959a.getPackageName() : Constants.PACKAGE_NAME_MAP_BAIDU;
    }

    private static LayoutInflater getPreloadLayoutInflater(Context context) {
        return LayoutInflater.from(context).cloneInContext(context.getApplicationContext());
    }

    public static Resources getResources() {
        if (selfDayResources == null && C4665a.m20958c().m20959a() != null) {
            Configuration configuration = new Configuration();
            configuration.uiMode = (configuration.uiMode & (-49)) | 16;
            selfDayResources = C4665a.m20958c().m20959a().createConfigurationContext(configuration).getResources();
            EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "getResources: selfDayResources = " + selfDayResources.getConfiguration());
            }
        }
        return selfDayResources;
    }

    private static AssetManager getSelfAssets(Context context, String str) {
        AssetManager assetManager;
        Throwable th2;
        if (!mAsJar) {
            return context.getAssets();
        }
        try {
            Class<?> cls = Class.forName("android.content.res.AssetManager");
            assetManager = (AssetManager) cls.getConstructor(null).newInstance(null);
            try {
                cls.getDeclaredMethod("addAssetPath", String.class).invoke(assetManager, str);
                return assetManager;
            } catch (Throwable th3) {
                th2 = th3;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("", th2.toString());
                    LogUtil.printException(TAG, th2);
                }
                return assetManager;
            }
        } catch (Throwable th4) {
            assetManager = null;
            th2 = th4;
        }
    }

    private static Resources getSelfRes(Context context, AssetManager assetManager) {
        if (!mAsJar) {
            return getResources();
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setToDefaults();
        return new Resources(assetManager, displayMetrics, context.getResources().getConfiguration());
    }

    public static View inflate(Context context, int i10, ViewGroup viewGroup, boolean z10) {
        if (context == null) {
            LogUtil.out(TAG, "context is null");
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("inflate", new Throwable("context is null"));
            }
            return null;
        }
        try {
            return LayoutInflater.from(context).inflate(i10, viewGroup, z10);
        } catch (Throwable th2) {
            LogUtil.out(TAG, th2.getMessage());
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("inflate", th2);
            }
            return null;
        }
    }

    @Deprecated
    public static View inflateStyle(Context context, int i10, ViewGroup viewGroup, boolean z10, LayoutInflater.Factory2 factory2) {
        if (context == null) {
            LogUtil.out(TAG, "context is null");
            if (!LogUtil.LOGGABLE) {
                return null;
            }
            LogUtil.m37974e(TAG, "inflateStyle -> context = null!");
            return null;
        }
        if (factory2 == null) {
            return inflate(context, i10, viewGroup);
        }
        try {
            LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(context).cloneInContext(context);
            layoutInflaterCloneInContext.setFactory2(factory2);
            View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, z10);
            if (factory2 instanceof BNInflaterFactory) {
                ((BNInflaterFactory) factory2).releaseNullStyle();
                return viewInflate;
            }
            BNInflaterFactory.getInstance().releaseNullStyle();
            return viewInflate;
        } catch (Throwable th2) {
            LogUtil.out(TAG, th2.getMessage());
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("inflateStyle", th2);
            }
            return inflate(context, i10, viewGroup);
        }
    }

    public static Animation loadAnimation(Context context, int i10) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                animation = getResources().getAnimation(i10);
                Animation animationCreateAnimationFromXml = createAnimationFromXml(context, animation);
                if (animation != null) {
                    animation.close();
                }
                return animationCreateAnimationFromXml;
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

    public static Interpolator loadInterpolator(Context context, int i10) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                animation = getResources().getAnimation(i10);
                Interpolator interpolatorCreateInterpolatorFromXml = createInterpolatorFromXml(context, animation);
                if (animation != null) {
                    animation.close();
                }
                return interpolatorCreateInterpolatorFromXml;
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

    public static LayoutAnimationController loadLayoutAnimation(Context context, int i10) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                animation = getResources().getAnimation(i10);
                LayoutAnimationController layoutAnimationControllerCreateLayoutAnimationFromXml = createLayoutAnimationFromXml(context, animation);
                if (animation != null) {
                    animation.close();
                }
                return layoutAnimationControllerCreateLayoutAnimationFromXml;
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

    @Deprecated
    public static View oldInflate(Activity activity, int i10, ViewGroup viewGroup) {
        try {
            return LayoutInflater.from(activity).inflate(i10, viewGroup);
        } catch (Throwable th2) {
            if (!LogUtil.LOGGABLE) {
                return null;
            }
            LogUtil.m37974e("", th2.toString());
            LogUtil.printException(TAG, th2);
            return null;
        }
    }

    public static View preloadInflate(Context context, int i10, ViewGroup viewGroup, boolean z10) {
        if (context == null) {
            LogUtil.out(TAG, "context is null");
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("inflate", new Throwable("context is null"));
            }
            return null;
        }
        try {
            return getPreloadLayoutInflater(context).inflate(i10, viewGroup, z10);
        } catch (Throwable th2) {
            LogUtil.out(TAG, th2.getMessage());
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("inflate", th2);
            }
            return null;
        }
    }

    public static boolean setAsJar(Context context, boolean z10) {
        mAsJar = z10;
        AssetManager selfAssets = getSelfAssets(context, null);
        selfAsset = selfAssets;
        selfDayResources = getSelfRes(context, selfAssets);
        return true;
    }

    public static View inflate(Context context, int i10, ViewGroup viewGroup) {
        return inflate(context, i10, viewGroup, viewGroup != null);
    }

    private static LayoutAnimationController createLayoutAnimationFromXml(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return createLayoutAnimationFromXml(context, xmlPullParser, Xml.asAttributeSet(xmlPullParser));
    }

    @Deprecated
    public static View inflateStyle(Context context, int i10, ViewGroup viewGroup, LayoutInflater.Factory2 factory2) {
        return inflateStyle(context, i10, viewGroup, viewGroup != null, factory2);
    }

    @Deprecated
    public static View inflateStyle(Context context, int i10, ViewGroup viewGroup) {
        return inflateStyle(context, i10, viewGroup, viewGroup != null, BNInflaterFactory.getInstance());
    }

    @Deprecated
    public static View inflateStyle(Context context, int i10, ViewGroup viewGroup, boolean z10) {
        return inflateStyle(context, i10, viewGroup, z10, BNInflaterFactory.getInstance());
    }

    private static Animation createAnimationFromXml(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return createAnimationFromXml(context, xmlPullParser, null, Xml.asAttributeSet(xmlPullParser));
    }
}
