// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link DescribeUsersBasicInfoRequest} extends {@link RequestModel}
 *
 * <p>DescribeUsersBasicInfoRequest</p>
 */
public class DescribeUsersBasicInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndUserIds")
    private java.util.List<String> endUserIds;

    private DescribeUsersBasicInfoRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.endUserIds = builder.endUserIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUsersBasicInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return endUserIds
     */
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

    public static final class Builder extends Request.Builder<DescribeUsersBasicInfoRequest, Builder> {
        private String businessChannel; 
        private java.util.List<String> endUserIds; 

        private Builder() {
            super();
        } 

        private Builder(DescribeUsersBasicInfoRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.endUserIds = request.endUserIds;
        } 

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The list of usernames to query.</p>
         */
        public Builder endUserIds(java.util.List<String> endUserIds) {
            this.putQueryParameter("EndUserIds", endUserIds);
            this.endUserIds = endUserIds;
            return this;
        }

        @Override
        public DescribeUsersBasicInfoRequest build() {
            return new DescribeUsersBasicInfoRequest(this);
        } 

    } 

}
