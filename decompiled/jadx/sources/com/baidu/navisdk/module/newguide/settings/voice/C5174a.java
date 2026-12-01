package com.baidu.navisdk.module.newguide.settings.voice;

import android.text.TextUtils;
import androidx.recyclerview.widget.C1163h;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5174a extends C1163h.b {

    /* JADX INFO: renamed from: a */
    private final ArrayList<C5176c> f25100a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<C5176c> f25101b;

    public C5174a(ArrayList<C5176c> arrayList, ArrayList<C5176c> arrayList2) {
        this.f25100a = arrayList;
        this.f25101b = arrayList2;
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public boolean areContentsTheSame(int i10, int i11) {
        C5176c c5176c;
        ArrayList<C5176c> arrayList = this.f25100a;
        if (arrayList == null || (c5176c = arrayList.get(i10)) == null) {
            return false;
        }
        ArrayList<C5176c> arrayList2 = this.f25101b;
        return c5176c.equals(arrayList2 != null ? arrayList2.get(i11) : null);
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public boolean areItemsTheSame(int i10, int i11) {
        C5176c c5176c;
        C5176c c5176c2;
        ArrayList<C5176c> arrayList = this.f25100a;
        String strM24350c = null;
        String strM24350c2 = (arrayList == null || (c5176c2 = arrayList.get(i10)) == null) ? null : c5176c2.m24350c();
        ArrayList<C5176c> arrayList2 = this.f25101b;
        if (arrayList2 != null && (c5176c = arrayList2.get(i11)) != null) {
            strM24350c = c5176c.m24350c();
        }
        return TextUtils.equals(strM24350c2, strM24350c);
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public int getNewListSize() {
        ArrayList<C5176c> arrayList = this.f25101b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public int getOldListSize() {
        ArrayList<C5176c> arrayList = this.f25100a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }
}
