package com.baidu.navisdk.p159ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes3.dex */
public class BNVoiceEllpsizeTextView extends TextView {

    /* JADX INFO: renamed from: j */
    private static final Pattern f31338j = Pattern.compile("[\\.,…;\\:\\s]*$", 32);

    /* JADX INFO: renamed from: a */
    private final List<InterfaceC6631a> f31339a;

    /* JADX INFO: renamed from: b */
    private boolean f31340b;

    /* JADX INFO: renamed from: c */
    private boolean f31341c;

    /* JADX INFO: renamed from: d */
    private boolean f31342d;

    /* JADX INFO: renamed from: e */
    private String f31343e;

    /* JADX INFO: renamed from: f */
    private int f31344f;

    /* JADX INFO: renamed from: g */
    private float f31345g;

    /* JADX INFO: renamed from: h */
    private float f31346h;

    /* JADX INFO: renamed from: i */
    private Pattern f31347i;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.BNVoiceEllpsizeTextView$a */
    public interface InterfaceC6631a {
        void ellipsizeStateChanged(boolean z10);
    }

    public BNVoiceEllpsizeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f31339a = new ArrayList();
        this.f31345g = 1.0f;
        this.f31346h = LlmConfig.TEMPERATURE_MIN;
        super.setEllipsize(null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.maxLines});
        setMaxLines(typedArrayObtainStyledAttributes.getInt(0, Integer.MAX_VALUE));
        typedArrayObtainStyledAttributes.recycle();
        setEndPunctuationPattern(f31338j);
    }

    /* JADX INFO: renamed from: a */
    private boolean m33328a(String str) {
        return Pattern.compile("[一-龥]").matcher(str).find();
    }

    /* JADX INFO: renamed from: b */
    private void m33330b() {
        boolean z10;
        String strReplaceFirst = this.f31343e;
        Layout layoutM33329b = m33329b(strReplaceFirst);
        int linesCount = getLinesCount();
        if (layoutM33329b.getLineCount() > linesCount) {
            int lineEnd = layoutM33329b.getLineEnd(linesCount - 1);
            String str = this.f31343e;
            String strTrim = str.substring(str.length() - lineEnd).trim();
            while (m33329b(strTrim).getLineCount() > linesCount) {
                m33328a(strTrim);
                strTrim = strTrim.substring(1, strTrim.length());
            }
            strReplaceFirst = this.f31347i.matcher(strTrim).replaceFirst("");
            try {
                strReplaceFirst = strReplaceFirst.replaceFirst(strReplaceFirst.substring(0, 1), "…");
            } catch (PatternSyntaxException e10) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNVoiceEllpsizeTextView", "PatternSyntaxException " + e10.getMessage());
                    enumC7268i.m38108a("BNVoiceEllpsizeTextView", e10);
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (!strReplaceFirst.equals(getText())) {
            this.f31342d = true;
            try {
                setText(strReplaceFirst);
                this.f31342d = false;
            } catch (Throwable th2) {
                this.f31342d = false;
                throw th2;
            }
        }
        this.f31341c = false;
        if (z10 != this.f31340b) {
            this.f31340b = z10;
            Iterator<InterfaceC6631a> it = this.f31339a.iterator();
            while (it.hasNext()) {
                it.next().ellipsizeStateChanged(z10);
            }
        }
    }

    private int getFullyVisibleLinesCount() {
        return ((getHeight() - getPaddingTop()) - getPaddingBottom()) / m33329b("").getLineBottom(0);
    }

    private int getLinesCount() {
        if (!m33331a()) {
            return this.f31344f;
        }
        int fullyVisibleLinesCount = getFullyVisibleLinesCount();
        if (fullyVisibleLinesCount == -1) {
            return 1;
        }
        return fullyVisibleLinesCount;
    }

    @Override // android.widget.TextView
    public int getMaxLines() {
        return this.f31344f;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f31341c) {
            m33330b();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (m33331a()) {
            this.f31341c = true;
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        if (this.f31342d) {
            return;
        }
        this.f31343e = charSequence.toString();
        this.f31341c = true;
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
    }

    public void setEndPunctuationPattern(Pattern pattern) {
        this.f31347i = pattern;
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f10, float f11) {
        this.f31346h = f10;
        this.f31345g = f11;
        super.setLineSpacing(f10, f11);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        super.setMaxLines(i10);
        this.f31344f = i10;
        this.f31341c = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (m33331a()) {
            this.f31341c = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m33331a() {
        return this.f31344f == Integer.MAX_VALUE;
    }

    public BNVoiceEllpsizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public BNVoiceEllpsizeTextView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: b */
    private Layout m33329b(String str) {
        return new StaticLayout(str, getPaint(), (getWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, this.f31345g, this.f31346h, false);
    }
}
