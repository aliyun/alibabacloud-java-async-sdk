// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link GetApiKeyResponseBody} extends {@link TeaModel}
 *
 * <p>GetApiKeyResponseBody</p>
 */
public class GetApiKeyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("allowedStores")
    private java.util.List<String> allowedStores;

    @com.aliyun.core.annotation.NameInMap("apiKey")
    private String apiKey;

    @com.aliyun.core.annotation.NameInMap("apiKeyName")
    private String apiKeyName;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private Integer createTime;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private Integer updateTime;

    private GetApiKeyResponseBody(Builder builder) {
        this.allowedStores = builder.allowedStores;
        this.apiKey = builder.apiKey;
        this.apiKeyName = builder.apiKeyName;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.status = builder.status;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetApiKeyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allowedStores
     */
    public java.util.List<String> getAllowedStores() {
        return this.allowedStores;
    }

    /**
     * @return apiKey
     */
    public String getApiKey() {
        return this.apiKey;
    }

    /**
     * @return apiKeyName
     */
    public String getApiKeyName() {
        return this.apiKeyName;
    }

    /**
     * @return createTime
     */
    public Integer getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return updateTime
     */
    public Integer getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private java.util.List<String> allowedStores; 
        private String apiKey; 
        private String apiKeyName; 
        private Integer createTime; 
        private String description; 
        private String status; 
        private Integer updateTime; 

        private Builder() {
        } 

        private Builder(GetApiKeyResponseBody model) {
            this.allowedStores = model.allowedStores;
            this.apiKey = model.apiKey;
            this.apiKeyName = model.apiKeyName;
            this.createTime = model.createTime;
            this.description = model.description;
            this.status = model.status;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The list of logstores that allow write operations.</p>
         */
        public Builder allowedStores(java.util.List<String> allowedStores) {
            this.allowedStores = allowedStores;
            return this;
        }

        /**
         * <p>The plaintext API key.</p>
         * 
         * <strong>example:</strong>
         * <apiKey-plaintext>
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        /**
         * <p>The name of the API key.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-apikey-001</p>
         */
        public Builder apiKeyName(String apiKeyName) {
            this.apiKeyName = apiKeyName;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * <p>The value is a UNIX timestamp in milliseconds, which indicates the number of milliseconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1788420000</p>
         */
        public Builder createTime(Integer createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled / Disabled</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The update time.</p>
         * <p>The value is a UNIX timestamp in milliseconds, which indicates the number of milliseconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1788420000</p>
         */
        public Builder updateTime(Integer updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public GetApiKeyResponseBody build() {
            return new GetApiKeyResponseBody(this);
        } 

    } 

}
