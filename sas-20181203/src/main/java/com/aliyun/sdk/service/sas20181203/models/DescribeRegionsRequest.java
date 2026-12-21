// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeRegionsRequest} extends {@link RequestModel}
 *
 * <p>DescribeRegionsRequest</p>
 */
public class DescribeRegionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AliUid")
    private Long aliUid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizType")
    private String bizType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QueryRegion")
    private String queryRegion;

    private DescribeRegionsRequest(Builder builder) {
        super(builder);
        this.aliUid = builder.aliUid;
        this.bizType = builder.bizType;
        this.queryRegion = builder.queryRegion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRegionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aliUid
     */
    public Long getAliUid() {
        return this.aliUid;
    }

    /**
     * @return bizType
     */
    public String getBizType() {
        return this.bizType;
    }

    /**
     * @return queryRegion
     */
    public String getQueryRegion() {
        return this.queryRegion;
    }

    public static final class Builder extends Request.Builder<DescribeRegionsRequest, Builder> {
        private Long aliUid; 
        private String bizType; 
        private String queryRegion; 

        private Builder() {
            super();
        } 

        private Builder(DescribeRegionsRequest request) {
            super(request);
            this.aliUid = request.aliUid;
            this.bizType = request.bizType;
            this.queryRegion = request.queryRegion;
        } 

        /**
         * <p>The Alibaba Cloud account UID, which is typically injected by the gateway based on the caller identity.</p>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder aliUid(Long aliUid) {
            this.putQueryParameter("AliUid", aliUid);
            this.aliUid = aliUid;
            return this;
        }

        /**
         * <p>The business type, which is used to determine whether a special region uses a special management center. This takes effect when the supported business types configured for the special region include this value or <strong>default</strong>. If you do not specify this parameter, the default value is <strong>default</strong>. The valid values are driven by server-side configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder bizType(String bizType) {
            this.putQueryParameter("BizType", bizType);
            this.bizType = bizType;
            return this;
        }

        /**
         * <p>Specifies the ID of the region to query. If you specify this parameter, only the endpoint information for the specified region is returned. If the region is not configured, an empty list is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder queryRegion(String queryRegion) {
            this.putQueryParameter("QueryRegion", queryRegion);
            this.queryRegion = queryRegion;
            return this;
        }

        @Override
        public DescribeRegionsRequest build() {
            return new DescribeRegionsRequest(this);
        } 

    } 

}
