// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link CreatePersonalAlidingKnowledgeBaseRequest} extends {@link RequestModel}
 *
 * <p>CreatePersonalAlidingKnowledgeBaseRequest</p>
 */
public class CreatePersonalAlidingKnowledgeBaseRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("directoryId")
    private String directoryId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("kbName")
    private String kbName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("kbUrl")
    @com.aliyun.core.annotation.Validation(required = true)
    private String kbUrl;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("objectBindings")
    private java.util.List<ObjectBindings> objectBindings;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("operatingObjectName")
    private String operatingObjectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceTags")
    private String sourceTags;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("syncConfig")
    private SyncConfig syncConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private CreatePersonalAlidingKnowledgeBaseRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.directoryId = builder.directoryId;
        this.kbName = builder.kbName;
        this.kbUrl = builder.kbUrl;
        this.objectBindings = builder.objectBindings;
        this.operatingObjectName = builder.operatingObjectName;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.sourceTags = builder.sourceTags;
        this.syncConfig = builder.syncConfig;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreatePersonalAlidingKnowledgeBaseRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appToken
     */
    public String getAppToken() {
        return this.appToken;
    }

    /**
     * @return directoryId
     */
    public String getDirectoryId() {
        return this.directoryId;
    }

    /**
     * @return kbName
     */
    public String getKbName() {
        return this.kbName;
    }

    /**
     * @return kbUrl
     */
    public String getKbUrl() {
        return this.kbUrl;
    }

    /**
     * @return objectBindings
     */
    public java.util.List<ObjectBindings> getObjectBindings() {
        return this.objectBindings;
    }

    /**
     * @return operatingObjectName
     */
    public String getOperatingObjectName() {
        return this.operatingObjectName;
    }

    /**
     * @return opsUserCode
     */
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    /**
     * @return opsUserId
     */
    public String getOpsUserId() {
        return this.opsUserId;
    }

    /**
     * @return sourceTags
     */
    public String getSourceTags() {
        return this.sourceTags;
    }

    /**
     * @return syncConfig
     */
    public SyncConfig getSyncConfig() {
        return this.syncConfig;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<CreatePersonalAlidingKnowledgeBaseRequest, Builder> {
        private String appToken; 
        private String directoryId; 
        private String kbName; 
        private String kbUrl; 
        private java.util.List<ObjectBindings> objectBindings; 
        private String operatingObjectName; 
        private String opsUserCode; 
        private String opsUserId; 
        private String sourceTags; 
        private SyncConfig syncConfig; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(CreatePersonalAlidingKnowledgeBaseRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.directoryId = request.directoryId;
            this.kbName = request.kbName;
            this.kbUrl = request.kbUrl;
            this.objectBindings = request.objectBindings;
            this.operatingObjectName = request.operatingObjectName;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.sourceTags = request.sourceTags;
            this.syncConfig = request.syncConfig;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. If provided, the operation is performed as the user specified by opsUserId or opsUserCode.</p>
         * 
         * <strong>example:</strong>
         * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        public Builder appToken(String appToken) {
            this.putQueryParameter("appToken", appToken);
            this.appToken = appToken;
            return this;
        }

        /**
         * <p>The directory ID.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleDirectoryId</p>
         */
        public Builder directoryId(String directoryId) {
            this.putBodyParameter("directoryId", directoryId);
            this.directoryId = directoryId;
            return this;
        }

        /**
         * <p>The display name of the knowledge base. If not provided, it is automatically populated with the root node name retrieved from the remote end.</p>
         * 
         * <strong>example:</strong>
         * <p>string_value</p>
         */
        public Builder kbName(String kbName) {
            this.putBodyParameter("kbName", kbName);
            this.kbName = kbName;
            return this;
        }

        /**
         * <p>The publicly accessible URL of the DingTalk knowledge base.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/winnexo/resource">https://example.com/winnexo/resource</a></p>
         */
        public Builder kbUrl(String kbUrl) {
            this.putBodyParameter("kbUrl", kbUrl);
            this.kbUrl = kbUrl;
            return this;
        }

        /**
         * <p>The object bindings.</p>
         */
        public Builder objectBindings(java.util.List<ObjectBindings> objectBindings) {
            String objectBindingsShrink = shrink(objectBindings, "objectBindings", "json");
            this.putBodyParameter("objectBindings", objectBindingsShrink);
            this.objectBindings = objectBindings;
            return this;
        }

        /**
         * <p>The name of the digital employee, which is the operating object name. This parameter is optional.</p>
         * 
         * <strong>example:</strong>
         * <p>string_value</p>
         */
        public Builder operatingObjectName(String operatingObjectName) {
            this.putBodyParameter("operatingObjectName", operatingObjectName);
            this.operatingObjectName = operatingObjectName;
            return this;
        }

        /**
         * <p>The proxy user identifier, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. Pass either this parameter or opsUserId. If both are passed, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder opsUserCode(String opsUserCode) {
            this.putQueryParameter("opsUserCode", opsUserCode);
            this.opsUserCode = opsUserCode;
            return this;
        }

        /**
         * <p>The proxy user identifier, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. Pass either this parameter or opsUserCode. If both are passed, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder opsUserId(String opsUserId) {
            this.putQueryParameter("opsUserId", opsUserId);
            this.opsUserId = opsUserId;
            return this;
        }

        /**
         * <p>The list of JSON strings for resource tags applied to all child sources created during knowledge base synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Important&quot;,&quot;Knowledge base&quot;]</p>
         */
        public Builder sourceTags(String sourceTags) {
            this.putBodyParameter("sourceTags", sourceTags);
            this.sourceTags = sourceTags;
            return this;
        }

        /**
         * <p>The synchronization settings.</p>
         */
        public Builder syncConfig(SyncConfig syncConfig) {
            String syncConfigShrink = shrink(syncConfig, "syncConfig", "json");
            this.putBodyParameter("syncConfig", syncConfigShrink);
            this.syncConfig = syncConfig;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>PiPklI1iSRTm6VFFqlY9VzbgiEiE</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public CreatePersonalAlidingKnowledgeBaseRequest build() {
            return new CreatePersonalAlidingKnowledgeBaseRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreatePersonalAlidingKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreatePersonalAlidingKnowledgeBaseRequest</p>
     */
    public static class ObjectBindings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("objectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("objectType")
        private String objectType;

        private ObjectBindings(Builder builder) {
            this.objectId = builder.objectId;
            this.objectType = builder.objectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ObjectBindings create() {
            return builder().build();
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        public static final class Builder {
            private String objectId; 
            private String objectType; 

            private Builder() {
            } 

            private Builder(ObjectBindings model) {
                this.objectId = model.objectId;
                this.objectType = model.objectType;
            } 

            /**
             * <p>The ID of the recommended item. The value can be a <strong>feedId</strong> or a micro-app ID.</p>
             * 
             * <strong>example:</strong>
             * <p>2676</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The advanced field type.</p>
             * 
             * <strong>example:</strong>
             * <p>table</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            public ObjectBindings build() {
                return new ObjectBindings(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreatePersonalAlidingKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreatePersonalAlidingKnowledgeBaseRequest</p>
     */
    public static class SyncConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cron")
        private String cron;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private SyncConfig(Builder builder) {
            this.cron = builder.cron;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SyncConfig create() {
            return builder().build();
        }

        /**
         * @return cron
         */
        public String getCron() {
            return this.cron;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private String cron; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(SyncConfig model) {
                this.cron = model.cron;
                this.enabled = model.enabled;
            } 

            /**
             * <p>The cron expression for the timed scheduling node.</p>
             * 
             * <strong>example:</strong>
             * <p>string_value</p>
             */
            public Builder cron(String cron) {
                this.cron = cron;
                return this;
            }

            /**
             * <p>Specifies whether to <strong>enable or disable</strong> the feature.</p>
             * 
             * <strong>example:</strong>
             * <p>False</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public SyncConfig build() {
                return new SyncConfig(this);
            } 

        } 

    }
}
