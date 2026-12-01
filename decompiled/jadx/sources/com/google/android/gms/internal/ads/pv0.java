package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.widget.EditText;

/* JADX INFO: loaded from: classes4.dex */
public final class pv0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ JsPromptResult f54661a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EditText f54662b;

    public pv0(JsPromptResult jsPromptResult, EditText editText) {
        this.f54661a = jsPromptResult;
        this.f54662b = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f54661a.confirm(this.f54662b.getText().toString());
    }
}
