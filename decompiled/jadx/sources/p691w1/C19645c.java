package p691w1;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.core.view.C0762c1;
import androidx.core.view.C0765d;
import p630t1.C18589c;
import p630t1.C18595i;

/* JADX INFO: renamed from: w1.c */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class C19645c {

    /* JADX INFO: renamed from: w1.c$a */
    public class a extends InputConnectionWrapper {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f98227a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InputConnection inputConnection, boolean z10, b bVar) {
            super(inputConnection, z10);
            this.f98227a = bVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
            if (this.f98227a.mo94026a(C19646d.m94031f(inputContentInfo), i10, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: w1.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo94026a(C19646d c19646d, int i10, Bundle bundle);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m94027a(View view, C19646d c19646d, int i10, Bundle bundle) {
        if ((i10 & 1) != 0) {
            try {
                c19646d.m94035d();
                Parcelable parcelable = (Parcelable) c19646d.m94036e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e10) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e10);
                return false;
            }
        }
        return C0762c1.m3999e0(view, new C0765d.a(new ClipData(c19646d.m94033b(), new ClipData.Item(c19646d.m94032a())), 2).m4123d(c19646d.m94034c()).m4121b(bundle).m4120a()) == null;
    }

    /* JADX INFO: renamed from: b */
    public static b m94028b(final View view) {
        C18595i.m90007g(view);
        return new b() { // from class: w1.b
            @Override // p691w1.C19645c.b
            /* JADX INFO: renamed from: a */
            public final boolean mo94026a(C19646d c19646d, int i10, Bundle bundle) {
                return C19645c.m94027a(view, c19646d, i10, bundle);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static InputConnection m94029c(View view, InputConnection inputConnection, EditorInfo editorInfo) {
        return m94030d(inputConnection, editorInfo, m94028b(view));
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static InputConnection m94030d(InputConnection inputConnection, EditorInfo editorInfo, b bVar) {
        C18589c.m89996d(inputConnection, "inputConnection must be non-null");
        C18589c.m89996d(editorInfo, "editorInfo must be non-null");
        C18589c.m89996d(bVar, "onCommitContentListener must be non-null");
        return new a(inputConnection, false, bVar);
    }
}
