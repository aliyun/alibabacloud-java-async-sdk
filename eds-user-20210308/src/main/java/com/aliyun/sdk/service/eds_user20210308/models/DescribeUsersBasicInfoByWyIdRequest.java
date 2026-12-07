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
 * {@link DescribeUsersBasicInfoByWyIdRequest} extends {@link RequestModel}
 *
 * <p>DescribeUsersBasicInfoByWyIdRequest</p>
 */
public class DescribeUsersBasicInfoByWyIdRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WyIds")
    private java.util.List<String> wyIds;

    private DescribeUsersBasicInfoByWyIdRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.wyIds = builder.wyIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUsersBasicInfoByWyIdRequest create() {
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
     * @return wyIds
     */
    public java.util.List<String> getWyIds() {
        return this.wyIds;
    }

    public static final class Builder extends Request.Builder<DescribeUsersBasicInfoByWyIdRequest, Builder> {
        private String businessChannel; 
        private java.util.List<String> wyIds; 

        private Builder() {
            super();
        } 

        private Builder(DescribeUsersBasicInfoByWyIdRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.wyIds = request.wyIds;
        } 

        /**
         * <p>The Wuying business channel used for the request.</p>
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
         * <p>The list of Wuying account IDs to query.</p>
         */
        public Builder wyIds(java.util.List<String> wyIds) {
            this.putQueryParameter("WyIds", wyIds);
            this.wyIds = wyIds;
            return this;
        }

        @Override
        public DescribeUsersBasicInfoByWyIdRequest build() {
            return new DescribeUsersBasicInfoByWyIdRequest(this);
        } 

    } 

}
