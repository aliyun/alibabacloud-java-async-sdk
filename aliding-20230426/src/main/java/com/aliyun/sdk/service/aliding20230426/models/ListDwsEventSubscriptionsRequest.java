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
 * {@link ListDwsEventSubscriptionsRequest} extends {@link RequestModel}
 *
 * <p>ListDwsEventSubscriptionsRequest</p>
 */
public class ListDwsEventSubscriptionsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("cursorId")
    private Long cursorId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("eventKey")
    private String eventKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("includeItems")
    private Boolean includeItems;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("limit")
    private Integer limit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("userId")
    private String userId;

    private ListDwsEventSubscriptionsRequest(Builder builder) {
        super(builder);
        this.cursorId = builder.cursorId;
        this.eventKey = builder.eventKey;
        this.includeItems = builder.includeItems;
        this.limit = builder.limit;
        this.state = builder.state;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDwsEventSubscriptionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cursorId
     */
    public Long getCursorId() {
        return this.cursorId;
    }

    /**
     * @return eventKey
     */
    public String getEventKey() {
        return this.eventKey;
    }

    /**
     * @return includeItems
     */
    public Boolean getIncludeItems() {
        return this.includeItems;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return userId
     */
    public String getUserId() {
        return this.userId;
    }

    public static final class Builder extends Request.Builder<ListDwsEventSubscriptionsRequest, Builder> {
        private Long cursorId; 
        private String eventKey; 
        private Boolean includeItems; 
        private Integer limit; 
        private String state; 
        private String userId; 

        private Builder() {
            super();
        } 

        private Builder(ListDwsEventSubscriptionsRequest request) {
            super(request);
            this.cursorId = request.cursorId;
            this.eventKey = request.eventKey;
            this.includeItems = request.includeItems;
            this.limit = request.limit;
            this.state = request.state;
            this.userId = request.userId;
        } 

        /**
         * cursorId.
         */
        public Builder cursorId(Long cursorId) {
            this.putBodyParameter("cursorId", cursorId);
            this.cursorId = cursorId;
            return this;
        }

        /**
         * eventKey.
         */
        public Builder eventKey(String eventKey) {
            this.putBodyParameter("eventKey", eventKey);
            this.eventKey = eventKey;
            return this;
        }

        /**
         * includeItems.
         */
        public Builder includeItems(Boolean includeItems) {
            this.putBodyParameter("includeItems", includeItems);
            this.includeItems = includeItems;
            return this;
        }

        /**
         * limit.
         */
        public Builder limit(Integer limit) {
            this.putBodyParameter("limit", limit);
            this.limit = limit;
            return this;
        }

        /**
         * state.
         */
        public Builder state(String state) {
            this.putBodyParameter("state", state);
            this.state = state;
            return this;
        }

        /**
         * userId.
         */
        public Builder userId(String userId) {
            this.putBodyParameter("userId", userId);
            this.userId = userId;
            return this;
        }

        @Override
        public ListDwsEventSubscriptionsRequest build() {
            return new ListDwsEventSubscriptionsRequest(this);
        } 

    } 

}
