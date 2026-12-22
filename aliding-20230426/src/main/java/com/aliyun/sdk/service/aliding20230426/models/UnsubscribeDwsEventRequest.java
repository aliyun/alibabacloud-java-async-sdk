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
 * {@link UnsubscribeDwsEventRequest} extends {@link RequestModel}
 *
 * <p>UnsubscribeDwsEventRequest</p>
 */
public class UnsubscribeDwsEventRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("filterConditions")
    private java.util.List<FilterConditions> filterConditions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("subscriptionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String subscriptionId;

    private UnsubscribeDwsEventRequest(Builder builder) {
        super(builder);
        this.filterConditions = builder.filterConditions;
        this.subscriptionId = builder.subscriptionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UnsubscribeDwsEventRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return filterConditions
     */
    public java.util.List<FilterConditions> getFilterConditions() {
        return this.filterConditions;
    }

    /**
     * @return subscriptionId
     */
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public static final class Builder extends Request.Builder<UnsubscribeDwsEventRequest, Builder> {
        private java.util.List<FilterConditions> filterConditions; 
        private String subscriptionId; 

        private Builder() {
            super();
        } 

        private Builder(UnsubscribeDwsEventRequest request) {
            super(request);
            this.filterConditions = request.filterConditions;
            this.subscriptionId = request.subscriptionId;
        } 

        /**
         * filterConditions.
         */
        public Builder filterConditions(java.util.List<FilterConditions> filterConditions) {
            this.putBodyParameter("filterConditions", filterConditions);
            this.filterConditions = filterConditions;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>asub_7c8b6e4f574c40acb1be73580cb29041</p>
         */
        public Builder subscriptionId(String subscriptionId) {
            this.putBodyParameter("subscriptionId", subscriptionId);
            this.subscriptionId = subscriptionId;
            return this;
        }

        @Override
        public UnsubscribeDwsEventRequest build() {
            return new UnsubscribeDwsEventRequest(this);
        } 

    } 

    /**
     * 
     * {@link UnsubscribeDwsEventRequest} extends {@link TeaModel}
     *
     * <p>UnsubscribeDwsEventRequest</p>
     */
    public static class FilterConditions extends TeaModel {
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

        private FilterConditions(Builder builder) {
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

        public static FilterConditions create() {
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

            private Builder(FilterConditions model) {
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

            public FilterConditions build() {
                return new FilterConditions(this);
            } 

        } 

    }
}
