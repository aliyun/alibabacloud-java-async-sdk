// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link ListAgentUsageMessagesRequest} extends {@link RequestModel}
 *
 * <p>ListAgentUsageMessagesRequest</p>
 */
public class ListAgentUsageMessagesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConversationId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String conversationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Cursor")
    private String cursor;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Limit")
    private Integer limit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelIds")
    private String modelIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Month")
    private String month;

    private ListAgentUsageMessagesRequest(Builder builder) {
        super(builder);
        this.conversationId = builder.conversationId;
        this.cursor = builder.cursor;
        this.limit = builder.limit;
        this.modelIds = builder.modelIds;
        this.month = builder.month;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgentUsageMessagesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conversationId
     */
    public String getConversationId() {
        return this.conversationId;
    }

    /**
     * @return cursor
     */
    public String getCursor() {
        return this.cursor;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return modelIds
     */
    public String getModelIds() {
        return this.modelIds;
    }

    /**
     * @return month
     */
    public String getMonth() {
        return this.month;
    }

    public static final class Builder extends Request.Builder<ListAgentUsageMessagesRequest, Builder> {
        private String conversationId; 
        private String cursor; 
        private Integer limit; 
        private String modelIds; 
        private String month; 

        private Builder() {
            super();
        } 

        private Builder(ListAgentUsageMessagesRequest request) {
            super(request);
            this.conversationId = request.conversationId;
            this.cursor = request.cursor;
            this.limit = request.limit;
            this.modelIds = request.modelIds;
            this.month = request.month;
        } 

        /**
         * <p>The conversation UUID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>14bd2b24-0cb1-4b13-8c58-ec472830824f</p>
         */
        public Builder conversationId(String conversationId) {
            this.putQueryParameter("ConversationId", conversationId);
            this.conversationId = conversationId;
            return this;
        }

        /**
         * <p>The NextCursor returned by the previous query.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T08:15:42|7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
         */
        public Builder cursor(String cursor) {
            this.putQueryParameter("Cursor", cursor);
            this.cursor = cursor;
            return this;
        }

        /**
         * <p>The number of items per page. Valid values: 1 to 100. Default value: 50.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder limit(Integer limit) {
            this.putQueryParameter("Limit", limit);
            this.limit = limit;
            return this;
        }

        /**
         * <p>The model IDs, separated by commas. If a match is found, the total consumption of the conversation or message is displayed.</p>
         * 
         * <strong>example:</strong>
         * <p>deepseek-v4.1-flash</p>
         */
        public Builder modelIds(String modelIds) {
            this.putQueryParameter("ModelIds", modelIds);
            this.modelIds = modelIds;
            return this;
        }

        /**
         * <p>The calendar month in YYYY-MM format. If omitted, all settled usage for the conversation is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12</p>
         */
        public Builder month(String month) {
            this.putQueryParameter("Month", month);
            this.month = month;
            return this;
        }

        @Override
        public ListAgentUsageMessagesRequest build() {
            return new ListAgentUsageMessagesRequest(this);
        } 

    } 

}
