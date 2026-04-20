package com.qcwireless.smart.ui.config.agentweb;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultDesignUIController extends DefaultUIController {
    public BottomSheetDialog q;
    public Activity r = null;
    public WebParentLayout s;
    public LayoutInflater t;

    public static class BottomSheetHolder extends RecyclerView.ViewHolder {
        public TextView a;

        public BottomSheetHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.text1);
        }
    }

    private RecyclerView.Adapter getAdapter(final String[] strArr, final Handler.Callback callback) {
        return new RecyclerView.Adapter<BottomSheetHolder>() { // from class: com.qcwireless.smart.ui.config.agentweb.DefaultDesignUIController.2
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return strArr.length;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(BottomSheetHolder bottomSheetHolder, final int i) {
                TypedValue typedValue = new TypedValue();
                DefaultDesignUIController.this.r.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
                bottomSheetHolder.a.setBackgroundResource(typedValue.resourceId);
                bottomSheetHolder.a.setText(strArr[i]);
                bottomSheetHolder.a.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.agentweb.DefaultDesignUIController.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (DefaultDesignUIController.this.q != null && DefaultDesignUIController.this.q.isShowing()) {
                            DefaultDesignUIController.this.q.dismiss();
                        }
                        Message messageObtain = Message.obtain();
                        messageObtain.what = i;
                        callback.handleMessage(messageObtain);
                    }
                });
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public BottomSheetHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
                return new BottomSheetHolder(DefaultDesignUIController.this.t.inflate(R.layout.simple_list_item_1, viewGroup, false));
            }
        };
    }

    private void onJsAlertInternal(WebView webView, String str) {
        Activity activity = this.r;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        try {
            AgentWebUtils.show(webView, str, -1, -1, activity.getResources().getColor(com.qcwireless.smart.R.color.black), null, -1, null);
        } catch (Throwable th) {
            if (LogUtils.isDebug()) {
                th.printStackTrace();
            }
        }
    }

    private void showChooserInternal(WebView webView, String str, String[] strArr, final Handler.Callback callback) {
        Activity activity = this.r;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        LogUtils.i(this.e, "url:" + str + "  ways:" + strArr[0]);
        if (this.q == null) {
            this.q = new BottomSheetDialog(activity);
            RecyclerView recyclerView = new RecyclerView(activity);
            recyclerView.setLayoutManager(new LinearLayoutManager(activity));
            recyclerView.setId(4097);
            this.q.setContentView(recyclerView);
        }
        ((RecyclerView) this.q.getDelegate().findViewById(4097)).setAdapter(getAdapter(strArr, callback));
        this.q.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.qcwireless.smart.ui.config.agentweb.DefaultDesignUIController.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                Handler.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.handleMessage(Message.obtain((Handler) null, -1));
                }
            }
        });
        this.q.show();
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.DefaultUIController, com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController
    public void bindSupportWebParent(WebParentLayout webParentLayout, Activity activity) {
        super.bindSupportWebParent(webParentLayout, activity);
        this.r = activity;
        this.s = webParentLayout;
        this.t = LayoutInflater.from(activity);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.DefaultUIController, com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController
    public void onForceDownloadAlert(String str, Handler.Callback callback) {
        super.onForceDownloadAlert(str, callback);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.DefaultUIController, com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController
    public void onJsAlert(WebView webView, String str, String str2) {
        onJsAlertInternal(webView, str2);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.DefaultUIController, com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController
    public void onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        super.onJsConfirm(webView, str, str2, jsResult);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.DefaultUIController, com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController
    public void onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.DefaultUIController, com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController
    public void onSelectItemsPrompt(WebView webView, String str, String[] strArr, Handler.Callback callback) {
        showChooserInternal(webView, str, strArr, callback);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.DefaultUIController, com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController
    public void onShowMessage(String str, String str2) {
        Activity activity = this.r;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        if (TextUtils.isEmpty(str2) || !str2.contains("performDownload")) {
            onJsAlertInternal(this.s.getWebView(), str);
        }
    }
}
