package p776z7;

import com.android.mltcode.paycertification.entitys.BodyQuerySn;
import com.android.mltcode.paycertification.entitys.ServerResponse;
import com.android.mltcode.paycertification.entitys.WrapResult;
import com.android.mltcode.paycertification.utils.Constant;
import okhttp3.RequestBody;
import p741xp.InterfaceC20248a;
import p741xp.InterfaceC20262o;
import retrofit2.InterfaceC18110b;

/* JADX INFO: renamed from: z7.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21085a {
    @InterfaceC20262o(Constant.API_SYNC_TIME)
    /* JADX INFO: renamed from: a */
    InterfaceC18110b<ServerResponse> m98501a(@InterfaceC20248a RequestBody requestBody);

    @InterfaceC20262o(Constant.API_SYNC_OFFLINE_VOICE)
    /* JADX INFO: renamed from: b */
    InterfaceC18110b<ServerResponse> m98502b(@InterfaceC20248a RequestBody requestBody);

    @InterfaceC20262o(Constant.API_QUERY_SN)
    /* JADX INFO: renamed from: c */
    InterfaceC18110b<WrapResult> m98503c(@InterfaceC20248a BodyQuerySn bodyQuerySn);
}
