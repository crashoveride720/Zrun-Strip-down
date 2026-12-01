package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.adapter.BNSetNameAdapter;
import com.baidu.navisdk.util.common.C7272k;
import java.util.ArrayList;
import kotlin.jvm.internal.C15506h0;

/* JADX INFO: loaded from: classes3.dex */
public final class BNSetNameListView extends ConstraintLayout {
    private final EditText mInputView;
    private final View mLayout;
    private final RecyclerView mNameListView;

    public interface LabelClickCallback {
        void onClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNSetNameListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_name_set_list, this);
        this.mLayout = viewInflate;
        View viewFindViewById = viewInflate.findViewById(C4662R.id.name_list);
        viewFindViewById.getClass();
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.mNameListView = recyclerView;
        View viewFindViewById2 = viewInflate.findViewById(C4662R.id.name_input);
        viewFindViewById2.getClass();
        EditText editText = (EditText) viewFindViewById2;
        this.mInputView = editText;
        editText.setFilters(new InputFilter[]{C7272k.f34785a.m38156a()});
        final C15506h0 c15506h0 = new C15506h0();
        editText.addTextChangedListener(new TextWatcher() { // from class: com.baidu.navisdk.ui.widget.BNSetNameListView.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (c15506h0.f83332a > 4) {
                    editable.getClass();
                    editable.delete(4, c15506h0.f83332a);
                }
                editable.getClass();
                if (editable.length() > 0) {
                    this.getMInputView().setSelection(editable.length());
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                C15506h0 c15506h1 = c15506h0;
                charSequence.getClass();
                c15506h1.f83332a = charSequence.length();
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
    }

    public final EditText getInputView() {
        return this.mInputView;
    }

    public final EditText getMInputView() {
        return this.mInputView;
    }

    public final View getMLayout() {
        return this.mLayout;
    }

    public final RecyclerView getMNameListView() {
        return this.mNameListView;
    }

    public final String getName() {
        return this.mInputView.getText().toString();
    }

    public final void setData(ArrayList<String> arrayList, final LabelClickCallback labelClickCallback) {
        arrayList.getClass();
        labelClickCallback.getClass();
        Context context = getContext();
        context.getClass();
        this.mNameListView.setAdapter(new BNSetNameAdapter(context, arrayList, new BNSetNameAdapter.OnNameClickListener() { // from class: com.baidu.navisdk.ui.widget.BNSetNameListView$setData$adapter$1
            @Override // com.baidu.navisdk.ui.widget.adapter.BNSetNameAdapter.OnNameClickListener
            public void onNameClick(CharSequence charSequence) {
                charSequence.getClass();
                this.this$0.getMInputView().setText(charSequence);
                labelClickCallback.onClick();
            }
        }));
    }
}
