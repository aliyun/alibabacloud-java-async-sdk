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
 * {@link ListWorkspaceCrossAccountAcrConfigAgentsResponseBody} extends {@link TeaModel}
 *
 * <p>ListWorkspaceCrossAccountAcrConfigAgentsResponseBody</p>
 */
public class ListWorkspaceCrossAccountAcrConfigAgentsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    @com.aliyun.core.annotation.Validation(required = true)
    private String code;

    @com.aliyun.core.annotation.NameInMap("currentPullRoleArn")
    @com.aliyun.core.annotation.Validation(required = true)
    private String currentPullRoleArn;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("impactToken")
    @com.aliyun.core.annotation.Validation(required = true)
    private String impactToken;

    @com.aliyun.core.annotation.NameInMap("items")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("message")
    @com.aliyun.core.annotation.Validation(required = true)
    private String message;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long totalCount;

    private ListWorkspaceCrossAccountAcrConfigAgentsResponseBody(Builder builder) {
        this.code = builder.code;
        this.currentPullRoleArn = builder.currentPullRoleArn;
        this.httpStatusCode = builder.httpStatusCode;
        this.impactToken = builder.impactToken;
        this.items = builder.items;
        this.maxResults = builder.maxResults;
        this.message = builder.message;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListWorkspaceCrossAccountAcrConfigAgentsResponseBody create() {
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
     * @return currentPullRoleArn
     */
    public String getCurrentPullRoleArn() {
        return this.currentPullRoleArn;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return impactToken
     */
    public String getImpactToken() {
        return this.impactToken;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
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

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private String currentPullRoleArn; 
        private Integer httpStatusCode; 
        private String impactToken; 
        private java.util.List<Items> items; 
        private Integer maxResults; 
        private String message; 
        private String nextToken; 
        private String requestId; 
        private Boolean success; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListWorkspaceCrossAccountAcrConfigAgentsResponseBody model) {
            this.code = model.code;
            this.currentPullRoleArn = model.currentPullRoleArn;
            this.httpStatusCode = model.httpStatusCode;
            this.impactToken = model.impactToken;
            this.items = model.items;
            this.maxResults = model.maxResults;
            this.message = model.message;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The business status code.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The current pull role from the same snapshot as the confirmation credential.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/acr-pull</p>
         */
        public Builder currentPullRoleArn(String currentPullRoleArn) {
            this.currentPullRoleArn = currentPullRoleArn;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The impact confirmation credential issued by the server. The credential is bound to the tenant, workspace, instance, current role revision, and the complete set of associated agent IDs. A credential is also issued for an empty list.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-confirmation</p>
         */
        public Builder impactToken(String impactToken) {
            this.impactToken = impactToken;
            return this;
        }

        /**
         * <p>The associated agents on the current page.</p>
         * <p>This parameter is required.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>If maxResults is omitted or set to 0 in the request, the default page size of 20 is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The response message.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The cursor for the next page. This parameter is empty for the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-cursor</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-1234-1234-123456789012</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of deduplicated agents in the current snapshot.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody build() {
            return new ListWorkspaceCrossAccountAcrConfigAgentsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListWorkspaceCrossAccountAcrConfigAgentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspaceCrossAccountAcrConfigAgentsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String agentId;

        @com.aliyun.core.annotation.NameInMap("agentName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String agentName;

        private Items(Builder builder) {
            this.agentId = builder.agentId;
            this.agentName = builder.agentName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return agentId
         */
        public String getAgentId() {
            return this.agentId;
        }

        /**
         * @return agentName
         */
        public String getAgentName() {
            return this.agentName;
        }

        public static final class Builder {
            private String agentId; 
            private String agentName; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.agentId = model.agentId;
                this.agentName = model.agentName;
            } 

            /**
             * <p>The stable identifier of the associated agent.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>agent-orders</p>
             */
            public Builder agentId(String agentId) {
                this.agentId = agentId;
                return this;
            }

            /**
             * <p>The display name of the associated agent.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Order Assistant</p>
             */
            public Builder agentName(String agentName) {
                this.agentName = agentName;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
