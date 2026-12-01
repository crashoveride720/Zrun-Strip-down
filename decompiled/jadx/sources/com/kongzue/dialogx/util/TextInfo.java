package com.kongzue.dialogx.util;

/* JADX INFO: loaded from: classes2.dex */
public class TextInfo {
    private int fontSize = -1;
    private FONT_SIZE_UNIT fontSizeUnit = FONT_SIZE_UNIT.DP;
    private int gravity = -1;
    private int fontColor = 1;
    private boolean bold = false;
    private int maxLines = -1;
    private boolean showEllipsis = false;

    /* JADX INFO: renamed from: com.kongzue.dialogx.util.TextInfo$1 */
    public static /* synthetic */ class C115431 {
        static final /* synthetic */ int[] $SwitchMap$com$kongzue$dialogx$util$TextInfo$FONT_SIZE_UNIT;

        static {
            int[] iArr = new int[FONT_SIZE_UNIT.values().length];
            $SwitchMap$com$kongzue$dialogx$util$TextInfo$FONT_SIZE_UNIT = iArr;
            try {
                iArr[FONT_SIZE_UNIT.PX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kongzue$dialogx$util$TextInfo$FONT_SIZE_UNIT[FONT_SIZE_UNIT.SP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum FONT_SIZE_UNIT {
        DP,
        PX,
        SP
    }

    public int getFontColor() {
        return this.fontColor;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public int getFontSizeComplexUnit() {
        FONT_SIZE_UNIT font_size_unit = this.fontSizeUnit;
        if (font_size_unit == null) {
            return 1;
        }
        int i10 = C115431.$SwitchMap$com$kongzue$dialogx$util$TextInfo$FONT_SIZE_UNIT[font_size_unit.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? 1 : 2;
        }
        return 0;
    }

    public FONT_SIZE_UNIT getFontSizeUnit() {
        return this.fontSizeUnit;
    }

    public int getGravity() {
        return this.gravity;
    }

    public int getMaxLines() {
        return this.maxLines;
    }

    public boolean isBold() {
        return this.bold;
    }

    public boolean isShowEllipsis() {
        return this.showEllipsis;
    }

    public TextInfo setBold(boolean z10) {
        this.bold = z10;
        return this;
    }

    public TextInfo setFontColor(int i10) {
        this.fontColor = i10;
        return this;
    }

    public TextInfo setFontSize(int i10) {
        this.fontSize = i10;
        return this;
    }

    public TextInfo setFontSizeUnit(FONT_SIZE_UNIT font_size_unit) {
        this.fontSizeUnit = font_size_unit;
        return this;
    }

    public TextInfo setGravity(int i10) {
        this.gravity = i10;
        return this;
    }

    public TextInfo setMaxLines(int i10) {
        this.maxLines = i10;
        return this;
    }

    public TextInfo setShowEllipsis(boolean z10) {
        this.showEllipsis = z10;
        return this;
    }

    public String toString() {
        return "TextInfo{fontSize=" + this.fontSize + ", gravity=" + this.gravity + ", fontColor=" + this.fontColor + ", bold=" + this.bold + ", maxLines=" + this.maxLines + ", showEllipsis=" + this.showEllipsis + '}';
    }
}
