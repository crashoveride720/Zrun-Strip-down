package com.baidu.navisdk.util.jar.style;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class BNInflaterFactory implements LayoutInflater.Factory2 {
    public static final int ID_NULL = 0;
    private static final String TAG = "BNInflaterFactory";
    protected static long mLastReleaseTime;
    private final ConcurrentHashMap<Integer, StyleCommonView> mStyleCommonViewMap = new ConcurrentHashMap<>();
    private static final String[] sClassPrefixList = {"android.widget.", "android.webkit.", "android.view.", "android.app."};
    private static final HashMap<String, Constructor<? extends View>> mConstructorMap = new HashMap<>();
    private static volatile BNInflaterFactory mInstance = null;

    private synchronized void addToCache(StyleCommonView styleCommonView) {
        this.mStyleCommonViewMap.put(Integer.valueOf(styleCommonView.mKey), styleCommonView);
    }

    private StyleAttr createAttr(String str, String str2, Resources resources) {
        int i10;
        if (str2 == null || !str2.startsWith("@") || (i10 = Integer.parseInt(str2.substring(1))) == 0) {
            return null;
        }
        return createAttr(str, i10, resources);
    }

    private StyleCommonView createStyleCommonView(View view) {
        if (view instanceof TextView) {
            return new StyleTextView(view);
        }
        return view instanceof ImageView ? new StyleImageView(view) : new StyleCommonView(view);
    }

    public static BNInflaterFactory getInstance() {
        if (mInstance == null) {
            synchronized (BNInflaterFactory.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new BNInflaterFactory();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mInstance;
    }

    private synchronized StyleCommonView getStyleView(View view) {
        StyleCommonView styleCommonViewCreateStyleCommonView;
        styleCommonViewCreateStyleCommonView = this.mStyleCommonViewMap.get(Integer.valueOf(view.hashCode()));
        if (styleCommonViewCreateStyleCommonView == null) {
            styleCommonViewCreateStyleCommonView = createStyleCommonView(view);
            addToCache(styleCommonViewCreateStyleCommonView);
        }
        return styleCommonViewCreateStyleCommonView;
    }

    private View handleCreateView(String str, String str2, Context context, AttributeSet attributeSet) throws ClassNotFoundException {
        String str3;
        ClassLoader classLoader = context.getClassLoader();
        HashMap<String, Constructor<? extends View>> map = mConstructorMap;
        Constructor<? extends View> constructor = map.get(str);
        if (constructor == null) {
            if (str2 == null) {
                str3 = str;
            } else {
                str3 = str2 + str;
            }
            Class<? extends View> clsAsSubclass = classLoader.loadClass(str3).asSubclass(View.class);
            if (clsAsSubclass == null) {
                LogUtil.m37974e(TAG, "handleCreateView fail c is null name=" + str);
                return null;
            }
            try {
                constructor = getConstructor(clsAsSubclass);
                map.put(str, constructor);
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    e10.printStackTrace();
                    LogUtil.printException(TAG, e10);
                }
            }
        }
        try {
            View viewCreateView = createView(constructor, attributeSet, context);
            if (viewCreateView instanceof ViewStub) {
                ViewStub viewStub = (ViewStub) viewCreateView;
                LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(viewStub.getContext()).cloneInContext(viewStub.getContext());
                layoutInflaterCloneInContext.setFactory(getFactory2());
                viewStub.setLayoutInflater(layoutInflaterCloneInContext);
            }
            return viewCreateView;
        } catch (Exception e11) {
            if (LogUtil.LOGGABLE) {
                e11.printStackTrace();
                LogUtil.printException(TAG, e11);
            }
            return null;
        }
    }

    public View createView(Constructor<? extends View> constructor, AttributeSet attributeSet, Context context) throws Exception {
        return constructor.newInstance(context, attributeSet);
    }

    public Constructor<? extends View> getConstructor(Class<? extends View> cls) throws NoSuchMethodException {
        return cls.getConstructor(Context.class, AttributeSet.class);
    }

    public BNInflaterFactory getFactory2() {
        return getInstance();
    }

    public void handleUpdateStyle() {
        WeakReference<View> weakReference;
        Iterator<Map.Entry<Integer, StyleCommonView>> it = this.mStyleCommonViewMap.entrySet().iterator();
        while (it.hasNext()) {
            StyleCommonView value = it.next().getValue();
            if (value == null || (weakReference = value.mView) == null || weakReference.get() == null) {
                it.remove();
            } else {
                value.updateStyle();
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewHandleCreateView = handleCreateView(str, context, attributeSet);
        if (viewHandleCreateView != null) {
            parseAttrs(context, attributeSet, viewHandleCreateView);
            return viewHandleCreateView;
        }
        LogUtil.m37974e(TAG, "view is null name:" + str);
        return viewHandleCreateView;
    }

    public void parseAttrs(Context context, AttributeSet attributeSet, View view) {
        int resourceId;
        int resourceId2;
        if (view == null) {
            LogUtil.m37974e(TAG, "parseAttrs fail view is null");
            return;
        }
        Resources resources = context.getResources();
        int attributeCount = attributeSet.getAttributeCount();
        StyleAttr styleAttrCreateAttr = null;
        StyleAttr styleAttrCreateAttr2 = null;
        StyleAttr styleAttrCreateAttr3 = null;
        StyleAttr[] styleAttrArr = null;
        StyleAttr styleAttrCreateAttr4 = null;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = attributeSet.getAttributeName(i10);
            String attributeValue = attributeSet.getAttributeValue(i10);
            if (StyleAttr.NAME_BACKGROUND.equals(attributeName)) {
                styleAttrCreateAttr2 = createAttr(attributeName, attributeValue, resources);
            } else if (StyleAttr.NAME_TEXT_COLOR.equals(attributeName)) {
                styleAttrCreateAttr3 = createAttr(attributeName, attributeValue, resources);
            } else if (StyleAttr.NAME_DRAWABLE_LEFT.equals(attributeName)) {
                if (styleAttrArr == null) {
                    styleAttrArr = new StyleAttr[4];
                }
                styleAttrArr[0] = createAttr(attributeName, attributeValue, resources);
            } else if (StyleAttr.NAME_DRAWABLE_TOP.equals(attributeName)) {
                if (styleAttrArr == null) {
                    styleAttrArr = new StyleAttr[4];
                }
                styleAttrArr[1] = createAttr(attributeName, attributeValue, resources);
            } else if (StyleAttr.NAME_DRAWABLE_RIGHT.equals(attributeName)) {
                if (styleAttrArr == null) {
                    styleAttrArr = new StyleAttr[4];
                }
                styleAttrArr[2] = createAttr(attributeName, attributeValue, resources);
            } else if (StyleAttr.NAME_DRAWABLE_BOTTOM.equals(attributeName)) {
                if (styleAttrArr == null) {
                    styleAttrArr = new StyleAttr[4];
                }
                styleAttrArr[3] = createAttr(attributeName, attributeValue, resources);
            } else if ("src".equals(attributeName) && (view instanceof ImageView)) {
                styleAttrCreateAttr4 = createAttr(attributeName, attributeValue, resources);
            } else if (StyleAttr.NAME_STYLE.equals(attributeName)) {
                styleAttrCreateAttr = createAttr(attributeName, attributeValue, resources);
            }
        }
        if (styleAttrCreateAttr != null && (styleAttrCreateAttr2 == null || styleAttrCreateAttr3 == null)) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(styleAttrCreateAttr.mId, new int[]{R.attr.textColor, R.attr.background});
            if (styleAttrCreateAttr3 == null && typedArrayObtainStyledAttributes.hasValue(0) && (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
                styleAttrCreateAttr3 = createAttr(StyleAttr.NAME_TEXT_COLOR, resourceId2, resources);
            }
            if (styleAttrCreateAttr2 == null && typedArrayObtainStyledAttributes.hasValue(1) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0)) != 0) {
                styleAttrCreateAttr2 = createAttr(StyleAttr.NAME_BACKGROUND, resourceId, resources);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (styleAttrCreateAttr2 == null && styleAttrCreateAttr3 == null && styleAttrArr == null && styleAttrCreateAttr4 == null) {
            return;
        }
        StyleCommonView styleCommonViewCreateStyleCommonView = createStyleCommonView(view);
        styleCommonViewCreateStyleCommonView.mBackGroundAttr = styleAttrCreateAttr2;
        if (styleCommonViewCreateStyleCommonView instanceof StyleTextView) {
            StyleTextView styleTextView = (StyleTextView) styleCommonViewCreateStyleCommonView;
            styleTextView.mTextColorAttr = styleAttrCreateAttr3;
            styleTextView.mComponentDrawableAttr = styleAttrArr;
        }
        if (styleCommonViewCreateStyleCommonView instanceof StyleImageView) {
            ((StyleImageView) styleCommonViewCreateStyleCommonView).mImageResourceAttr = styleAttrCreateAttr4;
        }
        styleCommonViewCreateStyleCommonView.updateStyle();
        addToCache(styleCommonViewCreateStyleCommonView);
    }

    public void releaseNullStyle() {
        WeakReference<View> weakReference;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - mLastReleaseTime > 5000) {
            return;
        }
        Iterator<Map.Entry<Integer, StyleCommonView>> it = this.mStyleCommonViewMap.entrySet().iterator();
        while (it.hasNext()) {
            StyleCommonView value = it.next().getValue();
            if (value == null || (weakReference = value.mView) == null || weakReference.get() == null) {
                it.remove();
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "releaseNullStyle cost time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    public synchronized void removeFromCache(View view) {
        this.mStyleCommonViewMap.remove(Integer.valueOf(view.hashCode()));
    }

    public void setBackground(View view, int i10) {
        StyleCommonView styleView = getStyleView(view);
        if (i10 == 0) {
            styleView.mBackGroundAttr = null;
        } else {
            styleView.mBackGroundAttr = createAttr(StyleAttr.NAME_BACKGROUND, i10, JarUtils.getResources());
        }
        styleView.updateStyle();
    }

    public void setCompoundDrawables(TextView textView, int i10, int i11, int i12, int i13) {
        StyleTextView styleTextView = (StyleTextView) getStyleView(textView);
        StyleAttr[] styleAttrArr = new StyleAttr[4];
        styleTextView.mComponentDrawableAttr = styleAttrArr;
        if (i10 > 0) {
            styleAttrArr[0] = createAttr(StyleAttr.NAME_DRAWABLE_LEFT, i10, JarUtils.getResources());
        }
        if (i11 > 0) {
            styleTextView.mComponentDrawableAttr[1] = createAttr(StyleAttr.NAME_DRAWABLE_TOP, i11, JarUtils.getResources());
        }
        if (i12 > 0) {
            styleTextView.mComponentDrawableAttr[2] = createAttr(StyleAttr.NAME_DRAWABLE_RIGHT, i11, JarUtils.getResources());
        }
        if (i13 > 0) {
            styleTextView.mComponentDrawableAttr[3] = createAttr(StyleAttr.NAME_DRAWABLE_BOTTOM, i11, JarUtils.getResources());
        }
        styleTextView.updateStyle();
    }

    public void setImageResource(View view, int i10) {
        StyleImageView styleImageView = (StyleImageView) getStyleView(view);
        styleImageView.mImageResourceAttr = createAttr(StyleAttr.NAME_BACKGROUND, i10, JarUtils.getResources());
        styleImageView.updateStyle();
    }

    public void setTextColor(TextView textView, int i10) {
        StyleCommonView styleView = getStyleView(textView);
        if (!(styleView instanceof StyleTextView)) {
            removeFromCache(styleView);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "setTextColor error StyleTextView error");
            }
        }
        StyleTextView styleTextView = (StyleTextView) getStyleView(textView);
        styleTextView.mTextColorAttr = createAttr(StyleAttr.NAME_TEXT_COLOR, i10, JarUtils.getResources());
        styleTextView.updateStyle();
    }

    public void updateStyle(boolean z10) {
        if (z10 == C7080b.m37800b()) {
            return;
        }
        C7080b.m37799b(z10);
        handleUpdateStyle();
    }

    private synchronized void removeFromCache(StyleCommonView styleCommonView) {
        this.mStyleCommonViewMap.remove(Integer.valueOf(styleCommonView.mKey));
    }

    private StyleAttr createAttr(String str, int i10, Resources resources) {
        StyleAttr styleAttr = new StyleAttr();
        String resourceEntryName = resources.getResourceEntryName(i10);
        String resourceTypeName = resources.getResourceTypeName(i10);
        styleAttr.mAttrName = str;
        styleAttr.mId = i10;
        styleAttr.mEntryName = resourceEntryName;
        styleAttr.mEntryType = resourceTypeName;
        return styleAttr;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewHandleCreateView = handleCreateView(str, context, attributeSet);
        if (viewHandleCreateView == null) {
            LogUtil.m37974e(TAG, "view is null name:" + str);
            return viewHandleCreateView;
        }
        parseAttrs(context, attributeSet, viewHandleCreateView);
        return viewHandleCreateView;
    }

    public View handleCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewHandleCreateView = null;
        if (-1 == str.indexOf(46)) {
            for (String str2 : sClassPrefixList) {
                try {
                    viewHandleCreateView = handleCreateView(str, str2, context, attributeSet);
                    if (viewHandleCreateView != null) {
                        return viewHandleCreateView;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
        } else {
            try {
                return handleCreateView(str, null, context, attributeSet);
            } catch (ClassNotFoundException unused2) {
            }
        }
        return viewHandleCreateView;
    }
}
