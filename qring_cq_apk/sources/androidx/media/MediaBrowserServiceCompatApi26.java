package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.media.MediaBrowserServiceCompatApi21;
import androidx.media.MediaBrowserServiceCompatApi23;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(VendorConstants.Operation.SET_CONFIGURATION)
class MediaBrowserServiceCompatApi26 {
    public static Field a;

    public static class MediaBrowserServiceAdaptor extends MediaBrowserServiceCompatApi23.MediaBrowserServiceAdaptor {
        public MediaBrowserServiceAdaptor(Context context, ServiceCompatProxy serviceCompatProxy) {
            super(context, serviceCompatProxy);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            ((ServiceCompatProxy) this.a).onLoadChildren(str, new ResultWrapper(result), bundle);
        }
    }

    public static class ResultWrapper {
        public MediaBrowserService.Result a;

        public ResultWrapper(MediaBrowserService.Result result) {
            this.a = result;
        }

        public void detach() {
            this.a.detach();
        }

        public List<MediaBrowser.MediaItem> parcelListToItemList(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        public void sendResult(List<Parcel> list, int i) {
            try {
                MediaBrowserServiceCompatApi26.a.setInt(this.a, i);
            } catch (IllegalAccessException e) {
                Log.w("MBSCompatApi26", e);
            }
            this.a.sendResult(parcelListToItemList(list));
        }
    }

    public interface ServiceCompatProxy extends MediaBrowserServiceCompatApi23.ServiceCompatProxy {
        @Override // androidx.media.MediaBrowserServiceCompatApi23.ServiceCompatProxy, androidx.media.MediaBrowserServiceCompatApi21.ServiceCompatProxy
        /* synthetic */ MediaBrowserServiceCompatApi21.BrowserRoot onGetRoot(String str, int i, Bundle bundle);

        @Override // androidx.media.MediaBrowserServiceCompatApi23.ServiceCompatProxy, androidx.media.MediaBrowserServiceCompatApi21.ServiceCompatProxy
        /* synthetic */ void onLoadChildren(String str, MediaBrowserServiceCompatApi21.ResultWrapper resultWrapper);

        void onLoadChildren(String str, ResultWrapper resultWrapper, Bundle bundle);

        @Override // androidx.media.MediaBrowserServiceCompatApi23.ServiceCompatProxy
        /* synthetic */ void onLoadItem(String str, MediaBrowserServiceCompatApi21.ResultWrapper resultWrapper);
    }

    static {
        try {
            Field declaredField = MediaBrowserService.Result.class.getDeclaredField("mFlags");
            a = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            Log.w("MBSCompatApi26", e);
        }
    }

    private MediaBrowserServiceCompatApi26() {
    }

    public static Object createService(Context context, ServiceCompatProxy serviceCompatProxy) {
        return new MediaBrowserServiceAdaptor(context, serviceCompatProxy);
    }

    public static Bundle getBrowserRootHints(Object obj) {
        return ((MediaBrowserService) obj).getBrowserRootHints();
    }

    public static void notifyChildrenChanged(Object obj, String str, Bundle bundle) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str, bundle);
    }
}
