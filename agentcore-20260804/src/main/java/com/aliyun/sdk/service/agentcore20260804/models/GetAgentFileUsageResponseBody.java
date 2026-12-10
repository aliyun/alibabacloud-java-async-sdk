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
 * {@link GetAgentFileUsageResponseBody} extends {@link TeaModel}
 *
 * <p>GetAgentFileUsageResponseBody</p>
 */
public class GetAgentFileUsageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetAgentFileUsageResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentFileUsageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetAgentFileUsageResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business result code.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The business result of querying the file space usage of the agent.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code returned by the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result description of the call.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to locate the call record.</p>
         * 
         * <strong>example:</strong>
         * <p>req-example</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetAgentFileUsageResponseBody build() {
            return new GetAgentFileUsageResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAgentFileUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentFileUsageResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("allowedActions")
        private java.util.List<String> allowedActions;

        @com.aliyun.core.annotation.NameInMap("availableBytes")
        private Long availableBytes;

        @com.aliyun.core.annotation.NameInMap("lastCheckedAt")
        private String lastCheckedAt;

        @com.aliyun.core.annotation.NameInMap("limitBytes")
        private Long limitBytes;

        @com.aliyun.core.annotation.NameInMap("manageUrl")
        private String manageUrl;

        @com.aliyun.core.annotation.NameInMap("refreshId")
        private String refreshId;

        @com.aliyun.core.annotation.NameInMap("refreshState")
        private String refreshState;

        @com.aliyun.core.annotation.NameInMap("reservedBytes")
        private Long reservedBytes;

        @com.aliyun.core.annotation.NameInMap("scopeUsedBytes")
        private Long scopeUsedBytes;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        @com.aliyun.core.annotation.NameInMap("storageMode")
        private String storageMode;

        @com.aliyun.core.annotation.NameInMap("usedBytes")
        private Long usedBytes;

        private Data(Builder builder) {
            this.allowedActions = builder.allowedActions;
            this.availableBytes = builder.availableBytes;
            this.lastCheckedAt = builder.lastCheckedAt;
            this.limitBytes = builder.limitBytes;
            this.manageUrl = builder.manageUrl;
            this.refreshId = builder.refreshId;
            this.refreshState = builder.refreshState;
            this.reservedBytes = builder.reservedBytes;
            this.scopeUsedBytes = builder.scopeUsedBytes;
            this.state = builder.state;
            this.storageMode = builder.storageMode;
            this.usedBytes = builder.usedBytes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return allowedActions
         */
        public java.util.List<String> getAllowedActions() {
            return this.allowedActions;
        }

        /**
         * @return availableBytes
         */
        public Long getAvailableBytes() {
            return this.availableBytes;
        }

        /**
         * @return lastCheckedAt
         */
        public String getLastCheckedAt() {
            return this.lastCheckedAt;
        }

        /**
         * @return limitBytes
         */
        public Long getLimitBytes() {
            return this.limitBytes;
        }

        /**
         * @return manageUrl
         */
        public String getManageUrl() {
            return this.manageUrl;
        }

        /**
         * @return refreshId
         */
        public String getRefreshId() {
            return this.refreshId;
        }

        /**
         * @return refreshState
         */
        public String getRefreshState() {
            return this.refreshState;
        }

        /**
         * @return reservedBytes
         */
        public Long getReservedBytes() {
            return this.reservedBytes;
        }

        /**
         * @return scopeUsedBytes
         */
        public Long getScopeUsedBytes() {
            return this.scopeUsedBytes;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return storageMode
         */
        public String getStorageMode() {
            return this.storageMode;
        }

        /**
         * @return usedBytes
         */
        public Long getUsedBytes() {
            return this.usedBytes;
        }

        public static final class Builder {
            private java.util.List<String> allowedActions; 
            private Long availableBytes; 
            private String lastCheckedAt; 
            private Long limitBytes; 
            private String manageUrl; 
            private String refreshId; 
            private String refreshState; 
            private Long reservedBytes; 
            private Long scopeUsedBytes; 
            private String state; 
            private String storageMode; 
            private Long usedBytes; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.allowedActions = model.allowedActions;
                this.availableBytes = model.availableBytes;
                this.lastCheckedAt = model.lastCheckedAt;
                this.limitBytes = model.limitBytes;
                this.manageUrl = model.manageUrl;
                this.refreshId = model.refreshId;
                this.refreshState = model.refreshState;
                this.reservedBytes = model.reservedBytes;
                this.scopeUsedBytes = model.scopeUsedBytes;
                this.state = model.state;
                this.storageMode = model.storageMode;
                this.usedBytes = model.usedBytes;
            } 

            /**
             * <p>The list of operations allowed under the current capacity and availability state.</p>
             */
            public Builder allowedActions(java.util.List<String> allowedActions) {
                this.allowedActions = allowedActions;
                return this;
            }

            /**
             * <p>The number of available bytes for the current agent after deducting the total used and reserved bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>2000000000</p>
             */
            public Builder availableBytes(Long availableBytes) {
                this.availableBytes = availableBytes;
                return this;
            }

            /**
             * <p>The time when the capacity was last successfully checked, in RFC 3339 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-30T01:00:00Z</p>
             */
            public Builder lastCheckedAt(String lastCheckedAt) {
                this.lastCheckedAt = lastCheckedAt;
                return this;
            }

            /**
             * <p>The byte limit shared by the current agent.</p>
             * 
             * <strong>example:</strong>
             * <p>10000000000</p>
             */
            public Builder limitBytes(Long limitBytes) {
                this.limitBytes = limitBytes;
                return this;
            }

            /**
             * <p>The URL of the storage management page.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://console.example.invalid/storage">https://console.example.invalid/storage</a></p>
             */
            public Builder manageUrl(String manageUrl) {
                this.manageUrl = manageUrl;
                return this;
            }

            /**
             * <p>The identifier of the capacity recheck, which can be used to match the recheck in subsequent usage queries.</p>
             * 
             * <strong>example:</strong>
             * <p>r1</p>
             */
            public Builder refreshId(String refreshId) {
                this.refreshId = refreshId;
                return this;
            }

            /**
             * <p>The state of the latest capacity recheck.</p>
             * 
             * <strong>example:</strong>
             * <p>IDLE</p>
             */
            public Builder refreshState(String refreshState) {
                this.refreshState = refreshState;
                return this;
            }

            /**
             * <p>The total number of reserved bytes across all file spaces of the current agent.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder reservedBytes(Long reservedBytes) {
                this.reservedBytes = reservedBytes;
                return this;
            }

            /**
             * <p>The number of bytes used in the currently selected space. This field is empty if the value is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>256</p>
             */
            public Builder scopeUsedBytes(Long scopeUsedBytes) {
                this.scopeUsedBytes = scopeUsedBytes;
                return this;
            }

            /**
             * <p>The capacity availability state of the current agent.</p>
             * 
             * <strong>example:</strong>
             * <p>NEAR</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The storage mode of the file space.</p>
             * 
             * <strong>example:</strong>
             * <p>PLATFORM</p>
             */
            public Builder storageMode(String storageMode) {
                this.storageMode = storageMode;
                return this;
            }

            /**
             * <p>The total number of bytes used across all file spaces of the current agent.</p>
             * 
             * <strong>example:</strong>
             * <p>8000000000</p>
             */
            public Builder usedBytes(Long usedBytes) {
                this.usedBytes = usedBytes;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
