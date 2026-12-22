// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aliding20230426.models;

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
 * {@link SubscribeDwsEventResponseBody} extends {@link TeaModel}
 *
 * <p>SubscribeDwsEventResponseBody</p>
 */
public class SubscribeDwsEventResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("eventKey")
    private String eventKey;

    @com.aliyun.core.annotation.NameInMap("failedCount")
    private Integer failedCount;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    @com.aliyun.core.annotation.NameInMap("subscriptionId")
    private String subscriptionId;

    @com.aliyun.core.annotation.NameInMap("successCount")
    private Integer successCount;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    @com.aliyun.core.annotation.NameInMap("userId")
    private String userId;

    private SubscribeDwsEventResponseBody(Builder builder) {
        this.eventKey = builder.eventKey;
        this.failedCount = builder.failedCount;
        this.items = builder.items;
        this.requestId = builder.requestId;
        this.state = builder.state;
        this.subscriptionId = builder.subscriptionId;
        this.successCount = builder.successCount;
        this.totalCount = builder.totalCount;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubscribeDwsEventResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventKey
     */
    public String getEventKey() {
        return this.eventKey;
    }

    /**
     * @return failedCount
     */
    public Integer getFailedCount() {
        return this.failedCount;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return subscriptionId
     */
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    /**
     * @return successCount
     */
    public Integer getSuccessCount() {
        return this.successCount;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    public static final class Builder {
        private String eventKey; 
        private Integer failedCount; 
        private java.util.List<Items> items; 
        private String requestId; 
        private String state; 
        private String subscriptionId; 
        private Integer successCount; 
        private Integer totalCount; 
        private String userId; 

        private Builder() {
        } 

        private Builder(SubscribeDwsEventResponseBody model) {
            this.eventKey = model.eventKey;
            this.failedCount = model.failedCount;
            this.items = model.items;
            this.requestId = model.requestId;
            this.state = model.state;
            this.subscriptionId = model.subscriptionId;
            this.successCount = model.successCount;
            this.totalCount = model.totalCount;
            this.userId = model.userId;
        } 

        /**
         * eventKey.
         */
        public Builder eventKey(String eventKey) {
            this.eventKey = eventKey;
            return this;
        }

        /**
         * failedCount.
         */
        public Builder failedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }

        /**
         * items.
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * requestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * state.
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * subscriptionId.
         */
        public Builder subscriptionId(String subscriptionId) {
            this.subscriptionId = subscriptionId;
            return this;
        }

        /**
         * successCount.
         */
        public Builder successCount(Integer successCount) {
            this.successCount = successCount;
            return this;
        }

        /**
         * totalCount.
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * userId.
         */
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public SubscribeDwsEventResponseBody build() {
            return new SubscribeDwsEventResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubscribeDwsEventResponseBody} extends {@link TeaModel}
     *
     * <p>SubscribeDwsEventResponseBody</p>
     */
    public static class Condition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("calendarIds")
        private java.util.List<String> calendarIds;

        @com.aliyun.core.annotation.NameInMap("changeTypes")
        private java.util.List<String> changeTypes;

        @com.aliyun.core.annotation.NameInMap("openConversationId")
        private String openConversationId;

        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("resourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("roleTypes")
        private java.util.List<String> roleTypes;

        @com.aliyun.core.annotation.NameInMap("targetUserId")
        private String targetUserId;

        private Condition(Builder builder) {
            this.calendarIds = builder.calendarIds;
            this.changeTypes = builder.changeTypes;
            this.openConversationId = builder.openConversationId;
            this.resourceId = builder.resourceId;
            this.resourceType = builder.resourceType;
            this.roleTypes = builder.roleTypes;
            this.targetUserId = builder.targetUserId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Condition create() {
            return builder().build();
        }

        /**
         * @return calendarIds
         */
        public java.util.List<String> getCalendarIds() {
            return this.calendarIds;
        }

        /**
         * @return changeTypes
         */
        public java.util.List<String> getChangeTypes() {
            return this.changeTypes;
        }

        /**
         * @return openConversationId
         */
        public String getOpenConversationId() {
            return this.openConversationId;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return roleTypes
         */
        public java.util.List<String> getRoleTypes() {
            return this.roleTypes;
        }

        /**
         * @return targetUserId
         */
        public String getTargetUserId() {
            return this.targetUserId;
        }

        public static final class Builder {
            private java.util.List<String> calendarIds; 
            private java.util.List<String> changeTypes; 
            private String openConversationId; 
            private String resourceId; 
            private String resourceType; 
            private java.util.List<String> roleTypes; 
            private String targetUserId; 

            private Builder() {
            } 

            private Builder(Condition model) {
                this.calendarIds = model.calendarIds;
                this.changeTypes = model.changeTypes;
                this.openConversationId = model.openConversationId;
                this.resourceId = model.resourceId;
                this.resourceType = model.resourceType;
                this.roleTypes = model.roleTypes;
                this.targetUserId = model.targetUserId;
            } 

            /**
             * calendarIds.
             */
            public Builder calendarIds(java.util.List<String> calendarIds) {
                this.calendarIds = calendarIds;
                return this;
            }

            /**
             * changeTypes.
             */
            public Builder changeTypes(java.util.List<String> changeTypes) {
                this.changeTypes = changeTypes;
                return this;
            }

            /**
             * openConversationId.
             */
            public Builder openConversationId(String openConversationId) {
                this.openConversationId = openConversationId;
                return this;
            }

            /**
             * resourceId.
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * resourceType.
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * roleTypes.
             */
            public Builder roleTypes(java.util.List<String> roleTypes) {
                this.roleTypes = roleTypes;
                return this;
            }

            /**
             * targetUserId.
             */
            public Builder targetUserId(String targetUserId) {
                this.targetUserId = targetUserId;
                return this;
            }

            public Condition build() {
                return new Condition(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubscribeDwsEventResponseBody} extends {@link TeaModel}
     *
     * <p>SubscribeDwsEventResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("condition")
        private Condition condition;

        @com.aliyun.core.annotation.NameInMap("errorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("errorMsg")
        private String errorMsg;

        @com.aliyun.core.annotation.NameInMap("filterRule")
        private String filterRule;

        @com.aliyun.core.annotation.NameInMap("success")
        private Boolean success;

        private Items(Builder builder) {
            this.condition = builder.condition;
            this.errorCode = builder.errorCode;
            this.errorMsg = builder.errorMsg;
            this.filterRule = builder.filterRule;
            this.success = builder.success;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return condition
         */
        public Condition getCondition() {
            return this.condition;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMsg
         */
        public String getErrorMsg() {
            return this.errorMsg;
        }

        /**
         * @return filterRule
         */
        public String getFilterRule() {
            return this.filterRule;
        }

        /**
         * @return success
         */
        public Boolean getSuccess() {
            return this.success;
        }

        public static final class Builder {
            private Condition condition; 
            private String errorCode; 
            private String errorMsg; 
            private String filterRule; 
            private Boolean success; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.condition = model.condition;
                this.errorCode = model.errorCode;
                this.errorMsg = model.errorMsg;
                this.filterRule = model.filterRule;
                this.success = model.success;
            } 

            /**
             * condition.
             */
            public Builder condition(Condition condition) {
                this.condition = condition;
                return this;
            }

            /**
             * errorCode.
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * errorMsg.
             */
            public Builder errorMsg(String errorMsg) {
                this.errorMsg = errorMsg;
                return this;
            }

            /**
             * filterRule.
             */
            public Builder filterRule(String filterRule) {
                this.filterRule = filterRule;
                return this;
            }

            /**
             * success.
             */
            public Builder success(Boolean success) {
                this.success = success;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
