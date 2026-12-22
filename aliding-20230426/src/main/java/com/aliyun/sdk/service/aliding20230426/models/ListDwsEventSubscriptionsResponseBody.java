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
 * {@link ListDwsEventSubscriptionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDwsEventSubscriptionsResponseBody</p>
 */
public class ListDwsEventSubscriptionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("hasMore")
    private Boolean hasMore;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("nextCursorId")
    private Long nextCursorId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListDwsEventSubscriptionsResponseBody(Builder builder) {
        this.hasMore = builder.hasMore;
        this.items = builder.items;
        this.nextCursorId = builder.nextCursorId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDwsEventSubscriptionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return hasMore
     */
    public Boolean getHasMore() {
        return this.hasMore;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return nextCursorId
     */
    public Long getNextCursorId() {
        return this.nextCursorId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean hasMore; 
        private java.util.List<Items> items; 
        private Long nextCursorId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListDwsEventSubscriptionsResponseBody model) {
            this.hasMore = model.hasMore;
            this.items = model.items;
            this.nextCursorId = model.nextCursorId;
            this.requestId = model.requestId;
        } 

        /**
         * hasMore.
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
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
         * nextCursorId.
         */
        public Builder nextCursorId(Long nextCursorId) {
            this.nextCursorId = nextCursorId;
            return this;
        }

        /**
         * requestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListDwsEventSubscriptionsResponseBody build() {
            return new ListDwsEventSubscriptionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDwsEventSubscriptionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDwsEventSubscriptionsResponseBody</p>
     */
    public static class ItemsItems extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cancelReason")
        private String cancelReason;

        @com.aliyun.core.annotation.NameInMap("filterRule")
        private String filterRule;

        @com.aliyun.core.annotation.NameInMap("gmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("gmtModified")
        private Long gmtModified;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        private ItemsItems(Builder builder) {
            this.cancelReason = builder.cancelReason;
            this.filterRule = builder.filterRule;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.state = builder.state;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ItemsItems create() {
            return builder().build();
        }

        /**
         * @return cancelReason
         */
        public String getCancelReason() {
            return this.cancelReason;
        }

        /**
         * @return filterRule
         */
        public String getFilterRule() {
            return this.filterRule;
        }

        /**
         * @return gmtCreate
         */
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public Long getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        public static final class Builder {
            private String cancelReason; 
            private String filterRule; 
            private Long gmtCreate; 
            private Long gmtModified; 
            private String state; 

            private Builder() {
            } 

            private Builder(ItemsItems model) {
                this.cancelReason = model.cancelReason;
                this.filterRule = model.filterRule;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.state = model.state;
            } 

            /**
             * cancelReason.
             */
            public Builder cancelReason(String cancelReason) {
                this.cancelReason = cancelReason;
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
             * gmtCreate.
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * gmtModified.
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * state.
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            public ItemsItems build() {
                return new ItemsItems(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDwsEventSubscriptionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDwsEventSubscriptionsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("activeItemCount")
        private Integer activeItemCount;

        @com.aliyun.core.annotation.NameInMap("eventKey")
        private String eventKey;

        @com.aliyun.core.annotation.NameInMap("gmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("gmtModified")
        private Long gmtModified;

        @com.aliyun.core.annotation.NameInMap("items")
        private java.util.List<ItemsItems> items;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        @com.aliyun.core.annotation.NameInMap("subscriptionId")
        private String subscriptionId;

        @com.aliyun.core.annotation.NameInMap("totalItemCount")
        private Integer totalItemCount;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        private Items(Builder builder) {
            this.activeItemCount = builder.activeItemCount;
            this.eventKey = builder.eventKey;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.items = builder.items;
            this.state = builder.state;
            this.subscriptionId = builder.subscriptionId;
            this.totalItemCount = builder.totalItemCount;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return activeItemCount
         */
        public Integer getActiveItemCount() {
            return this.activeItemCount;
        }

        /**
         * @return eventKey
         */
        public String getEventKey() {
            return this.eventKey;
        }

        /**
         * @return gmtCreate
         */
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public Long getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return items
         */
        public java.util.List<ItemsItems> getItems() {
            return this.items;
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
         * @return totalItemCount
         */
        public Integer getTotalItemCount() {
            return this.totalItemCount;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private Integer activeItemCount; 
            private String eventKey; 
            private Long gmtCreate; 
            private Long gmtModified; 
            private java.util.List<ItemsItems> items; 
            private String state; 
            private String subscriptionId; 
            private Integer totalItemCount; 
            private String userId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.activeItemCount = model.activeItemCount;
                this.eventKey = model.eventKey;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.items = model.items;
                this.state = model.state;
                this.subscriptionId = model.subscriptionId;
                this.totalItemCount = model.totalItemCount;
                this.userId = model.userId;
            } 

            /**
             * activeItemCount.
             */
            public Builder activeItemCount(Integer activeItemCount) {
                this.activeItemCount = activeItemCount;
                return this;
            }

            /**
             * eventKey.
             */
            public Builder eventKey(String eventKey) {
                this.eventKey = eventKey;
                return this;
            }

            /**
             * gmtCreate.
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * gmtModified.
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * items.
             */
            public Builder items(java.util.List<ItemsItems> items) {
                this.items = items;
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
             * totalItemCount.
             */
            public Builder totalItemCount(Integer totalItemCount) {
                this.totalItemCount = totalItemCount;
                return this;
            }

            /**
             * userId.
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
