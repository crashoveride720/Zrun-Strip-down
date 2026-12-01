package com.baidu.navisdk.p159ui.widget.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class BNSetNameAdapter extends RecyclerView.AbstractC1126h<TextViewHolder> {
    private final Context context;
    private final ArrayList<String> list;
    private final OnNameClickListener onClickListener;

    public interface OnNameClickListener {
        void onNameClick(CharSequence charSequence);
    }

    public static final class TextViewHolder extends RecyclerView.AbstractC1122d0 {
        private final TextView mName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextViewHolder(View view) {
            super(view);
            view.getClass();
            View viewFindViewById = view.findViewById(C4662R.id.name_item);
            viewFindViewById.getClass();
            this.mName = (TextView) viewFindViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: setClickListener$lambda-0, reason: not valid java name */
        public static final void m99656setClickListener$lambda0(OnNameClickListener onNameClickListener, TextViewHolder textViewHolder, View view) {
            onNameClickListener.getClass();
            textViewHolder.getClass();
            CharSequence text = textViewHolder.mName.getText();
            text.getClass();
            onNameClickListener.onNameClick(text);
        }

        public final TextView getMName() {
            return this.mName;
        }

        public final void setClickListener(final OnNameClickListener onNameClickListener) {
            onNameClickListener.getClass();
            this.mName.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BNSetNameAdapter.TextViewHolder.m99656setClickListener$lambda0(onNameClickListener, this, view);
                }
            });
        }

        public final void setName(String str) {
            str.getClass();
            this.mName.setText(str);
        }
    }

    public BNSetNameAdapter(Context context, ArrayList<String> arrayList, OnNameClickListener onNameClickListener) {
        context.getClass();
        arrayList.getClass();
        onNameClickListener.getClass();
        this.context = context;
        this.list = arrayList;
        this.onClickListener = onNameClickListener;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.list.size();
    }

    public final ArrayList<String> getList() {
        return this.list;
    }

    public final OnNameClickListener getOnClickListener() {
        return this.onClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onBindViewHolder(TextViewHolder textViewHolder, int i10) {
        textViewHolder.getClass();
        String str = this.list.get(i10);
        str.getClass();
        textViewHolder.setName(str);
        textViewHolder.setClickListener(this.onClickListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public TextViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        viewGroup.getClass();
        View viewInflate = LayoutInflater.from(this.context).inflate(C4662R.layout.nsdk_set_name_item, viewGroup, false);
        viewInflate.getClass();
        return new TextViewHolder(viewInflate);
    }
}
