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
 * {@link ListAgentUsageConversationsRequest} extends {@link RequestModel}
 *
 * <p>ListAgentUsageConversationsRequest</p>
 */
public class ListAgentUsageConversationsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChannelIds")
    private String channelIds;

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

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Sources")
    private String sources;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UsageTypes")
    private String usageTypes;

    private ListAgentUsageConversationsRequest(Builder builder) {
        super(builder);
        this.channelIds = builder.channelIds;
        this.cursor = builder.cursor;
        this.limit = builder.limit;
        this.modelIds = builder.modelIds;
        this.month = builder.month;
        this.pageNumber = builder.pageNumber;
        this.sources = builder.sources;
        this.usageTypes = builder.usageTypes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAgentUsageConversationsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return channelIds
     */
    public String getChannelIds() {
        return this.channelIds;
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

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return sources
     */
    public String getSources() {
        return this.sources;
    }

    /**
     * @return usageTypes
     */
    public String getUsageTypes() {
        return this.usageTypes;
    }

    public static final class Builder extends Request.Builder<ListAgentUsageConversationsRequest, Builder> {
        private String channelIds; 
        private String cursor; 
        private Integer limit; 
        private String modelIds; 
        private String month; 
        private Integer pageNumber; 
        private String sources; 
        private String usageTypes; 

        private Builder() {
            super();
        } 

        private Builder(ListAgentUsageConversationsRequest request) {
            super(request);
            this.channelIds = request.channelIds;
            this.cursor = request.cursor;
            this.limit = request.limit;
            this.modelIds = request.modelIds;
            this.month = request.month;
            this.pageNumber = request.pageNumber;
            this.sources = request.sources;
            this.usageTypes = request.usageTypes;
        } 

        /**
         * <p>The UUIDs of the IM channels. Separate multiple UUIDs with commas (,). This parameter takes effect only when the IM source is selected.</p>
         * 
         * <strong>example:</strong>
         * <p>c72ca8e4-70f7-4a2a-9a09-c3c35c4738ec</p>
         */
        public Builder channelIds(String channelIds) {
            this.putQueryParameter("ChannelIds", channelIds);
            this.channelIds = channelIds;
            return this;
        }

        /**
         * <p>The NextCursor returned by the previous query.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T08:15:42|14bd2b24-0cb1-4b13-8c58-ec472830824f</p>
         */
        public Builder cursor(String cursor) {
            this.putQueryParameter("Cursor", cursor);
            this.cursor = cursor;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 50.</p>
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
         * <p>The model IDs. Separate multiple IDs with commas (,). If a match is found, the total consumption of the session or message is displayed.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen4-max</p>
         */
        public Builder modelIds(String modelIds) {
            this.putQueryParameter("ModelIds", modelIds);
            this.modelIds = modelIds;
            return this;
        }

        /**
         * <p>The calendar month in the YYYY-MM format. If omitted, the current month is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12</p>
         */
        public Builder month(String month) {
            this.putQueryParameter("Month", month);
            this.month = month;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Maximum value: 2147483647. If you specify this parameter, the corresponding page is directly queried. This parameter cannot be used together with a non-empty Cursor. If this parameter is omitted, cursor-based pagination is used.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The sources. Valid values: chat, im, scheduled_task, and ai_post. Separate multiple values with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>chat,im</p>
         */
        public Builder sources(String sources) {
            this.putQueryParameter("Sources", sources);
            this.sources = sources;
            return this;
        }

        /**
         * <p>Filters the usage types aggregated by session or task. Valid values: free, postpay, included, and mixed. Separate multiple values with commas. Only the specified types are matched. The total count is calculated and the results are paginated after filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>postpay</p>
         */
        public Builder usageTypes(String usageTypes) {
            this.putQueryParameter("UsageTypes", usageTypes);
            this.usageTypes = usageTypes;
            return this;
        }

        @Override
        public ListAgentUsageConversationsRequest build() {
            return new ListAgentUsageConversationsRequest(this);
        } 

    } 

}
