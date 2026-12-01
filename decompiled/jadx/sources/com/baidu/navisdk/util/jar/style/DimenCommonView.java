package com.baidu.navisdk.util.jar.style;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6637a;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class DimenCommonView {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "DimenCommonView";
    private List<DimenAttr> attr;
    private int mKey;
    private WeakReference<View> mView;
    private String mWidgetTag;
    private DimenAttr paddingBottom;
    private DimenAttr paddingLeft;
    private DimenAttr paddingRight;
    private DimenAttr paddingTop;

    public DimenCommonView(View view, List<DimenAttr> list) {
        view.getClass();
        this.attr = list;
        this.mView = new WeakReference<>(view);
        this.mKey = view.hashCode();
    }

    private final void setViewPadding(InterfaceC6637a interfaceC6637a) {
        WeakReference<View> weakReference = this.mView;
        View view = weakReference != null ? weakReference.get() : null;
        Companion companion = Companion;
        int targetDimen$default = (int) Companion.getTargetDimen$default(companion, this.paddingLeft, interfaceC6637a, null, 4, null);
        int targetDimen$default2 = (int) Companion.getTargetDimen$default(companion, this.paddingRight, interfaceC6637a, null, 4, null);
        int targetDimen$default3 = (int) Companion.getTargetDimen$default(companion, this.paddingTop, interfaceC6637a, null, 4, null);
        int targetDimen$default4 = (int) Companion.getTargetDimen$default(companion, this.paddingBottom, interfaceC6637a, null, 4, null);
        if (view != null) {
            view.setPadding(targetDimen$default, targetDimen$default3, targetDimen$default2, targetDimen$default4);
        }
    }

    public final void clear() {
        List<DimenAttr> list = this.attr;
        if (list != null) {
            list.clear();
        }
        this.attr = null;
        this.paddingLeft = null;
        this.paddingRight = null;
        this.paddingTop = null;
        this.paddingBottom = null;
        this.mView = null;
        this.mKey = 0;
        this.mWidgetTag = null;
    }

    public final List<DimenAttr> getAttr() {
        return this.attr;
    }

    public final int getMKey() {
        return this.mKey;
    }

    public final WeakReference<View> getMView() {
        return this.mView;
    }

    public final String getMWidgetTag() {
        return this.mWidgetTag;
    }

    public final DimenAttr getPaddingBottom() {
        return this.paddingBottom;
    }

    public final DimenAttr getPaddingLeft() {
        return this.paddingLeft;
    }

    public final DimenAttr getPaddingRight() {
        return this.paddingRight;
    }

    public final DimenAttr getPaddingTop() {
        return this.paddingTop;
    }

    public final void setAttr(List<DimenAttr> list) {
        this.attr = list;
    }

    public final void setMKey(int i10) {
        this.mKey = i10;
    }

    public final void setMView(WeakReference<View> weakReference) {
        this.mView = weakReference;
    }

    public final void setMWidgetTag(String str) {
        this.mWidgetTag = str;
    }

    public final void setPaddingAttr(DimenAttr dimenAttr, DimenAttr dimenAttr2, DimenAttr dimenAttr3, DimenAttr dimenAttr4) {
        this.paddingLeft = dimenAttr;
        this.paddingTop = dimenAttr2;
        this.paddingRight = dimenAttr3;
        this.paddingBottom = dimenAttr4;
    }

    public final void setPaddingBottom(DimenAttr dimenAttr) {
        this.paddingBottom = dimenAttr;
    }

    public final void setPaddingLeft(DimenAttr dimenAttr) {
        this.paddingLeft = dimenAttr;
    }

    public final void setPaddingRight(DimenAttr dimenAttr) {
        this.paddingRight = dimenAttr;
    }

    public final void setPaddingTop(DimenAttr dimenAttr) {
        this.paddingTop = dimenAttr;
    }

    public String toString() {
        return "DimenCommonView(attr=" + this.attr + ", mKey=" + this.mKey + ", mView=" + this.mView + ", paddingLeft=" + this.paddingLeft + ", paddingRight=" + this.paddingRight + ", paddingTop=" + this.paddingTop + ", paddingBottom=" + this.paddingBottom + ", tag=" + this.mWidgetTag + ')';
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void updateDimen(InterfaceC6637a interfaceC6637a) {
        View view;
        ConstraintLayout.C0718b c0718b;
        ConstraintLayout.C0718b c0718b2;
        ConstraintLayout.C0718b c0718b3;
        ConstraintLayout.C0718b c0718b4;
        ConstraintLayout.C0718b c0718b5;
        ConstraintLayout.C0718b c0718b6;
        WeakReference<View> weakReference = this.mView;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        List<DimenAttr> list = this.attr;
        if (list != null) {
            if (marginLayoutParams == null) {
                list = null;
            }
            if (list != null) {
                for (DimenAttr dimenAttr : list) {
                    float targetDimen = Companion.getTargetDimen(dimenAttr, interfaceC6637a, this.mWidgetTag);
                    int i10 = (int) targetDimen;
                    String mAttrName = dimenAttr.getMAttrName();
                    if (mAttrName != null) {
                        switch (mAttrName.hashCode()) {
                            case -2139926483:
                                if (mAttrName.equals(DimenAttr.DIMEN_GONE_MARGIN_BOTTOM)) {
                                    if ((marginLayoutParams != null ? marginLayoutParams instanceof ConstraintLayout.C0718b : true) && (c0718b = (ConstraintLayout.C0718b) marginLayoutParams) != null) {
                                        c0718b.f3399z = i10;
                                    }
                                }
                                break;
                            case -2132655142:
                                if (mAttrName.equals(DimenAttr.DIMEN_GONE_MARGIN_RIGHT)) {
                                    if ((marginLayoutParams != null ? marginLayoutParams instanceof ConstraintLayout.C0718b : true) && (c0718b2 = (ConstraintLayout.C0718b) marginLayoutParams) != null) {
                                        c0718b2.f3398y = i10;
                                    }
                                }
                                break;
                            case -2131409376:
                                if (mAttrName.equals(DimenAttr.DIMEN_GONE_MARGIN_START)) {
                                    if ((marginLayoutParams != null ? marginLayoutParams instanceof ConstraintLayout.C0718b : true) && (c0718b3 = (ConstraintLayout.C0718b) marginLayoutParams) != null) {
                                        c0718b3.f3398y = i10;
                                    }
                                }
                                break;
                            case -2062351247:
                                if (mAttrName.equals(DimenAttr.DIMEN_WIDTH) && marginLayoutParams != null) {
                                    marginLayoutParams.width = i10;
                                }
                                break;
                            case -1375815020:
                                if (mAttrName.equals(DimenAttr.DIMEN_MIN_WIDTH)) {
                                    view.setMinimumWidth(i10);
                                }
                                break;
                            case -1003668786:
                                if (mAttrName.equals(DimenAttr.DIMEN_TEXT_SIZE)) {
                                    TextView textView = view instanceof TextView ? (TextView) view : null;
                                    if (textView != null) {
                                        textView.setTextSize(0, targetDimen);
                                    }
                                }
                                break;
                            case -954397320:
                                if (mAttrName.equals(DimenAttr.DIMEN_MARGIN_END) && marginLayoutParams != null) {
                                    marginLayoutParams.setMarginEnd(i10);
                                }
                                break;
                            case -954382862:
                                if (mAttrName.equals(DimenAttr.DIMEN_MARGIN_TOP) && marginLayoutParams != null) {
                                    marginLayoutParams.topMargin = i10;
                                }
                                break;
                            case -133587431:
                                if (mAttrName.equals(DimenAttr.DIMEN_MIN_HEIGHT)) {
                                    view.setMinimumHeight(i10);
                                }
                                break;
                            case 58626012:
                                if (mAttrName.equals(DimenAttr.DIMEN_HEIGHT) && marginLayoutParams != null) {
                                    marginLayoutParams.height = i10;
                                }
                                break;
                            case 148567150:
                                if (mAttrName.equals(DimenAttr.DIMEN_MARGIN_BOTTOM) && marginLayoutParams != null) {
                                    marginLayoutParams.bottomMargin = i10;
                                }
                                break;
                            case 167600665:
                                if (mAttrName.equals(DimenAttr.DIMEN_GONE_MARGIN_END)) {
                                    if ((marginLayoutParams != null ? marginLayoutParams instanceof ConstraintLayout.C0718b : true) && (c0718b4 = (ConstraintLayout.C0718b) marginLayoutParams) != null) {
                                        c0718b4.f3326B = i10;
                                    }
                                }
                                break;
                            case 167615123:
                                if (mAttrName.equals(DimenAttr.DIMEN_GONE_MARGIN_TOP)) {
                                    if ((marginLayoutParams != null ? marginLayoutParams instanceof ConstraintLayout.C0718b : true) && (c0718b5 = (ConstraintLayout.C0718b) marginLayoutParams) != null) {
                                        c0718b5.f3397x = i10;
                                    }
                                }
                                break;
                            case 478654218:
                                if (mAttrName.equals(DimenAttr.DIMEN_MARGIN_LEFT) && marginLayoutParams != null) {
                                    marginLayoutParams.leftMargin = i10;
                                }
                                break;
                            case 900853385:
                                if (mAttrName.equals(DimenAttr.DIMEN_GONE_MARGIN_LEFT)) {
                                    if ((marginLayoutParams != null ? marginLayoutParams instanceof ConstraintLayout.C0718b : true) && (c0718b6 = (ConstraintLayout.C0718b) marginLayoutParams) != null) {
                                        c0718b6.f3395w = i10;
                                    }
                                }
                                break;
                            case 1193032953:
                                if (mAttrName.equals(DimenAttr.DIMEN_MARGIN_VERTICAL)) {
                                    if (marginLayoutParams != null) {
                                        marginLayoutParams.topMargin = i10;
                                    }
                                    if (marginLayoutParams != null) {
                                        marginLayoutParams.bottomMargin = i10;
                                    }
                                }
                                break;
                            case 1338505144:
                                if (mAttrName.equals(DimenAttr.DIMEN_MARGIN_HORIZON)) {
                                    if (marginLayoutParams != null) {
                                        marginLayoutParams.leftMargin = i10;
                                    }
                                    if (marginLayoutParams != null) {
                                        marginLayoutParams.rightMargin = i10;
                                    }
                                }
                                break;
                            case 1959039865:
                                if (mAttrName.equals(DimenAttr.DIMEN_MARGIN_RIGHT) && marginLayoutParams != null) {
                                    marginLayoutParams.rightMargin = i10;
                                }
                                break;
                            case 1960285631:
                                if (mAttrName.equals(DimenAttr.DIMEN_MARGIN_START) && marginLayoutParams != null) {
                                    marginLayoutParams.setMarginStart(i10);
                                }
                                break;
                        }
                    }
                }
            }
        }
        if (marginLayoutParams != null) {
            view.setLayoutParams(marginLayoutParams);
        }
        setViewPadding(interfaceC6637a);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public static /* synthetic */ float getTargetDimen$default(Companion companion, DimenAttr dimenAttr, InterfaceC6637a interfaceC6637a, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = null;
            }
            return companion.getTargetDimen(dimenAttr, interfaceC6637a, str);
        }

        public final float getTargetDimen(DimenAttr dimenAttr, InterfaceC6637a interfaceC6637a, String str) {
            if (dimenAttr != null) {
                if (interfaceC6637a == null) {
                    dimenAttr = null;
                }
                if (dimenAttr != null) {
                    if (dimenAttr.getMId() > 0) {
                        interfaceC6637a.getClass();
                        return interfaceC6637a.mo26157a(str, dimenAttr.getMId());
                    }
                    int mValueType = dimenAttr.getMValueType();
                    if (mValueType == 0) {
                        interfaceC6637a.getClass();
                        return interfaceC6637a.mo26173c(str, (int) dimenAttr.getMSize());
                    }
                    if (mValueType == 1) {
                        interfaceC6637a.getClass();
                        return interfaceC6637a.mo26171b(str, (int) dimenAttr.getMSize());
                    }
                    if (mValueType != 2) {
                        return LlmConfig.TEMPERATURE_MIN;
                    }
                    interfaceC6637a.getClass();
                    return interfaceC6637a.mo26155a(str, dimenAttr.getMSize());
                }
            }
            return LlmConfig.TEMPERATURE_MIN;
        }

        private Companion() {
        }
    }
}
