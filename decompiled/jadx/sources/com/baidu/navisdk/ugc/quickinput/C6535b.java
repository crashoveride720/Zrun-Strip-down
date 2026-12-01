package com.baidu.navisdk.ugc.quickinput;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ugc.quickinput.sugs.InterfaceC6538a;
import com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView;
import com.baidu.navisdk.ugc.quickinput.tags.C6543b;
import com.baidu.navisdk.ugc.quickinput.tags.InterfaceC6542a;
import com.baidu.navisdk.ugc.quickinput.tags.TagsLinearLayout;
import com.baidu.navisdk.ugc.report.data.datarepository.C6560b;
import com.baidu.navisdk.ugc.report.data.datarepository.C6564f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6535b implements QuickInputPromptView.InterfaceC6537b, InterfaceC6542a {

    /* JADX INFO: renamed from: a */
    private InterfaceC6538a f30709a;

    /* JADX INFO: renamed from: c */
    private EditText f30711c;

    /* JADX INFO: renamed from: d */
    private QuickInputPromptView.InterfaceC6537b f30712d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6542a f30713e;

    /* JADX INFO: renamed from: f */
    private C6543b[] f30714f;

    /* JADX INFO: renamed from: g */
    private C6543b[] f30715g;

    /* JADX INFO: renamed from: h */
    private TagsLinearLayout f30716h;

    /* JADX INFO: renamed from: i */
    private TagsLinearLayout f30717i;

    /* JADX INFO: renamed from: l */
    private int f30720l;

    /* JADX INFO: renamed from: b */
    private TextWatcher f30710b = null;

    /* JADX INFO: renamed from: j */
    private int f30718j = -1;

    /* JADX INFO: renamed from: k */
    private int f30719k = -1;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.b$a */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (C6535b.this.f30709a != null) {
                C6535b.this.f30709a.mo32584a(editable.toString().trim());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32572a(Context context, RelativeLayout relativeLayout, int i10, C6534a c6534a, boolean z10) {
        QuickInputPromptView quickInputPromptView = (QuickInputPromptView) JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_quick_input_prompt, null);
        if (quickInputPromptView == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_Sug", "addQuickPromptView inflate prompt view is null");
                return;
            }
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (i10 > 0) {
            layoutParams.addRule(2, i10);
        }
        quickInputPromptView.setLayoutParams(layoutParams);
        relativeLayout.addView(quickInputPromptView);
        this.f30712d = c6534a.f30702e;
        this.f30709a = quickInputPromptView;
        quickInputPromptView.setScreenOrientation(c6534a.f30698a);
        this.f30709a.setEventType(c6534a.f30699b);
        this.f30709a.setSourceFrom(c6534a.f30703f);
        this.f30709a.setPageFrom(c6534a.f30704g);
        this.f30709a.setClickPromptListener(this);
        this.f30709a.setIsShowTags(z10);
        EditText editText = c6534a.f30705h;
        if (editText != null) {
            this.f30711c = editText;
            this.f30709a.setHasInitTextInEdit(!TextUtils.isEmpty(editText.getEditableText().toString().trim()));
            m32575c();
            this.f30711c.addTextChangedListener(this.f30710b);
        }
    }

    /* JADX INFO: renamed from: b */
    private int m32574b(Context context, RelativeLayout relativeLayout, int i10, C6534a c6534a) {
        if (context != null && relativeLayout != null && c6534a != null) {
            this.f30713e = c6534a.f30706i;
            this.f30718j = c6534a.f30707j;
            this.f30719k = c6534a.f30708k;
            ArrayList<C6560b> arrayListM32774b = C6564f.m32767e().m32774b(c6534a.f30699b);
            if (arrayListM32774b != null && !arrayListM32774b.isEmpty()) {
                int size = arrayListM32774b.size();
                this.f30714f = new C6543b[size];
                for (int i11 = 0; i11 < size; i11++) {
                    this.f30714f[i11] = new C6543b(arrayListM32774b.get(i11).f30833a, arrayListM32774b.get(i11).f30834b);
                }
            }
            ArrayList<C6560b> arrayListM32771a = C6564f.m32767e().m32771a(c6534a.f30699b, c6534a.f30704g);
            if (arrayListM32771a != null && !arrayListM32771a.isEmpty()) {
                int size2 = arrayListM32771a.size();
                this.f30715g = new C6543b[size2];
                for (int i12 = 0; i12 < size2; i12++) {
                    this.f30715g[i12] = new C6543b(arrayListM32771a.get(i12).f30833a, arrayListM32771a.get(i12).f30834b);
                }
            }
            int iDip2px = ScreenUtil.getInstance().dip2px(10);
            C6543b[] c6543bArr = this.f30714f;
            if (c6543bArr != null && c6543bArr.length > 0) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                TagsLinearLayout tagsLinearLayout = new TagsLinearLayout(context);
                this.f30716h = tagsLinearLayout;
                tagsLinearLayout.setOnTagItemClickListener(this);
                this.f30716h.setId(C4662R.id.ugc_detail_comment_detail_id);
                layoutParams.addRule(2, i10);
                this.f30716h.setPadding(0, iDip2px, 0, iDip2px);
                relativeLayout.addView(this.f30716h, layoutParams);
                i10 = C4662R.id.ugc_detail_comment_detail_id;
            }
            C6543b[] c6543bArr2 = this.f30715g;
            if (c6543bArr2 != null && c6543bArr2.length > 0) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                TagsLinearLayout tagsLinearLayout2 = new TagsLinearLayout(context);
                this.f30717i = tagsLinearLayout2;
                tagsLinearLayout2.setOnTagItemClickListener(this);
                this.f30717i.setId(C4662R.id.ugc_detail_comment_lane_id);
                layoutParams2.addRule(2, i10);
                int i13 = C4662R.id.ugc_detail_comment_detail_id;
                TagsLinearLayout tagsLinearLayout3 = this.f30717i;
                if (i10 != i13) {
                    tagsLinearLayout3.setPadding(0, iDip2px, 0, iDip2px);
                } else {
                    tagsLinearLayout3.setPadding(0, iDip2px, 0, 0);
                }
                relativeLayout.addView(this.f30717i, layoutParams2);
                return C4662R.id.ugc_detail_comment_lane_id;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    private void m32575c() {
        if (this.f30710b != null) {
            return;
        }
        this.f30710b = new a();
    }

    /* JADX INFO: renamed from: a */
    public void m32577a(Context context, RelativeLayout relativeLayout, int i10, C6534a c6534a) {
        Context context2;
        RelativeLayout relativeLayout2;
        if (relativeLayout != null && context != null && c6534a != null) {
            this.f30720l = c6534a.f30698a;
            int iM32574b = m32573a(c6534a) ? m32574b(context, relativeLayout, i10, c6534a) : i10;
            boolean z10 = i10 != iM32574b;
            if (c6534a.f30700c && c6534a.f30698a == 1) {
                context2 = context;
                relativeLayout2 = relativeLayout;
                m32572a(context2, relativeLayout2, iM32574b, c6534a, z10);
            } else {
                context2 = context;
                relativeLayout2 = relativeLayout;
            }
            m32571a(context2, relativeLayout2, i10);
            return;
        }
        EnumC7268i.UGC.m38122e("UgcModule_Sug", "addQuickInputView parentView is null");
    }

    /* JADX INFO: renamed from: a */
    private void m32571a(Context context, RelativeLayout relativeLayout, int i10) {
        View view = new View(context);
        view.setBackgroundResource(C4662R.drawable.nsdk_ugc_detail_post_comment_shadow);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, ScreenUtil.getInstance().dip2px(6));
        layoutParams.addRule(2, i10);
        view.setLayoutParams(layoutParams);
        relativeLayout.addView(view);
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.QuickInputPromptView.InterfaceC6537b
    /* JADX INFO: renamed from: a */
    public void mo32131a(String str, String str2) {
        if (this.f30711c != null && !TextUtils.isEmpty(str)) {
            this.f30711c.setText(str);
            this.f30711c.setSelection(str.length());
        }
        QuickInputPromptView.InterfaceC6537b interfaceC6537b = this.f30712d;
        if (interfaceC6537b != null) {
            interfaceC6537b.mo32131a(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m32573a(C6534a c6534a) {
        return c6534a.f30701d && c6534a.f30703f == 2 && c6534a.f30698a == 1;
    }

    @Override // com.baidu.navisdk.ugc.quickinput.tags.InterfaceC6542a
    /* JADX INFO: renamed from: a */
    public void mo32132a(int i10, String str, int i11) {
        InterfaceC6542a interfaceC6542a = this.f30713e;
        if (interfaceC6542a != null) {
            interfaceC6542a.mo32132a(i10, str, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32576a() {
        TextWatcher textWatcher;
        EditText editText = this.f30711c;
        if (editText != null && (textWatcher = this.f30710b) != null) {
            editText.removeTextChangedListener(textWatcher);
            this.f30711c = null;
            this.f30710b = null;
        }
        InterfaceC6538a interfaceC6538a = this.f30709a;
        if (interfaceC6538a != null) {
            interfaceC6538a.onDestroy();
            this.f30709a = null;
        }
        TagsLinearLayout tagsLinearLayout = this.f30716h;
        if (tagsLinearLayout != null) {
            tagsLinearLayout.setOnTagItemClickListener(null);
            this.f30716h.setVisibility(8);
            this.f30716h.removeAllViews();
            this.f30716h = null;
        }
        TagsLinearLayout tagsLinearLayout2 = this.f30717i;
        if (tagsLinearLayout2 != null) {
            tagsLinearLayout2.setOnTagItemClickListener(null);
            this.f30717i.setVisibility(8);
            this.f30717i.removeAllViews();
            this.f30717i = null;
        }
        this.f30712d = null;
        this.f30713e = null;
        this.f30715g = null;
        this.f30714f = null;
    }

    /* JADX INFO: renamed from: b */
    public void m32578b() {
        C6543b[] c6543bArr;
        C6543b[] c6543bArr2;
        TagsLinearLayout tagsLinearLayout = this.f30716h;
        if (tagsLinearLayout != null && (c6543bArr2 = this.f30714f) != null) {
            tagsLinearLayout.m32609a(c6543bArr2, this.f30720l, 2, this.f30718j);
        }
        TagsLinearLayout tagsLinearLayout2 = this.f30717i;
        if (tagsLinearLayout2 != null && (c6543bArr = this.f30715g) != null) {
            tagsLinearLayout2.m32609a(c6543bArr, this.f30720l, 1, this.f30719k);
        }
        InterfaceC6538a interfaceC6538a = this.f30709a;
        if (interfaceC6538a != null) {
            interfaceC6538a.mo32581a();
        }
    }
}
