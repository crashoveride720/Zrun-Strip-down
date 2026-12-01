package com.jieli.jl_rcsp.interfaces.rcsp;

import com.jieli.jl_rcsp.model.base.BaseError;

/* JADX INFO: loaded from: classes4.dex */
public interface OnActionCallback<T> {
    void onFail(BaseError baseError);

    void onSuccess(T t10);
}
