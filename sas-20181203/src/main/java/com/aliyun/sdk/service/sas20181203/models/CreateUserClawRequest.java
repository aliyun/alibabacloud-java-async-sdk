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
 * {@link CreateUserClawRequest} extends {@link RequestModel}
 *
 * <p>CreateUserClawRequest</p>
 */
public class CreateUserClawRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApiKey")
    private String apiKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Model")
    private String model;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WhiteIp")
    private String whiteIp;

    private CreateUserClawRequest(Builder builder) {
        super(builder);
        this.apiKey = builder.apiKey;
        this.model = builder.model;
        this.whiteIp = builder.whiteIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUserClawRequest create() {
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

    public static final class Builder extends Request.Builder<CreateUserClawRequest, Builder> {
        private String apiKey; 
        private String model; 
        private String whiteIp; 

        private Builder() {
            super();
        } 

        private Builder(CreateUserClawRequest request) {
            super(request);
            this.apiKey = request.apiKey;
            this.model = request.model;
            this.whiteIp = request.whiteIp;
        } 

        /**
         * <p>The API key for the model service. Optional. If this parameter is empty, the server default value is used. If the default value is also empty, a PARAM_ERROR error is returned. The API key is encrypted before storage.</p>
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
         * <p>The name of the model. Optional. If this parameter is empty, the server default model is used. If the default model is also empty, a PARAM_ERROR error is returned.</p>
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
         * <p>The source CIDR block for the security group whitelist, which allows source IP addresses to access the instance. Optional. Default value: an empty string.</p>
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
        public CreateUserClawRequest build() {
            return new CreateUserClawRequest(this);
        } 

    } 

}
