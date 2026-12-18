// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eventbridge20200401.models;

import com.aliyun.sdk.gateway.eventbridge.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.eventbridge.models.*;

/**
 * 
 * {@link SourceDingTalkDocsParameters} extends {@link TeaModel}
 *
 * <p>SourceDingTalkDocsParameters</p>
 */
public class SourceDingTalkDocsParameters extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppKey")
    private String appKey;

    @com.aliyun.core.annotation.NameInMap("AppSecret")
    private String appSecret;

    @com.aliyun.core.annotation.NameInMap("LoadMode")
    private String loadMode;

    @com.aliyun.core.annotation.NameInMap("UserId")
    private String userId;

    @com.aliyun.core.annotation.NameInMap("WorkspaceName")
    private String workspaceName;

    private SourceDingTalkDocsParameters(Builder builder) {
        this.appKey = builder.appKey;
        this.appSecret = builder.appSecret;
        this.loadMode = builder.loadMode;
        this.userId = builder.userId;
        this.workspaceName = builder.workspaceName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SourceDingTalkDocsParameters create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return loadMode
     */
    public String getLoadMode() {
        return this.loadMode;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    /**
     * @return workspaceName
     */
    public String getWorkspaceName() {
        return this.workspaceName;
    }

    public static final class Builder {
        private String appKey; 
        private String appSecret; 
        private String loadMode; 
        private String userId; 
        private String workspaceName; 

        private Builder() {
        } 

        private Builder(SourceDingTalkDocsParameters model) {
            this.appKey = model.appKey;
            this.appSecret = model.appSecret;
            this.loadMode = model.loadMode;
            this.userId = model.userId;
            this.workspaceName = model.workspaceName;
        } 

        /**
         * <p>The AppKey (Client ID) of the DingTalk internal enterprise application, obtained after creating an application on the DingTalk Open Platform.</p>
         * 
         * <strong>example:</strong>
         * <p>dingxxxxxxxxxxxx</p>
         */
        public Builder appKey(String appKey) {
            this.appKey = appKey;
            return this;
        }

        /**
         * <p>The AppSecret (Client Secret) of the DingTalk internal enterprise application, obtained after creating an application on the DingTalk Open Platform.</p>
         * 
         * <strong>example:</strong>
         * <p>yO3hEYiSjkBVxxxx</p>
         */
        public Builder appSecret(String appSecret) {
            this.appSecret = appSecret;
            return this;
        }

        /**
         * <p>The document load mode. Valid values: block (split by first-level blocks, one event per document block, supports block-level resumption within the document) and single (one event per entire document). Default value: single.</p>
         * 
         * <strong>example:</strong>
         * <p>single</p>
         */
        public Builder loadMode(String loadMode) {
            this.loadMode = loadMode;
            return this;
        }

        /**
         * <p>The userId of the operator, which can be viewed in the address book of the DingTalk Admin Console and must be a member of the target knowledge base. The connector automatically exchanges it for a unionId.</p>
         * 
         * <strong>example:</strong>
         * <p>012345678901234567</p>
         */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        /**
         * <p>The name of the DingTalk knowledge base, which requires an exact match.</p>
         * 
         * <strong>example:</strong>
         * <p>Product Documentation Center</p>
         */
        public Builder workspaceName(String workspaceName) {
            this.workspaceName = workspaceName;
            return this;
        }

        public SourceDingTalkDocsParameters build() {
            return new SourceDingTalkDocsParameters(this);
        } 

    } 

}
