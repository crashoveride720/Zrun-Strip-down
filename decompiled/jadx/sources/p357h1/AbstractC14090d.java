package p357h1;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.C0721a;
import java.util.HashMap;
import java.util.HashSet;
import p342g1.AbstractC13810d;

/* JADX INFO: renamed from: h1.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14090d {

    /* JADX INFO: renamed from: f */
    public static int f77698f = -1;

    /* JADX INFO: renamed from: a */
    public int f77699a;

    /* JADX INFO: renamed from: b */
    public int f77700b;

    /* JADX INFO: renamed from: c */
    public String f77701c;

    /* JADX INFO: renamed from: d */
    public int f77702d;

    /* JADX INFO: renamed from: e */
    public HashMap<String, C0721a> f77703e;

    public AbstractC14090d() {
        int i10 = f77698f;
        this.f77699a = i10;
        this.f77700b = i10;
        this.f77701c = null;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo74082a(HashMap<String, AbstractC13810d> map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC14090d clone();

    /* JADX INFO: renamed from: c */
    public AbstractC14090d mo74084c(AbstractC14090d abstractC14090d) {
        this.f77699a = abstractC14090d.f77699a;
        this.f77700b = abstractC14090d.f77700b;
        this.f77701c = abstractC14090d.f77701c;
        this.f77702d = abstractC14090d.f77702d;
        this.f77703e = abstractC14090d.f77703e;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo74085d(HashSet<String> hashSet);

    /* JADX INFO: renamed from: e */
    public abstract void mo74086e(Context context, AttributeSet attributeSet);

    /* JADX INFO: renamed from: f */
    public boolean m74087f(String str) {
        String str2 = this.f77701c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    /* JADX INFO: renamed from: g */
    public void mo74088g(HashMap<String, Integer> map) {
    }

    /* JADX INFO: renamed from: h */
    public AbstractC14090d m74089h(int i10) {
        this.f77700b = i10;
        return this;
    }
}
