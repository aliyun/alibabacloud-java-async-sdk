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
 * {@link ListAvailableBusinessActionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAvailableBusinessActionsResponseBody</p>
 */
public class ListAvailableBusinessActionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("blocked")
    private Boolean blocked;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("diagnostics")
    private java.util.List<Diagnostics> diagnostics;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("page")
    private Long page;

    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListAvailableBusinessActionsResponseBody(Builder builder) {
        this.blocked = builder.blocked;
        this.code = builder.code;
        this.diagnostics = builder.diagnostics;
        this.items = builder.items;
        this.message = builder.message;
        this.page = builder.page;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAvailableBusinessActionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return blocked
     */
    public Boolean getBlocked() {
        return this.blocked;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return diagnostics
     */
    public java.util.List<Diagnostics> getDiagnostics() {
        return this.diagnostics;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return page
     */
    public Long getPage() {
        return this.page;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Boolean blocked; 
        private String code; 
        private java.util.List<Diagnostics> diagnostics; 
        private java.util.List<Items> items; 
        private String message; 
        private Long page; 
        private Long pageSize; 
        private String requestId; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListAvailableBusinessActionsResponseBody model) {
            this.blocked = model.blocked;
            this.code = model.code;
            this.diagnostics = model.diagnostics;
            this.items = model.items;
            this.message = model.message;
            this.page = model.page;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>Indicates whether the directory query is blocked. For related causes, see diagnostics.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder blocked(Boolean blocked) {
            this.blocked = blocked;
            return this;
        }

        /**
         * <p>The response status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of diagnostic information for the directory query.</p>
         */
        public Builder diagnostics(java.util.List<Diagnostics> diagnostics) {
            this.diagnostics = diagnostics;
            return this;
        }

        /**
         * <p>The list of available business actions on the current page.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The response message of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number of the returned results.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * <p>The number of items per page for the returned results.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used to locate the request.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of business actions that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListAvailableBusinessActionsResponseBody build() {
            return new ListAvailableBusinessActionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAvailableBusinessActionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAvailableBusinessActionsResponseBody</p>
     */
    public static class Diagnostics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hint")
        private String hint;

        @com.aliyun.core.annotation.NameInMap("reasonCode")
        private String reasonCode;

        private Diagnostics(Builder builder) {
            this.hint = builder.hint;
            this.reasonCode = builder.reasonCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Diagnostics create() {
            return builder().build();
        }

        /**
         * @return hint
         */
        public String getHint() {
            return this.hint;
        }

        /**
         * @return reasonCode
         */
        public String getReasonCode() {
            return this.reasonCode;
        }

        public static final class Builder {
            private String hint; 
            private String reasonCode; 

            private Builder() {
            } 

            private Builder(Diagnostics model) {
                this.hint = model.hint;
                this.reasonCode = model.reasonCode;
            } 

            /**
             * <p>The handling hint corresponding to the diagnostic reason.</p>
             * 
             * <strong>example:</strong>
             * <p>The business action directory is temporarily unavailable. Try again later</p>
             */
            public Builder hint(String hint) {
                this.hint = hint;
                return this;
            }

            /**
             * <p>The diagnostic reason code.</p>
             * 
             * <strong>example:</strong>
             * <p>SOURCE_READ_FAILED</p>
             */
            public Builder reasonCode(String reasonCode) {
                this.reasonCode = reasonCode;
                return this;
            }

            public Diagnostics build() {
                return new Diagnostics(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAvailableBusinessActionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAvailableBusinessActionsResponseBody</p>
     */
    public static class TargetRefs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("graphName")
        private String graphName;

        @com.aliyun.core.annotation.NameInMap("objectTypeName")
        private String objectTypeName;

        private TargetRefs(Builder builder) {
            this.graphName = builder.graphName;
            this.objectTypeName = builder.objectTypeName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetRefs create() {
            return builder().build();
        }

        /**
         * @return graphName
         */
        public String getGraphName() {
            return this.graphName;
        }

        /**
         * @return objectTypeName
         */
        public String getObjectTypeName() {
            return this.objectTypeName;
        }

        public static final class Builder {
            private String graphName; 
            private String objectTypeName; 

            private Builder() {
            } 

            private Builder(TargetRefs model) {
                this.graphName = model.graphName;
                this.objectTypeName = model.objectTypeName;
            } 

            /**
             * <p>The name of the object graph to which the target object type belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder graphName(String graphName) {
                this.graphName = graphName;
                return this;
            }

            /**
             * <p>The name of the target object type.</p>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder objectTypeName(String objectTypeName) {
                this.objectTypeName = objectTypeName;
                return this;
            }

            public TargetRefs build() {
                return new TargetRefs(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAvailableBusinessActionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAvailableBusinessActionsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("actionId")
        private String actionId;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("matched")
        private Boolean matched;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("operationKinds")
        private java.util.List<String> operationKinds;

        @com.aliyun.core.annotation.NameInMap("publishedVersion")
        private Long publishedVersion;

        @com.aliyun.core.annotation.NameInMap("rank")
        private Long rank;

        @com.aliyun.core.annotation.NameInMap("targetRefs")
        private java.util.List<TargetRefs> targetRefs;

        private Items(Builder builder) {
            this.actionId = builder.actionId;
            this.description = builder.description;
            this.matched = builder.matched;
            this.name = builder.name;
            this.operationKinds = builder.operationKinds;
            this.publishedVersion = builder.publishedVersion;
            this.rank = builder.rank;
            this.targetRefs = builder.targetRefs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return actionId
         */
        public String getActionId() {
            return this.actionId;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return matched
         */
        public Boolean getMatched() {
            return this.matched;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return operationKinds
         */
        public java.util.List<String> getOperationKinds() {
            return this.operationKinds;
        }

        /**
         * @return publishedVersion
         */
        public Long getPublishedVersion() {
            return this.publishedVersion;
        }

        /**
         * @return rank
         */
        public Long getRank() {
            return this.rank;
        }

        /**
         * @return targetRefs
         */
        public java.util.List<TargetRefs> getTargetRefs() {
            return this.targetRefs;
        }

        public static final class Builder {
            private String actionId; 
            private String description; 
            private Boolean matched; 
            private String name; 
            private java.util.List<String> operationKinds; 
            private Long publishedVersion; 
            private Long rank; 
            private java.util.List<TargetRefs> targetRefs; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.actionId = model.actionId;
                this.description = model.description;
                this.matched = model.matched;
                this.name = model.name;
                this.operationKinds = model.operationKinds;
                this.publishedVersion = model.publishedVersion;
                this.rank = model.rank;
                this.targetRefs = model.targetRefs;
            } 

            /**
             * <p>The business action ID. After the action is selected, it is sent along with the published version and name in the chat message.</p>
             * 
             * <strong>example:</strong>
             * <p>208</p>
             */
            public Builder actionId(String actionId) {
                this.actionId = actionId;
                return this;
            }

            /**
             * <p>The feature description of the business action.</p>
             * 
             * <strong>example:</strong>
             * <p>Modify the follow-up status of a specified customer</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Indicates whether the business action matches the specified digital employees. Matched items are displayed first.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder matched(Boolean matched) {
                this.matched = matched;
                return this;
            }

            /**
             * <p>The name of the business action. After the action is selected, it is sent along with the action ID and published version in the chat message.</p>
             * 
             * <strong>example:</strong>
             * <p>Update customer follow-up status</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of operation types included in the business action.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;data_modify&quot;, &quot;mcp&quot;]</p>
             */
            public Builder operationKinds(java.util.List<String> operationKinds) {
                this.operationKinds = operationKinds;
                return this;
            }

            /**
             * <p>The published version of the business action. After the action is selected, it is sent along with the action ID and name in the chat message.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder publishedVersion(Long publishedVersion) {
                this.publishedVersion = publishedVersion;
                return this;
            }

            /**
             * <p>The matching rank value of the business action.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder rank(Long rank) {
                this.rank = rank;
                return this;
            }

            /**
             * <p>The list of target object type references for the business action.</p>
             */
            public Builder targetRefs(java.util.List<TargetRefs> targetRefs) {
                this.targetRefs = targetRefs;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
