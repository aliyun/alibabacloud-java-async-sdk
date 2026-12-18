// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link CreateIdentityProviderRequest} extends {@link RequestModel}
 *
 * <p>CreateIdentityProviderRequest</p>
 */
public class CreateIdentityProviderRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private CreateIdentityProviderRequestBody body;

    private CreateIdentityProviderRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateIdentityProviderRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return body
     */
    public CreateIdentityProviderRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<CreateIdentityProviderRequest, Builder> {
        private String workspaceId; 
        private CreateIdentityProviderRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(CreateIdentityProviderRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.body = request.body;
        } 

        /**
         * <p>The ID of the workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-123456</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The request body for binding an external identity provider.</p>
         */
        public Builder body(CreateIdentityProviderRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public CreateIdentityProviderRequest build() {
            return new CreateIdentityProviderRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateIdentityProviderRequest} extends {@link TeaModel}
     *
     * <p>CreateIdentityProviderRequest</p>
     */
    public static class Metadata extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentId")
        private String agentId;

        @com.aliyun.core.annotation.NameInMap("appId")
        private String appId;

        @com.aliyun.core.annotation.NameInMap("appKey")
        private String appKey;

        @com.aliyun.core.annotation.NameInMap("appSecret")
        private String appSecret;

        @com.aliyun.core.annotation.NameInMap("callbackToken")
        private String callbackToken;

        @com.aliyun.core.annotation.NameInMap("contactSyncSecret")
        private String contactSyncSecret;

        @com.aliyun.core.annotation.NameInMap("corpId")
        private String corpId;

        @com.aliyun.core.annotation.NameInMap("encodingAesKey")
        private String encodingAesKey;

        @com.aliyun.core.annotation.NameInMap("encryptKey")
        private String encryptKey;

        @com.aliyun.core.annotation.NameInMap("proxyUrl")
        private String proxyUrl;

        @com.aliyun.core.annotation.NameInMap("verificationToken")
        private String verificationToken;

        private Metadata(Builder builder) {
            this.agentId = builder.agentId;
            this.appId = builder.appId;
            this.appKey = builder.appKey;
            this.appSecret = builder.appSecret;
            this.callbackToken = builder.callbackToken;
            this.contactSyncSecret = builder.contactSyncSecret;
            this.corpId = builder.corpId;
            this.encodingAesKey = builder.encodingAesKey;
            this.encryptKey = builder.encryptKey;
            this.proxyUrl = builder.proxyUrl;
            this.verificationToken = builder.verificationToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metadata create() {
            return builder().build();
        }

        /**
         * @return agentId
         */
        public String getAgentId() {
            return this.agentId;
        }

        /**
         * @return appId
         */
        public String getAppId() {
            return this.appId;
        }

        /**
         * @return appKey
         */
        public String getAppKey() {
            return this.appKey;
        }

        /**
         * @return appSecret
         */
        public String getAppSecret() {
            return this.appSecret;
        }

        /**
         * @return callbackToken
         */
        public String getCallbackToken() {
            return this.callbackToken;
        }

        /**
         * @return contactSyncSecret
         */
        public String getContactSyncSecret() {
            return this.contactSyncSecret;
        }

        /**
         * @return corpId
         */
        public String getCorpId() {
            return this.corpId;
        }

        /**
         * @return encodingAesKey
         */
        public String getEncodingAesKey() {
            return this.encodingAesKey;
        }

        /**
         * @return encryptKey
         */
        public String getEncryptKey() {
            return this.encryptKey;
        }

        /**
         * @return proxyUrl
         */
        public String getProxyUrl() {
            return this.proxyUrl;
        }

        /**
         * @return verificationToken
         */
        public String getVerificationToken() {
            return this.verificationToken;
        }

        public static final class Builder {
            private String agentId; 
            private String appId; 
            private String appKey; 
            private String appSecret; 
            private String callbackToken; 
            private String contactSyncSecret; 
            private String corpId; 
            private String encodingAesKey; 
            private String encryptKey; 
            private String proxyUrl; 
            private String verificationToken; 

            private Builder() {
            } 

            private Builder(Metadata model) {
                this.agentId = model.agentId;
                this.appId = model.appId;
                this.appKey = model.appKey;
                this.appSecret = model.appSecret;
                this.callbackToken = model.callbackToken;
                this.contactSyncSecret = model.contactSyncSecret;
                this.corpId = model.corpId;
                this.encodingAesKey = model.encodingAesKey;
                this.encryptKey = model.encryptKey;
                this.proxyUrl = model.proxyUrl;
                this.verificationToken = model.verificationToken;
            } 

            /**
             * <p>The identifier of the custom application used by WeCom. This parameter is required when creating a WeCom binding.</p>
             * 
             * <strong>example:</strong>
             * <p>1000001</p>
             */
            public Builder agentId(String agentId) {
                this.agentId = agentId;
                return this;
            }

            /**
             * <p>The App ID of the Lark application. This parameter is required when the binding type is Feishu.</p>
             * 
             * <strong>example:</strong>
             * <p>cli_exampleappid01</p>
             */
            public Builder appId(String appId) {
                this.appId = appId;
                return this;
            }

            /**
             * <p>The AppKey of the DingTalk application. This parameter is required when the binding type is DingTalk.</p>
             * 
             * <strong>example:</strong>
             * <p>dingexampleappkey01</p>
             */
            public Builder appKey(String appKey) {
                this.appKey = appKey;
                return this;
            }

            /**
             * <p>Required. The secret of the external identity provider application. This parameter is used only for writing and is not returned by query operations.</p>
             * 
             * <strong>example:</strong>
             * <p>example-app-secret</p>
             */
            public Builder appSecret(String appSecret) {
                this.appSecret = appSecret;
                return this;
            }

            /**
             * <p>The signature verification token for the WeCom address book event server. This parameter is required when WeCom incremental synchronization is enabled. This is a sensitive input and is not echoed in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>example-callback-token</p>
             */
            public Builder callbackToken(String callbackToken) {
                this.callbackToken = callbackToken;
                return this;
            }

            /**
             * <p>The secret for WeCom address book synchronization. This parameter is required when creating a WeCom binding. This is a sensitive input and is not echoed in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>example-contact-sync-secret</p>
             */
            public Builder contactSyncSecret(String contactSyncSecret) {
                this.contactSyncSecret = contactSyncSecret;
                return this;
            }

            /**
             * <p>The CorpId of the DingTalk enterprise. This parameter is required when the binding type is DingTalk.</p>
             * 
             * <strong>example:</strong>
             * <p>dingexamplecorpid01</p>
             */
            public Builder corpId(String corpId) {
                this.corpId = corpId;
                return this;
            }

            /**
             * <p>The 43-character message encryption key for the WeCom address book event server. This parameter is required when WeCom incremental synchronization is enabled. This is a sensitive input and is not echoed in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopq</p>
             */
            public Builder encodingAesKey(String encodingAesKey) {
                this.encodingAesKey = encodingAesKey;
                return this;
            }

            /**
             * <p>The data encryption key for event subscription. The value must be consistent with the configuration in the external identity provider application. This parameter is used only for writing and is not returned by query operations.</p>
             * 
             * <strong>example:</strong>
             * <p>example-encrypt-key</p>
             */
            public Builder encryptKey(String encryptKey) {
                this.encryptKey = encryptKey;
                return this;
            }

            /**
             * <p>The HTTP or HTTPS address of the customer-built proxy used to call the WeCom API. This parameter is required when creating a WeCom binding.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://proxy.example.com">https://proxy.example.com</a></p>
             */
            public Builder proxyUrl(String proxyUrl) {
                this.proxyUrl = proxyUrl;
                return this;
            }

            /**
             * <p>The verification token for event subscription. The value must be consistent with the configuration in the external identity provider application. This parameter is used only for writing and is not returned by query operations.</p>
             * 
             * <strong>example:</strong>
             * <p>example-verification-token</p>
             */
            public Builder verificationToken(String verificationToken) {
                this.verificationToken = verificationToken;
                return this;
            }

            public Metadata build() {
                return new Metadata(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIdentityProviderRequest} extends {@link TeaModel}
     *
     * <p>CreateIdentityProviderRequest</p>
     */
    public static class SyncScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("departmentIds")
        private java.util.List<String> departmentIds;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        private SyncScope(Builder builder) {
            this.departmentIds = builder.departmentIds;
            this.mode = builder.mode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SyncScope create() {
            return builder().build();
        }

        /**
         * @return departmentIds
         */
        public java.util.List<String> getDepartmentIds() {
            return this.departmentIds;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        public static final class Builder {
            private java.util.List<String> departmentIds; 
            private String mode; 

            private Builder() {
            } 

            private Builder(SyncScope model) {
                this.departmentIds = model.departmentIds;
                this.mode = model.mode;
            } 

            /**
             * <p>When the mode is SelectedDepartments, the list must contain at least one non-empty department ID, which should be obtained from ListIdentityProviderDepartments. When the mode is AllAuthorized, pass an empty array or omit this parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;10001&quot;]</p>
             */
            public Builder departmentIds(java.util.List<String> departmentIds) {
                this.departmentIds = departmentIds;
                return this;
            }

            /**
             * <p>AllAuthorized: the full authorized scope, which is limited by the application address book authorization. SelectedDepartments: the selected departments and all their sub-departments. When explicitly submitting syncScope, you must provide a valid mode, which is verified by the backend.</p>
             * 
             * <strong>example:</strong>
             * <p>SelectedDepartments</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            public SyncScope build() {
                return new SyncScope(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIdentityProviderRequest} extends {@link TeaModel}
     *
     * <p>CreateIdentityProviderRequest</p>
     */
    public static class CreateIdentityProviderRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("identityProviderType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String identityProviderType;

        @com.aliyun.core.annotation.NameInMap("loginEnabled")
        private Boolean loginEnabled;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private Metadata metadata;

        @com.aliyun.core.annotation.NameInMap("syncEnabled")
        private Boolean syncEnabled;

        @com.aliyun.core.annotation.NameInMap("syncOnBind")
        private Boolean syncOnBind;

        @com.aliyun.core.annotation.NameInMap("syncScope")
        private SyncScope syncScope;

        private CreateIdentityProviderRequestBody(Builder builder) {
            this.identityProviderType = builder.identityProviderType;
            this.loginEnabled = builder.loginEnabled;
            this.metadata = builder.metadata;
            this.syncEnabled = builder.syncEnabled;
            this.syncOnBind = builder.syncOnBind;
            this.syncScope = builder.syncScope;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateIdentityProviderRequestBody create() {
            return builder().build();
        }

        /**
         * @return identityProviderType
         */
        public String getIdentityProviderType() {
            return this.identityProviderType;
        }

        /**
         * @return loginEnabled
         */
        public Boolean getLoginEnabled() {
            return this.loginEnabled;
        }

        /**
         * @return metadata
         */
        public Metadata getMetadata() {
            return this.metadata;
        }

        /**
         * @return syncEnabled
         */
        public Boolean getSyncEnabled() {
            return this.syncEnabled;
        }

        /**
         * @return syncOnBind
         */
        public Boolean getSyncOnBind() {
            return this.syncOnBind;
        }

        /**
         * @return syncScope
         */
        public SyncScope getSyncScope() {
            return this.syncScope;
        }

        public static final class Builder {
            private String identityProviderType; 
            private Boolean loginEnabled; 
            private Metadata metadata; 
            private Boolean syncEnabled; 
            private Boolean syncOnBind; 
            private SyncScope syncScope; 

            private Builder() {
            } 

            private Builder(CreateIdentityProviderRequestBody model) {
                this.identityProviderType = model.identityProviderType;
                this.loginEnabled = model.loginEnabled;
                this.metadata = model.metadata;
                this.syncEnabled = model.syncEnabled;
                this.syncOnBind = model.syncOnBind;
                this.syncScope = model.syncScope;
            } 

            /**
             * <p>The type of the external identity provider. Valid values: DingTalk and Feishu.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>DingTalk</p>
             */
            public Builder identityProviderType(String identityProviderType) {
                this.identityProviderType = identityProviderType;
                return this;
            }

            /**
             * <p>Specifies whether to allow workspace users to log on through the external identity provider.</p>
             */
            public Builder loginEnabled(Boolean loginEnabled) {
                this.loginEnabled = loginEnabled;
                return this;
            }

            /**
             * <p>The application configuration of the external identity provider. When binding DingTalk, you must provide appKey, appSecret, and corpId. When binding Lark, you must provide appId and appSecret.</p>
             */
            public Builder metadata(Metadata metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>Specifies whether to enable organization member synchronization. When enabled, organization members are synchronized as workspace users by the external identity provider.</p>
             */
            public Builder syncEnabled(Boolean syncEnabled) {
                this.syncEnabled = syncEnabled;
                return this;
            }

            /**
             * <p>Controls the initial synchronization when DingTalk or Lark is bound. If omitted or set to null, the default value is true. If set to false, only the configuration is saved, and synchronization is explicitly triggered later. CustomSSO does not use the vendor pull channel.</p>
             */
            public Builder syncOnBind(Boolean syncOnBind) {
                this.syncOnBind = syncOnBind;
                return this;
            }

            /**
             * <p>Follows the department-based synchronization scope definition. If omitted during creation, the default value is AllAuthorized. The initial vendor synchronization is determined by syncOnBind. If omitted or set to null during an update, the original value is retained. Updating and saving the scope does not automatically trigger a full synchronization.</p>
             */
            public Builder syncScope(SyncScope syncScope) {
                this.syncScope = syncScope;
                return this;
            }

            public CreateIdentityProviderRequestBody build() {
                return new CreateIdentityProviderRequestBody(this);
            } 

        } 

    }
}
