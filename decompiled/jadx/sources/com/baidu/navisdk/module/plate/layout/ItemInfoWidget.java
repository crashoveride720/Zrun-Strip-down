package com.baidu.navisdk.module.plate.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ItemInfoWidget extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private boolean f25431a;

    /* JADX INFO: renamed from: b */
    private boolean f25432b;

    /* JADX INFO: renamed from: c */
    private boolean f25433c;

    /* JADX INFO: renamed from: d */
    private boolean f25434d;

    /* JADX INFO: renamed from: e */
    private boolean f25435e;

    /* JADX INFO: renamed from: f */
    private boolean f25436f;

    /* JADX INFO: renamed from: g */
    private String f25437g;

    /* JADX INFO: renamed from: h */
    private String f25438h;

    /* JADX INFO: renamed from: i */
    private Context f25439i;

    /* JADX INFO: renamed from: j */
    private View f25440j;

    /* JADX INFO: renamed from: k */
    private TextView f25441k;

    /* JADX INFO: renamed from: l */
    private TextView f25442l;

    /* JADX INFO: renamed from: m */
    private EditText f25443m;

    /* JADX INFO: renamed from: n */
    private TextView f25444n;

    /* JADX INFO: renamed from: o */
    private ImageView f25445o;

    /* JADX INFO: renamed from: p */
    private ImageView f25446p;

    /* JADX INFO: renamed from: q */
    private InterfaceC5215c f25447q;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.layout.ItemInfoWidget$a */
    public class C5213a implements TextWatcher {
        public C5213a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            String strTrim = charSequence.toString().trim();
            if (charSequence.length() <= 1 || charSequence.charAt(0) != '0') {
                ItemInfoWidget.this.f25447q.m24705a(((Integer) ItemInfoWidget.this.getTag()).intValue(), charSequence.toString());
                return;
            }
            if (charSequence.charAt(1) == '0') {
                ItemInfoWidget.this.f25443m.setText("0");
                ItemInfoWidget.this.f25443m.setSelection(1);
                return;
            }
            if (charSequence.charAt(1) != '.') {
                strTrim = strTrim.replace("0", "");
                ItemInfoWidget.this.f25443m.setText(strTrim);
                ItemInfoWidget.this.f25443m.setSelection(strTrim.length());
            }
            ItemInfoWidget.this.f25447q.m24705a(((Integer) ItemInfoWidget.this.getTag()).intValue(), strTrim);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.layout.ItemInfoWidget$b */
    public class C5214b implements InputFilter {

        /* JADX INFO: renamed from: a */
        private final int f25449a;

        public C5214b(int i10) {
            this.f25449a = i10;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            int length = spanned.length();
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    i14 = -1;
                    break;
                }
                char cCharAt = spanned.charAt(i14);
                if (cCharAt == '.' || cCharAt == ',') {
                    break;
                }
                i14++;
            }
            if (charSequence.equals(".") && i12 == 0 && i13 == 0) {
                return "";
            }
            if (i14 >= 0) {
                if (!charSequence.equals(".") && !charSequence.equals(SystemInfoUtil.COMMA)) {
                    if (i13 > i14 && length - i14 > this.f25449a) {
                        if (!TextUtils.isEmpty(charSequence)) {
                            TipTool.onCreateToastDialog(ItemInfoWidget.this.f25439i, "限制小数点后" + this.f25449a + "位");
                        }
                    }
                }
                return "";
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.layout.ItemInfoWidget$c */
    public interface InterfaceC5215c {
        /* JADX INFO: renamed from: a */
        boolean m24705a(int i10, String str);
    }

    public ItemInfoWidget(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_item_info, (ViewGroup) this, true);
        this.f25439i = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.ItemInfoWidget);
        this.f25431a = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.ItemInfoWidget_nsdk_item_info_tips, false);
        this.f25432b = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.ItemInfoWidget_nsdk_item_info_right_arrow, false);
        this.f25433c = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.ItemInfoWidget_nsdk_item_info_title, true);
        this.f25435e = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.ItemInfoWidget_nsdk_item_info_edit_tip, false);
        this.f25434d = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.ItemInfoWidget_nsdk_item_info_edit_hint, true);
        this.f25436f = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.ItemInfoWidget_nsdk_item_info_unit, true);
        typedArrayObtainStyledAttributes.recycle();
        m24701a();
        m24703b();
    }

    /* JADX INFO: renamed from: a */
    private void m24701a() {
        this.f25440j = findViewById(C4662R.id.item_info_container);
        this.f25441k = (TextView) findViewById(C4662R.id.item_info_title);
        this.f25442l = (TextView) findViewById(C4662R.id.item_info_unit);
        this.f25443m = (EditText) findViewById(C4662R.id.item_info_edit_text);
        this.f25444n = (TextView) findViewById(C4662R.id.item_info_tip_text);
        this.f25445o = (ImageView) findViewById(C4662R.id.item_info_tip);
        this.f25446p = (ImageView) findViewById(C4662R.id.item_info_right_arrow);
        this.f25443m.setFilters(new InputFilter[]{new C5214b(1), new InputFilter.LengthFilter(5)});
    }

    /* JADX INFO: renamed from: b */
    private void m24703b() {
        this.f25441k.setVisibility(this.f25433c ? 0 : 8);
        this.f25442l.setVisibility(this.f25436f ? 0 : 8);
        this.f25444n.setVisibility(this.f25435e ? 0 : 8);
        this.f25443m.setVisibility(this.f25434d ? 0 : 8);
        this.f25443m.setEnabled(!this.f25432b);
        this.f25445o.setVisibility(this.f25431a ? 0 : 8);
        this.f25446p.setVisibility(this.f25432b ? 0 : 8);
    }

    public String getTitle() {
        return this.f25437g;
    }

    public String getUnit() {
        return this.f25438h;
    }

    public void setEditHint(String str) {
        this.f25443m.setText("");
        this.f25443m.setHint(str);
    }

    public void setEditText(String str) {
        this.f25443m.setText(str);
        this.f25443m.setSelection(str.length());
    }

    public void setEditTipHint(String str) {
        this.f25444n.setText(str);
        this.f25444n.setTextColor(Color.parseColor("#FF999999"));
    }

    public void setEditTipText(String str) {
        this.f25444n.setText(str);
        this.f25444n.setTextColor(Color.parseColor("#FF333333"));
    }

    public void setHintOnFocusChangedListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f25443m.setOnFocusChangeListener(onFocusChangeListener);
    }

    public void setOnTextChangedListener(InterfaceC5215c interfaceC5215c) {
        this.f25447q = interfaceC5215c;
        if (interfaceC5215c != null) {
            this.f25443m.addTextChangedListener(new C5213a());
        } else {
            setOnClickListener(null);
        }
    }

    public void setTitle(String str) {
        this.f25441k.setText(str);
    }

    public void setTitleColor(int i10) {
        this.f25441k.setTextColor(i10);
    }

    public void setUnit(String str) {
        this.f25438h = str;
        this.f25442l.setText(str);
    }

    public ItemInfoWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemInfoWidget(Context context) {
        this(context, null);
    }
}
