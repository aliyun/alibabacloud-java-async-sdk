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
 * {@link RecommendNextActionsRequest} extends {@link RequestModel}
 *
 * <p>RecommendNextActionsRequest</p>
 */
public class RecommendNextActionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("customPrompt")
    private String customPrompt;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("outputType")
    private String outputType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("recentMessageCount")
    @com.aliyun.core.annotation.Validation(maximum = 30, minimum = 1)
    private Long recentMessageCount;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private RecommendNextActionsRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.customPrompt = builder.customPrompt;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.outputType = builder.outputType;
        this.recentMessageCount = builder.recentMessageCount;
        this.sessionId = builder.sessionId;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RecommendNextActionsRequest create() {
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
     * @return customPrompt
     */
    public String getCustomPrompt() {
        return this.customPrompt;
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
     * @return outputType
     */
    public String getOutputType() {
        return this.outputType;
    }

    /**
     * @return recentMessageCount
     */
    public Long getRecentMessageCount() {
        return this.recentMessageCount;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<RecommendNextActionsRequest, Builder> {
        private String appToken; 
        private String customPrompt; 
        private String opsUserCode; 
        private String opsUserId; 
        private String outputType; 
        private Long recentMessageCount; 
        private String sessionId; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(RecommendNextActionsRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.customPrompt = request.customPrompt;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.outputType = request.outputType;
            this.recentMessageCount = request.recentMessageCount;
            this.sessionId = request.sessionId;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. If this parameter is passed, the operation is executed as the user specified by opsUserId or opsUserCode.</p>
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
         * <p>The extraction instruction.</p>
         * 
         * <strong>example:</strong>
         * <p>Recommend only next steps related to data analysis</p>
         */
        public Builder customPrompt(String customPrompt) {
            this.putBodyParameter("customPrompt", customPrompt);
            this.customPrompt = customPrompt;
            return this;
        }

        /**
         * <p>The proxy user code, which is unique within the tenant. This parameter is used only when the application credential is configured as source_uid.</p>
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
         * <p>The proxy user ID, which is the WINNEXO platform user ID. This parameter is used only when the application credential is configured as winnexo_uid.</p>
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
         * <p>The output type: conversation, skill, or task.</p>
         * 
         * <strong>example:</strong>
         * <p>followUpOnly</p>
         */
        public Builder outputType(String outputType) {
            this.putBodyParameter("outputType", outputType);
            this.outputType = outputType;
            return this;
        }

        /**
         * <p>The number of recent messages used to assemble the contextual information.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder recentMessageCount(Long recentMessageCount) {
            this.putBodyParameter("recentMessageCount", recentMessageCount);
            this.recentMessageCount = recentMessageCount;
            return this;
        }

        /**
         * <p>The session ID used for filtering. If specified, all Active and Expired status information associated with this session is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleSessionId</p>
         */
        public Builder sessionId(String sessionId) {
            this.putBodyParameter("sessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The tenant ID. This is a common parameter. For winnexo-cli, pass this parameter explicitly by using --tenant-id.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public RecommendNextActionsRequest build() {
            return new RecommendNextActionsRequest(this);
        } 

    } 

}
