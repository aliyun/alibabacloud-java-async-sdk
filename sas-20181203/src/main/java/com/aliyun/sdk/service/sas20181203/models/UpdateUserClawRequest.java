// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link UpdateUserClawRequest} extends {@link RequestModel}
 *
 * <p>UpdateUserClawRequest</p>
 */
public class UpdateUserClawRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApiKey")
    private String apiKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClawId")
    private String clawId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Model")
    private String model;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WhiteIp")
    private String whiteIp;

    private UpdateUserClawRequest(Builder builder) {
        super(builder);
        this.apiKey = builder.apiKey;
        this.clawId = builder.clawId;
        this.description = builder.description;
        this.model = builder.model;
        this.whiteIp = builder.whiteIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateUserClawRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return apiKey
     */
    public String getApiKey() {
        return this.apiKey;
    }

    /**
     * @return clawId
     */
    public String getClawId() {
        return this.clawId;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return whiteIp
     */
    public String getWhiteIp() {
        return this.whiteIp;
    }

    public static final class Builder extends Request.Builder<UpdateUserClawRequest, Builder> {
        private String apiKey; 
        private String clawId; 
        private String description; 
        private String model; 
        private String whiteIp; 

        private Builder() {
            super();
        } 

        private Builder(UpdateUserClawRequest request) {
            super(request);
            this.apiKey = request.apiKey;
            this.clawId = request.clawId;
            this.description = request.description;
            this.model = request.model;
            this.whiteIp = request.whiteIp;
        } 

        /**
         * <p>The new API key for the model service. This parameter is optional. If this parameter is not empty, the API key is updated, encrypted, and stored, and then pushed to running instances to take effect. If this parameter is empty or not specified, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-demo****</p>
         */
        public Builder apiKey(String apiKey) {
            this.putQueryParameter("ApiKey", apiKey);
            this.apiKey = apiKey;
            return this;
        }

        /**
         * <p>The unique ID of the SasClaw instance to be updated. The ID is a 32-character hexadecimal string without hyphens, formatted as a UUID. This parameter is required. If this parameter is empty, a PARAM_ERROR error is returned. If the instance does not exist or does not belong to the current account, a NOT_FOUND error is returned. If the instance is not in the RUNNING state, an INVALID_STATUS error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>b7e2f9a4c1d84e6f9a0b3c5d7e8f1a2b</p>
         */
        public Builder clawId(String clawId) {
            this.putQueryParameter("ClawId", clawId);
            this.clawId = clawId;
            return this;
        }

        /**
         * <p>The new description or remark for the instance. This parameter is optional. If this parameter is specified, the description is updated. The default value upon creation is a hyphen (-). If this parameter is not specified, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-description</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The new model name. This parameter is optional. If this parameter is not empty, the model name is updated and pushed to running instances along with the API key to take effect. If this parameter is empty or not specified, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        public Builder model(String model) {
            this.putQueryParameter("Model", model);
            this.model = model;
            return this;
        }

        /**
         * <p>The new source CIDR block for the security group whitelist, which is used to allow access to the instance from source IP addresses. This parameter is optional. If this parameter is specified, the CIDR block is updated and the security group whitelist rules of the instance are synchronously updated. If this parameter is not specified, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.XX.XX</p>
         */
        public Builder whiteIp(String whiteIp) {
            this.putQueryParameter("WhiteIp", whiteIp);
            this.whiteIp = whiteIp;
            return this;
        }

        @Override
        public UpdateUserClawRequest build() {
            return new UpdateUserClawRequest(this);
        } 

    } 

}
