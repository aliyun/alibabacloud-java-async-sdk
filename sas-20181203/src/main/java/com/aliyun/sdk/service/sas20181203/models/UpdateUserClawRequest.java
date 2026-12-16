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
         * ApiKey.
         */
        public Builder apiKey(String apiKey) {
            this.putQueryParameter("ApiKey", apiKey);
            this.apiKey = apiKey;
            return this;
        }

        /**
         * ClawId.
         */
        public Builder clawId(String clawId) {
            this.putQueryParameter("ClawId", clawId);
            this.clawId = clawId;
            return this;
        }

        /**
         * Description.
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * Model.
         */
        public Builder model(String model) {
            this.putQueryParameter("Model", model);
            this.model = model;
            return this;
        }

        /**
         * WhiteIp.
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
