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
 * {@link ListApiKeysResponseBody} extends {@link TeaModel}
 *
 * <p>ListApiKeysResponseBody</p>
 */
public class ListApiKeysResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("apiKeys")
    private java.util.List<ApiKeys> apiKeys;

    @com.aliyun.core.annotation.NameInMap("count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    private ListApiKeysResponseBody(Builder builder) {
        this.apiKeys = builder.apiKeys;
        this.count = builder.count;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListApiKeysResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return apiKeys
     */
    public java.util.List<ApiKeys> getApiKeys() {
        return this.apiKeys;
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private java.util.List<ApiKeys> apiKeys; 
        private Integer count; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(ListApiKeysResponseBody model) {
            this.apiKeys = model.apiKeys;
            this.count = model.count;
            this.total = model.total;
        } 

        /**
         * <p>The list of API keys.</p>
         */
        public Builder apiKeys(java.util.List<ApiKeys> apiKeys) {
            this.apiKeys = apiKeys;
            return this;
        }

        /**
         * <p>The number of API keys on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The total number of API keys.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public ListApiKeysResponseBody build() {
            return new ListApiKeysResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListApiKeysResponseBody} extends {@link TeaModel}
     *
     * <p>ListApiKeysResponseBody</p>
     */
    public static class ApiKeys extends TeaModel {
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

        private ApiKeys(Builder builder) {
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

        public static ApiKeys create() {
            return builder().build();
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

            private Builder(ApiKeys model) {
                this.allowedStores = model.allowedStores;
                this.apiKey = model.apiKey;
                this.apiKeyName = model.apiKeyName;
                this.createTime = model.createTime;
                this.description = model.description;
                this.status = model.status;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The list of Logstores to which write access is allowed.</p>
             */
            public Builder allowedStores(java.util.List<String> allowedStores) {
                this.allowedStores = allowedStores;
                return this;
            }

            /**
             * <p>The plaintext of the API key.</p>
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
             * <p>The time is a UNIX timestamp in seconds, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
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
             * <p>Enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The update time.</p>
             * <p>The time is a UNIX timestamp in seconds, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
             * 
             * <strong>example:</strong>
             * <p>1788420000</p>
             */
            public Builder updateTime(Integer updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public ApiKeys build() {
                return new ApiKeys(this);
            } 

        } 

    }
}
