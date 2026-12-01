package p447l1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import com.baidu.platform.comapi.UIMsg;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p426k1.C15179e;
import p592r1.C17971g;

/* JADX INFO: renamed from: l1.p */
/* JADX INFO: loaded from: classes.dex */
public class C15621p {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"BanConcurrentHashMap"})
    public ConcurrentHashMap<Long, C15179e.c> f83568a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: l1.p$a */
    public class a implements b<C17971g.b> {
        public a() {
        }

        @Override // p447l1.C15621p.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int mo80203b(C17971g.b bVar) {
            return bVar.m87622e();
        }

        @Override // p447l1.C15621p.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo80202a(C17971g.b bVar) {
            return bVar.m87623f();
        }
    }

    /* JADX INFO: renamed from: l1.p$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        boolean mo80202a(T t10);

        /* JADX INFO: renamed from: b */
        int mo80203b(T t10);
    }

    /* JADX INFO: renamed from: e */
    public static <T> T m80199e(T[] tArr, int i10, b<T> bVar) {
        return (T) m80200f(tArr, (i10 & 1) == 0 ? UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE : 700, (i10 & 2) != 0, bVar);
    }

    /* JADX INFO: renamed from: f */
    public static <T> T m80200f(T[] tArr, int i10, boolean z10, b<T> bVar) {
        T t10 = null;
        int i11 = Integer.MAX_VALUE;
        for (T t11 : tArr) {
            int iAbs = (Math.abs(bVar.mo80203b(t11) - i10) * 2) + (bVar.mo80202a(t11) == z10 ? 0 : 1);
            if (t10 == null || i11 > iAbs) {
                t10 = t11;
                i11 = iAbs;
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: a */
    public Typeface mo80178a(Context context, C15179e.c cVar, Resources resources, int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public Typeface mo80179b(Context context, CancellationSignal cancellationSignal, C17971g.b[] bVarArr, int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public Typeface mo80180c(Context context, CancellationSignal cancellationSignal, List<C17971g.b[]> list, int i10) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* JADX INFO: renamed from: d */
    public Typeface mo80181d(Context context, Resources resources, int i10, String str, int i11) {
        File fileM80209d = C15622q.m80209d(context);
        if (fileM80209d == null) {
            return null;
        }
        try {
            if (C15622q.m80207b(fileM80209d, resources, i10)) {
                return Typeface.createFromFile(fileM80209d.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM80209d.delete();
        }
    }

    /* JADX INFO: renamed from: g */
    public C17971g.b m80201g(C17971g.b[] bVarArr, int i10) {
        return (C17971g.b) m80199e(bVarArr, i10, new a());
    }
}
