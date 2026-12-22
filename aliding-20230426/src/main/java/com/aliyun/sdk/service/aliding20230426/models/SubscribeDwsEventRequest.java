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
 * {@link SubscribeDwsEventRequest} extends {@link RequestModel}
 *
 * <p>SubscribeDwsEventRequest</p>
 */
public class SubscribeDwsEventRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("eventKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String eventKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("filterConditions")
    private java.util.List<FilterConditions> filterConditions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("userId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String userId;

    private SubscribeDwsEventRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.eventKey = builder.eventKey;
        this.filterConditions = builder.filterConditions;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubscribeDwsEventRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return eventKey
     */
    public String getEventKey() {
        return this.eventKey;
    }

    /**
     * @return filterConditions
     */
    public java.util.List<FilterConditions> getFilterConditions() {
        return this.filterConditions;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    public static final class Builder extends Request.Builder<SubscribeDwsEventRequest, Builder> {
        private String clientToken; 
        private String eventKey; 
        private java.util.List<FilterConditions> filterConditions; 
        private String userId; 

        private Builder() {
            super();
        } 

        private Builder(SubscribeDwsEventRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.eventKey = request.eventKey;
            this.filterConditions = request.filterConditions;
            this.userId = request.userId;
        } 

        /**
         * clientToken.
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user_im_message_receive_group</p>
         */
        public Builder eventKey(String eventKey) {
            this.putBodyParameter("eventKey", eventKey);
            this.eventKey = eventKey;
            return this;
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
         * <p>375509</p>
         */
        public Builder userId(String userId) {
            this.putBodyParameter("userId", userId);
            this.userId = userId;
            return this;
        }

        @Override
        public SubscribeDwsEventRequest build() {
            return new SubscribeDwsEventRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubscribeDwsEventRequest} extends {@link TeaModel}
     *
     * <p>SubscribeDwsEventRequest</p>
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
