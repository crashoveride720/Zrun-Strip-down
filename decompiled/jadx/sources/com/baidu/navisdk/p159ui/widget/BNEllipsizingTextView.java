package com.baidu.navisdk.p159ui.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class BNEllipsizingTextView extends TextView {
    private boolean isEllipsized;
    private boolean isStale;
    private final List<EllipsizeListener> mEllipsizeListeners;
    private EllipsizeStrategy mEllipsizeStrategy;
    private Pattern mEndPunctPattern;
    private CharSequence mFullText;
    private float mLineAddVertPad;
    private float mLineSpacingMult;
    private int mMaxLines;
    private boolean programmaticChange;
    private static final CharSequence ELLIPSIS = "…";
    private static final Pattern DEFAULT_END_PUNCTUATION = Pattern.compile("[\\.!?,;:…]*$", 32);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.widget.BNEllipsizingTextView$1 */
    public static /* synthetic */ class C71071 {
        static final /* synthetic */ int[] $SwitchMap$android$text$TextUtils$TruncateAt;

        static {
            int[] iArr = new int[TextUtils.TruncateAt.values().length];
            $SwitchMap$android$text$TextUtils$TruncateAt = iArr;
            try {
                iArr[TextUtils.TruncateAt.END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$text$TextUtils$TruncateAt[TextUtils.TruncateAt.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$text$TextUtils$TruncateAt[TextUtils.TruncateAt.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$text$TextUtils$TruncateAt[TextUtils.TruncateAt.MARQUEE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface EllipsizeListener {
        void ellipsizeStateChanged(boolean z10);
    }

    public BNEllipsizingTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mEllipsizeListeners = new ArrayList();
        this.mLineSpacingMult = 1.0f;
        this.mLineAddVertPad = LlmConfig.TEMPERATURE_MIN;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.maxLines}, i10, 0);
        setMaxLines(typedArrayObtainStyledAttributes.getInt(0, Integer.MAX_VALUE));
        typedArrayObtainStyledAttributes.recycle();
        setEndPunctuationPattern(DEFAULT_END_PUNCTUATION);
    }

    private void resetText() {
        boolean z10;
        int maxLines = getMaxLines();
        CharSequence charSequenceProcessText = this.mFullText;
        if (maxLines != -1) {
            if (this.mEllipsizeStrategy == null) {
                setEllipsize(null);
            }
            charSequenceProcessText = this.mEllipsizeStrategy.processText(this.mFullText);
            z10 = !this.mEllipsizeStrategy.isInLayout(this.mFullText);
        } else {
            z10 = false;
        }
        if (!charSequenceProcessText.equals(getText())) {
            this.programmaticChange = true;
            try {
                setText(charSequenceProcessText);
                this.programmaticChange = false;
            } catch (Throwable th2) {
                this.programmaticChange = false;
                throw th2;
            }
        }
        this.isStale = false;
        if (z10 != this.isEllipsized) {
            this.isEllipsized = z10;
            Iterator<EllipsizeListener> it = this.mEllipsizeListeners.iterator();
            while (it.hasNext()) {
                it.next().ellipsizeStateChanged(z10);
            }
        }
    }

    public void addEllipsizeListener(EllipsizeListener ellipsizeListener) {
        this.mEllipsizeListeners.add(ellipsizeListener);
    }

    public boolean ellipsizingLastFullyVisibleLine() {
        return this.mMaxLines == Integer.MAX_VALUE;
    }

    @Override // android.widget.TextView
    public int getMaxLines() {
        return this.mMaxLines;
    }

    public boolean isEllipsized() {
        return this.isEllipsized;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.isStale) {
            resetText();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (ellipsizingLastFullyVisibleLine()) {
            this.isStale = true;
        }
    }

    public void removeEllipsizeListener(EllipsizeListener ellipsizeListener) {
        this.mEllipsizeListeners.remove(ellipsizeListener);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        C71071 c71071 = null;
        if (truncateAt == null) {
            this.mEllipsizeStrategy = new EllipsizeNoneStrategy(this, c71071);
            return;
        }
        int i10 = C71071.$SwitchMap$android$text$TextUtils$TruncateAt[truncateAt.ordinal()];
        if (i10 == 1) {
            this.mEllipsizeStrategy = new EllipsizeEndStrategy(this, c71071);
            return;
        }
        if (i10 == 2) {
            this.mEllipsizeStrategy = new EllipsizeStartStrategy(this, c71071);
            return;
        }
        if (i10 == 3) {
            this.mEllipsizeStrategy = new EllipsizeMiddleStrategy(this, c71071);
        } else {
            if (i10 != 4) {
                this.mEllipsizeStrategy = new EllipsizeNoneStrategy(this, c71071);
                return;
            }
            super.setEllipsize(truncateAt);
            this.isStale = false;
            this.mEllipsizeStrategy = new EllipsizeNoneStrategy(this, c71071);
        }
    }

    public void setEndPunctuationPattern(Pattern pattern) {
        this.mEndPunctPattern = pattern;
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f10, float f11) {
        this.mLineAddVertPad = f10;
        this.mLineSpacingMult = f11;
        super.setLineSpacing(f10, f11);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        super.setMaxLines(i10);
        this.mMaxLines = i10;
        this.isStale = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (ellipsizingLastFullyVisibleLine()) {
            this.isStale = true;
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!this.programmaticChange) {
            this.mFullText = charSequence;
            this.isStale = true;
        }
        super.setText(charSequence, bufferType);
    }

    public abstract class EllipsizeStrategy {
        private EllipsizeStrategy() {
        }

        public abstract CharSequence createEllipsizedText(CharSequence charSequence);

        public Layout createWorkingLayout(CharSequence charSequence) {
            return new StaticLayout(charSequence, BNEllipsizingTextView.this.getPaint(), (BNEllipsizingTextView.this.getMeasuredWidth() - BNEllipsizingTextView.this.getPaddingLeft()) - BNEllipsizingTextView.this.getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, BNEllipsizingTextView.this.mLineSpacingMult, BNEllipsizingTextView.this.mLineAddVertPad, false);
        }

        public int getFullyVisibleLinesCount() {
            return ((BNEllipsizingTextView.this.getHeight() - BNEllipsizingTextView.this.getCompoundPaddingTop()) - BNEllipsizingTextView.this.getCompoundPaddingBottom()) / createWorkingLayout("").getLineBottom(0);
        }

        public int getLinesCount() {
            if (!BNEllipsizingTextView.this.ellipsizingLastFullyVisibleLine()) {
                return BNEllipsizingTextView.this.mMaxLines;
            }
            int fullyVisibleLinesCount = getFullyVisibleLinesCount();
            if (fullyVisibleLinesCount == -1) {
                return 1;
            }
            return fullyVisibleLinesCount;
        }

        public boolean isInLayout(CharSequence charSequence) {
            return createWorkingLayout(charSequence).getLineCount() <= getLinesCount();
        }

        public CharSequence processText(CharSequence charSequence) {
            return !isInLayout(charSequence) ? createEllipsizedText(charSequence) : charSequence;
        }

        public /* synthetic */ EllipsizeStrategy(BNEllipsizingTextView bNEllipsizingTextView, C71071 c71071) {
            this();
        }
    }

    public class EllipsizeEndStrategy extends EllipsizeStrategy {
        private EllipsizeEndStrategy() {
            super(BNEllipsizingTextView.this, null);
        }

        @Override // com.baidu.navisdk.ui.widget.BNEllipsizingTextView.EllipsizeStrategy
        public CharSequence createEllipsizedText(CharSequence charSequence) {
            int iLastIndexOf;
            int lineEnd = createWorkingLayout(charSequence).getLineEnd(BNEllipsizingTextView.this.mMaxLines - 1);
            int length = charSequence.length();
            int length2 = length - lineEnd;
            if (length2 < BNEllipsizingTextView.ELLIPSIS.length()) {
                length2 = BNEllipsizingTextView.ELLIPSIS.length();
            }
            String strTrim = TextUtils.substring(charSequence, 0, length - length2).trim();
            String strStripEndPunctuation = stripEndPunctuation(strTrim);
            while (true) {
                if (isInLayout(strStripEndPunctuation + ((Object) BNEllipsizingTextView.ELLIPSIS)) || (iLastIndexOf = strTrim.lastIndexOf(32)) == -1) {
                    break;
                }
                strTrim = strTrim.substring(0, iLastIndexOf).trim();
                strStripEndPunctuation = stripEndPunctuation(strTrim);
            }
            String str = strStripEndPunctuation + ((Object) BNEllipsizingTextView.ELLIPSIS);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            if (charSequence instanceof Spanned) {
                TextUtils.copySpansFrom((Spanned) charSequence, 0, str.length(), null, spannableStringBuilder, 0);
            }
            return spannableStringBuilder;
        }

        public String stripEndPunctuation(CharSequence charSequence) {
            return BNEllipsizingTextView.this.mEndPunctPattern.matcher(charSequence).replaceFirst("");
        }

        public /* synthetic */ EllipsizeEndStrategy(BNEllipsizingTextView bNEllipsizingTextView, C71071 c71071) {
            this();
        }
    }

    public class EllipsizeMiddleStrategy extends EllipsizeStrategy {
        private EllipsizeMiddleStrategy() {
            super(BNEllipsizingTextView.this, null);
        }

        @Override // com.baidu.navisdk.ui.widget.BNEllipsizingTextView.EllipsizeStrategy
        public CharSequence createEllipsizedText(CharSequence charSequence) {
            SpannableStringBuilder spannableStringBuilder;
            int lineEnd = createWorkingLayout(charSequence).getLineEnd(BNEllipsizingTextView.this.mMaxLines - 1);
            int length = charSequence.length();
            int length2 = length - lineEnd;
            if (length2 < BNEllipsizingTextView.ELLIPSIS.length()) {
                length2 = BNEllipsizingTextView.ELLIPSIS.length();
            }
            int i10 = length2 + (lineEnd % 2);
            int i11 = length / 2;
            int i12 = i10 / 2;
            String strSubstring = TextUtils.substring(charSequence, 0, i11 - i12);
            String strTrim = TextUtils.substring(charSequence, i11 + i12 + 2, length).trim();
            while (true) {
                if (isInLayout(strSubstring + ((Object) BNEllipsizingTextView.ELLIPSIS) + strTrim)) {
                    break;
                }
                int iLastIndexOf = strSubstring.lastIndexOf(32);
                int iIndexOf = strTrim.indexOf(32);
                if (iLastIndexOf == -1 || iIndexOf == -1) {
                    break;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf);
                strTrim = strTrim.substring(iIndexOf).trim();
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strSubstring);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strTrim);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                spannableStringBuilder = spannableStringBuilder2;
                TextUtils.copySpansFrom(spanned, 0, strSubstring.length(), null, spannableStringBuilder, 0);
                TextUtils.copySpansFrom(spanned, length - strTrim.length(), length, null, spannableStringBuilder3, 0);
            } else {
                spannableStringBuilder = spannableStringBuilder2;
            }
            return TextUtils.concat(spannableStringBuilder, BNEllipsizingTextView.ELLIPSIS, spannableStringBuilder3);
        }

        public /* synthetic */ EllipsizeMiddleStrategy(BNEllipsizingTextView bNEllipsizingTextView, C71071 c71071) {
            this();
        }
    }

    public class EllipsizeNoneStrategy extends EllipsizeStrategy {
        private EllipsizeNoneStrategy() {
            super(BNEllipsizingTextView.this, null);
        }

        @Override // com.baidu.navisdk.ui.widget.BNEllipsizingTextView.EllipsizeStrategy
        public CharSequence createEllipsizedText(CharSequence charSequence) {
            return charSequence;
        }

        public /* synthetic */ EllipsizeNoneStrategy(BNEllipsizingTextView bNEllipsizingTextView, C71071 c71071) {
            this();
        }
    }

    public class EllipsizeStartStrategy extends EllipsizeStrategy {
        private EllipsizeStartStrategy() {
            super(BNEllipsizingTextView.this, null);
        }

        @Override // com.baidu.navisdk.ui.widget.BNEllipsizingTextView.EllipsizeStrategy
        public CharSequence createEllipsizedText(CharSequence charSequence) {
            String string = new StringBuffer(charSequence).reverse().toString();
            return new SpannableStringBuilder(((Object) BNEllipsizingTextView.ELLIPSIS) + new StringBuffer(TextUtils.substring(string, 0, createWorkingLayout(string).getLineEnd(BNEllipsizingTextView.this.mMaxLines - 1) - 1).trim()).reverse().toString());
        }

        public /* synthetic */ EllipsizeStartStrategy(BNEllipsizingTextView bNEllipsizingTextView, C71071 c71071) {
            this();
        }
    }

    public BNEllipsizingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public BNEllipsizingTextView(Context context) {
        this(context, null);
    }
}
